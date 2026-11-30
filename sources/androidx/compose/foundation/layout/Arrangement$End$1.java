package androidx.compose.foundation.layout;

import android.view.View;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material3.ScaffoldKt$Scaffold$1$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.graphics.Insets;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class Arrangement$End$1 implements Arrangement.Horizontal {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Arrangement$End$1(int i) {
        this.$r8$classId = i;
    }

    public static final AndroidWindowInsets access$systemInsets(String str, int i) {
        WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
        return new AndroidWindowInsets(str, i);
    }

    public static final ValueInsets access$valueInsetsIgnoringVisibility(String str, int i) {
        WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
        return new ValueInsets(OffsetKt.toInsetsValues(Insets.NONE), str);
    }

    public static WindowInsetsHolder current(ComposerImpl composerImpl) {
        WindowInsetsHolder windowInsetsHolder;
        View view = (View) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalView);
        WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
        synchronized (weakHashMap) {
            try {
                Object obj = weakHashMap.get(view);
                if (obj == null) {
                    obj = new WindowInsetsHolder(view);
                    weakHashMap.put(view, obj);
                }
                windowInsetsHolder = (WindowInsetsHolder) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean changedInstance = composerImpl.changedInstance(windowInsetsHolder) | composerImpl.changedInstance(view);
        Object rememberedValue = composerImpl.rememberedValue();
        if (changedInstance || rememberedValue == Composer$Companion.Empty) {
            rememberedValue = new ScaffoldKt$Scaffold$1$1(windowInsetsHolder, 16, view);
            composerImpl.updateRememberedValue(rememberedValue);
        }
        AnchoredGroupPath.DisposableEffect(windowInsetsHolder, (Function1) rememberedValue, composerImpl);
        return windowInsetsHolder;
    }

    @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
    public void arrange(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (layoutDirection != LayoutDirection.Ltr) {
                    Arrangement.placeLeftOrTop$foundation_layout_release(iArr, iArr2, true);
                    break;
                } else {
                    Arrangement.placeRightOrBottom$foundation_layout_release(i, iArr, iArr2, false);
                    break;
                }
            case 1:
                Arrangement.placeLeftOrTop$foundation_layout_release(iArr, iArr2, false);
                break;
            case 2:
                Arrangement.placeRightOrBottom$foundation_layout_release(i, iArr, iArr2, false);
                break;
            default:
                if (layoutDirection != LayoutDirection.Ltr) {
                    Arrangement.placeRightOrBottom$foundation_layout_release(i, iArr, iArr2, true);
                    break;
                } else {
                    Arrangement.placeLeftOrTop$foundation_layout_release(iArr, iArr2, false);
                    break;
                }
        }
    }

    public String toString() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return "Arrangement#End";
            case 1:
                return "AbsoluteArrangement#Left";
            case 2:
                return "AbsoluteArrangement#Right";
            case 3:
                return "Arrangement#Start";
            default:
                return super.toString();
        }
    }
}
