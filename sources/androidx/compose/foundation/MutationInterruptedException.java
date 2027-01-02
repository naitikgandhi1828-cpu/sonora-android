package androidx.compose.foundation;

import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.input.pointer.PointerType;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class MutationInterruptedException extends CancellationException {
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MutationInterruptedException(String str, int i) {
        super(str);
        this.$r8$classId = i;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 1:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 2:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 3:
                setStackTrace(Actual_jvmKt.EmptyStackTraceElements);
                break;
            case 4:
                setStackTrace(PointerType.EmptyStackTraceElements);
                break;
            default:
                setStackTrace(new StackTraceElement[0]);
                break;
        }
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutationInterruptedException() {
        super("The coroutine scope left the composition");
        this.$r8$classId = 2;
    }
}
