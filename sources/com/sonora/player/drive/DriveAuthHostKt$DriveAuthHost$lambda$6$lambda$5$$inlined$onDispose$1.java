package com.sonora.player.drive;

import androidx.activity.ComponentActivity$$ExternalSyntheticLambda5;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.lifecycle.Lifecycle;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Map;

/* loaded from: classes.dex */
public final class DriveAuthHostKt$DriveAuthHost$lambda$6$lambda$5$$inlined$onDispose$1 implements DisposableEffectResult {
    public final /* synthetic */ Object $auth$inlined;
    public final /* synthetic */ Object $lifecycle$inlined;
    public final /* synthetic */ Object $observer$inlined;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DriveAuthHostKt$DriveAuthHost$lambda$6$lambda$5$$inlined$onDispose$1(Object obj, Object obj2, Object obj3, int i) {
        this.$r8$classId = i;
        this.$lifecycle$inlined = obj;
        this.$observer$inlined = obj2;
        this.$auth$inlined = obj3;
    }

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Lifecycle) this.$lifecycle$inlined).removeObserver((ComponentActivity$$ExternalSyntheticLambda5) this.$observer$inlined);
                ((GoogleDriveAuth) this.$auth$inlined).hostCount = Math.max(0, r5.hostCount - 1);
                break;
            case 1:
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.$lifecycle$inlined;
                Object obj = this.$observer$inlined;
                snapshotStateList.remove(obj);
                ((AnimatedContentTransitionScopeImpl) this.$auth$inlined).targetSizeMap.remove(obj);
                break;
            default:
                SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) this.$observer$inlined;
                Map map = saveableStateHolderImpl.savedStates;
                SaveableStateHolderImpl.RegistryHolder registryHolder = (SaveableStateHolderImpl.RegistryHolder) this.$lifecycle$inlined;
                if (registryHolder.shouldSave) {
                    Map performSave = registryHolder.registry.performSave();
                    boolean isEmpty = performSave.isEmpty();
                    Object obj2 = registryHolder.key;
                    if (isEmpty) {
                        map.remove(obj2);
                    } else {
                        map.put(obj2, performSave);
                    }
                }
                saveableStateHolderImpl.registryHolders.remove(this.$auth$inlined);
                break;
        }
    }
}
