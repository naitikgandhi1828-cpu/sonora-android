package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final class ComposerImpl$derivedStateObserver$1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    public /* synthetic */ ComposerImpl$derivedStateObserver$1(int i, Object obj) {
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    public final void done() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) this.this$0;
                composerImpl.childrenComposing--;
                break;
            default:
                SnapshotStateObserver.ObservedScopeMap observedScopeMap = (SnapshotStateObserver.ObservedScopeMap) this.this$0;
                observedScopeMap.deriveStateScopeCount--;
                break;
        }
    }

    public final void start() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((ComposerImpl) this.this$0).childrenComposing++;
                break;
            default:
                ((SnapshotStateObserver.ObservedScopeMap) this.this$0).deriveStateScopeCount++;
                break;
        }
    }
}
