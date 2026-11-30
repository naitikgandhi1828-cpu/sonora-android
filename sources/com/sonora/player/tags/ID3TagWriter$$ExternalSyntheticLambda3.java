package com.sonora.player.tags;

import androidx.activity.result.ActivityResult;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.Slide;
import androidx.compose.animation.TransitionData;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.draw.CacheDrawScope$onDrawBehind$1;
import androidx.compose.ui.unit.IntOffset;
import androidx.media3.extractor.ts.TsUtil;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.Track;
import com.sonora.player.library.TrackSort;
import com.sonora.player.settings.ReverbEngine;
import com.sonora.player.tags.online.LookupHTTP;
import com.sonora.player.tags.online.MusicBrainzLookup;
import com.sonora.player.ui.browse.SearchScope;
import com.sonora.player.ui.browse.StorageGate;
import com.sonora.player.ui.browse.TrackEntry;
import com.sonora.player.ui.dsp.DspFormat;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonObject$$ExternalSyntheticLambda0;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final /* synthetic */ class ID3TagWriter$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ID3TagWriter$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        boolean z = false;
        str = "";
        int i = 3;
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ID3TagWriter$Frame it = (ID3TagWriter$Frame) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.id.equals("COMM")) {
                    byte[] bArr = it.body;
                    if (bArr.length >= 4) {
                        int u8 = BytesKt.u8(0, bArr);
                        List list = ID3.genres;
                        str = StringsKt.trim(ID3.decodeText(u8, 4, ID3.terminator(bArr, 4, u8), bArr), 65279);
                    }
                    if (!StringsKt__StringsJVMKt.startsWith(str, "iTun", false)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                ID3TagWriter$Frame it2 = (ID3TagWriter$Frame) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it2.id, "USLT"));
            case 2:
                ID3TagWriter$Frame it3 = (ID3TagWriter$Frame) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it3.id, "APIC"));
            case 3:
                ID3TagWriter$Frame it4 = (ID3TagWriter$Frame) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it4.id, "APIC"));
            case 4:
                MP4TagWriter$Item it5 = (MP4TagWriter$Item) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it5.type, "trkn"));
            case OffsetKt.Right /* 5 */:
                MP4TagWriter$Item it6 = (MP4TagWriter$Item) obj;
                Intrinsics.checkNotNullParameter(it6, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it6.type, "disk"));
            case OffsetKt.End /* 6 */:
                MP4TagWriter$Item it7 = (MP4TagWriter$Item) obj;
                Intrinsics.checkNotNullParameter(it7, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it7.type, "covr"));
            case 7:
                MP4TagWriter$Item it8 = (MP4TagWriter$Item) obj;
                Intrinsics.checkNotNullParameter(it8, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it8.type, "covr"));
            case 8:
                JsonBuilder Json = (JsonBuilder) obj;
                Intrinsics.checkNotNullParameter(Json, "$this$Json");
                Json.ignoreUnknownKeys = true;
                return unit;
            case OffsetKt.Start /* 9 */:
                Pair pair = (Pair) obj;
                Intrinsics.checkNotNullParameter(pair, "<destruct>");
                String str2 = (String) pair.first;
                String str3 = (String) pair.second;
                LookupHTTP lookupHTTP = LookupHTTP.INSTANCE;
                return ErrorCode$EnumUnboxingLocalUtility.m(LookupHTTP.encode(str2), "=", LookupHTTP.encode(str3));
            case OffsetKt.Left /* 10 */:
                MusicBrainzLookup.ArtistCredit it9 = (MusicBrainzLookup.ArtistCredit) obj;
                Intrinsics.checkNotNullParameter(it9, "it");
                String str4 = it9.name;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = it9.joinphrase;
                return str4.concat(str5 != null ? str5 : "");
            case 11:
                Track it10 = (Track) obj;
                Intrinsics.checkNotNullParameter(it10, "it");
                return it10;
            case 12:
                TrackEntry it11 = (TrackEntry) obj;
                Intrinsics.checkNotNullParameter(it11, "it");
                return it11.track;
            case 13:
                TrackEntry it12 = (TrackEntry) obj;
                Intrinsics.checkNotNullParameter(it12, "it");
                return it12.track;
            case 14:
                Track it13 = (Track) obj;
                Intrinsics.checkNotNullParameter(it13, "it");
                return it13;
            case OffsetKt.Horizontal /* 15 */:
                AlbumGroup it14 = (AlbumGroup) obj;
                Intrinsics.checkNotNullParameter(it14, "it");
                return it14.id;
            case 16:
                Intrinsics.checkNotNullParameter((AlbumGroup) obj, "it");
                return "album";
            case 17:
                TrackSort it15 = (TrackSort) obj;
                Intrinsics.checkNotNullParameter(it15, "it");
                return it15.label;
            case 18:
                Track it16 = (Track) obj;
                Intrinsics.checkNotNullParameter(it16, "it");
                return it16.id;
            case 19:
                Intrinsics.checkNotNullParameter((Track) obj, "it");
                return "recent";
            case 20:
                ((Long) obj).getClass();
                return unit;
            case 21:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case 22:
                SearchScope it17 = (SearchScope) obj;
                Intrinsics.checkNotNullParameter(it17, "it");
                return it17.rawValue;
            case 23:
                Intrinsics.checkNotNullParameter((ActivityResult) obj, "it");
                StorageGate storageGate = StorageGate.INSTANCE;
                StorageGate.refresh();
                return unit;
            case 24:
                return String.valueOf(obj);
            case 25:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 26:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 27:
                ReverbEngine it18 = (ReverbEngine) obj;
                Intrinsics.checkNotNullParameter(it18, "it");
                return it18.label;
            case 28:
                return DspFormat.INSTANCE.frequencyLabel((float) ((Double) obj).doubleValue());
            default:
                AnimatedContentTransitionScopeImpl AnimatedContent = (AnimatedContentTransitionScopeImpl) obj;
                Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                if (((Number) ((Pair) AnimatedContent.getTargetState()).second).intValue() >= ((Number) ((Pair) AnimatedContent.getInitialState()).second).intValue()) {
                    JsonObject$$ExternalSyntheticLambda0 jsonObject$$ExternalSyntheticLambda0 = new JsonObject$$ExternalSyntheticLambda0(1);
                    TwoWayConverterImpl twoWayConverterImpl = EnterExitTransitionKt.TransformOriginVectorConverter;
                    Object obj2 = VisibilityThresholdsKt.visibilityThresholdMap;
                    return new ContentTransform(new EnterTransitionImpl(new TransitionData(null, new Slide(new CacheDrawScope$onDrawBehind$1(i, jsonObject$$ExternalSyntheticLambda0), AnimatableKt.spring$default(0.0f, 400.0f, new IntOffset(TsUtil.IntOffset(1, 1)), 1)), null, null, false, null, 61)).plus(EnterExitTransitionKt.fadeIn$default(null, 3)), EnterExitTransitionKt.fadeOut$default(null, 3));
                }
                EnterTransitionImpl fadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
                JsonObject$$ExternalSyntheticLambda0 jsonObject$$ExternalSyntheticLambda02 = new JsonObject$$ExternalSyntheticLambda0(2);
                Object obj3 = VisibilityThresholdsKt.visibilityThresholdMap;
                return new ContentTransform(fadeIn$default, new ExitTransitionImpl(new TransitionData(null, new Slide(new CacheDrawScope$onDrawBehind$1(5, jsonObject$$ExternalSyntheticLambda02), AnimatableKt.spring$default(0.0f, 400.0f, new IntOffset(TsUtil.IntOffset(1, 1)), 1)), null, null, false, null, 61)).plus(EnterExitTransitionKt.fadeOut$default(null, 3)));
        }
    }
}
