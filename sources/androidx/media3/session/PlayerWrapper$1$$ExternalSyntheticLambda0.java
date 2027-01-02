package androidx.media3.session;

import androidx.media3.session.PlayerWrapper;
import com.google.android.gms.common.GooglePlayServicesUtil;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final /* synthetic */ class PlayerWrapper$1$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlayerWrapper.AnonymousClass1 f$0;
    public final /* synthetic */ int f$1;

    public /* synthetic */ PlayerWrapper$1$$ExternalSyntheticLambda0(PlayerWrapper.AnonymousClass1 anonymousClass1, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = anonymousClass1;
        this.f$1 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                PlayerWrapper playerWrapper = PlayerWrapper.this;
                if (playerWrapper.isCommandAvailable(25) || playerWrapper.isCommandAvailable(33)) {
                    boolean isCommandAvailable = playerWrapper.isCommandAvailable(33);
                    int i = this.f$1;
                    if (!isCommandAvailable) {
                        playerWrapper.setDeviceVolume(i);
                        break;
                    } else {
                        playerWrapper.setDeviceVolume(i, 1);
                        break;
                    }
                }
                break;
            default:
                PlayerWrapper playerWrapper2 = PlayerWrapper.this;
                if (playerWrapper2.isCommandAvailable(26) || playerWrapper2.isCommandAvailable(34)) {
                    int i2 = this.f$1;
                    if (i2 == -100) {
                        if (!playerWrapper2.isCommandAvailable(34)) {
                            playerWrapper2.setDeviceMuted(true);
                            break;
                        } else {
                            playerWrapper2.setDeviceMuted(1, true);
                            break;
                        }
                    } else if (i2 == -1) {
                        if (!playerWrapper2.isCommandAvailable(34)) {
                            playerWrapper2.decreaseDeviceVolume();
                            break;
                        } else {
                            playerWrapper2.decreaseDeviceVolume(1);
                            break;
                        }
                    } else if (i2 == 1) {
                        if (!playerWrapper2.isCommandAvailable(34)) {
                            playerWrapper2.increaseDeviceVolume();
                            break;
                        } else {
                            playerWrapper2.increaseDeviceVolume(1);
                            break;
                        }
                    } else if (i2 == 100) {
                        if (!playerWrapper2.isCommandAvailable(34)) {
                            playerWrapper2.setDeviceMuted(false);
                            break;
                        } else {
                            playerWrapper2.setDeviceMuted(1, false);
                            break;
                        }
                    } else if (i2 == 101) {
                        if (!playerWrapper2.isCommandAvailable(34)) {
                            playerWrapper2.setDeviceMuted(!playerWrapper2.isDeviceMutedWithCommandCheck());
                            break;
                        } else {
                            playerWrapper2.setDeviceMuted(1, !playerWrapper2.isDeviceMutedWithCommandCheck());
                            break;
                        }
                    } else {
                        ErrorCode$EnumUnboxingLocalUtility.m(i2, "onAdjustVolume: Ignoring unknown direction: ", "VolumeProviderCompat");
                        break;
                    }
                }
                break;
        }
    }
}
