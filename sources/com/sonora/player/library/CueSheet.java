package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class CueSheet {
    public final String albumTitle;
    public final ArrayList audioFileNames;
    public final String date;
    public final ArrayList entries;
    public final String genre;
    public final String performer;

    public final class Entry {
        public final Double endTime;
        public final String isrc;
        public final int number;
        public final String performer;
        public final double startTime;
        public final String title;

        public Entry(int i, String str, String str2, double d, Double d2, String str3) {
            this.number = i;
            this.title = str;
            this.performer = str2;
            this.startTime = d;
            this.endTime = d2;
            this.isrc = str3;
        }

        public static Entry copy$default(Entry entry, String str, String str2, double d, Double d2, String str3, int i) {
            int i2 = entry.number;
            if ((i & 2) != 0) {
                str = entry.title;
            }
            String title = str;
            if ((i & 4) != 0) {
                str2 = entry.performer;
            }
            String performer = str2;
            if ((i & 8) != 0) {
                d = entry.startTime;
            }
            double d3 = d;
            if ((i & 16) != 0) {
                d2 = entry.endTime;
            }
            Double d4 = d2;
            if ((i & 32) != 0) {
                str3 = entry.isrc;
            }
            entry.getClass();
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(performer, "performer");
            return new Entry(i2, title, performer, d3, d4, str3);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.number == entry.number && Intrinsics.areEqual(this.title, entry.title) && Intrinsics.areEqual(this.performer, entry.performer) && Double.compare(this.startTime, entry.startTime) == 0 && Intrinsics.areEqual(this.endTime, entry.endTime) && Intrinsics.areEqual(this.isrc, entry.isrc);
        }

        public final int hashCode() {
            int m = ErrorCode$EnumUnboxingLocalUtility.m(this.startTime, Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Integer.hashCode(this.number) * 31, 31, this.title), 31, this.performer), 31);
            Double d = this.endTime;
            int hashCode = (m + (d == null ? 0 : d.hashCode())) * 31;
            String str = this.isrc;
            return hashCode + (str != null ? str.hashCode() : 0);
        }

        public final String toString() {
            return "Entry(number=" + this.number + ", title=" + this.title + ", performer=" + this.performer + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", isrc=" + this.isrc + ")";
        }
    }

    public CueSheet(String str, String str2, String str3, String str4, ArrayList arrayList, ArrayList arrayList2) {
        this.performer = str;
        this.albumTitle = str2;
        this.genre = str3;
        this.date = str4;
        this.audioFileNames = arrayList;
        this.entries = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CueSheet)) {
            return false;
        }
        CueSheet cueSheet = (CueSheet) obj;
        return this.performer.equals(cueSheet.performer) && this.albumTitle.equals(cueSheet.albumTitle) && this.genre.equals(cueSheet.genre) && this.date.equals(cueSheet.date) && this.audioFileNames.equals(cueSheet.audioFileNames) && this.entries.equals(cueSheet.entries);
    }

    public final int hashCode() {
        return this.entries.hashCode() + ((this.audioFileNames.hashCode() + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.performer.hashCode() * 31, 31, this.albumTitle), 31, this.genre), 31, this.date)) * 31);
    }

    public final String toString() {
        return "CueSheet(performer=" + this.performer + ", albumTitle=" + this.albumTitle + ", genre=" + this.genre + ", date=" + this.date + ", audioFileNames=" + this.audioFileNames + ", entries=" + this.entries + ")";
    }
}
