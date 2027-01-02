package com.google.android.gms.common.wrappers;

import android.content.Context;
import androidx.collection.internal.Lock;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.emoji2.text.EmojiCompat;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda3;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda6;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import coil.memory.RealStrongMemoryCache;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class PackageManagerWrapper implements EmojiCompat.MetadataRepoLoader, MediaCodecAdapter.Factory {
    public final Context zza;

    public /* synthetic */ PackageManagerWrapper(Context context, boolean z) {
        this.zza = context;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.Factory
    public MediaCodecAdapter createAdapter(Request request) {
        Context context;
        int i = Util.SDK_INT;
        if (i < 23 || (i < 31 && ((context = this.zza) == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")))) {
            return new Lock(27, false).createAdapter(request);
        }
        int trackType = MimeTypes.getTrackType(((Format) request.headers).sampleMimeType);
        Log.i("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + Util.getTrackTypeString(trackType));
        return new RealStrongMemoryCache(trackType).createAdapter(request);
    }

    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoader
    public void load(IntSizeKt intSizeKt) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new Util$$ExternalSyntheticLambda6("EmojiCompatInitializer", 1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new Util$$ExternalSyntheticLambda3(this, intSizeKt, threadPoolExecutor, 1));
    }

    public PackageManagerWrapper(Context context) {
        this.zza = context.getApplicationContext();
    }
}
