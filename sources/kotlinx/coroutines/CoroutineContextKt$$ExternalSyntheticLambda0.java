package kotlinx.coroutines;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.saveable.SaveableHolder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.drive.DriveItem;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.ArtistGroup;
import com.sonora.player.library.FolderNode;
import com.sonora.player.library.GenreGroup;
import com.sonora.player.library.Playlist;
import com.sonora.player.library.Track;
import com.sonora.player.tags.BytesKt;
import com.sonora.player.tags.online.TagLookupCandidate;
import com.sonora.player.ui.browse.MergedGroup;
import com.sonora.player.ui.browse.PlayerTransition;
import com.sonora.player.ui.browse.TrackEntry;
import com.sonora.player.ui.player.QueueSlot;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final /* synthetic */ class CoroutineContextKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CoroutineContextKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v16, types: [kotlin.Result$Failure] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return bool2;
            case 1:
                Intrinsics.checkNotNullParameter((File) obj, "<unused var>");
                Intrinsics.checkNotNullParameter((IOException) obj2, "<unused var>");
                return Unit.INSTANCE;
            case 2:
                byte[] data = (byte[]) obj;
                int intValue = ((Integer) obj2).intValue();
                Intrinsics.checkNotNullParameter(data, "data");
                BitmapFactory.Options options = new BitmapFactory.Options();
                int i = 1;
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeByteArray(data, 0, data.length, options);
                int max = Math.max(options.outWidth, options.outHeight);
                if (options.outWidth <= 0 || options.outHeight <= 0) {
                    return null;
                }
                int i2 = 1;
                while (true) {
                    int i3 = i2 * 2;
                    if (max / i3 < intValue) {
                        int length = data.length;
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = i2;
                        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(data, 0, length, options2);
                        if (decodeByteArray == null) {
                            return null;
                        }
                        Matrix matrix = new Matrix();
                        int max2 = Math.max(decodeByteArray.getWidth(), decodeByteArray.getHeight());
                        if (max2 > intValue) {
                            float f = intValue / max2;
                            matrix.postScale(f, f);
                        }
                        if (BytesKt.isJPEG(data)) {
                            try {
                                i = BytesKt.jpegExifOrientation(data);
                            } catch (RuntimeException unused) {
                            }
                        }
                        switch (i) {
                            case 2:
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case 3:
                                matrix.postRotate(180.0f);
                                break;
                            case 4:
                                matrix.postScale(1.0f, -1.0f);
                                break;
                            case OffsetKt.Right /* 5 */:
                                matrix.postRotate(90.0f);
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case OffsetKt.End /* 6 */:
                                matrix.postRotate(90.0f);
                                break;
                            case 7:
                                matrix.postRotate(270.0f);
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case 8:
                                matrix.postRotate(270.0f);
                                break;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, true);
                        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
                        if (createBitmap != decodeByteArray) {
                            decodeByteArray.recycle();
                        }
                        if (createBitmap.hasAlpha()) {
                            Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap.getWidth(), createBitmap.getHeight(), Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(createBitmap2, "createBitmap(...)");
                            Canvas canvas = new Canvas(createBitmap2);
                            canvas.drawColor(-1);
                            canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                            createBitmap.recycle();
                            createBitmap = createBitmap2;
                        }
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        boolean compress = createBitmap.compress(Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream);
                        createBitmap.recycle();
                        if (!compress || byteArrayOutputStream.size() <= 0) {
                            return null;
                        }
                        return byteArrayOutputStream.toByteArray();
                    }
                    i2 = i3;
                }
                break;
            case 3:
                String key = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                boolean booleanValue = bool3.booleanValue();
                Intrinsics.checkNotNullParameter(key, "key");
                try {
                    if (App.isReady()) {
                        booleanValue = App.getSettings().prefs.getBoolean(key, booleanValue);
                    }
                    bool = Boolean.valueOf(booleanValue);
                } catch (Throwable th) {
                    bool = ResultKt.createFailure(th);
                }
                if (!(bool instanceof Result.Failure)) {
                    bool3 = bool;
                }
                return bool3;
            case 4:
                String key2 = (String) obj;
                boolean booleanValue2 = ((Boolean) obj2).booleanValue();
                Intrinsics.checkNotNullParameter(key2, "key");
                try {
                    if (App.isReady()) {
                        App.getSettings().putBoolean(key2, booleanValue2);
                    }
                } catch (Throwable th2) {
                    ResultKt.createFailure(th2);
                }
                return Unit.INSTANCE;
            case OffsetKt.Right /* 5 */:
                ((Integer) obj).intValue();
                Track track = (Track) obj2;
                Intrinsics.checkNotNullParameter(track, "track");
                return track.id;
            case OffsetKt.End /* 6 */:
                ((Integer) obj).intValue();
                AlbumGroup album = (AlbumGroup) obj2;
                Intrinsics.checkNotNullParameter(album, "album");
                return album.id;
            case 7:
                ((Integer) obj).intValue();
                ArtistGroup artist = (ArtistGroup) obj2;
                Intrinsics.checkNotNullParameter(artist, "artist");
                return artist.id;
            case 8:
                ((Integer) obj).intValue();
                FolderNode child = (FolderNode) obj2;
                Intrinsics.checkNotNullParameter(child, "child");
                return "folder:" + child.id;
            case OffsetKt.Start /* 9 */:
                ((Integer) obj).intValue();
                Track track2 = (Track) obj2;
                Intrinsics.checkNotNullParameter(track2, "track");
                return track2.id;
            case OffsetKt.Left /* 10 */:
                ((Integer) obj).intValue();
                GenreGroup genre = (GenreGroup) obj2;
                Intrinsics.checkNotNullParameter(genre, "genre");
                return genre.id;
            case 11:
                ((Integer) obj).intValue();
                Playlist playlist = (Playlist) obj2;
                Intrinsics.checkNotNullParameter(playlist, "playlist");
                return playlist.id;
            case 12:
                ((Integer) obj).intValue();
                TrackEntry entry = (TrackEntry) obj2;
                Intrinsics.checkNotNullParameter(entry, "entry");
                return Long.valueOf(entry.key);
            case 13:
                ((Integer) obj).intValue();
                TrackEntry entry2 = (TrackEntry) obj2;
                Intrinsics.checkNotNullParameter(entry2, "entry");
                return Long.valueOf(entry2.key);
            case 14:
                ((Integer) obj).intValue();
                TrackEntry entry3 = (TrackEntry) obj2;
                Intrinsics.checkNotNullParameter(entry3, "entry");
                return Long.valueOf(entry3.key);
            case OffsetKt.Horizontal /* 15 */:
                ((Integer) obj).intValue();
                MergedGroup group = (MergedGroup) obj2;
                Intrinsics.checkNotNullParameter(group, "group");
                return ErrorCode$EnumUnboxingLocalUtility.m("merged:", group.keeper.id);
            case 16:
                SaveableHolder Saver = (SaveableHolder) obj;
                PlayerTransition it = (PlayerTransition) obj2;
                Intrinsics.checkNotNullParameter(Saver, "$this$Saver");
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(it.isShown());
            case 17:
                ((Integer) obj).intValue();
                ArtistGroup artist2 = (ArtistGroup) obj2;
                Intrinsics.checkNotNullParameter(artist2, "artist");
                return "artist:" + artist2.id;
            case 18:
                ((Integer) obj).intValue();
                AlbumGroup album2 = (AlbumGroup) obj2;
                Intrinsics.checkNotNullParameter(album2, "album");
                return "album:" + album2.id;
            case 19:
                ((Integer) obj).intValue();
                Track track3 = (Track) obj2;
                Intrinsics.checkNotNullParameter(track3, "track");
                return track3.id;
            case 20:
                ((Integer) obj).intValue();
                DriveItem item = (DriveItem) obj2;
                Intrinsics.checkNotNullParameter(item, "item");
                return "folder:" + item.id;
            case 21:
                ((Integer) obj).intValue();
                DriveItem item2 = (DriveItem) obj2;
                Intrinsics.checkNotNullParameter(item2, "item");
                return "song:" + item2.id;
            case 22:
                ((Integer) obj).intValue();
                QueueSlot slot = (QueueSlot) obj2;
                Intrinsics.checkNotNullParameter(slot, "slot");
                return Long.valueOf(slot.key);
            case 23:
                ((Integer) obj).intValue();
                TagLookupCandidate item3 = (TagLookupCandidate) obj2;
                Intrinsics.checkNotNullParameter(item3, "item");
                return item3.id;
            case 24:
                return ((CoroutineContext) obj).plus((CoroutineContext.Element) obj2);
            case 25:
                return ((CoroutineContext) obj).plus((CoroutineContext.Element) obj2);
            case 26:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 27:
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                if (!(element instanceof ThreadContextElement)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int intValue2 = num != null ? num.intValue() : 1;
                return intValue2 == 0 ? element : Integer.valueOf(intValue2 + 1);
            case 28:
                ThreadContextElement threadContextElement = (ThreadContextElement) obj;
                CoroutineContext.Element element2 = (CoroutineContext.Element) obj2;
                if (threadContextElement != null) {
                    return threadContextElement;
                }
                if (element2 instanceof ThreadContextElement) {
                    return (ThreadContextElement) element2;
                }
                return null;
            default:
                return (kotlinx.coroutines.internal.ThreadState) obj;
        }
    }
}
