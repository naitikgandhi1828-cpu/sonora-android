package com.sonora.player.ui.tags;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.emoji2.text.MetadataRepo;
import com.sonora.player.tags.online.LookupImages;
import com.sonora.player.tags.online.OnlineLyrics;
import com.sonora.player.tags.online.TagLookupError;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class TagEditorModel$findLyricsOnline$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $existing;
    public final /* synthetic */ MetadataRepo $query;
    public int label;
    public final /* synthetic */ TagEditorModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagEditorModel$findLyricsOnline$1(TagEditorModel tagEditorModel, String str, MetadataRepo metadataRepo, Continuation continuation) {
        super(2, continuation);
        this.this$0 = tagEditorModel;
        this.$existing = str;
        this.$query = metadataRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TagEditorModel$findLyricsOnline$1(this.this$0, this.$existing, this.$query, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TagEditorModel$findLyricsOnline$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String obj2;
        String str;
        String str2 = this.$existing;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        TagEditorModel tagEditorModel = this.this$0;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                TagEditorModel$findLyricsOnline$1$found$1 tagEditorModel$findLyricsOnline$1$found$1 = new TagEditorModel$findLyricsOnline$1$found$1(this.$query, null);
                this.label = 1;
                obj = JobKt.withContext(defaultScheduler, tagEditorModel$findLyricsOnline$1$found$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            OnlineLyrics onlineLyrics = (OnlineLyrics) obj;
            boolean z = onlineLyrics.isInstrumental;
            String str3 = onlineLyrics.artistName;
            String str4 = onlineLyrics.trackName;
            if (z) {
                tagEditorModel.setLyricsMessage("LRCLIB lists “" + str4 + "” as an instrumental, so there are no lyrics to add.");
            } else {
                int length = str2.length();
                SnapshotStateMap snapshotStateMap = tagEditorModel.values;
                String str5 = onlineLyrics.text;
                if (length > 0 && !str2.equals(StringsKt.trim(str5).toString())) {
                    tagEditorModel.previousLyrics$delegate.setValue((String) snapshotStateMap.get(TagEditorField.lyrics));
                }
                snapshotStateMap.put(TagEditorField.lyrics, str5);
                String concat = str3.length() == 0 ? "" : " by ".concat(str3);
                if (str2.length() == 0) {
                    str = "Lyrics found for “" + str4 + "”" + concat + ". Check them, then tap Save.";
                } else {
                    str = "Replaced the lyrics with LRCLIB's for “" + str4 + "”" + concat + ". Tap Restore Previous Lyrics to undo.";
                }
                tagEditorModel.setLyricsMessage(str);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            if (e2 instanceof TagLookupError) {
                int i2 = TagLookupError.$r8$clinit;
                if (e2.equals(LookupImages.getNoResults())) {
                    obj2 = "No lyrics found for this song on LRCLIB.";
                    tagEditorModel.setLyricsMessage(obj2);
                }
            }
            String message = e2.getMessage();
            obj2 = message == null ? e2.toString() : message;
            tagEditorModel.setLyricsMessage(obj2);
        }
        tagEditorModel.isFindingLyrics$delegate.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }
}
