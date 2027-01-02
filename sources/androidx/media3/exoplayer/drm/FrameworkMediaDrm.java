package androidx.media3.exoplayer.drm;

import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioCapabilities$$ExternalSyntheticApiModelOutline0;
import androidx.media3.exoplayer.drm.DefaultDrmSession;
import androidx.media3.exoplayer.drm.ExoMediaDrm;
import androidx.media3.extractor.mp4.Sniffer;
import com.google.common.base.Splitter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class FrameworkMediaDrm implements ExoMediaDrm {
    public static final FrameworkMediaDrm$$ExternalSyntheticLambda0 DEFAULT_PROVIDER = new FrameworkMediaDrm$$ExternalSyntheticLambda0(0);
    public final MediaDrm mediaDrm;
    public int referenceCount;
    public final UUID uuid;

    public FrameworkMediaDrm(UUID uuid) {
        uuid.getClass();
        UUID uuid2 = C.COMMON_PSSH_UUID;
        Log.checkArgument("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.uuid = uuid;
        MediaDrm mediaDrm = new MediaDrm((Util.SDK_INT >= 27 || !C.CLEARKEY_UUID.equals(uuid)) ? uuid : uuid2);
        this.mediaDrm = mediaDrm;
        this.referenceCount = 1;
        if (C.WIDEVINE_UUID.equals(uuid) && "ASUS_Z00AD".equals(Util.MODEL)) {
            mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void closeSession(byte[] bArr) {
        this.mediaDrm.closeSession(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final CryptoConfig createCryptoConfig(byte[] bArr) {
        int i = Util.SDK_INT;
        UUID uuid = this.uuid;
        if (i < 27 && C.CLEARKEY_UUID.equals(uuid)) {
            uuid = C.COMMON_PSSH_UUID;
        }
        return new FrameworkCryptoConfig(uuid, bArr);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final int getCryptoType() {
        return 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0264, code lost:
    
        if (java.util.Objects.equals(r0, "aidl-1") == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01cb, code lost:
    
        if ("AFTT".equals(r7) == false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x027c  */
    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ExoMediaDrm.KeyRequest getKeyRequest(byte[] bArr, List list, int i, HashMap hashMap) {
        DrmInitData.SchemeData schemeData;
        byte[] bArr2;
        String str;
        String str2;
        UUID uuid = this.uuid;
        if (list != null) {
            if (C.WIDEVINE_UUID.equals(uuid)) {
                if (Util.SDK_INT >= 28 && list.size() > 1) {
                    DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) list.get(0);
                    int i2 = 0;
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        DrmInitData.SchemeData schemeData3 = (DrmInitData.SchemeData) list.get(i3);
                        byte[] bArr3 = schemeData3.data;
                        bArr3.getClass();
                        if (Objects.equals(schemeData3.mimeType, schemeData2.mimeType) && Objects.equals(schemeData3.licenseServerUrl, schemeData2.licenseServerUrl) && Sniffer.parsePsshAtom(bArr3) != null) {
                            i2 += bArr3.length;
                        }
                    }
                    byte[] bArr4 = new byte[i2];
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        byte[] bArr5 = ((DrmInitData.SchemeData) list.get(i5)).data;
                        bArr5.getClass();
                        int length = bArr5.length;
                        System.arraycopy(bArr5, 0, bArr4, i4, length);
                        i4 += length;
                    }
                    schemeData = new DrmInitData.SchemeData(schemeData2.uuid, schemeData2.licenseServerUrl, schemeData2.mimeType, bArr4);
                }
                for (int i6 = 0; i6 < list.size(); i6++) {
                    DrmInitData.SchemeData schemeData4 = (DrmInitData.SchemeData) list.get(i6);
                    byte[] bArr6 = schemeData4.data;
                    bArr6.getClass();
                    Splitter parsePsshAtom = Sniffer.parsePsshAtom(bArr6);
                    int i7 = parsePsshAtom == null ? -1 : parsePsshAtom.limit;
                    int i8 = Util.SDK_INT;
                    if ((i8 < 23 && i7 == 0) || (i8 >= 23 && i7 == 1)) {
                        schemeData = schemeData4;
                        break;
                    }
                }
                schemeData = (DrmInitData.SchemeData) list.get(0);
            } else {
                schemeData = (DrmInitData.SchemeData) list.get(0);
            }
            byte[] bArr7 = schemeData.data;
            bArr7.getClass();
            UUID uuid2 = C.PLAYREADY_UUID;
            if (uuid2.equals(uuid)) {
                byte[] parseSchemeSpecificData = Sniffer.parseSchemeSpecificData(uuid, bArr7);
                if (parseSchemeSpecificData != null) {
                    bArr7 = parseSchemeSpecificData;
                }
                ParsableByteArray parsableByteArray = new ParsableByteArray(bArr7);
                int readLittleEndianInt = parsableByteArray.readLittleEndianInt();
                short readLittleEndianShort = parsableByteArray.readLittleEndianShort();
                short readLittleEndianShort2 = parsableByteArray.readLittleEndianShort();
                if (readLittleEndianShort == 1 && readLittleEndianShort2 == 1) {
                    short readLittleEndianShort3 = parsableByteArray.readLittleEndianShort();
                    Charset charset = StandardCharsets.UTF_16LE;
                    String readString = parsableByteArray.readString(readLittleEndianShort3, charset);
                    if (!readString.contains("<LA_URL>")) {
                        int indexOf = readString.indexOf("</DATA>");
                        if (indexOf == -1) {
                            Log.w("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
                        }
                        String str3 = readString.substring(0, indexOf) + "<LA_URL>https://x</LA_URL>" + readString.substring(indexOf);
                        int i9 = readLittleEndianInt + 52;
                        ByteBuffer allocate = ByteBuffer.allocate(i9);
                        allocate.order(ByteOrder.LITTLE_ENDIAN);
                        allocate.putInt(i9);
                        allocate.putShort(readLittleEndianShort);
                        allocate.putShort(readLittleEndianShort2);
                        allocate.putShort((short) (str3.length() * 2));
                        allocate.put(str3.getBytes(charset));
                        bArr7 = allocate.array();
                    }
                } else {
                    Log.i("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                int length2 = (bArr7 != null ? bArr7.length : 0) + 32;
                ByteBuffer allocate2 = ByteBuffer.allocate(length2);
                allocate2.putInt(length2);
                allocate2.putInt(1886614376);
                allocate2.putInt(0);
                allocate2.putLong(uuid2.getMostSignificantBits());
                allocate2.putLong(uuid2.getLeastSignificantBits());
                if (bArr7 == null || bArr7.length == 0) {
                    allocate2.putInt(0);
                } else {
                    allocate2.putInt(bArr7.length);
                    allocate2.put(bArr7);
                }
                bArr7 = allocate2.array();
            }
            int i10 = Util.SDK_INT;
            if (i10 >= 23 || !C.WIDEVINE_UUID.equals(uuid)) {
                if (uuid2.equals(uuid) && "Amazon".equals(Util.MANUFACTURER)) {
                    String str4 = Util.MODEL;
                    if (!"AFTB".equals(str4)) {
                        if (!"AFTS".equals(str4)) {
                            if (!"AFTM".equals(str4)) {
                            }
                        }
                    }
                }
                str = schemeData.mimeType;
                if (i10 < 26 && C.CLEARKEY_UUID.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) {
                    str = "cenc";
                }
                bArr2 = bArr7;
            }
            byte[] parseSchemeSpecificData2 = Sniffer.parseSchemeSpecificData(uuid, bArr7);
            if (parseSchemeSpecificData2 != null) {
                bArr7 = parseSchemeSpecificData2;
            }
            str = schemeData.mimeType;
            if (i10 < 26) {
                str = "cenc";
            }
            bArr2 = bArr7;
        } else {
            schemeData = null;
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.mediaDrm.getKeyRequest(bArr, bArr2, str, i, hashMap);
        byte[] data = keyRequest.getData();
        if (C.CLEARKEY_UUID.equals(uuid) && Util.SDK_INT < 27) {
            data = Util.fromUtf8Bytes(data).replace('+', '-').replace('/', '_').getBytes(StandardCharsets.UTF_8);
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if (!"<LA_URL>https://x</LA_URL>".equals(defaultUrl)) {
            if (Util.SDK_INT >= 33 && "https://default.url".equals(defaultUrl)) {
                String propertyString = this.mediaDrm.getPropertyString("version");
                if (!Objects.equals(propertyString, "1.2")) {
                }
            }
            if (TextUtils.isEmpty(defaultUrl) && schemeData != null) {
                str2 = schemeData.licenseServerUrl;
                if (!TextUtils.isEmpty(str2)) {
                    defaultUrl = str2;
                }
            }
            if (Util.SDK_INT >= 23) {
                keyRequest.getRequestType();
            }
            return new ExoMediaDrm.KeyRequest(defaultUrl, data);
        }
        defaultUrl = "";
        if (TextUtils.isEmpty(defaultUrl)) {
            str2 = schemeData.licenseServerUrl;
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        if (Util.SDK_INT >= 23) {
        }
        return new ExoMediaDrm.KeyRequest(defaultUrl, data);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final ExoMediaDrm.ProvisionRequest getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.mediaDrm.getProvisionRequest();
        return new ExoMediaDrm.ProvisionRequest(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final byte[] openSession() {
        return this.mediaDrm.openSession();
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        if (C.CLEARKEY_UUID.equals(this.uuid) && Util.SDK_INT < 27) {
            try {
                JSONObject jSONObject = new JSONObject(Util.fromUtf8Bytes(bArr2));
                StringBuilder sb = new StringBuilder("{\"keys\":[");
                JSONArray jSONArray = jSONObject.getJSONArray("keys");
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (i != 0) {
                        sb.append(",");
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    sb.append("{\"k\":\"");
                    sb.append(jSONObject2.getString("k").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kid\":\"");
                    sb.append(jSONObject2.getString("kid").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kty\":\"");
                    sb.append(jSONObject2.getString("kty"));
                    sb.append("\"}");
                }
                sb.append("]}");
                bArr2 = sb.toString().getBytes(StandardCharsets.UTF_8);
            } catch (JSONException e) {
                Log.e("ClearKeyUtil", "Failed to adjust response data: ".concat(Util.fromUtf8Bytes(bArr2)), e);
            }
        }
        return this.mediaDrm.provideKeyResponse(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void provideProvisionResponse(byte[] bArr) {
        this.mediaDrm.provideProvisionResponse(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final Map queryKeyStatus(byte[] bArr) {
        return this.mediaDrm.queryKeyStatus(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final synchronized void release() {
        int i = this.referenceCount - 1;
        this.referenceCount = i;
        if (i == 0) {
            this.mediaDrm.release();
        }
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final boolean requiresSecureDecoder(String str, byte[] bArr) {
        MediaCrypto mediaCrypto;
        Throwable th;
        boolean equals;
        boolean requiresSecureDecoder;
        int i = Util.SDK_INT;
        UUID uuid = this.uuid;
        if (i >= 31) {
            boolean equals2 = uuid.equals(C.WIDEVINE_UUID);
            MediaDrm mediaDrm = this.mediaDrm;
            if (equals2) {
                String propertyString = mediaDrm.getPropertyString("version");
                equals = (propertyString.startsWith("v5.") || propertyString.startsWith("14.") || propertyString.startsWith("15.") || propertyString.startsWith("16.0")) ? false : true;
            } else {
                equals = uuid.equals(C.CLEARKEY_UUID);
            }
            if (equals) {
                requiresSecureDecoder = mediaDrm.requiresSecureDecoder(str, mediaDrm.getSecurityLevel(bArr));
                return requiresSecureDecoder;
            }
        }
        MediaCrypto mediaCrypto2 = null;
        try {
            mediaCrypto = new MediaCrypto(uuid, bArr);
        } catch (MediaCryptoException unused) {
        } catch (Throwable th2) {
            mediaCrypto = null;
            th = th2;
        }
        try {
            boolean requiresSecureDecoderComponent = mediaCrypto.requiresSecureDecoderComponent(str);
            mediaCrypto.release();
            return requiresSecureDecoderComponent;
        } catch (MediaCryptoException unused2) {
            mediaCrypto2 = mediaCrypto;
            if (mediaCrypto2 == null) {
                return true;
            }
            mediaCrypto2.release();
            return true;
        } catch (Throwable th3) {
            th = th3;
            if (mediaCrypto != null) {
                mediaCrypto.release();
            }
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void restoreKeys(byte[] bArr, byte[] bArr2) {
        this.mediaDrm.restoreKeys(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void setOnEventListener(final ViewModelProvider viewModelProvider) {
        this.mediaDrm.setOnEventListener(new MediaDrm.OnEventListener() { // from class: androidx.media3.exoplayer.drm.FrameworkMediaDrm$$ExternalSyntheticLambda1
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                FrameworkMediaDrm frameworkMediaDrm = FrameworkMediaDrm.this;
                ViewModelProvider viewModelProvider2 = viewModelProvider;
                frameworkMediaDrm.getClass();
                DefaultDrmSession.ResponseHandler responseHandler = ((DefaultDrmSessionManager) viewModelProvider2.impl).mediaDrmHandler;
                responseHandler.getClass();
                responseHandler.obtainMessage(i, bArr).sendToTarget();
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void setPlayerIdForSession(byte[] bArr, PlayerId playerId) {
        LogSessionId logSessionId;
        boolean equals;
        MediaDrm.PlaybackComponent playbackComponent;
        if (Util.SDK_INT >= 31) {
            try {
                MediaDrm mediaDrm = this.mediaDrm;
                PlayerId.LogSessionIdApi31 logSessionIdApi31 = playerId.logSessionIdApi31;
                logSessionIdApi31.getClass();
                LogSessionId logSessionId2 = logSessionIdApi31.logSessionId;
                logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
                equals = logSessionId2.equals(logSessionId);
                if (equals) {
                    return;
                }
                playbackComponent = mediaDrm.getPlaybackComponent(bArr);
                playbackComponent.getClass();
                AudioCapabilities$$ExternalSyntheticApiModelOutline0.m626m((Object) playbackComponent).setLogSessionId(logSessionId2);
            } catch (UnsupportedOperationException unused) {
                Log.w("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }
}
