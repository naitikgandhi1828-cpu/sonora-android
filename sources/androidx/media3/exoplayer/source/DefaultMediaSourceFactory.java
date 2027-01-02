package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.compose.ui.platform.LayerMatrixCache;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.extractor.DefaultExtractorsFactory;
import androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda1;
import com.google.android.gms.common.api.internal.zabu;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import okio.Path;

/* loaded from: classes.dex */
public final class DefaultMediaSourceFactory implements MediaSource$Factory {
    public final DataSource.Factory dataSourceFactory;
    public final zabu delegateFactoryLoader;
    public final long liveMaxOffsetMs;
    public final float liveMaxSpeed;
    public final long liveMinOffsetMs;
    public final float liveMinSpeed;
    public final long liveTargetOffsetMs;
    public boolean parseSubtitlesDuringExtraction;
    public Path.Companion subtitleParserFactory;

    public DefaultMediaSourceFactory(DataSource.Factory factory, DefaultExtractorsFactory defaultExtractorsFactory) {
        this.dataSourceFactory = factory;
        Path.Companion companion = new Path.Companion(10);
        this.subtitleParserFactory = companion;
        zabu zabuVar = new zabu(defaultExtractorsFactory, companion);
        this.delegateFactoryLoader = zabuVar;
        if (factory != ((DataSource.Factory) zabuVar.zae)) {
            zabuVar.zae = factory;
            ((HashMap) zabuVar.zac).clear();
            ((HashMap) zabuVar.zad).clear();
        }
        this.liveTargetOffsetMs = -9223372036854775807L;
        this.liveMinOffsetMs = -9223372036854775807L;
        this.liveMaxOffsetMs = -9223372036854775807L;
        this.liveMinSpeed = -3.4028235E38f;
        this.liveMaxSpeed = -3.4028235E38f;
        this.parseSubtitlesDuringExtraction = true;
    }

