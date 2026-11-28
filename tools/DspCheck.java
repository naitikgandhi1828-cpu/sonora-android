// Runs Sonora 1.9's own compiled DSP chain on test tones and prints the gain
// at each frequency, next to Sonora's own EQ response curve.
import sonora19.coil.request.RequestService;
import sonora19.com.sonora.player.audio.dsp.DspEngine;
import sonora19.com.sonora.player.audio.dsp.DspParams;
import sonora19.com.sonora.player.audio.dsp.EqResponse;
import sonora19.com.sonora.player.settings.*;
import java.util.*;

public class DspCheck {
    static DspParams params(boolean eqOn, List bands, double preamp) {
        ReverbPreset rp = ReverbPreset.scene;
        StudioReverbPreset sp = StudioReverbPreset.chamber;
        return new DspParams(0.0, eqOn, bands, preamp, true, false, 0.0, 0.0, 120.0, 6000.0,
            false, ReverbEngine.studio, rp.mix, rp.damp, rp.filter, rp.fade, rp.preDelay, rp.preDelayMix, rp.size,
            0.6, 0.6, sp.mix, sp.decay, sp.size, sp.preDelayMS, sp.bassDecay, sp.trebleDecay, sp.lowCut, sp.highCut,
            sp.diffusion, sp.modulation, sp.early, sp.width, sp.getPresence(), false,
            false, 60.0, 1.25, 45.0, 40.0, 35.0, 1.0, 0.0, false, true, -0.5, 120.0, 0.0);
    }

    static double gainAt(double f, DspParams p) {
        RequestService chain = new RequestService(7);
        DspEngine eng = (DspEngine) chain.systemCallbacks;
        eng.configure(48000, 2);
        chain.update(p);
        int rate = 48000, block = 1024, total = rate * 2;
        float[] buf = new float[block * 2];
        double inSq = 0, outSq = 0; int n = 0;
        for (int start = 0; start < total; start += block) {
            for (int i = 0; i < block; i++) {
                float s = (float) (0.1 * Math.sin(2 * Math.PI * f * (start + i) / rate));
                buf[2 * i] = s; buf[2 * i + 1] = s;
            }
            float[] in = buf.clone();
            chain.process(buf, block);
            if (start >= total / 2) {
                for (int i = 0; i < block * 2; i++) { inSq += in[i] * in[i]; outSq += buf[i] * buf[i]; n++; }
            }
        }
        return 10 * Math.log10(outSq / inSq);
    }

    public static void main(String[] a) {
        double[] fs = {31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000};
        List presets = EQPreset.builtIns;
        System.out.println("builtIn presets: " + presets.size());
        for (Object o : presets) {
            EQPreset pr = (EQPreset) o;
            if (!pr.name.equals("Flat") && !pr.name.equals("Bass Boost") && !pr.name.equals("V-Shape")) continue;
            DspParams p = params(true, pr.bands, pr.preampDB);
            ArrayList filt = EqResponse.filters(pr.bands, 48000.0);
            System.out.println("== " + pr.name + " (preamp " + pr.preampDB + " dB, global gain " + p.eqGlobalGainDB(48000.0) + " dB)");
            for (double f : fs) {
                System.out.printf(Locale.ROOT, "  %6.0f Hz  measured %+7.2f dB   curve %+7.2f dB%n", f, gainAt(f, p), EqResponse.responseDB(f, filt, 48000.0));
            }
        }
        DspParams off = params(false, ((EQPreset) presets.get(0)).bands, 0.0);
        System.out.printf(Locale.ROOT, "EQ off @1kHz: %+7.3f dB%n", gainAt(1000, off));
    }
}
