package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.IconButtonTokens;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.BlendModeColorFilterHelper;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.GroupComponent;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorComponent;
import androidx.compose.ui.graphics.vector.VectorPainter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Density;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.tracing.Trace;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt$splitToSequence$1;

/* loaded from: classes.dex */
public abstract class IconKt {
    public static final Modifier DefaultIconSizeModifier = SizeKt.m103size3ABfNKs(Modifier.Companion.$$INSTANCE, IconButtonTokens.IconSize);

    /* renamed from: Icon-ww6aTOc, reason: not valid java name */
    public static final void m209Iconww6aTOc(ImageVector imageVector, String str, Modifier modifier, long j, ComposerImpl composerImpl, int i) {
        int i2;
        BlendModeColorFilter blendModeColorFilter;
        composerImpl.startRestartGroup(-126890956);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(imageVector) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(j) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startDefaults();
            if ((i & 1) != 0 && !composerImpl.getDefaultsInvalid()) {
                composerImpl.skipToGroupEnd();
            }
            composerImpl.endDefaults();
            Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            float f = imageVector.genId;
            boolean changed = composerImpl.changed((Float.floatToRawIntBits(density.getDensity()) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
            Object rememberedValue = composerImpl.rememberedValue();
            if (changed || rememberedValue == Composer$Companion.Empty) {
                GroupComponent groupComponent = new GroupComponent();
                Trace.createGroupComponent(groupComponent, imageVector.root);
                long Size = FragmentManager$FragmentIntentSenderContract.Size(density.mo59toPx0680j_4(imageVector.defaultWidth), density.mo59toPx0680j_4(imageVector.defaultHeight));
                float f2 = imageVector.viewportWidth;
                if (Float.isNaN(f2)) {
                    f2 = Size.m294getWidthimpl(Size);
                }
                float f3 = imageVector.viewportHeight;
                if (Float.isNaN(f3)) {
                    f3 = Size.m292getHeightimpl(Size);
                }
                long Size2 = FragmentManager$FragmentIntentSenderContract.Size(f2, f3);
                VectorPainter vectorPainter = new VectorPainter(groupComponent);
                long j2 = imageVector.tintColor;
                if (j2 != 16) {
                    BlendModeColorFilterHelper blendModeColorFilterHelper = BlendModeColorFilterHelper.INSTANCE;
                    int i3 = imageVector.tintBlendMode;
                    blendModeColorFilter = new BlendModeColorFilter(j2, i3, blendModeColorFilterHelper.m308BlendModeColorFilterxETnrds(j2, i3));
                } else {
                    blendModeColorFilter = null;
                }
                vectorPainter.size$delegate.setValue(new Size(Size));
                vectorPainter.autoMirror$delegate.setValue(Boolean.valueOf(imageVector.autoMirror));
                VectorComponent vectorComponent = vectorPainter.vector;
                vectorComponent.intrinsicColorFilter$delegate.setValue(blendModeColorFilter);
                vectorComponent.viewportSize$delegate.setValue(new Size(Size2));
                vectorComponent.name = imageVector.name;
                composerImpl.updateRememberedValue(vectorPainter);
                rememberedValue = vectorPainter;
            }
            m210Iconww6aTOc((VectorPainter) rememberedValue, str, modifier, j, composerImpl, (i2 & 112) | 8 | (i2 & 896) | (i2 & 7168));
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new IconKt$Icon$1(imageVector, str, modifier, j, i, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x010c, code lost:
    
        if (java.lang.Float.isInfinite(androidx.compose.ui.geometry.Size.m292getHeightimpl(r9)) != false) goto L78;
     */
    /* renamed from: Icon-ww6aTOc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m210Iconww6aTOc(VectorPainter vectorPainter, String str, Modifier modifier, long j, ComposerImpl composerImpl, int i) {
        int i2;
        boolean z;
        Modifier modifier2;
        composerImpl.startRestartGroup(-2142239481);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(vectorPainter) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(j) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startDefaults();
            if ((i & 1) != 0 && !composerImpl.getDefaultsInvalid()) {
                composerImpl.skipToGroupEnd();
            }
            composerImpl.endDefaults();
            boolean z2 = (((i2 & 7168) ^ 3072) > 2048 && composerImpl.changed(j)) || (i2 & 3072) == 2048;
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (z2 || rememberedValue == neverEqualPolicy) {
                rememberedValue = Color.m314equalsimpl0(j, Color.Unspecified) ? null : new BlendModeColorFilter(j, 5, BlendModeColorFilterHelper.INSTANCE.m308BlendModeColorFilterxETnrds(j, 5));
                composerImpl.updateRememberedValue(rememberedValue);
            }
            BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) rememberedValue;
            composerImpl.startReplaceGroup(-2144891392);
            Modifier modifier3 = Modifier.Companion.$$INSTANCE;
            if (str != null) {
                boolean z3 = (i2 & 112) == 32;
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (z3 || rememberedValue2 == neverEqualPolicy) {
                    rememberedValue2 = new StringsKt__StringsKt$splitToSequence$1(str, 2);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                z = false;
                modifier2 = SemanticsModifierKt.semantics(modifier3, false, (Function1) rememberedValue2);
            } else {
                z = false;
                modifier2 = modifier3;
            }
            composerImpl.end(z);
            if (!Size.m291equalsimpl0(vectorPainter.mo394getIntrinsicSizeNHjbRc(), 9205357640488583168L)) {
                long mo394getIntrinsicSizeNHjbRc = vectorPainter.mo394getIntrinsicSizeNHjbRc();
                if (Float.isInfinite(Size.m294getWidthimpl(mo394getIntrinsicSizeNHjbRc))) {
                }
                BoxKt.Box(ClipKt.paint$default(modifier.then(modifier3), vectorPainter, null, ContentScale.Companion.Fit, 0.0f, blendModeColorFilter, 22).then(modifier2), composerImpl, 0);
            }
            modifier3 = DefaultIconSizeModifier;
            BoxKt.Box(ClipKt.paint$default(modifier.then(modifier3), vectorPainter, null, ContentScale.Companion.Fit, 0.0f, blendModeColorFilter, 22).then(modifier2), composerImpl, 0);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new IconKt$Icon$1(vectorPainter, str, modifier, j, i, 1);
        }
    }
}
