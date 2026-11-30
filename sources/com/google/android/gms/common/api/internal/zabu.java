package com.google.android.gms.common.api.internal;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.datasource.DataSource;
import androidx.media3.exoplayer.ExoPlayer$Builder$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.source.MediaSource$Factory;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.extractor.DefaultExtractorsFactory;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.Api$Client;
import com.google.android.gms.common.api.internal.zabu;
import com.google.android.gms.common.internal.BaseGmsClient$ConnectionProgressReportCallbacks;
import com.google.android.gms.tasks.zzi;
import com.google.common.base.Supplier;
import java.lang.reflect.GenericDeclaration;
import java.util.HashMap;
import okio.Path;

/* loaded from: classes.dex */
public final class zabu implements BaseGmsClient$ConnectionProgressReportCallbacks {
    public Object zaa;
    public final Object zab;
    public final Object zac;
    public Object zad;
    public Object zae;
    public boolean zaf;

    public zabu(GoogleApiManager googleApiManager, Api$Client api$Client, ApiKey apiKey) {
        this.zaa = googleApiManager;
        this.zad = null;
        this.zae = null;
        this.zaf = false;
        this.zab = api$Client;
        this.zac = apiKey;
    }

    public Supplier loadSupplier(int i) {
        Supplier supplier;
        final int i2 = 2;
        final int i3 = 1;
        final int i4 = 3;
        HashMap hashMap = (HashMap) this.zac;
        Supplier supplier2 = (Supplier) hashMap.get(Integer.valueOf(i));
        if (supplier2 != null) {
            return supplier2;
        }
        final DataSource.Factory factory = (DataSource.Factory) this.zae;
        factory.getClass();
        if (i == 0) {
            final GenericDeclaration asSubclass = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(MediaSource$Factory.class);
            final int i5 = 0;
            supplier = new Supplier() { // from class: androidx.media3.exoplayer.source.DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda0
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    switch (i5) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            return DefaultMediaSourceFactory.access$100((Class) asSubclass, factory);
                        case 1:
                            return DefaultMediaSourceFactory.access$100((Class) asSubclass, factory);
                        case 2:
                            return DefaultMediaSourceFactory.access$100((Class) asSubclass, factory);
                        default:
                            return new ProgressiveMediaSource.Factory(factory, (DefaultExtractorsFactory) ((zabu) asSubclass).zab);
                    }
                }
            };
        } else if (i == 1) {
            final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(MediaSource$Factory.class);
            supplier = new Supplier() { // from class: androidx.media3.exoplayer.source.DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda0
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    switch (i3) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            return DefaultMediaSourceFactory.access$100((Class) asSubclass2, factory);
                        case 1:
                            return DefaultMediaSourceFactory.access$100((Class) asSubclass2, factory);
                        case 2:
                            return DefaultMediaSourceFactory.access$100((Class) asSubclass2, factory);
                        default:
                            return new ProgressiveMediaSource.Factory(factory, (DefaultExtractorsFactory) ((zabu) asSubclass2).zab);
                    }
                }
            };
        } else if (i == 2) {
            final GenericDeclaration asSubclass3 = Class.forName("androidx.media3.exoplayer.hls.HlsMediaSource$Factory").asSubclass(MediaSource$Factory.class);
            supplier = new Supplier() { // from class: androidx.media3.exoplayer.source.DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda0
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    switch (i2) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            return DefaultMediaSourceFactory.access$100((Class) asSubclass3, factory);
                        case 1:
                            return DefaultMediaSourceFactory.access$100((Class) asSubclass3, factory);
                        case 2:
                            return DefaultMediaSourceFactory.access$100((Class) asSubclass3, factory);
                        default:
                            return new ProgressiveMediaSource.Factory(factory, (DefaultExtractorsFactory) ((zabu) asSubclass3).zab);
                    }
                }
            };
        } else if (i == 3) {
            supplier = new ExoPlayer$Builder$$ExternalSyntheticLambda0(i4, Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(MediaSource$Factory.class));
        } else {
            if (i != 4) {
                throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("Unrecognized contentType: ", i));
            }
            supplier = new Supplier() { // from class: androidx.media3.exoplayer.source.DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda0
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    switch (i4) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            return DefaultMediaSourceFactory.access$100((Class) this, factory);
                        case 1:
                            return DefaultMediaSourceFactory.access$100((Class) this, factory);
                        case 2:
                            return DefaultMediaSourceFactory.access$100((Class) this, factory);
                        default:
                            return new ProgressiveMediaSource.Factory(factory, (DefaultExtractorsFactory) ((zabu) this).zab);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), supplier);
        return supplier;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient$ConnectionProgressReportCallbacks
    public void onReportServiceBinding(ConnectionResult connectionResult) {
        ((GoogleApiManager) this.zaa).zar.post(new zzi(5, (Object) this, (Object) connectionResult, false));
    }

    public void zae(ConnectionResult connectionResult) {
        zabq zabqVar = (zabq) ((GoogleApiManager) this.zaa).zan.get((ApiKey) this.zac);
        if (zabqVar != null) {
            zabqVar.zas(connectionResult);
        }
    }

    public zabu(DefaultExtractorsFactory defaultExtractorsFactory, Path.Companion companion) {
        this.zab = defaultExtractorsFactory;
        this.zaa = companion;
        this.zac = new HashMap();
        this.zad = new HashMap();
        this.zaf = true;
    }
}
