package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotKt$emptyLambda$1;
import coil.ImageLoader$Builder;
import com.sonora.player.R;
import java.util.Collection;
import kotlin.collections.AbstractMap$toString$1;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes.dex */
public abstract class Wrapper_androidKt {
    public static final ViewGroup.LayoutParams DefaultLayoutParams = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, java.util.Collection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final WrappedComposition setContent(AbstractComposeView abstractComposeView, CompositionContext compositionContext, ComposableLambdaImpl composableLambdaImpl) {
        AndroidComposeView androidComposeView;
        WrappedComposition wrappedComposition;
        if (GlobalSnapshotManager.started.compareAndSet(false, true)) {
            BufferedChannel Channel$default = ChannelKt.Channel$default(1, 6, null);
            JobKt.launch$default(JobKt.CoroutineScope((CoroutineContext) AndroidUiDispatcher.Main$delegate.getValue()), null, null, new GlobalSnapshotManager$ensureStarted$1(Channel$default, null), 3);
            AbstractMap$toString$1 abstractMap$toString$1 = new AbstractMap$toString$1(7, Channel$default);
            synchronized (SnapshotKt.lock) {
                SnapshotKt.globalWriteObservers = CollectionsKt.plus(abstractMap$toString$1, (Collection) SnapshotKt.globalWriteObservers);
            }
            SnapshotKt.advanceGlobalSnapshot(SnapshotKt$emptyLambda$1.INSTANCE$1);
        }
        if (abstractComposeView.getChildCount() > 0) {
            View childAt = abstractComposeView.getChildAt(0);
            if (childAt instanceof AndroidComposeView) {
                androidComposeView = (AndroidComposeView) childAt;
                if (androidComposeView == null) {
                    androidComposeView = new AndroidComposeView(abstractComposeView.getContext(), compositionContext.getEffectCoroutineContext());
                    abstractComposeView.addView(androidComposeView.getView(), DefaultLayoutParams);
                }
                CompositionImpl compositionImpl = new CompositionImpl(compositionContext, new ImageLoader$Builder(androidComposeView.getRoot()));
                Object tag = androidComposeView.getView().getTag(R.id.wrapped_composition_tag);
                wrappedComposition = tag instanceof WrappedComposition ? (WrappedComposition) tag : null;
                if (wrappedComposition == null) {
                    wrappedComposition = new WrappedComposition(androidComposeView, compositionImpl);
                    androidComposeView.getView().setTag(R.id.wrapped_composition_tag, wrappedComposition);
                }
                wrappedComposition.setContent(composableLambdaImpl);
                if (!Intrinsics.areEqual(androidComposeView.getCoroutineContext(), compositionContext.getEffectCoroutineContext())) {
                    androidComposeView.setCoroutineContext(compositionContext.getEffectCoroutineContext());
                }
                return wrappedComposition;
            }
        } else {
            abstractComposeView.removeAllViews();
        }
        androidComposeView = null;
        if (androidComposeView == null) {
        }
        CompositionImpl compositionImpl2 = new CompositionImpl(compositionContext, new ImageLoader$Builder(androidComposeView.getRoot()));
        Object tag2 = androidComposeView.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof WrappedComposition) {
        }
        if (wrappedComposition == null) {
        }
        wrappedComposition.setContent(composableLambdaImpl);
        if (!Intrinsics.areEqual(androidComposeView.getCoroutineContext(), compositionContext.getEffectCoroutineContext())) {
        }
        return wrappedComposition;
    }
}
