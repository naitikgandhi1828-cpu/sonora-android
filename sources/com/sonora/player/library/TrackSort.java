package com.sonora.player.library;

import androidx.compose.foundation.layout.OffsetKt;
import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import java.util.Comparator;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import okio.internal.ZipFilesKt$buildIndex$$inlined$sortedBy$1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class TrackSort {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ TrackSort[] $VALUES;
    public static final Object $cachedSerializer$delegate;
    public static final Companion Companion;
    public static final TrackSort dateAdded;
    public static final TrackSort trackNumber;
    public final String label;

    public final class Companion {
        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
        public final KSerializer serializer() {
            return (KSerializer) TrackSort.$cachedSerializer$delegate.getValue();
        }
    }

    static {
        TrackSort trackSort = new TrackSort(0, "title", "Title");
        TrackSort trackSort2 = new TrackSort(1, "artist", "Artist");
        TrackSort trackSort3 = new TrackSort(2, "album", "Album");
        TrackSort trackSort4 = new TrackSort(3, "dateAdded", "Date Added");
        dateAdded = trackSort4;
        TrackSort trackSort5 = new TrackSort(4, "duration", "Duration");
        TrackSort trackSort6 = new TrackSort(5, "trackNumber", "Track #");
        trackNumber = trackSort6;
        TrackSort[] trackSortArr = {trackSort, trackSort2, trackSort3, trackSort4, trackSort5, trackSort6, new TrackSort(6, "fileName", "File Name"), new TrackSort(7, "playCount", "Play Count"), new TrackSort(8, "rating", "Rating")};
        $VALUES = trackSortArr;
        $ENTRIES = new EnumEntriesList(trackSortArr);
        Companion = new Companion();
        $cachedSerializer$delegate = ResultKt.lazy(LazyThreadSafetyMode.PUBLICATION, new App$$ExternalSyntheticLambda3(16));
    }

    public TrackSort(int i, String str, String str2) {
        this.label = str2;
    }

    public static TrackSort valueOf(String str) {
        return (TrackSort) Enum.valueOf(TrackSort.class, str);
    }

    public static TrackSort[] values() {
        return (TrackSort[]) $VALUES.clone();
    }

    public final Comparator comparator(boolean z) {
        Comparator zipFilesKt$buildIndex$$inlined$sortedBy$1;
        switch (ordinal()) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                zipFilesKt$buildIndex$$inlined$sortedBy$1 = new ZipFilesKt$buildIndex$$inlined$sortedBy$1(9);
                break;
            case 1:
                zipFilesKt$buildIndex$$inlined$sortedBy$1 = new ZipFilesKt$buildIndex$$inlined$sortedBy$1(10);
                break;
            case 2:
                zipFilesKt$buildIndex$$inlined$sortedBy$1 = new ZipFilesKt$buildIndex$$inlined$sortedBy$1(11);
                break;
            case 3:
                zipFilesKt$buildIndex$$inlined$sortedBy$1 = new ZipFilesKt$buildIndex$$inlined$sortedBy$1(12);
                break;
            case 4:
                zipFilesKt$buildIndex$$inlined$sortedBy$1 = new ZipFilesKt$buildIndex$$inlined$sortedBy$1(13);
                break;
            case OffsetKt.Right /* 5 */:
                zipFilesKt$buildIndex$$inlined$sortedBy$1 = new ZipFilesKt$buildIndex$$inlined$sortedBy$1(17);
                break;
            case OffsetKt.End /* 6 */:
                zipFilesKt$buildIndex$$inlined$sortedBy$1 = new ZipFilesKt$buildIndex$$inlined$sortedBy$1(14);
                break;
            case 7:
                zipFilesKt$buildIndex$$inlined$sortedBy$1 = new ZipFilesKt$buildIndex$$inlined$sortedBy$1(15);
                break;
            case 8:
                zipFilesKt$buildIndex$$inlined$sortedBy$1 = new ZipFilesKt$buildIndex$$inlined$sortedBy$1(16);
                break;
            default:
                throw new HttpException();
        }
        if (!z) {
            zipFilesKt$buildIndex$$inlined$sortedBy$1 = zipFilesKt$buildIndex$$inlined$sortedBy$1.reversed();
        }
        if (this != trackNumber || z) {
            Intrinsics.checkNotNull(zipFilesKt$buildIndex$$inlined$sortedBy$1);
            return new TrackSort$comparator$$inlined$thenBy$1(zipFilesKt$buildIndex$$inlined$sortedBy$1, 0);
        }
        Intrinsics.checkNotNull(zipFilesKt$buildIndex$$inlined$sortedBy$1);
        return new TrackSort$comparator$$inlined$thenBy$1(zipFilesKt$buildIndex$$inlined$sortedBy$1, 2);
    }
}
