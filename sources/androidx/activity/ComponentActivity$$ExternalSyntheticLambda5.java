package androidx.activity;

import android.window.OnBackInvokedDispatcher;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.MutableState;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import coil.decode.BitmapFactoryDecoder$$ExternalSyntheticLambda0;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveAuthHostKt$WhenMappings;
import com.sonora.player.drive.DriveConsentRequest;
import com.sonora.player.drive.GoogleDriveAuth;
import com.sonora.player.drive.GoogleDriveAuth$consentScreenBack$1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final /* synthetic */ class ComponentActivity$$ExternalSyntheticLambda5 implements LifecycleEventObserver {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ComponentActivity$$ExternalSyntheticLambda5(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                OnBackPressedDispatcher onBackPressedDispatcher = (OnBackPressedDispatcher) this.f$0;
                ComponentActivity componentActivity = (ComponentActivity) this.f$1;
                if (event == Lifecycle.Event.ON_CREATE) {
                    OnBackInvokedDispatcher invoker = ComponentActivity.Api33Impl.INSTANCE.getOnBackInvokedDispatcher(componentActivity);
                    Intrinsics.checkNotNullParameter(invoker, "invoker");
                    onBackPressedDispatcher.invokedDispatcher = invoker;
                    onBackPressedDispatcher.updateBackInvokedCallbackState(onBackPressedDispatcher.hasEnabledCallbacks);
                    break;
                }
                break;
            case 1:
                if (event == ((Lifecycle.Event) this.f$0)) {
                    ((Function0) ((MutableState) this.f$1).getValue()).invoke();
                    break;
                }
                break;
            default:
                int i = DriveAuthHostKt$WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
                GoogleDriveAuth googleDriveAuth = (GoogleDriveAuth) this.f$0;
                if (i == 1) {
                    DriveConsentRequest pendingConsent = googleDriveAuth.getPendingConsent();
                    if (pendingConsent != null && pendingConsent.claimed) {
                        pendingConsent.leftScreen = true;
                        break;
                    }
                } else if (i == 2) {
                    BitmapFactoryDecoder$$ExternalSyntheticLambda0 bitmapFactoryDecoder$$ExternalSyntheticLambda0 = new BitmapFactoryDecoder$$ExternalSyntheticLambda0(3, (Lifecycle) this.f$1);
                    DriveConsentRequest pendingConsent2 = googleDriveAuth.getPendingConsent();
                    if (pendingConsent2 != null && pendingConsent2.claimed && pendingConsent2.leftScreen) {
                        JobKt.launch$default(googleDriveAuth.scope, null, null, new GoogleDriveAuth$consentScreenBack$1(pendingConsent2, bitmapFactoryDecoder$$ExternalSyntheticLambda0, null), 3);
                        break;
                    }
                }
                break;
        }
    }
}
