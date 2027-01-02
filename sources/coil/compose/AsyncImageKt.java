package coil.compose;

import android.content.Context;
import android.os.Trace;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.InspectionModeKt;
import coil.RealImageLoader;
import coil.request.ImageRequest;
import coil.size.RealSizeResolver;
import coil.size.SizeResolver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Handshake$peerCertificates$2;

/* loaded from: classes.dex */
public abstract class AsyncImageKt {
    public static final EqualityDelegateKt$DefaultModelEqualityDelegate$1 DefaultModelEqualityDelegate = new EqualityDelegateKt$DefaultModelEqualityDelegate$1();

    /* renamed from: AsyncImage-76YX9Dk, reason: not valid java name */
    public static final void m653AsyncImage76YX9Dk(final AsyncImageState asyncImageState, final Modifier modifier, final Function1 function1, final Function1 function12, final Alignment alignment, final ContentScale contentScale, final float f, final BlendModeColorFilter blendModeColorFilter, final int i, final boolean z, ComposerImpl composerImpl, final int i2, final int i3) {
        int i4;
        int i5;
        boolean z2;
        SizeResolver sizeResolver;
        composerImpl.startRestartGroup(-421592773);
        if ((i2 & 14) == 0) {
            i4 = (composerImpl.changed(asyncImageState) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 112) == 0) {
            i4 |= composerImpl.changed((Object) null) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i4 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i4 |= composerImpl.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i2 & 57344) == 0) {
            i4 |= composerImpl.changedInstance(function12) ? 16384 : 8192;
        }
        if ((i2 & 458752) == 0) {
            i4 |= composerImpl.changed(alignment) ? 131072 : 65536;
        }
        if ((i2 & 3670016) == 0) {
            i4 |= composerImpl.changed(contentScale) ? 1048576 : 524288;
        }
        if ((i2 & 29360128) == 0) {
            i4 |= composerImpl.changed(f) ? 8388608 : 4194304;
        }
        if ((i2 & 234881024) == 0) {
            i4 |= composerImpl.changed(blendModeColorFilter) ? 67108864 : 33554432;
        }
        if ((i2 & 1879048192) == 0) {
            i4 |= composerImpl.changed(i) ? 536870912 : 268435456;
        }
        if ((i3 & 14) == 0) {
            i5 = i3 | (composerImpl.changed(z) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i4 & 1533916891) == 306783378 && (i5 & 11) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            RealSizeResolver realSizeResolver = UtilsKt.OriginalSizeResolver;
            composerImpl.startReplaceableGroup(1677680258);
            Object obj = asyncImageState.model;
            Object obj2 = Composer$Companion.Empty;
            composerImpl.startReplaceableGroup(408306591);
            if (Intrinsics.areEqual(contentScale, ContentScale.Companion.None)) {
                sizeResolver = UtilsKt.OriginalSizeResolver;
                z2 = false;
            } else {
                composerImpl.startReplaceableGroup(408309406);
                Object rememberedValue = composerImpl.rememberedValue();
                if (rememberedValue == obj2) {
                    rememberedValue = new ConstraintsSizeResolver();
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                SizeResolver sizeResolver2 = (ConstraintsSizeResolver) rememberedValue;
                z2 = false;
                composerImpl.end(false);
                sizeResolver = sizeResolver2;
            }
            composerImpl.end(z2);
            composerImpl.startReplaceableGroup(-227066702);
            Context context = (Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext);
            composerImpl.startReplaceableGroup(408319118);
            boolean changed = composerImpl.changed(context) | composerImpl.changed(obj) | composerImpl.changed(sizeResolver);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj2) {
                ImageRequest.Builder builder = new ImageRequest.Builder(context);
                builder.data = obj;
                builder.sizeResolver = sizeResolver;
                builder.resolvedLifecycle = null;
                builder.resolvedSizeResolver = null;
                builder.resolvedScale = null;
                rememberedValue2 = builder.build();
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            ImageRequest imageRequest = (ImageRequest) rememberedValue2;
            composerImpl.end(false);
            composerImpl.end(false);
            composerImpl.end(false);
            int i6 = i4 >> 6;
            int i7 = 57344 & i6;
            composerImpl.startReplaceableGroup(1645646697);
            composerImpl.startReplaceableGroup(952940650);
            Trace.beginSection("rememberAsyncImagePainter");
            try {
                ImageRequest requestOf = UtilsKt.requestOf(imageRequest, composerImpl);
                validateRequest(requestOf);
                composerImpl.startReplaceableGroup(1094691773);
                Object rememberedValue3 = composerImpl.rememberedValue();
                RealImageLoader realImageLoader = asyncImageState.imageLoader;
                if (rememberedValue3 == obj2) {
                    rememberedValue3 = new AsyncImagePainter(requestOf, realImageLoader);
                    composerImpl.updateRememberedValue(rememberedValue3);
                }
                AsyncImagePainter asyncImagePainter = (AsyncImagePainter) rememberedValue3;
                composerImpl.end(false);
                asyncImagePainter.transform = function1;
                asyncImagePainter.onState = function12;
                asyncImagePainter.contentScale = contentScale;
                asyncImagePainter.filterQuality = i;
                asyncImagePainter.isPreview = ((Boolean) composerImpl.consume(InspectionModeKt.LocalInspectionMode)).booleanValue();
                asyncImagePainter.imageLoader$delegate.setValue(realImageLoader);
                asyncImagePainter.request$delegate.setValue(requestOf);
                asyncImagePainter.onRemembered();
                composerImpl.end(false);
                Trace.endSection();
                composerImpl.end(false);
                SizeResolver sizeResolver3 = imageRequest.sizeResolver;
                Content(sizeResolver3 instanceof ConstraintsSizeResolver ? modifier.then((Modifier) sizeResolver3) : modifier, asyncImagePainter, alignment, contentScale, f, blendModeColorFilter, z, composerImpl, ((i4 << 3) & 896) | (i6 & 7168) | i7 | (458752 & i6) | (i6 & 3670016) | ((i5 << 21) & 29360128));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: coil.compose.AsyncImageKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i2 | 1);
                    int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i3);
                    AsyncImageState asyncImageState2 = AsyncImageState.this;
                    int i8 = i;
                    boolean z3 = z;
                    AsyncImageKt.m653AsyncImage76YX9Dk(asyncImageState2, modifier, function1, function12, alignment, contentScale, f, blendModeColorFilter, i8, z3, (ComposerImpl) obj3, updateChangedFlags, updateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void Content(final Modifier modifier, final AsyncImagePainter asyncImagePainter, final Alignment alignment, final ContentScale contentScale, final float f, final BlendModeColorFilter blendModeColorFilter, final boolean z, ComposerImpl composerImpl, final int i) {
        Modifier modifier2;
        int i2;
        composerImpl.startRestartGroup(777774312);
        if ((i & 14) == 0) {
            modifier2 = modifier;
            i2 = (composerImpl.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changed(asyncImagePainter) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImpl.changed((Object) null) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerImpl.changed(alignment) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= composerImpl.changed(contentScale) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= composerImpl.changed(f) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i2 |= composerImpl.changed(blendModeColorFilter) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i2 |= composerImpl.changed(z) ? 8388608 : 4194304;
        }
        if ((i2 & 23967451) == 4793490 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            RealSizeResolver realSizeResolver = UtilsKt.OriginalSizeResolver;
            Modifier then = (z ? ClipKt.clipToBounds(modifier) : modifier2).then(new ContentPainterElement(asyncImagePainter, alignment, contentScale, f, blendModeColorFilter));
            AsyncImageKt$Content$2 asyncImageKt$Content$2 = AsyncImageKt$Content$2.INSTANCE;
            composerImpl.startReplaceableGroup(544976794);
            int i3 = composerImpl.compoundKeyHash;
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, then);
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReplaceableGroup(1405779621);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(new Handshake$peerCertificates$2(14, layoutNode$Companion$Constructor$1));
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, asyncImageKt$Content$2, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$1);
            }
            composerImpl.end(true);
            composerImpl.end(false);
            composerImpl.end(false);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: coil.compose.AsyncImageKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    AsyncImagePainter asyncImagePainter2 = asyncImagePainter;
                    BlendModeColorFilter blendModeColorFilter2 = blendModeColorFilter;
                    boolean z2 = z;
                    AsyncImageKt.Content(Modifier.this, asyncImagePainter2, alignment, contentScale, f, blendModeColorFilter2, z2, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static void unsupportedData$default(String str) {
        throw new IllegalArgumentException("Unsupported type: " + str + ". " + Scale$$ExternalSyntheticOutline0.m("If you wish to display this ", str, ", use androidx.compose.foundation.Image."));
    }

    public static final void validateRequest(ImageRequest imageRequest) {
        Object obj = imageRequest.data;
        if (obj instanceof ImageRequest.Builder) {
            throw new IllegalArgumentException("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
        }
        if (obj instanceof AndroidImageBitmap) {
            unsupportedData$default("ImageBitmap");
            throw null;
        }
        if (obj instanceof ImageVector) {
            unsupportedData$default("ImageVector");
            throw null;
        }
        if (obj instanceof Painter) {
            unsupportedData$default("Painter");
            throw null;
        }
        if (imageRequest.target != null) {
            throw new IllegalArgumentException("request.target must be null.");
        }
    }
}
