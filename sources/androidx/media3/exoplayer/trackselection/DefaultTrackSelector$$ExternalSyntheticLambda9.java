package androidx.media3.exoplayer.trackselection;

import android.media.Spatializer;
import androidx.media3.common.Format;
import androidx.media3.common.util.Util;
import coil.disk.DiskLruCache;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Predicate;

/* loaded from: classes.dex */
public final /* synthetic */ class DefaultTrackSelector$$ExternalSyntheticLambda9 implements Predicate {
    public final /* synthetic */ DefaultTrackSelector f$0;

    public /* synthetic */ DefaultTrackSelector$$ExternalSyntheticLambda9(DefaultTrackSelector defaultTrackSelector) {
        this.f$0 = defaultTrackSelector;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        if (r7.spatializer.canBeSpatialized(r7.audioAttributes, r8) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x003b, code lost:
    
        if (r5.equals("audio/ac4") == false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c A[Catch: all -> 0x0069, TRY_ENTER, TryCatch #0 {all -> 0x0069, blocks: (B:4:0x000b, B:6:0x0011, B:8:0x0015, B:11:0x001b, B:16:0x005c, B:18:0x0060, B:20:0x0064, B:23:0x006b, B:25:0x006f, B:27:0x0073, B:29:0x0077, B:31:0x0081, B:33:0x008d, B:35:0x0098), top: B:3:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081 A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:4:0x000b, B:6:0x0011, B:8:0x0015, B:11:0x001b, B:16:0x005c, B:18:0x0060, B:20:0x0064, B:23:0x006b, B:25:0x006f, B:27:0x0073, B:29:0x0077, B:31:0x0081, B:33:0x008d, B:35:0x0098), top: B:3:0x000b }] */
    @Override // com.google.common.base.Predicate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        int i;
        boolean z;
        DiskLruCache.Editor editor;
        boolean isAvailable;
        boolean isEnabled;
        DiskLruCache.Editor editor2;
        boolean z2 = false;
        char c = 2;
        DefaultTrackSelector defaultTrackSelector = this.f$0;
        Format format = (Format) obj;
        synchronized (defaultTrackSelector.lock) {
            try {
                if (defaultTrackSelector.parameters.constrainAudioChannelCountToDeviceCapabilities && !defaultTrackSelector.deviceIsTV && (i = format.channelCount) != -1 && i > 2) {
                    String str = format.sampleMimeType;
                    if (str != null) {
                        switch (str.hashCode()) {
                            case -2123537834:
                                if (str.equals("audio/eac3-joc")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 187078296:
                                if (str.equals("audio/ac3")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 187078297:
                                break;
                            case 1504578661:
                                if (str.equals("audio/eac3")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            case 1:
                            case 2:
                            case 3:
                                z = true;
                                break;
                        }
                        if (z) {
                            if (Util.SDK_INT >= 32 && (editor2 = defaultTrackSelector.spatializer) != null && editor2.closed) {
                            }
                        }
                        if (Util.SDK_INT >= 32 && (editor = defaultTrackSelector.spatializer) != null && editor.closed) {
                            isAvailable = ((Spatializer) editor.entry).isAvailable();
                            if (isAvailable) {
                                isEnabled = ((Spatializer) defaultTrackSelector.spatializer.entry).isEnabled();
                                if (isEnabled) {
                                }
                            }
                        }
                    }
                    z = false;
                    if (z) {
                    }
                    if (Util.SDK_INT >= 32) {
                        isAvailable = ((Spatializer) editor.entry).isAvailable();
                        if (isAvailable) {
                        }
                    }
                }
                z2 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }
}
