package androidx.compose.ui.platform;

import androidx.compose.ui.text.font.Font$ResourceLoader;
import java.lang.reflect.Method;
import kotlin.coroutines.CoroutineContext;

/* loaded from: classes.dex */
public final class AndroidFontResourceLoader implements CoroutineContext.Key, Font$ResourceLoader {
    public static final /* synthetic */ AndroidFontResourceLoader $$INSTANCE = new AndroidFontResourceLoader();
    public static final WindowRecomposerFactory$Companion$$ExternalSyntheticLambda0 LifecycleAware = new WindowRecomposerFactory$Companion$$ExternalSyntheticLambda0();

    public static final boolean access$getIsShowingLayoutBounds() {
        Class cls = AndroidComposeView.systemPropertiesClass;
        try {
            if (AndroidComposeView.systemPropertiesClass == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                AndroidComposeView.systemPropertiesClass = cls2;
                AndroidComposeView.getBooleanMethod = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = AndroidComposeView.getBooleanMethod;
            Object invoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = invoke instanceof Boolean ? (Boolean) invoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
