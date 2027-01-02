package androidx.media3.session;

import android.graphics.Bitmap;
import android.os.BadParcelableException;
import android.os.Bundle;
import androidx.emoji2.text.MetadataRepo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.VorbisUtil$Mode;
import androidx.media3.session.legacy.MediaBrowserServiceCompat;
import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final /* synthetic */ class ConnectedControllersManager$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ Object f$4;

    public /* synthetic */ ConnectedControllersManager$$ExternalSyntheticLambda2(MetadataRepo metadataRepo, ConnectedControllersManager$AsyncCommand connectedControllersManager$AsyncCommand, AtomicBoolean atomicBoolean, ConnectedControllersManager$ConnectedControllerRecord connectedControllersManager$ConnectedControllerRecord, AtomicBoolean atomicBoolean2) {
        this.$r8$classId = 0;
        this.f$0 = metadataRepo;
        this.f$1 = connectedControllersManager$AsyncCommand;
        this.f$2 = atomicBoolean;
        this.f$3 = connectedControllersManager$ConnectedControllerRecord;
        this.f$4 = atomicBoolean2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MetadataRepo metadataRepo = (MetadataRepo) this.f$0;
                metadataRepo.getClass();
                ((ConnectedControllersManager$AsyncCommand) this.f$1).run().addListener(new MediaSessionStub$$ExternalSyntheticLambda3(metadataRepo, (AtomicBoolean) this.f$2, (ConnectedControllersManager$ConnectedControllerRecord) this.f$3, (AtomicBoolean) this.f$4, 2), DirectExecutor.INSTANCE);
                break;
            case 1:
                ((AtomicReference) this.f$1).set(((MediaLibraryServiceLegacyStub) this.f$0).librarySessionImpl.onGetLibraryRootOnHandler((MediaSession$ControllerInfo) this.f$2, (MediaLibraryService$LibraryParams) this.f$4));
                ((VorbisUtil$Mode) this.f$3).open();
                break;
            case 2:
                ((MediaLibraryServiceLegacyStub) this.f$0).getClass();
                int incrementAndGet = ((AtomicInteger) this.f$1).incrementAndGet();
                ImmutableList immutableList = (ImmutableList) this.f$2;
                if (incrementAndGet == immutableList.size()) {
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    while (true) {
                        ArrayList arrayList2 = (ArrayList) this.f$4;
                        if (i >= arrayList2.size()) {
                            ((SettableFuture) this.f$3).set(arrayList);
                            break;
                        } else {
                            ListenableFuture listenableFuture = (ListenableFuture) arrayList2.get(i);
                            if (listenableFuture != null) {
                                try {
                                    bitmap = (Bitmap) Bitmaps.getDone(listenableFuture);
                                } catch (CancellationException | ExecutionException e) {
                                    Log.d("MLSLegacyStub", "Failed to get bitmap", e);
                                }
                                arrayList.add(LegacyConversions.convertToBrowserItem((MediaItem) immutableList.get(i), bitmap));
                                i++;
                            }
                            bitmap = null;
                            arrayList.add(LegacyConversions.convertToBrowserItem((MediaItem) immutableList.get(i), bitmap));
                            i++;
                        }
                    }
                }
                break;
            case 3:
                MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub = (MediaLibraryServiceLegacyStub) this.f$0;
                mediaLibraryServiceLegacyStub.getClass();
                SessionCommand sessionCommand = new SessionCommand((String) this.f$1, Bundle.EMPTY);
                MediaSession$ControllerInfo mediaSession$ControllerInfo = (MediaSession$ControllerInfo) this.f$2;
                boolean isSessionCommandAvailable = mediaLibraryServiceLegacyStub.connectedControllersManager.isSessionCommandAvailable(mediaSession$ControllerInfo, sessionCommand);
                MediaBrowserServiceCompat.AnonymousClass2 anonymousClass2 = (MediaBrowserServiceCompat.AnonymousClass2) this.f$4;
                if (!isSessionCommandAvailable) {
                    anonymousClass2.sendError();
                    break;
                } else {
                    ImmediateFuture onCustomCommandOnHandler = mediaLibraryServiceLegacyStub.librarySessionImpl.onCustomCommandOnHandler(mediaSession$ControllerInfo, sessionCommand, (Bundle) this.f$3);
                    onCustomCommandOnHandler.addListener(new MediaLibrary$$ExternalSyntheticLambda5(onCustomCommandOnHandler, 15, anonymousClass2), DirectExecutor.INSTANCE);
                    break;
                }
            default:
                MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub2 = (MediaLibraryServiceLegacyStub) this.f$0;
                MetadataRepo metadataRepo2 = mediaLibraryServiceLegacyStub2.connectedControllersManager;
                MediaSession$ControllerInfo mediaSession$ControllerInfo2 = (MediaSession$ControllerInfo) this.f$1;
                boolean isSessionCommandAvailable2 = metadataRepo2.isSessionCommandAvailable(mediaSession$ControllerInfo2, 50003);
                MediaBrowserServiceCompat.Result result = (MediaBrowserServiceCompat.Result) this.f$2;
                if (!isSessionCommandAvailable2) {
                    result.sendResult(null);
                    break;
                } else {
                    DirectExecutor directExecutor = DirectExecutor.INSTANCE;
                    Bundle bundle = (Bundle) this.f$4;
                    String str = (String) this.f$3;
                    if (bundle != null) {
                        MediaLibrarySessionImpl mediaLibrarySessionImpl = mediaLibraryServiceLegacyStub2.librarySessionImpl;
                        bundle.setClassLoader(mediaLibrarySessionImpl.context.getClassLoader());
                        try {
                            int i2 = bundle.getInt("android.media.browse.extra.PAGE");
                            int i3 = bundle.getInt("android.media.browse.extra.PAGE_SIZE");
                            if (i2 >= 0 && i3 > 0) {
                                SettableFuture transformFutureAsync = Util.transformFutureAsync(mediaLibraryServiceLegacyStub2.librarySessionImpl.onGetChildrenOnHandler(mediaSession$ControllerInfo2, str, i2, i3, LegacyConversions.convertToLibraryParams(mediaLibrarySessionImpl.context, bundle)), new MediaLibraryServiceLegacyStub$$ExternalSyntheticLambda8(mediaLibraryServiceLegacyStub2, 0));
                                transformFutureAsync.addListener(new MediaLibraryServiceLegacyStub$$ExternalSyntheticLambda7(transformFutureAsync, result, 1), directExecutor);
                                break;
                            }
                        } catch (BadParcelableException unused) {
                        }
                    }
                    SettableFuture transformFutureAsync2 = Util.transformFutureAsync(mediaLibraryServiceLegacyStub2.librarySessionImpl.onGetChildrenOnHandler(mediaSession$ControllerInfo2, str, 0, Integer.MAX_VALUE, null), new MediaLibraryServiceLegacyStub$$ExternalSyntheticLambda8(mediaLibraryServiceLegacyStub2, 0));
                    transformFutureAsync2.addListener(new MediaLibraryServiceLegacyStub$$ExternalSyntheticLambda7(transformFutureAsync2, result, 1), directExecutor);
                    break;
                }
        }
    }

    public /* synthetic */ ConnectedControllersManager$$ExternalSyntheticLambda2(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaLibraryServiceLegacyStub;
        this.f$1 = obj;
        this.f$2 = obj2;
        this.f$4 = obj3;
        this.f$3 = obj4;
    }
}
