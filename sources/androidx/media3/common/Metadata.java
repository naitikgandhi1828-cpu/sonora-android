package androidx.media3.common;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.os.IResultReceiver;
import android.support.v4.os.IResultReceiver$Stub$Proxy;
import android.support.v4.os.ResultReceiver;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.text.TextRangeKt;
import androidx.fragment.app.BackStackRecordState;
import androidx.fragment.app.BackStackState;
import androidx.fragment.app.FragmentManager$LaunchedFragmentInfo;
import androidx.fragment.app.FragmentManagerState;
import androidx.fragment.app.FragmentState;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Util;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.Mp4LocationData;
import androidx.media3.container.Mp4TimestampData;
import androidx.media3.extractor.metadata.dvbsi.AppInfoTable;
import androidx.media3.extractor.metadata.emsg.EventMessage;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import androidx.media3.extractor.metadata.flac.VorbisComment;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.media3.extractor.metadata.icy.IcyInfo;
import androidx.media3.extractor.metadata.id3.ApicFrame;
import androidx.media3.extractor.metadata.id3.BinaryFrame;
import androidx.media3.extractor.metadata.id3.ChapterFrame;
import androidx.media3.extractor.metadata.id3.ChapterTocFrame;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new AnonymousClass1(0);
    public final Entry[] entries;
    public final long presentationTimeUs;

    /* renamed from: androidx.media3.common.Metadata$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            IResultReceiver iResultReceiver = null;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    return new Metadata(parcel);
                case 1:
                    return new MediaBrowserCompat$MediaItem(parcel);
                case 2:
                    Object createFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                    if (createFromParcel == null) {
                        return null;
                    }
                    MediaDescription mediaDescription = (MediaDescription) createFromParcel;
                    String mediaId = MediaDescriptionCompat.Api21Impl.getMediaId(mediaDescription);
                    CharSequence title = MediaDescriptionCompat.Api21Impl.getTitle(mediaDescription);
                    CharSequence subtitle = MediaDescriptionCompat.Api21Impl.getSubtitle(mediaDescription);
                    CharSequence description = MediaDescriptionCompat.Api21Impl.getDescription(mediaDescription);
                    Bitmap iconBitmap = MediaDescriptionCompat.Api21Impl.getIconBitmap(mediaDescription);
                    Uri iconUri = MediaDescriptionCompat.Api21Impl.getIconUri(mediaDescription);
                    Bundle extras = MediaDescriptionCompat.Api21Impl.getExtras(mediaDescription);
                    if (extras != null) {
                        extras = TextRangeKt.unparcelWithClassLoader(extras);
                    }
                    Uri uri = extras != null ? (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
                    if (uri != null) {
                        if (extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && extras.size() == 2) {
                            extras = null;
                        } else {
                            extras.remove("android.support.v4.media.description.MEDIA_URI");
                            extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                        }
                    }
                    MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(mediaId, title, subtitle, description, iconBitmap, iconUri, extras, uri != null ? uri : MediaDescriptionCompat.Api23Impl.getMediaUri(mediaDescription));
                    mediaDescriptionCompat.mDescriptionFwk = mediaDescription;
                    return mediaDescriptionCompat;
                case 3:
                    return new MediaMetadataCompat(parcel);
                case 4:
                    return new RatingCompat(parcel.readFloat(), parcel.readInt());
                case OffsetKt.Right /* 5 */:
                    ResultReceiver resultReceiver = new ResultReceiver();
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    int i = ResultReceiver.MyResultReceiver.$r8$clinit;
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(IResultReceiver.DESCRIPTOR);
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof IResultReceiver)) {
                            IResultReceiver$Stub$Proxy iResultReceiver$Stub$Proxy = new IResultReceiver$Stub$Proxy();
                            iResultReceiver$Stub$Proxy.mRemote = readStrongBinder;
                            iResultReceiver = iResultReceiver$Stub$Proxy;
                        } else {
                            iResultReceiver = (IResultReceiver) queryLocalInterface;
                        }
                    }
                    resultReceiver.mReceiver = iResultReceiver;
                    return resultReceiver;
                case OffsetKt.End /* 6 */:
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new ActivityResult(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                case 7:
                    Intrinsics.checkNotNullParameter(parcel, "inParcel");
                    Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                    Intrinsics.checkNotNull(readParcelable);
                    return new IntentSenderRequest((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
                case 8:
                    return new BackStackRecordState(parcel);
                case OffsetKt.Start /* 9 */:
                    return new BackStackState(parcel);
                case OffsetKt.Left /* 10 */:
                    FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = new FragmentManager$LaunchedFragmentInfo();
                    fragmentManager$LaunchedFragmentInfo.mWho = parcel.readString();
                    fragmentManager$LaunchedFragmentInfo.mRequestCode = parcel.readInt();
                    return fragmentManager$LaunchedFragmentInfo;
                case 11:
                    FragmentManagerState fragmentManagerState = new FragmentManagerState();
                    fragmentManagerState.mPrimaryNavActiveWho = null;
                    fragmentManagerState.mBackStackStateKeys = new ArrayList();
                    fragmentManagerState.mBackStackStates = new ArrayList();
                    fragmentManagerState.mActive = parcel.createStringArrayList();
                    fragmentManagerState.mAdded = parcel.createStringArrayList();
                    fragmentManagerState.mBackStack = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
                    fragmentManagerState.mBackStackIndex = parcel.readInt();
                    fragmentManagerState.mPrimaryNavActiveWho = parcel.readString();
                    fragmentManagerState.mBackStackStateKeys = parcel.createStringArrayList();
                    fragmentManagerState.mBackStackStates = parcel.createTypedArrayList(BackStackState.CREATOR);
                    fragmentManagerState.mLaunchedFragments = parcel.createTypedArrayList(FragmentManager$LaunchedFragmentInfo.CREATOR);
                    return fragmentManagerState;
                case 12:
                    return new FragmentState(parcel);
                case 13:
                    return new DrmInitData(parcel);
                case 14:
                    return new DrmInitData.SchemeData(parcel);
                case OffsetKt.Horizontal /* 15 */:
                    return new StreamKey(parcel);
                case 16:
                    return new MdtaMetadataEntry(parcel);
                case 17:
                    return new Mp4LocationData(parcel);
                case 18:
                    return new Mp4TimestampData(parcel);
                case 19:
                    String readString = parcel.readString();
                    readString.getClass();
                    return new AppInfoTable(readString, parcel.readInt());
                case 20:
                    return new EventMessage(parcel);
                case 21:
                    return new PictureFrame(parcel);
                case 22:
                    return new VorbisComment(parcel);
                case 23:
                    return new IcyHeaders(parcel);
                case 24:
                    return new IcyInfo(parcel);
                case 25:
                    return new ApicFrame(parcel);
                case 26:
                    return new BinaryFrame(parcel);
                case 27:
                    return new ChapterFrame(parcel);
                case 28:
                    return new ChapterTocFrame(parcel);
                default:
                    return new CommentFrame(parcel);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    return new Metadata[i];
                case 1:
                    return new MediaBrowserCompat$MediaItem[i];
                case 2:
                    return new MediaDescriptionCompat[i];
                case 3:
                    return new MediaMetadataCompat[i];
                case 4:
                    return new RatingCompat[i];
                case OffsetKt.Right /* 5 */:
                    return new ResultReceiver[i];
                case OffsetKt.End /* 6 */:
                    return new ActivityResult[i];
                case 7:
                    return new IntentSenderRequest[i];
                case 8:
                    return new BackStackRecordState[i];
                case OffsetKt.Start /* 9 */:
                    return new BackStackState[i];
                case OffsetKt.Left /* 10 */:
                    return new FragmentManager$LaunchedFragmentInfo[i];
                case 11:
                    return new FragmentManagerState[i];
                case 12:
                    return new FragmentState[i];
                case 13:
                    return new DrmInitData[i];
                case 14:
                    return new DrmInitData.SchemeData[i];
                case OffsetKt.Horizontal /* 15 */:
                    return new StreamKey[i];
                case 16:
                    return new MdtaMetadataEntry[i];
                case 17:
                    return new Mp4LocationData[i];
                case 18:
                    return new Mp4TimestampData[i];
                case 19:
                    return new AppInfoTable[i];
                case 20:
                    return new EventMessage[i];
                case 21:
                    return new PictureFrame[i];
                case 22:
                    return new VorbisComment[i];
                case 23:
                    return new IcyHeaders[i];
                case 24:
                    return new IcyInfo[i];
                case 25:
                    return new ApicFrame[i];
                case 26:
                    return new BinaryFrame[i];
                case 27:
                    return new ChapterFrame[i];
                case 28:
                    return new ChapterTocFrame[i];
                default:
                    return new CommentFrame[i];
            }
        }
    }

    public interface Entry extends Parcelable {
        default byte[] getWrappedMetadataBytes() {
            return null;
        }

        default Format getWrappedMetadataFormat() {
            return null;
        }

        default void populateMediaMetadata(MediaMetadata.Builder builder) {
        }
    }

    public Metadata(Entry... entryArr) {
        this(-9223372036854775807L, entryArr);
    }

    public final Metadata copyWithAppendedEntries(Entry... entryArr) {
        if (entryArr.length == 0) {
            return this;
        }
        int i = Util.SDK_INT;
        Entry[] entryArr2 = this.entries;
        Object[] copyOf = Arrays.copyOf(entryArr2, entryArr2.length + entryArr.length);
        System.arraycopy(entryArr, 0, copyOf, entryArr2.length, entryArr.length);
        return new Metadata(this.presentationTimeUs, (Entry[]) copyOf);
    }

    public final Metadata copyWithAppendedEntriesFrom(Metadata metadata) {
        return metadata == null ? this : copyWithAppendedEntries(metadata.entries);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Metadata.class != obj.getClass()) {
            return false;
        }
        Metadata metadata = (Metadata) obj;
        return Arrays.equals(this.entries, metadata.entries) && this.presentationTimeUs == metadata.presentationTimeUs;
    }

    public final int hashCode() {
        return CloseableKt.hashCode(this.presentationTimeUs) + (Arrays.hashCode(this.entries) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.entries));
        long j = this.presentationTimeUs;
        if (j == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Entry[] entryArr = this.entries;
        parcel.writeInt(entryArr.length);
        for (Entry entry : entryArr) {
            parcel.writeParcelable(entry, 0);
        }
        parcel.writeLong(this.presentationTimeUs);
    }

    public Metadata(long j, Entry... entryArr) {
        this.presentationTimeUs = j;
        this.entries = entryArr;
    }

    public Metadata(List list) {
        this((Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(Parcel parcel) {
        this.entries = new Entry[parcel.readInt()];
        int i = 0;
        while (true) {
            Entry[] entryArr = this.entries;
            if (i < entryArr.length) {
                entryArr[i] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
                i++;
            } else {
                this.presentationTimeUs = parcel.readLong();
                return;
            }
        }
    }
}
