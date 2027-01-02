package androidx.compose.ui.window;

import androidx.compose.foundation.contextmenu.ContextMenuColors;
import androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.platform.AndroidUriHandler;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.DensityKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class AndroidDialog_androidKt$Dialog$3 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Object $content;
    public final /* synthetic */ Object $onDismissRequest;
    public final /* synthetic */ Object $properties;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidDialog_androidKt$Dialog$3(ComposableLambdaImpl composableLambdaImpl, Object obj, Object obj2, int i) {
        super(2);
        this.$r8$classId = 5;
        this.$content = composableLambdaImpl;
        this.$onDismissRequest = obj;
        this.$properties = obj2;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj2).intValue();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.$content;
                MathKt.Dialog((Function0) this.$onDismissRequest, (DialogProperties) this.$properties, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags);
                break;
            case 1:
                ((Number) obj2).intValue();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl2 = (ComposableLambdaImpl) this.$content;
                ContextMenuUi_androidKt.ContextMenuColumn((ContextMenuColors) this.$onDismissRequest, (Modifier) this.$properties, composableLambdaImpl2, (ComposerImpl) obj, updateChangedFlags2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl3 = (ComposableLambdaImpl) this.$content;
                ((LazySaveableStateHolder) this.$onDismissRequest).SaveableStateProvider(this.$properties, composableLambdaImpl3, (ComposerImpl) obj, updateChangedFlags3);
                break;
            case 3:
                ((Number) obj2).intValue();
                int updateChangedFlags4 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.$properties;
                ComposableLambdaImpl composableLambdaImpl4 = (ComposableLambdaImpl) this.$content;
                BasicTextKt.CoreTextFieldRootBox((Modifier) this.$onDismissRequest, textFieldSelectionManager, composableLambdaImpl4, (ComposerImpl) obj, updateChangedFlags4);
                break;
            case 4:
                ((Number) obj2).intValue();
                int updateChangedFlags5 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                Alignment alignment = (Alignment) this.$properties;
                ComposableLambdaImpl composableLambdaImpl5 = (ComposableLambdaImpl) this.$content;
                SimpleLayoutKt.HandlePopup((OffsetProvider) this.$onDismissRequest, alignment, composableLambdaImpl5, (ComposerImpl) obj, updateChangedFlags5);
                break;
            case OffsetKt.Right /* 5 */:
                ((Number) obj2).intValue();
                int updateChangedFlags6 = AnchoredGroupPath.updateChangedFlags(this.$$changed) | 1;
                Object obj3 = this.$onDismissRequest;
                Object obj4 = this.$properties;
                ((ComposableLambdaImpl) this.$content).invoke(obj3, obj4, (ComposerImpl) obj, updateChangedFlags6);
                break;
            case OffsetKt.End /* 6 */:
                ((Number) obj2).intValue();
                int updateChangedFlags7 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl6 = (ComposableLambdaImpl) this.$content;
                ((SaveableStateHolderImpl) this.$onDismissRequest).SaveableStateProvider(this.$properties, composableLambdaImpl6, (ComposerImpl) obj, updateChangedFlags7);
                break;
            case 7:
                ((Number) obj2).intValue();
                int updateChangedFlags8 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                Function2 function2 = (Function2) this.$content;
                LayoutIdKt.SubcomposeLayout((SubcomposeLayoutState) this.$onDismissRequest, (Modifier) this.$properties, function2, (ComposerImpl) obj, updateChangedFlags8);
                break;
            case 8:
                ((Number) obj2).intValue();
                int updateChangedFlags9 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                CompositionLocalsKt.ProvideCommonCompositionLocals((Owner) this.$onDismissRequest, (AndroidUriHandler) this.$properties, (ComposableLambdaImpl) this.$content, (ComposerImpl) obj, updateChangedFlags9);
                break;
            default:
                ((Number) obj2).intValue();
                int updateChangedFlags10 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                Function0 function0 = (Function0) this.$onDismissRequest;
                DensityKt.LifecycleEventEffect((Lifecycle.Event) this.$properties, (LifecycleOwner) this.$content, function0, (ComposerImpl) obj, updateChangedFlags10);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidDialog_androidKt$Dialog$3(Lifecycle.Event event, LifecycleOwner lifecycleOwner, Function0 function0, int i) {
        super(2);
        this.$r8$classId = 9;
        this.$properties = event;
        this.$content = lifecycleOwner;
        this.$onDismissRequest = function0;
        this.$$changed = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AndroidDialog_androidKt$Dialog$3(Object obj, Object obj2, Function2 function2, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$onDismissRequest = obj;
        this.$properties = obj2;
        this.$content = function2;
        this.$$changed = i;
    }
}
