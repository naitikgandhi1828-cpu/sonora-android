package androidx.media3.exoplayer.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SimpleSubtitleDecoder$1;
import androidx.media3.extractor.text.SubtitleDecoder;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.SubtitleInputBuffer;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.cea.Cea608Decoder;
import androidx.media3.extractor.text.cea.Cea708Decoder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;
import okhttp3.Headers;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Path;

/* loaded from: classes.dex */
public final class TextRenderer extends BaseRenderer implements Handler.Callback {
    public final Path.Companion cueDecoder;
    public final DecoderInputBuffer cueDecoderInputBuffer;
    public CuesResolver cuesResolver;
    public int decoderReplacementState;
    public long finalStreamEndPositionUs;
    public final LoaderManagerImpl formatHolder;
    public boolean inputStreamEnded;
    public long lastRendererPositionUs;
    public SimpleSubtitleDecoder$1 nextSubtitle;
    public int nextSubtitleEventIndex;
    public SubtitleInputBuffer nextSubtitleInputBuffer;
    public final ExoPlayerImpl.ComponentListener output;
    public final Handler outputHandler;
    public boolean outputStreamEnded;
    public IOException streamError;
    public Format streamFormat;
    public SimpleSubtitleDecoder$1 subtitle;
    public SubtitleDecoder subtitleDecoder;
    public final ViewModelProvider subtitleDecoderFactory;
    public boolean waitingForKeyFrame;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextRenderer(ExoPlayerImpl.ComponentListener componentListener, Looper looper) {
        super(3);
        Handler handler;
        ViewModelProvider viewModelProvider = SubtitleDecoderFactory.DEFAULT;
        this.output = componentListener;
        if (looper == null) {
            handler = null;
        } else {
            int i = Util.SDK_INT;
            handler = new Handler(looper, this);
        }
        this.outputHandler = handler;
        this.subtitleDecoderFactory = viewModelProvider;
        this.cueDecoder = new Path.Companion(8);
        this.cueDecoderInputBuffer = new DecoderInputBuffer(1);
        this.formatHolder = new LoaderManagerImpl(27, false);
        this.finalStreamEndPositionUs = -9223372036854775807L;
        this.lastRendererPositionUs = -9223372036854775807L;
    }

