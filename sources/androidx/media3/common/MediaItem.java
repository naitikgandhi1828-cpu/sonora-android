package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import androidx.compose.ui.platform.LayerMatrixCache;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.media3.common.Player;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import coil.ImageLoader$Builder;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableList;
import com.google.common.collect.RegularImmutableMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* loaded from: classes.dex */
public final class MediaItem {
    public static final MediaItem EMPTY;
    public static final String FIELD_CLIPPING_PROPERTIES;
    public static final String FIELD_LIVE_CONFIGURATION;
    public static final String FIELD_LOCAL_CONFIGURATION;
    public static final String FIELD_MEDIA_ID;
    public static final String FIELD_MEDIA_METADATA;
    public static final String FIELD_REQUEST_METADATA;
    public final ClippingProperties clippingConfiguration;
    public final LiveConfiguration liveConfiguration;
    public final LocalConfiguration localConfiguration;
    public final String mediaId;
    public final MediaMetadata mediaMetadata;
    public final RequestMetadata requestMetadata;

    public final class AdsConfiguration {
        public static final String FIELD_AD_TAG_URI;
        public final Uri adTagUri;

        static {
            int i = Util.SDK_INT;
            FIELD_AD_TAG_URI = Integer.toString(0, 36);
        }

        public AdsConfiguration(Player.Commands.Builder builder) {
            this.adTagUri = (Uri) builder.flagsBuilder;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof AdsConfiguration) && this.adTagUri.equals(((AdsConfiguration) obj).adTagUri)) {
                int i = Util.SDK_INT;
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.adTagUri.hashCode() * 31;
        }
    }

    public class ClippingConfiguration {
        public final long endPositionMs;
        public final long endPositionUs;
        public final boolean relativeToDefaultPosition;
        public final boolean relativeToLiveWindow;
        public final long startPositionMs;
        public final long startPositionUs;
        public final boolean startsAtKeyFrame;
        public static final ClippingConfiguration UNSET = new ClippingConfiguration(new Builder());
        public static final String FIELD_START_POSITION_MS = Integer.toString(0, 36);
        public static final String FIELD_END_POSITION_MS = Integer.toString(1, 36);
        public static final String FIELD_RELATIVE_TO_LIVE_WINDOW = Integer.toString(2, 36);
        public static final String FIELD_RELATIVE_TO_DEFAULT_POSITION = Integer.toString(3, 36);
        public static final String FIELD_STARTS_AT_KEY_FRAME = Integer.toString(4, 36);
        public static final String FIELD_START_POSITION_US = Integer.toString(5, 36);
        public static final String FIELD_END_POSITION_US = Integer.toString(6, 36);

        public final class Builder {
            public long endPositionUs = Long.MIN_VALUE;
            public boolean relativeToDefaultPosition;
            public boolean relativeToLiveWindow;
            public long startPositionUs;
            public boolean startsAtKeyFrame;

            public final void setEndPositionUs(long j) {
                Log.checkArgument(j == Long.MIN_VALUE || j >= 0);
                this.endPositionUs = j;
            }
        }

        public ClippingConfiguration(Builder builder) {
            this.startPositionMs = Util.usToMs(builder.startPositionUs);
            this.endPositionMs = Util.usToMs(builder.endPositionUs);
            this.startPositionUs = builder.startPositionUs;
            this.endPositionUs = builder.endPositionUs;
            this.relativeToLiveWindow = builder.relativeToLiveWindow;
            this.relativeToDefaultPosition = builder.relativeToDefaultPosition;
            this.startsAtKeyFrame = builder.startsAtKeyFrame;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClippingConfiguration)) {
                return false;
            }
            ClippingConfiguration clippingConfiguration = (ClippingConfiguration) obj;
            return this.startPositionUs == clippingConfiguration.startPositionUs && this.endPositionUs == clippingConfiguration.endPositionUs && this.relativeToLiveWindow == clippingConfiguration.relativeToLiveWindow && this.relativeToDefaultPosition == clippingConfiguration.relativeToDefaultPosition && this.startsAtKeyFrame == clippingConfiguration.startsAtKeyFrame;
        }

        public final int hashCode() {
            long j = this.startPositionUs;
            int i = ((int) (j ^ (j >>> 32))) * 31;
            long j2 = this.endPositionUs;
            return ((((((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.relativeToLiveWindow ? 1 : 0)) * 31) + (this.relativeToDefaultPosition ? 1 : 0)) * 31) + (this.startsAtKeyFrame ? 1 : 0);
        }
    }

    public final class ClippingProperties extends ClippingConfiguration {
        public static final ClippingProperties UNSET = new ClippingProperties(new ClippingConfiguration.Builder());
    }

    public final class DrmConfiguration {
        public static final String FIELD_FORCED_SESSION_TRACK_TYPES;
        public static final String FIELD_FORCE_DEFAULT_LICENSE_URI;
        public static final String FIELD_KEY_SET_ID;
        public static final String FIELD_LICENSE_REQUEST_HEADERS;
        public static final String FIELD_LICENSE_URI;
        public static final String FIELD_MULTI_SESSION;
        public static final String FIELD_PLAY_CLEAR_CONTENT_WITHOUT_KEY;
        public static final String FIELD_SCHEME;
        public final boolean forceDefaultLicenseUri;
        public final ImmutableList forcedSessionTrackTypes;
        public final byte[] keySetId;
        public final ImmutableMap licenseRequestHeaders;
        public final Uri licenseUri;
        public final boolean multiSession;
        public final boolean playClearContentWithoutKey;
        public final UUID scheme;

        static {
            int i = Util.SDK_INT;
            FIELD_SCHEME = Integer.toString(0, 36);
            FIELD_LICENSE_URI = Integer.toString(1, 36);
            FIELD_LICENSE_REQUEST_HEADERS = Integer.toString(2, 36);
            FIELD_MULTI_SESSION = Integer.toString(3, 36);
            FIELD_PLAY_CLEAR_CONTENT_WITHOUT_KEY = Integer.toString(4, 36);
            FIELD_FORCE_DEFAULT_LICENSE_URI = Integer.toString(5, 36);
            FIELD_FORCED_SESSION_TRACK_TYPES = Integer.toString(6, 36);
            FIELD_KEY_SET_ID = Integer.toString(7, 36);
        }

        public DrmConfiguration(LayerMatrixCache layerMatrixCache) {
            Log.checkState((layerMatrixCache.isInverseValid && ((Uri) layerMatrixCache.androidMatrixCache) == null) ? false : true);
            UUID uuid = (UUID) layerMatrixCache.getMatrix;
            uuid.getClass();
            this.scheme = uuid;
            this.licenseUri = (Uri) layerMatrixCache.androidMatrixCache;
            this.licenseRequestHeaders = (ImmutableMap) layerMatrixCache.previousAndroidMatrix;
            this.multiSession = layerMatrixCache.isDirty;
            this.forceDefaultLicenseUri = layerMatrixCache.isInverseValid;
            this.playClearContentWithoutKey = layerMatrixCache.isInverseDirty;
            this.forcedSessionTrackTypes = (ImmutableList) layerMatrixCache.matrixCache;
            byte[] bArr = (byte[]) layerMatrixCache.inverseMatrixCache;
            this.keySetId = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DrmConfiguration)) {
                return false;
            }
            DrmConfiguration drmConfiguration = (DrmConfiguration) obj;
            if (this.scheme.equals(drmConfiguration.scheme)) {
                int i = Util.SDK_INT;
                if (Objects.equals(this.licenseUri, drmConfiguration.licenseUri) && Objects.equals(this.licenseRequestHeaders, drmConfiguration.licenseRequestHeaders) && this.multiSession == drmConfiguration.multiSession && this.forceDefaultLicenseUri == drmConfiguration.forceDefaultLicenseUri && this.playClearContentWithoutKey == drmConfiguration.playClearContentWithoutKey && this.forcedSessionTrackTypes.equals(drmConfiguration.forcedSessionTrackTypes) && Arrays.equals(this.keySetId, drmConfiguration.keySetId)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.scheme.hashCode() * 31;
            Uri uri = this.licenseUri;
            return Arrays.hashCode(this.keySetId) + ((this.forcedSessionTrackTypes.hashCode() + ((((((((this.licenseRequestHeaders.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.multiSession ? 1 : 0)) * 31) + (this.forceDefaultLicenseUri ? 1 : 0)) * 31) + (this.playClearContentWithoutKey ? 1 : 0)) * 31)) * 31);
        }
    }

    public final class LiveConfiguration {
        public static final String FIELD_MAX_OFFSET_MS;
        public static final String FIELD_MAX_PLAYBACK_SPEED;
        public static final String FIELD_MIN_OFFSET_MS;
        public static final String FIELD_MIN_PLAYBACK_SPEED;
        public static final String FIELD_TARGET_OFFSET_MS;
        public static final LiveConfiguration UNSET = new LiveConfiguration(new Builder());
        public final long maxOffsetMs;
        public final float maxPlaybackSpeed;
        public final long minOffsetMs;
        public final float minPlaybackSpeed;
        public final long targetOffsetMs;

        public final class Builder {
            public long targetOffsetMs = -9223372036854775807L;
            public long minOffsetMs = -9223372036854775807L;
            public long maxOffsetMs = -9223372036854775807L;
            public float minPlaybackSpeed = -3.4028235E38f;
            public float maxPlaybackSpeed = -3.4028235E38f;
        }

        static {
            int i = Util.SDK_INT;
            FIELD_TARGET_OFFSET_MS = Integer.toString(0, 36);
            FIELD_MIN_OFFSET_MS = Integer.toString(1, 36);
            FIELD_MAX_OFFSET_MS = Integer.toString(2, 36);
            FIELD_MIN_PLAYBACK_SPEED = Integer.toString(3, 36);
            FIELD_MAX_PLAYBACK_SPEED = Integer.toString(4, 36);
        }

        public LiveConfiguration(Builder builder) {
            long j = builder.targetOffsetMs;
            long j2 = builder.minOffsetMs;
            long j3 = builder.maxOffsetMs;
            float f = builder.minPlaybackSpeed;
            float f2 = builder.maxPlaybackSpeed;
            this.targetOffsetMs = j;
            this.minOffsetMs = j2;
            this.maxOffsetMs = j3;
            this.minPlaybackSpeed = f;
            this.maxPlaybackSpeed = f2;
        }

        public static LiveConfiguration fromBundle(Bundle bundle) {
            Builder builder = new Builder();
            LiveConfiguration liveConfiguration = UNSET;
            builder.targetOffsetMs = bundle.getLong(FIELD_TARGET_OFFSET_MS, liveConfiguration.targetOffsetMs);
            builder.minOffsetMs = bundle.getLong(FIELD_MIN_OFFSET_MS, liveConfiguration.minOffsetMs);
            builder.maxOffsetMs = bundle.getLong(FIELD_MAX_OFFSET_MS, liveConfiguration.maxOffsetMs);
            builder.minPlaybackSpeed = bundle.getFloat(FIELD_MIN_PLAYBACK_SPEED, liveConfiguration.minPlaybackSpeed);
            builder.maxPlaybackSpeed = bundle.getFloat(FIELD_MAX_PLAYBACK_SPEED, liveConfiguration.maxPlaybackSpeed);
            return new LiveConfiguration(builder);
        }

        public final Builder buildUpon() {
            Builder builder = new Builder();
            builder.targetOffsetMs = this.targetOffsetMs;
            builder.minOffsetMs = this.minOffsetMs;
            builder.maxOffsetMs = this.maxOffsetMs;
            builder.minPlaybackSpeed = this.minPlaybackSpeed;
            builder.maxPlaybackSpeed = this.maxPlaybackSpeed;
            return builder;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LiveConfiguration)) {
                return false;
            }
            LiveConfiguration liveConfiguration = (LiveConfiguration) obj;
            return this.targetOffsetMs == liveConfiguration.targetOffsetMs && this.minOffsetMs == liveConfiguration.minOffsetMs && this.maxOffsetMs == liveConfiguration.maxOffsetMs && this.minPlaybackSpeed == liveConfiguration.minPlaybackSpeed && this.maxPlaybackSpeed == liveConfiguration.maxPlaybackSpeed;
        }

        public final int hashCode() {
            long j = this.targetOffsetMs;
            long j2 = this.minOffsetMs;
            int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.maxOffsetMs;
            int i2 = (i + ((int) ((j3 >>> 32) ^ j3))) * 31;
            float f = this.minPlaybackSpeed;
            int floatToIntBits = (i2 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
            float f2 = this.maxPlaybackSpeed;
            return floatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
        }

        public final Bundle toBundle() {
            Bundle bundle = new Bundle();
            LiveConfiguration liveConfiguration = UNSET;
            long j = liveConfiguration.targetOffsetMs;
            long j2 = this.targetOffsetMs;
            if (j2 != j) {
                bundle.putLong(FIELD_TARGET_OFFSET_MS, j2);
            }
            long j3 = liveConfiguration.minOffsetMs;
            long j4 = this.minOffsetMs;
            if (j4 != j3) {
                bundle.putLong(FIELD_MIN_OFFSET_MS, j4);
            }
            long j5 = liveConfiguration.maxOffsetMs;
            long j6 = this.maxOffsetMs;
            if (j6 != j5) {
                bundle.putLong(FIELD_MAX_OFFSET_MS, j6);
            }
            float f = liveConfiguration.minPlaybackSpeed;
            float f2 = this.minPlaybackSpeed;
            if (f2 != f) {
                bundle.putFloat(FIELD_MIN_PLAYBACK_SPEED, f2);
            }
            float f3 = liveConfiguration.maxPlaybackSpeed;
            float f4 = this.maxPlaybackSpeed;
            if (f4 != f3) {
                bundle.putFloat(FIELD_MAX_PLAYBACK_SPEED, f4);
            }
            return bundle;
        }
    }

    public final class LocalConfiguration {
        public static final String FIELD_ADS_CONFIGURATION;
        public static final String FIELD_CUSTOM_CACHE_KEY;
        public static final String FIELD_DRM_CONFIGURATION;
        public static final String FIELD_IMAGE_DURATION_MS;
        public static final String FIELD_MIME_TYPE;
        public static final String FIELD_STREAM_KEYS;
        public static final String FIELD_SUBTITLE_CONFIGURATION;
        public static final String FIELD_URI;
        public final AdsConfiguration adsConfiguration;
        public final String customCacheKey;
        public final DrmConfiguration drmConfiguration;
        public final long imageDurationMs;
        public final String mimeType;
        public final List streamKeys;
        public final ImmutableList subtitleConfigurations;
        public final Uri uri;

        static {
            int i = Util.SDK_INT;
            FIELD_URI = Integer.toString(0, 36);
            FIELD_MIME_TYPE = Integer.toString(1, 36);
            FIELD_DRM_CONFIGURATION = Integer.toString(2, 36);
            FIELD_ADS_CONFIGURATION = Integer.toString(3, 36);
            FIELD_STREAM_KEYS = Integer.toString(4, 36);
            FIELD_CUSTOM_CACHE_KEY = Integer.toString(5, 36);
            FIELD_SUBTITLE_CONFIGURATION = Integer.toString(6, 36);
            FIELD_IMAGE_DURATION_MS = Integer.toString(7, 36);
        }

        public LocalConfiguration(Uri uri, String str, DrmConfiguration drmConfiguration, AdsConfiguration adsConfiguration, List list, String str2, ImmutableList immutableList, long j) {
            this.uri = uri;
            this.mimeType = MimeTypes.normalizeMimeType(str);
            this.drmConfiguration = drmConfiguration;
            this.adsConfiguration = adsConfiguration;
            this.streamKeys = list;
            this.customCacheKey = str2;
            this.subtitleConfigurations = immutableList;
            ImmutableList.Builder builder = ImmutableList.builder();
            for (int i = 0; i < immutableList.size(); i++) {
                SubtitleConfiguration subtitleConfiguration = (SubtitleConfiguration) immutableList.get(i);
                SubtitleConfiguration.Builder builder2 = new SubtitleConfiguration.Builder();
                builder2.uri = subtitleConfiguration.uri;
                builder2.mimeType = subtitleConfiguration.mimeType;
                builder2.language = subtitleConfiguration.language;
                builder2.selectionFlags = subtitleConfiguration.selectionFlags;
                builder2.roleFlags = subtitleConfiguration.roleFlags;
                builder2.label = subtitleConfiguration.label;
                builder2.id = subtitleConfiguration.id;
                builder.add$1((Object) new Subtitle(builder2));
            }
            builder.build();
            this.imageDurationMs = j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LocalConfiguration)) {
                return false;
            }
            LocalConfiguration localConfiguration = (LocalConfiguration) obj;
            if (this.uri.equals(localConfiguration.uri)) {
                int i = Util.SDK_INT;
                if (Objects.equals(this.mimeType, localConfiguration.mimeType) && Objects.equals(this.drmConfiguration, localConfiguration.drmConfiguration) && Objects.equals(this.adsConfiguration, localConfiguration.adsConfiguration) && this.streamKeys.equals(localConfiguration.streamKeys) && Objects.equals(this.customCacheKey, localConfiguration.customCacheKey) && this.subtitleConfigurations.equals(localConfiguration.subtitleConfigurations) && Long.valueOf(this.imageDurationMs).equals(Long.valueOf(localConfiguration.imageDurationMs))) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.uri.hashCode() * 31;
            String str = this.mimeType;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            DrmConfiguration drmConfiguration = this.drmConfiguration;
            int hashCode3 = (hashCode2 + (drmConfiguration == null ? 0 : drmConfiguration.hashCode())) * 31;
            AdsConfiguration adsConfiguration = this.adsConfiguration;
            int hashCode4 = (this.streamKeys.hashCode() + ((hashCode3 + (adsConfiguration == null ? 0 : adsConfiguration.hashCode())) * 31)) * 31;
            return (int) (((this.subtitleConfigurations.hashCode() + ((hashCode4 + (this.customCacheKey != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.imageDurationMs);
        }
    }

    public final class RequestMetadata {
        public static final RequestMetadata EMPTY = new RequestMetadata(new ImageLoader$Builder());
        public static final String FIELD_EXTRAS;
        public static final String FIELD_MEDIA_URI;
        public static final String FIELD_SEARCH_QUERY;
        public final Bundle extras;
        public final Uri mediaUri;
        public final String searchQuery;

        static {
            int i = Util.SDK_INT;
            FIELD_MEDIA_URI = Integer.toString(0, 36);
            FIELD_SEARCH_QUERY = Integer.toString(1, 36);
            FIELD_EXTRAS = Integer.toString(2, 36);
        }

        public RequestMetadata(ImageLoader$Builder imageLoader$Builder) {
            this.mediaUri = (Uri) imageLoader$Builder.applicationContext;
            this.searchQuery = (String) imageLoader$Builder.defaults;
            this.extras = (Bundle) imageLoader$Builder.options;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RequestMetadata)) {
                return false;
            }
            RequestMetadata requestMetadata = (RequestMetadata) obj;
            Uri uri = requestMetadata.mediaUri;
            int i = Util.SDK_INT;
            if (Objects.equals(this.mediaUri, uri) && Objects.equals(this.searchQuery, requestMetadata.searchQuery)) {
                if ((this.extras == null) == (requestMetadata.extras == null)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Uri uri = this.mediaUri;
            int hashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.searchQuery;
            return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.extras != null ? 1 : 0);
        }
    }

    public final class Subtitle extends SubtitleConfiguration {
    }

    public class SubtitleConfiguration {
        public static final String FIELD_ID;
        public static final String FIELD_LABEL;
        public static final String FIELD_LANGUAGE;
        public static final String FIELD_MIME_TYPE;
        public static final String FIELD_ROLE_FLAGS;
        public static final String FIELD_SELECTION_FLAGS;
        public static final String FIELD_URI;
        public final String id;
        public final String label;
        public final String language;
        public final String mimeType;
        public final int roleFlags;
        public final int selectionFlags;
        public final Uri uri;

        public final class Builder {
            public String id;
            public String label;
            public String language;
            public String mimeType;
            public int roleFlags;
            public int selectionFlags;
            public Uri uri;
        }

        static {
            int i = Util.SDK_INT;
            FIELD_URI = Integer.toString(0, 36);
            FIELD_MIME_TYPE = Integer.toString(1, 36);
            FIELD_LANGUAGE = Integer.toString(2, 36);
            FIELD_SELECTION_FLAGS = Integer.toString(3, 36);
            FIELD_ROLE_FLAGS = Integer.toString(4, 36);
            FIELD_LABEL = Integer.toString(5, 36);
            FIELD_ID = Integer.toString(6, 36);
        }

        public SubtitleConfiguration(Builder builder) {
            this.uri = builder.uri;
            this.mimeType = builder.mimeType;
            this.language = builder.language;
            this.selectionFlags = builder.selectionFlags;
            this.roleFlags = builder.roleFlags;
            this.label = builder.label;
            this.id = builder.id;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SubtitleConfiguration)) {
                return false;
            }
            SubtitleConfiguration subtitleConfiguration = (SubtitleConfiguration) obj;
            if (this.uri.equals(subtitleConfiguration.uri)) {
                int i = Util.SDK_INT;
                if (Objects.equals(this.mimeType, subtitleConfiguration.mimeType) && Objects.equals(this.language, subtitleConfiguration.language) && this.selectionFlags == subtitleConfiguration.selectionFlags && this.roleFlags == subtitleConfiguration.roleFlags && Objects.equals(this.label, subtitleConfiguration.label) && Objects.equals(this.id, subtitleConfiguration.id)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.uri.hashCode() * 31;
            String str = this.mimeType;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.language;
            int hashCode3 = (((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.selectionFlags) * 31) + this.roleFlags) * 31;
            String str3 = this.label;
            int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.id;
            return hashCode4 + (str4 != null ? str4.hashCode() : 0);
        }
    }

    static {
        ClippingConfiguration.Builder builder = new ClippingConfiguration.Builder();
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
        Collections.emptyList();
        RegularImmutableList regularImmutableList2 = RegularImmutableList.EMPTY;
        LiveConfiguration.Builder builder2 = new LiveConfiguration.Builder();
        EMPTY = new MediaItem("", new ClippingProperties(builder), null, new LiveConfiguration(builder2), MediaMetadata.EMPTY, RequestMetadata.EMPTY);
        FIELD_MEDIA_ID = Integer.toString(0, 36);
        FIELD_LIVE_CONFIGURATION = Integer.toString(1, 36);
        FIELD_MEDIA_METADATA = Integer.toString(2, 36);
        FIELD_CLIPPING_PROPERTIES = Integer.toString(3, 36);
        FIELD_REQUEST_METADATA = Integer.toString(4, 36);
        FIELD_LOCAL_CONFIGURATION = Integer.toString(5, 36);
    }

    public MediaItem(String str, ClippingProperties clippingProperties, LocalConfiguration localConfiguration, LiveConfiguration liveConfiguration, MediaMetadata mediaMetadata, RequestMetadata requestMetadata) {
        this.mediaId = str;
        this.localConfiguration = localConfiguration;
        this.liveConfiguration = liveConfiguration;
        this.mediaMetadata = mediaMetadata;
        this.clippingConfiguration = clippingProperties;
        this.requestMetadata = requestMetadata;
    }

    public static MediaItem fromBundle(Bundle bundle) {
        ClippingProperties clippingProperties;
        RequestMetadata requestMetadata;
        Map copyOf;
        DrmConfiguration drmConfiguration;
        AdsConfiguration adsConfiguration;
        RegularImmutableList build;
        RegularImmutableList fromBundleList;
        LocalConfiguration localConfiguration;
        String string = bundle.getString(FIELD_MEDIA_ID, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(FIELD_LIVE_CONFIGURATION);
        LiveConfiguration fromBundle = bundle2 == null ? LiveConfiguration.UNSET : LiveConfiguration.fromBundle(bundle2);
        Bundle bundle3 = bundle.getBundle(FIELD_MEDIA_METADATA);
        MediaMetadata fromBundle2 = bundle3 == null ? MediaMetadata.EMPTY : MediaMetadata.fromBundle(bundle3);
        Bundle bundle4 = bundle.getBundle(FIELD_CLIPPING_PROPERTIES);
        if (bundle4 == null) {
            clippingProperties = ClippingProperties.UNSET;
        } else {
            ClippingConfiguration.Builder builder = new ClippingConfiguration.Builder();
            ClippingConfiguration clippingConfiguration = ClippingConfiguration.UNSET;
            long msToUs = Util.msToUs(bundle4.getLong(ClippingConfiguration.FIELD_START_POSITION_MS, clippingConfiguration.startPositionMs));
            Log.checkArgument(msToUs >= 0);
            builder.startPositionUs = msToUs;
            builder.setEndPositionUs(Util.msToUs(bundle4.getLong(ClippingConfiguration.FIELD_END_POSITION_MS, clippingConfiguration.endPositionMs)));
            builder.relativeToLiveWindow = bundle4.getBoolean(ClippingConfiguration.FIELD_RELATIVE_TO_LIVE_WINDOW, clippingConfiguration.relativeToLiveWindow);
            builder.relativeToDefaultPosition = bundle4.getBoolean(ClippingConfiguration.FIELD_RELATIVE_TO_DEFAULT_POSITION, clippingConfiguration.relativeToDefaultPosition);
            builder.startsAtKeyFrame = bundle4.getBoolean(ClippingConfiguration.FIELD_STARTS_AT_KEY_FRAME, clippingConfiguration.startsAtKeyFrame);
            String str = ClippingConfiguration.FIELD_START_POSITION_US;
            long j = clippingConfiguration.startPositionUs;
            long j2 = bundle4.getLong(str, j);
            if (j2 != j) {
                Log.checkArgument(j2 >= 0);
                builder.startPositionUs = j2;
            }
            String str2 = ClippingConfiguration.FIELD_END_POSITION_US;
            long j3 = clippingConfiguration.endPositionUs;
            long j4 = bundle4.getLong(str2, j3);
            if (j4 != j3) {
                builder.setEndPositionUs(j4);
            }
            clippingProperties = new ClippingProperties(builder);
        }
        ClippingProperties clippingProperties2 = clippingProperties;
        Bundle bundle5 = bundle.getBundle(FIELD_REQUEST_METADATA);
        if (bundle5 == null) {
            requestMetadata = RequestMetadata.EMPTY;
        } else {
            ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder();
            imageLoader$Builder.applicationContext = (Uri) bundle5.getParcelable(RequestMetadata.FIELD_MEDIA_URI);
            imageLoader$Builder.defaults = bundle5.getString(RequestMetadata.FIELD_SEARCH_QUERY);
            imageLoader$Builder.options = bundle5.getBundle(RequestMetadata.FIELD_EXTRAS);
            requestMetadata = new RequestMetadata(imageLoader$Builder);
        }
        RequestMetadata requestMetadata2 = requestMetadata;
        Bundle bundle6 = bundle.getBundle(FIELD_LOCAL_CONFIGURATION);
        if (bundle6 == null) {
            localConfiguration = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(LocalConfiguration.FIELD_DRM_CONFIGURATION);
            if (bundle7 == null) {
                drmConfiguration = null;
            } else {
                String string2 = bundle7.getString(DrmConfiguration.FIELD_SCHEME);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(DrmConfiguration.FIELD_LICENSE_URI);
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(DrmConfiguration.FIELD_LICENSE_REQUEST_HEADERS);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    copyOf = RegularImmutableMap.EMPTY;
                } else {
                    HashMap hashMap = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str3 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str3);
                            if (string3 != null) {
                                hashMap.put(str3, string3);
                            }
                        }
                    }
                    copyOf = ImmutableMap.copyOf((Map) hashMap);
                }
                boolean z = bundle7.getBoolean(DrmConfiguration.FIELD_MULTI_SESSION, false);
                boolean z2 = bundle7.getBoolean(DrmConfiguration.FIELD_PLAY_CLEAR_CONTENT_WITHOUT_KEY, false);
                boolean z3 = bundle7.getBoolean(DrmConfiguration.FIELD_FORCE_DEFAULT_LICENSE_URI, false);
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(DrmConfiguration.FIELD_FORCED_SESSION_TRACK_TYPES);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                ImmutableList copyOf2 = ImmutableList.copyOf((Collection) arrayList);
                byte[] byteArray = bundle7.getByteArray(DrmConfiguration.FIELD_KEY_SET_ID);
                LayerMatrixCache layerMatrixCache = new LayerMatrixCache();
                layerMatrixCache.getMatrix = fromString;
                layerMatrixCache.androidMatrixCache = uri;
                layerMatrixCache.previousAndroidMatrix = ImmutableMap.copyOf(copyOf);
                layerMatrixCache.isDirty = z;
                layerMatrixCache.isInverseValid = z3;
                layerMatrixCache.isInverseDirty = z2;
                layerMatrixCache.matrixCache = ImmutableList.copyOf((Collection) copyOf2);
                layerMatrixCache.inverseMatrixCache = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : null;
                drmConfiguration = new DrmConfiguration(layerMatrixCache);
            }
            Bundle bundle10 = bundle6.getBundle(LocalConfiguration.FIELD_ADS_CONFIGURATION);
            if (bundle10 == null) {
                adsConfiguration = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(AdsConfiguration.FIELD_AD_TAG_URI);
                uri2.getClass();
                Player.Commands.Builder builder2 = new Player.Commands.Builder();
                builder2.flagsBuilder = uri2;
                adsConfiguration = new AdsConfiguration(builder2);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(LocalConfiguration.FIELD_STREAM_KEYS);
            if (parcelableArrayList == null) {
                ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
                build = RegularImmutableList.EMPTY;
            } else {
                ImmutableList.Builder builder3 = ImmutableList.builder();
                for (int i = 0; i < parcelableArrayList.size(); i++) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i);
                    bundle11.getClass();
                    builder3.add(new StreamKey(bundle11.getInt(StreamKey.FIELD_PERIOD_INDEX, 0), bundle11.getInt(StreamKey.FIELD_GROUP_INDEX, 0), bundle11.getInt(StreamKey.FIELD_STREAM_INDEX, 0)));
                }
                build = builder3.build();
            }
            RegularImmutableList regularImmutableList = build;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(LocalConfiguration.FIELD_SUBTITLE_CONFIGURATION);
            if (parcelableArrayList2 == null) {
                ImmutableList.Itr itr2 = ImmutableList.EMPTY_ITR;
                fromBundleList = RegularImmutableList.EMPTY;
            } else {
                fromBundleList = Log.fromBundleList(new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0(12), parcelableArrayList2);
            }
            RegularImmutableList regularImmutableList2 = fromBundleList;
            long j5 = bundle6.getLong(LocalConfiguration.FIELD_IMAGE_DURATION_MS, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(LocalConfiguration.FIELD_URI);
            uri3.getClass();
            localConfiguration = new LocalConfiguration(uri3, bundle6.getString(LocalConfiguration.FIELD_MIME_TYPE), drmConfiguration, adsConfiguration, regularImmutableList, bundle6.getString(LocalConfiguration.FIELD_CUSTOM_CACHE_KEY), regularImmutableList2, j5);
        }
        return new MediaItem(string, clippingProperties2, localConfiguration, fromBundle, fromBundle2, requestMetadata2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaItem)) {
            return false;
        }
        MediaItem mediaItem = (MediaItem) obj;
        String str = mediaItem.mediaId;
        int i = Util.SDK_INT;
        return Objects.equals(this.mediaId, str) && this.clippingConfiguration.equals(mediaItem.clippingConfiguration) && Objects.equals(this.localConfiguration, mediaItem.localConfiguration) && Objects.equals(this.liveConfiguration, mediaItem.liveConfiguration) && Objects.equals(this.mediaMetadata, mediaItem.mediaMetadata) && Objects.equals(this.requestMetadata, mediaItem.requestMetadata);
    }

    public final int hashCode() {
        int hashCode = this.mediaId.hashCode() * 31;
        LocalConfiguration localConfiguration = this.localConfiguration;
        return this.requestMetadata.hashCode() + ((this.mediaMetadata.hashCode() + ((this.clippingConfiguration.hashCode() + ((this.liveConfiguration.hashCode() + ((hashCode + (localConfiguration != null ? localConfiguration.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    public final Bundle toBundle(boolean z) {
        LocalConfiguration localConfiguration;
        Bundle bundle = new Bundle();
        String str = this.mediaId;
        if (!str.equals("")) {
            bundle.putString(FIELD_MEDIA_ID, str);
        }
        LiveConfiguration liveConfiguration = LiveConfiguration.UNSET;
        LiveConfiguration liveConfiguration2 = this.liveConfiguration;
        if (!liveConfiguration2.equals(liveConfiguration)) {
            bundle.putBundle(FIELD_LIVE_CONFIGURATION, liveConfiguration2.toBundle());
        }
        MediaMetadata mediaMetadata = MediaMetadata.EMPTY;
        MediaMetadata mediaMetadata2 = this.mediaMetadata;
        if (!mediaMetadata2.equals(mediaMetadata)) {
            bundle.putBundle(FIELD_MEDIA_METADATA, mediaMetadata2.toBundle());
        }
        ClippingConfiguration clippingConfiguration = ClippingConfiguration.UNSET;
        ClippingProperties clippingProperties = this.clippingConfiguration;
        if (!clippingProperties.equals(clippingConfiguration)) {
            Bundle bundle2 = new Bundle();
            long j = clippingConfiguration.startPositionMs;
            long j2 = clippingProperties.startPositionMs;
            if (j2 != j) {
                bundle2.putLong(ClippingConfiguration.FIELD_START_POSITION_MS, j2);
            }
            long j3 = clippingConfiguration.endPositionMs;
            long j4 = clippingProperties.endPositionMs;
            if (j4 != j3) {
                bundle2.putLong(ClippingConfiguration.FIELD_END_POSITION_MS, j4);
            }
            long j5 = clippingConfiguration.startPositionUs;
            long j6 = clippingProperties.startPositionUs;
            if (j6 != j5) {
                bundle2.putLong(ClippingConfiguration.FIELD_START_POSITION_US, j6);
            }
            long j7 = clippingConfiguration.endPositionUs;
            long j8 = clippingProperties.endPositionUs;
            if (j8 != j7) {
                bundle2.putLong(ClippingConfiguration.FIELD_END_POSITION_US, j8);
            }
            boolean z2 = clippingConfiguration.relativeToLiveWindow;
            boolean z3 = clippingProperties.relativeToLiveWindow;
            if (z3 != z2) {
                bundle2.putBoolean(ClippingConfiguration.FIELD_RELATIVE_TO_LIVE_WINDOW, z3);
            }
            boolean z4 = clippingConfiguration.relativeToDefaultPosition;
            boolean z5 = clippingProperties.relativeToDefaultPosition;
            if (z5 != z4) {
                bundle2.putBoolean(ClippingConfiguration.FIELD_RELATIVE_TO_DEFAULT_POSITION, z5);
            }
            boolean z6 = clippingConfiguration.startsAtKeyFrame;
            boolean z7 = clippingProperties.startsAtKeyFrame;
            if (z7 != z6) {
                bundle2.putBoolean(ClippingConfiguration.FIELD_STARTS_AT_KEY_FRAME, z7);
            }
            bundle.putBundle(FIELD_CLIPPING_PROPERTIES, bundle2);
        }
        RequestMetadata requestMetadata = RequestMetadata.EMPTY;
        RequestMetadata requestMetadata2 = this.requestMetadata;
        if (!requestMetadata2.equals(requestMetadata)) {
            Bundle bundle3 = new Bundle();
            Uri uri = requestMetadata2.mediaUri;
            if (uri != null) {
                bundle3.putParcelable(RequestMetadata.FIELD_MEDIA_URI, uri);
            }
            String str2 = requestMetadata2.searchQuery;
            if (str2 != null) {
                bundle3.putString(RequestMetadata.FIELD_SEARCH_QUERY, str2);
            }
            Bundle bundle4 = requestMetadata2.extras;
            if (bundle4 != null) {
                bundle3.putBundle(RequestMetadata.FIELD_EXTRAS, bundle4);
            }
            bundle.putBundle(FIELD_REQUEST_METADATA, bundle3);
        }
        if (z && (localConfiguration = this.localConfiguration) != null) {
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(LocalConfiguration.FIELD_URI, localConfiguration.uri);
            String str3 = localConfiguration.mimeType;
            if (str3 != null) {
                bundle5.putString(LocalConfiguration.FIELD_MIME_TYPE, str3);
            }
            DrmConfiguration drmConfiguration = localConfiguration.drmConfiguration;
            if (drmConfiguration != null) {
                Bundle bundle6 = new Bundle();
                bundle6.putString(DrmConfiguration.FIELD_SCHEME, drmConfiguration.scheme.toString());
                Uri uri2 = drmConfiguration.licenseUri;
                if (uri2 != null) {
                    bundle6.putParcelable(DrmConfiguration.FIELD_LICENSE_URI, uri2);
                }
                ImmutableMap immutableMap = drmConfiguration.licenseRequestHeaders;
                if (!immutableMap.isEmpty()) {
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : immutableMap.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(DrmConfiguration.FIELD_LICENSE_REQUEST_HEADERS, bundle7);
                }
                boolean z8 = drmConfiguration.multiSession;
                if (z8) {
                    bundle6.putBoolean(DrmConfiguration.FIELD_MULTI_SESSION, z8);
                }
                boolean z9 = drmConfiguration.playClearContentWithoutKey;
                if (z9) {
                    bundle6.putBoolean(DrmConfiguration.FIELD_PLAY_CLEAR_CONTENT_WITHOUT_KEY, z9);
                }
                boolean z10 = drmConfiguration.forceDefaultLicenseUri;
                if (z10) {
                    bundle6.putBoolean(DrmConfiguration.FIELD_FORCE_DEFAULT_LICENSE_URI, z10);
                }
                ImmutableList immutableList = drmConfiguration.forcedSessionTrackTypes;
                if (!immutableList.isEmpty()) {
                    bundle6.putIntegerArrayList(DrmConfiguration.FIELD_FORCED_SESSION_TRACK_TYPES, new ArrayList<>(immutableList));
                }
                byte[] bArr = drmConfiguration.keySetId;
                if (bArr != null) {
                    bundle6.putByteArray(DrmConfiguration.FIELD_KEY_SET_ID, bArr);
                }
                bundle5.putBundle(LocalConfiguration.FIELD_DRM_CONFIGURATION, bundle6);
            }
            AdsConfiguration adsConfiguration = localConfiguration.adsConfiguration;
            if (adsConfiguration != null) {
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(AdsConfiguration.FIELD_AD_TAG_URI, adsConfiguration.adTagUri);
                bundle5.putBundle(LocalConfiguration.FIELD_ADS_CONFIGURATION, bundle8);
            }
            List list = localConfiguration.streamKeys;
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(LocalConfiguration.FIELD_STREAM_KEYS, Log.toBundleArrayList(list, new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0(10)));
            }
            String str4 = localConfiguration.customCacheKey;
            if (str4 != null) {
                bundle5.putString(LocalConfiguration.FIELD_CUSTOM_CACHE_KEY, str4);
            }
            ImmutableList immutableList2 = localConfiguration.subtitleConfigurations;
            if (!immutableList2.isEmpty()) {
                bundle5.putParcelableArrayList(LocalConfiguration.FIELD_SUBTITLE_CONFIGURATION, Log.toBundleArrayList(immutableList2, new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0(11)));
            }
            long j9 = localConfiguration.imageDurationMs;
            if (j9 != -9223372036854775807L) {
                bundle5.putLong(LocalConfiguration.FIELD_IMAGE_DURATION_MS, j9);
            }
            bundle.putBundle(FIELD_LOCAL_CONFIGURATION, bundle5);
        }
        return bundle;
    }
}
