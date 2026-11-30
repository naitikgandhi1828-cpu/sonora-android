package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlayerImpl;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Supplier;
import java.util.Objects;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class AudioFocusManager {
    public AudioAttributes audioAttributes;
    public AudioFocusRequest audioFocusRequest;
    public final Supplier audioManager;
    public int focusGainToRequest;
    public final AudioFocusListener focusListener;
    public ExoPlayerImpl.ComponentListener playerControl;
    public float volumeMultiplier = 1.0f;
    public int audioFocusState = 0;

    public final class AudioFocusListener implements AudioManager.OnAudioFocusChangeListener {
        public final Handler eventHandler;

        public AudioFocusListener(Handler handler) {
            this.eventHandler = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(int i) {
            this.eventHandler.post(new ExoPlayerImplInternal$$ExternalSyntheticLambda1(i, 2, this));
        }
    }

    public AudioFocusManager(Context context, Handler handler, ExoPlayerImpl.ComponentListener componentListener) {
        this.audioManager = Contexts.memoize(new AudioFocusManager$$ExternalSyntheticLambda0(context, 0));
        this.playerControl = componentListener;
        this.focusListener = new AudioFocusListener(handler);
    }

    public final void abandonAudioFocusIfHeld() {
        int i = this.audioFocusState;
        if (i == 1 || i == 0) {
            return;
        }
        int i2 = Util.SDK_INT;
        Supplier supplier = this.audioManager;
        if (i2 < 26) {
            ((AudioManager) supplier.get()).abandonAudioFocus(this.focusListener);
        } else if (this.audioFocusRequest != null) {
            ((AudioManager) supplier.get()).abandonAudioFocusRequest(this.audioFocusRequest);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0025, code lost:
    
        if (r7.contentType == 1) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setAudioAttributes(AudioAttributes audioAttributes) {
        int i;
        AudioAttributes audioAttributes2 = this.audioAttributes;
        int i2 = Util.SDK_INT;
        if (Objects.equals(audioAttributes2, audioAttributes)) {
            return;
        }
        this.audioAttributes = audioAttributes;
        if (audioAttributes != null) {
            i = 3;
            int i3 = audioAttributes.usage;
            switch (i3) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    Log.w("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                    i = 1;
                    break;
                case 1:
                case 14:
                    i = 1;
                    break;
                case 2:
                case 4:
                    i = 2;
                    break;
                case 3:
                    break;
                case OffsetKt.Right /* 5 */:
                case OffsetKt.End /* 6 */:
                case 7:
                case 8:
                case OffsetKt.Start /* 9 */:
                case OffsetKt.Left /* 10 */:
                case 12:
                case 13:
                    break;
                case 11:
                    break;
                case OffsetKt.Horizontal /* 15 */:
                default:
                    ErrorCode$EnumUnboxingLocalUtility.m(i3, "Unidentified audio usage: ", "AudioFocusManager");
                    break;
                case 16:
                    i = 4;
                    break;
            }
            this.focusGainToRequest = i;
            Log.checkArgument("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i != 1 || i == 0);
        }
        i = 0;
        this.focusGainToRequest = i;
        Log.checkArgument("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i != 1 || i == 0);
    }

    public final void setAudioFocusState(int i) {
        if (this.audioFocusState == i) {
            return;
        }
        this.audioFocusState = i;
        float f = i == 4 ? 0.2f : 1.0f;
        if (this.volumeMultiplier == f) {
            return;
        }
        this.volumeMultiplier = f;
        ExoPlayerImpl.ComponentListener componentListener = this.playerControl;
        if (componentListener != null) {
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            exoPlayerImpl.sendRendererMessage(1, 2, Float.valueOf(exoPlayerImpl.volume * exoPlayerImpl.audioFocusManager.volumeMultiplier));
        }
    }

    public final int updateAudioFocus(int i, boolean z) {
        int requestAudioFocus;
        int i2 = 0;
        r1 = false;
        boolean z2 = false;
        if (i == 1 || this.focusGainToRequest != 1) {
            abandonAudioFocusIfHeld();
            setAudioFocusState(0);
            return 1;
        }
        if (!z) {
            int i3 = this.audioFocusState;
            if (i3 != 1) {
                return i3 != 3 ? 1 : 0;
            }
            return -1;
        }
        if (this.audioFocusState == 2) {
            return 1;
        }
        int i4 = Util.SDK_INT;
        Supplier supplier = this.audioManager;
        AudioFocusListener audioFocusListener = this.focusListener;
        if (i4 >= 26) {
            AudioFocusRequest audioFocusRequest = this.audioFocusRequest;
            if (audioFocusRequest == null) {
                AudioFocusRequest.Builder builder = audioFocusRequest == null ? new AudioFocusRequest.Builder(this.focusGainToRequest) : new AudioFocusRequest.Builder(this.audioFocusRequest);
                AudioAttributes audioAttributes = this.audioAttributes;
                if (audioAttributes != null && audioAttributes.contentType == 1) {
                    z2 = true;
                }
                audioAttributes.getClass();
                this.audioFocusRequest = builder.setAudioAttributes((android.media.AudioAttributes) audioAttributes.getAudioAttributesV21().flagsBuilder).setWillPauseWhenDucked(z2).setOnAudioFocusChangeListener(audioFocusListener).build();
            }
            requestAudioFocus = ((AudioManager) supplier.get()).requestAudioFocus(this.audioFocusRequest);
        } else {
            AudioManager audioManager = (AudioManager) supplier.get();
            AudioAttributes audioAttributes2 = this.audioAttributes;
            audioAttributes2.getClass();
            int i5 = audioAttributes2.usage;
            if (i5 != 13) {
                switch (i5) {
                    case 2:
                        break;
                    case 3:
                        i2 = 8;
                        break;
                    case 4:
                        i2 = 4;
                        break;
                    case OffsetKt.Right /* 5 */:
                    case 7:
                    case 8:
                    case OffsetKt.Start /* 9 */:
                    case OffsetKt.Left /* 10 */:
                        i2 = 5;
                        break;
                    case OffsetKt.End /* 6 */:
                        i2 = 2;
                        break;
                    default:
                        i2 = 3;
                        break;
                }
            } else {
                i2 = 1;
            }
            requestAudioFocus = audioManager.requestAudioFocus(audioFocusListener, i2, this.focusGainToRequest);
        }
        if (requestAudioFocus == 1) {
            setAudioFocusState(2);
            return 1;
        }
        setAudioFocusState(1);
        return -1;
    }
}
