package com.google.android.gms.common.api.internal;

import androidx.compose.ui.text.platform.AndroidTextPaint_androidKt;
import androidx.compose.ui.text.platform.DefaultImpl$getFontLoadState$initCallback$1;
import androidx.compose.ui.text.platform.ImmutableBool;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class zabn implements Runnable {
    public final /* synthetic */ int $r8$classId = 0;
    public final int zaa;
    public final Object zab;

    public zabn(zabq zabqVar, int i) {
        this.zab = zabqVar;
        this.zaa = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((zabq) this.zab).zaI(this.zaa);
                break;
            default:
                ArrayList arrayList = (ArrayList) this.zab;
                int size = arrayList.size();
                int i = 0;
                if (this.zaa == 1) {
                    while (i < size) {
                        DefaultImpl$getFontLoadState$initCallback$1 defaultImpl$getFontLoadState$initCallback$1 = (DefaultImpl$getFontLoadState$initCallback$1) arrayList.get(i);
                        defaultImpl$getFontLoadState$initCallback$1.$mutableLoaded.setValue(Boolean.TRUE);
                        defaultImpl$getFontLoadState$initCallback$1.this$0.block = new ImmutableBool(true);
                        i++;
                    }
                    break;
                } else {
                    while (i < size) {
                        ((DefaultImpl$getFontLoadState$initCallback$1) arrayList.get(i)).this$0.block = AndroidTextPaint_androidKt.Falsey;
                        i++;
                    }
                    break;
                }
        }
    }

    public zabn(List list, int i, Throwable th) {
        FragmentManager$FragmentIntentSenderContract.checkNotNull(list, "initCallbacks cannot be null");
        this.zab = new ArrayList(list);
        this.zaa = i;
    }
}
