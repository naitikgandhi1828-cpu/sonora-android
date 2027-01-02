package androidx.compose.material3.internal;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.AtomicInt;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import coil.ImageLoader$Builder;
import coil.util.Collections;
import com.sonora.player.drive.GoogleDriveAuth$accessToken$2;
import com.sonora.player.drive.GoogleDriveManager$moveToBin$2$1;
import java.util.Collection;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class AnchoredDraggableState {
    public final AnchoredDraggableState$anchoredDragScope$1 anchoredDragScope;
    public final ParcelableSnapshotMutableState anchors$delegate;
    public final FiniteAnimationSpec animationSpec;
    public final Function1 confirmValueChange;
    public final ParcelableSnapshotMutableState currentValue$delegate;
    public final ParcelableSnapshotMutableState dragTarget$delegate;
    public final ParcelableSnapshotMutableFloatState lastVelocity$delegate;
    public final ParcelableSnapshotMutableFloatState offset$delegate;
    public final Function1 positionalThreshold;
    public final DerivedSnapshotState targetValue$delegate;
    public final Lambda velocityThreshold;
    public final InternalMutatorMutex dragMutex = new InternalMutatorMutex();
    public final AnchoredDraggableState$draggableState$1 draggableState = new AnchoredDraggableState$draggableState$1(this);

    /* JADX WARN: Multi-variable type inference failed */
    public AnchoredDraggableState(Enum r2, Function1 function1, Function0 function0, FiniteAnimationSpec finiteAnimationSpec, Function1 function12) {
        this.positionalThreshold = function1;
        this.velocityThreshold = (Lambda) function0;
        this.animationSpec = finiteAnimationSpec;
        this.confirmValueChange = function12;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.currentValue$delegate = AnchoredGroupPath.mutableStateOf(r2, neverEqualPolicy);
        this.targetValue$delegate = AnchoredGroupPath.derivedStateOf(new AnchoredDraggableState$targetValue$2(this, 0));
        AnchoredGroupPath.derivedStateOf(new AnchoredDraggableState$targetValue$2(this, 3));
        this.offset$delegate = AnchoredGroupPath.mutableFloatStateOf(Float.NaN);
        ImageLoader$Builder imageLoader$Builder = SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel;
        new AtomicInt(0);
        new DerivedSnapshotState.ResultRecord();
        this.lastVelocity$delegate = AnchoredGroupPath.mutableFloatStateOf(0.0f);
        this.dragTarget$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.anchors$delegate = AnchoredGroupPath.mutableStateOf(new MapDraggableAnchors(EmptyMap.INSTANCE), neverEqualPolicy);
        this.anchoredDragScope = new AnchoredDraggableState$anchoredDragScope$1(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object anchoredDrag(MutatePriority mutatePriority, AnchoredDraggableState$draggableState$1$drag$2 anchoredDraggableState$draggableState$1$drag$2, ContinuationImpl continuationImpl) {
        AnchoredDraggableState$anchoredDrag$1 anchoredDraggableState$anchoredDrag$1;
        int i;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState;
        Object closestAnchor;
        try {
            if (continuationImpl instanceof AnchoredDraggableState$anchoredDrag$1) {
                anchoredDraggableState$anchoredDrag$1 = (AnchoredDraggableState$anchoredDrag$1) continuationImpl;
                int i2 = anchoredDraggableState$anchoredDrag$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    anchoredDraggableState$anchoredDrag$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = anchoredDraggableState$anchoredDrag$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = anchoredDraggableState$anchoredDrag$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        InternalMutatorMutex internalMutatorMutex = this.dragMutex;
                        GoogleDriveManager$moveToBin$2$1 googleDriveManager$moveToBin$2$1 = new GoogleDriveManager$moveToBin$2$1(this, anchoredDraggableState$draggableState$1$drag$2, null, 1);
                        anchoredDraggableState$anchoredDrag$1.L$0 = this;
                        anchoredDraggableState$anchoredDrag$1.label = 1;
                        internalMutatorMutex.getClass();
                        if (JobKt.coroutineScope(new InternalMutatorMutex$mutate$2(mutatePriority, internalMutatorMutex, googleDriveManager$moveToBin$2$1, null), anchoredDraggableState$anchoredDrag$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        this = anchoredDraggableState$anchoredDrag$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    if (closestAnchor != null && Math.abs(parcelableSnapshotMutableFloatState.getFloatValue() - this.getAnchors().positionOf(closestAnchor)) <= 0.5f && ((Boolean) this.confirmValueChange.invoke(closestAnchor)).booleanValue()) {
                        this.setCurrentValue(closestAnchor);
                    }
                    return Unit.INSTANCE;
                }
            }
            if (i != 0) {
            }
            if (closestAnchor != null) {
                this.setCurrentValue(closestAnchor);
            }
            return Unit.INSTANCE;
        } finally {
            MapDraggableAnchors anchors = this.getAnchors();
            parcelableSnapshotMutableFloatState = this.offset$delegate;
            closestAnchor = anchors.closestAnchor(parcelableSnapshotMutableFloatState.getFloatValue());
            if (closestAnchor != null && Math.abs(parcelableSnapshotMutableFloatState.getFloatValue() - this.getAnchors().positionOf(closestAnchor)) <= 0.5f && ((Boolean) this.confirmValueChange.invoke(closestAnchor)).booleanValue()) {
                this.setCurrentValue(closestAnchor);
            }
        }
        anchoredDraggableState$anchoredDrag$1 = new AnchoredDraggableState$anchoredDrag$1(this, continuationImpl);
        Object obj2 = anchoredDraggableState$anchoredDrag$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = anchoredDraggableState$anchoredDrag$1.label;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public final Object computeTarget(float f, float f2, Object obj) {
        Object closestAnchor;
        MapDraggableAnchors anchors = getAnchors();
        float positionOf = anchors.positionOf(obj);
        float floatValue = ((Number) this.velocityThreshold.invoke()).floatValue();
        if (positionOf == f || Float.isNaN(positionOf)) {
            return obj;
        }
        Function1 function1 = this.positionalThreshold;
        if (positionOf < f) {
            if (f2 >= floatValue) {
                Object closestAnchor2 = anchors.closestAnchor(f, true);
                Intrinsics.checkNotNull(closestAnchor2);
                return closestAnchor2;
            }
            closestAnchor = anchors.closestAnchor(f, true);
            Intrinsics.checkNotNull(closestAnchor);
            if (f < Math.abs(Math.abs(((Number) function1.invoke(Float.valueOf(Math.abs(anchors.positionOf(closestAnchor) - positionOf)))).floatValue()) + positionOf)) {
                return obj;
            }
        } else {
            if (f2 <= (-floatValue)) {
                Object closestAnchor3 = anchors.closestAnchor(f, false);
                Intrinsics.checkNotNull(closestAnchor3);
                return closestAnchor3;
            }
            closestAnchor = anchors.closestAnchor(f, false);
            Intrinsics.checkNotNull(closestAnchor);
            float abs = Math.abs(positionOf - Math.abs(((Number) function1.invoke(Float.valueOf(Math.abs(positionOf - anchors.positionOf(closestAnchor))))).floatValue()));
            if (f < 0.0f) {
                if (Math.abs(f) < abs) {
                    return obj;
                }
            } else if (f > abs) {
                return obj;
            }
        }
        return closestAnchor;
    }

    public final MapDraggableAnchors getAnchors() {
        return (MapDraggableAnchors) this.anchors$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, java.util.Map] */
    public final float newOffsetForDelta$material3_release(float f) {
        Float valueOf;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.offset$delegate;
        float floatValue = (Float.isNaN(parcelableSnapshotMutableFloatState.getFloatValue()) ? 0.0f : parcelableSnapshotMutableFloatState.getFloatValue()) + f;
        float minAnchor = getAnchors().minAnchor();
        Collection values = getAnchors().anchors.values();
        Intrinsics.checkNotNullParameter(values, "<this>");
        Iterator it = values.iterator();
        if (it.hasNext()) {
            float floatValue2 = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                floatValue2 = Math.max(floatValue2, ((Number) it.next()).floatValue());
            }
            valueOf = Float.valueOf(floatValue2);
        } else {
            valueOf = null;
        }
        return Collections.coerceIn(floatValue, minAnchor, valueOf != null ? valueOf.floatValue() : Float.NaN);
    }

    public final float requireOffset() {
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.offset$delegate;
        if (Float.isNaN(parcelableSnapshotMutableFloatState.getFloatValue())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return parcelableSnapshotMutableFloatState.getFloatValue();
    }

    public final void setCurrentValue(Object obj) {
        this.currentValue$delegate.setValue(obj);
    }

    public final void setDragTarget(Object obj) {
        this.dragTarget$delegate.setValue(obj);
    }

    public final Object settle(float f, SuspendLambda suspendLambda) {
        Object value = this.currentValue$delegate.getValue();
        Object computeTarget = computeTarget(requireOffset(), f, value);
        boolean booleanValue = ((Boolean) this.confirmValueChange.invoke(computeTarget)).booleanValue();
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (booleanValue) {
            Object animateTo = Strings_androidKt.animateTo(this, computeTarget, f, suspendLambda);
            return animateTo == coroutineSingletons ? animateTo : unit;
        }
        Object animateTo2 = Strings_androidKt.animateTo(this, value, f, suspendLambda);
        return animateTo2 == coroutineSingletons ? animateTo2 : unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object anchoredDrag(Object obj, MutatePriority mutatePriority, AnchoredDraggableKt$animateTo$2 anchoredDraggableKt$animateTo$2, ContinuationImpl continuationImpl) {
        AnchoredDraggableState$anchoredDrag$3 anchoredDraggableState$anchoredDrag$3;
        int i;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState;
        Object closestAnchor;
        try {
            if (continuationImpl instanceof AnchoredDraggableState$anchoredDrag$3) {
                anchoredDraggableState$anchoredDrag$3 = (AnchoredDraggableState$anchoredDrag$3) continuationImpl;
                int i2 = anchoredDraggableState$anchoredDrag$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    anchoredDraggableState$anchoredDrag$3.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = anchoredDraggableState$anchoredDrag$3.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = anchoredDraggableState$anchoredDrag$3.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        if (getAnchors().anchors.containsKey(obj)) {
                            InternalMutatorMutex internalMutatorMutex = this.dragMutex;
                            GoogleDriveAuth$accessToken$2 googleDriveAuth$accessToken$2 = new GoogleDriveAuth$accessToken$2(this, obj, anchoredDraggableKt$animateTo$2, null);
                            anchoredDraggableState$anchoredDrag$3.L$0 = this;
                            anchoredDraggableState$anchoredDrag$3.label = 1;
                            internalMutatorMutex.getClass();
                            if (JobKt.coroutineScope(new InternalMutatorMutex$mutate$2(mutatePriority, internalMutatorMutex, googleDriveAuth$accessToken$2, null), anchoredDraggableState$anchoredDrag$3) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            setCurrentValue(obj);
                            return Unit.INSTANCE;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        this = anchoredDraggableState$anchoredDrag$3.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    if (closestAnchor != null && Math.abs(parcelableSnapshotMutableFloatState.getFloatValue() - this.getAnchors().positionOf(closestAnchor)) <= 0.5f && ((Boolean) this.confirmValueChange.invoke(closestAnchor)).booleanValue()) {
                        this.setCurrentValue(closestAnchor);
                    }
                    return Unit.INSTANCE;
                }
            }
            if (i != 0) {
            }
            if (closestAnchor != null) {
                this.setCurrentValue(closestAnchor);
            }
            return Unit.INSTANCE;
        } finally {
            this.setDragTarget(null);
            MapDraggableAnchors anchors = this.getAnchors();
            parcelableSnapshotMutableFloatState = this.offset$delegate;
            closestAnchor = anchors.closestAnchor(parcelableSnapshotMutableFloatState.getFloatValue());
            if (closestAnchor != null && Math.abs(parcelableSnapshotMutableFloatState.getFloatValue() - this.getAnchors().positionOf(closestAnchor)) <= 0.5f && ((Boolean) this.confirmValueChange.invoke(closestAnchor)).booleanValue()) {
                this.setCurrentValue(closestAnchor);
            }
        }
        anchoredDraggableState$anchoredDrag$3 = new AnchoredDraggableState$anchoredDrag$3(this, continuationImpl);
        Object obj22 = anchoredDraggableState$anchoredDrag$3.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = anchoredDraggableState$anchoredDrag$3.label;
    }
}
