package androidx.compose.ui.platform;

import android.net.Uri;
import android.os.Bundle;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Label;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.Player;
import androidx.media3.common.StreamKey;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.SystemClock;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import coil.network.HttpException;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final /* synthetic */ class ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 implements Easing, DoubleFunction, Function, ListenerSet.Event {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03de A[SYNTHETIC] */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object apply(Object obj) {
        AdPlaybackState adPlaybackState;
        AdPlaybackState.AdGroup[] adGroupArr;
        int i;
        MediaItem[] mediaItemArr;
        ArrayList arrayList;
        MediaItem mediaItem;
        RegularImmutableList build;
        int i2 = 0;
        int i3 = 1;
        switch (this.$r8$classId) {
            case OffsetKt.Start /* 9 */:
                Label label = (Label) obj;
                return label.language + ": " + label.value;
            case OffsetKt.Left /* 10 */:
                StreamKey streamKey = (StreamKey) obj;
                streamKey.getClass();
                Bundle bundle = new Bundle();
                int i4 = streamKey.periodIndex;
                if (i4 != 0) {
                    bundle.putInt(StreamKey.FIELD_PERIOD_INDEX, i4);
                }
                int i5 = streamKey.groupIndex;
                if (i5 != 0) {
                    bundle.putInt(StreamKey.FIELD_GROUP_INDEX, i5);
                }
                int i6 = streamKey.streamIndex;
                if (i6 != 0) {
                    bundle.putInt(StreamKey.FIELD_STREAM_INDEX, i6);
                }
                return bundle;
            case 11:
                MediaItem.SubtitleConfiguration subtitleConfiguration = (MediaItem.SubtitleConfiguration) obj;
                subtitleConfiguration.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable(MediaItem.SubtitleConfiguration.FIELD_URI, subtitleConfiguration.uri);
                String str = subtitleConfiguration.mimeType;
                if (str != null) {
                    bundle2.putString(MediaItem.SubtitleConfiguration.FIELD_MIME_TYPE, str);
                }
                String str2 = subtitleConfiguration.language;
                if (str2 != null) {
                    bundle2.putString(MediaItem.SubtitleConfiguration.FIELD_LANGUAGE, str2);
                }
                int i7 = subtitleConfiguration.selectionFlags;
                if (i7 != 0) {
                    bundle2.putInt(MediaItem.SubtitleConfiguration.FIELD_SELECTION_FLAGS, i7);
                }
                int i8 = subtitleConfiguration.roleFlags;
                if (i8 != 0) {
                    bundle2.putInt(MediaItem.SubtitleConfiguration.FIELD_ROLE_FLAGS, i8);
                }
                String str3 = subtitleConfiguration.label;
                if (str3 != null) {
                    bundle2.putString(MediaItem.SubtitleConfiguration.FIELD_LABEL, str3);
                }
                String str4 = subtitleConfiguration.id;
                if (str4 != null) {
                    bundle2.putString(MediaItem.SubtitleConfiguration.FIELD_ID, str4);
                }
                return bundle2;
            case 12:
                Bundle bundle3 = (Bundle) obj;
                Uri uri = (Uri) bundle3.getParcelable(MediaItem.SubtitleConfiguration.FIELD_URI);
                uri.getClass();
                String string = bundle3.getString(MediaItem.SubtitleConfiguration.FIELD_MIME_TYPE);
                String string2 = bundle3.getString(MediaItem.SubtitleConfiguration.FIELD_LANGUAGE);
                int i9 = bundle3.getInt(MediaItem.SubtitleConfiguration.FIELD_SELECTION_FLAGS, 0);
                int i10 = bundle3.getInt(MediaItem.SubtitleConfiguration.FIELD_ROLE_FLAGS, 0);
                String string3 = bundle3.getString(MediaItem.SubtitleConfiguration.FIELD_LABEL);
                String string4 = bundle3.getString(MediaItem.SubtitleConfiguration.FIELD_ID);
                MediaItem.SubtitleConfiguration.Builder builder = new MediaItem.SubtitleConfiguration.Builder();
                builder.uri = uri;
                builder.mimeType = MimeTypes.normalizeMimeType(string);
                builder.language = string2;
                builder.selectionFlags = i9;
                builder.roleFlags = i10;
                builder.label = string3;
                builder.id = string4;
                return new MediaItem.SubtitleConfiguration(builder);
            case 13:
                Bundle bundle4 = (Bundle) obj;
                Bundle bundle5 = bundle4.getBundle(Timeline.Window.FIELD_MEDIA_ITEM);
                MediaItem fromBundle = bundle5 != null ? MediaItem.fromBundle(bundle5) : MediaItem.EMPTY;
                long j = bundle4.getLong(Timeline.Window.FIELD_PRESENTATION_START_TIME_MS, -9223372036854775807L);
                long j2 = bundle4.getLong(Timeline.Window.FIELD_WINDOW_START_TIME_MS, -9223372036854775807L);
                long j3 = bundle4.getLong(Timeline.Window.FIELD_ELAPSED_REALTIME_EPOCH_OFFSET_MS, -9223372036854775807L);
                boolean z = bundle4.getBoolean(Timeline.Window.FIELD_IS_SEEKABLE, false);
                boolean z2 = bundle4.getBoolean(Timeline.Window.FIELD_IS_DYNAMIC, false);
                Bundle bundle6 = bundle4.getBundle(Timeline.Window.FIELD_LIVE_CONFIGURATION);
                MediaItem.LiveConfiguration fromBundle2 = bundle6 != null ? MediaItem.LiveConfiguration.fromBundle(bundle6) : null;
                boolean z3 = bundle4.getBoolean(Timeline.Window.FIELD_IS_PLACEHOLDER, false);
                long j4 = bundle4.getLong(Timeline.Window.FIELD_DEFAULT_POSITION_US, 0L);
                long j5 = bundle4.getLong(Timeline.Window.FIELD_DURATION_US, -9223372036854775807L);
                int i11 = bundle4.getInt(Timeline.Window.FIELD_FIRST_PERIOD_INDEX, 0);
                int i12 = bundle4.getInt(Timeline.Window.FIELD_LAST_PERIOD_INDEX, 0);
                long j6 = bundle4.getLong(Timeline.Window.FIELD_POSITION_IN_FIRST_PERIOD_US, 0L);
                Timeline.Window window = new Timeline.Window();
                window.set(Timeline.Window.FAKE_WINDOW_UID, fromBundle, j, j2, j3, z, z2, fromBundle2, j4, j5, i11, i12, j6);
                window.isPlaceholder = z3;
                return window;
            case 14:
                Bundle bundle7 = (Bundle) obj;
                int i13 = bundle7.getInt(Timeline.Period.FIELD_WINDOW_INDEX, 0);
                long j7 = bundle7.getLong(Timeline.Period.FIELD_DURATION_US, -9223372036854775807L);
                long j8 = bundle7.getLong(Timeline.Period.FIELD_POSITION_IN_WINDOW_US, 0L);
                boolean z4 = bundle7.getBoolean(Timeline.Period.FIELD_PLACEHOLDER, false);
                Bundle bundle8 = bundle7.getBundle(Timeline.Period.FIELD_AD_PLAYBACK_STATE);
                if (bundle8 != null) {
                    ArrayList parcelableArrayList = bundle8.getParcelableArrayList(AdPlaybackState.FIELD_AD_GROUPS);
                    if (parcelableArrayList == null) {
                        adGroupArr = new AdPlaybackState.AdGroup[0];
                    } else {
                        AdPlaybackState.AdGroup[] adGroupArr2 = new AdPlaybackState.AdGroup[parcelableArrayList.size()];
                        int i14 = 0;
                        while (i14 < parcelableArrayList.size()) {
                            Bundle bundle9 = (Bundle) parcelableArrayList.get(i14);
                            long j9 = bundle9.getLong(AdPlaybackState.AdGroup.FIELD_TIME_US);
                            int i15 = bundle9.getInt(AdPlaybackState.AdGroup.FIELD_COUNT);
                            int i16 = bundle9.getInt(AdPlaybackState.AdGroup.FIELD_ORIGINAL_COUNT);
                            ArrayList parcelableArrayList2 = bundle9.getParcelableArrayList(AdPlaybackState.AdGroup.FIELD_URIS);
                            ArrayList parcelableArrayList3 = bundle9.getParcelableArrayList(AdPlaybackState.AdGroup.FIELD_MEDIA_ITEMS);
                            int[] intArray = bundle9.getIntArray(AdPlaybackState.AdGroup.FIELD_STATES);
                            long[] longArray = bundle9.getLongArray(AdPlaybackState.AdGroup.FIELD_DURATIONS_US);
                            long j10 = bundle9.getLong(AdPlaybackState.AdGroup.FIELD_CONTENT_RESUME_OFFSET_US);
                            boolean z5 = bundle9.getBoolean(AdPlaybackState.AdGroup.FIELD_IS_SERVER_SIDE_INSERTED);
                            if (intArray == null) {
                                intArray = new int[i2];
                            }
                            int[] iArr = intArray;
                            if (parcelableArrayList3 != null) {
                                MediaItem[] mediaItemArr2 = new MediaItem[parcelableArrayList3.size()];
                                for (int i17 = i2; i17 < parcelableArrayList3.size(); i17 += i3) {
                                    Bundle bundle10 = (Bundle) parcelableArrayList3.get(i17);
                                    mediaItemArr2[i17] = bundle10 == null ? null : MediaItem.fromBundle(bundle10);
                                }
                                mediaItemArr = mediaItemArr2;
                            } else if (parcelableArrayList2 != null) {
                                MediaItem[] mediaItemArr3 = new MediaItem[parcelableArrayList2.size()];
                                int i18 = i2;
                                while (i18 < parcelableArrayList2.size()) {
                                    Uri uri2 = (Uri) parcelableArrayList2.get(i18);
                                    if (uri2 == null) {
                                        arrayList = parcelableArrayList2;
                                        mediaItem = null;
                                    } else {
                                        MediaItem mediaItem2 = MediaItem.EMPTY;
                                        MediaItem.ClippingConfiguration.Builder builder2 = new MediaItem.ClippingConfiguration.Builder();
                                        LayerMatrixCache layerMatrixCache = new LayerMatrixCache();
                                        List emptyList = Collections.emptyList();
                                        RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
                                        MediaItem.LiveConfiguration.Builder builder3 = new MediaItem.LiveConfiguration.Builder();
                                        MediaItem.RequestMetadata requestMetadata = MediaItem.RequestMetadata.EMPTY;
                                        arrayList = parcelableArrayList2;
                                        Log.checkState(((Uri) layerMatrixCache.androidMatrixCache) == null || ((UUID) layerMatrixCache.getMatrix) != null);
                                        mediaItem = new MediaItem("", new MediaItem.ClippingProperties(builder2), new MediaItem.LocalConfiguration(uri2, null, ((UUID) layerMatrixCache.getMatrix) != null ? new MediaItem.DrmConfiguration(layerMatrixCache) : null, null, emptyList, null, regularImmutableList, -9223372036854775807L), new MediaItem.LiveConfiguration(builder3), MediaMetadata.EMPTY, requestMetadata);
                                    }
                                    mediaItemArr3[i18] = mediaItem;
                                    i18++;
                                    i2 = 0;
                                    parcelableArrayList2 = arrayList;
                                }
                                mediaItemArr = mediaItemArr3;
                            } else {
                                i = i2;
                                mediaItemArr = new MediaItem[i];
                                if (longArray != null) {
                                    longArray = new long[i];
                                }
                                adGroupArr2[i14] = new AdPlaybackState.AdGroup(j9, i15, i16, iArr, mediaItemArr, longArray, j10, z5);
                                i14++;
                                i3 = 1;
                                i2 = 0;
                            }
                            i = i2;
                            if (longArray != null) {
                            }
                            adGroupArr2[i14] = new AdPlaybackState.AdGroup(j9, i15, i16, iArr, mediaItemArr, longArray, j10, z5);
                            i14++;
                            i3 = 1;
                            i2 = 0;
                        }
                        adGroupArr = adGroupArr2;
                    }
                    adPlaybackState = new AdPlaybackState(adGroupArr, bundle8.getLong(AdPlaybackState.FIELD_AD_RESUME_POSITION_US, 0L), bundle8.getLong(AdPlaybackState.FIELD_CONTENT_DURATION_US, -9223372036854775807L), bundle8.getInt(AdPlaybackState.FIELD_REMOVED_AD_GROUP_COUNT, 0));
                } else {
                    adPlaybackState = AdPlaybackState.NONE;
                }
                AdPlaybackState adPlaybackState2 = adPlaybackState;
                Timeline.Period period = new Timeline.Period();
                period.set(null, null, i13, j7, j8, adPlaybackState2, z4);
                return period;
            case OffsetKt.Horizontal /* 15 */:
                Bundle bundle11 = (Bundle) obj;
                Format format = Format.DEFAULT;
                Format.Builder builder4 = new Format.Builder();
                if (bundle11 != null) {
                    ClassLoader classLoader = Log.class.getClassLoader();
                    int i19 = Util.SDK_INT;
                    bundle11.setClassLoader(classLoader);
                }
                String string5 = bundle11.getString(Format.FIELD_ID);
                Format format2 = Format.DEFAULT;
                String str5 = format2.id;
                if (string5 == null) {
                    string5 = str5;
                }
                builder4.id = string5;
                String string6 = bundle11.getString(Format.FIELD_LABEL);
                if (string6 == null) {
                    string6 = format2.label;
                }
                builder4.label = string6;
                ArrayList parcelableArrayList4 = bundle11.getParcelableArrayList(Format.FIELD_LABELS);
                if (parcelableArrayList4 == null) {
                    build = RegularImmutableList.EMPTY;
                } else {
                    ImmutableList.Builder builder5 = ImmutableList.builder();
                    for (int i20 = 0; i20 < parcelableArrayList4.size(); i20++) {
                        Bundle bundle12 = (Bundle) parcelableArrayList4.get(i20);
                        bundle12.getClass();
                        String string7 = bundle12.getString(Label.FIELD_LANGUAGE_INDEX);
                        String string8 = bundle12.getString(Label.FIELD_VALUE_INDEX);
                        string8.getClass();
                        builder5.add(new Label(string7, string8));
                    }
                    build = builder5.build();
                }
                builder4.labels = ImmutableList.copyOf((Collection) build);
                String string9 = bundle11.getString(Format.FIELD_LANGUAGE);
                if (string9 == null) {
                    string9 = format2.language;
                }
                builder4.language = string9;
                builder4.selectionFlags = bundle11.getInt(Format.FIELD_SELECTION_FLAGS, format2.selectionFlags);
                builder4.roleFlags = bundle11.getInt(Format.FIELD_ROLE_FLAGS, format2.roleFlags);
                builder4.auxiliaryTrackType = bundle11.getInt(Format.FIELD_AUXILIARY_TRACK_TYPE, format2.auxiliaryTrackType);
                builder4.averageBitrate = bundle11.getInt(Format.FIELD_AVERAGE_BITRATE, format2.averageBitrate);
                builder4.peakBitrate = bundle11.getInt(Format.FIELD_PEAK_BITRATE, format2.peakBitrate);
                String string10 = bundle11.getString(Format.FIELD_CODECS);
                if (string10 == null) {
                    string10 = format2.codecs;
                }
                builder4.codecs = string10;
                Metadata metadata = (Metadata) bundle11.getParcelable(Format.FIELD_METADATA);
                if (metadata == null) {
                    metadata = format2.metadata;
                }
                builder4.metadata = metadata;
                String string11 = bundle11.getString(Format.FIELD_CONTAINER_MIME_TYPE);
                if (string11 == null) {
                    string11 = format2.containerMimeType;
                }
                builder4.containerMimeType = MimeTypes.normalizeMimeType(string11);
                String string12 = bundle11.getString(Format.FIELD_SAMPLE_MIME_TYPE);
                if (string12 == null) {
                    string12 = format2.sampleMimeType;
                }
                builder4.sampleMimeType = MimeTypes.normalizeMimeType(string12);
                builder4.maxInputSize = bundle11.getInt(Format.FIELD_MAX_INPUT_SIZE, format2.maxInputSize);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray = bundle11.getByteArray(Format.FIELD_INITIALIZATION_DATA + "_" + Integer.toString(i2, 36));
                    if (byteArray == null) {
                        builder4.initializationData = arrayList2;
                        builder4.drmInitData = (DrmInitData) bundle11.getParcelable(Format.FIELD_DRM_INIT_DATA);
                        builder4.subsampleOffsetUs = bundle11.getLong(Format.FIELD_SUBSAMPLE_OFFSET_US, format2.subsampleOffsetUs);
                        builder4.width = bundle11.getInt(Format.FIELD_WIDTH, format2.width);
                        builder4.height = bundle11.getInt(Format.FIELD_HEIGHT, format2.height);
                        builder4.frameRate = bundle11.getFloat(Format.FIELD_FRAME_RATE, format2.frameRate);
                        builder4.rotationDegrees = bundle11.getInt(Format.FIELD_ROTATION_DEGREES, format2.rotationDegrees);
                        builder4.pixelWidthHeightRatio = bundle11.getFloat(Format.FIELD_PIXEL_WIDTH_HEIGHT_RATIO, format2.pixelWidthHeightRatio);
                        builder4.projectionData = bundle11.getByteArray(Format.FIELD_PROJECTION_DATA);
                        builder4.stereoMode = bundle11.getInt(Format.FIELD_STEREO_MODE, format2.stereoMode);
                        Bundle bundle13 = bundle11.getBundle(Format.FIELD_COLOR_INFO);
                        if (bundle13 != null) {
                            builder4.colorInfo = new ColorInfo(bundle13.getInt(ColorInfo.FIELD_COLOR_SPACE, -1), bundle13.getInt(ColorInfo.FIELD_COLOR_RANGE, -1), bundle13.getInt(ColorInfo.FIELD_COLOR_TRANSFER, -1), bundle13.getInt(ColorInfo.FIELD_LUMA_BITDEPTH, -1), bundle13.getInt(ColorInfo.FIELD_CHROMA_BITDEPTH, -1), bundle13.getByteArray(ColorInfo.FIELD_HDR_STATIC_INFO));
                        }
                        builder4.channelCount = bundle11.getInt(Format.FIELD_CHANNEL_COUNT, format2.channelCount);
                        builder4.sampleRate = bundle11.getInt(Format.FIELD_SAMPLE_RATE, format2.sampleRate);
                        builder4.pcmEncoding = bundle11.getInt(Format.FIELD_PCM_ENCODING, format2.pcmEncoding);
                        builder4.encoderDelay = bundle11.getInt(Format.FIELD_ENCODER_DELAY, format2.encoderDelay);
                        builder4.encoderPadding = bundle11.getInt(Format.FIELD_ENCODER_PADDING, format2.encoderPadding);
                        builder4.accessibilityChannel = bundle11.getInt(Format.FIELD_ACCESSIBILITY_CHANNEL, format2.accessibilityChannel);
                        builder4.tileCountHorizontal = bundle11.getInt(Format.FIELD_TILE_COUNT_HORIZONTAL, format2.tileCountHorizontal);
                        builder4.tileCountVertical = bundle11.getInt(Format.FIELD_TILE_COUNT_VERTICAL, format2.tileCountVertical);
                        builder4.cryptoType = bundle11.getInt(Format.FIELD_CRYPTO_TYPE, format2.cryptoType);
                        return new Format(builder4);
                    }
                    arrayList2.add(byteArray);
                    i2++;
                }
            case 16:
                Tracks.Group group = (Tracks.Group) obj;
                group.getClass();
                Bundle bundle14 = new Bundle();
                bundle14.putBundle(Tracks.Group.FIELD_TRACK_GROUP, group.mediaTrackGroup.toBundle());
                bundle14.putIntArray(Tracks.Group.FIELD_TRACK_SUPPORT, group.trackSupport);
                bundle14.putBooleanArray(Tracks.Group.FIELD_TRACK_SELECTED, group.trackSelected);
                bundle14.putBoolean(Tracks.Group.FIELD_ADAPTIVE_SUPPORTED, group.adaptiveSupported);
                return bundle14;
            case 17:
                Bundle bundle15 = (Bundle) obj;
                Bundle bundle16 = bundle15.getBundle(Tracks.Group.FIELD_TRACK_GROUP);
                bundle16.getClass();
                TrackGroup fromBundle3 = TrackGroup.fromBundle(bundle16);
                int[] intArray2 = bundle15.getIntArray(Tracks.Group.FIELD_TRACK_SUPPORT);
                int i21 = fromBundle3.length;
                int[] iArr2 = new int[i21];
                if (intArray2 == null) {
                    intArray2 = iArr2;
                }
                boolean[] booleanArray = bundle15.getBooleanArray(Tracks.Group.FIELD_TRACK_SELECTED);
                boolean[] zArr = new boolean[i21];
                if (booleanArray == null) {
                    booleanArray = zArr;
                }
                return new Tracks.Group(fromBundle3, bundle15.getBoolean(Tracks.Group.FIELD_ADAPTIVE_SUPPORTED, false), intArray2, booleanArray);
            default:
                return new DefaultAnalyticsCollector((SystemClock) obj);
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.$r8$classId) {
            case 19:
                ((Player.Listener) obj).onPlayerError(new ExoPlaybackException(2, new HttpException("Player release timed out."), 1003));
                break;
            case 20:
                ((Player.Listener) obj).onRenderedFirstFrame();
                break;
            case 21:
                ((MediaMetricsListener) obj).getClass();
                break;
            case 22:
                ((MediaMetricsListener) obj).getClass();
                break;
            case 23:
                ((MediaMetricsListener) obj).getClass();
                break;
            case 24:
                ((MediaMetricsListener) obj).getClass();
                break;
            case 25:
                ((MediaMetricsListener) obj).getClass();
                break;
            case 26:
                ((MediaMetricsListener) obj).getClass();
                break;
            case 27:
                ((MediaMetricsListener) obj).getClass();
                break;
            case 28:
                ((MediaMetricsListener) obj).getClass();
                break;
            default:
                ((MediaMetricsListener) obj).getClass();
                break;
        }
    }

    @Override // androidx.compose.animation.core.Easing
    public float transform(float f) {
        float f2;
        float f3;
        switch (this.$r8$classId) {
            case 1:
                if (f < 0.36363637f) {
                    return 7.5625f * f * f;
                }
                if (f < 0.72727275f) {
                    float f4 = f - 0.54545456f;
                    f2 = 7.5625f * f4 * f4;
                    f3 = 0.75f;
                } else if (f < 0.90909094f) {
                    float f5 = f - 0.8181818f;
                    f2 = 7.5625f * f5 * f5;
                    f3 = 0.9375f;
                } else {
                    float f6 = f - 0.95454544f;
                    f2 = 7.5625f * f6 * f6;
                    f3 = 0.984375f;
                }
                return f2 + f3;
            default:
                return f;
        }
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double invoke(double d) {
        double d2;
        switch (this.$r8$classId) {
            case 3:
                double d3 = d < 0.0d ? -d : d;
                if (d3 >= 0.0031308049535603718d) {
                    d3 = Math.pow(d3, 0.4166666666666667d) - 0.05213270142180095d;
                    d2 = 0.9478672985781991d;
                } else {
                    d2 = 0.07739938080495357d;
                }
                return Math.copySign(d3 / d2, d);
            case 4:
                double d4 = d < 0.0d ? -d : d;
                return Math.copySign(d4 >= 0.04045d ? Math.pow((0.9478672985781991d * d4) + 0.05213270142180095d, 2.4d) : d4 * 0.07739938080495357d, d);
            default:
                return d;
        }
    }
}
