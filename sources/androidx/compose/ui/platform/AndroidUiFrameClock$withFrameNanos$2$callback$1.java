package androidx.compose.ui.platform;

import android.view.Choreographer;
import androidx.compose.runtime.DefaultChoreographerFrameClock;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes.dex */
public final class AndroidUiFrameClock$withFrameNanos$2$callback$1 implements Choreographer.FrameCallback {
    public final /* synthetic */ CancellableContinuationImpl $co;
    public final /* synthetic */ Function1 $onFrame;
    public final /* synthetic */ int $r8$classId = 1;

    public AndroidUiFrameClock$withFrameNanos$2$callback$1(Function1 function1, CancellableContinuationImpl cancellableContinuationImpl) {
        this.$co = cancellableContinuationImpl;
        this.$onFrame = function1;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object createFailure;
        Object createFailure2;
        CancellableContinuationImpl cancellableContinuationImpl = this.$co;
        Function1 function1 = this.$onFrame;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                try {
                    createFailure = function1.invoke(Long.valueOf(j));
                } catch (Throwable th) {
                    createFailure = ResultKt.createFailure(th);
                }
                cancellableContinuationImpl.resumeWith(createFailure);
                break;
            default:
                DefaultChoreographerFrameClock defaultChoreographerFrameClock = DefaultChoreographerFrameClock.INSTANCE;
                try {
                    createFailure2 = function1.invoke(Long.valueOf(j));
                } catch (Throwable th2) {
                    createFailure2 = ResultKt.createFailure(th2);
                }
                cancellableContinuationImpl.resumeWith(createFailure2);
                break;
        }
    }

    public AndroidUiFrameClock$withFrameNanos$2$callback$1(CancellableContinuationImpl cancellableContinuationImpl, AndroidUiFrameClock androidUiFrameClock, Function1 function1) {
        this.$co = cancellableContinuationImpl;
        this.$onFrame = function1;
    }
}
