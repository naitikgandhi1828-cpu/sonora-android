package androidx.media3.datasource;

import android.net.Uri;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.media3.datasource.DataSpec;
import com.sonora.player.audio.PlaybackEngine;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final class ResolvingDataSource implements DataSource {
    public final Snapshot$Companion$$ExternalSyntheticLambda0 resolver;
    public final DataSource upstreamDataSource;
    public boolean upstreamOpened;

    public ResolvingDataSource(DataSource dataSource, Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda0) {
        this.upstreamDataSource = dataSource;
        this.resolver = snapshot$Companion$$ExternalSyntheticLambda0;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void addTransferListener(TransferListener transferListener) {
        transferListener.getClass();
        this.upstreamDataSource.addTransferListener(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public final void close() {
        if (this.upstreamOpened) {
            this.upstreamOpened = false;
            this.upstreamDataSource.close();
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public final Map getResponseHeaders() {
        return this.upstreamDataSource.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri getUri() {
        Uri uri = this.upstreamDataSource.getUri();
        if (uri == null) {
            return null;
        }
        this.resolver.getClass();
        return uri;
    }

    @Override // androidx.media3.datasource.DataSource
    public final long open(DataSpec spec) {
        Long longOrNull;
        Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda0 = this.resolver;
        Intrinsics.checkNotNullParameter(spec, "spec");
        ((PlaybackEngine) snapshot$Companion$$ExternalSyntheticLambda0.f$0).getClass();
        Uri uri = spec.uri;
        String fragment = uri.getFragment();
        if (fragment != null && StringsKt__StringsJVMKt.startsWith(fragment, "sonora-skip=", false) && (longOrNull = StringsKt__StringsJVMKt.toLongOrNull(StringsKt.removePrefix(fragment, "sonora-skip="))) != null) {
            long longValue = longOrNull.longValue();
            DataSpec.Builder buildUpon = spec.buildUpon();
            buildUpon.uri = uri.buildUpon().fragment(null).build();
            buildUpon.position = spec.position + longValue;
            spec = buildUpon.build();
        }
        this.upstreamOpened = true;
        return this.upstreamDataSource.open(spec);
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        return this.upstreamDataSource.read(bArr, i, i2);
    }
}
