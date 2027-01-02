package coil.disk;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Network;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.DocumentsContract;
import android.webkit.MimeTypeMap;
import androidx.activity.compose.BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1;
import androidx.activity.result.ActivityResult;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.unit.IntSize;
import coil.request.RequestService;
import coil.size.Dimension;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.internal.p000authapi.zbz;
import com.sonora.player.audio.PcmDecoder;
import com.sonora.player.audio.PlaybackEngine;
import com.sonora.player.audio.PlayerController$$ExternalSyntheticLambda0;
import com.sonora.player.audio.SnapshotPump;
import com.sonora.player.audio.SnapshotPump$$ExternalSyntheticLambda1;
import com.sonora.player.drive.DriveConsentRequest;
import com.sonora.player.drive.DriveError;
import com.sonora.player.drive.DriveNetwork;
import com.sonora.player.drive.GoogleDriveAuth;
import com.sonora.player.library.AudioFormats;
import com.sonora.player.library.LibraryEnvironment;
import com.sonora.player.library.PathTextKt;
import com.sonora.player.library.Track;
import com.sonora.player.settings.ArtworkShape;
import com.sonora.player.tags.BytesKt;
import com.sonora.player.tags.ID3;
import com.sonora.player.tags.ID3TagWriter$Frame;
import com.sonora.player.tags.online.LookupSource;
import com.sonora.player.ui.browse.PlayerTransition;
import com.sonora.player.ui.browse.TabLifecycleOwner;
import com.sonora.player.ui.common.AlertButton;
import com.sonora.player.ui.common.ArtworkAnchors;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.PressAnchor;
import com.sonora.player.ui.dsp.DSPHomeViewKt;
import com.sonora.player.ui.dsp.TrackBounds;
import com.sonora.player.ui.player.NowPlayingMenuActions;
import com.sonora.player.ui.visual.DriftClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import okhttp3.OkHttpClient;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import sh.calvin.reorderable.ReorderableLazyListKt$toLazyCollectionItemInfo$1;

