package com.sonora.player.ui.settings;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import com.sonora.player.library.ArtworkStore;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class SettingsEntryKt$StorageSection$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ArtworkStore $artwork;
    public final /* synthetic */ ParcelableSnapshotMutableLongState $artworkSize$delegate;
    public final /* synthetic */ MutableState $measured$delegate;
    public ParcelableSnapshotMutableLongState L$0;
    public int label;

    /* renamed from: com.sonora.player.ui.settings.SettingsEntryKt$StorageSection$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ ArtworkStore $artwork;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ArtworkStore artworkStore, Continuation continuation) {
            super(2, continuation);
            this.$artwork = artworkStore;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$artwork, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object createFailure;
            long j;
            ResultKt.throwOnFailure(obj);
            try {
                File[] listFiles = ((File) this.$artwork.directory$delegate.getValue()).listFiles();
                if (listFiles != null) {
                    j = 0;
                    for (File file : listFiles) {
                        j += file.length();
                    }
                } else {
                    j = 0;
                }
                createFailure = Long.valueOf(j);
            } catch (Throwable th) {
                createFailure = ResultKt.createFailure(th);
            }
            if (createFailure instanceof Result.Failure) {
                createFailure = 0L;
            }
            return new Long(((Number) createFailure).longValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsEntryKt$StorageSection$1$1(MutableState mutableState, ArtworkStore artworkStore, ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState, Continuation continuation) {
        super(2, continuation);
        this.$measured$delegate = mutableState;
        this.$artwork = artworkStore;
        this.$artworkSize$delegate = parcelableSnapshotMutableLongState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SettingsEntryKt$StorageSection$1$1(this.$measured$delegate, this.$artwork, this.$artworkSize$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsEntryKt$StorageSection$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        MutableState mutableState = this.$measured$delegate;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                this.label = 1;
                if (JobKt.delay(600L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                parcelableSnapshotMutableLongState = this.L$0;
                ResultKt.throwOnFailure(obj);
                parcelableSnapshotMutableLongState.setLongValue(((Number) obj).longValue());
                mutableState.setValue(Boolean.TRUE);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$artwork, null);
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState2 = this.$artworkSize$delegate;
        this.L$0 = parcelableSnapshotMutableLongState2;
        this.label = 2;
        obj = JobKt.withContext(defaultIoScheduler, anonymousClass1, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        parcelableSnapshotMutableLongState = parcelableSnapshotMutableLongState2;
        parcelableSnapshotMutableLongState.setLongValue(((Number) obj).longValue());
        mutableState.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }
}
