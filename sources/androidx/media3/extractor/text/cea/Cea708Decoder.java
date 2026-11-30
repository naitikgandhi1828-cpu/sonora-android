package androidx.media3.extractor.text.cea;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.PrioritySet;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.text.cea.CeaDecoder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class Cea708Decoder extends CeaDecoder {
    public final CueInfoBuilder[] cueInfoBuilders;
    public List cues;
    public CueInfoBuilder currentCueInfoBuilder;
    public VorbisBitArray currentDtvCcPacket;
    public int currentWindow;
    public List lastCues;
    public final int selectedServiceNumber;
    public final ParsableByteArray ccData = new ParsableByteArray();
    public final VorbisBitArray captionChannelPacketData = new VorbisBitArray();
    public int previousSequenceNumber = -1;

    public final class Cea708CueInfo {
        public static final ComposerKt$$ExternalSyntheticLambda1 LEAST_IMPORTANT_FIRST = new ComposerKt$$ExternalSyntheticLambda1(15);
        public final Cue cue;
        public final int priority;

        public Cea708CueInfo(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f, int i, float f2, int i2, boolean z, int i3, int i4) {
            boolean z2;
            int i5;
            if (z) {
                i5 = i3;
                z2 = true;
            } else {
                z2 = false;
                i5 = -16777216;
            }
            this.cue = new Cue(spannableStringBuilder, alignment, null, null, f, 0, i, f2, i2, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, z2, i5, Integer.MIN_VALUE, 0.0f);
            this.priority = i4;
        }
    }

    public final class CueInfoBuilder {
        public static final int COLOR_SOLID_BLACK;
        public static final int COLOR_SOLID_WHITE = getArgbColorFromCeaColor(2, 2, 2, 0);
        public static final int[] PEN_STYLE_BACKGROUND;
        public static final int[] PEN_STYLE_EDGE_TYPE;
        public static final int[] PEN_STYLE_FONT_STYLE;
        public static final int[] WINDOW_STYLE_FILL;
        public static final int[] WINDOW_STYLE_JUSTIFICATION;
        public static final int[] WINDOW_STYLE_PRINT_DIRECTION;
        public static final int[] WINDOW_STYLE_SCROLL_DIRECTION;
        public static final boolean[] WINDOW_STYLE_WORD_WRAP;
        public int anchorId;
        public int backgroundColor;
        public int backgroundColorStartPosition;
        public boolean defined;
        public int foregroundColor;
        public int foregroundColorStartPosition;
        public int horizontalAnchor;
        public int italicsStartPosition;
        public int justification;
        public int penStyleId;
        public int priority;
        public boolean relativePositioning;
        public int row;
        public int rowCount;
        public int underlineStartPosition;
        public int verticalAnchor;
        public boolean visible;
        public int windowFillColor;
        public int windowStyleId;
        public final ArrayList rolledUpCaptions = new ArrayList();
        public final SpannableStringBuilder captionStringBuilder = new SpannableStringBuilder();

        static {
            int argbColorFromCeaColor = getArgbColorFromCeaColor(0, 0, 0, 0);
            COLOR_SOLID_BLACK = argbColorFromCeaColor;
            int argbColorFromCeaColor2 = getArgbColorFromCeaColor(0, 0, 0, 3);
            WINDOW_STYLE_JUSTIFICATION = new int[]{0, 0, 0, 0, 0, 2, 0};
            WINDOW_STYLE_PRINT_DIRECTION = new int[]{0, 0, 0, 0, 0, 0, 2};
            WINDOW_STYLE_SCROLL_DIRECTION = new int[]{3, 3, 3, 3, 3, 3, 1};
            WINDOW_STYLE_WORD_WRAP = new boolean[]{false, false, false, true, true, true, false};
            WINDOW_STYLE_FILL = new int[]{argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor, argbColorFromCeaColor};
            PEN_STYLE_FONT_STYLE = new int[]{0, 1, 2, 3, 4, 3, 4};
            PEN_STYLE_EDGE_TYPE = new int[]{0, 0, 0, 0, 0, 3, 3};
            PEN_STYLE_BACKGROUND = new int[]{argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor2};
        }

        public CueInfoBuilder() {
            reset();
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0025  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int getArgbColorFromCeaColor(int i, int i2, int i3, int i4) {
            int i5;
            Log.checkIndex(i, 4);
            Log.checkIndex(i2, 4);
            Log.checkIndex(i3, 4);
            Log.checkIndex(i4, 4);
            if (i4 != 0 && i4 != 1) {
                if (i4 == 2) {
                    i5 = 127;
                } else if (i4 == 3) {
                    i5 = 0;
                }
                return Color.argb(i5, i <= 1 ? 255 : 0, i2 <= 1 ? 255 : 0, i3 > 1 ? 255 : 0);
            }
            i5 = 255;
            return Color.argb(i5, i <= 1 ? 255 : 0, i2 <= 1 ? 255 : 0, i3 > 1 ? 255 : 0);
        }

        public final void append(char c) {
            SpannableStringBuilder spannableStringBuilder = this.captionStringBuilder;
            if (c != '\n') {
                spannableStringBuilder.append(c);
                return;
            }
            ArrayList arrayList = this.rolledUpCaptions;
            arrayList.add(buildSpannableString());
            spannableStringBuilder.clear();
            if (this.italicsStartPosition != -1) {
                this.italicsStartPosition = 0;
            }
            if (this.underlineStartPosition != -1) {
                this.underlineStartPosition = 0;
            }
            if (this.foregroundColorStartPosition != -1) {
                this.foregroundColorStartPosition = 0;
            }
            if (this.backgroundColorStartPosition != -1) {
                this.backgroundColorStartPosition = 0;
            }
            while (true) {
                if (arrayList.size() < this.rowCount && arrayList.size() < 15) {
                    this.row = arrayList.size();
                    return;
                }
                arrayList.remove(0);
            }
        }

        public final SpannableString buildSpannableString() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.captionStringBuilder);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.italicsStartPosition != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.italicsStartPosition, length, 33);
                }
                if (this.underlineStartPosition != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.underlineStartPosition, length, 33);
                }
                if (this.foregroundColorStartPosition != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.foregroundColor), this.foregroundColorStartPosition, length, 33);
                }
                if (this.backgroundColorStartPosition != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.backgroundColor), this.backgroundColorStartPosition, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public final void reset() {
            this.rolledUpCaptions.clear();
            this.captionStringBuilder.clear();
            this.italicsStartPosition = -1;
            this.underlineStartPosition = -1;
            this.foregroundColorStartPosition = -1;
            this.backgroundColorStartPosition = -1;
            this.row = 0;
            this.defined = false;
            this.visible = false;
            this.priority = 4;
            this.relativePositioning = false;
            this.verticalAnchor = 0;
            this.horizontalAnchor = 0;
            this.anchorId = 0;
            this.rowCount = 15;
            this.justification = 0;
            this.windowStyleId = 0;
            this.penStyleId = 0;
            int i = COLOR_SOLID_BLACK;
            this.windowFillColor = i;
            this.foregroundColor = COLOR_SOLID_WHITE;
            this.backgroundColor = i;
        }

        public final void setPenAttributes(boolean z, boolean z2) {
            int i = this.italicsStartPosition;
            SpannableStringBuilder spannableStringBuilder = this.captionStringBuilder;
            if (i != -1) {
                if (!z) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.italicsStartPosition, spannableStringBuilder.length(), 33);
                    this.italicsStartPosition = -1;
                }
            } else if (z) {
                this.italicsStartPosition = spannableStringBuilder.length();
            }
            if (this.underlineStartPosition == -1) {
                if (z2) {
                    this.underlineStartPosition = spannableStringBuilder.length();
                }
            } else {
                if (z2) {
                    return;
                }
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.underlineStartPosition, spannableStringBuilder.length(), 33);
                this.underlineStartPosition = -1;
            }
        }

        public final void setPenColor(int i, int i2) {
            int i3 = this.foregroundColorStartPosition;
            SpannableStringBuilder spannableStringBuilder = this.captionStringBuilder;
            if (i3 != -1 && this.foregroundColor != i) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.foregroundColor), this.foregroundColorStartPosition, spannableStringBuilder.length(), 33);
            }
            if (i != COLOR_SOLID_WHITE) {
                this.foregroundColorStartPosition = spannableStringBuilder.length();
                this.foregroundColor = i;
            }
            if (this.backgroundColorStartPosition != -1 && this.backgroundColor != i2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.backgroundColor), this.backgroundColorStartPosition, spannableStringBuilder.length(), 33);
            }
            if (i2 != COLOR_SOLID_BLACK) {
                this.backgroundColorStartPosition = spannableStringBuilder.length();
                this.backgroundColor = i2;
            }
        }
    }

    public Cea708Decoder(int i, List list) {
        this.selectedServiceNumber = i == -1 ? 1 : i;
        if (list != null) {
            byte[] bArr = CodecSpecificDataUtil.NAL_START_CODE;
            if (list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
                byte b = ((byte[]) list.get(0))[0];
            }
        }
        this.cueInfoBuilders = new CueInfoBuilder[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.cueInfoBuilders[i2] = new CueInfoBuilder();
        }
        this.currentCueInfoBuilder = this.cueInfoBuilders[0];
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    public final PrioritySet createSubtitle() {
        List list = this.cues;
        this.lastCues = list;
        list.getClass();
        return new PrioritySet(list);
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    public final void decode(CeaDecoder.CeaInputBuffer ceaInputBuffer) {
        ByteBuffer byteBuffer = ceaInputBuffer.data;
        byteBuffer.getClass();
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        ParsableByteArray parsableByteArray = this.ccData;
        parsableByteArray.reset(limit, array);
        while (parsableByteArray.bytesLeft() >= 3) {
            int readUnsignedByte = parsableByteArray.readUnsignedByte();
            int i = readUnsignedByte & 3;
            boolean z = (readUnsignedByte & 4) == 4;
            byte readUnsignedByte2 = (byte) parsableByteArray.readUnsignedByte();
            byte readUnsignedByte3 = (byte) parsableByteArray.readUnsignedByte();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        finalizeCurrentPacket();
                        int i2 = (readUnsignedByte2 & 192) >> 6;
                        int i3 = this.previousSequenceNumber;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            resetCueBuilders$1();
                            Log.w("Cea708Decoder", "Sequence number discontinuity. previous=" + this.previousSequenceNumber + " current=" + i2);
                        }
                        this.previousSequenceNumber = i2;
                        int i4 = readUnsignedByte2 & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        VorbisBitArray vorbisBitArray = new VorbisBitArray(i2, i4);
                        this.currentDtvCcPacket = vorbisBitArray;
                        vorbisBitArray.bitOffset = 1;
                        vorbisBitArray.data[0] = readUnsignedByte3;
                    } else {
                        Log.checkArgument(i == 2);
                        VorbisBitArray vorbisBitArray2 = this.currentDtvCcPacket;
                        if (vorbisBitArray2 == null) {
                            Log.e("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr = vorbisBitArray2.data;
                            int i5 = vorbisBitArray2.bitOffset;
                            int i6 = i5 + 1;
                            vorbisBitArray2.bitOffset = i6;
                            bArr[i5] = readUnsignedByte2;
                            vorbisBitArray2.bitOffset = i5 + 2;
                            bArr[i6] = readUnsignedByte3;
                        }
                    }
                    VorbisBitArray vorbisBitArray3 = this.currentDtvCcPacket;
                    if (vorbisBitArray3.bitOffset == (vorbisBitArray3.byteOffset * 2) - 1) {
                        finalizeCurrentPacket();
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void finalizeCurrentPacket() {
        int i;
        int i2;
        boolean z;
        char c;
        int i3;
        VorbisBitArray vorbisBitArray = this.currentDtvCcPacket;
        if (vorbisBitArray == null) {
            return;
        }
        int i4 = 2;
        if (vorbisBitArray.bitOffset != (vorbisBitArray.byteOffset * 2) - 1) {
            Log.d("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.currentDtvCcPacket.byteOffset * 2) - 1) + ", but current index is " + this.currentDtvCcPacket.bitOffset + " (sequence number " + this.currentDtvCcPacket.byteLimit + ");");
        }
        VorbisBitArray vorbisBitArray2 = this.currentDtvCcPacket;
        byte[] bArr = vorbisBitArray2.data;
        int i5 = vorbisBitArray2.bitOffset;
        VorbisBitArray vorbisBitArray3 = this.captionChannelPacketData;
        vorbisBitArray3.reset(i5, bArr);
        boolean z2 = false;
        while (true) {
            if (vorbisBitArray3.bitsLeft() > 0) {
                int i6 = 3;
                int readBits = vorbisBitArray3.readBits(3);
                int readBits2 = vorbisBitArray3.readBits(5);
                if (readBits == 7) {
                    vorbisBitArray3.skipBits(i4);
                    readBits = vorbisBitArray3.readBits(6);
                    if (readBits < 7) {
                        ErrorCode$EnumUnboxingLocalUtility.m(readBits, "Invalid extended service number: ", "Cea708Decoder");
                    }
                }
                if (readBits2 == 0) {
                    if (readBits != 0) {
                        Log.w("Cea708Decoder", "serviceNumber is non-zero (" + readBits + ") when blockSize is 0");
                    }
                } else if (readBits != this.selectedServiceNumber) {
                    vorbisBitArray3.skipBytes(readBits2);
                } else {
                    int position = (readBits2 * 8) + vorbisBitArray3.getPosition();
                    while (vorbisBitArray3.getPosition() < position) {
                        int readBits3 = vorbisBitArray3.readBits(8);
                        if (readBits3 != 16) {
                            if (readBits3 <= 31) {
                                if (readBits3 != 0) {
                                    if (readBits3 == i6) {
                                        this.cues = getDisplayCues$1();
                                    } else if (readBits3 != 8) {
                                        switch (readBits3) {
                                            case 12:
                                                resetCueBuilders$1();
                                                break;
                                            case 13:
                                                this.currentCueInfoBuilder.append('\n');
                                                break;
                                            case 14:
                                                break;
                                            default:
                                                if (readBits3 < 17 || readBits3 > 23) {
                                                    if (readBits3 < 24 || readBits3 > 31) {
                                                        ErrorCode$EnumUnboxingLocalUtility.m(readBits3, "Invalid C0 command: ", "Cea708Decoder");
                                                        break;
                                                    } else {
                                                        Log.w("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + readBits3);
                                                        vorbisBitArray3.skipBits(16);
                                                        break;
                                                    }
                                                } else {
                                                    Log.w("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + readBits3);
                                                    vorbisBitArray3.skipBits(8);
                                                    break;
                                                }
                                        }
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder = this.currentCueInfoBuilder.captionStringBuilder;
                                        int length = spannableStringBuilder.length();
                                        if (length > 0) {
                                            spannableStringBuilder.delete(length - 1, length);
                                        }
                                    }
                                }
                                i3 = i4;
                                i = i6;
                                i2 = position;
                            } else if (readBits3 <= 127) {
                                if (readBits3 == 127) {
                                    this.currentCueInfoBuilder.append((char) 9835);
                                } else {
                                    this.currentCueInfoBuilder.append((char) (readBits3 & 255));
                                }
                                i3 = i4;
                                i = i6;
                                i2 = position;
                                z2 = true;
                            } else {
                                if (readBits3 <= 159) {
                                    CueInfoBuilder[] cueInfoBuilderArr = this.cueInfoBuilders;
                                    switch (readBits3) {
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 132:
                                        case 133:
                                        case 134:
                                        case 135:
                                            i = i6;
                                            i2 = position;
                                            z = true;
                                            int i7 = readBits3 - 128;
                                            if (this.currentWindow != i7) {
                                                this.currentWindow = i7;
                                                this.currentCueInfoBuilder = cueInfoBuilderArr[i7];
                                                break;
                                            }
                                            break;
                                        case 136:
                                            i = i6;
                                            i2 = position;
                                            z = true;
                                            for (int i8 = 1; i8 <= 8; i8++) {
                                                if (vorbisBitArray3.readBit()) {
                                                    CueInfoBuilder cueInfoBuilder = cueInfoBuilderArr[8 - i8];
                                                    cueInfoBuilder.rolledUpCaptions.clear();
                                                    cueInfoBuilder.captionStringBuilder.clear();
                                                    cueInfoBuilder.italicsStartPosition = -1;
                                                    cueInfoBuilder.underlineStartPosition = -1;
                                                    cueInfoBuilder.foregroundColorStartPosition = -1;
                                                    cueInfoBuilder.backgroundColorStartPosition = -1;
                                                    cueInfoBuilder.row = 0;
                                                }
                                            }
                                            break;
                                        case 137:
                                            i = i6;
                                            i2 = position;
                                            for (int i9 = 1; i9 <= 8; i9++) {
                                                if (vorbisBitArray3.readBit()) {
                                                    cueInfoBuilderArr[8 - i9].visible = true;
                                                }
                                            }
                                            z = true;
                                            break;
                                        case 138:
                                            i = i6;
                                            i2 = position;
                                            for (int i10 = 1; i10 <= 8; i10++) {
                                                if (vorbisBitArray3.readBit()) {
                                                    cueInfoBuilderArr[8 - i10].visible = false;
                                                }
                                            }
                                            z = true;
                                            break;
                                        case 139:
                                            i = i6;
                                            i2 = position;
                                            for (int i11 = 1; i11 <= 8; i11++) {
                                                if (vorbisBitArray3.readBit()) {
                                                    cueInfoBuilderArr[8 - i11].visible = !r1.visible;
                                                }
                                            }
                                            z = true;
                                            break;
                                        case 140:
                                            i = i6;
                                            i2 = position;
                                            for (int i12 = 1; i12 <= 8; i12++) {
                                                if (vorbisBitArray3.readBit()) {
                                                    cueInfoBuilderArr[8 - i12].reset();
                                                }
                                            }
                                            z = true;
                                            break;
                                        case 141:
                                            i = i6;
                                            i2 = position;
                                            vorbisBitArray3.skipBits(8);
                                            z = true;
                                            break;
                                        case 142:
                                            i = i6;
                                            i2 = position;
                                            z = true;
                                            break;
                                        case 143:
                                            i = i6;
                                            i2 = position;
                                            resetCueBuilders$1();
                                            z = true;
                                            break;
                                        case 144:
                                            i2 = position;
                                            if (!this.currentCueInfoBuilder.defined) {
                                                vorbisBitArray3.skipBits(16);
                                                i = 3;
                                                z = true;
                                                break;
                                            } else {
                                                vorbisBitArray3.readBits(4);
                                                vorbisBitArray3.readBits(2);
                                                vorbisBitArray3.readBits(2);
                                                boolean readBit = vorbisBitArray3.readBit();
                                                boolean readBit2 = vorbisBitArray3.readBit();
                                                i = 3;
                                                vorbisBitArray3.readBits(3);
                                                vorbisBitArray3.readBits(3);
                                                this.currentCueInfoBuilder.setPenAttributes(readBit, readBit2);
                                                z = true;
                                            }
                                        case 145:
                                            i2 = position;
                                            if (this.currentCueInfoBuilder.defined) {
                                                int argbColorFromCeaColor = CueInfoBuilder.getArgbColorFromCeaColor(vorbisBitArray3.readBits(2), vorbisBitArray3.readBits(2), vorbisBitArray3.readBits(2), vorbisBitArray3.readBits(2));
                                                int argbColorFromCeaColor2 = CueInfoBuilder.getArgbColorFromCeaColor(vorbisBitArray3.readBits(2), vorbisBitArray3.readBits(2), vorbisBitArray3.readBits(2), vorbisBitArray3.readBits(2));
                                                vorbisBitArray3.skipBits(2);
                                                CueInfoBuilder.getArgbColorFromCeaColor(vorbisBitArray3.readBits(2), vorbisBitArray3.readBits(2), vorbisBitArray3.readBits(2), 0);
                                                this.currentCueInfoBuilder.setPenColor(argbColorFromCeaColor, argbColorFromCeaColor2);
                                            } else {
                                                vorbisBitArray3.skipBits(24);
                                            }
                                            i = 3;
                                            z = true;
                                            break;
                                        case 146:
                                            i2 = position;
                                            if (this.currentCueInfoBuilder.defined) {
                                                vorbisBitArray3.skipBits(4);
                                                int readBits4 = vorbisBitArray3.readBits(4);
                                                vorbisBitArray3.skipBits(2);
                                                vorbisBitArray3.readBits(6);
                                                CueInfoBuilder cueInfoBuilder2 = this.currentCueInfoBuilder;
                                                if (cueInfoBuilder2.row != readBits4) {
                                                    cueInfoBuilder2.append('\n');
                                                }
                                                cueInfoBuilder2.row = readBits4;
                                            } else {
                                                vorbisBitArray3.skipBits(16);
                                            }
                                            i = 3;
                                            z = true;
                                            break;
                                        case 147:
                                        case 148:
                                        case 149:
                                        case 150:
                                        default:
                                            ErrorCode$EnumUnboxingLocalUtility.m(readBits3, "Invalid C1 command: ", "Cea708Decoder");
                                            i = i6;
                                            i2 = position;
                                            z = true;
                                            break;
                                        case 151:
                                            i2 = position;
                                            if (this.currentCueInfoBuilder.defined) {
                                                int argbColorFromCeaColor3 = CueInfoBuilder.getArgbColorFromCeaColor(vorbisBitArray3.readBits(2), vorbisBitArray3.readBits(2), vorbisBitArray3.readBits(2), vorbisBitArray3.readBits(2));
                                                vorbisBitArray3.readBits(2);
                                                CueInfoBuilder.getArgbColorFromCeaColor(vorbisBitArray3.readBits(2), vorbisBitArray3.readBits(2), vorbisBitArray3.readBits(2), 0);
                                                vorbisBitArray3.readBit();
                                                vorbisBitArray3.readBit();
                                                vorbisBitArray3.readBits(2);
                                                vorbisBitArray3.readBits(2);
                                                int readBits5 = vorbisBitArray3.readBits(2);
                                                vorbisBitArray3.skipBits(8);
                                                CueInfoBuilder cueInfoBuilder3 = this.currentCueInfoBuilder;
                                                cueInfoBuilder3.windowFillColor = argbColorFromCeaColor3;
                                                cueInfoBuilder3.justification = readBits5;
                                            } else {
                                                vorbisBitArray3.skipBits(32);
                                            }
                                            i = 3;
                                            z = true;
                                            break;
                                        case 152:
                                        case 153:
                                        case 154:
                                        case 155:
                                        case 156:
                                        case 157:
                                        case 158:
                                        case 159:
                                            int i13 = readBits3 - 152;
                                            CueInfoBuilder cueInfoBuilder4 = cueInfoBuilderArr[i13];
                                            vorbisBitArray3.skipBits(i4);
                                            boolean readBit3 = vorbisBitArray3.readBit();
                                            vorbisBitArray3.skipBits(i4);
                                            int readBits6 = vorbisBitArray3.readBits(i6);
                                            boolean readBit4 = vorbisBitArray3.readBit();
                                            int readBits7 = vorbisBitArray3.readBits(7);
                                            int readBits8 = vorbisBitArray3.readBits(8);
                                            int readBits9 = vorbisBitArray3.readBits(4);
                                            int readBits10 = vorbisBitArray3.readBits(4);
                                            vorbisBitArray3.skipBits(i4);
                                            vorbisBitArray3.skipBits(6);
                                            vorbisBitArray3.skipBits(i4);
                                            int readBits11 = vorbisBitArray3.readBits(3);
                                            i2 = position;
                                            int readBits12 = vorbisBitArray3.readBits(3);
                                            cueInfoBuilder4.defined = true;
                                            cueInfoBuilder4.visible = readBit3;
                                            cueInfoBuilder4.priority = readBits6;
                                            cueInfoBuilder4.relativePositioning = readBit4;
                                            cueInfoBuilder4.verticalAnchor = readBits7;
                                            cueInfoBuilder4.horizontalAnchor = readBits8;
                                            cueInfoBuilder4.anchorId = readBits9;
                                            int i14 = readBits10 + 1;
                                            if (cueInfoBuilder4.rowCount != i14) {
                                                cueInfoBuilder4.rowCount = i14;
                                                while (true) {
                                                    ArrayList arrayList = cueInfoBuilder4.rolledUpCaptions;
                                                    if (arrayList.size() >= cueInfoBuilder4.rowCount || arrayList.size() >= 15) {
                                                        arrayList.remove(0);
                                                    }
                                                }
                                            }
                                            if (readBits11 != 0 && cueInfoBuilder4.windowStyleId != readBits11) {
                                                cueInfoBuilder4.windowStyleId = readBits11;
                                                int i15 = readBits11 - 1;
                                                int i16 = CueInfoBuilder.WINDOW_STYLE_FILL[i15];
                                                boolean z3 = CueInfoBuilder.WINDOW_STYLE_WORD_WRAP[i15];
                                                int i17 = CueInfoBuilder.WINDOW_STYLE_PRINT_DIRECTION[i15];
                                                int i18 = CueInfoBuilder.WINDOW_STYLE_SCROLL_DIRECTION[i15];
                                                int i19 = CueInfoBuilder.WINDOW_STYLE_JUSTIFICATION[i15];
                                                cueInfoBuilder4.windowFillColor = i16;
                                                cueInfoBuilder4.justification = i19;
                                            }
                                            if (readBits12 != 0 && cueInfoBuilder4.penStyleId != readBits12) {
                                                cueInfoBuilder4.penStyleId = readBits12;
                                                int i20 = readBits12 - 1;
                                                int i21 = CueInfoBuilder.PEN_STYLE_EDGE_TYPE[i20];
                                                int i22 = CueInfoBuilder.PEN_STYLE_FONT_STYLE[i20];
                                                cueInfoBuilder4.setPenAttributes(false, false);
                                                cueInfoBuilder4.setPenColor(CueInfoBuilder.COLOR_SOLID_WHITE, CueInfoBuilder.PEN_STYLE_BACKGROUND[i20]);
                                            }
                                            if (this.currentWindow != i13) {
                                                this.currentWindow = i13;
                                                this.currentCueInfoBuilder = cueInfoBuilderArr[i13];
                                            }
                                            i = 3;
                                            z = true;
                                            break;
                                    }
                                } else {
                                    i = i6;
                                    i2 = position;
                                    z = true;
                                    if (readBits3 <= 255) {
                                        this.currentCueInfoBuilder.append((char) (readBits3 & 255));
                                    } else {
                                        ErrorCode$EnumUnboxingLocalUtility.m(readBits3, "Invalid base command: ", "Cea708Decoder");
                                        i3 = 2;
                                        c = 7;
                                    }
                                }
                                z2 = z;
                                i3 = 2;
                                c = 7;
                            }
                            z = true;
                            c = 7;
                        } else {
                            i = i6;
                            i2 = position;
                            z = true;
                            int readBits13 = vorbisBitArray3.readBits(8);
                            if (readBits13 <= 31) {
                                c = 7;
                                if (readBits13 > 7) {
                                    if (readBits13 <= 15) {
                                        vorbisBitArray3.skipBits(8);
                                    } else if (readBits13 <= 23) {
                                        vorbisBitArray3.skipBits(16);
                                    } else if (readBits13 <= 31) {
                                        vorbisBitArray3.skipBits(24);
                                    }
                                }
                            } else {
                                c = 7;
                                if (readBits13 <= 127) {
                                    if (readBits13 == 32) {
                                        this.currentCueInfoBuilder.append(' ');
                                    } else if (readBits13 == 33) {
                                        this.currentCueInfoBuilder.append((char) 160);
                                    } else if (readBits13 == 37) {
                                        this.currentCueInfoBuilder.append((char) 8230);
                                    } else if (readBits13 == 42) {
                                        this.currentCueInfoBuilder.append((char) 352);
                                    } else if (readBits13 == 44) {
                                        this.currentCueInfoBuilder.append((char) 338);
                                    } else if (readBits13 == 63) {
                                        this.currentCueInfoBuilder.append((char) 376);
                                    } else if (readBits13 == 57) {
                                        this.currentCueInfoBuilder.append((char) 8482);
                                    } else if (readBits13 == 58) {
                                        this.currentCueInfoBuilder.append((char) 353);
                                    } else if (readBits13 == 60) {
                                        this.currentCueInfoBuilder.append((char) 339);
                                    } else if (readBits13 != 61) {
                                        switch (readBits13) {
                                            case 48:
                                                this.currentCueInfoBuilder.append((char) 9608);
                                                break;
                                            case 49:
                                                this.currentCueInfoBuilder.append((char) 8216);
                                                break;
                                            case 50:
                                                this.currentCueInfoBuilder.append((char) 8217);
                                                break;
                                            case 51:
                                                this.currentCueInfoBuilder.append((char) 8220);
                                                break;
                                            case 52:
                                                this.currentCueInfoBuilder.append((char) 8221);
                                                break;
                                            case 53:
                                                this.currentCueInfoBuilder.append((char) 8226);
                                                break;
                                            default:
                                                switch (readBits13) {
                                                    case 118:
                                                        this.currentCueInfoBuilder.append((char) 8539);
                                                        break;
                                                    case 119:
                                                        this.currentCueInfoBuilder.append((char) 8540);
                                                        break;
                                                    case 120:
                                                        this.currentCueInfoBuilder.append((char) 8541);
                                                        break;
                                                    case 121:
                                                        this.currentCueInfoBuilder.append((char) 8542);
                                                        break;
                                                    case 122:
                                                        this.currentCueInfoBuilder.append((char) 9474);
                                                        break;
                                                    case 123:
                                                        this.currentCueInfoBuilder.append((char) 9488);
                                                        break;
                                                    case 124:
                                                        this.currentCueInfoBuilder.append((char) 9492);
                                                        break;
                                                    case 125:
                                                        this.currentCueInfoBuilder.append((char) 9472);
                                                        break;
                                                    case 126:
                                                        this.currentCueInfoBuilder.append((char) 9496);
                                                        break;
                                                    case 127:
                                                        this.currentCueInfoBuilder.append((char) 9484);
                                                        break;
                                                    default:
                                                        ErrorCode$EnumUnboxingLocalUtility.m(readBits13, "Invalid G2 character: ", "Cea708Decoder");
                                                        break;
                                                }
                                        }
                                    } else {
                                        this.currentCueInfoBuilder.append((char) 8480);
                                    }
                                    z2 = true;
                                } else if (readBits13 > 159) {
                                    i3 = 2;
                                    if (readBits13 <= 255) {
                                        if (readBits13 == 160) {
                                            this.currentCueInfoBuilder.append((char) 13252);
                                        } else {
                                            ErrorCode$EnumUnboxingLocalUtility.m(readBits13, "Invalid G3 character: ", "Cea708Decoder");
                                            this.currentCueInfoBuilder.append('_');
                                        }
                                        z2 = true;
                                    } else {
                                        ErrorCode$EnumUnboxingLocalUtility.m(readBits13, "Invalid extended command: ", "Cea708Decoder");
                                    }
                                } else if (readBits13 <= 135) {
                                    vorbisBitArray3.skipBits(32);
                                } else if (readBits13 <= 143) {
                                    vorbisBitArray3.skipBits(40);
                                } else if (readBits13 <= 159) {
                                    i3 = 2;
                                    vorbisBitArray3.skipBits(2);
                                    vorbisBitArray3.skipBits(vorbisBitArray3.readBits(6) * 8);
                                }
                            }
                            i3 = 2;
                        }
                        i6 = i;
                        position = i2;
                        i4 = i3;
                    }
                }
            }
        }
        if (z2) {
            this.cues = getDisplayCues$1();
        }
        this.currentDtvCcPacket = null;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    public final void flush() {
        super.flush();
        this.cues = null;
        this.lastCues = null;
        this.currentWindow = 0;
        this.currentCueInfoBuilder = this.cueInfoBuilders[0];
        resetCueBuilders$1();
        this.currentDtvCcPacket = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List getDisplayCues$1() {
        Cea708CueInfo cea708CueInfo;
        Layout.Alignment alignment;
        float f;
        float f2;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            CueInfoBuilder[] cueInfoBuilderArr = this.cueInfoBuilders;
            CueInfoBuilder cueInfoBuilder = cueInfoBuilderArr[i];
            if (cueInfoBuilder.defined && (!cueInfoBuilder.rolledUpCaptions.isEmpty() || cueInfoBuilder.captionStringBuilder.length() != 0)) {
                CueInfoBuilder cueInfoBuilder2 = cueInfoBuilderArr[i];
                if (cueInfoBuilder2.visible) {
                    if (cueInfoBuilder2.defined) {
                        ArrayList arrayList2 = cueInfoBuilder2.rolledUpCaptions;
                        if (!arrayList2.isEmpty() || cueInfoBuilder2.captionStringBuilder.length() != 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                spannableStringBuilder.append((CharSequence) arrayList2.get(i2));
                                spannableStringBuilder.append('\n');
                            }
                            spannableStringBuilder.append((CharSequence) cueInfoBuilder2.buildSpannableString());
                            int i3 = cueInfoBuilder2.justification;
                            if (i3 != 0) {
                                if (i3 == 1) {
                                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                } else if (i3 == 2) {
                                    alignment = Layout.Alignment.ALIGN_CENTER;
                                } else if (i3 != 3) {
                                    throw new IllegalArgumentException("Unexpected justification value: " + cueInfoBuilder2.justification);
                                }
                                Layout.Alignment alignment2 = alignment;
                                if (cueInfoBuilder2.relativePositioning) {
                                    f = cueInfoBuilder2.horizontalAnchor / 209.0f;
                                    f2 = cueInfoBuilder2.verticalAnchor / 74.0f;
                                } else {
                                    f = cueInfoBuilder2.horizontalAnchor / 99.0f;
                                    f2 = cueInfoBuilder2.verticalAnchor / 99.0f;
                                }
                                float f3 = (f * 0.9f) + 0.05f;
                                float f4 = (f2 * 0.9f) + 0.05f;
                                int i4 = cueInfoBuilder2.anchorId;
                                int i5 = i4 / 3;
                                int i6 = i5 != 0 ? 0 : i5 == 1 ? 1 : 2;
                                int i7 = i4 % 3;
                                int i8 = i7 != 0 ? 0 : i7 == 1 ? 1 : 2;
                                int i9 = cueInfoBuilder2.windowFillColor;
                                cea708CueInfo = new Cea708CueInfo(spannableStringBuilder, alignment2, f4, i6, f3, i8, i9 == CueInfoBuilder.COLOR_SOLID_BLACK, i9, cueInfoBuilder2.priority);
                                if (cea708CueInfo != null) {
                                    arrayList.add(cea708CueInfo);
                                }
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            Layout.Alignment alignment22 = alignment;
                            if (cueInfoBuilder2.relativePositioning) {
                            }
                            float f32 = (f * 0.9f) + 0.05f;
                            float f42 = (f2 * 0.9f) + 0.05f;
                            int i42 = cueInfoBuilder2.anchorId;
                            int i52 = i42 / 3;
                            if (i52 != 0) {
                            }
                            int i72 = i42 % 3;
                            if (i72 != 0) {
                            }
                            int i92 = cueInfoBuilder2.windowFillColor;
                            cea708CueInfo = new Cea708CueInfo(spannableStringBuilder, alignment22, f42, i6, f32, i8, i92 == CueInfoBuilder.COLOR_SOLID_BLACK, i92, cueInfoBuilder2.priority);
                            if (cea708CueInfo != null) {
                            }
                        }
                    }
                    cea708CueInfo = null;
                    if (cea708CueInfo != null) {
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, Cea708CueInfo.LEAST_IMPORTANT_FIRST);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            arrayList3.add(((Cea708CueInfo) arrayList.get(i10)).cue);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    public final boolean isNewSubtitleDataAvailable() {
        return this.cues != this.lastCues;
    }

    public final void resetCueBuilders$1() {
        for (int i = 0; i < 8; i++) {
            this.cueInfoBuilders[i].reset();
        }
    }
}
