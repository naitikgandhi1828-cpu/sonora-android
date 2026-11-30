package androidx.compose.ui.platform;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2;
import androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.node.Snake;
import coil.network.HttpException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public abstract class PlatformTextInputModifierNodeKt {
    public static final StaticProvidableCompositionLocal LocalChainedPlatformTextInputInterceptor = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalDensity$1.INSTANCE$28);

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void establishTextInputSession(LegacyAdaptingPlatformTextInputModifierNode legacyAdaptingPlatformTextInputModifierNode, AndroidLegacyPlatformTextInputServiceAdapter$startInput$2 androidLegacyPlatformTextInputServiceAdapter$startInput$2, ContinuationImpl continuationImpl) {
        PlatformTextInputModifierNodeKt$establishTextInputSession$1 platformTextInputModifierNodeKt$establishTextInputSession$1;
        int i;
        if (continuationImpl instanceof PlatformTextInputModifierNodeKt$establishTextInputSession$1) {
            platformTextInputModifierNodeKt$establishTextInputSession$1 = (PlatformTextInputModifierNodeKt$establishTextInputSession$1) continuationImpl;
            int i2 = platformTextInputModifierNodeKt$establishTextInputSession$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                platformTextInputModifierNodeKt$establishTextInputSession$1.label = i2 - Integer.MIN_VALUE;
                Object obj = platformTextInputModifierNodeKt$establishTextInputSession$1.result;
                i = platformTextInputModifierNodeKt$establishTextInputSession$1.label;
                if (i == 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    throw new HttpException();
                }
                ResultKt.throwOnFailure(obj);
                if (!legacyAdaptingPlatformTextInputModifierNode.node.isAttached) {
                    throw new IllegalArgumentException("establishTextInputSession called from an unattached node");
                }
                Owner requireOwner = Snake.requireOwner(legacyAdaptingPlatformTextInputModifierNode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMap = (PersistentCompositionLocalHashMap) Snake.requireLayoutNode(legacyAdaptingPlatformTextInputModifierNode).compositionLocalMap;
                persistentCompositionLocalHashMap.getClass();
                if (AnchoredGroupPath.read(persistentCompositionLocalHashMap, LocalChainedPlatformTextInputInterceptor) != null) {
                    throw new ClassCastException();
                }
                platformTextInputModifierNodeKt$establishTextInputSession$1.label = 1;
                interceptedTextInputSession(requireOwner, androidLegacyPlatformTextInputServiceAdapter$startInput$2, platformTextInputModifierNodeKt$establishTextInputSession$1);
                return;
            }
        }
        platformTextInputModifierNodeKt$establishTextInputSession$1 = new PlatformTextInputModifierNodeKt$establishTextInputSession$1(continuationImpl);
        Object obj2 = platformTextInputModifierNodeKt$establishTextInputSession$1.result;
        i = platformTextInputModifierNodeKt$establishTextInputSession$1.label;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void interceptedTextInputSession(Owner owner, AndroidLegacyPlatformTextInputServiceAdapter$startInput$2 androidLegacyPlatformTextInputServiceAdapter$startInput$2, ContinuationImpl continuationImpl) {
        PlatformTextInputModifierNodeKt$interceptedTextInputSession$1 platformTextInputModifierNodeKt$interceptedTextInputSession$1;
        int i;
        if (continuationImpl instanceof PlatformTextInputModifierNodeKt$interceptedTextInputSession$1) {
            platformTextInputModifierNodeKt$interceptedTextInputSession$1 = (PlatformTextInputModifierNodeKt$interceptedTextInputSession$1) continuationImpl;
            int i2 = platformTextInputModifierNodeKt$interceptedTextInputSession$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                platformTextInputModifierNodeKt$interceptedTextInputSession$1.label = i2 - Integer.MIN_VALUE;
                Object obj = platformTextInputModifierNodeKt$interceptedTextInputSession$1.result;
                i = platformTextInputModifierNodeKt$interceptedTextInputSession$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    platformTextInputModifierNodeKt$interceptedTextInputSession$1.label = 1;
                    ((AndroidComposeView) owner).textInputSession(androidLegacyPlatformTextInputServiceAdapter$startInput$2, platformTextInputModifierNodeKt$interceptedTextInputSession$1);
                    return;
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        throw new HttpException();
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    throw new HttpException();
                }
            }
        }
        platformTextInputModifierNodeKt$interceptedTextInputSession$1 = new PlatformTextInputModifierNodeKt$interceptedTextInputSession$1(continuationImpl);
        Object obj2 = platformTextInputModifierNodeKt$interceptedTextInputSession$1.result;
        i = platformTextInputModifierNodeKt$interceptedTextInputSession$1.label;
        if (i != 0) {
        }
    }
}
