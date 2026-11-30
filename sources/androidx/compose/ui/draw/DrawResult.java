package androidx.compose.ui.draw;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import androidx.compose.animation.FlingCalculator;
import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.Animations;
import androidx.compose.animation.core.FloatAnimationSpec;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.KeyMapping;
import androidx.compose.foundation.text.KeyMappingKt$commonKeyMapping$1;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.MappedKeys;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.RippleNodeFactory;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.pointer.Node;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.platform.DefaultImpl$getFontLoadState$initCallback$1;
import androidx.compose.ui.text.platform.ImmutableBool;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import androidx.emoji2.text.EmojiCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.LongArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher;
import androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.audio.MediaCodecAudioRenderer;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.mkv.MatroskaExtractor;
import androidx.media3.extractor.mkv.VarintReader;
import androidx.media3.session.MediaLibraryService$LibraryParams;
import androidx.media3.session.MediaLibraryServiceLegacyStub;
import androidx.media3.session.MediaSession$ControllerCb;
import androidx.media3.session.legacy.MediaBrowserServiceCompat;
import androidx.media3.session.legacy.MediaSessionCompat$Token;
import coil.ImageLoader$Builder;
import com.google.android.gms.auth.api.signin.internal.Storage;
import com.google.android.gms.common.api.internal.zabn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public class DrawResult implements Animations, KeyMapping, MouseSelectionObserver, ColorProducer, Observer, MediaSession$ControllerCb {
    public static DrawResult zbd;
    public Object block;

    public /* synthetic */ DrawResult(Object obj) {
        this.block = obj;
    }

    public static synchronized DrawResult zbc(Context context) {
        DrawResult drawResult;
        synchronized (DrawResult.class) {
            Context applicationContext = context.getApplicationContext();
            synchronized (DrawResult.class) {
                drawResult = zbd;
                if (drawResult == null) {
                    drawResult = new DrawResult();
                    Storage storage = Storage.getInstance(applicationContext);
                    drawResult.block = storage;
                    storage.getSavedDefaultGoogleSignInAccount();
                    storage.getSavedDefaultGoogleSignInOptions();
                    zbd = drawResult;
                }
            }
            return drawResult;
        }
        return drawResult;
    }

    public void binaryElement(int i, int i2, DefaultExtractorInput defaultExtractorInput) {
        int i3;
        long j;
        int i4;
        int i5;
        int i6;
        MatroskaExtractor matroskaExtractor = (MatroskaExtractor) this.block;
        SparseArray sparseArray = matroskaExtractor.tracks;
        int i7 = 4;
        int i8 = 0;
        int i9 = 1;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (matroskaExtractor.blockState != 2) {
                    return;
                }
                MatroskaExtractor.Track track = (MatroskaExtractor.Track) sparseArray.get(matroskaExtractor.blockTrackNumber);
                if (matroskaExtractor.blockAdditionalId != 4 || !"V_VP9".equals(track.codecId)) {
                    defaultExtractorInput.skipFully(i2);
                    return;
                }
                ParsableByteArray parsableByteArray = matroskaExtractor.supplementalData;
                parsableByteArray.reset(i2);
                defaultExtractorInput.readFully(parsableByteArray.data, 0, i2, false);
                return;
            }
            if (i == 16877) {
                matroskaExtractor.assertInTrackEntry(i);
                MatroskaExtractor.Track track2 = matroskaExtractor.currentTrack;
                int i10 = track2.blockAddIdType;
                if (i10 != 1685485123 && i10 != 1685480259) {
                    defaultExtractorInput.skipFully(i2);
                    return;
                }
                byte[] bArr = new byte[i2];
                track2.dolbyVisionConfigBytes = bArr;
                defaultExtractorInput.readFully(bArr, 0, i2, false);
                return;
            }
            if (i == 16981) {
                matroskaExtractor.assertInTrackEntry(i);
                MatroskaExtractor.Track track3 = matroskaExtractor.currentTrack;
                byte[] bArr2 = new byte[i2];
                track3.sampleStrippedBytes = bArr2;
                defaultExtractorInput.readFully(bArr2, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr3 = new byte[i2];
                defaultExtractorInput.readFully(bArr3, 0, i2, false);
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.cryptoData = new TrackOutput.CryptoData(1, 0, 0, bArr3);
                return;
            }
            if (i == 21419) {
                ParsableByteArray parsableByteArray2 = matroskaExtractor.seekEntryIdBytes;
                Arrays.fill(parsableByteArray2.data, (byte) 0);
                defaultExtractorInput.readFully(parsableByteArray2.data, 4 - i2, i2, false);
                parsableByteArray2.setPosition(0);
                matroskaExtractor.seekEntryId = (int) parsableByteArray2.readUnsignedInt();
                return;
            }
            if (i == 25506) {
                matroskaExtractor.assertInTrackEntry(i);
                MatroskaExtractor.Track track4 = matroskaExtractor.currentTrack;
                byte[] bArr4 = new byte[i2];
                track4.codecPrivate = bArr4;
                defaultExtractorInput.readFully(bArr4, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw ParserException.createForMalformedContainer(null, "Unexpected id: " + i);
            }
            matroskaExtractor.assertInTrackEntry(i);
            MatroskaExtractor.Track track5 = matroskaExtractor.currentTrack;
            byte[] bArr5 = new byte[i2];
            track5.projectionData = bArr5;
            defaultExtractorInput.readFully(bArr5, 0, i2, false);
            return;
        }
        int i11 = matroskaExtractor.blockState;
        ParsableByteArray parsableByteArray3 = matroskaExtractor.scratch;
        if (i11 == 0) {
            VarintReader varintReader = matroskaExtractor.varintReader;
            matroskaExtractor.blockTrackNumber = (int) varintReader.readUnsignedVarint(defaultExtractorInput, false, true, 8);
            matroskaExtractor.blockTrackNumberLength = varintReader.length;
            matroskaExtractor.blockDurationUs = -9223372036854775807L;
            matroskaExtractor.blockState = 1;
            parsableByteArray3.reset(0);
        }
        MatroskaExtractor.Track track6 = (MatroskaExtractor.Track) sparseArray.get(matroskaExtractor.blockTrackNumber);
        if (track6 == null) {
            defaultExtractorInput.skipFully(i2 - matroskaExtractor.blockTrackNumberLength);
            matroskaExtractor.blockState = 0;
            return;
        }
        track6.output.getClass();
        if (matroskaExtractor.blockState == 1) {
            matroskaExtractor.readScratch(defaultExtractorInput, 3);
            int i12 = (parsableByteArray3.data[2] & 6) >> 1;
            if (i12 == 0) {
                matroskaExtractor.blockSampleCount = 1;
                int[] iArr = matroskaExtractor.blockSampleSizes;
                if (iArr == null) {
                    iArr = new int[1];
                } else if (iArr.length < 1) {
                    iArr = new int[Math.max(iArr.length * 2, 1)];
                }
                matroskaExtractor.blockSampleSizes = iArr;
                iArr[0] = (i2 - matroskaExtractor.blockTrackNumberLength) - 3;
            } else {
                matroskaExtractor.readScratch(defaultExtractorInput, 4);
                int i13 = (parsableByteArray3.data[3] & 255) + 1;
                matroskaExtractor.blockSampleCount = i13;
                int[] iArr2 = matroskaExtractor.blockSampleSizes;
                if (iArr2 == null) {
                    iArr2 = new int[i13];
                } else if (iArr2.length < i13) {
                    iArr2 = new int[Math.max(iArr2.length * 2, i13)];
                }
                matroskaExtractor.blockSampleSizes = iArr2;
                if (i12 == 2) {
                    int i14 = (i2 - matroskaExtractor.blockTrackNumberLength) - 4;
                    int i15 = matroskaExtractor.blockSampleCount;
                    Arrays.fill(iArr2, 0, i15, i14 / i15);
                } else {
                    if (i12 != 1) {
                        if (i12 != 3) {
                            throw ParserException.createForMalformedContainer(null, "Unexpected lacing value: " + i12);
                        }
                        int i16 = 0;
                        int i17 = 0;
                        while (true) {
                            int i18 = matroskaExtractor.blockSampleCount - i9;
                            if (i16 >= i18) {
                                matroskaExtractor.blockSampleSizes[i18] = ((i2 - matroskaExtractor.blockTrackNumberLength) - i7) - i17;
                                break;
                            }
                            matroskaExtractor.blockSampleSizes[i16] = i8;
                            int i19 = i7 + 1;
                            matroskaExtractor.readScratch(defaultExtractorInput, i19);
                            if (parsableByteArray3.data[i7] == 0) {
                                throw ParserException.createForMalformedContainer(null, "No valid varint length mask found");
                            }
                            int i20 = i8;
                            int i21 = 8;
                            while (true) {
                                if (i20 >= i21) {
                                    j = 0;
                                    i7 = i19;
                                    break;
                                }
                                int i22 = i9 << (7 - i20);
                                if ((parsableByteArray3.data[i7] & i22) != 0) {
                                    int i23 = i19 + i20;
                                    matroskaExtractor.readScratch(defaultExtractorInput, i23);
                                    j = parsableByteArray3.data[i7] & 255 & (~i22);
                                    while (i19 < i23) {
                                        j = (j << 8) | (parsableByteArray3.data[i19] & 255);
                                        i19++;
                                        i23 = i23;
                                    }
                                    int i24 = i23;
                                    if (i16 > 0) {
                                        j -= (1 << ((i20 * 7) + 6)) - 1;
                                    }
                                    i7 = i24;
                                } else {
                                    i20++;
                                    i21 = 8;
                                    i9 = 1;
                                }
                            }
                            if (j < -2147483648L || j > 2147483647L) {
                                break;
                            }
                            int i25 = (int) j;
                            int[] iArr3 = matroskaExtractor.blockSampleSizes;
                            if (i16 != 0) {
                                i25 += iArr3[i16 - 1];
                            }
                            iArr3[i16] = i25;
                            i17 += i25;
                            i16++;
                            i8 = 0;
                            i9 = 1;
                        }
                        throw ParserException.createForMalformedContainer(null, "EBML lacing sample size out of range.");
                    }
                    int i26 = 0;
                    int i27 = 0;
                    while (true) {
                        i4 = matroskaExtractor.blockSampleCount - 1;
                        if (i26 >= i4) {
                            break;
                        }
                        matroskaExtractor.blockSampleSizes[i26] = 0;
                        while (true) {
                            i5 = i7 + 1;
                            matroskaExtractor.readScratch(defaultExtractorInput, i5);
                            int i28 = parsableByteArray3.data[i7] & 255;
                            int[] iArr4 = matroskaExtractor.blockSampleSizes;
                            i6 = iArr4[i26] + i28;
                            iArr4[i26] = i6;
                            if (i28 != 255) {
                                break;
                            } else {
                                i7 = i5;
                            }
                        }
                        i27 += i6;
                        i26++;
                        i7 = i5;
                    }
                    matroskaExtractor.blockSampleSizes[i4] = ((i2 - matroskaExtractor.blockTrackNumberLength) - i7) - i27;
                }
            }
            byte[] bArr6 = parsableByteArray3.data;
            matroskaExtractor.blockTimeUs = matroskaExtractor.scaleTimecodeToUs((bArr6[1] & 255) | (bArr6[0] << 8)) + matroskaExtractor.clusterTimecodeUs;
            matroskaExtractor.blockFlags = (track6.type == 2 || (i == 163 && (parsableByteArray3.data[2] & 128) == 128)) ? 1 : 0;
            matroskaExtractor.blockState = 2;
            matroskaExtractor.blockSampleIndex = 0;
            i3 = 163;
        } else {
            i3 = 163;
        }
        if (i == i3) {
            while (true) {
                int i29 = matroskaExtractor.blockSampleIndex;
                if (i29 >= matroskaExtractor.blockSampleCount) {
                    matroskaExtractor.blockState = 0;
                    return;
                } else {
                    matroskaExtractor.commitSampleToOutput(track6, matroskaExtractor.blockTimeUs + ((matroskaExtractor.blockSampleIndex * track6.defaultSampleDurationNs) / 1000), matroskaExtractor.blockFlags, matroskaExtractor.writeSampleData(defaultExtractorInput, track6, matroskaExtractor.blockSampleSizes[i29], false), 0);
                    matroskaExtractor.blockSampleIndex++;
                }
            }
        } else {
            while (true) {
                int i30 = matroskaExtractor.blockSampleIndex;
                if (i30 >= matroskaExtractor.blockSampleCount) {
                    return;
                }
                int[] iArr5 = matroskaExtractor.blockSampleSizes;
                iArr5[i30] = matroskaExtractor.writeSampleData(defaultExtractorInput, track6, iArr5[i30], true);
                matroskaExtractor.blockSampleIndex++;
            }
        }
    }

    public boolean buildCache(LongSparseArray longSparseArray, LayoutCoordinates layoutCoordinates, LoaderManagerImpl loaderManagerImpl, boolean z) {
        MutableVector mutableVector = (MutableVector) this.block;
        int i = mutableVector.size;
        if (i <= 0) {
            return false;
        }
        Object[] objArr = mutableVector.content;
        int i2 = 0;
        boolean z2 = false;
        do {
            z2 = ((Node) objArr[i2]).buildCache(longSparseArray, layoutCoordinates, loaderManagerImpl, z) || z2;
            i2++;
        } while (i2 < i);
        return z2;
    }

    public void cleanUpHits(LoaderManagerImpl loaderManagerImpl) {
        MutableVector mutableVector = (MutableVector) this.block;
        int i = mutableVector.size;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((Node) mutableVector.content[i]).pointerIds.size == 0) {
                mutableVector.removeAt(i);
            }
        }
    }

    /* renamed from: clipRect-N_I0leg, reason: not valid java name */
    public void m246clipRectN_I0leg(float f, float f2, float f3, float f4, int i) {
        ((ImageLoader$Builder) this.block).getCanvas().mo298clipRectN_I0leg(f, f2, f3, f4, i);
    }

    public void encode(byte b) {
        ((Parcel) this.block).writeByte(b);
    }

    /* renamed from: encode--R2X_6o, reason: not valid java name */
    public void m247encodeR2X_6o(long j) {
        long m589getTypeUIouoOA = TextUnit.m589getTypeUIouoOA(j);
        byte b = 0;
        if (!TextUnitType.m594equalsimpl0(m589getTypeUIouoOA, 0L)) {
            if (TextUnitType.m594equalsimpl0(m589getTypeUIouoOA, 4294967296L)) {
                b = 1;
            } else if (TextUnitType.m594equalsimpl0(m589getTypeUIouoOA, 8589934592L)) {
                b = 2;
            }
        }
        encode(b);
        if (TextUnitType.m594equalsimpl0(TextUnit.m589getTypeUIouoOA(j), 0L)) {
            return;
        }
        encode(TextUnit.m590getValueimpl(j));
    }

    @Override // androidx.compose.animation.core.Animations
    public FloatAnimationSpec get(int i) {
        return (FloatAnimationSpec) this.block;
    }

    public State getFontLoadState() {
        EmojiCompat emojiCompat = EmojiCompat.get();
        if (emojiCompat.getLoadState() == 1) {
            return new ImmutableBool(true);
        }
        ParcelableSnapshotMutableState mutableStateOf = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
        DefaultImpl$getFontLoadState$initCallback$1 defaultImpl$getFontLoadState$initCallback$1 = new DefaultImpl$getFontLoadState$initCallback$1(mutableStateOf, this);
        emojiCompat.mInitLock.writeLock().lock();
        try {
            if (emojiCompat.mLoadState != 1 && emojiCompat.mLoadState != 2) {
                emojiCompat.mInitCallbacks.add(defaultImpl$getFontLoadState$initCallback$1);
                emojiCompat.mInitLock.writeLock().unlock();
                return mutableStateOf;
            }
            emojiCompat.mMainHandler.post(new zabn(Arrays.asList(defaultImpl$getFontLoadState$initCallback$1), emojiCompat.mLoadState, null));
            emojiCompat.mInitLock.writeLock().unlock();
            return mutableStateOf;
        } catch (Throwable th) {
            emojiCompat.mInitLock.writeLock().unlock();
            throw th;
        }
    }

    public void inset(float f, float f2, float f3, float f4) {
        ImageLoader$Builder imageLoader$Builder = (ImageLoader$Builder) this.block;
        Canvas canvas = imageLoader$Builder.getCanvas();
        long Size = FragmentManager$FragmentIntentSenderContract.Size(Size.m294getWidthimpl(imageLoader$Builder.m649getSizeNHjbRc()) - (f3 + f), Size.m292getHeightimpl(imageLoader$Builder.m649getSizeNHjbRc()) - (f4 + f2));
        if (Size.m294getWidthimpl(Size) < 0.0f || Size.m292getHeightimpl(Size) < 0.0f) {
            throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
        }
        imageLoader$Builder.m650setSizeuvyYCjk(Size);
        canvas.translate(f, f2);
    }

    public void integerElement(long j, int i) {
        MatroskaExtractor matroskaExtractor = (MatroskaExtractor) this.block;
        matroskaExtractor.getClass();
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw ParserException.createForMalformedContainer(null, "ContentEncodingOrder " + j + " not supported");
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw ParserException.createForMalformedContainer(null, "ContentEncodingScope " + j + " not supported");
        }
        switch (i) {
            case 131:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.type = (int) j;
                return;
            case 136:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.flagDefault = j == 1;
                return;
            case 155:
                matroskaExtractor.blockDurationUs = matroskaExtractor.scaleTimecodeToUs(j);
                return;
            case 159:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.channelCount = (int) j;
                return;
            case 176:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.width = (int) j;
                return;
            case 179:
                matroskaExtractor.assertInCues(i);
                matroskaExtractor.cueTimesUs.add(matroskaExtractor.scaleTimecodeToUs(j));
                return;
            case 186:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.height = (int) j;
                return;
            case 215:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.number = (int) j;
                return;
            case 231:
                matroskaExtractor.clusterTimecodeUs = matroskaExtractor.scaleTimecodeToUs(j);
                return;
            case 238:
                matroskaExtractor.blockAdditionalId = (int) j;
                return;
            case 241:
                if (matroskaExtractor.seenClusterPositionForCurrentCuePoint) {
                    return;
                }
                matroskaExtractor.assertInCues(i);
                matroskaExtractor.cueClusterPositions.add(j);
                matroskaExtractor.seenClusterPositionForCurrentCuePoint = true;
                return;
            case 251:
                matroskaExtractor.blockHasReferenceBlock = true;
                return;
            case 16871:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.blockAddIdType = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw ParserException.createForMalformedContainer(null, "ContentCompAlgo " + j + " not supported");
            case 17029:
                if (j < 1 || j > 2) {
                    throw ParserException.createForMalformedContainer(null, "DocTypeReadVersion " + j + " not supported");
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer(null, "EBMLReadVersion " + j + " not supported");
            case 18401:
                if (j == 5) {
                    return;
                }
                throw ParserException.createForMalformedContainer(null, "ContentEncAlgo " + j + " not supported");
            case 18408:
                if (j == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer(null, "AESSettingsCipherMode " + j + " not supported");
            case 21420:
                matroskaExtractor.seekEntryPosition = j + matroskaExtractor.segmentContentPosition;
                return;
            case 21432:
                int i2 = (int) j;
                matroskaExtractor.assertInTrackEntry(i);
                if (i2 == 0) {
                    matroskaExtractor.currentTrack.stereoMode = 0;
                    return;
                }
                if (i2 == 1) {
                    matroskaExtractor.currentTrack.stereoMode = 2;
                    return;
                } else if (i2 == 3) {
                    matroskaExtractor.currentTrack.stereoMode = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    matroskaExtractor.currentTrack.stereoMode = 3;
                    return;
                }
            case 21680:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.displayWidth = (int) j;
                return;
            case 21682:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.displayUnit = (int) j;
                return;
            case 21690:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.displayHeight = (int) j;
                return;
            case 21930:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.flagForced = j == 1;
                return;
            case 21938:
                matroskaExtractor.assertInTrackEntry(i);
                MatroskaExtractor.Track track = matroskaExtractor.currentTrack;
                track.hasColorInfo = true;
                track.bitsPerChannel = (int) j;
                return;
            case 21998:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.maxBlockAdditionId = (int) j;
                return;
            case 22186:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.codecDelayNs = j;
                return;
            case 22203:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.seekPreRollNs = j;
                return;
            case 25188:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.audioBitDepth = (int) j;
                return;
            case 30114:
                matroskaExtractor.blockGroupDiscardPaddingNs = j;
                return;
            case 30321:
                matroskaExtractor.assertInTrackEntry(i);
                int i3 = (int) j;
                if (i3 == 0) {
                    matroskaExtractor.currentTrack.projectionType = 0;
                    return;
                }
                if (i3 == 1) {
                    matroskaExtractor.currentTrack.projectionType = 1;
                    return;
                } else if (i3 == 2) {
                    matroskaExtractor.currentTrack.projectionType = 2;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    matroskaExtractor.currentTrack.projectionType = 3;
                    return;
                }
            case 2352003:
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.defaultSampleDurationNs = (int) j;
                return;
            case 2807729:
                matroskaExtractor.timecodeScale = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        matroskaExtractor.assertInTrackEntry(i);
                        int i4 = (int) j;
                        if (i4 == 1) {
                            matroskaExtractor.currentTrack.colorRange = 2;
                            return;
                        } else {
                            if (i4 != 2) {
                                return;
                            }
                            matroskaExtractor.currentTrack.colorRange = 1;
                            return;
                        }
                    case 21946:
                        matroskaExtractor.assertInTrackEntry(i);
                        int isoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer((int) j);
                        if (isoTransferCharacteristicsToColorTransfer != -1) {
                            matroskaExtractor.currentTrack.colorTransfer = isoTransferCharacteristicsToColorTransfer;
                            return;
                        }
                        return;
                    case 21947:
                        matroskaExtractor.assertInTrackEntry(i);
                        matroskaExtractor.currentTrack.hasColorInfo = true;
                        int isoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace((int) j);
                        if (isoColorPrimariesToColorSpace != -1) {
                            matroskaExtractor.currentTrack.colorSpace = isoColorPrimariesToColorSpace;
                            return;
                        }
                        return;
                    case 21948:
                        matroskaExtractor.assertInTrackEntry(i);
                        matroskaExtractor.currentTrack.maxContentLuminance = (int) j;
                        return;
                    case 21949:
                        matroskaExtractor.assertInTrackEntry(i);
                        matroskaExtractor.currentTrack.maxFrameAverageLuminance = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // androidx.compose.ui.graphics.ColorProducer
    /* renamed from: invoke-0d7_KjU, reason: not valid java name */
    public long mo248invoke0d7_KjU() {
        return ((RippleNodeFactory) this.block).color;
    }

    @Override // androidx.compose.foundation.text.KeyMapping
    /* renamed from: map-ZmokQxo */
    public int mo135mapZmokQxo(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
            long Key = KeyEventType.Key(keyEvent.getKeyCode());
            if (Key.m399equalsimpl0(Key, MappedKeys.DirectionLeft)) {
                i = 35;
            } else if (Key.m399equalsimpl0(Key, MappedKeys.DirectionRight)) {
                i = 36;
            } else if (Key.m399equalsimpl0(Key, MappedKeys.DirectionUp)) {
                i = 38;
            } else if (Key.m399equalsimpl0(Key, MappedKeys.DirectionDown)) {
                i = 37;
            }
        } else if (keyEvent.isCtrlPressed()) {
            long Key2 = KeyEventType.Key(keyEvent.getKeyCode());
            if (Key.m399equalsimpl0(Key2, MappedKeys.DirectionLeft)) {
                i = 4;
            } else if (Key.m399equalsimpl0(Key2, MappedKeys.DirectionRight)) {
                i = 3;
            } else if (Key.m399equalsimpl0(Key2, MappedKeys.DirectionUp)) {
                i = 6;
            } else if (Key.m399equalsimpl0(Key2, MappedKeys.DirectionDown)) {
                i = 5;
            } else if (Key.m399equalsimpl0(Key2, MappedKeys.H)) {
                i = 20;
            } else if (Key.m399equalsimpl0(Key2, MappedKeys.Delete)) {
                i = 23;
            } else if (Key.m399equalsimpl0(Key2, MappedKeys.Backspace)) {
                i = 22;
            } else if (Key.m399equalsimpl0(Key2, MappedKeys.Backslash)) {
                i = 43;
            }
        } else if (keyEvent.isShiftPressed()) {
            long Key3 = KeyEventType.Key(keyEvent.getKeyCode());
            if (Key.m399equalsimpl0(Key3, MappedKeys.MoveHome)) {
                i = 41;
            } else if (Key.m399equalsimpl0(Key3, MappedKeys.MoveEnd)) {
                i = 42;
            }
        } else if (keyEvent.isAltPressed()) {
            long Key4 = KeyEventType.Key(keyEvent.getKeyCode());
            if (Key.m399equalsimpl0(Key4, MappedKeys.Backspace)) {
                i = 24;
            } else if (Key.m399equalsimpl0(Key4, MappedKeys.Delete)) {
                i = 25;
            }
        }
        return i == 0 ? ((KeyMappingKt$commonKeyMapping$1) this.block).mo135mapZmokQxo(keyEvent) : i;
    }

    public void onAudioSinkError(Exception exc) {
        Log.e("MediaCodecAudioRenderer", "Audio sink error", exc);
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = ((MediaCodecAudioRenderer) this.block).eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, exc, 6));
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(Object obj) {
        if (((LifecycleOwner) obj) != null) {
            DialogFragment dialogFragment = (DialogFragment) this.block;
            if (dialogFragment.mShowsDialog) {
                dialogFragment.getClass();
                throw new IllegalStateException("Fragment " + dialogFragment + " did not return a View from onCreateView() or this was called before onCreateView().");
            }
        }
    }

    @Override // androidx.media3.session.MediaSession$ControllerCb
    public void onChildrenChanged(int i, int i2, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, final String str) {
        final Bundle bundle;
        MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub = (MediaLibraryServiceLegacyStub) this.block;
        if (mediaLibraryService$LibraryParams == null || (bundle = mediaLibraryService$LibraryParams.extras) == null) {
            if (str == null) {
                mediaLibraryServiceLegacyStub.getClass();
                throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
            }
            final MediaBrowserServiceCompat.MediaBrowserServiceImplApi28 mediaBrowserServiceImplApi28 = mediaLibraryServiceLegacyStub.mImpl;
            mediaBrowserServiceImplApi28.getClass();
            final Bundle bundle2 = null;
            mediaBrowserServiceImplApi28.notifyChildrenChangedForFramework(str, null);
            ((MediaBrowserServiceCompat) mediaBrowserServiceImplApi28.mCallbackHandler).mHandler.post(new Runnable() { // from class: androidx.media3.session.legacy.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3
                @Override // java.lang.Runnable
                public final void run() {
                    MediaSessionCompat$Callback mediaSessionCompat$Callback = MediaSessionCompat$Callback.this;
                    Iterator it = ((ArrayMap.KeySet) ((MediaBrowserServiceCompat) mediaSessionCompat$Callback.mCallbackHandler).mConnections.keySet()).iterator();
                    while (it.hasNext()) {
                        MediaBrowserServiceCompat.ConnectionRecord connectionRecord = (MediaBrowserServiceCompat.ConnectionRecord) ((MediaBrowserServiceCompat) mediaSessionCompat$Callback.mCallbackHandler).mConnections.get((IBinder) it.next());
                        connectionRecord.getClass();
                        mediaSessionCompat$Callback.notifyChildrenChangedForCompatOnHandler(connectionRecord, str, bundle2);
                    }
                }
            });
            return;
        }
        int i3 = Util.SDK_INT;
        mediaLibraryServiceLegacyStub.getClass();
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        final MediaBrowserServiceCompat.MediaBrowserServiceImplApi28 mediaBrowserServiceImplApi282 = mediaLibraryServiceLegacyStub.mImpl;
        mediaBrowserServiceImplApi282.getClass();
        mediaBrowserServiceImplApi282.notifyChildrenChangedForFramework(str, bundle);
        ((MediaBrowserServiceCompat) mediaBrowserServiceImplApi282.mCallbackHandler).mHandler.post(new Runnable() { // from class: androidx.media3.session.legacy.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3
            @Override // java.lang.Runnable
            public final void run() {
                MediaSessionCompat$Callback mediaSessionCompat$Callback = MediaSessionCompat$Callback.this;
                Iterator it = ((ArrayMap.KeySet) ((MediaBrowserServiceCompat) mediaSessionCompat$Callback.mCallbackHandler).mConnections.keySet()).iterator();
                while (it.hasNext()) {
                    MediaBrowserServiceCompat.ConnectionRecord connectionRecord = (MediaBrowserServiceCompat.ConnectionRecord) ((MediaBrowserServiceCompat) mediaSessionCompat$Callback.mCallbackHandler).mConnections.get((IBinder) it.next());
                    connectionRecord.getClass();
                    mediaSessionCompat$Callback.notifyChildrenChangedForCompatOnHandler(connectionRecord, str, bundle);
                }
            }
        });
    }

    public void onConnect(String str, MediaSessionCompat$Token mediaSessionCompat$Token, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putInt("extra_service_version", 2);
        Bundle bundle2 = new Bundle();
        bundle2.putString("data_media_item_id", str);
        bundle2.putParcelable("data_media_session_token", MathKt.convert(mediaSessionCompat$Token, android.support.v4.media.session.MediaSessionCompat$Token.CREATOR));
        bundle2.putBundle("data_root_hints", bundle);
        sendRequest(1, bundle2);
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* renamed from: onDrag-3MmeM6k */
    public boolean mo170onDrag3MmeM6k(long j, SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0) {
        LegacyTextFieldState legacyTextFieldState;
        TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.block;
        if (!textFieldSelectionManager.getEnabled() || textFieldSelectionManager.getValue$foundation_release().annotatedString.text.length() == 0 || (legacyTextFieldState = textFieldSelectionManager.state) == null || legacyTextFieldState.getLayoutResult() == null) {
            return false;
        }
        updateMouseSelection(textFieldSelectionManager.getValue$foundation_release(), j, false, selectionAdjustment$Companion$$ExternalSyntheticLambda0);
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    public void onDragDone() {
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* renamed from: onStart-3MmeM6k */
    public boolean mo171onStart3MmeM6k(long j, SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0) {
        LegacyTextFieldState legacyTextFieldState;
        TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.block;
        if (!textFieldSelectionManager.getEnabled() || textFieldSelectionManager.getValue$foundation_release().annotatedString.text.length() == 0 || (legacyTextFieldState = textFieldSelectionManager.state) == null || legacyTextFieldState.getLayoutResult() == null) {
            return false;
        }
        FocusRequester focusRequester = textFieldSelectionManager.focusRequester;
        if (focusRequester != null) {
            focusRequester.focus$ui_release();
        }
        textFieldSelectionManager.dragBeginPosition = j;
        textFieldSelectionManager.previousRawDragOffset = -1;
        textFieldSelectionManager.enterSelectionMode$foundation_release(true);
        updateMouseSelection(textFieldSelectionManager.getValue$foundation_release(), textFieldSelectionManager.dragBeginPosition, true, selectionAdjustment$Companion$$ExternalSyntheticLambda0);
        return true;
    }

    public void removeDetachedPointerInputModifierNodes() {
        int i = 0;
        while (true) {
            MutableVector mutableVector = (MutableVector) this.block;
            if (i >= mutableVector.size) {
                return;
            }
            Node node = (Node) mutableVector.content[i];
            if (node.modifierNode.isAttached) {
                i++;
                node.removeDetachedPointerInputModifierNodes();
            } else {
                node.dispatchCancel();
                mutableVector.removeAt(i);
            }
        }
    }

    /* renamed from: rotate-Uv8p0NA, reason: not valid java name */
    public void m249rotateUv8p0NA(float f, long j) {
        Canvas canvas = ((ImageLoader$Builder) this.block).getCanvas();
        canvas.translate(Offset.m281getXimpl(j), Offset.m282getYimpl(j));
        canvas.rotate(f);
        canvas.translate(-Offset.m281getXimpl(j), -Offset.m282getYimpl(j));
    }

    /* renamed from: scale-0AR0LA0, reason: not valid java name */
    public void m250scale0AR0LA0(float f, float f2, long j) {
        Canvas canvas = ((ImageLoader$Builder) this.block).getCanvas();
        canvas.translate(Offset.m281getXimpl(j), Offset.m282getYimpl(j));
        canvas.scale(f, f2);
        canvas.translate(-Offset.m281getXimpl(j), -Offset.m282getYimpl(j));
    }

    public void sendRequest(int i, Bundle bundle) {
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.arg1 = 2;
        if (bundle != null) {
            obtain.setData(bundle);
        }
        ((Messenger) this.block).send(obtain);
    }

    public void sendResult(Object obj) {
        boolean z = obj instanceof List;
        ArrayList arrayList = null;
        MediaBrowserService.Result result = (MediaBrowserService.Result) this.block;
        if (!z) {
            if (!(obj instanceof Parcel)) {
                result.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) obj;
            parcel.setDataPosition(0);
            result.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
            return;
        }
        List<Parcel> list = (List) obj;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            for (Parcel parcel2 : list) {
                parcel2.setDataPosition(0);
                arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel2));
                parcel2.recycle();
            }
        }
        result.sendResult(arrayList);
    }

    public void startMasterElement(int i, long j, long j2) {
        MatroskaExtractor matroskaExtractor = (MatroskaExtractor) this.block;
        Log.checkStateNotNull(matroskaExtractor.extractorOutput);
        if (i == 160) {
            matroskaExtractor.blockHasReferenceBlock = false;
            matroskaExtractor.blockGroupDiscardPaddingNs = 0L;
            return;
        }
        if (i != 174) {
            if (i == 187) {
                matroskaExtractor.seenClusterPositionForCurrentCuePoint = false;
                return;
            }
            if (i == 19899) {
                matroskaExtractor.seekEntryId = -1;
                matroskaExtractor.seekEntryPosition = -1L;
                return;
            }
            if (i == 20533) {
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.hasContentEncryption = true;
                return;
            }
            if (i == 21968) {
                matroskaExtractor.assertInTrackEntry(i);
                matroskaExtractor.currentTrack.hasColorInfo = true;
                return;
            }
            if (i == 408125543) {
                long j3 = matroskaExtractor.segmentContentPosition;
                if (j3 != -1 && j3 != j) {
                    throw ParserException.createForMalformedContainer(null, "Multiple Segment elements not supported");
                }
                matroskaExtractor.segmentContentPosition = j;
                matroskaExtractor.segmentContentSize = j2;
                return;
            }
            if (i == 475249515) {
                matroskaExtractor.cueTimesUs = new LongArray();
                matroskaExtractor.cueClusterPositions = new LongArray();
                return;
            } else {
                if (i == 524531317 && !matroskaExtractor.sentSeekMap) {
                    if (matroskaExtractor.seekForCuesEnabled && matroskaExtractor.cuesContentPosition != -1) {
                        matroskaExtractor.seekForCues = true;
                        return;
                    } else {
                        matroskaExtractor.extractorOutput.seekMap(new SeekMap.Unseekable(matroskaExtractor.durationUs));
                        matroskaExtractor.sentSeekMap = true;
                        return;
                    }
                }
                return;
            }
        }
        MatroskaExtractor.Track track = new MatroskaExtractor.Track();
        track.width = -1;
        track.height = -1;
        track.bitsPerChannel = -1;
        track.displayWidth = -1;
        track.displayHeight = -1;
        track.displayUnit = 0;
        track.projectionType = -1;
        track.projectionPoseYaw = 0.0f;
        track.projectionPosePitch = 0.0f;
        track.projectionPoseRoll = 0.0f;
        track.projectionData = null;
        track.stereoMode = -1;
        track.hasColorInfo = false;
        track.colorSpace = -1;
        track.colorTransfer = -1;
        track.colorRange = -1;
        track.maxContentLuminance = 1000;
        track.maxFrameAverageLuminance = 200;
        track.primaryRChromaticityX = -1.0f;
        track.primaryRChromaticityY = -1.0f;
        track.primaryGChromaticityX = -1.0f;
        track.primaryGChromaticityY = -1.0f;
        track.primaryBChromaticityX = -1.0f;
        track.primaryBChromaticityY = -1.0f;
        track.whitePointChromaticityX = -1.0f;
        track.whitePointChromaticityY = -1.0f;
        track.maxMasteringLuminance = -1.0f;
        track.minMasteringLuminance = -1.0f;
        track.channelCount = 1;
        track.audioBitDepth = -1;
        track.sampleRate = 8000;
        track.codecDelayNs = 0L;
        track.seekPreRollNs = 0L;
        track.flagDefault = true;
        track.language = "eng";
        matroskaExtractor.currentTrack = track;
    }

    public void translate(float f, float f2) {
        ((ImageLoader$Builder) this.block).getCanvas().translate(f, f2);
    }

    public void updateMouseSelection(TextFieldValue textFieldValue, long j, boolean z, SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0) {
        ((TextFieldSelectionManager) this.block).setHandleState(TextRange.m521getCollapsedimpl(TextFieldSelectionManager.m182access$updateSelection8UEBfa8((TextFieldSelectionManager) this.block, textFieldValue, j, z, false, selectionAdjustment$Companion$$ExternalSyntheticLambda0, false)) ? HandleState.Cursor : HandleState.Selection);
    }

    public synchronized void zbd() {
        Storage storage = (Storage) this.block;
        ReentrantLock reentrantLock = storage.zac;
        reentrantLock.lock();
        try {
            storage.zad.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    public DrawResult(int i) {
        switch (i) {
            case 14:
                this.block = new MutableVector(new Node[16]);
                break;
            case 23:
                this.block = new CopyOnWriteArrayList();
                break;
            default:
                this.block = new SparseArray(10);
                break;
        }
    }

    public void encode(float f) {
        ((Parcel) this.block).writeFloat(f);
    }

    public DrawResult(Density density) {
        this.block = new FlingCalculator(SplineBasedFloatDecayAnimationSpec_androidKt.platformFlingScrollFriction, density);
    }
}
