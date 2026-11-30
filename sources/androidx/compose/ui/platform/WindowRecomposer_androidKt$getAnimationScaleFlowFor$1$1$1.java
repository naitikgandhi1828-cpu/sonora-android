package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import com.google.android.gms.internal.auth.zzcf;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes.dex */
public final class WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Uri $animationScaleUri;
    public final /* synthetic */ Context $applicationContext;
    public final /* synthetic */ BufferedChannel $channel;
    public final /* synthetic */ zzcf $contentObserver;
    public final /* synthetic */ ContentResolver $resolver;
    public /* synthetic */ Object L$0;
    public BufferedChannel.BufferedChannelIterator L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(ContentResolver contentResolver, Uri uri, zzcf zzcfVar, BufferedChannel bufferedChannel, Context context, Continuation continuation) {
        super(2, continuation);
        this.$resolver = contentResolver;
        this.$animationScaleUri = uri;
        this.$contentObserver = zzcfVar;
        this.$channel = bufferedChannel;
        this.$applicationContext = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BufferedChannel bufferedChannel = this.$channel;
        WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1 windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1 = new WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(this.$resolver, this.$animationScaleUri, this.$contentObserver, bufferedChannel, this.$applicationContext, continuation);
        windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1.L$0 = obj;
        return windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005d A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:9:0x0044, B:14:0x0055, B:16:0x005d, B:25:0x002c, B:27:0x003d), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007d -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        BufferedChannel.BufferedChannelIterator bufferedChannelIterator;
        FlowCollector flowCollector2;
        BufferedChannel.BufferedChannelIterator bufferedChannelIterator2;
        Object hasNext;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        zzcf zzcfVar = this.$contentObserver;
        ContentResolver contentResolver = this.$resolver;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                flowCollector = (FlowCollector) this.L$0;
                contentResolver.registerContentObserver(this.$animationScaleUri, false, zzcfVar);
                bufferedChannelIterator = this.$channel.new BufferedChannelIterator();
                this.L$0 = flowCollector;
                this.L$1 = bufferedChannelIterator;
                this.label = 1;
                hasNext = bufferedChannelIterator.hasNext(this);
                if (hasNext == coroutineSingletons) {
                }
            } else if (i == 1) {
                bufferedChannelIterator2 = this.L$1;
                flowCollector2 = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bufferedChannelIterator2 = this.L$1;
                flowCollector2 = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                flowCollector = flowCollector2;
                bufferedChannelIterator = bufferedChannelIterator2;
                this.L$0 = flowCollector;
                this.L$1 = bufferedChannelIterator;
                this.label = 1;
                hasNext = bufferedChannelIterator.hasNext(this);
                if (hasNext == coroutineSingletons) {
                    return coroutineSingletons;
                }
                BufferedChannel.BufferedChannelIterator bufferedChannelIterator3 = bufferedChannelIterator;
                flowCollector2 = flowCollector;
                obj = hasNext;
                bufferedChannelIterator2 = bufferedChannelIterator3;
                if (((Boolean) obj).booleanValue()) {
                    contentResolver.unregisterContentObserver(zzcfVar);
                    return Unit.INSTANCE;
                }
                bufferedChannelIterator2.next();
                Float f = new Float(Settings.Global.getFloat(this.$applicationContext.getContentResolver(), "animator_duration_scale", 1.0f));
                this.L$0 = flowCollector2;
                this.L$1 = bufferedChannelIterator2;
                this.label = 2;
                if (flowCollector2.emit(f, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                flowCollector = flowCollector2;
                bufferedChannelIterator = bufferedChannelIterator2;
                this.L$0 = flowCollector;
                this.L$1 = bufferedChannelIterator;
                this.label = 1;
                hasNext = bufferedChannelIterator.hasNext(this);
                if (hasNext == coroutineSingletons) {
                }
            }
        } catch (Throwable th) {
            contentResolver.unregisterContentObserver(zzcfVar);
            throw th;
        }
    }
}
