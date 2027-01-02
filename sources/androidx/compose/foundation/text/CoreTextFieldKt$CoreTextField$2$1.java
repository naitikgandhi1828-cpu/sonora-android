package androidx.compose.foundation.text;

import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material.ripple.RippleAlpha;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextInputService;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.browse.RootViewKt$RootView$4$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class CoreTextFieldKt$CoreTextField$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ImeOptions $imeOptions;
    public final /* synthetic */ TextFieldSelectionManager $manager;
    public final /* synthetic */ LegacyTextFieldState $state;
    public final /* synthetic */ TextInputService $textInputService;
    public final /* synthetic */ MutableState $writeable$delegate;
    public int label;

    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function0 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ MutableState $writeable$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(MutableState mutableState, int i) {
            super(0);
            this.$r8$classId = i;
            this.$writeable$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    Boolean bool = (Boolean) this.$writeable$delegate.getValue();
                    bool.booleanValue();
                    return bool;
                case 1:
                    return new LazyListIntervalContent((Function1) this.$writeable$delegate.getValue());
                case 2:
                    return new LazyGridIntervalContent((Function1) this.$writeable$delegate.getValue());
                case 3:
                    return (LazyLayoutItemProvider) ((Function0) this.$writeable$delegate.getValue()).invoke();
                default:
                    return (RippleAlpha) this.$writeable$delegate.getValue();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$2$1(LegacyTextFieldState legacyTextFieldState, MutableState mutableState, TextInputService textInputService, TextFieldSelectionManager textFieldSelectionManager, ImeOptions imeOptions, Continuation continuation) {
        super(2, continuation);
        this.$state = legacyTextFieldState;
        this.$writeable$delegate = mutableState;
        this.$textInputService = textInputService;
        this.$manager = textFieldSelectionManager;
        this.$imeOptions = imeOptions;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoreTextFieldKt$CoreTextField$2$1(this.$state, this.$writeable$delegate, this.$textInputService, this.$manager, this.$imeOptions, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CoreTextFieldKt$CoreTextField$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        LegacyTextFieldState legacyTextFieldState = this.$state;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConnectionPool snapshotFlow = AnchoredGroupPath.snapshotFlow(new AnonymousClass1(this.$writeable$delegate, 0));
                RootViewKt$RootView$4$1.AnonymousClass2 anonymousClass2 = new RootViewKt$RootView$4$1.AnonymousClass2(legacyTextFieldState, this.$textInputService, this.$manager, this.$imeOptions, 2);
                this.label = 1;
                if (snapshotFlow.collect(anonymousClass2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BasicTextKt.access$endInputSession(legacyTextFieldState);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            BasicTextKt.access$endInputSession(legacyTextFieldState);
            throw th;
        }
    }
}
