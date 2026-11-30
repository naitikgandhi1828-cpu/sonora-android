package androidx.activity.compose;

import androidx.activity.Cancellable;
import androidx.activity.result.ActivityResultRegistry$register$3;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.ModalBottomSheetDialogWrapper;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.ui.platform.DisposableSaveableStateRegistry;
import androidx.compose.ui.window.DialogWrapper;
import androidx.compose.ui.window.PopupLayout;
import androidx.lifecycle.Lifecycle;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.ui.browse.PlayerTransition;
import com.sonora.player.ui.browse.TabLifecycleOwner;
import java.util.Iterator;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1 implements DisposableEffectResult {
    public final /* synthetic */ Object $backCallback$inlined;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1(int i, Object obj) {
        this.$r8$classId = i;
        this.$backCallback$inlined = obj;
    }

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        Unit unit;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Iterator it = ((BackHandlerKt$BackHandler$backCallback$1$1) this.$backCallback$inlined).cancellables.iterator();
                while (it.hasNext()) {
                    ((Cancellable) it.next()).cancel();
                }
                return;
            case 1:
                ActivityResultRegistry$register$3 activityResultRegistry$register$3 = ((ActivityResultLauncherHolder) this.$backCallback$inlined).launcher;
                if (activityResultRegistry$register$3 != null) {
                    activityResultRegistry$register$3.unregister();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    throw new IllegalStateException("Launcher has not been initialized");
                }
                return;
            case 2:
                ((LazyLayoutItemContentFactory.CachedItemContent) this.$backCallback$inlined)._content = null;
                return;
            case 3:
                ((LazyLayoutPrefetchState) this.$backCallback$inlined).prefetchHandleProvider = null;
                return;
            case 4:
                LazyLayoutPinnableItem lazyLayoutPinnableItem = (LazyLayoutPinnableItem) this.$backCallback$inlined;
                int intValue = lazyLayoutPinnableItem.pinsCount$delegate.getIntValue();
                for (int i = 0; i < intValue; i++) {
                    lazyLayoutPinnableItem.release();
                }
                return;
            case OffsetKt.Right /* 5 */:
                ((TextFieldSelectionManager) this.$backCallback$inlined).hideSelectionToolbar$foundation_release();
                return;
            case OffsetKt.End /* 6 */:
                SelectionManager selectionManager = (SelectionManager) this.$backCallback$inlined;
                selectionManager.onRelease();
                selectionManager.hasFocus$delegate.setValue(Boolean.FALSE);
                return;
            case 7:
                ModalBottomSheetDialogWrapper modalBottomSheetDialogWrapper = (ModalBottomSheetDialogWrapper) this.$backCallback$inlined;
                modalBottomSheetDialogWrapper.dismiss();
                modalBottomSheetDialogWrapper.dialogLayout.disposeComposition();
                return;
            case 8:
                ((DisposableSaveableStateRegistry) this.$backCallback$inlined).onDispose.invoke();
                return;
            case OffsetKt.Start /* 9 */:
                DialogWrapper dialogWrapper = (DialogWrapper) this.$backCallback$inlined;
                dialogWrapper.dismiss();
                dialogWrapper.dialogLayout.disposeComposition();
                return;
            case OffsetKt.Left /* 10 */:
                PopupLayout popupLayout = (PopupLayout) this.$backCallback$inlined;
                popupLayout.disposeComposition();
                popupLayout.getClass();
                Lifecycle.set(popupLayout, null);
                popupLayout.windowManager.removeViewImmediate(popupLayout);
                return;
            case 11:
                ((PlayerTransition) this.$backCallback$inlined).endFlight();
                return;
            case 12:
                ((TabLifecycleOwner) this.$backCallback$inlined).follow(Lifecycle.State.DESTROYED, false);
                return;
            default:
                PlayerController playerController = (PlayerController) this.$backCallback$inlined;
                playerController.visualizerViewers = Math.max(0, playerController.visualizerViewers - 1);
                playerController.updateMeterTap();
                return;
        }
    }
}
