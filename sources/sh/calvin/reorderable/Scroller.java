package sh.calvin.reorderable;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.lazy.LazyListState;
import coil.network.HttpException;
import coil.util.Collections;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult$Failed;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class Scroller {
    public final ScrollerKt$$ExternalSyntheticLambda0 pixelPerSecondProvider;
    public StandaloneCoroutine programmaticScrollJob;
    public final ContextScope scope;
    public final BufferedChannel scrollInfoChannel;
    public final LazyListState scrollableState;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public final class Direction {
        public static final /* synthetic */ Direction[] $VALUES;
        public static final Direction BACKWARD;
        public static final Direction FORWARD;

        static {
            Direction direction = new Direction("BACKWARD", 0);
            BACKWARD = direction;
            Direction direction2 = new Direction("FORWARD", 1);
            FORWARD = direction2;
            $VALUES = new Direction[]{direction, direction2};
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }
    }

    public final class ScrollInfo {
        public static final ScrollInfo Null = new ScrollInfo(Direction.FORWARD, 0.0f, new Scroller$ScrollInfo$$ExternalSyntheticLambda0(0), new Scroller$ScrollInfo$Companion$Null$2(1, null));
        public final Direction direction;
        public final Function0 maxScrollDistanceProvider;
        public final SuspendLambda onScroll;
        public final float speedMultiplier;

        /* JADX WARN: Multi-variable type inference failed */
        public ScrollInfo(Direction direction, float f, Function0 function0, Function1 function1) {
            this.direction = direction;
            this.speedMultiplier = f;
            this.maxScrollDistanceProvider = function0;
            this.onScroll = (SuspendLambda) function1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ScrollInfo)) {
                return false;
            }
            ScrollInfo scrollInfo = (ScrollInfo) obj;
            return this.direction == scrollInfo.direction && Float.compare(this.speedMultiplier, scrollInfo.speedMultiplier) == 0 && this.maxScrollDistanceProvider.equals(scrollInfo.maxScrollDistanceProvider) && this.onScroll.equals(scrollInfo.onScroll);
        }

        public final int hashCode() {
            return this.onScroll.hashCode() + ((this.maxScrollDistanceProvider.hashCode() + Scale$$ExternalSyntheticOutline0.m(this.speedMultiplier, this.direction.hashCode() * 31, 31)) * 31);
        }

        public final String toString() {
            return "ScrollInfo(direction=" + this.direction + ", speedMultiplier=" + this.speedMultiplier + ", maxScrollDistanceProvider=" + this.maxScrollDistanceProvider + ", onScroll=" + this.onScroll + ')';
        }
    }

    public Scroller(LazyListState scrollableState, ContextScope contextScope, ScrollerKt$$ExternalSyntheticLambda0 scrollerKt$$ExternalSyntheticLambda0) {
        Intrinsics.checkNotNullParameter(scrollableState, "scrollableState");
        this.scrollableState = scrollableState;
        this.scope = contextScope;
        this.pixelPerSecondProvider = scrollerKt$$ExternalSyntheticLambda0;
        this.scrollInfoChannel = ChannelKt.Channel$default(-1, 6, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0059, code lost:
    
        r2 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Type inference failed for: r11v1, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$scrollLoop(Scroller scroller, ContinuationImpl continuationImpl) {
        Scroller$scrollLoop$1 scroller$scrollLoop$1;
        Scroller scroller2;
        CoroutineSingletons coroutineSingletons;
        int i;
        ScrollInfo scrollInfo;
        Scroller scroller3;
        Direction direction;
        Function0 function0;
        float f;
        int ordinal;
        boolean canScrollBackward;
        Object mo742tryReceivePtdJZtk;
        ScrollInfo scrollInfo2;
        scroller.getClass();
        if (continuationImpl instanceof Scroller$scrollLoop$1) {
            scroller$scrollLoop$1 = (Scroller$scrollLoop$1) continuationImpl;
            int i2 = scroller$scrollLoop$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                scroller$scrollLoop$1.label = i2 - Integer.MIN_VALUE;
                scroller2 = scroller;
                Object obj = scroller$scrollLoop$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = scroller$scrollLoop$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    scrollInfo = null;
                } else {
                    if (i == 1) {
                        f = scroller$scrollLoop$1.F$0;
                        function0 = scroller$scrollLoop$1.L$3;
                        direction = scroller$scrollLoop$1.L$2;
                        ScrollInfo scrollInfo3 = scroller$scrollLoop$1.L$1;
                        scroller3 = scroller$scrollLoop$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        scrollInfo = scrollInfo3;
                        scroller3.getClass();
                        ordinal = direction.ordinal();
                        LazyListState lazyListState = scroller3.scrollableState;
                        if (ordinal == 0) {
                            canScrollBackward = lazyListState.getCanScrollBackward();
                        } else {
                            if (ordinal != 1) {
                                throw new HttpException();
                            }
                            canScrollBackward = lazyListState.getCanScrollForward();
                        }
                        if (canScrollBackward) {
                            float floatValue = ((Number) function0.invoke()).floatValue();
                            if (floatValue <= 0.0f) {
                                scroller$scrollLoop$1.L$0 = scroller3;
                                scroller$scrollLoop$1.L$1 = scrollInfo;
                                scroller$scrollLoop$1.L$2 = null;
                                scroller$scrollLoop$1.L$3 = null;
                                scroller$scrollLoop$1.label = 2;
                                if (JobKt.delay(100L, scroller$scrollLoop$1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                scroller2 = scroller3;
                            } else {
                                float f2 = floatValue / f;
                                long coerceIn = Collections.coerceIn((long) f2, 1L, 100L);
                                float f3 = (coerceIn / f2) * floatValue;
                                int ordinal2 = direction.ordinal();
                                if (ordinal2 == 0) {
                                    f3 = -f3;
                                } else if (ordinal2 != 1) {
                                    throw new HttpException();
                                }
                                TweenSpec tween$default = AnimatableKt.tween$default((int) coerceIn, 0, EasingKt.LinearEasing, 2);
                                scroller$scrollLoop$1.L$0 = scroller3;
                                scroller$scrollLoop$1.L$1 = scrollInfo;
                                scroller$scrollLoop$1.L$2 = null;
                                scroller$scrollLoop$1.L$3 = null;
                                scroller$scrollLoop$1.label = 3;
                                if (ScrollableKt.animateScrollBy(lazyListState, f3, tween$default, scroller$scrollLoop$1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                scroller2 = scroller3;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 2 && i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ScrollInfo scrollInfo4 = scroller$scrollLoop$1.L$1;
                    Scroller scroller4 = scroller$scrollLoop$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    scrollInfo = scrollInfo4;
                    scroller2 = scroller4;
                }
                mo742tryReceivePtdJZtk = scroller2.scrollInfoChannel.mo742tryReceivePtdJZtk();
                if (mo742tryReceivePtdJZtk instanceof ChannelResult$Failed) {
                    mo742tryReceivePtdJZtk = null;
                }
                scrollInfo2 = (ScrollInfo) mo742tryReceivePtdJZtk;
                if (scrollInfo2 != null) {
                    scrollInfo = scrollInfo2;
                }
                if (scrollInfo != null && !scrollInfo.equals(ScrollInfo.Null)) {
                    float floatValue2 = (((Number) scroller2.pixelPerSecondProvider.invoke()).floatValue() * scrollInfo.speedMultiplier) / 1000.0f;
                    scroller$scrollLoop$1.L$0 = scroller2;
                    scroller$scrollLoop$1.L$1 = scrollInfo;
                    direction = scrollInfo.direction;
                    scroller$scrollLoop$1.L$2 = direction;
                    Function0 function02 = scrollInfo.maxScrollDistanceProvider;
                    scroller$scrollLoop$1.L$3 = function02;
                    scroller$scrollLoop$1.F$0 = floatValue2;
                    scroller$scrollLoop$1.label = 1;
                    if (scrollInfo.onScroll.invoke(scroller$scrollLoop$1) != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    scroller3 = scroller2;
                    f = floatValue2;
                    function0 = function02;
                    scroller3.getClass();
                    ordinal = direction.ordinal();
                    LazyListState lazyListState2 = scroller3.scrollableState;
                    if (ordinal == 0) {
                    }
                    if (canScrollBackward) {
                    }
                }
                return Unit.INSTANCE;
            }
        }
        scroller2 = scroller;
        scroller$scrollLoop$1 = new Scroller$scrollLoop$1(scroller2, continuationImpl);
        Object obj2 = scroller$scrollLoop$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = scroller$scrollLoop$1.label;
        if (i != 0) {
        }
        mo742tryReceivePtdJZtk = scroller2.scrollInfoChannel.mo742tryReceivePtdJZtk();
        if (mo742tryReceivePtdJZtk instanceof ChannelResult$Failed) {
        }
        scrollInfo2 = (ScrollInfo) mo742tryReceivePtdJZtk;
        if (scrollInfo2 != null) {
        }
        if (scrollInfo != null) {
            float floatValue22 = (((Number) scroller2.pixelPerSecondProvider.invoke()).floatValue() * scrollInfo.speedMultiplier) / 1000.0f;
            scroller$scrollLoop$1.L$0 = scroller2;
            scroller$scrollLoop$1.L$1 = scrollInfo;
            direction = scrollInfo.direction;
            scroller$scrollLoop$1.L$2 = direction;
            Function0 function022 = scrollInfo.maxScrollDistanceProvider;
            scroller$scrollLoop$1.L$3 = function022;
            scroller$scrollLoop$1.F$0 = floatValue22;
            scroller$scrollLoop$1.label = 1;
            if (scrollInfo.onScroll.invoke(scroller$scrollLoop$1) != coroutineSingletons) {
            }
        }
        return Unit.INSTANCE;
    }

    public final boolean start$reorderable_release(Direction direction, float f, Function0 function0, Function1 function1) {
        boolean canScrollBackward;
        int ordinal = direction.ordinal();
        LazyListState lazyListState = this.scrollableState;
        if (ordinal == 0) {
            canScrollBackward = lazyListState.getCanScrollBackward();
        } else {
            if (ordinal != 1) {
                throw new HttpException();
            }
            canScrollBackward = lazyListState.getCanScrollForward();
        }
        if (!canScrollBackward) {
            return false;
        }
        if (this.programmaticScrollJob == null) {
            this.programmaticScrollJob = JobKt.launch$default(this.scope, null, null, new Scroller$start$3(this, null), 3);
        }
        this.scrollInfoChannel.mo743trySendJP2dKIU(new ScrollInfo(direction, f, function0, function1));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object stop$reorderable_release(ContinuationImpl continuationImpl) {
        Scroller$stop$1 scroller$stop$1;
        int i;
        StandaloneCoroutine standaloneCoroutine;
        if (continuationImpl instanceof Scroller$stop$1) {
            scroller$stop$1 = (Scroller$stop$1) continuationImpl;
            int i2 = scroller$stop$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                scroller$stop$1.label = i2 - Integer.MIN_VALUE;
                Object obj = scroller$stop$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = scroller$stop$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ScrollInfo scrollInfo = ScrollInfo.Null;
                    scroller$stop$1.L$0 = this;
                    scroller$stop$1.label = 1;
                    if (this.scrollInfoChannel.send(scrollInfo, scroller$stop$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        this = scroller$stop$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        this.programmaticScrollJob = null;
                        return Unit.INSTANCE;
                    }
                    this = scroller$stop$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                standaloneCoroutine = this.programmaticScrollJob;
                if (standaloneCoroutine != null) {
                    scroller$stop$1.L$0 = this;
                    scroller$stop$1.label = 2;
                    if (JobKt.cancelAndJoin(standaloneCoroutine, scroller$stop$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                this.programmaticScrollJob = null;
                return Unit.INSTANCE;
            }
        }
        scroller$stop$1 = new Scroller$stop$1(this, continuationImpl);
        Object obj2 = scroller$stop$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = scroller$stop$1.label;
        if (i != 0) {
        }
        standaloneCoroutine = this.programmaticScrollJob;
        if (standaloneCoroutine != null) {
        }
        this.programmaticScrollJob = null;
        return Unit.INSTANCE;
    }
}
