package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.saveable.SaveableStateHolder;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LazySaveableStateHolder$Companion$saver$1 extends Lambda implements Function2 {
    public static final LazySaveableStateHolder$Companion$saver$1 INSTANCE = new LazySaveableStateHolder$Companion$saver$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LazySaveableStateHolder lazySaveableStateHolder = (LazySaveableStateHolder) obj2;
        SaveableStateHolder saveableStateHolder = (SaveableStateHolder) lazySaveableStateHolder.wrappedHolder$delegate.getValue();
        if (saveableStateHolder != null) {
            Iterator it = lazySaveableStateHolder.previouslyComposedKeys.iterator();
            while (it.hasNext()) {
                saveableStateHolder.removeState(it.next());
            }
        }
        Map performSave = lazySaveableStateHolder.wrappedRegistry.performSave();
        if (performSave.isEmpty()) {
            return null;
        }
        return performSave;
    }
}
