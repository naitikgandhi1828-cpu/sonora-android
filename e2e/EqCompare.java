// Same PCM through (A) Sonora 1.9's whole SonoraAudioProcessor, 16-bit in/out,
// exactly what the Sonora app plays, and (B) the calls Sonora+ makes: Float32
// in, Sonora's chain, different block sizes. Prints the difference.
import java.lang.reflect.*;
import java.nio.*;
import java.util.*;

public class EqCompare {
    static Class<?> c(String n) throws Exception { return Class.forName(n); }
    static final int RATE = 44100;

    static Object params(boolean eq, List<?> bands, double pre, boolean autoPre, boolean tone, boolean reverb, Object engine, boolean spatial, boolean limiter) throws Exception {
        for (Constructor<?> k : c("com.sonora.player.audio.dsp.DspParams").getConstructors()) if (k.getParameterTypes().length == 48)
            return k.newInstance(0.0, eq, bands, pre, autoPre, tone, 4.3, 2.7, 120.0, 6000.0,
                reverb, engine, 0.45, 0.41, 0.7, 0.5, 0.12, 0.43, 0.24, 0.6, 0.6,
                0.3, 1.6, 0.45, 15.0, 1.2, 0.55, 70.0, 9000.0, 0.8, 0.3, 0.45, 1.0, 0.75, false,
                spatial, 60.0, 1.25, 45.0, 40.0, 35.0, 1.0, 0.0, false, limiter, -0.5, 120.0, 0.0);
        throw new IllegalStateException();
    }

    public static void main(String[] a) throws Exception {
        android.os.Looper.prepareMainLooper();
        List<Object> custom = new ArrayList<>();
        Class<?> btC = c("com.sonora.player.settings.EQBandType"), bC = c("com.sonora.player.settings.EQBand");
        Object[] types = (Object[]) btC.getMethod("values").invoke(null);
        float[] hz = {31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000}, g = {6.37f, 5.12f, 3.4f, -1.83f, -2.9f, 0.77f, 2.21f, 3.68f, 4.93f, 5.55f};
        for (int i = 0; i < 10; i++) custom.add(bC.getConstructor(String.class, float.class, float.class, float.class, btC, boolean.class)
            .newInstance("b" + i, hz[i], g[i], 1f, types[i == 0 ? 3 : i == 9 ? 4 : 0], false));
        Class<?> preC = c("com.sonora.player.settings.EQPreset");
        Object studio = c("com.sonora.player.settings.ReverbEngine").getField("studio").get(null);
        for (Object p : (List<?>) preC.getField("builtIns").get(null)) {
            double pre = preC.getField("preampDB").getFloat(p);
            run("preset " + preC.getField("name").get(p), params(true, (List<?>) preC.getField("bands").get(p), pre, true, false, false, studio, false, true), 2);
        }
        run("custom curve", params(true, custom, -2.7, true, false, false, studio, false, true), 2);
        run("custom curve, mono song", params(true, custom, -2.7, true, false, false, studio, false, true), 1);
        run("custom + tone + Studio reverb + spatial + limiter", params(true, custom, -2.7, true, true, true, studio, true, true), 2);
        run("same, mono song", params(true, custom, -2.7, true, true, true, studio, true, true), 1);
    }

    static void run(String name, Object p, int inCh) throws Exception {
        int frames = RATE * 4;
        Random r = new Random(7);
        short[] in = new short[frames * inCh];
        double l1 = 0;
        for (int i = 0; i < in.length; i++) {
            l1 = 0.95 * l1 + 0.05 * r.nextGaussian();
            in[i] = (short) Math.max(-32768, Math.min(32767, Math.round((l1 * 1.1 + r.nextGaussian() * 0.03) * 32767)));
        }
        float[] x = viaSonora(p, in, inCh), y = viaPlus(p, in, inCh, 1024), z = viaPlus(p, in, inCh, 1200);
        int n = Math.min(x.length, Math.min(y.length, z.length));
        double s = 0, m = 0, sig = 0, s2 = 0;
        for (int i = 0; i < n; i++) {
            double d = x[i] - Math.max(-1, Math.min(1, y[i])), e = y[i] - z[i];
            s += d * d; s2 += e * e; m = Math.max(m, Math.abs(d)); sig += x[i] * x[i];
        }
        System.out.printf(Locale.ROOT, "%-52s Sonora %6.2f dBFS | difference rms %7.1f dBFS, peak %7.1f dBFS (%.2f LSB) | block size %7.1f dBFS%n", name,
            10 * Math.log10(sig / n), 10 * Math.log10(s / n + 1e-30), 20 * Math.log10(m + 1e-15), m * 32768, 10 * Math.log10(s2 / n + 1e-30));
    }

    /** The Sonora app: its own Media3 audio processor. */
    static float[] viaSonora(Object p, short[] in, int ch) throws Exception {
        Object chain = c("coil.request.RequestService").getConstructor(int.class).newInstance(7);
        Class<?> procC = c("com.sonora.player.audio.SonoraAudioProcessor"), fmtC = c("androidx.media3.common.audio.AudioProcessor$AudioFormat");
        Object proc = procC.getConstructors()[0].newInstance(chain, null);
        Method set = null;
        for (Method m : procC.getMethods()) if (m.getName().equals("setParams")) set = m;
        set.invoke(proc, p, null, 0);
        procC.getMethod("configure", fmtC).invoke(proc, fmtC.getConstructor(int.class, int.class, int.class).newInstance(RATE, ch, 2));
        procC.getMethod("flush").invoke(proc);
        Method q = procC.getMethod("queueInput", ByteBuffer.class), out = procC.getMethod("getOutput");
        float[] res = new float[in.length / ch * 2];
        int w = 0;
        for (int off = 0; off < in.length; off += 1152 * ch) {
            int n = Math.min(1152 * ch, in.length - off);
            ByteBuffer b = ByteBuffer.allocateDirect(n * 2).order(ByteOrder.nativeOrder());
            b.asShortBuffer().put(in, off, n);
            q.invoke(proc, b);
            ShortBuffer o = ((ByteBuffer) out.invoke(proc)).order(ByteOrder.nativeOrder()).asShortBuffer();
            while (o.hasRemaining()) res[w++] = o.get() / 32768f;
        }
        return Arrays.copyOf(res, w);
    }

    /** Sonora+: LastWave's Float32 PCM, mono made stereo, then Sonora's chain. */
    static float[] viaPlus(Object p, short[] in, int ch, int block) throws Exception {
        Class<?> chainC = c("coil.request.RequestService"), engC = c("com.sonora.player.audio.dsp.DspEngine");
        Object chain = chainC.getConstructor(int.class).newInstance(7);
        engC.getMethod("configure", int.class, int.class).invoke(chainC.getField("systemCallbacks").get(chain), RATE, 2);
        chainC.getMethod("update", Object.class).invoke(chain, p);
        Method proc = chainC.getMethod("process", float[].class, int.class);
        int frames = in.length / ch;
        float[] res = new float[frames * 2];
        for (int f = 0; f < frames; f += block) {
            int n = Math.min(block, frames - f);
            float[] b = new float[n * 2];
            for (int i = 0; i < n; i++) for (int k = 0; k < 2; k++) b[2 * i + k] = in[(f + i) * ch + (ch == 2 ? k : 0)] / 32768f;
            proc.invoke(chain, b, n);
            System.arraycopy(b, 0, res, f * 2, n * 2);
        }
        return res;
    }
}
