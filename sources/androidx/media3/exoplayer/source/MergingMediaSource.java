package androidx.media3.exoplayer.source;

import androidx.collection.internal.Lock;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.google.common.collect.MultimapBuilder$1;
import com.google.common.collect.RegularImmutableList;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import kotlin.io.FileSystemException;

/* loaded from: classes.dex */
public final class MergingMediaSource extends CompositeMediaSource {
    public static final MediaItem PLACEHOLDER_MEDIA_ITEM;
    public final Lock compositeSequenceableLoaderFactory;
    public final ArrayList mediaPeriods;
    public final BaseMediaSource[] mediaSources;
    public FileSystemException mergeError;
    public final ArrayList pendingTimelineSources;
    public int periodCount;
    public long[][] periodTimeOffsetsUs;
    public final Timeline[] timelines;

    public final class MediaPeriodAndId {
        public final MediaPeriod mediaPeriod;
        public final MediaSource$MediaPeriodId mediaPeriodId;

        public MediaPeriodAndId(MediaSource$MediaPeriodId mediaSource$MediaPeriodId, MediaPeriod mediaPeriod) {
            this.mediaPeriodId = mediaSource$MediaPeriodId;
            this.mediaPeriod = mediaPeriod;
        }
    }

    static {
        MediaItem.ClippingConfiguration.Builder builder = new MediaItem.ClippingConfiguration.Builder();
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
        Collections.emptyList();
        RegularImmutableList regularImmutableList2 = RegularImmutableList.EMPTY;
        MediaItem.LiveConfiguration.Builder builder2 = new MediaItem.LiveConfiguration.Builder();
        PLACEHOLDER_MEDIA_ITEM = new MediaItem("MergingMediaSource", new MediaItem.ClippingProperties(builder), null, new MediaItem.LiveConfiguration(builder2), MediaMetadata.EMPTY, MediaItem.RequestMetadata.EMPTY);
    }

