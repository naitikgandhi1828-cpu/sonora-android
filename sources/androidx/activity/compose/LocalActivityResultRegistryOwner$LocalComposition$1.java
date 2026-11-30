package androidx.activity.compose;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LocalActivityResultRegistryOwner$LocalComposition$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public static final LocalActivityResultRegistryOwner$LocalComposition$1 INSTANCE$1 = new LocalActivityResultRegistryOwner$LocalComposition$1(0, 1);
    public static final LocalActivityResultRegistryOwner$LocalComposition$1 INSTANCE = new LocalActivityResultRegistryOwner$LocalComposition$1(0, 0);
    public static final LocalActivityResultRegistryOwner$LocalComposition$1 INSTANCE$2 = new LocalActivityResultRegistryOwner$LocalComposition$1(0, 2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LocalActivityResultRegistryOwner$LocalComposition$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return null;
            case 1:
                return UUID.randomUUID().toString();
            default:
                return null;
        }
    }
}
