package com.sonora.player.audio;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.online.TagLookupCandidate;
import com.sonora.player.ui.tags.TagEditorField;
import com.sonora.player.ui.tags.TagEditorLogic;
import com.sonora.player.ui.tags.TagEditorModel;
import com.sonora.player.ui.tags.TagEditorModel$applyLookup$1;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.Regex;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final /* synthetic */ class LoudnessAnalyzer$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ LoudnessAnalyzer$$ExternalSyntheticLambda1(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f$1;
        Object obj4 = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                float[] samples = (float[]) obj;
                int intValue = ((Integer) obj2).intValue();
                Intrinsics.checkNotNullParameter(samples, "samples");
                int i = ((Ref$IntRef) obj3).element;
                LoudnessAccumulator loudnessAccumulator = (LoudnessAccumulator) obj4;
                loudnessAccumulator.getClass();
                int i2 = intValue * i;
                double d = 0.0d;
                for (int i3 = 0; i3 < i2; i3++) {
                    float abs = Math.abs(samples[i3]);
                    if (abs > loudnessAccumulator.peak) {
                        loudnessAccumulator.peak = abs;
                    }
                    d += r0 * r0;
                }
                loudnessAccumulator.sumSquares += d;
                loudnessAccumulator.count += i2;
                return Boolean.TRUE;
            default:
                TagLookupCandidate candidate = (TagLookupCandidate) obj;
                byte[] bArr = (byte[]) obj2;
                Intrinsics.checkNotNullParameter(candidate, "candidate");
                TagEditorModel tagEditorModel = (TagEditorModel) obj4;
                ContextScope contextScope = (ContextScope) obj3;
                Regex regex = TagEditorLogic.plainInteger;
                SnapshotStateMap snapshotStateMap = tagEditorModel.values;
                PersistentMap values = snapshotStateMap.getReadable$runtime_release().map;
                boolean showsPerSongFields = tagEditorModel.getShowsPerSongFields();
                Set mixed = (Set) tagEditorModel.mixed$delegate.getValue();
                Intrinsics.checkNotNullParameter(values, "values");
                Intrinsics.checkNotNullParameter(mixed, "mixed");
                LinkedHashMap linkedHashMap = new LinkedHashMap(values);
                if (showsPerSongFields) {
                    TagEditorLogic.applyLookup$fillText(linkedHashMap, TagEditorField.title, candidate.title);
                    TagEditorLogic.applyLookup$fillNumber(linkedHashMap, TagEditorField.trackNumber, candidate.trackNumber);
                }
                if (!tagEditorModel.isBatch || !mixed.contains(TagEditorField.artist)) {
                    TagEditorLogic.applyLookup$fillText(linkedHashMap, TagEditorField.artist, candidate.artist);
                }
                TagEditorLogic.applyLookup$fillText(linkedHashMap, TagEditorField.album, candidate.album);
                TagEditorLogic.applyLookup$fillText(linkedHashMap, TagEditorField.albumArtist, candidate.albumArtist);
                TagEditorLogic.applyLookup$fillText(linkedHashMap, TagEditorField.genre, candidate.genre);
                TagEditorLogic.applyLookup$fillNumber(linkedHashMap, TagEditorField.year, candidate.year);
                TagEditorLogic.applyLookup$fillNumber(linkedHashMap, TagEditorField.trackTotal, candidate.trackCount);
                TagEditorLogic.applyLookup$fillNumber(linkedHashMap, TagEditorField.discNumber, candidate.discNumber);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    TagEditorField tagEditorField = (TagEditorField) entry.getKey();
                    String str = (String) entry.getValue();
                    if (!Intrinsics.areEqual(snapshotStateMap.get(tagEditorField), str)) {
                        snapshotStateMap.put(tagEditorField, str);
                    }
                }
                if (bArr != null) {
                    JobKt.launch$default(contextScope, null, null, new TagEditorModel$applyLookup$1(bArr, tagEditorModel, null), 3);
                }
                return Unit.INSTANCE;
        }
    }
}
