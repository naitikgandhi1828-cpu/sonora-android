package kotlin.jvm.internal;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.Function;
import kotlin.jvm.internal.CallableReference;
import kotlin.reflect.KCallable;

/* loaded from: classes.dex */
public class FunctionReferenceImpl extends CallableReference implements FunctionBase, KCallable, Function {
    public final int arity;
    public final int flags;

    public FunctionReferenceImpl(int i, Class cls, String str, String str2, int i2) {
        this(i, i2, cls, CallableReference.NoReceiver.INSTANCE, str, str2);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KCallable computeReflected() {
        Reflection.factory.getClass();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.reflect.KCallable] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReferenceImpl) {
            FunctionReferenceImpl functionReferenceImpl = (FunctionReferenceImpl) obj;
            return this.name.equals(functionReferenceImpl.name) && this.signature.equals(functionReferenceImpl.signature) && this.flags == functionReferenceImpl.flags && this.arity == functionReferenceImpl.arity && Intrinsics.areEqual(this.receiver, functionReferenceImpl.receiver) && getOwner().equals(functionReferenceImpl.getOwner());
        }
        if (!(obj instanceof FunctionReferenceImpl)) {
            return false;
        }
        ?? r0 = this.reflected;
        if (r0 == 0) {
            computeReflected();
            this.reflected = this;
        } else {
            this = r0;
        }
        return obj.equals(this);
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public final int getArity() {
        return this.arity;
    }

    public final int hashCode() {
        getOwner();
        return this.signature.hashCode() + Scale$$ExternalSyntheticOutline0.m(getOwner().hashCode() * 31, 31, this.name);
    }

    public final String toString() {
        KCallable kCallable = this.reflected;
        if (kCallable == null) {
            computeReflected();
            this.reflected = this;
            kCallable = this;
        }
        if (kCallable != this) {
            return kCallable.toString();
        }
        String str = this.name;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : Scale$$ExternalSyntheticOutline0.m("function ", str, " (Kotlin reflection is not available)");
    }

    public FunctionReferenceImpl(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }
}
