package kotlinx.coroutines.flow;

import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final class StartedLazily {
    public final /* synthetic */ int $r8$classId;

    public final String toString() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return "SharingStarted.Lazily";
            default:
                return "SharingStarted.Eagerly";
        }
    }
}
