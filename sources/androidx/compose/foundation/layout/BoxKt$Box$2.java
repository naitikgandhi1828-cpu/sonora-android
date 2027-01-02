package androidx.compose.foundation.layout;

import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.foundation.lazy.LazyListInterval;
import androidx.compose.foundation.lazy.LazyListItemProviderImpl;
import androidx.compose.foundation.lazy.grid.LazyGridInterval;
import androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl;
import androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl;
import androidx.compose.foundation.lazy.layout.IntervalList$Interval;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.ModalBottomSheetDialogLayout;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.window.DialogLayout;
import androidx.compose.ui.window.PopupLayout;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Splitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class BoxKt$Box$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Object $modifier;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BoxKt$Box$2(int i, int i2, Object obj) {
        super(2);
        this.$r8$classId = i2;
        this.$modifier = obj;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj2).intValue();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                BoxKt.Box((Modifier) this.$modifier, (ComposerImpl) obj, updateChangedFlags);
                break;
            case 1:
                ((Number) obj2).intValue();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ((InfiniteTransition) this.$modifier).run$animation_core_release(updateChangedFlags2, (ComposerImpl) obj);
                break;
            case 2:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    LazyListItemProviderImpl lazyListItemProviderImpl = (LazyListItemProviderImpl) this.$modifier;
                    Splitter splitter = lazyListItemProviderImpl.intervalContent.intervals;
                    int i = this.$$changed;
                    IntervalList$Interval intervalList$Interval = splitter.get(i);
                    int i2 = i - intervalList$Interval.startIndex;
                    ((LazyListInterval) intervalList$Interval.value).item.invoke((Object) lazyListItemProviderImpl.itemScope, (Object) Integer.valueOf(i2), (Object) composerImpl, (Object) 0);
                }
                break;
            case 3:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Splitter splitter2 = ((LazyGridItemProviderImpl) this.$modifier).intervalContent.intervals;
                    int i3 = this.$$changed;
                    IntervalList$Interval intervalList$Interval2 = splitter2.get(i3);
                    ((LazyGridInterval) intervalList$Interval2.value).item.invoke((Object) LazyGridItemScopeImpl.INSTANCE, (Object) Integer.valueOf(i3 - intervalList$Interval2.startIndex), (Object) composerImpl2, (Object) 6);
                }
                break;
            case 4:
                ((Number) obj2).intValue();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                BasicTextKt.TextFieldCursorHandle((TextFieldSelectionManager) this.$modifier, (ComposerImpl) obj, updateChangedFlags3);
                break;
            case OffsetKt.Right /* 5 */:
                ((Number) obj2).intValue();
                int updateChangedFlags4 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ((ModalBottomSheetDialogLayout) this.$modifier).Content(updateChangedFlags4, (ComposerImpl) obj);
                break;
            case OffsetKt.End /* 6 */:
                ((Number) obj2).intValue();
                int updateChangedFlags5 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ((ComposeView) this.$modifier).Content(updateChangedFlags5, (ComposerImpl) obj);
                break;
            case 7:
                ((Number) obj2).intValue();
                int updateChangedFlags6 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ((DialogLayout) this.$modifier).Content(updateChangedFlags6, (ComposerImpl) obj);
                break;
            default:
                ((Number) obj2).intValue();
                int updateChangedFlags7 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ((PopupLayout) this.$modifier).Content(updateChangedFlags7, (ComposerImpl) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