    public static MediaSource$Factory access$100(Class cls, DataSource.Factory factory) {
        try {
            return (MediaSource$Factory) cls.getConstructor(DataSource.Factory.class).newInstance(factory);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.google.common.collect.ImmutableList] */
    @Override // androidx.media3.exoplayer.source.MediaSource$Factory
    public final BaseMediaSource createMediaSource(MediaItem mediaItem) {
        int i;
        MediaItem.LiveConfiguration.Builder builder;
        MediaItem.LocalConfiguration localConfiguration;
        long j;
        List list;
        RegularImmutableList regularImmutableList;
        Uri uri;
        String str;
        MediaItem.AdsConfiguration adsConfiguration;
        String str2;
        MediaItem.LocalConfiguration localConfiguration2;
        LayerMatrixCache layerMatrixCache;
        MediaItem mediaItem2 = mediaItem;
        mediaItem2.localConfiguration.getClass();
        String scheme = mediaItem2.localConfiguration.uri.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        if (Objects.equals(mediaItem2.localConfiguration.mimeType, "application/x-image-uri")) {
            long j2 = mediaItem2.localConfiguration.imageDurationMs;
            int i2 = Util.SDK_INT;
            throw null;
        }
        MediaItem.LocalConfiguration localConfiguration3 = mediaItem2.localConfiguration;
        int inferContentTypeForUriAndMimeType = Util.inferContentTypeForUriAndMimeType(localConfiguration3.uri, localConfiguration3.mimeType);
        if (mediaItem2.localConfiguration.imageDurationMs != -9223372036854775807L) {
            DefaultExtractorsFactory defaultExtractorsFactory = (DefaultExtractorsFactory) this.delegateFactoryLoader.zab;
            synchronized (defaultExtractorsFactory) {
                defaultExtractorsFactory.jpegFlags = 1;
            }
        }
        try {
            zabu zabuVar = this.delegateFactoryLoader;
            HashMap hashMap = (HashMap) zabuVar.zad;
            MediaSource$Factory mediaSource$Factory = (MediaSource$Factory) hashMap.get(Integer.valueOf(inferContentTypeForUriAndMimeType));
            if (mediaSource$Factory == null) {
                mediaSource$Factory = (MediaSource$Factory) zabuVar.loadSupplier(inferContentTypeForUriAndMimeType).get();
                mediaSource$Factory.setSubtitleParserFactory((Path.Companion) zabuVar.zaa);
                mediaSource$Factory.experimentalParseSubtitlesDuringExtraction(zabuVar.zaf);
                hashMap.put(Integer.valueOf(inferContentTypeForUriAndMimeType), mediaSource$Factory);
            }
            MediaItem.LiveConfiguration.Builder buildUpon = mediaItem2.liveConfiguration.buildUpon();
            MediaItem.LiveConfiguration liveConfiguration = mediaItem2.liveConfiguration;
            if (liveConfiguration.targetOffsetMs == -9223372036854775807L) {
                buildUpon.targetOffsetMs = this.liveTargetOffsetMs;
            }
            if (liveConfiguration.minPlaybackSpeed == -3.4028235E38f) {
                buildUpon.minPlaybackSpeed = this.liveMinSpeed;
            }
            if (liveConfiguration.maxPlaybackSpeed == -3.4028235E38f) {
                buildUpon.maxPlaybackSpeed = this.liveMaxSpeed;
            }
            if (liveConfiguration.minOffsetMs == -9223372036854775807L) {
                buildUpon.minOffsetMs = this.liveMinOffsetMs;
            }
            if (liveConfiguration.maxOffsetMs == -9223372036854775807L) {
                buildUpon.maxOffsetMs = this.liveMaxOffsetMs;
            }
            MediaItem.LiveConfiguration liveConfiguration2 = new MediaItem.LiveConfiguration(buildUpon);
            if (!liveConfiguration2.equals(mediaItem2.liveConfiguration)) {
                LayerMatrixCache layerMatrixCache2 = new LayerMatrixCache();
                List emptyList = Collections.emptyList();
                RegularImmutableList regularImmutableList2 = RegularImmutableList.EMPTY;
                MediaItem.RequestMetadata requestMetadata = MediaItem.RequestMetadata.EMPTY;
                MediaItem.ClippingConfiguration.Builder builder2 = new MediaItem.ClippingConfiguration.Builder();
                MediaItem.ClippingProperties clippingProperties = mediaItem2.clippingConfiguration;
                builder2.startPositionUs = clippingProperties.startPositionUs;
                builder2.endPositionUs = clippingProperties.endPositionUs;
                builder2.relativeToLiveWindow = clippingProperties.relativeToLiveWindow;
                builder2.relativeToDefaultPosition = clippingProperties.relativeToDefaultPosition;
                builder2.startsAtKeyFrame = clippingProperties.startsAtKeyFrame;
                String str3 = mediaItem2.mediaId;
                MediaMetadata mediaMetadata = mediaItem2.mediaMetadata;
                mediaItem2.liveConfiguration.buildUpon();
                MediaItem.RequestMetadata requestMetadata2 = mediaItem2.requestMetadata;
                MediaItem.LocalConfiguration localConfiguration4 = mediaItem2.localConfiguration;
                if (localConfiguration4 != null) {
                    String str4 = localConfiguration4.customCacheKey;
                    String str5 = localConfiguration4.mimeType;
                    Uri uri2 = localConfiguration4.uri;
                    List list2 = localConfiguration4.streamKeys;
                    ?? r11 = localConfiguration4.subtitleConfigurations;
                    MediaItem.DrmConfiguration drmConfiguration = localConfiguration4.drmConfiguration;
                    if (drmConfiguration != null) {
                        LayerMatrixCache layerMatrixCache3 = new LayerMatrixCache();
                        layerMatrixCache3.getMatrix = drmConfiguration.scheme;
                        layerMatrixCache3.androidMatrixCache = drmConfiguration.licenseUri;
                        layerMatrixCache3.previousAndroidMatrix = drmConfiguration.licenseRequestHeaders;
                        layerMatrixCache3.isDirty = drmConfiguration.multiSession;
                        layerMatrixCache3.isInverseDirty = drmConfiguration.playClearContentWithoutKey;
                        layerMatrixCache3.isInverseValid = drmConfiguration.forceDefaultLicenseUri;
                        layerMatrixCache3.matrixCache = drmConfiguration.forcedSessionTrackTypes;
                        layerMatrixCache3.inverseMatrixCache = drmConfiguration.keySetId;
                        layerMatrixCache = layerMatrixCache3;
                    } else {
                        layerMatrixCache = new LayerMatrixCache();
                    }
                    MediaItem.AdsConfiguration adsConfiguration2 = localConfiguration4.adsConfiguration;
                    j = localConfiguration4.imageDurationMs;
                    str2 = str4;
                    adsConfiguration = adsConfiguration2;
                    str = str5;
                    uri = uri2;
                    list = list2;
                    regularImmutableList = r11;
                    layerMatrixCache2 = layerMatrixCache;
                } else {
                    j = -9223372036854775807L;
                    list = emptyList;
                    regularImmutableList = regularImmutableList2;
                    uri = null;
                    str = null;
                    adsConfiguration = null;
                    str2 = null;
                }
                MediaItem.LiveConfiguration.Builder buildUpon2 = liveConfiguration2.buildUpon();
                Log.checkState(((Uri) layerMatrixCache2.androidMatrixCache) == null || ((UUID) layerMatrixCache2.getMatrix) != null);
                if (uri != null) {
                    localConfiguration2 = new MediaItem.LocalConfiguration(uri, str, ((UUID) layerMatrixCache2.getMatrix) != null ? new MediaItem.DrmConfiguration(layerMatrixCache2) : null, adsConfiguration, list, str2, regularImmutableList, j);
                } else {
                    localConfiguration2 = null;
                }
                if (str3 == null) {
                    str3 = "";
                }
                String str6 = str3;
                MediaItem.ClippingProperties clippingProperties2 = new MediaItem.ClippingProperties(builder2);
                MediaItem.LiveConfiguration liveConfiguration3 = new MediaItem.LiveConfiguration(buildUpon2);
                if (mediaMetadata == null) {
                    mediaMetadata = MediaMetadata.EMPTY;
                }
                mediaItem2 = new MediaItem(str6, clippingProperties2, localConfiguration2, liveConfiguration3, mediaMetadata, requestMetadata2);
            }
            BaseMediaSource createMediaSource = mediaSource$Factory.createMediaSource(mediaItem2);
            ImmutableList immutableList = mediaItem2.localConfiguration.subtitleConfigurations;
            if (!immutableList.isEmpty()) {
                BaseMediaSource[] baseMediaSourceArr = new BaseMediaSource[immutableList.size() + 1];
                boolean z = false;
                baseMediaSourceArr[0] = createMediaSource;
                int i3 = 0;
                while (i3 < immutableList.size()) {
                    if (this.parseSubtitlesDuringExtraction) {
                        Format.Builder builder3 = new Format.Builder();
                        builder3.sampleMimeType = MimeTypes.normalizeMimeType(((MediaItem.SubtitleConfiguration) immutableList.get(i3)).mimeType);
                        builder3.language = ((MediaItem.SubtitleConfiguration) immutableList.get(i3)).language;
                        builder3.selectionFlags = ((MediaItem.SubtitleConfiguration) immutableList.get(i3)).selectionFlags;
                        builder3.roleFlags = ((MediaItem.SubtitleConfiguration) immutableList.get(i3)).roleFlags;
                        builder3.label = ((MediaItem.SubtitleConfiguration) immutableList.get(i3)).label;
                        builder3.id = ((MediaItem.SubtitleConfiguration) immutableList.get(i3)).id;
                        ProgressiveMediaSource.Factory factory = new ProgressiveMediaSource.Factory(this.dataSourceFactory, new MediaSessionStub$$ExternalSyntheticLambda1(this, 3, new Format(builder3)));
                        factory.suppressPrepareError = true;
                        int i4 = i3 + 1;
                        String uri3 = ((MediaItem.SubtitleConfiguration) immutableList.get(i3)).uri.toString();
                        MediaItem.ClippingConfiguration.Builder builder4 = new MediaItem.ClippingConfiguration.Builder();
                        LayerMatrixCache layerMatrixCache4 = new LayerMatrixCache();
                        List emptyList2 = Collections.emptyList();
                        RegularImmutableList regularImmutableList3 = RegularImmutableList.EMPTY;
                        MediaItem.LiveConfiguration.Builder builder5 = new MediaItem.LiveConfiguration.Builder();
                        MediaItem.RequestMetadata requestMetadata3 = MediaItem.RequestMetadata.EMPTY;
                        Uri parse = uri3 == null ? null : Uri.parse(uri3);
                        Log.checkState((((Uri) layerMatrixCache4.androidMatrixCache) == null || ((UUID) layerMatrixCache4.getMatrix) != null) ? true : z);
                        if (parse != null) {
                            builder = builder5;
                            localConfiguration = new MediaItem.LocalConfiguration(parse, null, ((UUID) layerMatrixCache4.getMatrix) != null ? new MediaItem.DrmConfiguration(layerMatrixCache4) : null, null, emptyList2, null, regularImmutableList3, -9223372036854775807L);
                        } else {
                            builder = builder5;
                            localConfiguration = null;
                        }
                        baseMediaSourceArr[i4] = factory.createMediaSource(new MediaItem("", new MediaItem.ClippingProperties(builder4), localConfiguration, new MediaItem.LiveConfiguration(builder), MediaMetadata.EMPTY, requestMetadata3));
                        i = 1;
                    } else {
                        DataSource.Factory factory2 = this.dataSourceFactory;
                        factory2.getClass();
                        i = 1;
                        baseMediaSourceArr[i3 + 1] = new SingleSampleMediaSource((MediaItem.SubtitleConfiguration) immutableList.get(i3), factory2, new Path.Companion(2));
                    }
                    i3 += i;
                    z = false;
                }
                createMediaSource = new MergingMediaSource(baseMediaSourceArr);
            }
            BaseMediaSource baseMediaSource = createMediaSource;
            MediaItem.ClippingProperties clippingProperties3 = mediaItem2.clippingConfiguration;
            long j3 = clippingProperties3.startPositionUs;
            if (j3 != 0 || clippingProperties3.endPositionUs != Long.MIN_VALUE || clippingProperties3.relativeToDefaultPosition) {
                baseMediaSource = new ClippingMediaSource(baseMediaSource, j3, clippingProperties3.endPositionUs, !clippingProperties3.startsAtKeyFrame, clippingProperties3.relativeToLiveWindow, clippingProperties3.relativeToDefaultPosition);
            }
            mediaItem2.localConfiguration.getClass();
            if (mediaItem2.localConfiguration.adsConfiguration != null) {
                Log.w("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            }
            return baseMediaSource;
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource$Factory
    public final void experimentalParseSubtitlesDuringExtraction(boolean z) {
        this.parseSubtitlesDuringExtraction = z;
        zabu zabuVar = this.delegateFactoryLoader;
        zabuVar.zaf = z;
        DefaultExtractorsFactory defaultExtractorsFactory = (DefaultExtractorsFactory) zabuVar.zab;
        synchronized (defaultExtractorsFactory) {
            defaultExtractorsFactory.textTrackTranscodingEnabled = z;
        }
        Iterator it = ((HashMap) zabuVar.zad).values().iterator();
        while (it.hasNext()) {
            ((MediaSource$Factory) it.next()).experimentalParseSubtitlesDuringExtraction(z);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource$Factory
    public final void setSubtitleParserFactory(Path.Companion companion) {
        this.subtitleParserFactory = companion;
        zabu zabuVar = this.delegateFactoryLoader;
        zabuVar.zaa = companion;
        DefaultExtractorsFactory defaultExtractorsFactory = (DefaultExtractorsFactory) zabuVar.zab;
        synchronized (defaultExtractorsFactory) {
            defaultExtractorsFactory.subtitleParserFactory = companion;
        }
        Iterator it = ((HashMap) zabuVar.zad).values().iterator();
        while (it.hasNext()) {
            ((MediaSource$Factory) it.next()).setSubtitleParserFactory(companion);
        }
    }
}
