package androidx.media3.session;

import android.app.ForegroundServiceStartNotAllowedException;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import androidx.media3.common.util.Util;
import com.sonora.player.App;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes.dex */
public abstract class MediaButtonReceiver extends BroadcastReceiver {
    public static final String[] ACTIONS = {"android.intent.action.MEDIA_BUTTON", "androidx.media3.session.MediaLibraryService", "androidx.media3.session.MediaSessionService"};

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ComponentName componentName;
        Object createFailure;
        String message;
        if (intent == null || !Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") || !intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Log.d("MediaButtonReceiver", "Ignore unsupported intent: " + intent);
            return;
        }
        Bundle extras = intent.getExtras();
        extras.getClass();
        KeyEvent keyEvent = (KeyEvent) extras.getParcelable("android.intent.extra.KEY_EVENT");
        if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            if (Util.SDK_INT >= 26 && keyEvent.getKeyCode() != 126 && keyEvent.getKeyCode() != 85 && keyEvent.getKeyCode() != 79) {
                Log.w("MediaButtonReceiver", "Ignore key event that is not a `play` command on API 26 or above to avoid an 'ForegroundServiceDidNotStartInTimeException'");
                return;
            }
            String[] strArr = ACTIONS;
            boolean z = false;
            for (int i = 0; i < 3; i++) {
                String str = strArr[i];
                PackageManager packageManager = context.getPackageManager();
                Intent intent2 = new Intent(str);
                intent2.setPackage(context.getPackageName());
                List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent2, 0);
                if (queryIntentServices.size() == 1) {
                    ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                    componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                } else {
                    if (!queryIntentServices.isEmpty()) {
                        throw new IllegalStateException("Expected 1 service that handles " + str + ", found " + queryIntentServices.size());
                    }
                    componentName = null;
                }
                if (componentName != null) {
                    intent.setComponent(componentName);
                    try {
                        if (App.isReady() && !App.getPlayer().getQueue().isEmpty()) {
                            z = true;
                        }
                        createFailure = Boolean.valueOf(z);
                    } catch (Throwable th) {
                        createFailure = ResultKt.createFailure(th);
                    }
                    Object obj = Boolean.FALSE;
                    if (createFailure instanceof Result.Failure) {
                        createFailure = obj;
                    }
                    if (!((Boolean) createFailure).booleanValue()) {
                        androidx.media3.common.util.Log.i("MediaButtonReceiver", "onReceive(Intent) does not start the media button event target service into the foreground on app request: " + componentName.getClassName());
                        return;
                    }
                    try {
                        context.startForegroundService(intent);
                        return;
                    } catch (IllegalStateException e) {
                        if (Build.VERSION.SDK_INT < 31 || !MediaSession$Api31$$ExternalSyntheticApiModelOutline0.m638m(e)) {
                            throw e;
                        }
                        ForegroundServiceStartNotAllowedException m = MediaSession$Api31$$ExternalSyntheticApiModelOutline0.m(e);
                        StringBuilder sb = new StringBuilder("caught exception when trying to start a foreground service from the background: ");
                        message = m.getMessage();
                        sb.append(message);
                        androidx.media3.common.util.Log.e("MediaButtonReceiver", sb.toString());
                        return;
                    }
                }
            }
            throw new IllegalStateException("Could not find any Service that handles any of the actions " + Arrays.toString(strArr));
        }
    }
}
