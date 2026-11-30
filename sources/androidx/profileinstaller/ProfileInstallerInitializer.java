package androidx.profileinstaller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1;
import androidx.startup.Initializer;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.util.Collections;
import java.util.List;
import okio.Path;

/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements Initializer {

    public abstract class Choreographer16Impl {
        public static void postFrameCallback(Runnable runnable) {
            Choreographer.getInstance().postFrameCallback(new TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1(runnable, 1));
        }
    }

    public abstract class Handler28Impl {
        public static Handler createAsync(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    @Override // androidx.startup.Initializer
    public final Object create(Context context) {
        Choreographer16Impl.postFrameCallback(new MediaLibrary$$ExternalSyntheticLambda5(this, 25, context.getApplicationContext()));
        return new Path.Companion(15);
    }

    @Override // androidx.startup.Initializer
    public final List dependencies() {
        return Collections.emptyList();
    }
}
