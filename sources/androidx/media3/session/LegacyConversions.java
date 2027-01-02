package androidx.media3.session;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.HeartRating;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PercentageRating;
import androidx.media3.common.Rating;
import androidx.media3.common.StarRating;
import androidx.media3.common.ThumbRating;
import androidx.media3.session.legacy.AudioAttributesCompat;
import androidx.media3.session.legacy.MediaBrowserCompat$MediaItem;
import androidx.media3.session.legacy.MediaDescriptionCompat;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.RatingCompat;
import coil.request.RequestService;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public abstract class LegacyConversions {
    public static final /* synthetic */ int $r8$clinit = 0;

    static {
        int i = ImmutableSet.$r8$clinit;
        Object[] objArr = new Object[32];
        objArr[0] = "android.media.metadata.TITLE";
        objArr[1] = "android.media.metadata.ARTIST";
        objArr[2] = "android.media.metadata.DURATION";
        objArr[3] = "android.media.metadata.ALBUM";
        objArr[4] = "android.media.metadata.AUTHOR";
        objArr[5] = "android.media.metadata.WRITER";
        System.arraycopy(new String[]{"android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"}, 0, objArr, 6, 26);
        ImmutableSet.construct(32, objArr);
    }

    public static MediaBrowserCompat$MediaItem convertToBrowserItem(MediaItem mediaItem, Bitmap bitmap) {
        MediaDescriptionCompat convertToMediaDescriptionCompat = convertToMediaDescriptionCompat(mediaItem, bitmap);
        MediaMetadata mediaMetadata = mediaItem.mediaMetadata;
        Boolean bool = mediaMetadata.isBrowsable;
        int i = (bool == null || !bool.booleanValue()) ? 0 : 1;
        Boolean bool2 = mediaMetadata.isPlayable;
        if (bool2 != null && bool2.booleanValue()) {
            i |= 2;
        }
        return new MediaBrowserCompat$MediaItem(convertToMediaDescriptionCompat, i);
    }

    public static long convertToExtraBtFolderType(int i) {
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case OffsetKt.Right /* 5 */:
                return 5L;
            case OffsetKt.End /* 6 */:
                return 6L;
            default:
                throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("Unrecognized FolderType: ", i));
        }
    }

    public static int convertToLegacyErrorCode(int i) {
        if (i == -110) {
            return 8;
        }
        if (i == -109) {
            return 11;
        }
        if (i == -6) {
            return 2;
        }
        if (i == -2) {
            return 1;
        }
        if (i == 1) {
            return 10;
        }
        switch (i) {
            case -107:
                return 9;
            case -106:
                return 7;
            case -105:
                return 6;
            case -104:
                return 5;
            case -103:
                return 4;
            case -102:
                return 3;
            default:
                return 0;
        }
    }

    public static MediaLibraryService$LibraryParams convertToLibraryParams(Context context, Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        try {
            bundle.setClassLoader(context.getClassLoader());
            int i = bundle.getInt("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS", -1);
            if (i >= 0) {
                bundle.remove("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS");
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                bundle.putBoolean("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY", z);
            }
            Bundle bundle2 = Bundle.EMPTY;
            return new MediaLibraryService$LibraryParams(bundle, bundle.getBoolean("android.service.media.extra.RECENT"), bundle.getBoolean("android.service.media.extra.OFFLINE"), bundle.getBoolean("android.service.media.extra.SUGGESTED"));
        } catch (Exception unused) {
            Bundle bundle3 = Bundle.EMPTY;
            return new MediaLibraryService$LibraryParams(bundle, false, false, false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static MediaDescriptionCompat convertToMediaDescriptionCompat(MediaItem mediaItem, Bitmap bitmap) {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        Bundle bundle;
        char c;
        CharSequence charSequence4;
        String str = mediaItem.mediaId.equals("") ? null : mediaItem.mediaId;
        Bitmap bitmap2 = bitmap != null ? bitmap : null;
        MediaMetadata mediaMetadata = mediaItem.mediaMetadata;
        Bundle bundle2 = mediaMetadata.extras;
        if (bundle2 != null) {
            bundle2 = new Bundle(bundle2);
        }
        Integer num = mediaMetadata.folderType;
        boolean z = (num == null || num.intValue() == -1) ? false : true;
        Integer num2 = mediaMetadata.mediaType;
        boolean z2 = num2 != null;
        if (z || z2) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            if (z) {
                num.getClass();
                bundle2.putLong("android.media.extra.BT_FOLDER_TYPE", convertToExtraBtFolderType(num.intValue()));
            }
            if (z2) {
                num2.getClass();
                bundle2.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num2.intValue());
            }
        }
        ImmutableList immutableList = mediaMetadata.supportedCommands;
        if (!immutableList.isEmpty()) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(immutableList));
        }
        CharSequence charSequence5 = mediaMetadata.title;
        CharSequence charSequence6 = mediaMetadata.displayTitle;
        if (charSequence6 != null) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putCharSequence("androidx.media3.mediadescriptioncompat.title", charSequence5);
            CharSequence charSequence7 = mediaMetadata.subtitle;
            charSequence = mediaMetadata.description;
            bundle = bundle2;
            charSequence2 = charSequence6;
            charSequence3 = charSequence7;
        } else {
            CharSequence[] charSequenceArr = new CharSequence[3];
            int i = 0;
            int i2 = 0;
            for (int i3 = 3; i < i3; i3 = 3) {
                String[] strArr = MediaMetadataCompat.PREFERRED_DESCRIPTION_ORDER;
                if (i2 < strArr.length) {
                    int i4 = i2 + 1;
                    String str2 = strArr[i2];
                    str2.getClass();
                    switch (str2.hashCode()) {
                        case -1853648227:
                            if (str2.equals("android.media.metadata.ARTIST")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1224124471:
                            if (str2.equals("android.media.metadata.WRITER")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1684534006:
                            if (str2.equals("android.media.metadata.COMPOSER")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1879671865:
                            if (str2.equals("android.media.metadata.ALBUM")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1897146402:
                            if (str2.equals("android.media.metadata.TITLE")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1965214221:
                            if (str2.equals("android.media.metadata.ALBUM_ARTIST")) {
                                c = 5;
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
                            charSequence4 = mediaMetadata.artist;
                            break;
                        case 1:
                            charSequence4 = mediaMetadata.writer;
                            break;
                        case 2:
                            charSequence4 = mediaMetadata.composer;
                            break;
                        case 3:
                            charSequence4 = mediaMetadata.albumTitle;
                            break;
                        case 4:
                            charSequence4 = charSequence5;
                            break;
                        case OffsetKt.Right /* 5 */:
                            charSequence4 = mediaMetadata.albumArtist;
                            break;
                        default:
                            charSequence4 = null;
                            break;
                    }
                    if (!TextUtils.isEmpty(charSequence4)) {
                        charSequenceArr[i] = charSequence4;
                        i++;
                    }
                    i2 = i4;
                } else {
                    CharSequence charSequence8 = charSequenceArr[0];
                    CharSequence charSequence9 = charSequenceArr[1];
                    charSequence = charSequenceArr[2];
                    charSequence2 = charSequence8;
                    charSequence3 = charSequence9;
                    bundle = bundle2;
                }
            }
            CharSequence charSequence82 = charSequenceArr[0];
            CharSequence charSequence92 = charSequenceArr[1];
            charSequence = charSequenceArr[2];
            charSequence2 = charSequence82;
            charSequence3 = charSequence92;
            bundle = bundle2;
        }
        return new MediaDescriptionCompat(str, charSequence2, charSequence3, charSequence, bitmap2, mediaMetadata.artworkUri, bundle, mediaItem.requestMetadata.mediaUri);
    }

    public static MediaMetadataCompat convertToMediaMetadataCompat(MediaMetadata mediaMetadata, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        RequestService requestService = new RequestService(1);
        requestService.putString("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = mediaMetadata.title;
        if (charSequence != null) {
            requestService.putText("android.media.metadata.TITLE", charSequence);
        }
        CharSequence charSequence2 = mediaMetadata.displayTitle;
        if (charSequence2 != null) {
            requestService.putText("android.media.metadata.DISPLAY_TITLE", charSequence2);
        }
        CharSequence charSequence3 = mediaMetadata.subtitle;
        if (charSequence3 != null) {
            requestService.putText("android.media.metadata.DISPLAY_SUBTITLE", charSequence3);
        }
        CharSequence charSequence4 = mediaMetadata.description;
        if (charSequence4 != null) {
            requestService.putText("android.media.metadata.DISPLAY_DESCRIPTION", charSequence4);
        }
        CharSequence charSequence5 = mediaMetadata.artist;
        if (charSequence5 != null) {
            requestService.putText("android.media.metadata.ARTIST", charSequence5);
        }
        CharSequence charSequence6 = mediaMetadata.albumTitle;
        if (charSequence6 != null) {
            requestService.putText("android.media.metadata.ALBUM", charSequence6);
        }
        CharSequence charSequence7 = mediaMetadata.albumArtist;
        if (charSequence7 != null) {
            requestService.putText("android.media.metadata.ALBUM_ARTIST", charSequence7);
        }
        if (mediaMetadata.recordingYear != null) {
            requestService.putLong(r4.intValue(), "android.media.metadata.YEAR");
        }
        if (uri != null) {
            requestService.putString("android.media.metadata.MEDIA_URI", uri.toString());
        }
        Uri uri2 = mediaMetadata.artworkUri;
        if (uri2 != null) {
            requestService.putString("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            requestService.putString("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            requestService.putString("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            requestService.putBitmap(bitmap, "android.media.metadata.DISPLAY_ICON");
            requestService.putBitmap(bitmap, "android.media.metadata.ALBUM_ART");
        }
        Integer num = mediaMetadata.folderType;
        if (num != null && num.intValue() != -1) {
            requestService.putLong(convertToExtraBtFolderType(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = mediaMetadata.durationMs) != null) {
            j = l.longValue();
        }
        if (j != -9223372036854775807L) {
            requestService.putLong(j, "android.media.metadata.DURATION");
        }
        RatingCompat convertToRatingCompat = convertToRatingCompat(mediaMetadata.userRating);
        if (convertToRatingCompat != null) {
            requestService.putRating("android.media.metadata.USER_RATING", convertToRatingCompat);
        }
        RatingCompat convertToRatingCompat2 = convertToRatingCompat(mediaMetadata.overallRating);
        if (convertToRatingCompat2 != null) {
            requestService.putRating("android.media.metadata.RATING", convertToRatingCompat2);
        }
        if (mediaMetadata.mediaType != null) {
            requestService.putLong(r4.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        Bundle bundle = mediaMetadata.extras;
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    requestService.putText(str2, (CharSequence) obj);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    requestService.putLong(((Number) obj).longValue(), str2);
                }
            }
        }
        return new MediaMetadataCompat((Bundle) requestService.systemCallbacks);
    }

    public static Rating convertToRating(RatingCompat ratingCompat) {
        if (ratingCompat == null) {
            return null;
        }
        boolean z = false;
        float f = ratingCompat.mRatingValue;
        int i = ratingCompat.mRatingStyle;
        switch (i) {
            case 1:
                if (!ratingCompat.isRated()) {
                    break;
                } else {
                    if (i == 1) {
                        z = f == 1.0f;
                    }
                    break;
                }
            case 2:
                if (!ratingCompat.isRated()) {
                    break;
                } else {
                    if (i == 2) {
                        z = f == 1.0f;
                    }
                    break;
                }
            case 3:
                if (!ratingCompat.isRated()) {
                    break;
                } else {
                    break;
                }
            case 4:
                if (!ratingCompat.isRated()) {
                    break;
                } else {
                    break;
                }
            case OffsetKt.Right /* 5 */:
                if (!ratingCompat.isRated()) {
                    break;
                } else {
                    break;
                }
            case OffsetKt.End /* 6 */:
                if (!ratingCompat.isRated()) {
                    break;
                } else {
                    if (i != 6 || !ratingCompat.isRated()) {
                        f = -1.0f;
                    }
                    break;
                }
        }
        return null;
    }

    public static RatingCompat convertToRatingCompat(Rating rating) {
        if (rating == null) {
            return null;
        }
        int ratingCompatStyle = getRatingCompatStyle(rating);
        if (!rating.isRated()) {
            switch (ratingCompatStyle) {
                case 1:
                case 2:
                case 3:
                case 4:
                case OffsetKt.Right /* 5 */:
                case OffsetKt.End /* 6 */:
                    return new RatingCompat(-1.0f, ratingCompatStyle);
                default:
                    return null;
            }
        }
        switch (ratingCompatStyle) {
            case 1:
                return new RatingCompat(((HeartRating) rating).isHeart ? 1.0f : 0.0f, 1);
            case 2:
                return new RatingCompat(((ThumbRating) rating).isThumbsUp ? 1.0f : 0.0f, 2);
            case 3:
            case 4:
            case OffsetKt.Right /* 5 */:
                return RatingCompat.newStarRating(((StarRating) rating).starRating, ratingCompatStyle);
            case OffsetKt.End /* 6 */:
                return RatingCompat.newPercentageRating(((PercentageRating) rating).percent);
            default:
                return null;
        }
    }

    public static void getFutureResult(ListenableFuture listenableFuture) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        long j = 3000;
        while (true) {
            try {
                try {
                    listenableFuture.get(j, TimeUnit.MILLISECONDS);
                    if (z) {
                        return;
                    } else {
                        return;
                    }
                } catch (InterruptedException unused) {
                    z = true;
                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    if (elapsedRealtime2 >= 3000) {
                        throw new TimeoutException();
                    }
                    j = 3000 - elapsedRealtime2;
                }
            } finally {
                if (z) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public static int getLegacyStreamType(AudioAttributes audioAttributes) {
        int i = 1;
        int i2 = AudioAttributesCompat.$r8$clinit;
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        builder.setContentType(audioAttributes.contentType);
        builder.setFlags(audioAttributes.flags);
        builder.setUsage(audioAttributes.usage);
        android.media.AudioAttributes build = builder.build();
        build.getClass();
        int flags = build.getFlags();
        int usage = build.getUsage();
        if ((flags & 1) != 1) {
            if ((flags & 4) != 4) {
                switch (usage) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    case 1:
                    case 12:
                    case 14:
                    case OffsetKt.Horizontal /* 15 */:
                    case 16:
                    default:
                        i = 3;
                        break;
                    case 2:
                        i = 0;
                        break;
                    case 3:
                        i = 8;
                        break;
                    case 4:
                        i = 4;
                        break;
                    case OffsetKt.Right /* 5 */:
                    case 7:
                    case 8:
                    case OffsetKt.Start /* 9 */:
                    case OffsetKt.Left /* 10 */:
                        i = 5;
                        break;
                    case OffsetKt.End /* 6 */:
                        i = 2;
                        break;
                    case 11:
                        i = 10;
                        break;
                    case 13:
                        break;
                }
            } else {
                i = 6;
            }
        } else {
            i = 7;
        }
        if (i == Integer.MIN_VALUE) {
            return 3;
        }
        return i;
    }

    public static int getRatingCompatStyle(Rating rating) {
        if (rating instanceof HeartRating) {
            return 1;
        }
        if (rating instanceof ThumbRating) {
            return 2;
        }
        if (!(rating instanceof StarRating)) {
            return rating instanceof PercentageRating ? 6 : 0;
        }
        int i = ((StarRating) rating).maxStars;
        int i2 = 3;
        if (i != 3) {
            i2 = 4;
            if (i != 4) {
                i2 = 5;
                if (i != 5) {
                    return 0;
                }
            }
        }
        return i2;
    }
}
