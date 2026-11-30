package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Iterator;
import kotlin.Unit;
import kotlinx.coroutines.channels.BufferedChannel;

/* loaded from: classes.dex */
public final class zzcf extends ContentObserver {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcf(zzcg zzcgVar) {
        super(null);
        this.zza = zzcgVar;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                zzcg zzcgVar = (zzcg) this.zza;
                synchronized (zzcgVar.zzg) {
                    zzcgVar.zzh = null;
                    zzcv.zzi.incrementAndGet();
                }
                synchronized (zzcgVar) {
                    try {
                        Iterator it = zzcgVar.zzi.iterator();
                        if (it.hasNext()) {
                            if (it.next() != null) {
                                throw new ClassCastException();
                            }
                            throw null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                super.onChange(z);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcf(BufferedChannel bufferedChannel, Handler handler) {
        super(handler);
        this.zza = bufferedChannel;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        switch (this.$r8$classId) {
            case 1:
                ((BufferedChannel) this.zza).mo743trySendJP2dKIU(Unit.INSTANCE);
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }
}
