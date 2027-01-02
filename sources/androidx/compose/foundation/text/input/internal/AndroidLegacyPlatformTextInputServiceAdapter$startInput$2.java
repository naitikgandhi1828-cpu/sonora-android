package androidx.compose.foundation.text.input.internal;

import android.view.View;
import androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.snapshots.SnapshotKt$takeNewSnapshot$1;
import androidx.compose.ui.platform.AndroidPlatformTextInputSession;
import androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1;
import androidx.loader.app.LoaderManagerImpl;
import coil.network.HttpException;
import com.sonora.player.audio.PlaybackService$onCreate$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* loaded from: classes.dex */
public final class AndroidLegacyPlatformTextInputServiceAdapter$startInput$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AndroidPopup_androidKt$Popup$2$1 $initializeRequest;
    public final /* synthetic */ LegacyAdaptingPlatformTextInputModifierNode $node;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AndroidLegacyPlatformTextInputServiceAdapter this$0;

    /* renamed from: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ AndroidPlatformTextInputSession $$this$launchTextInputSession;
        public final /* synthetic */ AndroidPopup_androidKt$Popup$2$1 $initializeRequest;
        public final /* synthetic */ LegacyAdaptingPlatformTextInputModifierNode $node;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ AndroidLegacyPlatformTextInputServiceAdapter this$0;

        /* renamed from: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00071 extends SuspendLambda implements Function2 {
            public final /* synthetic */ LoaderManagerImpl $inputMethodManager;
            public int label;
            public final /* synthetic */ AndroidLegacyPlatformTextInputServiceAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00071(AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter, LoaderManagerImpl loaderManagerImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = androidLegacyPlatformTextInputServiceAdapter;
                this.$inputMethodManager = loaderManagerImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00071(this.this$0, this.$inputMethodManager, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00071) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LegacyTextInputMethodRequest$onEditCommand$1 legacyTextInputMethodRequest$onEditCommand$1 = LegacyTextInputMethodRequest$onEditCommand$1.INSTANCE$1;
                    this.label = 1;
                    CoroutineContext coroutineContext = this._context;
                    Intrinsics.checkNotNull(coroutineContext);
                    if (AnchoredGroupPath.getMonotonicFrameClock(coroutineContext).withFrameNanos(new SnapshotKt$takeNewSnapshot$1(2, legacyTextInputMethodRequest$onEditCommand$1), this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        throw new HttpException();
                    }
                    ResultKt.throwOnFailure(obj);
                }
                MutableSharedFlow stylusHandwritingTrigger = this.this$0.getStylusHandwritingTrigger();
                if (stylusHandwritingTrigger == null) {
                    return Unit.INSTANCE;
                }
                PlaybackService$onCreate$1.AnonymousClass2 anonymousClass2 = new PlaybackService$onCreate$1.AnonymousClass2(1, this.$inputMethodManager);
                this.label = 2;
                SharedFlowImpl.collect$suspendImpl((SharedFlowImpl) stylusHandwritingTrigger, anonymousClass2, this);
                return coroutineSingletons;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AndroidPlatformTextInputSession androidPlatformTextInputSession, AndroidPopup_androidKt$Popup$2$1 androidPopup_androidKt$Popup$2$1, AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter, LegacyAdaptingPlatformTextInputModifierNode legacyAdaptingPlatformTextInputModifierNode, Continuation continuation) {
            super(2, continuation);
            this.$$this$launchTextInputSession = androidPlatformTextInputSession;
            this.$initializeRequest = androidPopup_androidKt$Popup$2$1;
            this.this$0 = androidLegacyPlatformTextInputServiceAdapter;
            this.$node = legacyAdaptingPlatformTextInputModifierNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$launchTextInputSession, this.$initializeRequest, this.this$0, this.$node, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter = this.this$0;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    throw new HttpException();
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 legacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 = LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory;
                AndroidPlatformTextInputSession androidPlatformTextInputSession = this.$$this$launchTextInputSession;
                View view = androidPlatformTextInputSession.view;
                legacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1.getClass();
                LoaderManagerImpl loaderManagerImpl = new LoaderManagerImpl(view);
                LegacyTextInputMethodRequest legacyTextInputMethodRequest = new LegacyTextInputMethodRequest(androidPlatformTextInputSession.view, new AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1(this.$node), loaderManagerImpl);
                if (StylusHandwriting_androidKt.isStylusHandwritingSupported) {
                    JobKt.launch$default(coroutineScope, null, null, new C00071(androidLegacyPlatformTextInputServiceAdapter, loaderManagerImpl, null), 3);
                }
                AndroidPopup_androidKt$Popup$2$1 androidPopup_androidKt$Popup$2$1 = this.$initializeRequest;
                if (androidPopup_androidKt$Popup$2$1 != null) {
                    androidPopup_androidKt$Popup$2$1.invoke(legacyTextInputMethodRequest);
                }
                androidLegacyPlatformTextInputServiceAdapter.currentRequest = legacyTextInputMethodRequest;
                this.label = 1;
                androidPlatformTextInputSession.startInputMethod(legacyTextInputMethodRequest, this);
                return coroutineSingletons;
            } catch (Throwable th) {
                androidLegacyPlatformTextInputServiceAdapter.currentRequest = null;
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidLegacyPlatformTextInputServiceAdapter$startInput$2(AndroidPopup_androidKt$Popup$2$1 androidPopup_androidKt$Popup$2$1, AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter, LegacyAdaptingPlatformTextInputModifierNode legacyAdaptingPlatformTextInputModifierNode, Continuation continuation) {
        super(2, continuation);
        this.$initializeRequest = androidPopup_androidKt$Popup$2$1;
        this.this$0 = androidLegacyPlatformTextInputServiceAdapter;
        this.$node = legacyAdaptingPlatformTextInputModifierNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AndroidLegacyPlatformTextInputServiceAdapter$startInput$2 androidLegacyPlatformTextInputServiceAdapter$startInput$2 = new AndroidLegacyPlatformTextInputServiceAdapter$startInput$2(this.$initializeRequest, this.this$0, this.$node, continuation);
        androidLegacyPlatformTextInputServiceAdapter$startInput$2.L$0 = obj;
        return androidLegacyPlatformTextInputServiceAdapter$startInput$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((AndroidLegacyPlatformTextInputServiceAdapter$startInput$2) create((AndroidPlatformTextInputSession) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1((AndroidPlatformTextInputSession) this.L$0, this.$initializeRequest, this.this$0, this.$node, null);
            this.label = 1;
            if (JobKt.coroutineScope(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new HttpException();
    }
}
