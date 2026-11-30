package androidx.media3.session;

import android.os.Looper;
import androidx.media3.common.util.Log;
import androidx.media3.session.MediaControllerStub;
import androidx.media3.session.MediaNotificationManager;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.ImmediateFuture;
import java.util.Collection;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaControllerStub$$ExternalSyntheticLambda0 implements MediaControllerStub.ControllerTask {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int f$0;
    public final /* synthetic */ RegularImmutableList f$1;

    public /* synthetic */ MediaControllerStub$$ExternalSyntheticLambda0(int i, RegularImmutableList regularImmutableList, int i2) {
        this.$r8$classId = i2;
        this.f$0 = i;
        this.f$1 = regularImmutableList;
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public final void run(MediaControllerImplBase mediaControllerImplBase) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (mediaControllerImplBase.isConnected()) {
                    RegularImmutableList regularImmutableList = mediaControllerImplBase.resolvedMediaButtonPreferences;
                    RegularImmutableList regularImmutableList2 = this.f$1;
                    mediaControllerImplBase.mediaButtonPreferencesOriginal = ImmutableList.copyOf((Collection) regularImmutableList2);
                    RegularImmutableList resolveMediaButtonPreferences = MediaControllerImplBase.resolveMediaButtonPreferences(regularImmutableList2, mediaControllerImplBase.customLayoutOriginal, mediaControllerImplBase.sessionCommands, mediaControllerImplBase.intersectedPlayerCommands);
                    mediaControllerImplBase.resolvedMediaButtonPreferences = resolveMediaButtonPreferences;
                    boolean equals = Objects.equals(resolveMediaButtonPreferences, regularImmutableList);
                    MediaController mediaController = mediaControllerImplBase.instance;
                    mediaController.getClass();
                    Log.checkState(Looper.myLooper() == mediaController.applicationHandler.getLooper());
                    MediaNotificationManager.MediaControllerListener mediaControllerListener = mediaController.listener;
                    mediaControllerListener.getClass();
                    ImmediateFuture onSetCustomLayout = MediaNotificationManager.MediaControllerListener.onSetCustomLayout();
                    if (!equals) {
                        mediaControllerListener.onMediaButtonPreferencesChanged();
                    }
                    mediaControllerImplBase.sendControllerResultWhenReady(this.f$0, onSetCustomLayout);
                    break;
                }
                break;
            default:
                if (mediaControllerImplBase.isConnected()) {
                    RegularImmutableList regularImmutableList3 = mediaControllerImplBase.resolvedMediaButtonPreferences;
                    RegularImmutableList regularImmutableList4 = this.f$1;
                    mediaControllerImplBase.customLayoutOriginal = ImmutableList.copyOf((Collection) regularImmutableList4);
                    RegularImmutableList resolveMediaButtonPreferences2 = MediaControllerImplBase.resolveMediaButtonPreferences(mediaControllerImplBase.mediaButtonPreferencesOriginal, regularImmutableList4, mediaControllerImplBase.sessionCommands, mediaControllerImplBase.intersectedPlayerCommands);
                    mediaControllerImplBase.resolvedMediaButtonPreferences = resolveMediaButtonPreferences2;
                    boolean equals2 = Objects.equals(resolveMediaButtonPreferences2, regularImmutableList3);
                    MediaController mediaController2 = mediaControllerImplBase.instance;
                    mediaController2.getClass();
                    Log.checkState(Looper.myLooper() == mediaController2.applicationHandler.getLooper());
                    MediaNotificationManager.MediaControllerListener mediaControllerListener2 = mediaController2.listener;
                    mediaControllerListener2.getClass();
                    ImmediateFuture onSetCustomLayout2 = MediaNotificationManager.MediaControllerListener.onSetCustomLayout();
                    if (!equals2) {
                        mediaControllerListener2.onMediaButtonPreferencesChanged();
                    }
                    mediaControllerImplBase.sendControllerResultWhenReady(this.f$0, onSetCustomLayout2);
                    break;
                }
                break;
        }
    }
}
