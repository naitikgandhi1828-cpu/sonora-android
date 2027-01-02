package com.sonora.player.audio;

import android.os.Build;
import android.view.View;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.text.input.internal.Api34StartStylusHandwriting;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.ui.platform.MotionDurationScaleImpl;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.util.Log;
import androidx.media3.session.MediaLibraryService$MediaLibrarySession;
import androidx.media3.session.MediaLibrarySessionImpl;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableList;
import com.sonora.player.audio.EQRouteMemory$start$4;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.dsp.DSPHomeViewKt$$ExternalSyntheticLambda21;
import com.sonora.player.ui.player.PullToDismiss;
import com.sonora.player.ui.player.PullToDismiss$$ExternalSyntheticLambda0;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class PlaybackService$onCreate$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AppSettings $settings;
    public int label;
    public final /* synthetic */ PlaybackService this$0;

    /* renamed from: com.sonora.player.audio.PlaybackService$onCreate$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass2(int i, Object obj) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
        
            if (r9 != r1) goto L18;
         */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, Continuation continuation) {
            Object animate$default;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    List list = (List) obj;
                    MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession = ((PlaybackService) this.this$0).session;
                    if (mediaLibraryService$MediaLibrarySession != null) {
                        Log.checkNotNull(list, "layout must not be null");
                        ImmutableList copyOf = ImmutableList.copyOf((Collection) list);
                        MediaLibrarySessionImpl mediaLibrarySessionImpl = mediaLibraryService$MediaLibrarySession.impl;
                        mediaLibrarySessionImpl.customLayout = copyOf;
                        mediaLibrarySessionImpl.playerWrapper.customLayout = copyOf;
                        mediaLibrarySessionImpl.dispatchRemoteControllerTaskWithoutReturn(new Snapshot$Companion$$ExternalSyntheticLambda0(20, copyOf));
                    }
                    return Unit.INSTANCE;
                case 1:
                    LoaderManagerImpl loaderManagerImpl = (LoaderManagerImpl) this.this$0;
                    if (Build.VERSION.SDK_INT >= 34) {
                        Api34StartStylusHandwriting.INSTANCE.startStylusHandwriting(loaderManagerImpl.getImm(), (View) loaderManagerImpl.mLifecycleOwner);
                    }
                    return Unit.INSTANCE;
                case 2:
                    ((MotionDurationScaleImpl) this.this$0).scaleFactor$delegate.setFloatValue(((Number) obj).floatValue());
                    return Unit.INSTANCE;
                case 3:
                    boolean booleanValue = ((Boolean) obj).booleanValue();
                    Unit unit = Unit.INSTANCE;
                    if (!booleanValue) {
                        return unit;
                    }
                    PullToDismiss pullToDismiss = (PullToDismiss) this.this$0;
                    boolean z = pullToDismiss.closing;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = pullToDismiss.offset$delegate;
                    if (z || parcelableSnapshotMutableFloatState.getFloatValue() != 0.0f) {
                        pullToDismiss.closing = false;
                        if (parcelableSnapshotMutableFloatState.getFloatValue() != 0.0f) {
                            animate$default = AnimatableKt.animate$default(parcelableSnapshotMutableFloatState.getFloatValue(), 0.0f, Contexts.swiftSpring(0.35d, 0.9d, new Float(0.5f)), new PullToDismiss$$ExternalSyntheticLambda0(pullToDismiss, 2), continuation, 4);
                            break;
                        }
                    }
                    animate$default = unit;
                    return animate$default == coroutineSingletons ? animate$default : unit;
                case 4:
                    ((MutableState) this.this$0).setValue(Boolean.valueOf(((String) obj) != null));
                    return Unit.INSTANCE;
                default:
                    ((Ref$ObjectRef) this.this$0).element = obj;
                    throw new AbortFlowException(this);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackService$onCreate$1(AppSettings appSettings, PlaybackService playbackService, Continuation continuation) {
        super(2, continuation);
        this.$settings = appSettings;
        this.this$0 = playbackService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PlaybackService$onCreate$1(this.$settings, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PlaybackService$onCreate$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ConnectionPool snapshotFlow = AnchoredGroupPath.snapshotFlow(new DSPHomeViewKt$$ExternalSyntheticLambda21(this.$settings, 3));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0, this.this$0);
            this.label = 1;
            Object collect = snapshotFlow.collect(new EQRouteMemory$start$4.AnonymousClass2(new Ref$IntRef(), 7, anonymousClass2), this);
            if (collect != coroutineSingletons) {
                collect = unit;
            }
            if (collect == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
