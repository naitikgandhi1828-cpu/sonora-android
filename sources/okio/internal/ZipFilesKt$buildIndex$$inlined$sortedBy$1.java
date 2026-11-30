package okio.internal;

import androidx.compose.foundation.layout.OffsetKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.DuplicateQuestion;
import com.sonora.player.library.LibraryGrouping$ArtistBucket;
import com.sonora.player.library.LibraryGrouping$GenreBucket;
import com.sonora.player.library.LibraryGrouping$albums$Sortable;
import com.sonora.player.library.Track;
import com.sonora.player.tags.MP4TagWriter$Patch;
import java.io.File;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;

/* loaded from: classes.dex */
public final class ZipFilesKt$buildIndex$$inlined$sortedBy$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ZipFilesKt$buildIndex$$inlined$sortedBy$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Okio.compareValues(((ZipEntry) obj).canonicalPath, ((ZipEntry) obj2).canonicalPath);
            case 1:
                String name = ((File) obj).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Locale locale = Locale.ROOT;
                String lowerCase = name.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String name2 = ((File) obj2).getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                String lowerCase2 = name2.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return Okio.compareValues(lowerCase, lowerCase2);
            case 2:
                return Okio.compareValues(((DuplicateQuestion) obj).id, ((DuplicateQuestion) obj2).id);
            case 3:
                String name3 = ((File) obj).getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = name3.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                String name4 = ((File) obj2).getName();
                Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                String lowerCase4 = name4.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                return Okio.compareValues(lowerCase3, lowerCase4);
            case 4:
                return Okio.compareValues(((LibraryGrouping$albums$Sortable) obj).artist, ((LibraryGrouping$albums$Sortable) obj2).artist);
            case OffsetKt.Right /* 5 */:
                String str = ((LibraryGrouping$ArtistBucket) ((Map.Entry) obj).getValue()).name;
                Locale locale3 = Locale.ROOT;
                String lowerCase5 = str.toLowerCase(locale3);
                Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                String lowerCase6 = ((LibraryGrouping$ArtistBucket) ((Map.Entry) obj2).getValue()).name.toLowerCase(locale3);
                Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                return Okio.compareValues(lowerCase5, lowerCase6);
            case OffsetKt.End /* 6 */:
                return Okio.compareValues((String) ((Pair) obj).first, (String) ((Pair) obj2).first);
            case 7:
                String str2 = ((LibraryGrouping$GenreBucket) ((Map.Entry) obj).getValue()).name;
                Locale locale4 = Locale.ROOT;
                String lowerCase7 = str2.toLowerCase(locale4);
                Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                String lowerCase8 = ((LibraryGrouping$GenreBucket) ((Map.Entry) obj2).getValue()).name.toLowerCase(locale4);
                Intrinsics.checkNotNullExpressionValue(lowerCase8, "toLowerCase(...)");
                return Okio.compareValues(lowerCase7, lowerCase8);
            case 8:
                return Okio.compareValues((Integer) ((Pair) obj2).second, (Integer) ((Pair) obj).second);
            case OffsetKt.Start /* 9 */:
                String displayTitle = ((Track) obj).getDisplayTitle();
                Locale locale5 = Locale.ROOT;
                String lowerCase9 = displayTitle.toLowerCase(locale5);
                Intrinsics.checkNotNullExpressionValue(lowerCase9, "toLowerCase(...)");
                String lowerCase10 = ((Track) obj2).getDisplayTitle().toLowerCase(locale5);
                Intrinsics.checkNotNullExpressionValue(lowerCase10, "toLowerCase(...)");
                return Okio.compareValues(lowerCase9, lowerCase10);
            case OffsetKt.Left /* 10 */:
                String displayArtist = ((Track) obj).getDisplayArtist();
                Locale locale6 = Locale.ROOT;
                String lowerCase11 = displayArtist.toLowerCase(locale6);
                Intrinsics.checkNotNullExpressionValue(lowerCase11, "toLowerCase(...)");
                String lowerCase12 = ((Track) obj2).getDisplayArtist().toLowerCase(locale6);
                Intrinsics.checkNotNullExpressionValue(lowerCase12, "toLowerCase(...)");
                return Okio.compareValues(lowerCase11, lowerCase12);
            case 11:
                String displayAlbum = ((Track) obj).getDisplayAlbum();
                Locale locale7 = Locale.ROOT;
                String lowerCase13 = displayAlbum.toLowerCase(locale7);
                Intrinsics.checkNotNullExpressionValue(lowerCase13, "toLowerCase(...)");
                String lowerCase14 = ((Track) obj2).getDisplayAlbum().toLowerCase(locale7);
                Intrinsics.checkNotNullExpressionValue(lowerCase14, "toLowerCase(...)");
                return Okio.compareValues(lowerCase13, lowerCase14);
            case 12:
                return Okio.compareValues(Long.valueOf(((Track) obj).dateAdded), Long.valueOf(((Track) obj2).dateAdded));
            case 13:
                return Okio.compareValues(Double.valueOf(((Track) obj).duration), Double.valueOf(((Track) obj2).duration));
            case 14:
                String fileName = ((Track) obj).getFileName();
                Locale locale8 = Locale.ROOT;
                String lowerCase15 = fileName.toLowerCase(locale8);
                Intrinsics.checkNotNullExpressionValue(lowerCase15, "toLowerCase(...)");
                String lowerCase16 = ((Track) obj2).getFileName().toLowerCase(locale8);
                Intrinsics.checkNotNullExpressionValue(lowerCase16, "toLowerCase(...)");
                return Okio.compareValues(lowerCase15, lowerCase16);
            case OffsetKt.Horizontal /* 15 */:
                return Okio.compareValues(Integer.valueOf(((Track) obj).playCount), Integer.valueOf(((Track) obj2).playCount));
            case 16:
                return Okio.compareValues(Integer.valueOf(((Track) obj).rating), Integer.valueOf(((Track) obj2).rating));
            case 17:
                Track track = (Track) obj;
                Integer num = track.discNumber;
                int intValue = (num != null ? num.intValue() : 1) * 1000;
                Integer num2 = track.trackNumber;
                Integer valueOf = Integer.valueOf(intValue + (num2 != null ? num2.intValue() : 0));
                Track track2 = (Track) obj2;
                Integer num3 = track2.discNumber;
                int intValue2 = (num3 != null ? num3.intValue() : 1) * 1000;
                Integer num4 = track2.trackNumber;
                return Okio.compareValues(valueOf, Integer.valueOf(intValue2 + (num4 != null ? num4.intValue() : 0)));
            default:
                return Okio.compareValues(Long.valueOf(((MP4TagWriter$Patch) obj).offset), Long.valueOf(((MP4TagWriter$Patch) obj2).offset));
        }
    }
}