    public MergingMediaSource(BaseMediaSource... baseMediaSourceArr) {
        Lock lock = new Lock(28, false);
        this.mediaSources = baseMediaSourceArr;
        this.compositeSequenceableLoaderFactory = lock;
        this.pendingTimelineSources = new ArrayList(Arrays.asList(baseMediaSourceArr));
        this.periodCount = -1;
        this.mediaPeriods = new ArrayList(baseMediaSourceArr.length);
        for (int i = 0; i < baseMediaSourceArr.length; i++) {
            this.mediaPeriods.add(new ArrayList());
        }
        this.timelines = new Timeline[baseMediaSourceArr.length];
        this.periodTimeOffsetsUs = new long[0][];
        new HashMap();
        Maps.checkNonnegative("expectedKeys", 8);
        new MultimapBuilder$1(7).arrayListValues().build();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final boolean canUpdateMediaItem(MediaItem mediaItem) {
        BaseMediaSource[] baseMediaSourceArr = this.mediaSources;
        return baseMediaSourceArr.length > 0 && baseMediaSourceArr[0].canUpdateMediaItem(mediaItem);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final MediaPeriod createPeriod(MediaSource$MediaPeriodId mediaSource$MediaPeriodId, DefaultAllocator defaultAllocator, long j) {
        BaseMediaSource[] baseMediaSourceArr = this.mediaSources;
        int length = baseMediaSourceArr.length;
        MediaPeriod[] mediaPeriodArr = new MediaPeriod[length];
        Timeline[] timelineArr = this.timelines;
        int indexOfPeriod = timelineArr[0].getIndexOfPeriod(mediaSource$MediaPeriodId.periodUid);
        for (int i = 0; i < length; i++) {
            MediaSource$MediaPeriodId copyWithPeriodUid = mediaSource$MediaPeriodId.copyWithPeriodUid(timelineArr[i].getUidOfPeriod(indexOfPeriod));
            mediaPeriodArr[i] = baseMediaSourceArr[i].createPeriod(copyWithPeriodUid, defaultAllocator, j - this.periodTimeOffsetsUs[indexOfPeriod][i]);
            ((List) this.mediaPeriods.get(i)).add(new MediaPeriodAndId(copyWithPeriodUid, mediaPeriodArr[i]));
        }
        return new MergingMediaPeriod(this.compositeSequenceableLoaderFactory, this.periodTimeOffsetsUs[indexOfPeriod], mediaPeriodArr);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final MediaItem getMediaItem() {
        BaseMediaSource[] baseMediaSourceArr = this.mediaSources;
        return baseMediaSourceArr.length > 0 ? baseMediaSourceArr[0].getMediaItem() : PLACEHOLDER_MEDIA_ITEM;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    public final MediaSource$MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(Object obj, MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
        ArrayList arrayList = this.mediaPeriods;
        List list = (List) arrayList.get(((Integer) obj).intValue());
        for (int i = 0; i < list.size(); i++) {
            if (((MediaPeriodAndId) list.get(i)).mediaPeriodId.equals(mediaSource$MediaPeriodId)) {
                return ((MediaPeriodAndId) ((List) arrayList.get(0)).get(i)).mediaPeriodId;
            }
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public final void maybeThrowSourceInfoRefreshError() {
        FileSystemException fileSystemException = this.mergeError;
        if (fileSystemException != null) {
            throw fileSystemException;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    public final void onChildSourceInfoRefreshed(Object obj, BaseMediaSource baseMediaSource, Timeline timeline) {
        Integer num = (Integer) obj;
        if (this.mergeError != null) {
            return;
        }
        if (this.periodCount == -1) {
            this.periodCount = timeline.getPeriodCount();
        } else if (timeline.getPeriodCount() != this.periodCount) {
            this.mergeError = new FileSystemException();
            return;
        }
        int length = this.periodTimeOffsetsUs.length;
        Timeline[] timelineArr = this.timelines;
        if (length == 0) {
            this.periodTimeOffsetsUs = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.periodCount, timelineArr.length);
        }
        ArrayList arrayList = this.pendingTimelineSources;
        arrayList.remove(baseMediaSource);
        timelineArr[num.intValue()] = timeline;
        if (arrayList.isEmpty()) {
            refreshSourceInfo(timelineArr[0]);
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void prepareSourceInternal(TransferListener transferListener) {
        this.mediaTransferListener = transferListener;
        this.eventHandler = Util.createHandlerForCurrentLooper(null);
        int i = 0;
        while (true) {
            BaseMediaSource[] baseMediaSourceArr = this.mediaSources;
            if (i >= baseMediaSourceArr.length) {
                return;
            }
            prepareChildSource(Integer.valueOf(i), baseMediaSourceArr[i]);
            i++;
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void releasePeriod(MediaPeriod mediaPeriod) {
        MergingMediaPeriod mergingMediaPeriod = (MergingMediaPeriod) mediaPeriod;
        int i = 0;
        while (true) {
            BaseMediaSource[] baseMediaSourceArr = this.mediaSources;
            if (i >= baseMediaSourceArr.length) {
                return;
            }
            List list = (List) this.mediaPeriods.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((MediaPeriodAndId) list.get(i2)).mediaPeriod.equals(mediaPeriod)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            BaseMediaSource baseMediaSource = baseMediaSourceArr[i];
            MediaPeriod mediaPeriod2 = mergingMediaPeriod.periods[i];
            if (mediaPeriod2 instanceof TimeOffsetMediaPeriod) {
                mediaPeriod2 = ((TimeOffsetMediaPeriod) mediaPeriod2).mediaPeriod;
            }
            baseMediaSource.releasePeriod(mediaPeriod2);
            i++;
        }
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public final void releaseSourceInternal() {
        super.releaseSourceInternal();
        Arrays.fill(this.timelines, (Object) null);
        this.periodCount = -1;
        this.mergeError = null;
        ArrayList arrayList = this.pendingTimelineSources;
        arrayList.clear();
        Collections.addAll(arrayList, this.mediaSources);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void updateMediaItem(MediaItem mediaItem) {
        this.mediaSources[0].updateMediaItem(mediaItem);
    }
}
