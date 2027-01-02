package com.sonora.player.ui.settings;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MediaLibrary$addRoot$2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class SettingsEntryKt$SettingsView$addFolder$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $folderProblem$delegate;
    public final /* synthetic */ MediaLibrary $library;
    public final /* synthetic */ String $path;
    public Set L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsEntryKt$SettingsView$addFolder$1(MediaLibrary mediaLibrary, String str, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$library = mediaLibrary;
        this.$path = str;
        this.$folderProblem$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SettingsEntryKt$SettingsView$addFolder$1(this.$library, this.$path, this.$folderProblem$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsEntryKt$SettingsView$addFolder$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Set set;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        MediaLibrary mediaLibrary = this.$library;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List roots = mediaLibrary.getRoots();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(roots, 10));
            Iterator it = roots.iterator();
            while (it.hasNext()) {
                arrayList.add(((FolderRoot) it.next()).id);
            }
            Set set2 = CollectionsKt.toSet(arrayList);
            this.L$0 = set2;
            this.label = 1;
            Object withContext = JobKt.withContext(mediaLibrary.env.main, new MediaLibrary$addRoot$2(mediaLibrary, this.$path, null), this);
            if (withContext != coroutineSingletons) {
                withContext = unit;
            }
            if (withContext == coroutineSingletons) {
                return coroutineSingletons;
            }
            set = set2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            set = this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        List roots2 = mediaLibrary.getRoots();
        if (roots2 == null || !roots2.isEmpty()) {
            Iterator it2 = roots2.iterator();
            while (it2.hasNext()) {
                if (!set.contains(((FolderRoot) it2.next()).id)) {
                    break;
                }
            }
        }
        if (!mediaLibrary.isScanning()) {
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = mediaLibrary.scanStatus$delegate;
            if (!StringsKt.isBlank((String) parcelableSnapshotMutableState.getValue())) {
                this.$folderProblem$delegate.setValue((String) parcelableSnapshotMutableState.getValue());
            }
        }
        return unit;
    }
}
