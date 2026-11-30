package androidx.media3.extractor.text.ttml;

import android.text.Layout;
import android.text.TextUtils;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.FabPlacement;
import androidx.compose.ui.unit.DensityKt;
import androidx.media3.common.util.ColorParser;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.SubtitleParser;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.collect.Sets$2;
import com.google.common.collect.SingletonImmutableSet;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.io.CloseableKt;
import okhttp3.Request;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes.dex */
public final class TtmlParser implements SubtitleParser {
    public final XmlPullParserFactory xmlParserFactory;
    public static final Pattern CLOCK_TIME = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern OFFSET_TIME = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern FONT_SIZE = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern SIGNED_PERCENTAGE = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern PERCENTAGE_COORDINATES = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern PIXEL_COORDINATES = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern CELL_RESOLUTION = Pattern.compile("^(\\d+) (\\d+)$");
    public static final FrameAndTickRate DEFAULT_FRAME_AND_TICK_RATE = new FrameAndTickRate(30.0f, 1, 1);

    public final class FrameAndTickRate {
        public final float effectiveFrameRate;
        public final int subFrameRate;
        public final int tickRate;

        public FrameAndTickRate(float f, int i, int i2) {
            this.effectiveFrameRate = f;
            this.subFrameRate = i;
            this.tickRate = i2;
        }
    }

    public TtmlParser() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.xmlParserFactory = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    public static TtmlStyle createIfNull(TtmlStyle ttmlStyle) {
        return ttmlStyle == null ? new TtmlStyle() : ttmlStyle;
    }

