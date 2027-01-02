package androidx.compose.foundation;

import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.ui.geometry.Offset;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class ClickableNode$clickPointerInput$2 extends SuspendLambda implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ long J$0;
    public /* synthetic */ PressGestureScopeImpl L$0;
    public int label;
    public final /* synthetic */ AbstractClickableNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ClickableNode$clickPointerInput$2(AbstractClickableNode abstractClickableNode, Continuation continuation, int i) {
        super(3, continuation);
        this.$r8$classId = i;
        this.this$0 = abstractClickableNode;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PressGestureScopeImpl pressGestureScopeImpl = (PressGestureScopeImpl) obj;
        Offset offset = (Offset) obj2;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                long j = offset.packedValue;
                ClickableNode$clickPointerInput$2 clickableNode$clickPointerInput$2 = new ClickableNode$clickPointerInput$2((ClickableNode) this.this$0, (Continuation) obj3, 0);
                clickableNode$clickPointerInput$2.L$0 = pressGestureScopeImpl;
                clickableNode$clickPointerInput$2.J$0 = j;
                return clickableNode$clickPointerInput$2.invokeSuspend(Unit.INSTANCE);
            default:
                long j2 = offset.packedValue;
                ClickableNode$clickPointerInput$2 clickableNode$clickPointerInput$22 = new ClickableNode$clickPointerInput$2((CombinedClickableNodeImpl) this.this$0, (Continuation) obj3, 1);
                clickableNode$clickPointerInput$22.L$0 = pressGestureScopeImpl;
                clickableNode$clickPointerInput$22.J$0 = j2;
                return clickableNode$clickPointerInput$22.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PressGestureScopeImpl pressGestureScopeImpl = this.L$0;
                    long j = this.J$0;
                    ClickableNode clickableNode = (ClickableNode) this.this$0;
                    if (clickableNode.enabled) {
                        this.label = 1;
                        MutableInteractionSourceImpl mutableInteractionSourceImpl = clickableNode.interactionSource;
                        if (mutableInteractionSourceImpl == null || (obj2 = JobKt.coroutineScope(new AbstractClickableNode$handlePressInteraction$2$1(pressGestureScopeImpl, j, mutableInteractionSourceImpl, clickableNode, null), this)) != coroutineSingletons) {
                            obj2 = unit;
                        }
                        if (obj2 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit;
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.label;
                Unit unit2 = Unit.INSTANCE;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    PressGestureScopeImpl pressGestureScopeImpl2 = this.L$0;
                    long j2 = this.J$0;
                    CombinedClickableNodeImpl combinedClickableNodeImpl = (CombinedClickableNodeImpl) this.this$0;
                    if (combinedClickableNodeImpl.enabled) {
                        this.label = 1;
                        MutableInteractionSourceImpl mutableInteractionSourceImpl2 = combinedClickableNodeImpl.interactionSource;
                        if (mutableInteractionSourceImpl2 == null || (obj3 = JobKt.coroutineScope(new AbstractClickableNode$handlePressInteraction$2$1(pressGestureScopeImpl2, j2, mutableInteractionSourceImpl2, combinedClickableNodeImpl, null), this)) != coroutineSingletons2) {
                            obj3 = unit2;
                        }
                        if (obj3 == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit2;
        }
    }
}
