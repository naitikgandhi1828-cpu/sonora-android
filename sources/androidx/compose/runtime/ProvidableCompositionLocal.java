package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class ProvidableCompositionLocal {
    public final LazyValueHolder defaultValueHolder;

    public ProvidableCompositionLocal(Function0 function0) {
        this.defaultValueHolder = new LazyValueHolder(function0);
    }

    public abstract ProvidedValue defaultProvidedValue$runtime_release(Object obj);

    public ValueHolder getDefaultValueHolder$runtime_release() {
        return this.defaultValueHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ValueHolder updatedStateOf$runtime_release(ProvidedValue providedValue, ValueHolder valueHolder) {
        ValueHolder staticValueHolder;
        DynamicValueHolder dynamicValueHolder = null;
        if (valueHolder instanceof DynamicValueHolder) {
            if (providedValue.isDynamic) {
                dynamicValueHolder = (DynamicValueHolder) valueHolder;
                dynamicValueHolder.state.setValue(providedValue.getEffectiveValue$runtime_release());
            }
        } else if (valueHolder instanceof StaticValueHolder) {
            if ((providedValue.explicitNull || providedValue.providedValue != null) && !providedValue.isDynamic) {
                StaticValueHolder staticValueHolder2 = (StaticValueHolder) valueHolder;
                if (Intrinsics.areEqual(providedValue.getEffectiveValue$runtime_release(), staticValueHolder2.value)) {
                    dynamicValueHolder = staticValueHolder2;
                }
            }
        } else if (valueHolder instanceof ComputedValueHolder) {
            providedValue.getClass();
            ((ComputedValueHolder) valueHolder).getClass();
        }
        if (dynamicValueHolder != null) {
            return dynamicValueHolder;
        }
        if (providedValue.isDynamic) {
            SnapshotMutationPolicy snapshotMutationPolicy = providedValue.mutationPolicy;
            if (snapshotMutationPolicy == null) {
                snapshotMutationPolicy = NeverEqualPolicy.INSTANCE$3;
            }
            staticValueHolder = new DynamicValueHolder(AnchoredGroupPath.mutableStateOf(providedValue.providedValue, snapshotMutationPolicy));
        } else {
            staticValueHolder = new StaticValueHolder(providedValue.getEffectiveValue$runtime_release());
        }
        return staticValueHolder;
    }
}
