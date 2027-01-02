package androidx.compose.foundation.text;

import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.DeleteAllCommand;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputSession;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LegacyTextFieldState$onValueChange$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ LegacyTextFieldState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LegacyTextFieldState$onValueChange$1(LegacyTextFieldState legacyTextFieldState, int i) {
        super(1);
        this.$r8$classId = i;
        this.this$0 = legacyTextFieldState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        boolean z = false;
        Unit unit = null;
        Unit unit2 = Unit.INSTANCE;
        LegacyTextFieldState legacyTextFieldState = this.this$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                TextFieldValue textFieldValue = (TextFieldValue) obj;
                String str = textFieldValue.annotatedString.text;
                AnnotatedString annotatedString = legacyTextFieldState.untransformedText;
                if (!Intrinsics.areEqual(str, annotatedString != null ? annotatedString.text : null)) {
                    legacyTextFieldState.handleState$delegate.setValue(HandleState.None);
                }
                long j = TextRange.Zero;
                legacyTextFieldState.m138setSelectionPreviewHighlightRange5zctL8(j);
                legacyTextFieldState.m137setDeletionPreviewHighlightRange5zctL8(j);
                legacyTextFieldState.onValueChangeOriginal.invoke(textFieldValue);
                RecomposeScopeImpl recomposeScopeImpl = legacyTextFieldState.recomposeScope;
                CompositionImpl compositionImpl = recomposeScopeImpl.owner;
                if (compositionImpl != null) {
                    compositionImpl.invalidate(recomposeScopeImpl, null);
                }
                return unit2;
            case 1:
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
                TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
                if (layoutResult != null) {
                    layoutResult.decorationBoxCoordinates = layoutCoordinates;
                }
                return unit2;
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                legacyTextFieldState.isInTouchMode$delegate.setValue(bool);
                return unit2;
            case 3:
                List list = (List) obj;
                if (legacyTextFieldState.getLayoutResult() != null) {
                    TextLayoutResultProxy layoutResult2 = legacyTextFieldState.getLayoutResult();
                    Intrinsics.checkNotNull(layoutResult2);
                    list.add(layoutResult2.value);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 4:
                AnnotatedString annotatedString2 = (AnnotatedString) obj;
                TextInputSession textInputSession = legacyTextFieldState.inputSession;
                LegacyTextFieldState$onValueChange$1 legacyTextFieldState$onValueChange$1 = legacyTextFieldState.onValueChange;
                if (textInputSession != null) {
                    TextFieldValue apply = legacyTextFieldState.processor.apply(CollectionsKt__CollectionsKt.listOf((Object[]) new EditCommand[]{new DeleteAllCommand(), new CommitTextCommand(annotatedString2, 1)}));
                    textInputSession.updateState(null, apply);
                    legacyTextFieldState$onValueChange$1.invoke(apply);
                    unit = unit2;
                }
                if (unit == null) {
                    String str2 = annotatedString2.text;
                    int length = str2.length();
                    legacyTextFieldState$onValueChange$1.invoke(new TextFieldValue(4, TextRangeKt.TextRange(length, length), str2));
                }
                return Boolean.TRUE;
            default:
                int i = ((ImeAction) obj).value;
                KeyboardActionRunner keyboardActionRunner = legacyTextFieldState.keyboardActionRunner;
                keyboardActionRunner.getClass();
                if (ImeAction.m541equalsimpl0(i, 7)) {
                    function1 = keyboardActionRunner.getKeyboardActions().onDone;
                } else if (ImeAction.m541equalsimpl0(i, 2)) {
                    function1 = keyboardActionRunner.getKeyboardActions().onGo;
                } else if (ImeAction.m541equalsimpl0(i, 6)) {
                    function1 = keyboardActionRunner.getKeyboardActions().onNext;
                } else if (ImeAction.m541equalsimpl0(i, 5)) {
                    function1 = keyboardActionRunner.getKeyboardActions().onPrevious;
                } else if (ImeAction.m541equalsimpl0(i, 3)) {
                    function1 = keyboardActionRunner.getKeyboardActions().onSearch;
                } else if (ImeAction.m541equalsimpl0(i, 4)) {
                    function1 = keyboardActionRunner.getKeyboardActions().onSend;
                } else {
                    if (!(ImeAction.m541equalsimpl0(i, 1) ? true : ImeAction.m541equalsimpl0(i, 0))) {
                        throw new IllegalStateException("invalid ImeAction");
                    }
                    function1 = null;
                }
                if (function1 != null) {
                    function1.invoke(keyboardActionRunner);
                    unit = unit2;
                }
                if (unit == null) {
                    keyboardActionRunner.m136defaultKeyboardActionKlQnJC8(i);
                }
                return unit2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyTextFieldState$onValueChange$1(LegacyTextFieldState legacyTextFieldState, SemanticsConfiguration semanticsConfiguration) {
        super(1);
        this.$r8$classId = 4;
        this.this$0 = legacyTextFieldState;
    }
}
