package androidx.versionedparcelable;

import android.accounts.Account;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.extractor.metadata.id3.GeobFrame;
import androidx.media3.extractor.metadata.id3.InternalFrame;
import androidx.media3.extractor.metadata.id3.MlltFrame;
import androidx.media3.extractor.metadata.id3.PrivFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import androidx.media3.extractor.metadata.id3.UrlLinkFrame;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import androidx.media3.extractor.metadata.mp4.SlowMotionData;
import androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry;
import androidx.media3.extractor.metadata.scte35.PrivateCommand;
import androidx.media3.extractor.metadata.scte35.SpliceInsertCommand;
import androidx.media3.extractor.metadata.scte35.SpliceNullCommand;
import androidx.media3.extractor.metadata.scte35.SpliceScheduleCommand;
import androidx.media3.extractor.metadata.scte35.TimeSignalCommand;
import androidx.media3.extractor.metadata.vorbis.VorbisComment;
import androidx.media3.session.legacy.MediaBrowserCompat$MediaItem;
import androidx.media3.session.legacy.MediaDescriptionCompat;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.MediaSessionCompat$QueueItem;
import androidx.media3.session.legacy.MediaSessionCompat$ResultReceiverWrapper;
import androidx.media3.session.legacy.MediaSessionCompat$Token;
import androidx.media3.session.legacy.ParcelableVolumeInfo;
import androidx.media3.session.legacy.PlaybackStateCompat;
import androidx.media3.session.legacy.RatingCompat;
import coil.ImageLoader$Builder;
import coil.memory.MemoryCache$Key;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.Scope;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new AnonymousClass1(0);
    public final VersionedParcelable mParcel;

    /* renamed from: androidx.versionedparcelable.ParcelImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:110:0x019b  */
        /* JADX WARN: Removed duplicated region for block: B:112:0x01a3  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x01cc  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x01c7  */
        @Override // android.os.Parcelable.Creator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object createFromParcel(Parcel parcel) {
            Bundle bundle;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    return new ParcelImpl(parcel);
                case 1:
                    return new GeobFrame(parcel);
                case 2:
                    return new InternalFrame(parcel);
                case 3:
                    return new MlltFrame(parcel);
                case 4:
                    return new PrivFrame(parcel);
                case OffsetKt.Right /* 5 */:
                    String readString = parcel.readString();
                    readString.getClass();
                    String readString2 = parcel.readString();
                    String[] createStringArray = parcel.createStringArray();
                    createStringArray.getClass();
                    return new TextInformationFrame(readString, readString2, ImmutableList.copyOf(createStringArray));
                case OffsetKt.End /* 6 */:
                    return new UrlLinkFrame(parcel);
                case 7:
                    return new MotionPhotoMetadata(parcel);
                case 8:
                    ArrayList arrayList = new ArrayList();
                    parcel.readList(arrayList, SlowMotionData.Segment.class.getClassLoader());
                    return new SlowMotionData(arrayList);
                case OffsetKt.Start /* 9 */:
                    return new SlowMotionData.Segment(parcel.readInt(), parcel.readLong(), parcel.readLong());
                case OffsetKt.Left /* 10 */:
                    return new SmtaMetadataEntry(parcel);
                case 11:
                    return new PrivateCommand(parcel);
                case 12:
                    return new SpliceInsertCommand(parcel);
                case 13:
                    return new SpliceNullCommand();
                case 14:
                    return new SpliceScheduleCommand(parcel);
                case OffsetKt.Horizontal /* 15 */:
                    return new TimeSignalCommand(parcel.readLong(), parcel.readLong());
                case 16:
                    return new VorbisComment(parcel);
                case 17:
                    return new MediaBrowserCompat$MediaItem(parcel);
                case 18:
                    Object createFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                    MediaDescriptionCompat mediaDescriptionCompat = null;
                    Uri uri = null;
                    if (createFromParcel != null) {
                        MediaDescription mediaDescription = (MediaDescription) createFromParcel;
                        String mediaId = mediaDescription.getMediaId();
                        CharSequence title = mediaDescription.getTitle();
                        CharSequence subtitle = mediaDescription.getSubtitle();
                        CharSequence description = mediaDescription.getDescription();
                        Bitmap iconBitmap = mediaDescription.getIconBitmap();
                        Uri iconUri = mediaDescription.getIconUri();
                        Bundle extras = mediaDescription.getExtras();
                        if (extras != null) {
                            ImageLoader$Builder.ensureClassLoader(extras);
                            try {
                                extras.isEmpty();
                            } catch (BadParcelableException unused) {
                                Log.e("MediaSessionCompat", "Could not unparcel the data.");
                            }
                            if (extras != null) {
                                extras = new Bundle(extras);
                            }
                            if (extras == null) {
                                Uri uri2 = (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI");
                                if (uri2 != null) {
                                    if (extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && extras.size() == 2) {
                                        bundle = null;
                                        uri = uri2;
                                    } else {
                                        extras.remove("android.support.v4.media.description.MEDIA_URI");
                                        extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                                    }
                                }
                                bundle = extras;
                                uri = uri2;
                            } else {
                                bundle = extras;
                            }
                            if (uri == null) {
                                uri = mediaDescription.getMediaUri();
                            }
                            mediaDescriptionCompat = new MediaDescriptionCompat(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                            mediaDescriptionCompat.mDescriptionFwk = mediaDescription;
                        }
                        extras = null;
                        if (extras != null) {
                        }
                        if (extras == null) {
                        }
                        if (uri == null) {
                        }
                        mediaDescriptionCompat = new MediaDescriptionCompat(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                        mediaDescriptionCompat.mDescriptionFwk = mediaDescription;
                    }
                    mediaDescriptionCompat.getClass();
                    return mediaDescriptionCompat;
                case 19:
                    return new MediaMetadataCompat(parcel);
                case 20:
                    return new MediaSessionCompat$QueueItem(parcel);
                case 21:
                    MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper = new MediaSessionCompat$ResultReceiverWrapper();
                    mediaSessionCompat$ResultReceiverWrapper.mResultReceiver = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                    return mediaSessionCompat$ResultReceiverWrapper;
                case 22:
                    Parcelable readParcelable = parcel.readParcelable(null);
                    readParcelable.getClass();
                    return new MediaSessionCompat$Token(readParcelable, null);
                case 23:
                    ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                    parcelableVolumeInfo.volumeType = parcel.readInt();
                    parcelableVolumeInfo.controlType = parcel.readInt();
                    parcelableVolumeInfo.maxVolume = parcel.readInt();
                    parcelableVolumeInfo.currentVolume = parcel.readInt();
                    parcelableVolumeInfo.audioStream = parcel.readInt();
                    return parcelableVolumeInfo;
                case 24:
                    return new PlaybackStateCompat(parcel);
                case 25:
                    return new PlaybackStateCompat.CustomAction(parcel);
                case 26:
                    return new RatingCompat(parcel.readFloat(), parcel.readInt());
                case 27:
                    String readString3 = parcel.readString();
                    Intrinsics.checkNotNull(readString3);
                    int readInt = parcel.readInt();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(readInt);
                    for (int i = 0; i < readInt; i++) {
                        String readString4 = parcel.readString();
                        Intrinsics.checkNotNull(readString4);
                        String readString5 = parcel.readString();
                        Intrinsics.checkNotNull(readString5);
                        linkedHashMap.put(readString4, readString5);
                    }
                    return new MemoryCache$Key(readString3, linkedHashMap);
                case 28:
                    int validateObjectHeader = CloseableKt.validateObjectHeader(parcel);
                    boolean z = false;
                    boolean z2 = false;
                    boolean z3 = false;
                    boolean z4 = false;
                    ArrayList arrayList2 = null;
                    String str = null;
                    Account account = null;
                    String str2 = null;
                    String str3 = null;
                    Bundle bundle2 = null;
                    while (parcel.dataPosition() < validateObjectHeader) {
                        int readInt2 = parcel.readInt();
                        switch ((char) readInt2) {
                            case 1:
                                arrayList2 = CloseableKt.createTypedList(parcel, readInt2, Scope.CREATOR);
                                break;
                            case 2:
                                str = CloseableKt.createString(parcel, readInt2);
                                break;
                            case 3:
                                z = CloseableKt.readBoolean(parcel, readInt2);
                                break;
                            case 4:
                                z2 = CloseableKt.readBoolean(parcel, readInt2);
                                break;
                            case OffsetKt.Right /* 5 */:
                                account = (Account) CloseableKt.createParcelable(parcel, readInt2, Account.CREATOR);
                                break;
                            case OffsetKt.End /* 6 */:
                                str2 = CloseableKt.createString(parcel, readInt2);
                                break;
                            case 7:
                                str3 = CloseableKt.createString(parcel, readInt2);
                                break;
                            case '\b':
                                z3 = CloseableKt.readBoolean(parcel, readInt2);
                                break;
                            case OffsetKt.Start /* 9 */:
                                bundle2 = CloseableKt.createBundle(parcel, readInt2);
                                break;
                            case OffsetKt.Left /* 10 */:
                                z4 = CloseableKt.readBoolean(parcel, readInt2);
                                break;
                            default:
                                CloseableKt.skipUnknownField(parcel, readInt2);
                                break;
                        }
                    }
                    CloseableKt.ensureAtEnd(parcel, validateObjectHeader);
                    return new AuthorizationRequest(arrayList2, str, z, z2, account, str2, str3, z3, bundle2, z4);
                default:
                    int validateObjectHeader2 = CloseableKt.validateObjectHeader(parcel);
                    String str4 = null;
                    String str5 = null;
                    String str6 = null;
                    ArrayList<String> arrayList3 = null;
                    GoogleSignInAccount googleSignInAccount = null;
                    PendingIntent pendingIntent = null;
                    while (parcel.dataPosition() < validateObjectHeader2) {
                        int readInt3 = parcel.readInt();
                        switch ((char) readInt3) {
                            case 1:
                                str4 = CloseableKt.createString(parcel, readInt3);
                                break;
                            case 2:
                                str5 = CloseableKt.createString(parcel, readInt3);
                                break;
                            case 3:
                                str6 = CloseableKt.createString(parcel, readInt3);
                                break;
                            case 4:
                                int readSize = CloseableKt.readSize(parcel, readInt3);
                                int dataPosition = parcel.dataPosition();
                                if (readSize == 0) {
                                    arrayList3 = null;
                                    break;
                                } else {
                                    ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                                    parcel.setDataPosition(dataPosition + readSize);
                                    arrayList3 = createStringArrayList;
                                    break;
                                }
                            case OffsetKt.Right /* 5 */:
                                googleSignInAccount = (GoogleSignInAccount) CloseableKt.createParcelable(parcel, readInt3, GoogleSignInAccount.CREATOR);
                                break;
                            case OffsetKt.End /* 6 */:
                                pendingIntent = (PendingIntent) CloseableKt.createParcelable(parcel, readInt3, PendingIntent.CREATOR);
                                break;
                            default:
                                CloseableKt.skipUnknownField(parcel, readInt3);
                                break;
                        }
                    }
                    CloseableKt.ensureAtEnd(parcel, validateObjectHeader2);
                    return new AuthorizationResult(str4, str5, str6, arrayList3, googleSignInAccount, pendingIntent);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    return new ParcelImpl[i];
                case 1:
                    return new GeobFrame[i];
                case 2:
                    return new InternalFrame[i];
                case 3:
                    return new MlltFrame[i];
                case 4:
                    return new PrivFrame[i];
                case OffsetKt.Right /* 5 */:
                    return new TextInformationFrame[i];
                case OffsetKt.End /* 6 */:
                    return new UrlLinkFrame[i];
                case 7:
                    return new MotionPhotoMetadata[i];
                case 8:
                    return new SlowMotionData[i];
                case OffsetKt.Start /* 9 */:
                    return new SlowMotionData.Segment[i];
                case OffsetKt.Left /* 10 */:
                    return new SmtaMetadataEntry[i];
                case 11:
                    return new PrivateCommand[i];
                case 12:
                    return new SpliceInsertCommand[i];
                case 13:
                    return new SpliceNullCommand[i];
                case 14:
                    return new SpliceScheduleCommand[i];
                case OffsetKt.Horizontal /* 15 */:
                    return new TimeSignalCommand[i];
                case 16:
                    return new VorbisComment[i];
                case 17:
                    return new MediaBrowserCompat$MediaItem[i];
                case 18:
                    return new MediaDescriptionCompat[i];
                case 19:
                    return new MediaMetadataCompat[i];
                case 20:
                    return new MediaSessionCompat$QueueItem[i];
                case 21:
                    return new MediaSessionCompat$ResultReceiverWrapper[i];
                case 22:
                    return new MediaSessionCompat$Token[i];
                case 23:
                    return new ParcelableVolumeInfo[i];
                case 24:
                    return new PlaybackStateCompat[i];
                case 25:
                    return new PlaybackStateCompat.CustomAction[i];
                case 26:
                    return new RatingCompat[i];
                case 27:
                    return new MemoryCache$Key[i];
                case 28:
                    return new AuthorizationRequest[i];
                default:
                    return new AuthorizationResult[i];
            }
        }
    }

    public ParcelImpl(VersionedParcelable versionedParcelable) {
        this.mParcel = versionedParcelable;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new VersionedParcelParcel(parcel).writeVersionedParcelable$1(this.mParcel);
    }

    public ParcelImpl(Parcel parcel) {
        this.mParcel = new VersionedParcelParcel(parcel).readVersionedParcelable();
    }
}
