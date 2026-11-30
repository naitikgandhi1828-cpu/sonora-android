package androidx.compose.runtime.saveable;

import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.ui.util.MathHelpersKt;
import coil.ImageLoader$Builder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import okio.Okio;

/* loaded from: classes.dex */
public final class SaveableStateRegistryImpl implements SaveableStateRegistry {
    public final Lambda canBeSaved;
    public final LinkedHashMap restored;
    public final LinkedHashMap valueProviders;

    /* JADX WARN: Multi-variable type inference failed */
    public SaveableStateRegistryImpl(Map map, Function1 function1) {
        this.canBeSaved = (Lambda) function1;
        this.restored = map != null ? MapsKt__MapsKt.toMutableMap(map) : new LinkedHashMap();
        this.valueProviders = new LinkedHashMap();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final boolean canBeSaved(Object obj) {
        return ((Boolean) this.canBeSaved.invoke(obj)).booleanValue();
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final Object consumeRestored(String str) {
        LinkedHashMap linkedHashMap = this.restored;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }

    public final Map performSave() {
        LinkedHashMap mutableMap = MapsKt__MapsKt.toMutableMap(this.restored);
        for (Map.Entry entry : this.valueProviders.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object invoke = ((Function0) list.get(0)).invoke();
                if (invoke == null) {
                    continue;
                } else {
                    if (!canBeSaved(invoke)) {
                        throw new IllegalStateException(MathHelpersKt.generateCannotBeSavedErrorMessage(invoke).toString());
                    }
                    mutableMap.put(str, CollectionsKt__CollectionsKt.arrayListOf(invoke));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    Object invoke2 = ((Function0) list.get(i)).invoke();
                    if (invoke2 != null && !canBeSaved(invoke2)) {
                        throw new IllegalStateException(MathHelpersKt.generateCannotBeSavedErrorMessage(invoke2).toString());
                    }
                    arrayList.add(invoke2);
                }
                mutableMap.put(str, arrayList);
            }
        }
        return mutableMap;
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final ImageLoader$Builder registerProvider(String str, Pending$keyMap$2 pending$keyMap$2) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Okio.isWhitespace(str.charAt(i))) {
                LinkedHashMap linkedHashMap = this.valueProviders;
                Object obj = linkedHashMap.get(str);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(str, obj);
                }
                ((List) obj).add(pending$keyMap$2);
                return new ImageLoader$Builder(this, str, pending$keyMap$2);
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }
}
