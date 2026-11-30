package com.sonora.player.ui.settings;

import coil.util.Collections;
import com.sonora.player.App;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class SettingsEntryKt$SettingsView$4$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MediaLibrary $library;
    public final /* synthetic */ PlayerController $player;
    public int label;

    /* renamed from: com.sonora.player.ui.settings.SettingsEntryKt$SettingsView$4$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResultKt.throwOnFailure(obj);
            App.getArtwork().clear();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsEntryKt$SettingsView$4$1$1(MediaLibrary mediaLibrary, PlayerController playerController, Continuation continuation) {
        super(2, continuation);
        this.$library = mediaLibrary;
        this.$player = playerController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SettingsEntryKt$SettingsView$4$1$1(this.$library, this.$player, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsEntryKt$SettingsView$4$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, null);
            this.label = 1;
            if (JobKt.withContext(defaultIoScheduler, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MediaLibrary mediaLibrary = this.$library;
        StandaloneCoroutine standaloneCoroutine = mediaLibrary.saveJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        mediaLibrary.saveJob = null;
        mediaLibrary.pendingLibrary.set(null);
        mediaLibrary.pendingOverrides.set(null);
        if (mediaLibrary.isScanning()) {
            mediaLibrary.cancelScan();
        }
        StandaloneCoroutine standaloneCoroutine2 = mediaLibrary.groupJob;
        if (standaloneCoroutine2 != null) {
            standaloneCoroutine2.cancel(null);
        }
        mediaLibrary.groupJob = null;
        EmptyList emptyList = EmptyList.INSTANCE;
        mediaLibrary.setRoots(emptyList);
        MediaLibrary.replaceContents(mediaLibrary._tracks, emptyList);
        MediaLibrary.replaceContents(mediaLibrary._playlists, emptyList);
        mediaLibrary.setRecentlyPlayedIds(emptyList);
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        mediaLibrary.trackIndex = emptyMap;
        mediaLibrary.hiddenTracks = emptyList;
        mediaLibrary.hiddenIndex = emptyMap;
        mediaLibrary.keeperOfHidden = emptyMap;
        mediaLibrary.mergedGroups$delegate.setValue(emptyList);
        mediaLibrary.duplicateQuestions$delegate.setValue(emptyList);
        mediaLibrary.saveDuplicates();
        mediaLibrary.tagOverrideMap.clear();
        mediaLibrary.artworkOverrideMap.clear();
        mediaLibrary.applyGroups(Collections.build(emptyList));
        mediaLibrary.artwork.clear();
        App$$ExternalSyntheticLambda3 app$$ExternalSyntheticLambda3 = mediaLibrary.onLibraryWiped;
        if (app$$ExternalSyntheticLambda3 != null) {
            app$$ExternalSyntheticLambda3.invoke();
        }
        MediaLibrary.saveQueue.execute(new MediaLibrary$$ExternalSyntheticLambda5(mediaLibrary, mediaLibrary.storeFile, mediaLibrary.overridesFile, 0));
        this.$player.pruneQueue();
        return Unit.INSTANCE;
    }
}
