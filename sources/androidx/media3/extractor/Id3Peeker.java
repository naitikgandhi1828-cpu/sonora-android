package androidx.media3.extractor;

import androidx.media3.common.Metadata;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.webvtt.WebvttCueParser;
import androidx.media3.session.DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0;
import java.io.EOFException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class Id3Peeker implements SubtitleParser {
    public final ParsableByteArray scratch;

    public Id3Peeker(int i) {
        switch (i) {
            case 1:
                this.scratch = new ParsableByteArray();
                break;
            default:
                this.scratch = new ParsableByteArray(10);
                break;
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public int getCueReplacementBehavior() {
        return 2;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public void parse(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        Cue build;
        ParsableByteArray parsableByteArray = this.scratch;
        parsableByteArray.reset(i2 + i, bArr);
        parsableByteArray.setPosition(i);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.bytesLeft() > 0) {
            Log.checkArgument("Incomplete Mp4Webvtt Top Level box header found.", parsableByteArray.bytesLeft() >= 8);
            int readInt = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1987343459) {
                int i3 = readInt - 8;
                CharSequence charSequence = null;
                Cue.Builder builder = null;
                while (i3 > 0) {
                    Log.checkArgument("Incomplete vtt cue box header found.", i3 >= 8);
                    int readInt2 = parsableByteArray.readInt();
                    int readInt3 = parsableByteArray.readInt();
                    int i4 = readInt2 - 8;
                    byte[] bArr2 = parsableByteArray.data;
                    int i5 = parsableByteArray.position;
                    int i6 = Util.SDK_INT;
                    String str = new String(bArr2, i5, i4, StandardCharsets.UTF_8);
                    parsableByteArray.skipBytes(i4);
                    i3 = (i3 - 8) - i4;
                    if (readInt3 == 1937011815) {
                        WebvttCueParser.WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueParser.WebvttCueInfoBuilder();
                        WebvttCueParser.parseCueSettingsList(str, webvttCueInfoBuilder);
                        builder = webvttCueInfoBuilder.toCueBuilder();
                    } else if (readInt3 == 1885436268) {
                        charSequence = WebvttCueParser.parseCueText(null, str.trim(), Collections.emptyList());
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (builder != null) {
                    builder.text = charSequence;
                    build = builder.build();
                } else {
                    Pattern pattern = WebvttCueParser.CUE_HEADER_PATTERN;
                    WebvttCueParser.WebvttCueInfoBuilder webvttCueInfoBuilder2 = new WebvttCueParser.WebvttCueInfoBuilder();
                    webvttCueInfoBuilder2.text = charSequence;
                    build = webvttCueInfoBuilder2.toCueBuilder().build();
                }
                arrayList.add(build);
            } else {
                parsableByteArray.skipBytes(readInt - 8);
            }
        }
        consumer.accept(new CuesWithTiming(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    public Metadata peekId3Data(DefaultExtractorInput defaultExtractorInput, DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0) {
        ParsableByteArray parsableByteArray = this.scratch;
        Metadata metadata = null;
        int i = 0;
        while (true) {
            try {
                defaultExtractorInput.peekFully(parsableByteArray.data, 0, 10, false);
                parsableByteArray.setPosition(0);
                if (parsableByteArray.readUnsignedInt24() != 4801587) {
                    break;
                }
                parsableByteArray.skipBytes(3);
                int readSynchSafeInt = parsableByteArray.readSynchSafeInt();
                int i2 = readSynchSafeInt + 10;
                if (metadata == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(parsableByteArray.data, 0, bArr, 0, 10);
                    defaultExtractorInput.peekFully(bArr, 10, readSynchSafeInt, false);
                    metadata = new Id3Decoder(defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0).decode(i2, bArr);
                } else {
                    defaultExtractorInput.advancePeekPosition(readSynchSafeInt, false);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        defaultExtractorInput.peekBufferPosition = 0;
        defaultExtractorInput.advancePeekPosition(i, false);
        return metadata;
    }
}
