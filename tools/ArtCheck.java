// Runs on an Android emulator with: dalvikvm -cp sonora19.dex:artcheck.dex ArtCheck
// Drives Sonora 1.9's ORIGINAL compiled DSP (unchanged classes.dex) through the
// same reflection calls Sonora Wave uses, and prints measured gain per frequency
// next to Sonora's own EqResponse curve + the auto pre-amp gain.
import java.lang.reflect.*;
import java.util.*;

public class ArtCheck {
    static Class<?> c(String n) throws Exception { return Class.forName(n); }
    static double d(Object o, String f) throws Exception { return o.getClass().getField(f).getDouble(o); }

    public static void main(String[] a) throws Exception {
        Class<?> chainC = c("coil.request.RequestService");
        Class<?> engC = c("com.sonora.player.audio.dsp.DspEngine");
        Class<?> parC = c("com.sonora.player.audio.dsp.DspParams");
        Class<?> preC = c("com.sonora.player.settings.EQPreset");
        Class<?> respC = c("com.sonora.player.audio.dsp.EqResponse");
        Object studio = c("com.sonora.player.settings.ReverbEngine").getField("studio").get(null);
        Object rp = c("com.sonora.player.settings.ReverbPreset").getField("scene").get(null);
        Class<?> spC = c("com.sonora.player.settings.StudioReverbPreset");
        Object sp = spC.getField("chamber").get(null);
        Constructor<?> pc = null;
        for (Constructor<?> k : parC.getConstructors()) if (k.getParameterTypes().length == 48) pc = k;
        // Remaining calls Sonora Wave makes: band types, flat bands, new bands, reset fields.
        Class<?> btC = c("com.sonora.player.settings.EQBandType");
        Object[] types = (Object[]) btC.getMethod("values").invoke(null);
        StringBuilder lb = new StringBuilder();
        for (Object t : types) lb.append(btC.getField("label").get(t)).append(", ");
        System.out.println("band types (" + types.length + "): " + lb);
        List<?> flat = (List<?>) c("com.sonora.player.settings.EQPreset$Companion").getMethod("flatBands").invoke(null);
        Class<?> bC = c("com.sonora.player.settings.EQBand");
        Object first = flat.get(0);
        System.out.println("flat bands: " + flat.size() + ", first " + bC.getField("frequency").getFloat(first) + " Hz type "
            + btC.getField("label").get(bC.getField("type").get(first)) + " bw " + bC.getField("bandwidth").getFloat(first));
        Object nb = bC.getConstructor(String.class, float.class, float.class, float.class, btC, boolean.class)
            .newInstance("x", 1000f, 6f, 1f, types[0], false);
        System.out.println("new band ok: " + bC.getField("gain").getFloat(nb) + " dB");
        Object ch = chainC.getConstructor(int.class).newInstance(7);
        Object en = chainC.getField("systemCallbacks").get(ch);
        engC.getField("resetNanos").setLong(en, System.nanoTime());
        engC.getField("resetPending").setBoolean(en, true);
        System.out.println("reset fields ok");
        // Duplicates: Sonora's key/signature/isBetter, called exactly as Sonora Wave does.
        Class<?> fC = c("com.sonora.player.library.DuplicateFinder");
        Class<?> rtC = c("com.sonora.player.library.DuplicateFinder$RawTags");
        Class<?> skC = c("com.sonora.player.library.SongKey");
        Class<?> trC = c("com.sonora.player.library.Track");
        Constructor<?> rt = rtC.getConstructor(String.class, String.class, String.class, String.class, String.class);
        Method key = fC.getMethod("key", rtC), sig = fC.getMethod("signature", skC, double.class), better = fC.getMethod("isBetter", trC, trC);
        Constructor<?> tc = null;
        for (Constructor<?> k : trC.getConstructors()) if (k.getParameterTypes().length == 36 && k.getParameterTypes()[0] == String.class) tc = k;
        String s1 = (String) sig.invoke(null, key.invoke(null, rt.newInstance("Numb (Remastered)", "Linkin Park feat. X", "", "Meteora", "01 - Numb.flac")), 185.4);
        String s2 = (String) sig.invoke(null, key.invoke(null, rt.newInstance("Numb", "Linkin Park", "", "Meteora", "Numb copy 2.mp3")), 185.2);
        String s3 = (String) sig.invoke(null, key.invoke(null, rt.newInstance("Faint", "Linkin Park", "", "Meteora", "Faint.mp3")), 162.0);
        System.out.println("clear duplicate (exact tags differ, so Sonora says no): " + s1.equals(s2) + ", different song: " + !s1.equals(s3));
        Object k1 = key.invoke(null, rt.newInstance("Numb (Remastered)", "Linkin Park feat. X", "", "Meteora", "01 - Numb.flac"));
        Object k2 = key.invoke(null, rt.newInstance("Numb", "Linkin Park", "", "Meteora", "Numb.mp3"));
        Object k4 = key.invoke(null, rt.newInstance("Numb", "Linkin Park", "", "Meteora", "Numb copy 2.mp3"));
        java.lang.reflect.Field lt = skC.getField("looseTitle"), pa = skC.getField("primaryArtist");
        System.out.println("possible duplicate (same loose title + primary artist): " + (lt.get(k1).equals(lt.get(k2)) && pa.get(k1).equals(pa.get(k2))) + " [" + lt.get(k1) + " / " + pa.get(k1) + "]");
        System.out.println("clear duplicate (same tags, other file): " + sig.invoke(null, k2, 185.2).equals(sig.invoke(null, k4, 185.4)));
        Object flac = tc.newInstance("a", null, "Numb.flac", "/m/Numb.flac", "Numb", "Linkin Park", "", "Meteora", "", "", null, null, null, null, "", null,
            185.0, 0.0, 2, null, null, 30_000_000L, "flac", "", null, null, null, null, null, 0L, 0L, 0, null, 0, null, false);
        Object mp3 = tc.newInstance("b", null, "Numb.mp3", "/m/Numb.mp3", "Numb", "Linkin Park", "", "Meteora", "", "", null, null, null, null, "", null,
            185.0, 0.0, 2, null, null, 7_400_000L, "mp3", "", null, null, null, null, null, 0L, 0L, 0, null, 0, null, false);
        System.out.println("keeps flac over mp3: " + better.invoke(null, flac, mp3) + ", mp3 not better: " + !((Boolean) better.invoke(null, mp3, flac)));
        // Effects: engines, presets, and a real reverb tail from each engine.
        Class<?> reC = c("com.sonora.player.settings.ReverbEngine");
        Object[] engines = (Object[]) reC.getMethod("values").invoke(null);
        for (Object e : engines) System.out.println("engine: " + reC.getField("label").get(e) + " - " + reC.getField("blurb").get(e));
        List<?> rps = (List<?>) c("com.sonora.player.settings.ReverbPreset").getField("all").get(null);
        List<?> sps = (List<?>) spC.getField("all").get(null);
        Class<?> spatC = c("com.sonora.player.settings.SpatialPreset");
        Object[] spats = (Object[]) spatC.getMethod("values").invoke(null);
        StringBuilder names = new StringBuilder();
        for (Object r : rps) names.append(r.getClass().getField("name").get(r)).append(", ");
        System.out.println("classic presets (" + rps.size() + "): " + names);
        names.setLength(0);
        for (Object r : sps) names.append(spC.getField("name").get(r)).append(" ").append(spC.getMethod("getPresence").invoke(r)).append(", ");
        System.out.println("studio presets (" + sps.size() + "): " + names);
        names.setLength(0);
        for (Object r : spats) names.append(spatC.getField("label").get(r)).append(" ").append(spatC.getField("amount").getDouble(r)).append(", ");
        System.out.println("spatial presets: " + names);
        for (Object eng : engines) {
            Object p = pc.newInstance(0.0, false, flat, 0.0, true, false, 0.0, 0.0, 120.0, 6000.0,
                true, eng, 0.45, 0.41, 0.7, 0.5, 0.12, 0.43, 0.6, 0.6, 0.6,
                0.5, 2.5, 0.6, 15.0, 1.2, 0.55, 70.0, 9000.0, 0.8, 0.3, 0.45, 1.0, 0.75, false,
                false, 60.0, 1.25, 45.0, 40.0, 35.0, 1.0, 0.0, false, false, -0.5, 120.0, 0.0);
            Object chain = chainC.getConstructor(int.class).newInstance(7);
            engC.getMethod("configure", int.class, int.class).invoke(chainC.getField("systemCallbacks").get(chain), 48000, 2);
            chainC.getMethod("update", Object.class).invoke(chain, p);
            Method proc = chainC.getMethod("process", float[].class, int.class);
            float[] buf = new float[1024 * 2];
            double tail = 0;
            for (int b = 0; b < 94; b++) { // ~2 s
                java.util.Arrays.fill(buf, 0f);
                if (b == 10) { buf[0] = 0.8f; buf[1] = 0.8f; }
                proc.invoke(chain, buf, 1024);
                if (b >= 20 && b < 40) for (float v : buf) tail += v * v; // 0.2 to 0.4 s after the click
            }
            System.out.printf(Locale.ROOT, "reverb %s: tail energy 0.2-0.4 s after a click = %.3e%n", reC.getField("label").get(eng), tail);
        }
        List<?> presets = (List<?>) preC.getField("builtIns").get(null);
        System.out.println("builtIn presets: " + presets.size());
        perf(chainC, engC, pc, (List<?>) preC.getField("bands").get(presets.get(2)), studio, rp, sp, spC);
        if (a.length > 0 && a[0].equals("perf")) return;
        double[] fs = {31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000};
        for (Object pr : presets) {
            String name = (String) preC.getField("name").get(pr);
            if (!name.equals("Flat") && !name.equals("Bass Boost") && !name.equals("V-Shape")) continue;
            List<?> bands = (List<?>) preC.getField("bands").get(pr);
            float pre = preC.getField("preampDB").getFloat(pr);
            Object p = pc.newInstance(0.0, true, bands, (double) pre, true, false, 0.0, 0.0, 120.0, 6000.0,
                false, studio, d(rp, "mix"), d(rp, "damp"), d(rp, "filter"), d(rp, "fade"), d(rp, "preDelay"), d(rp, "preDelayMix"), d(rp, "size"),
                0.6, 0.6, d(sp, "mix"), d(sp, "decay"), d(sp, "size"), d(sp, "preDelayMS"), d(sp, "bassDecay"), d(sp, "trebleDecay"),
                d(sp, "lowCut"), d(sp, "highCut"), d(sp, "diffusion"), d(sp, "modulation"), d(sp, "early"), d(sp, "width"),
                (Double) spC.getMethod("getPresence").invoke(sp), false,
                false, 60.0, 1.25, 45.0, 40.0, 35.0, 1.0, 0.0, false, false, -0.5, 120.0, 0.0);
            double global = (Double) parC.getMethod("eqGlobalGainDB", double.class).invoke(p, 48000.0);
            Object filt = respC.getMethod("filters", List.class, double.class).invoke(null, bands, 48000.0);
            Method resp = respC.getMethod("responseDB", double.class, ArrayList.class, double.class);
            System.out.printf(Locale.ROOT, "== %s  preamp %.1f dB  global %.2f dB%n", name, pre, global);
            for (double f : fs) {
                double curve = (Double) resp.invoke(null, f, filt, 48000.0);
                System.out.printf(Locale.ROOT, "  %6.0f Hz  measured %+7.2f dB   curve+global %+7.2f dB%n", f, gain(chainC, engC, p, f), curve + global);
            }
        }
    }

