package androidx.compose.runtime.saveable;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SaverKt$AutoSaver$2 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final SaverKt$AutoSaver$2 INSTANCE$1 = new SaverKt$AutoSaver$2(1, 1);
    public static final SaverKt$AutoSaver$2 INSTANCE = new SaverKt$AutoSaver$2(1, 0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SaverKt$AutoSaver$2(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return obj;
            default:
                return new SaveableStateHolderImpl((Map) obj);
        }
    }
}
