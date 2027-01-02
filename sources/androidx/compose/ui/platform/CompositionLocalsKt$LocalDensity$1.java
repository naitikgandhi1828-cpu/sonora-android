package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.foundation.layout.OffsetKt;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class CompositionLocalsKt$LocalDensity$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$1 = new CompositionLocalsKt$LocalDensity$1(0, 1);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$2 = new CompositionLocalsKt$LocalDensity$1(0, 2);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$3 = new CompositionLocalsKt$LocalDensity$1(0, 3);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$4 = new CompositionLocalsKt$LocalDensity$1(0, 4);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$5 = new CompositionLocalsKt$LocalDensity$1(0, 5);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$6 = new CompositionLocalsKt$LocalDensity$1(0, 6);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$7 = new CompositionLocalsKt$LocalDensity$1(0, 7);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$8 = new CompositionLocalsKt$LocalDensity$1(0, 8);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$9 = new CompositionLocalsKt$LocalDensity$1(0, 9);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$10 = new CompositionLocalsKt$LocalDensity$1(0, 10);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$11 = new CompositionLocalsKt$LocalDensity$1(0, 11);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE = new CompositionLocalsKt$LocalDensity$1(0, 0);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$12 = new CompositionLocalsKt$LocalDensity$1(0, 12);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$13 = new CompositionLocalsKt$LocalDensity$1(0, 13);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$14 = new CompositionLocalsKt$LocalDensity$1(0, 14);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$15 = new CompositionLocalsKt$LocalDensity$1(0, 15);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$16 = new CompositionLocalsKt$LocalDensity$1(0, 16);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$17 = new CompositionLocalsKt$LocalDensity$1(0, 17);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$18 = new CompositionLocalsKt$LocalDensity$1(0, 18);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$19 = new CompositionLocalsKt$LocalDensity$1(0, 19);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$20 = new CompositionLocalsKt$LocalDensity$1(0, 20);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$21 = new CompositionLocalsKt$LocalDensity$1(0, 21);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$22 = new CompositionLocalsKt$LocalDensity$1(0, 22);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$23 = new CompositionLocalsKt$LocalDensity$1(0, 23);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$24 = new CompositionLocalsKt$LocalDensity$1(0, 24);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$25 = new CompositionLocalsKt$LocalDensity$1(0, 25);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$26 = new CompositionLocalsKt$LocalDensity$1(0, 26);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$27 = new CompositionLocalsKt$LocalDensity$1(0, 27);
    public static final CompositionLocalsKt$LocalDensity$1 INSTANCE$28 = new CompositionLocalsKt$LocalDensity$1(0, 28);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CompositionLocalsKt$LocalDensity$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Choreographer choreographer;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalDensity");
                throw null;
            case 1:
                AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalConfiguration");
                throw null;
            case 2:
                AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalContext");
                throw null;
            case 3:
                AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalImageVectorCache");
                throw null;
            case 4:
                AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalResourceIdCache");
                throw null;
            case OffsetKt.Right /* 5 */:
                AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalSavedStateRegistryOwner");
                throw null;
            case OffsetKt.End /* 6 */:
                AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalView");
                throw null;
            case 7:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    choreographer = (Choreographer) JobKt.runBlocking(MainDispatcherLoader.dispatcher, new AndroidUiDispatcher$Companion$Main$2$dispatcher$1(2, null));
                }
                AndroidUiDispatcher androidUiDispatcher = new AndroidUiDispatcher(choreographer, Handler.createAsync(Looper.getMainLooper()));
                return Lifecycles.plus(androidUiDispatcher, androidUiDispatcher.frameClock);
            case 8:
            case OffsetKt.Start /* 9 */:
                return null;
            case OffsetKt.Left /* 10 */:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalAutofillTree");
                throw null;
            case 11:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalClipboardManager");
                throw null;
            case 12:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalFocusManager");
                throw null;
            case 13:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalFontFamilyResolver");
                throw null;
            case 14:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalFontLoader");
                throw null;
            case OffsetKt.Horizontal /* 15 */:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalGraphicsContext");
                throw null;
            case 16:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalHapticFeedback");
                throw null;
            case 17:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalInputManager");
                throw null;
            case 18:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalLayoutDirection");
                throw null;
            case 19:
                return null;
            case 20:
                return Boolean.FALSE;
            case 21:
            case 22:
                return null;
            case 23:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalTextToolbar");
                throw null;
            case 24:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalUriHandler");
                throw null;
            case 25:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalViewConfiguration");
                throw null;
            case 26:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalWindowInfo");
                throw null;
            case 27:
                return Boolean.FALSE;
            default:
                return null;
        }
    }
}
