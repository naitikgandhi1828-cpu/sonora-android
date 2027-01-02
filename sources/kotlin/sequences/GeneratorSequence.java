package kotlin.sequences;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class GeneratorSequence implements Sequence {
    public final /* synthetic */ int $r8$classId = 0;
    public final Lambda getInitialValue;
    public final Object getNextValue;

    /* JADX WARN: Multi-variable type inference failed */
    public GeneratorSequence(Sequence sequence, Function1 function1) {
        this.getNextValue = sequence;
        this.getInitialValue = (Lambda) function1;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new GeneratorSequence$iterator$1(this);
            default:
                return new TransformingSequence$iterator$1(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GeneratorSequence(Function0 function0, Function1 function1) {
        this.getInitialValue = (Lambda) function0;
        this.getNextValue = function1;
    }
}
