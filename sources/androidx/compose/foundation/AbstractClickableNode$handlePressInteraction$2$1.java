package androidx.compose.foundation;

import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class AbstractClickableNode$handlePressInteraction$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
    public final /* synthetic */ long $offset;
    public final /* synthetic */ PressGestureScopeImpl $this_handlePressInteraction;
    public /* synthetic */ Object L$0;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ AbstractClickableNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractClickableNode$handlePressInteraction$2$1(PressGestureScopeImpl pressGestureScopeImpl, long j, MutableInteractionSourceImpl mutableInteractionSourceImpl, AbstractClickableNode abstractClickableNode, Continuation continuation) {
        super(2, continuation);
        this.$this_handlePressInteraction = pressGestureScopeImpl;
        this.$offset = j;
        this.$interactionSource = mutableInteractionSourceImpl;
        this.this$0 = abstractClickableNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AbstractClickableNode$handlePressInteraction$2$1 abstractClickableNode$handlePressInteraction$2$1 = new AbstractClickableNode$handlePressInteraction$2$1(this.$this_handlePressInteraction, this.$offset, this.$interactionSource, this.this$0, continuation);
        abstractClickableNode$handlePressInteraction$2$1.L$0 = obj;
        return abstractClickableNode$handlePressInteraction$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AbstractClickableNode$handlePressInteraction$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Job launch$default;
        Object tryAwaitRelease;
        boolean z;
        PressInteraction.Release release;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        AbstractClickableNode abstractClickableNode = this.this$0;
        MutableInteractionSourceImpl mutableInteractionSourceImpl = this.$interactionSource;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            launch$default = JobKt.launch$default((CoroutineScope) this.L$0, null, null, new AbstractClickableNode$handlePressInteraction$2$1$delayJob$1(this.this$0, this.$offset, this.$interactionSource, null), 3);
            this.L$0 = launch$default;
            this.label = 1;
            tryAwaitRelease = this.$this_handlePressInteraction.tryAwaitRelease(this);
            if (tryAwaitRelease == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4 && i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        abstractClickableNode.pressInteraction = null;
                        return Unit.INSTANCE;
                    }
                    release = (PressInteraction.Release) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = null;
                    this.label = 4;
                    if (mutableInteractionSourceImpl.emit(release, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    abstractClickableNode.pressInteraction = null;
                    return Unit.INSTANCE;
                }
                z = this.Z$0;
                ResultKt.throwOnFailure(obj);
                if (z) {
                    PressInteraction.Press press = new PressInteraction.Press(this.$offset);
                    PressInteraction.Release release2 = new PressInteraction.Release(press);
                    this.L$0 = release2;
                    this.label = 3;
                    if (mutableInteractionSourceImpl.emit(press, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    release = release2;
                    this.L$0 = null;
                    this.label = 4;
                    if (mutableInteractionSourceImpl.emit(release, this) == coroutineSingletons) {
                    }
                }
                abstractClickableNode.pressInteraction = null;
                return Unit.INSTANCE;
            }
            launch$default = (Job) this.L$0;
            ResultKt.throwOnFailure(obj);
            tryAwaitRelease = obj;
        }
        boolean booleanValue = ((Boolean) tryAwaitRelease).booleanValue();
        if (launch$default.isActive()) {
            this.L$0 = null;
            this.Z$0 = booleanValue;
            this.label = 2;
            if (JobKt.cancelAndJoin(launch$default, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            z = booleanValue;
            if (z) {
            }
            abstractClickableNode.pressInteraction = null;
            return Unit.INSTANCE;
        }
        PressInteraction.Press press2 = abstractClickableNode.pressInteraction;
        if (press2 != null) {
            Interaction release3 = booleanValue ? new PressInteraction.Release(press2) : new PressInteraction.Cancel(press2);
            this.L$0 = null;
            this.label = 5;
            if (mutableInteractionSourceImpl.emit(release3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        abstractClickableNode.pressInteraction = null;
        return Unit.INSTANCE;
    }
}
