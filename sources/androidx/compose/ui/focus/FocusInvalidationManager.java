package androidx.compose.ui.focus;

import androidx.activity.OnBackPressedDispatcher$addCallback$1;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import com.sonora.player.ui.dsp.DSPHomeViewKt$GainCard$1$2$1;

/* loaded from: classes.dex */
public final class FocusInvalidationManager {
    public final MutableScatterSet focusEventNodes;
    public final MutableScatterSet focusPropertiesNodes;
    public final MutableScatterSet focusTargetNodes;
    public final MutableScatterSet focusTargetsWithInvalidatedFocusEvents;
    public final OnBackPressedDispatcher$addCallback$1 invalidateOwnerFocusState;
    public final DSPHomeViewKt$GainCard$1$2$1 onRequestApplyChangesListener;

    public FocusInvalidationManager(DSPHomeViewKt$GainCard$1$2$1 dSPHomeViewKt$GainCard$1$2$1, OnBackPressedDispatcher$addCallback$1 onBackPressedDispatcher$addCallback$1) {
        this.onRequestApplyChangesListener = dSPHomeViewKt$GainCard$1$2$1;
        this.invalidateOwnerFocusState = onBackPressedDispatcher$addCallback$1;
        int i = ScatterSetKt.$r8$clinit;
        this.focusTargetNodes = new MutableScatterSet();
        this.focusEventNodes = new MutableScatterSet();
        this.focusPropertiesNodes = new MutableScatterSet();
        this.focusTargetsWithInvalidatedFocusEvents = new MutableScatterSet();
    }

    public final boolean hasPendingInvalidation() {
        return this.focusTargetNodes.isNotEmpty() || this.focusPropertiesNodes.isNotEmpty() || this.focusEventNodes.isNotEmpty();
    }

    public final void scheduleInvalidation(MutableScatterSet mutableScatterSet, Object obj) {
        if (mutableScatterSet.add(obj) && this.focusTargetNodes._size + this.focusEventNodes._size + this.focusPropertiesNodes._size == 1) {
            this.onRequestApplyChangesListener.invoke(new OnBackPressedDispatcher$addCallback$1(0, this, FocusInvalidationManager.class, "invalidateNodes", "invalidateNodes()V", 0, 4));
        }
    }
}
