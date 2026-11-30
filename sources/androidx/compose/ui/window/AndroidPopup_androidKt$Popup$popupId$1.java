package androidx.compose.ui.window;

import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class AndroidPopup_androidKt$Popup$popupId$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public static final AndroidPopup_androidKt$Popup$popupId$1 INSTANCE$1 = new AndroidPopup_androidKt$Popup$popupId$1(0, 1);
    public static final AndroidPopup_androidKt$Popup$popupId$1 INSTANCE$2 = new AndroidPopup_androidKt$Popup$popupId$1(0, 2);
    public static final AndroidPopup_androidKt$Popup$popupId$1 INSTANCE = new AndroidPopup_androidKt$Popup$popupId$1(0, 0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AndroidPopup_androidKt$Popup$popupId$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
        }
        return UUID.randomUUID();
    }
}
