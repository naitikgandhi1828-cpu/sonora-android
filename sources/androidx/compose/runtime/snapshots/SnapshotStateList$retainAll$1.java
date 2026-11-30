package androidx.compose.runtime.snapshots;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SnapshotStateList$retainAll$1 extends Lambda implements Function1 {
    public final /* synthetic */ Collection $elements;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SnapshotStateList$retainAll$1(int i, Collection collection) {
        super(1);
        this.$r8$classId = i;
        this.$elements = collection;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
        }
        return Boolean.valueOf(this.$elements.contains(obj));
    }
}