    // Real-time cost of the full chain: EQ + Studio reverb + spatial + limiter.
    static void perf(Class<?> chainC, Class<?> engC, Constructor<?> pc, List<?> bands, Object studio, Object rp, Object sp, Class<?> spC) throws Exception {
        Object p = pc.newInstance(0.0, true, bands, -4.0, true, true, 3.0, 2.0, 120.0, 6000.0,
            true, studio, d(rp, "mix"), d(rp, "damp"), d(rp, "filter"), d(rp, "fade"), d(rp, "preDelay"), d(rp, "preDelayMix"), d(rp, "size"),
            0.6, 0.6, d(sp, "mix"), d(sp, "decay"), d(sp, "size"), d(sp, "preDelayMS"), d(sp, "bassDecay"), d(sp, "trebleDecay"),
            d(sp, "lowCut"), d(sp, "highCut"), d(sp, "diffusion"), d(sp, "modulation"), d(sp, "early"), d(sp, "width"),
            (Double) spC.getMethod("getPresence").invoke(sp), false,
            true, 60.0, 1.25, 45.0, 40.0, 35.0, 1.0, 0.0, false, true, -0.5, 120.0, 0.0);
        Object chain = chainC.getConstructor(int.class).newInstance(7);
        engC.getMethod("configure", int.class, int.class).invoke(chainC.getField("systemCallbacks").get(chain), 48000, 2);
        chainC.getMethod("update", Object.class).invoke(chain, p);
        Method proc = chainC.getMethod("process", float[].class, int.class);
        float[] buf = new float[1024 * 2];
        java.util.Random rnd = new java.util.Random(1);
        for (int sec = 1; sec <= 20; sec++) {
            long t0 = System.nanoTime();
            for (int b = 0; b < 48000 / 1024; b++) {
                for (int i = 0; i < buf.length; i++) buf[i] = (float) (rnd.nextGaussian() * 0.05);
                proc.invoke(chain, buf, 1024);
            }
            long ms = (System.nanoTime() - t0) / 1000000;
            if (sec == 1 || sec == 5 || sec == 20) System.out.println("  full chain, second " + sec + " of audio took " + ms + " ms");
        }
    }

    static double gain(Class<?> chainC, Class<?> engC, Object p, double f) throws Exception {
        Object chain = chainC.getConstructor(int.class).newInstance(7);
        Object eng = chainC.getField("systemCallbacks").get(chain);
        engC.getMethod("configure", int.class, int.class).invoke(eng, 48000, 2);
        chainC.getMethod("update", Object.class).invoke(chain, p);
        Method proc = chainC.getMethod("process", float[].class, int.class);
        int rate = 48000, block = 1024, total = rate * 2;
        float[] buf = new float[block * 2];
        double inSq = 0, outSq = 0;
        for (int start = 0; start < total; start += block) {
            for (int i = 0; i < block; i++) {
                float s = (float) (0.05 * Math.sin(2 * Math.PI * f * (start + i) / rate));
                buf[2 * i] = s; buf[2 * i + 1] = s;
            }
            float[] in = buf.clone();
            proc.invoke(chain, buf, block);
            if (start >= total / 2) for (int i = 0; i < block * 2; i++) { inSq += in[i] * in[i]; outSq += buf[i] * buf[i]; }
        }
        return 10 * Math.log10(outSq / inSq);
    }
}
