package androidx.activity.compose;

import androidx.activity.ComponentActivity$activityResultRegistry$1;
import androidx.activity.result.ActivityResultRegistry$register$3;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class ManagedActivityResultLauncher extends TextUnitKt {
    public final ActivityResultLauncherHolder launcher;

    public ManagedActivityResultLauncher(ActivityResultLauncherHolder activityResultLauncherHolder) {
        this.launcher = activityResultLauncherHolder;
    }

    public final void launch(Object obj) {
        Unit unit;
        ActivityResultRegistry$register$3 activityResultRegistry$register$3 = this.launcher.launcher;
        if (activityResultRegistry$register$3 != null) {
            ComponentActivity$activityResultRegistry$1 componentActivity$activityResultRegistry$1 = activityResultRegistry$register$3.this$0;
            LinkedHashMap linkedHashMap = componentActivity$activityResultRegistry$1.keyToRc;
            String str = activityResultRegistry$register$3.$key;
            Object obj2 = linkedHashMap.get(str);
            FragmentManager$FragmentIntentSenderContract fragmentManager$FragmentIntentSenderContract = activityResultRegistry$register$3.$contract;
            if (obj2 == null) {
                throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + fragmentManager$FragmentIntentSenderContract + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
            }
            int intValue = ((Number) obj2).intValue();
            ArrayList arrayList = componentActivity$activityResultRegistry$1.launchedKeys;
            arrayList.add(str);
            try {
                componentActivity$activityResultRegistry$1.onLaunch(intValue, fragmentManager$FragmentIntentSenderContract, obj);
                unit = Unit.INSTANCE;
            } catch (Exception e) {
                arrayList.remove(str);
                throw e;
            }
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }
}
