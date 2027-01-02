package androidx.media3.session;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.common.BundleListRetriever;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaSessionLegacyStub;
import androidx.media3.session.legacy.MediaDescriptionCompat;
import coil.ImageLoader$Builder;
import com.google.android.gms.tasks.zzi;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ImmediateFuture;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaNotificationManager$$ExternalSyntheticLambda1 implements ListenerSet.Event, MediaControllerImplBase.RemoteSessionTask, MediaSessionLegacyStub.SessionTask {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ int f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ MediaNotificationManager$$ExternalSyntheticLambda1(int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2) {
        this.$r8$classId = 1;
        this.f$1 = i;
        this.f$0 = positionInfo;
        this.f$2 = positionInfo2;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        Player.Listener listener = (Player.Listener) obj;
        int i = this.f$1;
        listener.onPositionDiscontinuity(i);
        listener.onPositionDiscontinuity(i, (Player.PositionInfo) this.f$0, (Player.PositionInfo) this.f$2);
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public void run(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        byte[] bArr;
        MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.f$0;
        mediaSessionLegacyStub.getClass();
        MediaDescriptionCompat mediaDescriptionCompat = (MediaDescriptionCompat) this.f$2;
        if (TextUtils.isEmpty(mediaDescriptionCompat.mMediaId)) {
            Log.w("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = LegacyConversions.$r8$clinit;
        MediaItem.ClippingConfiguration.Builder builder = new MediaItem.ClippingConfiguration.Builder();
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
        Collections.emptyList();
        MediaItem.LiveConfiguration.Builder builder2 = new MediaItem.LiveConfiguration.Builder();
        MediaItem.RequestMetadata requestMetadata = MediaItem.RequestMetadata.EMPTY;
        String str = mediaDescriptionCompat.mMediaId;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder();
        imageLoader$Builder.applicationContext = mediaDescriptionCompat.mMediaUri;
        MediaItem.RequestMetadata requestMetadata2 = new MediaItem.RequestMetadata(imageLoader$Builder);
        MediaMetadata.Builder builder3 = new MediaMetadata.Builder();
        builder3.subtitle = mediaDescriptionCompat.mSubtitle;
        builder3.description = mediaDescriptionCompat.mDescription;
        builder3.artworkUri = mediaDescriptionCompat.mIconUri;
        builder3.userRating = LegacyConversions.convertToRating(null);
        int i2 = 3;
        Bitmap bitmap = mediaDescriptionCompat.mIcon;
        if (bitmap != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    bArr = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } finally {
                }
            } catch (IOException e) {
                Log.w("LegacyConversions", "Failed to convert iconBitmap to artworkData", e);
                bArr = null;
            }
            builder3.setArtworkData(bArr, 3);
        }
        Bundle bundle = mediaDescriptionCompat.mExtras;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            long j = bundle2.getLong("android.media.extra.BT_FOLDER_TYPE");
            if (j != 0) {
                if (j == 1) {
                    i2 = 1;
                } else if (j == 2) {
                    i2 = 2;
                } else if (j != 3) {
                    if (j == 4) {
                        i2 = 4;
                    } else if (j == 5) {
                        i2 = 5;
                    } else if (j == 6) {
                        i2 = 6;
                    }
                }
                builder3.folderType = Integer.valueOf(i2);
                bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            builder3.folderType = Integer.valueOf(i2);
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        builder3.isBrowsable = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            builder3.mediaType = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            builder3.supportedCommands = ImmutableList.copyOf((Collection) ImmutableList.copyOf((Collection) stringArrayList));
        }
        CharSequence charSequence = mediaDescriptionCompat.mTitle;
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            builder3.title = charSequence;
        } else {
            builder3.title = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            builder3.displayTitle = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            builder3.extras = bundle2;
        }
        builder3.isPlayable = Boolean.TRUE;
        ImmediateFuture onAddMediaItemsOnHandler = mediaSessionLegacyStub.sessionImpl.onAddMediaItemsOnHandler(mediaSession$ControllerInfo, ImmutableList.of((Object) new MediaItem(str2, new MediaItem.ClippingProperties(builder), null, new MediaItem.LiveConfiguration(builder2), new MediaMetadata(builder3), requestMetadata2)));
        onAddMediaItemsOnHandler.addListener(new zzi(onAddMediaItemsOnHandler, 1, new Splitter(mediaSessionLegacyStub, mediaSession$ControllerInfo, this.f$1)), DirectExecutor.INSTANCE);
    }

    public /* synthetic */ MediaNotificationManager$$ExternalSyntheticLambda1(MediaSessionLegacyStub mediaSessionLegacyStub, MediaDescriptionCompat mediaDescriptionCompat, int i) {
        this.$r8$classId = 4;
        this.f$0 = mediaSessionLegacyStub;
        this.f$2 = mediaDescriptionCompat;
        this.f$1 = i;
    }

    public /* synthetic */ MediaNotificationManager$$ExternalSyntheticLambda1(Object obj, int i, Object obj2, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = i;
        this.f$2 = obj2;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i) {
        switch (this.$r8$classId) {
            case 2:
                MediaControllerImplBase mediaControllerImplBase = (MediaControllerImplBase) this.f$0;
                mediaControllerImplBase.getClass();
                ImmutableList.Builder builder = ImmutableList.builder();
                int i2 = 0;
                while (true) {
                    List list = (List) this.f$2;
                    if (i2 < list.size()) {
                        builder.add(((MediaItem) list.get(i2)).toBundle(true));
                        i2++;
                    } else {
                        iMediaSession.addMediaItemsWithIndex(mediaControllerImplBase.controllerStub, i, this.f$1, new BundleListRetriever(builder.build()));
                        break;
                    }
                }
            default:
                MediaControllerImplBase mediaControllerImplBase2 = (MediaControllerImplBase) this.f$0;
                SessionToken sessionToken = mediaControllerImplBase2.connectedToken;
                sessionToken.getClass();
                int i3 = sessionToken.impl.interfaceVersion;
                int i4 = this.f$1;
                MediaItem mediaItem = (MediaItem) this.f$2;
                MediaControllerStub mediaControllerStub = mediaControllerImplBase2.controllerStub;
                if (i3 >= 2) {
                    iMediaSession.replaceMediaItem(mediaControllerStub, i, i4, mediaItem.toBundle(true));
                    break;
                } else {
                    iMediaSession.addMediaItemWithIndex(mediaControllerStub, i, i4 + 1, mediaItem.toBundle(true));
                    iMediaSession.removeMediaItem(mediaControllerStub, i, i4);
                    break;
                }
        }
    }
}
