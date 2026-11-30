package androidx.compose.runtime.saveable;

import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SaverKt$AutoSaver$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public static final SaverKt$AutoSaver$1 INSTANCE$1 = new SaverKt$AutoSaver$1(2, 1);
    public static final SaverKt$AutoSaver$1 INSTANCE = new SaverKt$AutoSaver$1(2, 0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SaverKt$AutoSaver$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return obj2;
            default:
                SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) obj2;
                LinkedHashMap mutableMap = MapsKt__MapsKt.toMutableMap(saveableStateHolderImpl.savedStates);
                for (SaveableStateHolderImpl.RegistryHolder registryHolder : saveableStateHolderImpl.registryHolders.values()) {
                    if (registryHolder.shouldSave) {
                        Map performSave = registryHolder.registry.performSave();
                        boolean isEmpty = performSave.isEmpty();
                        Object obj3 = registryHolder.key;
                        if (isEmpty) {
                            mutableMap.remove(obj3);
                        } else {
                            mutableMap.put(obj3, performSave);
                        }
                    }
                }
                if (mutableMap.isEmpty()) {
                    return null;
                }
                return mutableMap;
        }
    }
}
