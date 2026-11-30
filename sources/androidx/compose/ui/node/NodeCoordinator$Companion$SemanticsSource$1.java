package androidx.compose.ui.node;

import androidx.compose.ui.modifier.ModifierLocalReadScope;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final class NodeCoordinator$Companion$SemanticsSource$1 implements ModifierLocalReadScope {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NodeCoordinator$Companion$SemanticsSource$1(int i) {
        this.$r8$classId = i;
    }

    /* renamed from: entityType-OLwlOKw, reason: not valid java name */
    public int m472entityTypeOLwlOKw() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return 8;
            default:
                return 16;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.ui.modifier.ModifierLocalReadScope
    public Object getCurrent(ProvidableModifierLocal providableModifierLocal) {
        return providableModifierLocal.defaultFactory.invoke();
    }
}
