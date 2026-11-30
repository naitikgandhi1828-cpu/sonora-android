package com.sonora.player.drive;

import androidx.collection.MutableLongIntMap;
import androidx.compose.ui.semantics.SemanticsNode;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.LibraryGrouping$albums$Sortable;
import com.sonora.player.library.TrackSort$comparator$$inlined$thenBy$1;
import java.io.File;
import java.text.Collator;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.Okio;
import okio.internal.ZipFilesKt$buildIndex$$inlined$sortedBy$1;

/* loaded from: classes.dex */
public final class DriveNameOrder implements Comparator {
    public final /* synthetic */ int $r8$classId;
    public final Object collator;

    public /* synthetic */ DriveNameOrder(int i, Object obj) {
        this.$r8$classId = i;
        this.collator = obj;
    }

    public static int runEnd(int i, String str, boolean z) {
        while (i < str.length()) {
            char charAt = str.charAt(i);
            boolean z2 = false;
            if ('0' <= charAt && charAt < ':') {
                z2 = true;
            }
            if (z2 != z) {
                break;
            }
            i++;
        }
        return i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return compare((String) obj, (String) obj2);
            case 1:
                long longValue = ((Number) obj).longValue();
                MutableLongIntMap mutableLongIntMap = (MutableLongIntMap) this.collator;
                return Okio.compareValues(Integer.valueOf(mutableLongIntMap.get(longValue)), Integer.valueOf(mutableLongIntMap.get(((Number) obj2).longValue())));
            case 2:
                int compare = ((TrackSort$comparator$$inlined$thenBy$1) this.collator).compare(obj, obj2);
                return compare != 0 ? compare : Okio.compareValues(Integer.valueOf(((SemanticsNode) obj).id), Integer.valueOf(((SemanticsNode) obj2).id));
            case 3:
                int compare2 = ((ZipFilesKt$buildIndex$$inlined$sortedBy$1) this.collator).compare(obj, obj2);
                return compare2 != 0 ? compare2 : Okio.compareValues(((File) obj).getName(), ((File) obj2).getName());
            case 4:
                int compare3 = ((ZipFilesKt$buildIndex$$inlined$sortedBy$1) this.collator).compare(obj, obj2);
                return compare3 != 0 ? compare3 : Okio.compareValues(Integer.valueOf(((LibraryGrouping$albums$Sortable) obj).year), Integer.valueOf(((LibraryGrouping$albums$Sortable) obj2).year));
            default:
                int compare4 = ((DriveNameOrder) this.collator).compare(obj, obj2);
                return compare4 != 0 ? compare4 : Okio.compareValues(((LibraryGrouping$albums$Sortable) obj).title, ((LibraryGrouping$albums$Sortable) obj2).title);
        }
    }

    public DriveNameOrder() {
        this.$r8$classId = 0;
        Collator collator = Collator.getInstance();
        collator.setStrength(1);
        this.collator = collator;
    }

    public int compare(String a, String b) {
        int runEnd;
        int runEnd2;
        char charAt;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        int i = 0;
        int i2 = 0;
        while (i < a.length() && i2 < b.length()) {
            char charAt2 = a.charAt(i);
            if (('0' <= charAt2 && charAt2 < ':') && '0' <= (charAt = b.charAt(i2)) && charAt < ':') {
                runEnd = runEnd(i, a, true);
                runEnd2 = runEnd(i2, b, true);
                String substring = a.substring(i, runEnd);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                String trimStart = StringsKt.trimStart(substring, '0');
                String substring2 = b.substring(i2, runEnd2);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                String trimStart2 = StringsKt.trimStart(substring2, '0');
                if (trimStart.length() != trimStart2.length()) {
                    return Intrinsics.compare(trimStart.length(), trimStart2.length());
                }
                int compareTo = trimStart.compareTo(trimStart2);
                if (compareTo != 0) {
                    return compareTo;
                }
            } else {
                runEnd = runEnd(i, a, false);
                runEnd2 = runEnd(i2, b, false);
                String substring3 = a.substring(i, runEnd);
                Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)");
                String substring4 = b.substring(i2, runEnd2);
                Intrinsics.checkNotNullExpressionValue(substring4, "substring(...)");
                int compare = ((Collator) this.collator).compare(substring3, substring4);
                if (compare != 0) {
                    return compare;
                }
            }
            i = runEnd;
            i2 = runEnd2;
        }
        int compare2 = Intrinsics.compare(a.length() - i, b.length() - i2);
        return compare2 != 0 ? compare2 : a.compareTo(b);
    }
}
