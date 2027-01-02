package com.sonora.player.tags;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.Inflater;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class ID3 {
    public static final List genres = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "Alternative Rock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychedelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebop", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A Cappella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "JPop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big Beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio Theatre", "Neue Deutsche Welle", "Podcast", "Indie Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"});
    public static final Object v22to23 = MapsKt__MapsKt.mapOf(new Pair("BUF", "RBUF"), new Pair("CNT", "PCNT"), new Pair("COM", "COMM"), new Pair("CRA", "AENC"), new Pair("ETC", "ETCO"), new Pair("EQU", "EQUA"), new Pair("GEO", "GEOB"), new Pair("IPL", "IPLS"), new Pair("MCI", "MCDI"), new Pair("MLL", "MLLT"), new Pair("PIC", "APIC"), new Pair("POP", "POPM"), new Pair("REV", "RVRB"), new Pair("RVA", "RVAD"), new Pair("SLT", "SYLT"), new Pair("STC", "SYTC"), new Pair("TAL", "TALB"), new Pair("TBP", "TBPM"), new Pair("TCM", "TCOM"), new Pair("TCO", "TCON"), new Pair("TCR", "TCOP"), new Pair("TDA", "TDAT"), new Pair("TDY", "TDLY"), new Pair("TEN", "TENC"), new Pair("TFT", "TFLT"), new Pair("TIM", "TIME"), new Pair("TKE", "TKEY"), new Pair("TLA", "TLAN"), new Pair("TLE", "TLEN"), new Pair("TMT", "TMED"), new Pair("TOA", "TOPE"), new Pair("TOF", "TOFN"), new Pair("TOL", "TOLY"), new Pair("TOR", "TORY"), new Pair("TOT", "TOAL"), new Pair("TP1", "TPE1"), new Pair("TP2", "TPE2"), new Pair("TP3", "TPE3"), new Pair("TP4", "TPE4"), new Pair("TPA", "TPOS"), new Pair("TPB", "TPUB"), new Pair("TRC", "TSRC"), new Pair("TRD", "TRDA"), new Pair("TRK", "TRCK"), new Pair("TSI", "TSIZ"), new Pair("TSS", "TSSE"), new Pair("TT1", "TIT1"), new Pair("TT2", "TIT2"), new Pair("TT3", "TIT3"), new Pair("TXT", "TEXT"), new Pair("TXX", "TXXX"), new Pair("TYE", "TYER"), new Pair("UFI", "UFID"), new Pair("ULT", "USLT"), new Pair("WAF", "WOAF"), new Pair("WAR", "WOAR"), new Pair("WAS", "WOAS"), new Pair("WCM", "WCOM"), new Pair("WCP", "WCOP"), new Pair("WPB", "WPUB"), new Pair("WXX", "WXXX"), new Pair("TCP", "TCMP"), new Pair("TS2", "TSO2"), new Pair("TSA", "TSOA"), new Pair("TSC", "TSOC"), new Pair("TSP", "TSOP"), new Pair("TST", "TSOT"));

    public final class Picture {
        public final byte[] data;
        public final int type;

        public Picture(int i, byte[] bArr) {
            this.type = i;
            this.data = bArr;
        }

        public Picture(int i, String str, byte[] bArr) {
            this.type = i;
            this.data = bArr;
        }
    }

    public static Integer decodeSyncsafe(int i, byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (i < 0 || i + 4 > data.length) {
            return null;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            int u8 = BytesKt.u8(i + i3, data);
            if (u8 >= 128) {
                return null;
            }
            i2 = (i2 << 7) | u8;
        }
        return Integer.valueOf(i2);
    }

    public static String decodeText(int i, int i2, int i3, byte[] bArr) {
        String str;
        if (i3 <= i2) {
            return "";
        }
        if (i == 0) {
            str = new String(bArr, i2, i3 - i2, Charsets.ISO_8859_1);
        } else if (i == 1 || i == 2) {
            boolean z = i == 2;
            if (i3 - i2 >= 2) {
                if (BytesKt.u8(i2, bArr) == 255 && BytesKt.u8(i2 + 1, bArr) == 254) {
                    i2 += 2;
                    z = false;
                } else if (BytesKt.u8(i2, bArr) == 254 && BytesKt.u8(i2 + 1, bArr) == 255) {
                    i2 += 2;
                    z = true;
                }
            }
            int i4 = i3 - i2;
            if (i4 % 2 == 1) {
                i4--;
            }
            str = new String(bArr, i2, i4, z ? Charsets.UTF_16BE : Charsets.UTF_16LE);
        } else {
            if (i != 3) {
                return "";
            }
            str = new String(bArr, i2, i3 - i2, Charsets.UTF_8);
        }
        return StringsKt.trimEnd(str, 0);
    }

    public static byte[] inflate(int i, byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] bArr = null;
        if (i >= data.length) {
            return null;
        }
        Inflater inflater = new Inflater();
        try {
            inflater.setInput(data, i, data.length - i);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[8192];
            while (!inflater.finished()) {
                int inflate = inflater.inflate(bArr2);
                if (inflate == 0 && (inflater.needsInput() || inflater.needsDictionary())) {
                    inflater.end();
                    return null;
                }
                byteArrayOutputStream.write(bArr2, 0, inflate);
                if (byteArrayOutputStream.size() > 67108864) {
                    inflater.end();
                    return null;
                }
            }
            bArr = byteArrayOutputStream.toByteArray();
        } catch (Exception unused) {
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
        inflater.end();
        return bArr;
    }

    public static boolean isFrameIDByte(int i) {
        return (65 <= i && i < 91) || (48 <= i && i < 58);
    }

    public static byte[] pictureFromV22(byte[] bArr) {
        String str;
        if (bArr.length < 6) {
            return null;
        }
        String str2 = new String(bArr, 1, 3, Charsets.ISO_8859_1);
        Locale locale = Locale.ROOT;
        String upperCase = str2.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        int hashCode = upperCase.hashCode();
        if (hashCode == 44702) {
            if (upperCase.equals("-->")) {
                str = "-->";
            }
            String lowerCase = upperCase.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            str = ErrorCode$EnumUnboxingLocalUtility.m("image/", StringsKt.trim(lowerCase).toString());
        } else if (hashCode != 73665) {
            if (hashCode == 79369 && upperCase.equals("PNG")) {
                str = "image/png";
            }
            String lowerCase2 = upperCase.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            str = ErrorCode$EnumUnboxingLocalUtility.m("image/", StringsKt.trim(lowerCase2).toString());
        } else {
            if (upperCase.equals("JPG")) {
                str = "image/jpeg";
            }
            String lowerCase22 = upperCase.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase22, "toLowerCase(...)");
            str = ErrorCode$EnumUnboxingLocalUtility.m("image/", StringsKt.trim(lowerCase22).toString());
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(BytesKt.u8(0, bArr));
        byte[] bytes = str.getBytes(Charsets.ISO_8859_1);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byteArrayOutputStream.write(bytes);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(bArr, 4, bArr.length - 4);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static byte[] removeUnsynchronisation(byte[] bArr) {
        int i;
        byte[] bArr2 = new byte[bArr.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < bArr.length) {
            byte b = bArr[i2];
            int i4 = i3 + 1;
            bArr2[i3] = b;
            if (b == -1 && (i = i2 + 1) < bArr.length && bArr[i] == 0) {
                i2 = i;
            }
            i2++;
            i3 = i4;
        }
        if (i3 == bArr.length) {
            return bArr2;
        }
        byte[] copyOf = Arrays.copyOf(bArr2, i3);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        return copyOf;
    }

    public static int terminator(byte[] bArr, int i, int i2) {
        if (i2 != 1 && i2 != 2) {
            while (i < bArr.length) {
                if (bArr[i] == 0) {
                    return i;
                }
                i++;
            }
            return bArr.length;
        }
        while (true) {
            int i3 = i + 1;
            if (i3 >= bArr.length) {
                return bArr.length;
            }
            if (bArr[i] == 0 && bArr[i3] == 0) {
                return i;
            }
            i += 2;
        }
    }

    public static ArrayList textValues$default(byte[] bArr, int i, int i2) {
        List split$default = StringsKt.split$default(decodeText(i, i2, bArr.length, bArr), new char[]{0});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(split$default, 10));
        Iterator it = split$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((String) it.next(), 65279, 65534));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public static byte[] utf16WithBOM(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((text.length() * 2) + 2);
        byteArrayOutputStream.write(255);
        byteArrayOutputStream.write(254);
        int length = text.length();
        for (int i = 0; i < length; i++) {
            char charAt = text.charAt(i);
            byteArrayOutputStream.write(charAt & 255);
            byteArrayOutputStream.write(charAt >> '\b');
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
