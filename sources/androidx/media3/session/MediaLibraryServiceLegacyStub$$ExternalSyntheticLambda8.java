package androidx.media3.session;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda2;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda3;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaLibraryServiceLegacyStub$$ExternalSyntheticLambda8 implements AsyncFunction {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaLibraryServiceLegacyStub f$0;

    public /* synthetic */ MediaLibraryServiceLegacyStub$$ExternalSyntheticLambda8(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaLibraryServiceLegacyStub;
    }

    @Override // com.google.common.util.concurrent.AsyncFunction
    public final ListenableFuture apply(Object obj) {
        Object obj2;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return MediaLibraryServiceLegacyStub.$r8$lambda$cHHIiTjJV9qSpnyj3Tf9csEXph0(this.f$0, (LibraryResult) obj);
            default:
                LibraryResult libraryResult = (LibraryResult) obj;
                MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub = this.f$0;
                mediaLibraryServiceLegacyStub.getClass();
                Log.checkNotNull(libraryResult, "LibraryResult must not be null");
                SettableFuture settableFuture = new SettableFuture();
                if (libraryResult.resultCode != 0 || (obj2 = libraryResult.value) == null) {
                    settableFuture.set(null);
                } else {
                    MediaItem mediaItem = (MediaItem) obj2;
                    byte[] bArr = mediaItem.mediaMetadata.artworkData;
                    if (bArr == null) {
                        settableFuture.set(LegacyConversions.convertToBrowserItem(mediaItem, null));
                    } else {
                        ListenableFuture decodeBitmap = mediaLibraryServiceLegacyStub.librarySessionImpl.bitmapLoader.decodeBitmap(bArr);
                        Util$$ExternalSyntheticLambda2 util$$ExternalSyntheticLambda2 = new Util$$ExternalSyntheticLambda2(settableFuture, decodeBitmap, 1);
                        DirectExecutor directExecutor = DirectExecutor.INSTANCE;
                        settableFuture.addListener(util$$ExternalSyntheticLambda2, directExecutor);
                        decodeBitmap.addListener(new Util$$ExternalSyntheticLambda3(decodeBitmap, settableFuture, mediaItem, 7), directExecutor);
                    }
                }
                return settableFuture;
        }
    }
}
