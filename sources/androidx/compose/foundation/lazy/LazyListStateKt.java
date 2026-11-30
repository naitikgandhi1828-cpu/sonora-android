package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.loader.app.LoaderManagerImpl;
import kotlin.collections.EmptyList;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public abstract class LazyListStateKt {
    public static final float DeltaThresholdForScrollAnimation = 1;
    public static final LazyListMeasureResult EmptyLazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, new LazyListStateKt$EmptyLazyListMeasureResult$1(0), 0.0f, false, JobKt.CoroutineScope(EmptyCoroutineContext.INSTANCE), DensityKt.Density$default(), MathKt.Constraints$default(0, 0, 15), EmptyList.INSTANCE, 0, 0, 0, false, Orientation.Vertical, 0, 0);

    public static final LazyListState rememberLazyListState(ComposerImpl composerImpl) {
        int i = 0;
        Object[] objArr = new Object[0];
        LoaderManagerImpl loaderManagerImpl = LazyListState.Saver;
        boolean changed = composerImpl.changed(0) | composerImpl.changed(0);
        Object rememberedValue = composerImpl.rememberedValue();
        if (changed || rememberedValue == Composer$Companion.Empty) {
            rememberedValue = new LazyListStateKt$rememberLazyListState$1$1(i, i, 0);
            composerImpl.updateRememberedValue(rememberedValue);
        }
        return (LazyListState) MathHelpersKt.rememberSaveable(objArr, loaderManagerImpl, (Function0) rememberedValue, composerImpl, 0, 4);
    }
}
