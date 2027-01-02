package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.contextmenu.ContextMenuPopupPositionProvider;
import androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.window.DialogProperties;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty0;

/* loaded from: classes.dex */
public final class MaterialThemeKt$MaterialTheme$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Object $colorScheme;
    public final /* synthetic */ Function $content;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $shapes;
    public final /* synthetic */ Object $typography;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MaterialThemeKt$MaterialTheme$2(ContextMenuPopupPositionProvider contextMenuPopupPositionProvider, Function0 function0, Modifier modifier, Function1 function1, int i) {
        super(2);
        this.$r8$classId = 1;
        this.$colorScheme = contextMenuPopupPositionProvider;
        this.$shapes = function0;
        this.$typography = modifier;
        this.$content = (Lambda) function1;
        this.$$changed = i;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj2).intValue();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.$content;
                MaterialThemeKt.MaterialTheme((ColorScheme) this.$colorScheme, (Shapes) this.$shapes, (Typography) this.$typography, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags);
                break;
            case 1:
                ((Number) obj2).intValue();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ?? r3 = (Lambda) this.$content;
                ContextMenuUi_androidKt.ContextMenuPopup((ContextMenuPopupPositionProvider) this.$colorScheme, (Function0) this.$shapes, (Modifier) this.$typography, r3, (ComposerImpl) obj, updateChangedFlags2);
                break;
            case 2:
                ((Number) obj2).intValue();
                LazyLayoutKt.LazyLayout((KProperty0) this.$colorScheme, (Modifier) this.$shapes, (LazyLayoutPrefetchState) this.$typography, (Function2) this.$content, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.$$changed | 1));
                break;
            case 3:
                ((Number) obj2).intValue();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl2 = (ComposableLambdaImpl) this.$content;
                SimpleLayoutKt.SelectionContainer((Modifier) this.$colorScheme, (Selection) this.$shapes, (Function1) this.$typography, composableLambdaImpl2, (ComposerImpl) obj, updateChangedFlags3);
                break;
            case 4:
                ((Number) obj2).intValue();
                int updateChangedFlags4 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl3 = (ComposableLambdaImpl) this.$content;
                AlertDialogKt.BasicAlertDialog((Function0) this.$colorScheme, (Modifier) this.$shapes, (DialogProperties) this.$typography, composableLambdaImpl3, (ComposerImpl) obj, updateChangedFlags4);
                break;
            default:
                ((Number) obj2).intValue();
                int updateChangedFlags5 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl4 = (ComposableLambdaImpl) this.$content;
                DividerKt.ModalBottomSheetDialog((Function0) this.$colorScheme, (ModalBottomSheetProperties) this.$shapes, (Animatable) this.$typography, composableLambdaImpl4, (ComposerImpl) obj, updateChangedFlags5);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MaterialThemeKt$MaterialTheme$2(Object obj, Object obj2, Object obj3, Function2 function2, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$colorScheme = obj;
        this.$shapes = obj2;
        this.$typography = obj3;
        this.$content = function2;
        this.$$changed = i;
    }
}