/* loaded from: classes.dex */
public final /* synthetic */ class DiskLruCache$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DiskLruCache$$ExternalSyntheticLambda0(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:176:0x0373, code lost:
    
        if (r2 == null) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0237, code lost:
    
        if (kotlin.collections.ArraysKt.contains((java.lang.String[]) r13.f$0, r14) == false) goto L79;
     */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object it) {
        Object createFailure;
        String str;
        Object createFailure2;
        Object createFailure3;
        Object obj;
        String str2;
        Object obj2;
        Object obj3;
        String str3;
        boolean z = true;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((DiskLruCache) this.f$0).hasJournalErrors = true;
                return Unit.INSTANCE;
            case 1:
                PcmDecoder.Format format = (PcmDecoder.Format) it;
                Intrinsics.checkNotNullParameter(format, "format");
                ((Ref$IntRef) this.f$0).element = format.channels;
                return Boolean.TRUE;
            case 2:
                float[] levels = (float[]) it;
                Intrinsics.checkNotNullParameter(levels, "levels");
                PlayerController$$ExternalSyntheticLambda0 playerController$$ExternalSyntheticLambda0 = ((PlaybackEngine) this.f$0).meterHandler;
                if (playerController$$ExternalSyntheticLambda0 != null) {
                    playerController$$ExternalSyntheticLambda0.invoke(levels);
                }
                return Unit.INSTANCE;
            case 3:
                Integer num = (Integer) it;
                num.intValue();
                return Boolean.valueOf(((SortedSet) this.f$0).contains(num));
            case 4:
                Intrinsics.checkNotNullParameter(it, "it");
                if (SnapshotPump.scheduled.compareAndSet(false, true)) {
                    ((Handler) this.f$0).post(new SnapshotPump$$ExternalSyntheticLambda1(0));
                }
                return Unit.INSTANCE;
            case OffsetKt.Right /* 5 */:
                ActivityResult result = (ActivityResult) it;
                Intrinsics.checkNotNullParameter(result, "result");
                GoogleDriveAuth googleDriveAuth = (GoogleDriveAuth) this.f$0;
                Intent intent = result.data;
                if (intent != null) {
                    try {
                        if (intent.hasExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION")) {
                            throw new DriveError.SignInFailed("Couldn't open the Google sign-in page.");
                        }
                    } catch (Throwable th) {
                        createFailure = ResultKt.createFailure(th);
                    }
                }
                if (intent == null) {
                    if (result.resultCode == -1) {
                        throw DriveError.BadResponse.INSTANCE;
                    }
                    throw DriveError.Cancelled.INSTANCE;
                }
                try {
                    createFailure = ((zbz) googleDriveAuth.client$delegate.getValue()).getAuthorizationResultFromIntent(intent);
                    DriveConsentRequest pendingConsent = googleDriveAuth.getPendingConsent();
                    if (pendingConsent != null && pendingConsent.claimed) {
                        CompletableDeferredImpl completableDeferredImpl = pendingConsent.answer;
                        if (!completableDeferredImpl.isCompleted()) {
                            Throwable m708exceptionOrNullimpl = Result.m708exceptionOrNullimpl(createFailure);
                            if (m708exceptionOrNullimpl == null) {
                                completableDeferredImpl.makeCompleting$kotlinx_coroutines_core((AuthorizationResult) createFailure);
                            } else {
                                completableDeferredImpl.completeExceptionally(m708exceptionOrNullimpl);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    if (createFailure instanceof Result.Failure) {
                        createFailure = null;
                    }
                    AuthorizationResult authorizationResult = (AuthorizationResult) createFailure;
                    if (authorizationResult != null && authorizationResult.zbf == null && (str = authorizationResult.zbb) != null) {
                        if (str.length() <= 0) {
                            str = null;
                        }
                        if (str != null) {
                            try {
                                createFailure2 = authorizationResult.zbd;
                            } catch (Throwable th2) {
                                createFailure2 = ResultKt.createFailure(th2);
                            }
                            Iterable iterable = (List) (createFailure2 instanceof Result.Failure ? null : createFailure2);
                            if (iterable == null) {
                                iterable = EmptyList.INSTANCE;
                            }
                            Set set = CollectionsKt.toSet(iterable);
                            if (set.isEmpty() || set.contains("https://www.googleapis.com/auth/drive.readonly") || set.contains("https://www.googleapis.com/auth/drive")) {
                                googleDriveAuth.accessToken = str;
                                googleDriveAuth.accessExpiry = SystemClock.elapsedRealtime() + 300000;
                                googleDriveAuth.markSignedIn();
                            }
                        }
                    }
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    throw googleDriveAuth.translate(e, false);
                }
            case OffsetKt.End /* 6 */:
                Application application = (Application) this.f$0;
                OkHttpClient base = (OkHttpClient) it;
                Intrinsics.checkNotNullParameter(base, "base");
                DriveNetwork driveNetwork = DriveNetwork.INSTANCE;
                Context applicationContext = application.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                synchronized (driveNetwork) {
                    Network wifiNetwork = DriveNetwork.wifiNetwork(applicationContext);
                    if (wifiNetwork == null) {
                        return null;
                    }
                    Triple triple = DriveNetwork.bound;
                    if (triple != null) {
                        Network network = (Network) triple.first;
                        OkHttpClient okHttpClient = (OkHttpClient) triple.second;
                        OkHttpClient okHttpClient2 = (OkHttpClient) triple.third;
                        if (Intrinsics.areEqual(network, wifiNetwork) && okHttpClient == base) {
                            return okHttpClient2;
                        }
                    }
                    OkHttpClient.Builder newBuilder = base.newBuilder();
                    SocketFactory socketFactory = wifiNetwork.getSocketFactory();
                    Intrinsics.checkNotNullExpressionValue(socketFactory, "getSocketFactory(...)");
                    if (socketFactory instanceof SSLSocketFactory) {
                        throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory");
                    }
                    if (!socketFactory.equals(newBuilder.socketFactory)) {
                        newBuilder.routeDatabase = null;
                    }
                    newBuilder.socketFactory = socketFactory;
                    RequestService requestService = new RequestService(wifiNetwork);
                    if (!requestService.equals(newBuilder.dns)) {
                        newBuilder.routeDatabase = null;
                    }
                    newBuilder.dns = requestService;
                    OkHttpClient okHttpClient3 = new OkHttpClient(newBuilder);
                    DriveNetwork.bound = new Triple(wifiNetwork, base, okHttpClient3);
                    return okHttpClient3;
                }
            case 7:
                Uri uri = (Uri) it;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Context context = (Context) this.f$0;
                try {
                    if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                        createFailure3 = uri.getPath();
                    } else {
                        String documentId = DocumentsContract.getDocumentId(uri);
                        if (documentId == null) {
                            createFailure3 = null;
                        } else {
                            String authority = uri.getAuthority();
                            String path = Environment.getExternalStorageDirectory().getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                            createFailure3 = Dimension.pathFromDocumentId$app_release(authority, documentId, path);
                        }
                    }
                } catch (Throwable th3) {
                    createFailure3 = ResultKt.createFailure(th3);
                }
                boolean z2 = createFailure3 instanceof Result.Failure;
                Object obj4 = createFailure3;
                if (z2) {
                    obj4 = null;
                }
                String str4 = (String) obj4;
                if (str4 == null) {
                    if (Intrinsics.areEqual(uri.getScheme(), "content") && Intrinsics.areEqual(uri.getAuthority(), "media")) {
                        try {
                            Cursor query = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
                            if (query != null) {
                                try {
                                    Object string = query.moveToFirst() ? query.getString(0) : null;
                                    CloseableKt.closeFinally(query, null);
                                    obj3 = string;
                                } finally {
                                }
                            } else {
                                obj3 = null;
                            }
                        } catch (Throwable th4) {
                            obj3 = ResultKt.createFailure(th4);
                        }
                        boolean z3 = obj3 instanceof Result.Failure;
                        Object obj5 = obj3;
                        if (z3) {
                            obj5 = null;
                        }
                        String str5 = (String) obj5;
                        if (str5 != null && StringsKt__StringsJVMKt.startsWith(str5, "/", false)) {
                            str4 = str5;
                        }
                    }
                    str4 = null;
                }
                if (str4 != null) {
                    str2 = PathTextKt.lastPathComponent(str4);
                } else if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                    str2 = uri.getLastPathSegment();
                } else {
                    try {
                        Cursor query2 = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                        if (query2 != null) {
                            try {
                                Object string2 = query2.moveToFirst() ? query2.getString(0) : null;
                                CloseableKt.closeFinally(query2, null);
                                obj = string2;
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        } else {
                            obj = null;
                        }
                    } catch (Throwable th5) {
                        obj = ResultKt.createFailure(th5);
                    }
                    boolean z4 = obj instanceof Result.Failure;
                    Object obj6 = obj;
                    if (z4) {
                        obj6 = null;
                    }
                    String str6 = (String) obj6;
                    if (str6 != null) {
                        if (str6.length() <= 0) {
                            str6 = null;
                            break;
                        }
                    }
                    String lastPathSegment = uri.getLastPathSegment();
                    str6 = lastPathSegment != null ? StringsKt.substringAfterLast(lastPathSegment, '/', lastPathSegment) : null;
                    str2 = str6;
                }
                if (str2 != null && str2.length() != 0 && !AudioFormats.isPlayable(AudioFormats.extensionOf(str2))) {
                    try {
                        obj2 = context.getContentResolver().getType(uri);
                    } catch (Throwable th6) {
                        obj2 = ResultKt.createFailure(th6);
                    }
                    boolean z5 = obj2 instanceof Result.Failure;
                    Object obj7 = obj2;
                    if (z5) {
                        obj7 = null;
                    }
                    String str7 = (String) obj7;
                    String extensionFromMimeType = str7 != null ? MimeTypeMap.getSingleton().getExtensionFromMimeType(str7) : null;
                    if (extensionFromMimeType != null && AudioFormats.isPlayable(extensionFromMimeType)) {
                        str2 = ErrorCode$EnumUnboxingLocalUtility.m(str2, ".", extensionFromMimeType);
                    }
                }
                if (str2 == null || str2.length() == 0) {
                    return null;
                }
                return new LibraryEnvironment.ImportSource(str2, str4, new MenusKt$$ExternalSyntheticLambda0(context, r5 ? 1 : 0, uri));
            case 8:
                return Boolean.valueOf(((HashMap) this.f$0).get(((Track) it).getAlbumKey()) == null);
            case OffsetKt.Start /* 9 */:
                byte[] it2 = (byte[]) it;
                Intrinsics.checkNotNullParameter(it2, "it");
                return Boolean.valueOf(BytesKt.keyMatches(it2, (List) this.f$0));
            case OffsetKt.Left /* 10 */:
                ID3TagWriter$Frame it3 = (ID3TagWriter$Frame) it;
                Intrinsics.checkNotNullParameter(it3, "it");
                String str8 = it3.id;
                if (str8.equals("TXXX")) {
                    if (str8.equals("TXXX")) {
                        byte[] bArr = it3.body;
                        if (bArr.length != 0 && it3.flag2 == 0) {
                            int u8 = BytesKt.u8(0, bArr);
                            List list = ID3.genres;
                            str3 = StringsKt.trim(ID3.decodeText(u8, 1, ID3.terminator(bArr, 1, u8), bArr), 65279).toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(str3, "toUpperCase(...)");
                            break;
                        }
                    }
                    str3 = "";
                }
                z = false;
                return Boolean.valueOf(z);
            case 11:
                return new PlayerTransition(((Boolean) it).booleanValue(), (ArtworkAnchors) this.f$0);
            case 12:
                DisposableEffectScope DisposableEffect = (DisposableEffectScope) it;
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                return new BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1(12, (TabLifecycleOwner) this.f$0);
            case 13:
                AlertButton button = (AlertButton) it;
                Intrinsics.checkNotNullParameter(button, "button");
                button.onClick.invoke();
                ((Function0) this.f$0).invoke();
                return Unit.INSTANCE;
            case 14:
                Placeable.PlacementScope layout = (Placeable.PlacementScope) it;
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                Iterator it4 = ((ArrayList) this.f$0).iterator();
                int i = 0;
                while (it4.hasNext()) {
                    Placeable placeable = (Placeable) it4.next();
                    Placeable.PlacementScope.placeRelative$default(layout, placeable, 0, i);
                    i += placeable.height;
                }
                return Unit.INSTANCE;
            case OffsetKt.Horizontal /* 15 */:
                ((PressAnchor) this.f$0).height = (int) (4294967295L & ((IntSize) it).packedValue);
                return Unit.INSTANCE;
            case 16:
                String it5 = (String) it;
                Intrinsics.checkNotNullParameter(it5, "it");
                ((ParcelableSnapshotMutableIntState) this.f$0).setIntValue(DSPHomeViewKt.soundTabs.indexOf(it5));
                return Unit.INSTANCE;
            case 17:
                LayoutCoordinates coordinates = (LayoutCoordinates) it;
                Intrinsics.checkNotNullParameter(coordinates, "coordinates");
                LayoutCoordinates parentLayoutCoordinates = coordinates.getParentLayoutCoordinates();
                float m282getYimpl = Offset.m282getYimpl(parentLayoutCoordinates != null ? parentLayoutCoordinates.mo421localPositionOfR5De75A(coordinates, 0L) : 0L);
                TrackBounds trackBounds = (TrackBounds) this.f$0;
                trackBounds.top = m282getYimpl;
                trackBounds.height = (int) (4294967295L & coordinates.mo420getSizeYbymL2g());
                return Unit.INSTANCE;
            case 18:
                ((Ref$LongRef) this.f$0).element = 0L;
                return Unit.INSTANCE;
            case 19:
                ArtworkShape it6 = (ArtworkShape) it;
                Intrinsics.checkNotNullParameter(it6, "it");
                ((NowPlayingMenuActions) this.f$0).setArtworkShape.invoke(it6);
                return Unit.INSTANCE;
            case 20:
                SemanticsConfiguration semantics = (SemanticsConfiguration) it;
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                SemanticsPropertiesKt.setContentDescription(semantics, "From ".concat(((LookupSource) this.f$0).getDisplayName()));
                return Unit.INSTANCE;
            case 21:
                LookupSource lookupSource = (LookupSource) it;
                if (lookupSource == null) {
                    return "All";
                }
                Map map = (Map) this.f$0;
                Integer num2 = (Integer) map.get(lookupSource);
                if ((num2 != null ? num2.intValue() : 0) <= 0) {
                    return lookupSource.getShortName();
                }
                return lookupSource.getShortName() + " " + map.get(lookupSource);
            case 22:
                double doubleValue = ((Double) it).doubleValue();
                DriftClock driftClock = (DriftClock) this.f$0;
                double d = driftClock.lastTick;
                driftClock.lastTick = doubleValue;
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    double d2 = doubleValue - d;
                    if (0.0d <= d2 && d2 <= 0.25d) {
                        ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState = driftClock.seconds;
                        parcelableSnapshotMutableDoubleState.setDoubleValue(parcelableSnapshotMutableDoubleState.getDoubleValue() + d2);
                    }
                }
                return Unit.INSTANCE;
            case 23:
                int intValue = ((Integer) it).intValue();
                StringBuilder sb = new StringBuilder();
                SerialDescriptorImpl serialDescriptorImpl = (SerialDescriptorImpl) this.f$0;
                sb.append(serialDescriptorImpl.elementNames[intValue]);
                sb.append(": ");
                sb.append(serialDescriptorImpl.elementDescriptors[intValue].getSerialName());
                return sb.toString();
            case 24:
                ClassSerialDescriptorBuilder buildSerialDescriptor = (ClassSerialDescriptorBuilder) it;
                Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
                ((ObjectSerializer) this.f$0).getClass();
                return Unit.INSTANCE;
            case 25:
                int intValue2 = ((Integer) it).intValue();
                StringBuilder sb2 = new StringBuilder();
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = (PluginGeneratedSerialDescriptor) this.f$0;
                sb2.append(pluginGeneratedSerialDescriptor.names[intValue2]);
                sb2.append(": ");
                sb2.append(pluginGeneratedSerialDescriptor.getElementDescriptor(intValue2).getSerialName());
                return sb2.toString();
            default:
                ReorderableLazyListKt$toLazyCollectionItemInfo$1 it7 = (ReorderableLazyListKt$toLazyCollectionItemInfo$1) it;
                Intrinsics.checkNotNullParameter(it7, "it");
                return Boolean.valueOf(it7.getIndex() != ((ReorderableLazyListKt$toLazyCollectionItemInfo$1) this.f$0).getIndex());
        }
    }
}
