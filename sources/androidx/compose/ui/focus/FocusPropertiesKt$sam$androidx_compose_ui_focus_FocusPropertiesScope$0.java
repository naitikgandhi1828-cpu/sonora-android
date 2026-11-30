package androidx.compose.ui.focus;

import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;

/* loaded from: classes.dex */
public final /* synthetic */ class FocusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0 implements FunctionAdapter {
    public final boolean equals(Object obj) {
        if (!(obj instanceof FocusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0) || !(obj instanceof FunctionAdapter)) {
            return false;
        }
        return FocusRequester$focus$1.INSTANCE$1.equals(((FunctionAdapter) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return FocusRequester$focus$1.INSTANCE$1;
    }

    public final int hashCode() {
        return FocusRequester$focus$1.INSTANCE$1.hashCode();
    }
}
