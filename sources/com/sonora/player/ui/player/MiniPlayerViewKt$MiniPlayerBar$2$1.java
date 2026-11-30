package com.sonora.player.ui.player;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.node.Snake;
import coil.decode.BitmapFactoryDecoder$$ExternalSyntheticLambda0;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.network.HttpException;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.drive.DriveAPI$$ExternalSyntheticLambda4;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;

/* loaded from: classes.dex */
public final class MiniPlayerViewKt$MiniPlayerBar$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $open$delegate;
    public final /* synthetic */ PlayerController $player;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniPlayerViewKt$MiniPlayerBar$2$1(PlayerController playerController, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$player = playerController;
        this.$open$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MiniPlayerViewKt$MiniPlayerBar$2$1 miniPlayerViewKt$MiniPlayerBar$2$1 = new MiniPlayerViewKt$MiniPlayerBar$2$1(this.$player, this.$open$delegate, continuation);
        miniPlayerViewKt$MiniPlayerBar$2$1.L$0 = obj;
        return miniPlayerViewKt$MiniPlayerBar$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MiniPlayerViewKt$MiniPlayerBar$2$1) create((SuspendingPointerInputModifierNodeImpl) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = (SuspendingPointerInputModifierNodeImpl) this.L$0;
            final Ref$LongRef ref$LongRef = new Ref$LongRef();
            ref$LongRef.element = 0L;
            suspendingPointerInputModifierNodeImpl.getClass();
            final float touchSlop = Snake.requireLayoutNode(suspendingPointerInputModifierNodeImpl).viewConfiguration.getTouchSlop();
            DiskLruCache$$ExternalSyntheticLambda0 diskLruCache$$ExternalSyntheticLambda0 = new DiskLruCache$$ExternalSyntheticLambda0(18, ref$LongRef);
            final PlayerController playerController = this.$player;
            final MutableState mutableState = this.$open$delegate;
            Function0 function0 = new Function0() { // from class: com.sonora.player.ui.player.MiniPlayerViewKt$MiniPlayerBar$2$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    long j;
                    Ref$LongRef ref$LongRef2 = Ref$LongRef.this;
                    float m280getDistanceimpl = Offset.m280getDistanceimpl(ref$LongRef2.element);
                    if (m280getDistanceimpl > 0.0f) {
                        j = Offset.m286timestuRUvjQ((touchSlop + m280getDistanceimpl) / m280getDistanceimpl, ref$LongRef2.element);
                    } else {
                        j = ref$LongRef2.element;
                    }
                    float m281getXimpl = Offset.m281getXimpl(j);
                    SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl2 = suspendingPointerInputModifierNodeImpl;
                    float density = m281getXimpl / suspendingPointerInputModifierNodeImpl2.getDensity();
                    float m282getYimpl = Offset.m282getYimpl(j) / suspendingPointerInputModifierNodeImpl2.getDensity();
                    float sqrt = (float) Math.sqrt((m282getYimpl * m282getYimpl) + (density * density));
                    MiniPlayerMath$Swipe miniPlayerMath$Swipe = MiniPlayerMath$Swipe.none;
                    if (sqrt >= 20.0f) {
                        if (m282getYimpl < -30.0f) {
                            miniPlayerMath$Swipe = MiniPlayerMath$Swipe.open;
                        } else if (density < -60.0f) {
                            miniPlayerMath$Swipe = MiniPlayerMath$Swipe.next;
                        } else if (density > 60.0f) {
                            miniPlayerMath$Swipe = MiniPlayerMath$Swipe.previous;
                        }
                    }
                    int ordinal = miniPlayerMath$Swipe.ordinal();
                    if (ordinal != 0) {
                        PlayerController playerController2 = playerController;
                        if (ordinal == 1) {
                            playerController2.next();
                        } else if (ordinal == 2) {
                            playerController2.previous(false);
                        } else if (ordinal != 3) {
                            throw new HttpException();
                        }
                    } else {
                        float f = MiniPlayerViewKt.MiniPlayerHeight;
                        ((Function0) mutableState.getValue()).invoke();
                    }
                    return Unit.INSTANCE;
                }
            };
            BitmapFactoryDecoder$$ExternalSyntheticLambda0 bitmapFactoryDecoder$$ExternalSyntheticLambda0 = new BitmapFactoryDecoder$$ExternalSyntheticLambda0(12, ref$LongRef);
            DriveAPI$$ExternalSyntheticLambda4 driveAPI$$ExternalSyntheticLambda4 = new DriveAPI$$ExternalSyntheticLambda4(2, ref$LongRef);
            this.label = 1;
            if (DragGestureDetectorKt.detectDragGestures(suspendingPointerInputModifierNodeImpl, diskLruCache$$ExternalSyntheticLambda0, function0, bitmapFactoryDecoder$$ExternalSyntheticLambda0, driveAPI$$ExternalSyntheticLambda4, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