    public final void assertLegacyDecodingEnabledIfRequired() {
        Log.checkState("Legacy decoding is disabled, can't handle " + this.streamFormat.sampleMimeType + " samples (expected application/x-media3-cues).", Objects.equals(this.streamFormat.sampleMimeType, "application/cea-608") || Objects.equals(this.streamFormat.sampleMimeType, "application/x-mp4-cea-608") || Objects.equals(this.streamFormat.sampleMimeType, "application/cea-708"));
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final String getName() {
        return "TextRenderer";
    }

    public final long getNextEventTime() {
        if (this.nextSubtitleEventIndex == -1) {
            return Long.MAX_VALUE;
        }
        this.subtitle.getClass();
        if (this.nextSubtitleEventIndex >= this.subtitle.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.subtitle.getEventTime(this.nextSubtitleEventIndex);
    }

    public final long getPresentationTimeUs$1(long j) {
        Log.checkState(j != -9223372036854775807L);
        return j - this.streamOffsetUs;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        invokeUpdateOutputInternal((CueGroup) message.obj);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (r3.equals("application/cea-608") == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void initSubtitleDecoder() {
        SubtitleDecoder delegatingSubtitleDecoder;
        char c = 1;
        this.waitingForKeyFrame = true;
        Format format = this.streamFormat;
        format.getClass();
        ViewModelProvider viewModelProvider = this.subtitleDecoderFactory;
        viewModelProvider.getClass();
        String str = format.sampleMimeType;
        if (str != null) {
            int i = format.accessibilityChannel;
            switch (str.hashCode()) {
                case 930165504:
                    if (str.equals("application/x-mp4-cea-608")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1566015601:
                    break;
                case 1566016562:
                    if (str.equals("application/cea-708")) {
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
                    delegatingSubtitleDecoder = new Cea608Decoder(str, i);
                    break;
                case 2:
                    delegatingSubtitleDecoder = new Cea708Decoder(i, format.initializationData);
                    break;
            }
            this.subtitleDecoder = delegatingSubtitleDecoder;
            delegatingSubtitleDecoder.setOutputStartTimeUs(this.lastResetPositionUs);
        }
        Path.Companion companion = (Path.Companion) viewModelProvider.impl;
        if (!companion.supportsFormat(format)) {
            throw new IllegalArgumentException(ErrorCode$EnumUnboxingLocalUtility.m("Attempted to create decoder for unsupported MIME type: ", str));
        }
        SubtitleParser create = companion.create(format);
        create.getClass().getSimpleName().concat("Decoder");
        delegatingSubtitleDecoder = new DelegatingSubtitleDecoder(create);
        this.subtitleDecoder = delegatingSubtitleDecoder;
        delegatingSubtitleDecoder.setOutputStartTimeUs(this.lastResetPositionUs);
    }

    public final void invokeUpdateOutputInternal(CueGroup cueGroup) {
        ImmutableList immutableList = cueGroup.cues;
        ExoPlayerImpl.ComponentListener componentListener = this.output;
        ExoPlayerImpl.this.listeners.sendEvent(27, new Snapshot$Companion$$ExternalSyntheticLambda0(5, immutableList));
        ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
        exoPlayerImpl.currentCueGroup = cueGroup;
        exoPlayerImpl.listeners.sendEvent(27, new Snapshot$Companion$$ExternalSyntheticLambda0(2, cueGroup));
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final boolean isEnded() {
        return this.outputStreamEnded;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final boolean isReady() {
        if (this.streamFormat == null) {
            return true;
        }
        if (this.streamError == null) {
            try {
                SampleStream sampleStream = this.stream;
                sampleStream.getClass();
                sampleStream.maybeThrowError();
            } catch (IOException e) {
                this.streamError = e;
            }
        }
        if (this.streamError != null) {
            Format format = this.streamFormat;
            format.getClass();
            if (Objects.equals(format.sampleMimeType, "application/x-media3-cues")) {
                CuesResolver cuesResolver = this.cuesResolver;
                cuesResolver.getClass();
                return cuesResolver.getNextCueChangeTimeUs(this.lastRendererPositionUs) != Long.MIN_VALUE;
            }
            if (!this.outputStreamEnded) {
                if (this.inputStreamEnded) {
                    SimpleSubtitleDecoder$1 simpleSubtitleDecoder$1 = this.subtitle;
                    long j = this.lastRendererPositionUs;
                    if (simpleSubtitleDecoder$1 == null || simpleSubtitleDecoder$1.getEventTime(simpleSubtitleDecoder$1.getEventTimeCount() - 1) <= j) {
                        SimpleSubtitleDecoder$1 simpleSubtitleDecoder$12 = this.nextSubtitle;
                        long j2 = this.lastRendererPositionUs;
                        if ((simpleSubtitleDecoder$12 == null || simpleSubtitleDecoder$12.getEventTime(simpleSubtitleDecoder$12.getEventTimeCount() - 1) <= j2) && this.nextSubtitleInputBuffer != null) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onDisabled() {
        this.streamFormat = null;
        this.finalStreamEndPositionUs = -9223372036854775807L;
        CueGroup cueGroup = new CueGroup(getPresentationTimeUs$1(this.lastRendererPositionUs), RegularImmutableList.EMPTY);
        Handler handler = this.outputHandler;
        if (handler != null) {
            handler.obtainMessage(1, cueGroup).sendToTarget();
        } else {
            invokeUpdateOutputInternal(cueGroup);
        }
        this.lastRendererPositionUs = -9223372036854775807L;
        if (this.subtitleDecoder != null) {
            releaseSubtitleBuffers();
            SubtitleDecoder subtitleDecoder = this.subtitleDecoder;
            subtitleDecoder.getClass();
            subtitleDecoder.release();
            this.subtitleDecoder = null;
            this.decoderReplacementState = 0;
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onPositionReset(long j, boolean z) {
        this.lastRendererPositionUs = j;
        CuesResolver cuesResolver = this.cuesResolver;
        if (cuesResolver != null) {
            cuesResolver.clear();
        }
        CueGroup cueGroup = new CueGroup(getPresentationTimeUs$1(this.lastRendererPositionUs), RegularImmutableList.EMPTY);
        Handler handler = this.outputHandler;
        if (handler != null) {
            handler.obtainMessage(1, cueGroup).sendToTarget();
        } else {
            invokeUpdateOutputInternal(cueGroup);
        }
        this.inputStreamEnded = false;
        this.outputStreamEnded = false;
        this.finalStreamEndPositionUs = -9223372036854775807L;
        Format format = this.streamFormat;
        if (format == null || Objects.equals(format.sampleMimeType, "application/x-media3-cues")) {
            return;
        }
        if (this.decoderReplacementState == 0) {
            releaseSubtitleBuffers();
            SubtitleDecoder subtitleDecoder = this.subtitleDecoder;
            subtitleDecoder.getClass();
            subtitleDecoder.flush();
            subtitleDecoder.setOutputStartTimeUs(this.lastResetPositionUs);
            return;
        }
        releaseSubtitleBuffers();
        SubtitleDecoder subtitleDecoder2 = this.subtitleDecoder;
        subtitleDecoder2.getClass();
        subtitleDecoder2.release();
        this.subtitleDecoder = null;
        this.decoderReplacementState = 0;
        initSubtitleDecoder();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onStreamChanged(Format[] formatArr, long j, long j2, MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
        Format format = formatArr[0];
        this.streamFormat = format;
        if (Objects.equals(format.sampleMimeType, "application/x-media3-cues")) {
            this.cuesResolver = this.streamFormat.cueReplacementBehavior == 1 ? new MergingCuesResolver() : new Headers.Builder(2);
            return;
        }
        assertLegacyDecodingEnabledIfRequired();
        if (this.subtitleDecoder != null) {
            this.decoderReplacementState = 1;
        } else {
            initSubtitleDecoder();
        }
    }

    public final void releaseSubtitleBuffers() {
        this.nextSubtitleInputBuffer = null;
        this.nextSubtitleEventIndex = -1;
        SimpleSubtitleDecoder$1 simpleSubtitleDecoder$1 = this.subtitle;
        if (simpleSubtitleDecoder$1 != null) {
            simpleSubtitleDecoder$1.release();
            this.subtitle = null;
        }
        SimpleSubtitleDecoder$1 simpleSubtitleDecoder$12 = this.nextSubtitle;
        if (simpleSubtitleDecoder$12 != null) {
            simpleSubtitleDecoder$12.release();
            this.nextSubtitle = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x023a A[EXC_TOP_SPLITTER, LOOP:2: B:100:0x023a->B:122:0x02a8, LOOP_START, PHI: r15
      0x023a: PHI (r15v2 androidx.loader.app.LoaderManagerImpl) = (r15v1 androidx.loader.app.LoaderManagerImpl), (r15v3 androidx.loader.app.LoaderManagerImpl) binds: [B:99:0x0236, B:122:0x02a8] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e7  */
    @Override // androidx.media3.exoplayer.BaseRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void render(long j, long j2) {
        boolean z;
        LoaderManagerImpl loaderManagerImpl;
        boolean z2;
        long j3;
        if (this.streamIsFinal) {
            long j4 = this.finalStreamEndPositionUs;
            if (j4 != -9223372036854775807L && j >= j4) {
                releaseSubtitleBuffers();
                this.outputStreamEnded = true;
            }
        }
        if (this.outputStreamEnded) {
            return;
        }
        Format format = this.streamFormat;
        format.getClass();
        boolean equals = Objects.equals(format.sampleMimeType, "application/x-media3-cues");
        Handler handler = this.outputHandler;
        boolean z3 = false;
        z3 = false;
        z3 = false;
        LoaderManagerImpl loaderManagerImpl2 = this.formatHolder;
        if (equals) {
            this.cuesResolver.getClass();
            if (!this.inputStreamEnded) {
                DecoderInputBuffer decoderInputBuffer = this.cueDecoderInputBuffer;
                if (readSource(loaderManagerImpl2, decoderInputBuffer, 0) == -4) {
                    if (decoderInputBuffer.getFlag(4)) {
                        this.inputStreamEnded = true;
                    } else {
                        decoderInputBuffer.flip();
                        ByteBuffer byteBuffer = decoderInputBuffer.data;
                        byteBuffer.getClass();
                        long j5 = decoderInputBuffer.timeUs;
                        byte[] array = byteBuffer.array();
                        int arrayOffset = byteBuffer.arrayOffset();
                        int limit = byteBuffer.limit();
                        this.cueDecoder.getClass();
                        Parcel obtain = Parcel.obtain();
                        obtain.unmarshall(array, arrayOffset, limit);
                        obtain.setDataPosition(0);
                        Bundle readBundle = obtain.readBundle(Bundle.class.getClassLoader());
                        obtain.recycle();
                        ArrayList parcelableArrayList = readBundle.getParcelableArrayList("c");
                        parcelableArrayList.getClass();
                        ImmutableList.Builder builder = ImmutableList.builder();
                        for (int i = 0; i < parcelableArrayList.size(); i++) {
                            Bundle bundle = (Bundle) parcelableArrayList.get(i);
                            bundle.getClass();
                            builder.add(Cue.fromBundle(bundle));
                        }
                        CuesWithTiming cuesWithTiming = new CuesWithTiming(builder.build(), j5, readBundle.getLong("d"));
                        decoderInputBuffer.clear();
                        z3 = this.cuesResolver.addCues(cuesWithTiming, j);
                    }
                }
            }
            long nextCueChangeTimeUs = this.cuesResolver.getNextCueChangeTimeUs(this.lastRendererPositionUs);
            if (nextCueChangeTimeUs == Long.MIN_VALUE && this.inputStreamEnded && !z3) {
                this.outputStreamEnded = true;
            }
            if (nextCueChangeTimeUs != Long.MIN_VALUE && nextCueChangeTimeUs <= j) {
                z3 = true;
            }
            if (z3) {
                ImmutableList cuesAtTimeUs = this.cuesResolver.getCuesAtTimeUs(j);
                long previousCueChangeTimeUs = this.cuesResolver.getPreviousCueChangeTimeUs(j);
                CueGroup cueGroup = new CueGroup(getPresentationTimeUs$1(previousCueChangeTimeUs), cuesAtTimeUs);
                if (handler != null) {
                    handler.obtainMessage(1, cueGroup).sendToTarget();
                } else {
                    invokeUpdateOutputInternal(cueGroup);
                }
                this.cuesResolver.discardCuesBeforeTimeUs(previousCueChangeTimeUs);
            }
            this.lastRendererPositionUs = j;
            return;
        }
        assertLegacyDecodingEnabledIfRequired();
        this.lastRendererPositionUs = j;
        if (this.nextSubtitle == null) {
            SubtitleDecoder subtitleDecoder = this.subtitleDecoder;
            subtitleDecoder.getClass();
            subtitleDecoder.setPositionUs(j);
            try {
                SubtitleDecoder subtitleDecoder2 = this.subtitleDecoder;
                subtitleDecoder2.getClass();
                this.nextSubtitle = (SimpleSubtitleDecoder$1) subtitleDecoder2.dequeueOutputBuffer();
            } catch (SubtitleDecoderException e) {
                Log.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.streamFormat, e);
                CueGroup cueGroup2 = new CueGroup(getPresentationTimeUs$1(this.lastRendererPositionUs), RegularImmutableList.EMPTY);
                if (handler != null) {
                    handler.obtainMessage(1, cueGroup2).sendToTarget();
                } else {
                    invokeUpdateOutputInternal(cueGroup2);
                }
                releaseSubtitleBuffers();
                SubtitleDecoder subtitleDecoder3 = this.subtitleDecoder;
                subtitleDecoder3.getClass();
                subtitleDecoder3.release();
                this.subtitleDecoder = null;
                this.decoderReplacementState = 0;
                initSubtitleDecoder();
                return;
            }
        }
        if (this.state != 2) {
            return;
        }
        if (this.subtitle != null) {
            long nextEventTime = getNextEventTime();
            z = false;
            while (nextEventTime <= j) {
                this.nextSubtitleEventIndex++;
                nextEventTime = getNextEventTime();
                z = true;
            }
        } else {
            z = false;
        }
        SimpleSubtitleDecoder$1 simpleSubtitleDecoder$1 = this.nextSubtitle;
        if (simpleSubtitleDecoder$1 != null) {
            if (!simpleSubtitleDecoder$1.getFlag(4)) {
                loaderManagerImpl = loaderManagerImpl2;
                z2 = z;
                if (simpleSubtitleDecoder$1.timeUs <= j) {
                    SimpleSubtitleDecoder$1 simpleSubtitleDecoder$12 = this.subtitle;
                    if (simpleSubtitleDecoder$12 != null) {
                        simpleSubtitleDecoder$12.release();
                    }
                    this.nextSubtitleEventIndex = simpleSubtitleDecoder$1.getNextEventTimeIndex(j);
                    this.subtitle = simpleSubtitleDecoder$1;
                    this.nextSubtitle = null;
                    z2 = true;
                }
                if (z2) {
                    this.subtitle.getClass();
                    int nextEventTimeIndex = this.subtitle.getNextEventTimeIndex(j);
                    if (nextEventTimeIndex == 0 || this.subtitle.getEventTimeCount() == 0) {
                        j3 = this.subtitle.timeUs;
                    } else if (nextEventTimeIndex == -1) {
                        SimpleSubtitleDecoder$1 simpleSubtitleDecoder$13 = this.subtitle;
                        j3 = simpleSubtitleDecoder$13.getEventTime(simpleSubtitleDecoder$13.getEventTimeCount() - 1);
                    } else {
                        j3 = this.subtitle.getEventTime(nextEventTimeIndex - 1);
                    }
                    CueGroup cueGroup3 = new CueGroup(getPresentationTimeUs$1(j3), this.subtitle.getCues(j));
                    if (handler != null) {
                        handler.obtainMessage(1, cueGroup3).sendToTarget();
                    } else {
                        invokeUpdateOutputInternal(cueGroup3);
                    }
                }
                if (this.decoderReplacementState != 2) {
                    return;
                }
                while (!this.inputStreamEnded) {
                    try {
                        SubtitleInputBuffer subtitleInputBuffer = this.nextSubtitleInputBuffer;
                        if (subtitleInputBuffer == null) {
                            SubtitleDecoder subtitleDecoder4 = this.subtitleDecoder;
                            subtitleDecoder4.getClass();
                            subtitleInputBuffer = (SubtitleInputBuffer) subtitleDecoder4.dequeueInputBuffer();
                            if (subtitleInputBuffer == null) {
                                return;
                            } else {
                                this.nextSubtitleInputBuffer = subtitleInputBuffer;
                            }
                        }
                        if (this.decoderReplacementState == 1) {
                            subtitleInputBuffer.flags = 4;
                            SubtitleDecoder subtitleDecoder5 = this.subtitleDecoder;
                            subtitleDecoder5.getClass();
                            subtitleDecoder5.queueInputBuffer(subtitleInputBuffer);
                            this.nextSubtitleInputBuffer = null;
                            this.decoderReplacementState = 2;
                            return;
                        }
                        LoaderManagerImpl loaderManagerImpl3 = loaderManagerImpl;
                        int readSource = readSource(loaderManagerImpl3, subtitleInputBuffer, 0);
                        if (readSource == -4) {
                            if (subtitleInputBuffer.getFlag(4)) {
                                this.inputStreamEnded = true;
                                this.waitingForKeyFrame = false;
                            } else {
                                Format format2 = (Format) loaderManagerImpl3.mLoaderViewModel;
                                if (format2 == null) {
                                    return;
                                }
                                subtitleInputBuffer.subsampleOffsetUs = format2.subsampleOffsetUs;
                                subtitleInputBuffer.flip();
                                this.waitingForKeyFrame &= !subtitleInputBuffer.getFlag(1);
                            }
                            if (!this.waitingForKeyFrame) {
                                SubtitleDecoder subtitleDecoder6 = this.subtitleDecoder;
                                subtitleDecoder6.getClass();
                                subtitleDecoder6.queueInputBuffer(subtitleInputBuffer);
                                this.nextSubtitleInputBuffer = null;
                            }
                        } else if (readSource == -3) {
                            return;
                        }
                        loaderManagerImpl = loaderManagerImpl3;
                    } catch (SubtitleDecoderException e2) {
                        Log.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.streamFormat, e2);
                        CueGroup cueGroup4 = new CueGroup(getPresentationTimeUs$1(this.lastRendererPositionUs), RegularImmutableList.EMPTY);
                        if (handler != null) {
                            handler.obtainMessage(1, cueGroup4).sendToTarget();
                        } else {
                            invokeUpdateOutputInternal(cueGroup4);
                        }
                        releaseSubtitleBuffers();
                        SubtitleDecoder subtitleDecoder7 = this.subtitleDecoder;
                        subtitleDecoder7.getClass();
                        subtitleDecoder7.release();
                        this.subtitleDecoder = null;
                        this.decoderReplacementState = 0;
                        initSubtitleDecoder();
                        return;
                    }
                }
                return;
            }
            if (!z && getNextEventTime() == Long.MAX_VALUE) {
                if (this.decoderReplacementState == 2) {
                    releaseSubtitleBuffers();
                    SubtitleDecoder subtitleDecoder8 = this.subtitleDecoder;
                    subtitleDecoder8.getClass();
                    subtitleDecoder8.release();
                    this.subtitleDecoder = null;
                    this.decoderReplacementState = 0;
                    initSubtitleDecoder();
                } else {
                    releaseSubtitleBuffers();
                    this.outputStreamEnded = true;
                }
            }
        }
        loaderManagerImpl = loaderManagerImpl2;
        z2 = z;
        if (z2) {
        }
        if (this.decoderReplacementState != 2) {
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final int supportsFormat(Format format) {
        if (!Objects.equals(format.sampleMimeType, "application/x-media3-cues")) {
            ViewModelProvider viewModelProvider = this.subtitleDecoderFactory;
            viewModelProvider.getClass();
            if (!((Path.Companion) viewModelProvider.impl).supportsFormat(format)) {
                String str = format.sampleMimeType;
                if (!Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                    return MimeTypes.isText(str) ? BaseRenderer.create(1, 0, 0, 0) : BaseRenderer.create(0, 0, 0, 0);
                }
            }
        }
        return BaseRenderer.create(format.cryptoType == 0 ? 4 : 2, 0, 0, 0);
    }
}
