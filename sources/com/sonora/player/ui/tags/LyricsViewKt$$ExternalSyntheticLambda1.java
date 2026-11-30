package com.sonora.player.ui.tags;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.emoji2.text.MetadataRepo;
import coil.network.HttpException;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.DriveItem;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.DuplicateMemory;
import com.sonora.player.library.DuplicateQuestion;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Playlist;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.EQPreset;
import com.sonora.player.settings.ShuffleMode;
import com.sonora.player.tags.ArtworkChange;
import com.sonora.player.tags.TagSet;
import com.sonora.player.tags.online.OnlineLyrics;
import com.sonora.player.ui.browse.SongSelection;
import com.sonora.player.ui.browse.SongSelectionKt;
import com.sonora.player.ui.common.ControlsKt$PullToRefresh$1$1$1;
import com.sonora.player.ui.common.Haptics;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.Toasts;
import com.sonora.player.ui.dsp.DSPHomeViewKt;
import com.sonora.player.ui.nav.Navigator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.UIntArray;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.internal.ContextScope;
import okio.Okio;

/* loaded from: classes.dex */
public final /* synthetic */ class LyricsViewKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ LyricsViewKt$$ExternalSyntheticLambda1(SoftwareKeyboardController softwareKeyboardController, AutoTagModel autoTagModel, ContextScope contextScope) {
        this.$r8$classId = 12;
        this.f$0 = softwareKeyboardController;
        this.f$2 = autoTagModel;
        this.f$1 = contextScope;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02f8  */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object, java.util.Map] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        String str;
        Track track;
        Object tagEditorLogic$TagBuild$Tags;
        char c;
        TagSet copy$default;
        int i;
        int i2 = 4;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LyricsModel lyricsModel = (LyricsModel) this.f$0;
                lyricsModel.getClass();
                ContextScope contextScope = (ContextScope) this.f$1;
                Track track2 = (Track) this.f$2;
                Intrinsics.checkNotNullParameter(track2, "track");
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = lyricsModel.isSearching$delegate;
                if (!((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
                    parcelableSnapshotMutableState.setValue(Boolean.TRUE);
                    lyricsModel.setMessage(null);
                    Regex regex = TagEditorLogic.plainInteger;
                    String str2 = track2.title;
                    if (StringsKt.trim(str2).toString().length() == 0) {
                        str2 = TagEditorLogic.fileNameTitle(track2.getFileName());
                    }
                    String str3 = track2.artist;
                    if (str3.length() == 0) {
                        str3 = track2.albumArtist;
                    }
                    double d = track2.duration;
                    MetadataRepo metadataRepo = new MetadataRepo(str3, str2, track2.album, d > 0.0d ? Double.valueOf(d) : null);
                    StandaloneCoroutine standaloneCoroutine = lyricsModel.job;
                    if (standaloneCoroutine != null) {
                        standaloneCoroutine.cancel(null);
                    }
                    lyricsModel.job = JobKt.launch$default(contextScope, null, null, new LyricsModel$search$1(track2.id, lyricsModel, metadataRepo, null), 3);
                }
                return Unit.INSTANCE;
            case 1:
                List list = (List) ((State) this.f$2).getValue();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Track) it.next()).id);
                }
                List mutableList = CollectionsKt.toMutableList((Iterable) arrayList);
                Collections.shuffle(mutableList);
                PlayerController.play$default(2, (PlayerController) this.f$0, ((AlbumGroup) this.f$1).title, mutableList);
                Haptics.perform(1);
                return Unit.INSTANCE;
            case 2:
                MutableState mutableState = (MutableState) this.f$1;
                Set set = (Set) mutableState.getValue();
                DuplicateQuestion duplicateQuestion = (DuplicateQuestion) this.f$0;
                Intrinsics.checkNotNullParameter(set, "<this>");
                LinkedHashSet linkedHashSet = new LinkedHashSet(MapsKt__MapsKt.mapCapacity(set.size() + 1));
                linkedHashSet.addAll(set);
                linkedHashSet.add(duplicateQuestion.id);
                mutableState.setValue(linkedHashSet);
                ((MutableState) this.f$2).setValue(Boolean.FALSE);
                return Unit.INSTANCE;
            case 3:
                SnapshotStateList snapshotStateList = ((MediaLibrary) this.f$0).tracks;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList, 10));
                ListIterator listIterator = snapshotStateList.listIterator();
                while (true) {
                    ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                    if (!itr.hasNext()) {
                        List mutableList2 = CollectionsKt.toMutableList((Iterable) arrayList2);
                        Collections.shuffle(mutableList2);
                        ((AppSettings) this.f$1).setShuffleMode(ShuffleMode.tracks);
                        PlayerController.play$default(2, (PlayerController) this.f$2, "Shuffle All", mutableList2);
                        Haptics.perform(1);
                        return Unit.INSTANCE;
                    }
                    arrayList2.add(((Track) itr.next()).id);
                }
            case 4:
                Function0 function0 = (Function0) this.f$2;
                SongSelection songSelection = (SongSelection) this.f$1;
                ArrayList SelectionBar$chosen = SongSelectionKt.SelectionBar$chosen(songSelection, function0);
                if (!SelectionBar$chosen.isEmpty()) {
                    ((PlayerController) this.f$0).enqueue(SelectionBar$chosen, false);
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = Toasts.current$delegate;
                    Toasts.show(2500L, "Added " + SelectionBar$chosen.size() + " song" + (SelectionBar$chosen.size() != 1 ? "s" : "") + " to the queue", "text.append");
                    songSelection.end();
                }
                return Unit.INSTANCE;
            case OffsetKt.Right /* 5 */:
                MediaLibrary mediaLibrary = (MediaLibrary) this.f$0;
                List list2 = (List) this.f$1;
                SongSelection songSelection2 = (SongSelection) this.f$2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    Iterator it3 = mediaLibrary.mergedCopies((String) it2.next()).iterator();
                    while (it3.hasNext()) {
                        Track track3 = (Track) it3.next();
                        linkedHashMap.putIfAbsent(track3.id, track3);
                    }
                }
                Collection<Track> values = linkedHashMap.values();
                Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                for (Track track4 : values) {
                    ExecutorService executorService = MediaLibrary.saveQueue;
                    Intrinsics.checkNotNull(track4);
                    linkedHashSet2.add(Okio.tagOverrideKey(track4));
                }
                if (linkedHashMap.size() < 2 || linkedHashSet2.size() < 2) {
                    str = null;
                } else {
                    DuplicateMemory duplicateMemory = mediaLibrary.getDuplicateMemory();
                    LinkedHashSet linkedHashSet3 = new LinkedHashSet(linkedHashSet2);
                    ArrayList arrayList3 = new ArrayList();
                    for (List list3 : duplicateMemory.manualGroups) {
                        if (list3 == null || !list3.isEmpty()) {
                            Iterator it4 = list3.iterator();
                            while (it4.hasNext()) {
                                if (linkedHashSet3.contains((String) it4.next())) {
                                    linkedHashSet3.addAll(list3);
                                }
                            }
                        }
                        arrayList3.add(list3);
                    }
                    arrayList3.add(CollectionsKt.toList(linkedHashSet3));
                    mediaLibrary.setDuplicateMemory(DuplicateMemory.copy$default(duplicateMemory, false, null, null, arrayList3, null, 23));
                    mediaLibrary.saveDuplicates();
                    mediaLibrary.reconcileDuplicates();
                    mediaLibrary.save();
                    Set keySet = linkedHashMap.keySet();
                    Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
                    Object first = CollectionsKt.first(keySet);
                    Intrinsics.checkNotNullExpressionValue(first, "first(...)");
                    str = (String) first;
                    String str4 = (String) mediaLibrary.keeperOfHidden.get(str);
                    if (str4 != null) {
                        str = str4;
                    }
                }
                String displayTitle = (str == null || (track = mediaLibrary.track(str)) == null) ? null : track.getDisplayTitle();
                if (displayTitle != null) {
                    Haptics.success();
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = Toasts.current$delegate;
                    Toasts.show(2500L, "Merged into “" + displayTitle + "”", "arrow.triangle.merge");
                }
                songSelection2.end();
                return Unit.INSTANCE;
            case OffsetKt.End /* 6 */:
                ((MediaLibrary) this.f$0).addToPlaylist(((Playlist) this.f$1).id, Dimension.listOf(((Track) this.f$2).id));
                return Unit.INSTANCE;
            case 7:
                MutableState mutableState2 = (MutableState) this.f$0;
                if (!((Boolean) mutableState2.getValue()).booleanValue()) {
                    mutableState2.setValue(Boolean.TRUE);
                    JobKt.launch$default((ContextScope) this.f$1, null, null, new ControlsKt$PullToRefresh$1$1$1((MutableState) this.f$2, mutableState2, null), 3);
                }
                return Unit.INSTANCE;
            case 8:
                ((Function1) this.f$0).invoke(this.f$1);
                ((Function0) this.f$2).invoke();
                return Unit.INSTANCE;
            case OffsetKt.Start /* 9 */:
                ((Navigator) this.f$0).push(new ComposableLambdaImpl(-1586941853, new MenusKt$ThemedMenu$1.AnonymousClass1((DriveFolderRef) this.f$1, i2, (DriveItem) this.f$2), true));
                return Unit.INSTANCE;
            case OffsetKt.Left /* 10 */:
                List list4 = DSPHomeViewKt.soundTabs;
                DSPHomeViewKt.access$startSleepTimer(((ParcelableSnapshotMutableDoubleState) this.f$2).getDoubleValue(), (AppSettings) this.f$0, (Function0) this.f$1);
                return Unit.INSTANCE;
            case 11:
                AppSettings appSettings = (AppSettings) this.f$0;
                EQPreset eQPreset = (EQPreset) this.f$1;
                EQPreset.Companion.getClass();
                ArrayList flatBands = EQPreset.Companion.flatBands();
                List list5 = eQPreset.bands;
                if (list5.size() < flatBands.size()) {
                    list5 = CollectionsKt.plus((Collection) list5, (Iterable) CollectionsKt.drop(list5.size(), flatBands));
                }
                if (list5.size() > flatBands.size()) {
                    list5 = CollectionsKt.take(list5, flatBands.size());
                }
                appSettings.setEqBands(list5);
                appSettings.setEqPreampDB(eQPreset.preampDB);
                appSettings.setSelectedPresetName(eQPreset.name);
                appSettings.eqEnabled$delegate.setValue(AppSettings.$$delegatedProperties[22], Boolean.TRUE);
                ((Function0) this.f$2).invoke();
                Haptics.perform(4);
                return Unit.INSTANCE;
            case 12:
                SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) this.f$0;
                if (softwareKeyboardController != null) {
                    ((DelegatingSoftwareKeyboardController) softwareKeyboardController).hide();
                }
                ((AutoTagModel) this.f$2).runSearch((ContextScope) this.f$1);
                return Unit.INSTANCE;
            case 13:
                OnlineLyrics onlineLyrics = (OnlineLyrics) this.f$1;
                LyricsModel lyricsModel2 = (LyricsModel) this.f$0;
                lyricsModel2.getClass();
                String text = onlineLyrics.text;
                Intrinsics.checkNotNullParameter(text, "text");
                Track track5 = (Track) this.f$2;
                Intrinsics.checkNotNullParameter(track5, "track");
                if (!lyricsModel2.isSaving()) {
                    lyricsModel2.isSaving$delegate.setValue(Boolean.TRUE);
                    lyricsModel2.setMessage(null);
                    TagSet tagSet = new TagSet(null, null, null, null, null, null, null, text, 2047);
                    ExecutorService executorService2 = MediaLibrary.saveQueue;
                    JobKt.launch$default(App.scope, null, null, new LyricsModel$save$1(track5, tagSet, Okio.canWriteTags(track5), lyricsModel2, null), 3);
                }
                return Unit.INSTANCE;
            default:
                char c2 = '\b';
                ((FocusOwnerImpl) ((FocusOwner) this.f$0)).m256clearFocusI7lrPNg(8, false, true);
                TagEditorModel tagEditorModel = (TagEditorModel) this.f$1;
                Function0 dismiss = (Function0) this.f$2;
                Intrinsics.checkNotNullParameter(dismiss, "dismiss");
                if (!tagEditorModel.isSaving()) {
                    Regex regex2 = TagEditorLogic.plainInteger;
                    PersistentMap values2 = tagEditorModel.values.getReadable$runtime_release().map;
                    boolean showsPerSongFields = tagEditorModel.getShowsPerSongFields();
                    Intrinsics.checkNotNullParameter(values2, "values");
                    ?? originals = tagEditorModel.originals;
                    Intrinsics.checkNotNullParameter(originals, "originals");
                    TagSet tags = new TagSet(null, null, null, null, null, null, null, null, 4095);
                    EnumEntriesList enumEntriesList = TagEditorField.$ENTRIES;
                    enumEntriesList.getClass();
                    UIntArray.Iterator iterator = new UIntArray.Iterator(4, enumEntriesList);
                    while (iterator.hasNext()) {
                        TagEditorField field = (TagEditorField) iterator.next();
                        Intrinsics.checkNotNullParameter(field, "field");
                        String str5 = (String) values2.get(field);
                        if (str5 == null) {
                            str5 = "";
                        }
                        String str6 = (String) originals.get(field);
                        if (str5.equals(str6 == null ? "" : str6) || ((field == TagEditorField.title || field == TagEditorField.trackNumber || field == TagEditorField.lyrics) && !showsPerSongFields)) {
                            c = c2;
                        } else {
                            String str7 = (String) values2.get(field);
                            if (str7 == null) {
                                str7 = "";
                            }
                            if (field.isNumeric()) {
                                String obj = StringsKt.trim(str7).toString();
                                if (obj.length() > 0) {
                                    Integer intOrNull = TagEditorLogic.plainInteger.matches(obj) ? StringsKt__StringsJVMKt.toIntOrNull(obj) : null;
                                    if (intOrNull == null || intOrNull.intValue() < 0 || intOrNull.intValue() > 9999) {
                                        tagEditorLogic$TagBuild$Tags = new TagEditorLogic$TagBuild$Invalid(field.getLabel().concat(" must be a whole number from 0 to 9999."));
                                        if (!(tagEditorLogic$TagBuild$Tags instanceof TagEditorLogic$TagBuild$Invalid)) {
                                            tagEditorModel.validationMessage$delegate.setValue(((TagEditorLogic$TagBuild$Invalid) tagEditorLogic$TagBuild$Tags).message);
                                        } else {
                                            if (!(tagEditorLogic$TagBuild$Tags instanceof TagEditorLogic$TagBuild$Tags)) {
                                                throw new HttpException();
                                            }
                                            TagSet tagSet2 = ((TagEditorLogic$TagBuild$Tags) tagEditorLogic$TagBuild$Tags).tags;
                                            if (tagSet2.isEmpty() && (tagEditorModel.getArtwork() instanceof ArtworkChange.Keep)) {
                                                dismiss.invoke();
                                            } else {
                                                ArtworkChange artwork = tagEditorModel.getArtwork();
                                                boolean booleanValue = ((Boolean) tagEditorModel.writeToFiles$delegate.getValue()).booleanValue();
                                                tagEditorModel.isSaving$delegate.setValue(Boolean.TRUE);
                                                JobKt.launch$default(App.scope, null, null, new TagEditorModel$save$1(tagEditorModel.trackIds, tagSet2, artwork, booleanValue, tagEditorModel, null), 3);
                                            }
                                        }
                                    } else {
                                        i = intOrNull.intValue();
                                    }
                                } else {
                                    i = 0;
                                }
                                Intrinsics.checkNotNullParameter(tags, "tags");
                                int ordinal = field.ordinal();
                                if (ordinal == 3) {
                                    c = '\b';
                                    copy$default = TagSet.copy$default(tags, null, null, null, null, null, null, null, Integer.valueOf(i), null, null, null, null, 3967);
                                } else if (ordinal != 4) {
                                    c = '\b';
                                    if (ordinal == 8) {
                                        copy$default = TagSet.copy$default(tags, null, null, null, null, null, null, Integer.valueOf(i), null, null, null, null, null, 4031);
                                    } else if (ordinal == 9) {
                                        copy$default = TagSet.copy$default(tags, null, null, null, null, null, null, null, null, null, Integer.valueOf(i), null, null, 3583);
                                    }
                                } else {
                                    c = '\b';
                                    copy$default = TagSet.copy$default(tags, null, null, null, null, null, null, null, null, Integer.valueOf(i), null, null, null, 3839);
                                }
                                tags = copy$default;
                            } else {
                                c = c2;
                                String text2 = (field == TagEditorField.lyrics || field == TagEditorField.comment) ? str7 : StringsKt.trim(str7).toString();
                                Intrinsics.checkNotNullParameter(text2, "text");
                                Intrinsics.checkNotNullParameter(tags, "tags");
                                switch (field.ordinal()) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        copy$default = TagSet.copy$default(tags, text2, null, null, null, null, null, null, null, null, null, null, null, 4094);
                                        tags = copy$default;
                                        break;
                                    case 1:
                                        copy$default = TagSet.copy$default(tags, null, text2, null, null, null, null, null, null, null, null, null, null, 4093);
                                        tags = copy$default;
                                        break;
                                    case 2:
                                        copy$default = TagSet.copy$default(tags, null, null, null, null, null, text2, null, null, null, null, null, null, 4063);
                                        tags = copy$default;
                                        break;
                                    case 3:
                                    case 4:
                                    case 8:
                                    case OffsetKt.Start /* 9 */:
                                        break;
                                    case OffsetKt.Right /* 5 */:
                                        copy$default = TagSet.copy$default(tags, null, null, null, text2, null, null, null, null, null, null, null, null, 4087);
                                        tags = copy$default;
                                        break;
                                    case OffsetKt.End /* 6 */:
                                        copy$default = TagSet.copy$default(tags, null, null, text2, null, null, null, null, null, null, null, null, null, 4091);
                                        tags = copy$default;
                                        break;
                                    case 7:
                                        copy$default = TagSet.copy$default(tags, null, null, null, null, text2, null, null, null, null, null, null, null, 4079);
                                        tags = copy$default;
                                        break;
                                    case OffsetKt.Left /* 10 */:
                                        copy$default = TagSet.copy$default(tags, null, null, null, null, null, null, null, null, null, null, text2, null, 3071);
                                        tags = copy$default;
                                        break;
                                    case 11:
                                        copy$default = TagSet.copy$default(tags, null, null, null, null, null, null, null, null, null, null, null, text2, 2047);
                                        tags = copy$default;
                                        break;
                                    default:
                                        throw new HttpException();
                                }
                            }
                        }
                        c2 = c;
                    }
                    tagEditorLogic$TagBuild$Tags = new TagEditorLogic$TagBuild$Tags(tags);
                    if (!(tagEditorLogic$TagBuild$Tags instanceof TagEditorLogic$TagBuild$Invalid)) {
                    }
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ LyricsViewKt$$ExternalSyntheticLambda1(Object obj, Object obj2, Object obj3, int i) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    public /* synthetic */ LyricsViewKt$$ExternalSyntheticLambda1(ContextScope contextScope, MutableState mutableState, MutableState mutableState2) {
        this.$r8$classId = 7;
        this.f$1 = contextScope;
        this.f$0 = mutableState;
        this.f$2 = mutableState2;
    }
}
