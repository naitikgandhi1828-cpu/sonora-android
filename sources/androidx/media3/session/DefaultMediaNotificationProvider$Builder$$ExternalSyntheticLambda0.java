package androidx.media3.session;

import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.Player;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.amr.AmrExtractor;
import androidx.media3.extractor.flac.FlacExtractor;
import androidx.media3.extractor.flv.FlvExtractor;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.mp4.Track;
import androidx.media3.extractor.ogg.OggExtractor;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.ts.Ac3Extractor;
import androidx.media3.extractor.ts.Ac4Extractor;
import androidx.media3.extractor.ts.AdtsExtractor;
import androidx.media3.extractor.ts.PsExtractor;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.extractor.wav.WavExtractor;
import androidx.media3.session.MediaControllerStub;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import okio.Path;

/* loaded from: classes.dex */
public final /* synthetic */ class DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 implements Function, Consumer, ExtractorsFactory, ListenerSet.Event, MediaControllerStub.ControllerTask, MediaSessionImpl$RemoteControllerTask {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // com.google.common.base.Function
    public Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 1:
                TrackGroupArray trackGroupArray = (TrackGroupArray) obj;
                trackGroupArray.getClass();
                Bundle bundle = new Bundle();
                RegularImmutableList regularImmutableList = trackGroupArray.trackGroups;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(regularImmutableList.size);
                ImmutableList.Itr listIterator = regularImmutableList.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((TrackGroup) listIterator.next()).toBundle());
                }
                bundle.putParcelableArrayList(TrackGroupArray.FIELD_TRACK_GROUPS, arrayList);
                return bundle;
            case OffsetKt.Left /* 10 */:
                return (Track) obj;
            default:
                long j = ((CuesWithTiming) obj).startTimeUs;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
        }
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public Extractor[] createExtractors() {
        Path.Companion companion = SubtitleParser.Factory.UNSUPPORTED;
        switch (this.$r8$classId) {
            case OffsetKt.Right /* 5 */:
                return new Extractor[]{new AmrExtractor(0)};
            case OffsetKt.End /* 6 */:
                return new Extractor[]{new FlacExtractor()};
            case 7:
                return new Extractor[]{new FlvExtractor()};
            case 8:
            case OffsetKt.Start /* 9 */:
            case OffsetKt.Left /* 10 */:
            case 13:
            default:
                return new Extractor[]{new WavExtractor()};
            case 11:
                return new Extractor[]{new Mp4Extractor(companion, 16)};
            case 12:
                return new Extractor[]{new OggExtractor()};
            case 14:
                return new Extractor[]{new Ac3Extractor()};
            case OffsetKt.Horizontal /* 15 */:
                return new Extractor[]{new Ac4Extractor()};
            case 16:
                return new Extractor[]{new AdtsExtractor(0)};
            case 17:
                return new Extractor[]{new PsExtractor()};
            case 18:
                TimestampAdjuster timestampAdjuster = new TimestampAdjuster(0L);
                ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
                return new Extractor[]{new TsExtractor(1, companion, timestampAdjuster, new ViewModelProvider(RegularImmutableList.EMPTY))};
        }
    }

    public Constructor getConstructor() {
        switch (this.$r8$classId) {
            case 3:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(Extractor.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(Extractor.class).getConstructor(null);
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onPlaybackStateChanged(1);
    }

    @Override // androidx.media3.session.MediaSessionImpl$RemoteControllerTask
    public void run(MediaSession$ControllerCb mediaSession$ControllerCb, int i) {
        switch (this.$r8$classId) {
            case 27:
                mediaSession$ControllerCb.getClass();
                break;
            case 28:
                mediaSession$ControllerCb.getClass();
                break;
            default:
                mediaSession$ControllerCb.onRenderedFirstFrame(i);
                break;
        }
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public void run(MediaControllerImplBase mediaControllerImplBase) {
        switch (this.$r8$classId) {
            case 21:
                if (mediaControllerImplBase.isConnected()) {
                    MediaController mediaController = mediaControllerImplBase.instance;
                    mediaController.getClass();
                    Log.checkState(Looper.myLooper() == mediaController.applicationHandler.getLooper());
                    mediaController.listener.getClass();
                    return;
                }
                return;
            case 22:
                mediaControllerImplBase.listeners.sendEvent(26, new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0(20));
                return;
            case 23:
                MediaController mediaController2 = mediaControllerImplBase.instance;
                Objects.requireNonNull(mediaController2);
                mediaController2.runOnApplicationLooper(new ComponentDialog$$ExternalSyntheticLambda1(16, mediaController2));
                return;
            case 24:
                throw new ClassCastException();
            case 25:
                if (mediaControllerImplBase.isConnected()) {
                    MediaController mediaController3 = mediaControllerImplBase.instance;
                    mediaController3.getClass();
                    Log.checkState(Looper.myLooper() == mediaController3.applicationHandler.getLooper());
                    mediaController3.listener.getClass();
                    return;
                }
                return;
            default:
                if (mediaControllerImplBase.isConnected()) {
                    MediaController mediaController4 = mediaControllerImplBase.instance;
                    mediaController4.getClass();
                    Log.checkState(Looper.myLooper() == mediaController4.applicationHandler.getLooper());
                    mediaController4.listener.getClass();
                    return;
                }
                return;
        }
    }
}
