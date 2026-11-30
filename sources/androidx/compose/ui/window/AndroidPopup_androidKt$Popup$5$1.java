package androidx.compose.ui.window;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.ui.platform.AndroidFontResourceLoader;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class AndroidPopup_androidKt$Popup$5$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ PopupLayout $popupLayout;
    public /* synthetic */ Object L$0;
    public int label;

    /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ int $r8$classId;
        public static final AnonymousClass1 INSTANCE$1 = new AnonymousClass1(1, 1);
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1(1, 0);
        public static final AnonymousClass1 INSTANCE$2 = new AnonymousClass1(1, 2);
        public static final AnonymousClass1 INSTANCE$3 = new AnonymousClass1(1, 3);
        public static final AnonymousClass1 INSTANCE$4 = new AnonymousClass1(1, 4);
        public static final AnonymousClass1 INSTANCE$5 = new AnonymousClass1(1, 5);

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(int i, int i2) {
            super(i);
            this.$r8$classId = i2;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit unit = Unit.INSTANCE;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    ((Number) obj).longValue();
                    break;
                case 1:
                    KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                    ((SemanticsConfiguration) obj).set(SemanticsProperties.IsDialog, unit);
                    break;
                case 2:
                    break;
                case 3:
                    KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
                    ((SemanticsConfiguration) obj).set(SemanticsProperties.IsPopup, unit);
                    break;
                case 4:
                    break;
                default:
                    PopupLayout popupLayout = (PopupLayout) obj;
                    if (popupLayout.isAttachedToWindow()) {
                        popupLayout.updatePosition();
                        break;
                    }
                    break;
            }
            return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidPopup_androidKt$Popup$5$1(PopupLayout popupLayout, Continuation continuation) {
        super(2, continuation);
        this.$popupLayout = popupLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AndroidPopup_androidKt$Popup$5$1 androidPopup_androidKt$Popup$5$1 = new AndroidPopup_androidKt$Popup$5$1(this.$popupLayout, continuation);
        androidPopup_androidKt$Popup$5$1.L$0 = obj;
        return androidPopup_androidKt$Popup$5$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidPopup_androidKt$Popup$5$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0045 -> B:5:0x0048). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            if (JobKt.isActive(coroutineScope)) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            PopupLayout popupLayout = this.$popupLayout;
            int[] iArr = popupLayout.locationOnScreen;
            int i2 = iArr[0];
            int i3 = iArr[1];
            popupLayout.composeView.getLocationOnScreen(iArr);
            if (i2 == iArr[0] || i3 != iArr[1]) {
                popupLayout.updateParentBounds$ui_release();
            }
            if (JobKt.isActive(coroutineScope)) {
                AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
                this.L$0 = coroutineScope;
                this.label = 1;
                CoroutineContext coroutineContext = this._context;
                Intrinsics.checkNotNull(coroutineContext);
                if (coroutineContext.get(AndroidFontResourceLoader.$$INSTANCE) != null) {
                    throw new ClassCastException();
                }
                Intrinsics.checkNotNull(coroutineContext);
                if (AnchoredGroupPath.getMonotonicFrameClock(coroutineContext).withFrameNanos(anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                PopupLayout popupLayout2 = this.$popupLayout;
                int[] iArr2 = popupLayout2.locationOnScreen;
                int i22 = iArr2[0];
                int i32 = iArr2[1];
                popupLayout2.composeView.getLocationOnScreen(iArr2);
                if (i22 == iArr2[0]) {
                }
                popupLayout2.updateParentBounds$ui_release();
                if (JobKt.isActive(coroutineScope)) {
                    return Unit.INSTANCE;
                }
            }
        }
    }
}
