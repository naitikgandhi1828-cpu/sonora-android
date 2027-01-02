package androidx.compose.foundation;

import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.contextmenu.ContextMenuColors;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextStyle;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class CanvasKt$Canvas$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Object $modifier;
    public final /* synthetic */ Object $onDraw;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasKt$Canvas$1(int i, LazyLayoutItemProvider lazyLayoutItemProvider, Object obj) {
        super(2);
        this.$r8$classId = 3;
        this.$modifier = lazyLayoutItemProvider;
        this.$$changed = i;
        this.$onDraw = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj2).intValue();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ImageKt.Canvas((Modifier) this.$modifier, (Function1) this.$onDraw, (ComposerImpl) obj, updateChangedFlags);
                break;
            case 1:
                ((Number) obj2).intValue();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ((Transition) this.$modifier).animateTo$animation_core_release(this.$onDraw, (ComposerImpl) obj, updateChangedFlags2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ((ContextMenuScope) this.$modifier).Content$foundation_release((ContextMenuColors) this.$onDraw, (ComposerImpl) obj, updateChangedFlags3);
                break;
            case 3:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ((LazyLayoutItemProvider) this.$modifier).Item(this.$$changed, this.$onDraw, composerImpl, 0);
                }
                break;
            case 4:
                ((Number) obj2).intValue();
                int updateChangedFlags4 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                BasicTextKt.ContextMenuArea((TextFieldSelectionManager) this.$modifier, (ComposableLambdaImpl) this.$onDraw, (ComposerImpl) obj, updateChangedFlags4);
                break;
            case OffsetKt.Right /* 5 */:
                ((Number) obj2).intValue();
                int updateChangedFlags5 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                BasicTextKt.ContextMenuArea((SelectionManager) this.$modifier, (ComposableLambdaImpl) this.$onDraw, (ComposerImpl) obj, updateChangedFlags5);
                break;
            case OffsetKt.End /* 6 */:
                ((Number) obj2).intValue();
                int updateChangedFlags6 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.$onDraw;
                TextKt.ProvideTextStyle((TextStyle) this.$modifier, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags6);
                break;
            case 7:
                ((Number) obj2).intValue();
                ProvidedValue[] providedValueArr = (ProvidedValue[]) this.$modifier;
                ProvidedValue[] providedValueArr2 = (ProvidedValue[]) Arrays.copyOf(providedValueArr, providedValueArr.length);
                int updateChangedFlags7 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                AnchoredGroupPath.CompositionLocalProvider(providedValueArr2, (Function2) this.$onDraw, (ComposerImpl) obj, updateChangedFlags7);
                break;
            case 8:
                ((Number) obj2).intValue();
                int updateChangedFlags8 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                AnchoredGroupPath.CompositionLocalProvider((ProvidedValue) this.$modifier, (Function2) this.$onDraw, (ComposerImpl) obj, updateChangedFlags8);
                break;
            case OffsetKt.Start /* 9 */:
                ((Number) obj2).intValue();
                int updateChangedFlags9 = AnchoredGroupPath.updateChangedFlags(this.$$changed) | 1;
                ((ComposableLambdaImpl) this.$modifier).invoke(this.$onDraw, (ComposerImpl) obj, updateChangedFlags9);
                break;
            default:
                ((Number) obj2).intValue();
                int updateChangedFlags10 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                AndroidCompositionLocals_androidKt.ProvideAndroidCompositionLocals((AndroidComposeView) this.$modifier, (ComposableLambdaImpl) this.$onDraw, (ComposerImpl) obj, updateChangedFlags10);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CanvasKt$Canvas$1(Object obj, Object obj2, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$modifier = obj;
        this.$onDraw = obj2;
        this.$$changed = i;
    }
}