    public static boolean isSupportedTag(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static int parseCellRows(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = CELL_RESOLUTION.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        boolean z = true;
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            int parseInt2 = Integer.parseInt(group2);
            if (parseInt == 0 || parseInt2 == 0) {
                z = false;
            }
            Log.checkArgument("Invalid cell resolution " + parseInt + " " + parseInt2, z);
            return parseInt2;
        } catch (NumberFormatException unused) {
            Log.w("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void parseFontSize(String str, TtmlStyle ttmlStyle) {
        Matcher matcher;
        String group;
        int i = Util.SDK_INT;
        String[] split = str.split("\\s+", -1);
        int length = split.length;
        Pattern pattern = FONT_SIZE;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (split.length != 2) {
                throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + split.length + ".");
            }
            matcher = pattern.matcher(split[1]);
            Log.w("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException(Scale$$ExternalSyntheticOutline0.m("Invalid expression for fontSize: '", str, "'."));
        }
        group = matcher.group(3);
        group.getClass();
        switch (group) {
            case "%":
                ttmlStyle.fontSizeUnit = 3;
                break;
            case "em":
                ttmlStyle.fontSizeUnit = 2;
                break;
            case "px":
                ttmlStyle.fontSizeUnit = 1;
                break;
            default:
                throw new SubtitleDecoderException(Scale$$ExternalSyntheticOutline0.m("Invalid unit for fontSize: '", group, "'."));
        }
        String group2 = matcher.group(1);
        group2.getClass();
        ttmlStyle.fontSize = Float.parseFloat(group2);
    }

    public static FrameAndTickRate parseFrameAndTickRates(XmlPullParser xmlPullParser) {
        float f;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i = Util.SDK_INT;
            Log.checkArgument("frameRateMultiplier doesn't have 2 parts", attributeValue2.split(" ", -1).length == 2);
            f = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f = 1.0f;
        }
        FrameAndTickRate frameAndTickRate = DEFAULT_FRAME_AND_TICK_RATE;
        int i2 = frameAndTickRate.subFrameRate;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        return new FrameAndTickRate(parseInt * f, i2, attributeValue4 != null ? Integer.parseInt(attributeValue4) : frameAndTickRate.tickRate);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x024d A[LOOP:0: B:2:0x000a->B:21:0x024d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x024c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void parseHeader(XmlPullParser xmlPullParser, HashMap hashMap, int i, FabPlacement fabPlacement, HashMap hashMap2, HashMap hashMap3) {
        String attributeValue;
        float parseFloat;
        float f;
        float f2;
        float parseFloat2;
        int i2;
        String attributeValue2;
        int i3;
        char c;
        String[] split;
        int i4 = -1;
        int i5 = 0;
        while (true) {
            xmlPullParser.next();
            if (Log.isStartTag(xmlPullParser, "style")) {
                String attributeValue3 = Log.getAttributeValue(xmlPullParser, "style");
                TtmlStyle parseStyleAttributes = parseStyleAttributes(xmlPullParser, new TtmlStyle());
                if (attributeValue3 != null) {
                    String trim = attributeValue3.trim();
                    if (trim.isEmpty()) {
                        split = new String[i5];
                    } else {
                        int i6 = Util.SDK_INT;
                        split = trim.split("\\s+", i4);
                    }
                    int length = split.length;
                    for (int i7 = i5; i7 < length; i7++) {
                        parseStyleAttributes.chain((TtmlStyle) hashMap.get(split[i7]));
                    }
                }
                String str = parseStyleAttributes.id;
                if (str != null) {
                    hashMap.put(str, parseStyleAttributes);
                }
            } else {
                if (Log.isStartTag(xmlPullParser, "region")) {
                    String attributeValue4 = Log.getAttributeValue(xmlPullParser, "id");
                    TtmlRegion ttmlRegion = null;
                    if (attributeValue4 != null) {
                        String attributeValue5 = Log.getAttributeValue(xmlPullParser, "origin");
                        if (attributeValue5 != null) {
                            Pattern pattern = PERCENTAGE_COORDINATES;
                            Matcher matcher = pattern.matcher(attributeValue5);
                            Pattern pattern2 = PIXEL_COORDINATES;
                            Matcher matcher2 = pattern2.matcher(attributeValue5);
                            if (matcher.matches()) {
                                try {
                                    String group = matcher.group(1);
                                    group.getClass();
                                    float parseFloat3 = Float.parseFloat(group) / 100.0f;
                                    String group2 = matcher.group(2);
                                    group2.getClass();
                                    parseFloat = Float.parseFloat(group2) / 100.0f;
                                    f = parseFloat3;
                                } catch (NumberFormatException unused) {
                                    Log.w("TtmlParser", "Ignoring region with malformed origin: ".concat(attributeValue5));
                                }
                            } else if (!matcher2.matches()) {
                                Log.w("TtmlParser", "Ignoring region with unsupported origin: ".concat(attributeValue5));
                            } else if (fabPlacement == null) {
                                Log.w("TtmlParser", "Ignoring region with missing tts:extent: ".concat(attributeValue5));
                            } else {
                                try {
                                    String group3 = matcher2.group(1);
                                    group3.getClass();
                                    int parseInt = Integer.parseInt(group3);
                                    String group4 = matcher2.group(2);
                                    group4.getClass();
                                    f = parseInt / fabPlacement.left;
                                    parseFloat = Integer.parseInt(group4) / fabPlacement.height;
                                } catch (NumberFormatException unused2) {
                                    Log.w("TtmlParser", "Ignoring region with malformed origin: ".concat(attributeValue5));
                                }
                            }
                            String attributeValue6 = Log.getAttributeValue(xmlPullParser, "extent");
                            if (attributeValue6 != null) {
                                Matcher matcher3 = pattern.matcher(attributeValue6);
                                Matcher matcher4 = pattern2.matcher(attributeValue6);
                                if (matcher3.matches()) {
                                    try {
                                        String group5 = matcher3.group(1);
                                        group5.getClass();
                                        float parseFloat4 = Float.parseFloat(group5) / 100.0f;
                                        String group6 = matcher3.group(2);
                                        group6.getClass();
                                        f2 = parseFloat4;
                                        parseFloat2 = Float.parseFloat(group6) / 100.0f;
                                    } catch (NumberFormatException unused3) {
                                        Log.w("TtmlParser", "Ignoring region with malformed extent: ".concat(attributeValue5));
                                    }
                                } else if (!matcher4.matches()) {
                                    Log.w("TtmlParser", "Ignoring region with unsupported extent: ".concat(attributeValue5));
                                } else if (fabPlacement == null) {
                                    Log.w("TtmlParser", "Ignoring region with missing tts:extent: ".concat(attributeValue5));
                                } else {
                                    try {
                                        String group7 = matcher4.group(1);
                                        group7.getClass();
                                        int parseInt2 = Integer.parseInt(group7);
                                        String group8 = matcher4.group(2);
                                        group8.getClass();
                                        f2 = parseInt2 / fabPlacement.left;
                                        parseFloat2 = Integer.parseInt(group8) / fabPlacement.height;
                                    } catch (NumberFormatException unused4) {
                                        Log.w("TtmlParser", "Ignoring region with malformed extent: ".concat(attributeValue5));
                                    }
                                }
                                String attributeValue7 = Log.getAttributeValue(xmlPullParser, "displayAlign");
                                if (attributeValue7 != null) {
                                    String lowerCase = CloseableKt.toLowerCase(attributeValue7);
                                    lowerCase.getClass();
                                    if (lowerCase.equals("center")) {
                                        parseFloat = (parseFloat2 / 2.0f) + parseFloat;
                                        i2 = 1;
                                    } else if (lowerCase.equals("after")) {
                                        parseFloat += parseFloat2;
                                        i2 = 2;
                                    }
                                    float f3 = 1.0f / i;
                                    attributeValue2 = Log.getAttributeValue(xmlPullParser, "writingMode");
                                    if (attributeValue2 != null) {
                                        String lowerCase2 = CloseableKt.toLowerCase(attributeValue2);
                                        lowerCase2.getClass();
                                        switch (lowerCase2.hashCode()) {
                                            case 3694:
                                                if (lowerCase2.equals("tb")) {
                                                    c = 0;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 3553396:
                                                if (lowerCase2.equals("tblr")) {
                                                    c = 1;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 3553576:
                                                if (lowerCase2.equals("tbrl")) {
                                                    c = 2;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            default:
                                                c = 65535;
                                                break;
                                        }
                                        switch (c) {
                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            case 1:
                                                i3 = 2;
                                                break;
                                            case 2:
                                                i3 = 1;
                                                break;
                                        }
                                        ttmlRegion = new TtmlRegion(attributeValue4, f, parseFloat, 0, i2, f2, parseFloat2, 1, f3, i3);
                                    }
                                    i3 = Integer.MIN_VALUE;
                                    ttmlRegion = new TtmlRegion(attributeValue4, f, parseFloat, 0, i2, f2, parseFloat2, 1, f3, i3);
                                }
                                i2 = 0;
                                float f32 = 1.0f / i;
                                attributeValue2 = Log.getAttributeValue(xmlPullParser, "writingMode");
                                if (attributeValue2 != null) {
                                }
                                i3 = Integer.MIN_VALUE;
                                ttmlRegion = new TtmlRegion(attributeValue4, f, parseFloat, 0, i2, f2, parseFloat2, 1, f32, i3);
                            } else {
                                Log.w("TtmlParser", "Ignoring region without an extent");
                            }
                        } else {
                            Log.w("TtmlParser", "Ignoring region without an origin");
                        }
                    }
                    if (ttmlRegion != null) {
                        hashMap2.put(ttmlRegion.id, ttmlRegion);
                    }
                } else if (Log.isStartTag(xmlPullParser, "metadata")) {
                    do {
                        xmlPullParser.next();
                        if (Log.isStartTag(xmlPullParser, "image") && (attributeValue = Log.getAttributeValue(xmlPullParser, "id")) != null) {
                            hashMap3.put(attributeValue, xmlPullParser.nextText());
                        }
                    } while (!Log.isEndTag(xmlPullParser, "metadata"));
                    if (Log.isEndTag(xmlPullParser, "head")) {
                        return;
                    }
                    i4 = -1;
                    i5 = 0;
                }
                if (Log.isEndTag(xmlPullParser, "head")) {
                }
            }
            if (Log.isEndTag(xmlPullParser, "head")) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static TtmlNode parseNode(XmlPullParser xmlPullParser, TtmlNode ttmlNode, HashMap hashMap, FrameAndTickRate frameAndTickRate) {
        long j;
        long j2;
        char c;
        String[] split;
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle parseStyleAttributes = parseStyleAttributes(xmlPullParser, null);
        String[] strArr = null;
        String str = null;
        String str2 = "";
        long j3 = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        long j5 = -9223372036854775807L;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 99841:
                    if (attributeName.equals("dur")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 100571:
                    if (attributeName.equals("end")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 93616297:
                    if (attributeName.equals("begin")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 109780401:
                    if (attributeName.equals("style")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1292595405:
                    if (attributeName.equals("backgroundImage")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    if (!hashMap.containsKey(attributeValue)) {
                        break;
                    } else {
                        str2 = attributeValue;
                        continue;
                    }
                case 1:
                    j5 = parseTimeExpression(attributeValue, frameAndTickRate);
                    break;
                case 2:
                    j4 = parseTimeExpression(attributeValue, frameAndTickRate);
                    break;
                case 3:
                    j3 = parseTimeExpression(attributeValue, frameAndTickRate);
                    break;
                case 4:
                    String trim = attributeValue.trim();
                    if (trim.isEmpty()) {
                        split = new String[0];
                    } else {
                        int i2 = Util.SDK_INT;
                        split = trim.split("\\s+", -1);
                    }
                    if (split.length > 0) {
                        strArr = split;
                        break;
                    }
                    break;
                case OffsetKt.Right /* 5 */:
                    if (attributeValue.startsWith("#")) {
                        str = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
        }
        if (ttmlNode != null) {
            long j6 = ttmlNode.startTimeUs;
            j = -9223372036854775807L;
            if (j6 != -9223372036854775807L) {
                if (j3 != -9223372036854775807L) {
                    j3 += j6;
                }
                if (j4 != -9223372036854775807L) {
                    j4 += j6;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        if (j4 == j) {
            if (j5 != j) {
                j2 = j3 + j5;
            } else if (ttmlNode != null) {
                long j7 = ttmlNode.endTimeUs;
                if (j7 != j) {
                    j2 = j7;
                }
            }
            return new TtmlNode(xmlPullParser.getName(), null, j3, j2, parseStyleAttributes, strArr, str2, str, ttmlNode);
        }
        j2 = j4;
        return new TtmlNode(xmlPullParser.getName(), null, j3, j2, parseStyleAttributes, strArr, str2, str, ttmlNode);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x00eb. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0258  */
    /* JADX WARN: Type inference failed for: r11v87, types: [androidx.media3.extractor.text.ttml.TextEmphasis] */
    /* JADX WARN: Type inference failed for: r12v51, types: [androidx.media3.extractor.text.ttml.TextEmphasis] */
    /* JADX WARN: Type inference failed for: r12v59, types: [androidx.media3.extractor.text.ttml.TextEmphasis] */
    /* JADX WARN: Type inference failed for: r1v50, types: [androidx.media3.extractor.text.ttml.TextEmphasis] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TtmlStyle parseStyleAttributes(XmlPullParser xmlPullParser, TtmlStyle ttmlStyle) {
        char c;
        String str;
        char c2;
        int i;
        char c3;
        char c4;
        char c5;
        Sets$2 intersection;
        int i2;
        int hashCode;
        char c6;
        Layout.Alignment alignment;
        int i3;
        char c7;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        String str2 = "after";
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle ttmlStyle2 = ttmlStyle;
        int i4 = 0;
        while (i4 < attributeCount) {
            String attributeValue = xmlPullParser2.getAttributeValue(i4);
            String attributeName = xmlPullParser2.getAttributeName(i4);
            attributeName.getClass();
            Layout.Alignment alignment2 = null;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    str = str2;
                    ttmlStyle2 = createIfNull(ttmlStyle2);
                    ttmlStyle2.italic = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    i = 1;
                    break;
                case 1:
                    str = str2;
                    ttmlStyle2 = createIfNull(ttmlStyle2);
                    ttmlStyle2.fontFamily = attributeValue;
                    i = 1;
                    break;
                case 2:
                    str = str2;
                    ttmlStyle2 = createIfNull(ttmlStyle2);
                    String lowerCase = CloseableKt.toLowerCase(attributeValue);
                    lowerCase.getClass();
                    switch (lowerCase.hashCode()) {
                        case -1364013995:
                            if (lowerCase.equals("center")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 100571:
                            if (lowerCase.equals("end")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3317767:
                            if (lowerCase.equals("left")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 108511772:
                            if (lowerCase.equals("right")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 109757538:
                            if (lowerCase.equals("start")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    switch (c2) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            alignment2 = Layout.Alignment.ALIGN_CENTER;
                            break;
                        case 1:
                        case 3:
                            alignment2 = Layout.Alignment.ALIGN_OPPOSITE;
                            break;
                        case 2:
                        case 4:
                            alignment2 = Layout.Alignment.ALIGN_NORMAL;
                            break;
                    }
                    ttmlStyle2.textAlign = alignment2;
                    i = 1;
                    break;
                case 3:
                    str = str2;
                    String lowerCase2 = CloseableKt.toLowerCase(attributeValue);
                    lowerCase2.getClass();
                    switch (lowerCase2.hashCode()) {
                        case -1461280213:
                            if (lowerCase2.equals("nounderline")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1026963764:
                            if (lowerCase2.equals("underline")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 913457136:
                            if (lowerCase2.equals("nolinethrough")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1679736913:
                            if (lowerCase2.equals("linethrough")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        default:
                            c3 = 65535;
                            break;
                    }
                    switch (c3) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            ttmlStyle2 = createIfNull(ttmlStyle2);
                            ttmlStyle2.underline = 0;
                            break;
                        case 1:
                            ttmlStyle2 = createIfNull(ttmlStyle2);
                            ttmlStyle2.underline = 1;
                            break;
                        case 2:
                            ttmlStyle2 = createIfNull(ttmlStyle2);
                            ttmlStyle2.linethrough = 0;
                            break;
                        case 3:
                            ttmlStyle2 = createIfNull(ttmlStyle2);
                            ttmlStyle2.linethrough = 1;
                    }
                    i = 1;
                    break;
                case 4:
                    str = str2;
                    ttmlStyle2 = createIfNull(ttmlStyle2);
                    ttmlStyle2.bold = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    i = 1;
                    break;
                case OffsetKt.Right /* 5 */:
                    str = str2;
                    if ("style".equals(xmlPullParser.getName())) {
                        ttmlStyle2 = createIfNull(ttmlStyle2);
                        ttmlStyle2.id = attributeValue;
                    }
                    i = 1;
                    break;
                case OffsetKt.End /* 6 */:
                    str = str2;
                    String lowerCase3 = CloseableKt.toLowerCase(attributeValue);
                    lowerCase3.getClass();
                    switch (lowerCase3.hashCode()) {
                        case -618561360:
                            if (lowerCase3.equals("baseContainer")) {
                                c4 = 0;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -410956671:
                            if (lowerCase3.equals("container")) {
                                c4 = 1;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -250518009:
                            if (lowerCase3.equals("delimiter")) {
                                c4 = 2;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -136074796:
                            if (lowerCase3.equals("textContainer")) {
                                c4 = 3;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 3016401:
                            if (lowerCase3.equals("base")) {
                                c4 = 4;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 3556653:
                            if (lowerCase3.equals("text")) {
                                c4 = 5;
                                break;
                            }
                            c4 = 65535;
                            break;
                        default:
                            c4 = 65535;
                            break;
                    }
                    switch (c4) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        case 4:
                            ttmlStyle2 = createIfNull(ttmlStyle2);
                            ttmlStyle2.rubyType = 2;
                            break;
                        case 1:
                            ttmlStyle2 = createIfNull(ttmlStyle2);
                            ttmlStyle2.rubyType = 1;
                            break;
                        case 2:
                            ttmlStyle2 = createIfNull(ttmlStyle2);
                            ttmlStyle2.rubyType = 4;
                            break;
                        case 3:
                        case OffsetKt.Right /* 5 */:
                            ttmlStyle2 = createIfNull(ttmlStyle2);
                            ttmlStyle2.rubyType = 3;
                            break;
                    }
                    i = 1;
                    break;
                case 7:
                    str = str2;
                    ttmlStyle2 = createIfNull(ttmlStyle2);
                    try {
                        ttmlStyle2.fontColor = ColorParser.parseColorInternal(attributeValue, false);
                        ttmlStyle2.hasFontColor = true;
                    } catch (IllegalArgumentException unused) {
                        ErrorCode$EnumUnboxingLocalUtility.m757m("Failed parsing color value: ", attributeValue, "TtmlParser");
                    }
                    i = 1;
                    break;
                case '\b':
                    str = str2;
                    TtmlStyle createIfNull = createIfNull(ttmlStyle2);
                    Matcher matcher = SIGNED_PERCENTAGE.matcher(attributeValue);
                    float f = Float.MAX_VALUE;
                    if (matcher.matches()) {
                        try {
                            String group = matcher.group(1);
                            group.getClass();
                            f = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(group)));
                        } catch (NumberFormatException e) {
                            Log.w("TtmlParser", "Failed to parse shear: " + attributeValue, e);
                        }
                    } else {
                        ErrorCode$EnumUnboxingLocalUtility.m757m("Invalid value for shear: ", attributeValue, "TtmlParser");
                    }
                    createIfNull.shearPercentage = f;
                    ttmlStyle2 = createIfNull;
                    i = 1;
                    break;
                case OffsetKt.Start /* 9 */:
                    str = str2;
                    String lowerCase4 = CloseableKt.toLowerCase(attributeValue);
                    lowerCase4.getClass();
                    if (lowerCase4.equals("all")) {
                        ttmlStyle2 = createIfNull(ttmlStyle2);
                        ttmlStyle2.textCombine = 1;
                    } else if (lowerCase4.equals("none")) {
                        ttmlStyle2 = createIfNull(ttmlStyle2);
                        ttmlStyle2.textCombine = 0;
                    }
                    i = 1;
                    break;
                case OffsetKt.Left /* 10 */:
                    str = str2;
                    try {
                        ttmlStyle2 = createIfNull(ttmlStyle2);
                        parseFontSize(attributeValue, ttmlStyle2);
                    } catch (SubtitleDecoderException unused2) {
                        ErrorCode$EnumUnboxingLocalUtility.m757m("Failed parsing fontSize value: ", attributeValue, "TtmlParser");
                    }
                    i = 1;
                    break;
                case 11:
                    ttmlStyle2 = createIfNull(ttmlStyle2);
                    Pattern pattern = TextEmphasis.WHITESPACE_PATTERN;
                    if (attributeValue != null) {
                        String lowerCase5 = CloseableKt.toLowerCase(attributeValue.trim());
                        if (!lowerCase5.isEmpty()) {
                            String[] split = TextUtils.split(lowerCase5, TextEmphasis.WHITESPACE_PATTERN);
                            int length = split.length;
                            ImmutableSet construct = length != 0 ? length != 1 ? ImmutableSet.construct(split.length, (Object[]) split.clone()) : new SingletonImmutableSet(split[0]) : RegularImmutableSet.EMPTY;
                            Sets$2.AnonymousClass1 anonymousClass1 = new Sets$2.AnonymousClass1(Maps.intersection(TextEmphasis.POSITION_VALUES, construct));
                            String str3 = (String) (anonymousClass1.hasNext() ? anonymousClass1.next() : "outside");
                            int hashCode2 = str3.hashCode();
                            if (hashCode2 == -1392885889) {
                                if (str3.equals("before")) {
                                    c5 = 2;
                                    if (c5 == 0) {
                                    }
                                    intersection = Maps.intersection(TextEmphasis.SINGLE_STYLE_VALUES, construct);
                                    if (intersection.isEmpty()) {
                                    }
                                    alignment2 = alignment;
                                }
                                c5 = 65535;
                                if (c5 == 0) {
                                }
                                intersection = Maps.intersection(TextEmphasis.SINGLE_STYLE_VALUES, construct);
                                if (intersection.isEmpty()) {
                                }
                                alignment2 = alignment;
                            } else if (hashCode2 != -1106037339) {
                                if (hashCode2 == 92734940 && str3.equals(str2)) {
                                    c5 = 0;
                                    int i5 = c5 == 0 ? c5 != 1 ? 1 : -2 : 2;
                                    intersection = Maps.intersection(TextEmphasis.SINGLE_STYLE_VALUES, construct);
                                    if (intersection.isEmpty()) {
                                        String str4 = (String) new Sets$2.AnonymousClass1(intersection).next();
                                        int hashCode3 = str4.hashCode();
                                        if (hashCode3 == 3005871) {
                                            str4.equals("auto");
                                        } else if (hashCode3 == 3387192 && str4.equals("none")) {
                                            i3 = 0;
                                            str = str2;
                                            alignment = new TextEmphasis(i3, 0, i5);
                                        }
                                        i3 = -1;
                                        str = str2;
                                        alignment = new TextEmphasis(i3, 0, i5);
                                    } else {
                                        Sets$2 intersection2 = Maps.intersection(TextEmphasis.MARK_FILL_VALUES, construct);
                                        Sets$2 intersection3 = Maps.intersection(TextEmphasis.MARK_SHAPE_VALUES, construct);
                                        if (intersection2.isEmpty() && intersection3.isEmpty()) {
                                            str = str2;
                                            alignment2 = new TextEmphasis(-1, 0, i5);
                                        } else {
                                            Sets$2.AnonymousClass1 anonymousClass12 = new Sets$2.AnonymousClass1(intersection2);
                                            String str5 = (String) (anonymousClass12.hasNext() ? anonymousClass12.next() : "filled");
                                            int hashCode4 = str5.hashCode();
                                            str = str2;
                                            if (hashCode4 == -1274499742) {
                                                str5.equals("filled");
                                            } else if (hashCode4 == 3417674 && str5.equals("open")) {
                                                i2 = 2;
                                                Sets$2.AnonymousClass1 anonymousClass13 = new Sets$2.AnonymousClass1(intersection3);
                                                String str6 = (String) (!anonymousClass13.hasNext() ? anonymousClass13.next() : "circle");
                                                hashCode = str6.hashCode();
                                                if (hashCode != -1360216880) {
                                                    if (str6.equals("circle")) {
                                                        c6 = 2;
                                                        alignment = new TextEmphasis(c6 == 0 ? c6 != 1 ? 1 : 3 : 2, i2, i5);
                                                    }
                                                    c6 = 65535;
                                                    alignment = new TextEmphasis(c6 == 0 ? c6 != 1 ? 1 : 3 : 2, i2, i5);
                                                } else if (hashCode != -905816648) {
                                                    if (hashCode == 99657 && str6.equals("dot")) {
                                                        c6 = 0;
                                                        alignment = new TextEmphasis(c6 == 0 ? c6 != 1 ? 1 : 3 : 2, i2, i5);
                                                    }
                                                    c6 = 65535;
                                                    alignment = new TextEmphasis(c6 == 0 ? c6 != 1 ? 1 : 3 : 2, i2, i5);
                                                } else {
                                                    if (str6.equals("sesame")) {
                                                        c6 = 1;
                                                        alignment = new TextEmphasis(c6 == 0 ? c6 != 1 ? 1 : 3 : 2, i2, i5);
                                                    }
                                                    c6 = 65535;
                                                    alignment = new TextEmphasis(c6 == 0 ? c6 != 1 ? 1 : 3 : 2, i2, i5);
                                                }
                                            }
                                            i2 = 1;
                                            Sets$2.AnonymousClass1 anonymousClass132 = new Sets$2.AnonymousClass1(intersection3);
                                            String str62 = (String) (!anonymousClass132.hasNext() ? anonymousClass132.next() : "circle");
                                            hashCode = str62.hashCode();
                                            if (hashCode != -1360216880) {
                                            }
                                        }
                                    }
                                    alignment2 = alignment;
                                }
                                c5 = 65535;
                                if (c5 == 0) {
                                }
                                intersection = Maps.intersection(TextEmphasis.SINGLE_STYLE_VALUES, construct);
                                if (intersection.isEmpty()) {
                                }
                                alignment2 = alignment;
                            } else {
                                if (str3.equals("outside")) {
                                    c5 = 1;
                                    if (c5 == 0) {
                                    }
                                    intersection = Maps.intersection(TextEmphasis.SINGLE_STYLE_VALUES, construct);
                                    if (intersection.isEmpty()) {
                                    }
                                    alignment2 = alignment;
                                }
                                c5 = 65535;
                                if (c5 == 0) {
                                }
                                intersection = Maps.intersection(TextEmphasis.SINGLE_STYLE_VALUES, construct);
                                if (intersection.isEmpty()) {
                                }
                                alignment2 = alignment;
                            }
                            ttmlStyle2.textEmphasis = alignment2;
                            i = 1;
                            break;
                        }
                    }
                    str = str2;
                    ttmlStyle2.textEmphasis = alignment2;
                    i = 1;
                    break;
                case '\f':
                    String lowerCase6 = CloseableKt.toLowerCase(attributeValue);
                    lowerCase6.getClass();
                    if (lowerCase6.equals("before")) {
                        ttmlStyle2 = createIfNull(ttmlStyle2);
                        ttmlStyle2.rubyPosition = 1;
                    } else if (lowerCase6.equals(str2)) {
                        ttmlStyle2 = createIfNull(ttmlStyle2);
                        ttmlStyle2.rubyPosition = 2;
                    }
                    str = str2;
                    i = 1;
                    break;
                case '\r':
                    ttmlStyle2 = createIfNull(ttmlStyle2);
                    try {
                        ttmlStyle2.backgroundColor = ColorParser.parseColorInternal(attributeValue, false);
                        ttmlStyle2.hasBackgroundColor = true;
                    } catch (IllegalArgumentException unused3) {
                        ErrorCode$EnumUnboxingLocalUtility.m757m("Failed parsing background value: ", attributeValue, "TtmlParser");
                    }
                    str = str2;
                    i = 1;
                    break;
                case 14:
                    ttmlStyle2 = createIfNull(ttmlStyle2);
                    String lowerCase7 = CloseableKt.toLowerCase(attributeValue);
                    lowerCase7.getClass();
                    switch (lowerCase7.hashCode()) {
                        case -1364013995:
                            if (lowerCase7.equals("center")) {
                                c7 = 0;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case 100571:
                            if (lowerCase7.equals("end")) {
                                c7 = 1;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case 3317767:
                            if (lowerCase7.equals("left")) {
                                c7 = 2;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case 108511772:
                            if (lowerCase7.equals("right")) {
                                c7 = 3;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case 109757538:
                            if (lowerCase7.equals("start")) {
                                c7 = 4;
                                break;
                            }
                            c7 = 65535;
                            break;
                        default:
                            c7 = 65535;
                            break;
                    }
                    switch (c7) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            alignment2 = Layout.Alignment.ALIGN_CENTER;
                            break;
                        case 1:
                        case 3:
                            alignment2 = Layout.Alignment.ALIGN_OPPOSITE;
                            break;
                        case 2:
                        case 4:
                            alignment2 = Layout.Alignment.ALIGN_NORMAL;
                            break;
                    }
                    ttmlStyle2.multiRowAlign = alignment2;
                    str = str2;
                    i = 1;
                    break;
                default:
                    str = str2;
                    i = 1;
                    break;
            }
            i4 += i;
            xmlPullParser2 = xmlPullParser;
            str2 = str;
        }
        return ttmlStyle2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a9, code lost:
    
        if (r13.equals("ms") == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long parseTimeExpression(String str, FrameAndTickRate frameAndTickRate) {
        double d;
        double d2;
        char c = 4;
        Matcher matcher = CLOCK_TIME.matcher(str);
        if (matcher.matches()) {
            String group = matcher.group(1);
            group.getClass();
            double parseLong = Long.parseLong(group) * 3600;
            matcher.group(2).getClass();
            double parseLong2 = parseLong + (Long.parseLong(r13) * 60);
            matcher.group(3).getClass();
            double parseLong3 = parseLong2 + Long.parseLong(r13);
            String group2 = matcher.group(4);
            return (long) ((parseLong3 + (group2 != null ? Double.parseDouble(group2) : 0.0d) + (matcher.group(5) != null ? Long.parseLong(r13) / frameAndTickRate.effectiveFrameRate : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r13) / frameAndTickRate.subFrameRate) / frameAndTickRate.effectiveFrameRate : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = OFFSET_TIME.matcher(str);
        if (!matcher2.matches()) {
            throw new SubtitleDecoderException(ErrorCode$EnumUnboxingLocalUtility.m("Malformed time expression: ", str));
        }
        String group3 = matcher2.group(1);
        group3.getClass();
        double parseDouble = Double.parseDouble(group3);
        String group4 = matcher2.group(2);
        group4.getClass();
        switch (group4.hashCode()) {
            case 102:
                if (group4.equals("f")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 104:
                if (group4.equals("h")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 109:
                if (group4.equals("m")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 116:
                if (group4.equals("t")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 3494:
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                d = frameAndTickRate.effectiveFrameRate;
                parseDouble /= d;
                break;
            case 1:
                d2 = 3600.0d;
                break;
            case 2:
                d2 = 60.0d;
                break;
            case 3:
                d = frameAndTickRate.tickRate;
                parseDouble /= d;
                break;
            case 4:
                d = 1000.0d;
                parseDouble /= d;
                break;
        }
        parseDouble *= d2;
        return (long) (parseDouble * 1000000.0d);
    }

    public static FabPlacement parseTtsExtent(XmlPullParser xmlPullParser) {
        String attributeValue = Log.getAttributeValue(xmlPullParser, "extent");
        if (attributeValue == null) {
            return null;
        }
        Matcher matcher = PIXEL_COORDINATES.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w("TtmlParser", "Ignoring non-pixel tts extent: ".concat(attributeValue));
            return null;
        }
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            return new FabPlacement(parseInt, Integer.parseInt(group2));
        } catch (NumberFormatException unused) {
            Log.w("TtmlParser", "Ignoring malformed tts extent: ".concat(attributeValue));
            return null;
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final int getCueReplacementBehavior() {
        return 1;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final void parse(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        DensityKt.toCuesWithTiming(parseToLegacySubtitle(bArr, i, i2), outputOptions, consumer);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final Subtitle parseToLegacySubtitle(byte[] bArr, int i, int i2) {
        FrameAndTickRate frameAndTickRate;
        try {
            XmlPullParser newPullParser = this.xmlParserFactory.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new TtmlRegion("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            FabPlacement fabPlacement = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            FrameAndTickRate frameAndTickRate2 = DEFAULT_FRAME_AND_TICK_RATE;
            int i3 = 15;
            Request.Builder builder = null;
            int i4 = 0;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                TtmlNode ttmlNode = (TtmlNode) arrayDeque.peek();
                if (i4 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            frameAndTickRate2 = parseFrameAndTickRates(newPullParser);
                            i3 = parseCellRows(newPullParser);
                            fabPlacement = parseTtsExtent(newPullParser);
                        }
                        FabPlacement fabPlacement2 = fabPlacement;
                        FrameAndTickRate frameAndTickRate3 = frameAndTickRate2;
                        int i5 = i3;
                        if (isSupportedTag(name)) {
                            if ("head".equals(name)) {
                                frameAndTickRate = frameAndTickRate3;
                                parseHeader(newPullParser, hashMap, i5, fabPlacement2, hashMap2, hashMap3);
                            } else {
                                frameAndTickRate = frameAndTickRate3;
                                try {
                                    TtmlNode parseNode = parseNode(newPullParser, ttmlNode, hashMap2, frameAndTickRate);
                                    arrayDeque.push(parseNode);
                                    if (ttmlNode != null) {
                                        if (ttmlNode.children == null) {
                                            ttmlNode.children = new ArrayList();
                                        }
                                        ttmlNode.children.add(parseNode);
                                    }
                                } catch (SubtitleDecoderException e) {
                                    Log.w("TtmlParser", "Suppressing parser error", e);
                                    i4++;
                                }
                            }
                            frameAndTickRate2 = frameAndTickRate;
                        } else {
                            Log.i("TtmlParser", "Ignoring unsupported tag: " + newPullParser.getName());
                            i4++;
                            frameAndTickRate2 = frameAndTickRate3;
                        }
                        fabPlacement = fabPlacement2;
                        i3 = i5;
                    } else if (eventType == 4) {
                        ttmlNode.getClass();
                        TtmlNode buildTextNode = TtmlNode.buildTextNode(newPullParser.getText());
                        if (ttmlNode.children == null) {
                            ttmlNode.children = new ArrayList();
                        }
                        ttmlNode.children.add(buildTextNode);
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals("tt")) {
                            TtmlNode ttmlNode2 = (TtmlNode) arrayDeque.peek();
                            ttmlNode2.getClass();
                            builder = new Request.Builder(ttmlNode2, hashMap, hashMap2, hashMap3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i4++;
                } else if (eventType == 3) {
                    i4--;
                }
                newPullParser.next();
            }
            builder.getClass();
            return builder;
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new IllegalStateException("Unable to decode source", e3);
        }
    }
}
