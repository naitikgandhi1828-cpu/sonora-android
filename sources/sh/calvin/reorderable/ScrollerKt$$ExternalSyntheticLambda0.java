package sh.calvin.reorderable;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntOffset;
import androidx.emoji2.text.MetadataRepo;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.library.ArtworkStore;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.common.Haptics;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.ThemeManager;
import com.sonora.player.ui.settings.SettingsEntryKt$FoldersSection$2$2$1$1$1$1;
import com.sonora.player.ui.settings.SettingsEntryKt$StorageSection$2$1$1;
import com.sonora.player.ui.tags.AutoTagModel;
import com.sonora.player.ui.tags.CoverPickerModel;
import com.sonora.player.ui.tags.TagEditorField;
import com.sonora.player.ui.tags.TagEditorLogic;
import com.sonora.player.ui.tags.TagEditorModel;
import com.sonora.player.ui.tags.TagEditorModel$findLyricsOnline$1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind$ENUM;
import kotlinx.serialization.internal.EnumDescriptor;
import kotlinx.serialization.internal.EnumSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonNames;
import kotlinx.serialization.json.internal.WriteModeKt;

/* loaded from: classes.dex */
public final /* synthetic */ class ScrollerKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ScrollerKt$$ExternalSyntheticLambda0(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String[] names;
        Unit unit = Unit.INSTANCE;
        Object obj = this.f$0;
        Object obj2 = this.f$1;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Float.valueOf(((Number) ((Function0) ((MutableState) obj).getValue()).invoke()).floatValue() / (((Number) ((MutableState) obj2).getValue()).floatValue() / 1000.0f));
            case 1:
                ((ParcelableSnapshotMutableLongState) obj).setLongValue(0L);
                JobKt.launch$default(App.scope, null, null, new SettingsEntryKt$StorageSection$2$1$1((ArtworkStore) obj2, null), 3);
                return unit;
            case 2:
                JobKt.launch$default(App.scope, null, null, new SettingsEntryKt$FoldersSection$2$2$1$1$1$1((MediaLibrary) obj, (FolderRoot) obj2, null), 3);
                return unit;
            case 3:
                ThemeManager themeManager = (ThemeManager) obj;
                themeManager.getClass();
                AppSettings appSettings = themeManager.settings;
                String str2 = ((Theme) obj2).id;
                appSettings.themeID$delegate.setValue(AppSettings.$$delegatedProperties[84], str2);
                themeManager.theme$delegate.setValue(Theme.Companion.access$resolve(str2, appSettings.getCustomAccentHex()));
                themeManager.recomputeArtworkColours();
                Haptics.perform(4);
                return unit;
            case 4:
                StandaloneCoroutine standaloneCoroutine = ((AutoTagModel) obj).searchJob;
                if (standaloneCoroutine != null) {
                    standaloneCoroutine.cancel(null);
                }
                ((Function0) obj2).invoke();
                return unit;
            case OffsetKt.Right /* 5 */:
                StandaloneCoroutine standaloneCoroutine2 = ((CoverPickerModel) obj).searchJob;
                if (standaloneCoroutine2 != null) {
                    standaloneCoroutine2.cancel(null);
                }
                ((Function0) obj2).invoke();
                return unit;
            case OffsetKt.End /* 6 */:
                ((CoverPickerModel) obj).search((ContextScope) obj2);
                return unit;
            case 7:
                return ((MediaLibrary) obj).tracks((List) obj2);
            case 8:
                TagEditorModel tagEditorModel = (TagEditorModel) obj;
                ContextScope contextScope = (ContextScope) obj2;
                Track track = (Track) CollectionsKt.firstOrNull(App.getLibrary().tracks(tagEditorModel.trackIds));
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = tagEditorModel.isFindingLyrics$delegate;
                if (!((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue() && track != null) {
                    Regex regex = TagEditorLogic.plainInteger;
                    SnapshotStateMap values = tagEditorModel.values;
                    Intrinsics.checkNotNullParameter(values, "values");
                    String firstNonEmpty = TagEditorLogic.firstNonEmpty(values.get(TagEditorField.artist), values.get(TagEditorField.albumArtist), track.artist);
                    String firstNonEmpty2 = TagEditorLogic.firstNonEmpty(values.get(TagEditorField.title), track.title);
                    if (firstNonEmpty2.length() == 0) {
                        firstNonEmpty2 = TagEditorLogic.fileNameTitle(track.getFileName());
                    }
                    String firstNonEmpty3 = TagEditorLogic.firstNonEmpty(values.get(TagEditorField.album), track.album);
                    double d = track.duration;
                    MetadataRepo metadataRepo = new MetadataRepo(firstNonEmpty, firstNonEmpty2, firstNonEmpty3, d > 0.0d ? Double.valueOf(d) : null);
                    if (StringsKt.trim(firstNonEmpty2).toString().length() == 0) {
                        tagEditorModel.setLyricsMessage("Add a title first so the song can be looked up.");
                    } else {
                        String obj3 = StringsKt.trim(tagEditorModel.value(TagEditorField.lyrics)).toString();
                        parcelableSnapshotMutableState.setValue(Boolean.TRUE);
                        tagEditorModel.setLyricsMessage(null);
                        StandaloneCoroutine standaloneCoroutine3 = tagEditorModel.lyricsJob;
                        if (standaloneCoroutine3 != null) {
                            standaloneCoroutine3.cancel(null);
                        }
                        tagEditorModel.lyricsJob = JobKt.launch$default(contextScope, null, null, new TagEditorModel$findLyricsOnline$1(tagEditorModel, obj3, metadataRepo, null), 3);
                    }
                }
                return unit;
            case OffsetKt.Start /* 9 */:
                EnumSerializer enumSerializer = (EnumSerializer) obj;
                enumSerializer.getClass();
                Enum[] enumArr = enumSerializer.values;
                EnumDescriptor enumDescriptor = new EnumDescriptor((String) obj2, enumArr.length);
                for (Enum r0 : enumArr) {
                    enumDescriptor.addElement(r0.name(), false);
                }
                return enumDescriptor;
            case OffsetKt.Left /* 10 */:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Json json = (Json) obj2;
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                boolean z = json.configuration.decodeEnumsCaseInsensitive && Intrinsics.areEqual(serialDescriptor.getKind(), SerialKind$ENUM.INSTANCE);
                WriteModeKt.namingStrategy(serialDescriptor, json);
                int elementsCount = serialDescriptor.getElementsCount();
                for (int i = 0; i < elementsCount; i++) {
                    List elementAnnotations = serialDescriptor.getElementAnnotations(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : elementAnnotations) {
                        if (obj4 instanceof JsonNames) {
                            arrayList.add(obj4);
                        }
                    }
                    JsonNames jsonNames = (JsonNames) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (jsonNames != null && (names = jsonNames.names()) != null) {
                        for (String str3 : names) {
                            if (z) {
                                str3 = str3.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(str3, "toLowerCase(...)");
                            }
                            WriteModeKt.buildDeserializationNamesMap$putOrThrow(linkedHashMap, serialDescriptor, str3, i);
                        }
                    }
                    if (z) {
                        str = serialDescriptor.getElementName(i).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(str, "toLowerCase(...)");
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        WriteModeKt.buildDeserializationNamesMap$putOrThrow(linkedHashMap, serialDescriptor, str, i);
                    }
                }
                return linkedHashMap.isEmpty() ? EmptyMap.INSTANCE : linkedHashMap;
            case 11:
                ReorderableLazyListState reorderableLazyListState = ((ReorderableCollectionItemScopeImpl) obj).reorderableLazyCollectionState;
                ReorderableLazyListKt$toLazyCollectionItemInfo$1 draggingItemLayoutInfo = reorderableLazyListState.getDraggingItemLayoutInfo();
                IntOffset intOffset = draggingItemLayoutInfo != null ? new IntOffset(draggingItemLayoutInfo.m761getOffsetnOccac()) : null;
                ReorderableLazyListKt$toLazyCollectionItemInfo$1 draggingItemLayoutInfo2 = reorderableLazyListState.getDraggingItemLayoutInfo();
                Integer valueOf = draggingItemLayoutInfo2 != null ? Integer.valueOf(draggingItemLayoutInfo2.getIndex()) : null;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = reorderableLazyListState.draggingItemKey$delegate;
                if (valueOf != null) {
                    reorderableLazyListState.previousDraggingItemKey$delegate.setValue(parcelableSnapshotMutableState2.getValue());
                    JobKt.launch$default(reorderableLazyListState.scope, null, null, new ReorderableLazyCollectionState$onDragStop$1(reorderableLazyListState, reorderableLazyListState.m763getDraggingItemOffsetF1C5BW0$reorderable_release(), null), 3);
                }
                reorderableLazyListState.draggingItemDraggedDelta$delegate.setValue(new Offset(0L));
                parcelableSnapshotMutableState2.setValue(null);
                reorderableLazyListState.draggingItemInitialOffset$delegate.setValue(new IntOffset(intOffset != null ? intOffset.packedValue : 0L));
                Scroller scroller = reorderableLazyListState.scroller;
                JobKt.launch$default(scroller.scope, null, null, new Scroller$tryStop$1(scroller, null), 3);
                reorderableLazyListState.oldDraggingItemIndex$delegate.setValue(null);
                reorderableLazyListState.predictedDraggingItemOffset$delegate.setValue(null);
                ((Function0) obj2).invoke();
                return unit;
            default:
                return Boolean.valueOf(((Long) obj).equals(((ReorderableLazyListState) obj2).draggingItemKey$delegate.getValue()));
        }
    }
}
