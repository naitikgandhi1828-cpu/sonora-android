package com.sonora.player;

import android.R;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.EdgeToEdgeApi28;
import androidx.activity.EdgeToEdgeApi29;
import androidx.activity.EdgeToEdgeApi30;
import androidx.activity.SystemBarStyle;
import androidx.activity.SystemBarStyle$Companion$auto$1;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.unit.DensityKt;
import androidx.lifecycle.Lifecycle;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.browse.StorageGate;
import com.sonora.player.ui.common.Toasts;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class MainActivity extends ComponentActivity {
    public static final /* synthetic */ int $r8$clinit = 0;

    public static void openSharedSong(Intent intent) {
        Uri data;
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.VIEW") && (data = intent.getData()) != null && (intent.getFlags() & 1048576) == 0) {
            StorageGate storageGate = StorageGate.INSTANCE;
            StorageGate.refresh();
            if (StorageGate.getGranted()) {
                JobKt.launch$default(App.scope, null, null, new MainActivity$openSharedSong$1(data, null), 3);
            } else {
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = Toasts.current$delegate;
                Toasts.show(5000L, "Sonora needs “All files access” before it can add songs. See the Library tab.", "exclamationmark.triangle");
            }
        }
    }

    public final void KeepScreenAwake(int i, ComposerImpl composerImpl) {
        int i2;
        composerImpl.startRestartGroup(-1873328666);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            AppSettings appSettings = player.settings;
            boolean z = appSettings.getKeepScreenAwake() && !appSettings.getBatterySaverActive() && player.getPlayingState();
            Boolean valueOf = Boolean.valueOf(z);
            composerImpl.startReplaceGroup(-1951184748);
            boolean changed = composerImpl.changed(z) | ((i2 & 14) == 4);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changed || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new MainActivity$$ExternalSyntheticLambda0(0, this, z);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            AnchoredGroupPath.DisposableEffect(valueOf, (Function1) rememberedValue, composerImpl);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivity$$ExternalSyntheticLambda1(i, 0, this);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i = 0;
        int i2 = EdgeToEdge.DefaultLightScrim;
        SystemBarStyle$Companion$auto$1 systemBarStyle$Companion$auto$1 = SystemBarStyle$Companion$auto$1.INSTANCE;
        SystemBarStyle systemBarStyle = new SystemBarStyle(0, 0, systemBarStyle$Companion$auto$1);
        SystemBarStyle systemBarStyle2 = new SystemBarStyle(EdgeToEdge.DefaultLightScrim, EdgeToEdge.DefaultDarkScrim, systemBarStyle$Companion$auto$1);
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        Resources resources = decorView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "view.resources");
        boolean booleanValue = ((Boolean) systemBarStyle$Companion$auto$1.invoke(resources)).booleanValue();
        Resources resources2 = decorView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "view.resources");
        boolean booleanValue2 = ((Boolean) systemBarStyle$Companion$auto$1.invoke(resources2)).booleanValue();
        EdgeToEdgeApi28 edgeToEdgeApi30 = Build.VERSION.SDK_INT >= 30 ? new EdgeToEdgeApi30() : new EdgeToEdgeApi29();
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "window");
        edgeToEdgeApi30.setUp(systemBarStyle, systemBarStyle2, window, decorView, booleanValue, booleanValue2);
        Window window2 = getWindow();
        Intrinsics.checkNotNullExpressionValue(window2, "window");
        edgeToEdgeApi30.adjustLayoutInDisplayCutoutMode(window2);
        super.onCreate(bundle);
        setVolumeControlStream(3);
        ComposableLambdaImpl composableLambdaImpl = new ComposableLambdaImpl(-1619956990, new MainActivity$onCreate$1(this, i), true);
        ViewGroup.LayoutParams layoutParams = ComponentActivityKt.DefaultActivityContentLayoutParams;
        View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.setParentCompositionContext(null);
            composeView.setContent(composableLambdaImpl);
        } else {
            ComposeView composeView2 = new ComposeView(this);
            composeView2.setParentCompositionContext(null);
            composeView2.setContent(composableLambdaImpl);
            View decorView2 = getWindow().getDecorView();
            if (Lifecycle.get(decorView2) == null) {
                Lifecycle.set(decorView2, this);
            }
            if (Lifecycle.m616get(decorView2) == null) {
                decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
            }
            if (DensityKt.get(decorView2) == null) {
                decorView2.setTag(R.id.view_tree_saved_state_registry_owner, this);
            }
            setContentView(composeView2, ComponentActivityKt.DefaultActivityContentLayoutParams);
        }
        JobKt.launch$default(App.scope, null, null, new MainActivity$onCreate$2(2, null), 3);
        if (bundle == null) {
            openSharedSong(getIntent());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        openSharedSong(intent);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        StorageGate storageGate = StorageGate.INSTANCE;
        StorageGate.refresh();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        App.getPlayer().persistNow();
        App.getLibrary().save();
    }
}
