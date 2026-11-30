package androidx.compose.ui.util;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RenderNode;
import android.hardware.display.DisplayManager;
import android.view.Display;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerV29;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.DensityWithConverter;
import androidx.compose.ui.unit.LinearFontScaleConverter;
import androidx.compose.ui.unit.fontscaling.FontScaleConverter;
import androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory;
import androidx.core.view.WindowCompat;
import coil.util.Collections;
import com.google.android.gms.tasks.zzw;
import com.sonora.player.library.Track;
import com.sonora.player.ui.browse.BrowseViewsKt$AlbumSheet$1;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda12;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.SheetDetents;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.player.InfoRow;
import com.sonora.player.ui.player.PlayerEntryKt$$ExternalSyntheticLambda3;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public abstract class MathHelpersKt {
    public static ImageVector _airplay;
    public static ImageVector _bolt;
    public static ImageVector _contentCopy;
    public static ImageVector _earbuds;
    public static ImageVector _folder;
    public static ImageVector _forward10;
    public static ImageVector _info;
    public static ImageVector _logout;
    public static ImageVector _merge;
    public static ImageVector _pause;
    public static ImageVector _repeat;
    public static ImageVector _searchOff;
    public static ImageVector _settings;
    public static ImageVector _stadium;
    public static ImageVector _tv;
    public static ImageVector _volumeUp;

    public static final DensityWithConverter Density(Context context) {
        float f = context.getResources().getConfiguration().fontScale;
        float f2 = context.getResources().getDisplayMetrics().density;
        FontScaleConverter forScale = FontScaleConverterFactory.forScale(f);
        if (forScale == null) {
            forScale = new LinearFontScaleConverter(f);
        }
        return new DensityWithConverter(f2, f, forScale);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InfoLine(InfoRow infoRow, Function0 function0, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        Function0 function02;
        Function0 function03;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(371946139);
        if ((i & 6) == 0) {
            i3 = i | (composerImpl.changed(infoRow) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            function02 = function0;
            i3 |= composerImpl.changedInstance(function0) ? 32 : 16;
            if ((i3 & 19) == 18 || !composerImpl.getSkipping()) {
                Function0 function04 = i4 == 0 ? null : function02;
                ListsKt.ThemedRow(null, false, function04, null, null, Alignment.Companion.Top, ThreadMap_jvmKt.rememberComposableLambda(-1104147039, new MenusKt$ThemedMenu$1(infoRow, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), function04, 4), composerImpl), composerImpl, ((i3 << 3) & 896) | 1769472, 27);
                function03 = function04;
            } else {
                composerImpl.skipToGroupEnd();
                function03 = function02;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new RootViewKt$$ExternalSyntheticLambda12(infoRow, function03, i, i2, 2);
                return;
            }
            return;
        }
        function02 = function0;
        if ((i3 & 19) == 18) {
        }
        if (i4 == 0) {
        }
        ListsKt.ThemedRow(null, false, function04, null, null, Alignment.Companion.Top, ThreadMap_jvmKt.rememberComposableLambda(-1104147039, new MenusKt$ThemedMenu$1(infoRow, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), function04, 4), composerImpl), composerImpl, ((i3 << 3) & 896) | 1769472, 27);
        function03 = function04;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final SemanticsNode SemanticsNode(LayoutNode layoutNode, boolean z) {
        Modifier.Node node = (Modifier.Node) layoutNode.nodes.head;
        Object obj = null;
        if ((node.aggregateChildKindSet & 8) != 0) {
            loop0: while (true) {
                if (node == null) {
                    break;
                }
                if ((node.kindSet & 8) != 0) {
                    Modifier.Node node2 = node;
                    MutableVector mutableVector = null;
                    while (node2 != null) {
                        if (node2 instanceof SemanticsModifierNode) {
                            obj = node2;
                            break loop0;
                        }
                        if ((node2.kindSet & 8) != 0 && (node2 instanceof DelegatingNode)) {
                            int i = 0;
                            for (Modifier.Node node3 = ((DelegatingNode) node2).delegate; node3 != null; node3 = node3.child) {
                                if ((node3.kindSet & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        node2 = node3;
                                    } else {
                                        if (mutableVector == null) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (node2 != null) {
                                            mutableVector.add(node2);
                                            node2 = null;
                                        }
                                        mutableVector.add(node3);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        node2 = Snake.access$pop(mutableVector);
                    }
                }
                if ((node.aggregateChildKindSet & 8) == 0) {
                    break;
                }
                node = node.child;
            }
        }
        Intrinsics.checkNotNull(obj);
        Modifier.Node node4 = ((Modifier.Node) ((SemanticsModifierNode) obj)).node;
        SemanticsConfiguration collapsedSemantics$ui_release = layoutNode.getCollapsedSemantics$ui_release();
        Intrinsics.checkNotNull(collapsedSemantics$ui_release);
        return new SemanticsNode(node4, z, layoutNode, collapsedSemantics$ui_release);
    }

    public static final void TrackInfoSheetContent(Track track, Function0 onDismiss, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(-242038553);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(track) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(onDismiss) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Collections.ThemedSheet(onDismiss, null, SheetDetents.mediumLarge, false, null, null, null, null, false, false, null, null, null, false, false, ThreadMap_jvmKt.rememberComposableLambda(-785145574, new BrowseViewsKt$AlbumSheet$1(3, track), composerImpl), composerImpl, ((i2 >> 3) & 14) | 384, 196608, 32762);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new PlayerEntryKt$$ExternalSyntheticLambda3(track, onDismiss, i, 1);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v26 ??, still in use, count: 1, list:
          (r1v26 ?? I:java.lang.Object) from 0x03e3: INVOKE (r21v0 ?? I:androidx.compose.runtime.ComposerImpl), (r1v26 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final void TrackInfoView(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v26 ??, still in use, count: 1, list:
          (r1v26 ?? I:java.lang.Object) from 0x03e3: INVOKE (r21v0 ?? I:androidx.compose.runtime.ComposerImpl), (r1v26 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r20v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public static boolean doesDisplaySupportDolbyVision(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null || !display.isHdr()) {
            return false;
        }
        for (int i : display.getHdrCapabilities().getSupportedHdrTypes()) {
            if (i == 1) {
                return true;
            }
        }
        return false;
    }

    public static final void drawLayer(DrawScope drawScope, GraphicsLayer graphicsLayer) {
        Canvas canvas;
        boolean z;
        float f;
        float f2;
        androidx.compose.ui.graphics.Canvas canvas2 = drawScope.getDrawContext().getCanvas();
        GraphicsLayer graphicsLayer2 = (GraphicsLayer) drawScope.getDrawContext().defaults;
        if (graphicsLayer.isReleased) {
            return;
        }
        graphicsLayer.configureOutlineAndClip();
        GraphicsLayerV29 graphicsLayerV29 = graphicsLayer.impl;
        RenderNode renderNode = graphicsLayerV29.renderNode;
        if (!renderNode.hasDisplayList()) {
            try {
                graphicsLayer.recordInternal();
            } catch (Throwable unused) {
            }
        }
        boolean z2 = graphicsLayerV29.shadowElevation > 0.0f;
        if (z2) {
            canvas2.enableZ();
        }
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(canvas2);
        boolean isHardwareAccelerated = nativeCanvas.isHardwareAccelerated();
        if (isHardwareAccelerated) {
            canvas = nativeCanvas;
        } else {
            nativeCanvas.save();
            long j = graphicsLayer.topLeft;
            float f3 = (int) (j >> 32);
            float f4 = (int) (j & 4294967295L);
            long j2 = graphicsLayer.size;
            float f5 = f3 + ((int) (j2 >> 32));
            float f6 = f4 + ((int) (j2 & 4294967295L));
            float f7 = graphicsLayerV29.alpha;
            int i = graphicsLayerV29.blendMode;
            if (f7 < 1.0f || !ColorKt.m324equalsimpl0(i, 3) || WindowCompat.m607equalsimpl0(graphicsLayerV29.compositingStrategy, 1)) {
                Dispatcher dispatcher = graphicsLayer.softwareLayerPaint;
                if (dispatcher == null) {
                    dispatcher = ColorKt.Paint();
                    graphicsLayer.softwareLayerPaint = dispatcher;
                }
                dispatcher.setAlpha(f7);
                dispatcher.m750setBlendModes9anfk8(i);
                dispatcher.setColorFilter(null);
                canvas = nativeCanvas;
                f = f4;
                f2 = f3;
                canvas.saveLayer(f3, f4, f5, f6, (Paint) dispatcher.executorServiceOrNull);
            } else {
                nativeCanvas.save();
                canvas = nativeCanvas;
                f = f4;
                f2 = f3;
            }
            canvas.translate(f2, f);
            Matrix matrix = graphicsLayerV29.matrix;
            if (matrix == null) {
                matrix = new Matrix();
                graphicsLayerV29.matrix = matrix;
            }
            renderNode.getMatrix(matrix);
            canvas.concat(matrix);
        }
        boolean z3 = !isHardwareAccelerated && graphicsLayer.clip;
        if (z3) {
            canvas2.save();
            Outline outline = graphicsLayer.getOutline();
            if (outline instanceof Outline.Rectangle) {
                androidx.compose.ui.graphics.Canvas.m311clipRectmtrdDE$default(canvas2, outline.getBounds());
            } else if (outline instanceof Outline.Rounded) {
                AndroidPath androidPath = graphicsLayer.roundRectClipPath;
                if (androidPath != null) {
                    androidPath.rewind();
                } else {
                    androidPath = ColorKt.Path();
                    graphicsLayer.roundRectClipPath = androidPath;
                }
                Path.addRoundRect$default(androidPath, ((Outline.Rounded) outline).roundRect);
                canvas2.mo297clipPathmtrdDE(androidPath, 1);
            } else if (outline instanceof Outline.Generic) {
                canvas2.mo297clipPathmtrdDE(((Outline.Generic) outline).path, 1);
            }
        }
        if (graphicsLayer2 != null) {
            zzw zzwVar = graphicsLayer2.childDependenciesTracker;
            if (!zzwVar.zzc) {
                throw new IllegalArgumentException("Only add dependencies during a tracking");
            }
            MutableScatterSet mutableScatterSet = (MutableScatterSet) zzwVar.zzb;
            if (mutableScatterSet != null) {
                mutableScatterSet.add(graphicsLayer);
            } else if (((GraphicsLayer) zzwVar.zza) != null) {
                int i2 = ScatterSetKt.$r8$clinit;
                MutableScatterSet mutableScatterSet2 = new MutableScatterSet();
                GraphicsLayer graphicsLayer3 = (GraphicsLayer) zzwVar.zza;
                Intrinsics.checkNotNull(graphicsLayer3);
                mutableScatterSet2.add(graphicsLayer3);
                mutableScatterSet2.add(graphicsLayer);
                zzwVar.zzb = mutableScatterSet2;
                zzwVar.zza = null;
            } else {
                zzwVar.zza = graphicsLayer;
            }
            MutableScatterSet mutableScatterSet3 = (MutableScatterSet) zzwVar.zzf;
            if (mutableScatterSet3 != null) {
                z = !mutableScatterSet3.remove(graphicsLayer);
            } else if (((GraphicsLayer) zzwVar.zze) != graphicsLayer) {
                z = true;
            } else {
                zzwVar.zze = null;
                z = false;
            }
            if (z) {
                graphicsLayer.parentLayerUsages++;
            }
        }
        AndroidCanvas_androidKt.getNativeCanvas(canvas2).drawRenderNode(renderNode);
        if (z3) {
            canvas2.restore();
        }
        if (z2) {
            canvas2.disableZ();
        }
        if (isHardwareAccelerated) {
            return;
        }
        canvas.restore();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m602equalsimpl0(int i, int i2) {
        return i == i2;
    }

    public static final float fastCbrt(float f) {
        float intBitsToFloat = Float.intBitsToFloat(((int) ((Float.floatToRawIntBits(f) & 8589934591L) / 3)) + 709952852);
        float f2 = intBitsToFloat - ((intBitsToFloat - (f / (intBitsToFloat * intBitsToFloat))) * 0.33333334f);
        return f2 - ((f2 - (f / (f2 * f2))) * 0.33333334f);
    }

    /* renamed from: finalConstraints-tfFHcEY, reason: not valid java name */
    public static final long m603finalConstraintstfFHcEY(long j, boolean z, int i, float f) {
        int m565getMaxWidthimpl = ((z || WindowCompat.m608equalsimpl0$1(i, 2)) && Constraints.m561getHasBoundedWidthimpl(j)) ? Constraints.m565getMaxWidthimpl(j) : Integer.MAX_VALUE;
        if (Constraints.m567getMinWidthimpl(j) != m565getMaxWidthimpl) {
            m565getMaxWidthimpl = Collections.coerceIn(BasicTextKt.ceilToIntPx(f), Constraints.m567getMinWidthimpl(j), m565getMaxWidthimpl);
        }
        int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j);
        int min = Math.min(0, 262142);
        int min2 = m565getMaxWidthimpl == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(m565getMaxWidthimpl, 262142);
        int access$maxAllowedForSize = MathKt.access$maxAllowedForSize(min2 == Integer.MAX_VALUE ? min : min2);
        return MathKt.Constraints(min, min2, Math.min(access$maxAllowedForSize, 0), m564getMaxHeightimpl != Integer.MAX_VALUE ? Math.min(access$maxAllowedForSize, m564getMaxHeightimpl) : Integer.MAX_VALUE);
    }

    public static final String generateCannotBeSavedErrorMessage(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final ImageVector getEarbuds() {
        ImageVector imageVector = _earbuds;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Rounded.Earbuds", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack m = Scale$$ExternalSyntheticOutline0.m(6.2f, 3.01f);
        m.curveTo(4.44f, 2.89f, 3.0f, 4.42f, 3.0f, 6.19f);
        m.lineTo(3.0f, 16.0f);
        m.curveToRelative(0.0f, 2.76f, 2.24f, 5.0f, 5.0f, 5.0f);
        m.horizontalLineToRelative(0.0f);
        m.curveToRelative(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        m.verticalLineTo(8.0f);
        m.curveToRelative(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
        m.horizontalLineToRelative(0.0f);
        m.curveToRelative(1.66f, 0.0f, 3.0f, 1.34f, 3.0f, 3.0f);
        m.verticalLineToRelative(7.0f);
        m.lineToRelative(-0.83f, 0.0f);
        m.curveToRelative(-1.61f, 0.0f, -3.06f, 1.18f, -3.17f, 2.79f);
        m.curveToRelative(-0.12f, 1.69f, 1.16f, 3.1f, 2.8f, 3.21f);
        m.curveToRelative(1.76f, 0.12f, 3.2f, -1.42f, 3.2f, -3.18f);
        m.lineTo(21.0f, 8.0f);
        m.curveToRelative(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        m.horizontalLineToRelative(0.0f);
        m.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        m.verticalLineToRelative(8.0f);
        m.curveToRelative(0.0f, 1.66f, -1.34f, 3.0f, -3.0f, 3.0f);
        m.lineToRelative(0.0f, 0.0f);
        m.curveToRelative(-1.66f, 0.0f, -3.0f, -1.34f, -3.0f, -3.0f);
        m.verticalLineTo(9.0f);
        m.lineToRelative(0.83f, 0.0f);
        m.curveTo(7.44f, 9.0f, 8.89f, 7.82f, 9.0f, 6.21f);
        m.curveTo(9.11f, 4.53f, 7.83f, 3.11f, 6.2f, 3.01f);
        m.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, m.backing, solidColor);
        ImageVector build = builder.build();
        _earbuds = build;
        return build;
    }

    public static final SemanticsModifierNode getOuterMergingSemantics(LayoutNode layoutNode) {
        Modifier.Node node = (Modifier.Node) layoutNode.nodes.head;
        Object obj = null;
        if ((node.aggregateChildKindSet & 8) != 0) {
            loop0: while (true) {
                if (node == null) {
                    break;
                }
                if ((node.kindSet & 8) != 0) {
                    Modifier.Node node2 = node;
                    MutableVector mutableVector = null;
                    while (node2 != null) {
                        if (node2 instanceof SemanticsModifierNode) {
                            if (((SemanticsModifierNode) node2).getShouldMergeDescendantSemantics()) {
                                obj = node2;
                                break loop0;
                            }
                        } else if ((node2.kindSet & 8) != 0 && (node2 instanceof DelegatingNode)) {
                            int i = 0;
                            for (Modifier.Node node3 = ((DelegatingNode) node2).delegate; node3 != null; node3 = node3.child) {
                                if ((node3.kindSet & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        node2 = node3;
                                    } else {
                                        if (mutableVector == null) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (node2 != null) {
                                            mutableVector.add(node2);
                                            node2 = null;
                                        }
                                        mutableVector.add(node3);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        node2 = Snake.access$pop(mutableVector);
                    }
                }
                if ((node.aggregateChildKindSet & 8) == 0) {
                    break;
                }
                node = node.child;
            }
        }
        return (SemanticsModifierNode) obj;
    }

    public static final ImageVector getSettings() {
        ImageVector imageVector = _settings;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.Settings", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack m = Scale$$ExternalSyntheticOutline0.m(19.43f, 12.98f);
        m.curveToRelative(0.04f, -0.32f, 0.07f, -0.64f, 0.07f, -0.98f);
        m.curveToRelative(0.0f, -0.34f, -0.03f, -0.66f, -0.07f, -0.98f);
        m.lineToRelative(2.11f, -1.65f);
        m.curveToRelative(0.19f, -0.15f, 0.24f, -0.42f, 0.12f, -0.64f);
        m.lineToRelative(-2.0f, -3.46f);
        m.curveToRelative(-0.09f, -0.16f, -0.26f, -0.25f, -0.44f, -0.25f);
        m.curveToRelative(-0.06f, 0.0f, -0.12f, 0.01f, -0.17f, 0.03f);
        m.lineToRelative(-2.49f, 1.0f);
        m.curveToRelative(-0.52f, -0.4f, -1.08f, -0.73f, -1.69f, -0.98f);
        m.lineToRelative(-0.38f, -2.65f);
        m.curveTo(14.46f, 2.18f, 14.25f, 2.0f, 14.0f, 2.0f);
        m.horizontalLineToRelative(-4.0f);
        m.curveToRelative(-0.25f, 0.0f, -0.46f, 0.18f, -0.49f, 0.42f);
        m.lineToRelative(-0.38f, 2.65f);
        m.curveToRelative(-0.61f, 0.25f, -1.17f, 0.59f, -1.69f, 0.98f);
        m.lineToRelative(-2.49f, -1.0f);
        m.curveToRelative(-0.06f, -0.02f, -0.12f, -0.03f, -0.18f, -0.03f);
        m.curveToRelative(-0.17f, 0.0f, -0.34f, 0.09f, -0.43f, 0.25f);
        m.lineToRelative(-2.0f, 3.46f);
        m.curveToRelative(-0.13f, 0.22f, -0.07f, 0.49f, 0.12f, 0.64f);
        m.lineToRelative(2.11f, 1.65f);
        m.curveToRelative(-0.04f, 0.32f, -0.07f, 0.65f, -0.07f, 0.98f);
        m.curveToRelative(0.0f, 0.33f, 0.03f, 0.66f, 0.07f, 0.98f);
        m.lineToRelative(-2.11f, 1.65f);
        m.curveToRelative(-0.19f, 0.15f, -0.24f, 0.42f, -0.12f, 0.64f);
        m.lineToRelative(2.0f, 3.46f);
        m.curveToRelative(0.09f, 0.16f, 0.26f, 0.25f, 0.44f, 0.25f);
        m.curveToRelative(0.06f, 0.0f, 0.12f, -0.01f, 0.17f, -0.03f);
        m.lineToRelative(2.49f, -1.0f);
        m.curveToRelative(0.52f, 0.4f, 1.08f, 0.73f, 1.69f, 0.98f);
        m.lineToRelative(0.38f, 2.65f);
        m.curveToRelative(0.03f, 0.24f, 0.24f, 0.42f, 0.49f, 0.42f);
        m.horizontalLineToRelative(4.0f);
        m.curveToRelative(0.25f, 0.0f, 0.46f, -0.18f, 0.49f, -0.42f);
        m.lineToRelative(0.38f, -2.65f);
        m.curveToRelative(0.61f, -0.25f, 1.17f, -0.59f, 1.69f, -0.98f);
        m.lineToRelative(2.49f, 1.0f);
        m.curveToRelative(0.06f, 0.02f, 0.12f, 0.03f, 0.18f, 0.03f);
        m.curveToRelative(0.17f, 0.0f, 0.34f, -0.09f, 0.43f, -0.25f);
        m.lineToRelative(2.0f, -3.46f);
        m.curveToRelative(0.12f, -0.22f, 0.07f, -0.49f, -0.12f, -0.64f);
        m.lineToRelative(-2.11f, -1.65f);
        m.close();
        m.moveTo(17.45f, 11.27f);
        m.curveToRelative(0.04f, 0.31f, 0.05f, 0.52f, 0.05f, 0.73f);
        m.curveToRelative(0.0f, 0.21f, -0.02f, 0.43f, -0.05f, 0.73f);
        m.lineToRelative(-0.14f, 1.13f);
        m.lineToRelative(0.89f, 0.7f);
        m.lineToRelative(1.08f, 0.84f);
        m.lineToRelative(-0.7f, 1.21f);
        m.lineToRelative(-1.27f, -0.51f);
        m.lineToRelative(-1.04f, -0.42f);
        m.lineToRelative(-0.9f, 0.68f);
        m.curveToRelative(-0.43f, 0.32f, -0.84f, 0.56f, -1.25f, 0.73f);
        m.lineToRelative(-1.06f, 0.43f);
        m.lineToRelative(-0.16f, 1.13f);
        m.lineToRelative(-0.2f, 1.35f);
        m.horizontalLineToRelative(-1.4f);
        m.lineToRelative(-0.19f, -1.35f);
        m.lineToRelative(-0.16f, -1.13f);
        m.lineToRelative(-1.06f, -0.43f);
        m.curveToRelative(-0.43f, -0.18f, -0.83f, -0.41f, -1.23f, -0.71f);
        m.lineToRelative(-0.91f, -0.7f);
        m.lineToRelative(-1.06f, 0.43f);
        m.lineToRelative(-1.27f, 0.51f);
        m.lineToRelative(-0.7f, -1.21f);
        m.lineToRelative(1.08f, -0.84f);
        m.lineToRelative(0.89f, -0.7f);
        m.lineToRelative(-0.14f, -1.13f);
        m.curveToRelative(-0.03f, -0.31f, -0.05f, -0.54f, -0.05f, -0.74f);
        m.reflectiveCurveToRelative(0.02f, -0.43f, 0.05f, -0.73f);
        m.lineToRelative(0.14f, -1.13f);
        m.lineToRelative(-0.89f, -0.7f);
        m.lineToRelative(-1.08f, -0.84f);
        m.lineToRelative(0.7f, -1.21f);
        m.lineToRelative(1.27f, 0.51f);
        m.lineToRelative(1.04f, 0.42f);
        m.lineToRelative(0.9f, -0.68f);
        m.curveToRelative(0.43f, -0.32f, 0.84f, -0.56f, 1.25f, -0.73f);
        m.lineToRelative(1.06f, -0.43f);
        m.lineToRelative(0.16f, -1.13f);
        m.lineToRelative(0.2f, -1.35f);
        m.horizontalLineToRelative(1.39f);
        m.lineToRelative(0.19f, 1.35f);
        m.lineToRelative(0.16f, 1.13f);
        m.lineToRelative(1.06f, 0.43f);
        m.curveToRelative(0.43f, 0.18f, 0.83f, 0.41f, 1.23f, 0.71f);
        m.lineToRelative(0.91f, 0.7f);
        m.lineToRelative(1.06f, -0.43f);
        m.lineToRelative(1.27f, -0.51f);
        m.lineToRelative(0.7f, 1.21f);
        m.lineToRelative(-1.07f, 0.85f);
        m.lineToRelative(-0.89f, 0.7f);
        m.lineToRelative(0.14f, 1.13f);
        m.close();
        m.moveTo(12.0f, 8.0f);
        m.curveToRelative(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        m.reflectiveCurveToRelative(1.79f, 4.0f, 4.0f, 4.0f);
        m.reflectiveCurveToRelative(4.0f, -1.79f, 4.0f, -4.0f);
        m.reflectiveCurveToRelative(-1.79f, -4.0f, -4.0f, -4.0f);
        m.close();
        m.moveTo(12.0f, 14.0f);
        m.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        m.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        m.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        m.reflectiveCurveToRelative(-0.9f, 2.0f, -2.0f, 2.0f);
        m.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, m.backing, solidColor);
        ImageVector build = builder.build();
        _settings = build;
        return build;
    }

    public static final ImageVector getVolumeUp() {
        ImageVector imageVector = _volumeUp;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("AutoMirrored.Rounded.VolumeUp", 24.0f, 24.0f, 24.0f, 24.0f, true, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack stack = new Stack(1);
        stack.moveTo(3.0f, 10.0f);
        stack.verticalLineToRelative(4.0f);
        stack.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        stack.horizontalLineToRelative(3.0f);
        stack.lineToRelative(3.29f, 3.29f);
        stack.curveToRelative(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
        stack.lineTo(12.0f, 6.41f);
        stack.curveToRelative(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        stack.lineTo(7.0f, 9.0f);
        stack.lineTo(4.0f, 9.0f);
        stack.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        stack.close();
        stack.moveTo(16.5f, 12.0f);
        stack.curveToRelative(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        stack.verticalLineToRelative(8.05f);
        stack.curveToRelative(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        stack.close();
        stack.moveTo(14.0f, 4.45f);
        stack.verticalLineToRelative(0.2f);
        stack.curveToRelative(0.0f, 0.38f, 0.25f, 0.71f, 0.6f, 0.85f);
        stack.curveTo(17.18f, 6.53f, 19.0f, 9.06f, 19.0f, 12.0f);
        stack.reflectiveCurveToRelative(-1.82f, 5.47f, -4.4f, 6.5f);
        stack.curveToRelative(-0.36f, 0.14f, -0.6f, 0.47f, -0.6f, 0.85f);
        stack.verticalLineToRelative(0.2f);
        stack.curveToRelative(0.0f, 0.63f, 0.63f, 1.07f, 1.21f, 0.85f);
        stack.curveTo(18.6f, 19.11f, 21.0f, 15.84f, 21.0f, 12.0f);
        stack.reflectiveCurveToRelative(-2.4f, -7.11f, -5.79f, -8.4f);
        stack.curveToRelative(-0.58f, -0.23f, -1.21f, 0.22f, -1.21f, 0.85f);
        stack.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, stack.backing, solidColor);
        ImageVector build = builder.build();
        _volumeUp = build;
        return build;
    }

    public static int indexOf(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("type needs to be >= FIRST and <= LAST, type=", i));
    }

    public static final float lerp(float f, float f2, float f3) {
        return (f3 * f2) + ((1 - f3) * f);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 ??, still in use, count: 1, list:
          (r8v0 ?? I:java.lang.Object) from 0x004f: INVOKE (r12v0 ?? I:androidx.compose.runtime.ComposerImpl), (r8v0 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final java.lang.Object rememberSaveable(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 ??, still in use, count: 1, list:
          (r8v0 ?? I:java.lang.Object) from 0x004f: INVOKE (r12v0 ?? I:androidx.compose.runtime.ComposerImpl), (r8v0 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    /* renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m604updateRangeAfterDeletepWDy79M(long j, long j2) {
        int m522getLengthimpl;
        int m524getMinimpl = TextRange.m524getMinimpl(j);
        int m523getMaximpl = TextRange.m523getMaximpl(j);
        if (TextRange.m524getMinimpl(j2) >= TextRange.m523getMaximpl(j) || TextRange.m524getMinimpl(j) >= TextRange.m523getMaximpl(j2)) {
            if (m523getMaximpl > TextRange.m524getMinimpl(j2)) {
                m524getMinimpl -= TextRange.m522getLengthimpl(j2);
                m522getLengthimpl = TextRange.m522getLengthimpl(j2);
                m523getMaximpl -= m522getLengthimpl;
            }
        } else if (TextRange.m524getMinimpl(j2) > TextRange.m524getMinimpl(j) || TextRange.m523getMaximpl(j) > TextRange.m523getMaximpl(j2)) {
            if (TextRange.m524getMinimpl(j) > TextRange.m524getMinimpl(j2) || TextRange.m523getMaximpl(j2) > TextRange.m523getMaximpl(j)) {
                int m524getMinimpl2 = TextRange.m524getMinimpl(j2);
                if (m524getMinimpl >= TextRange.m523getMaximpl(j2) || m524getMinimpl2 > m524getMinimpl) {
                    m523getMaximpl = TextRange.m524getMinimpl(j2);
                } else {
                    m524getMinimpl = TextRange.m524getMinimpl(j2);
                    m522getLengthimpl = TextRange.m522getLengthimpl(j2);
                }
            } else {
                m522getLengthimpl = TextRange.m522getLengthimpl(j2);
            }
            m523getMaximpl -= m522getLengthimpl;
        } else {
            m524getMinimpl = TextRange.m524getMinimpl(j2);
            m523getMaximpl = m524getMinimpl;
        }
        return TextRangeKt.TextRange(m524getMinimpl, m523getMaximpl);
    }
}
