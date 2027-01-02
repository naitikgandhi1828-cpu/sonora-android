package androidx.compose.ui.unit;

import android.graphics.Path;
import android.view.View;
import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.ui.draganddrop.DragAndDropNode;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathNode;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.node.InnerNodeCoordinator;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$3;
import androidx.concurrent.futures.AbstractResolvableFuture;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.media3.common.util.Consumer;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$1;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import okhttp3.internal.platform.BouncyCastlePlatform;

/* loaded from: classes.dex */
public abstract class DensityKt {
    public static ImageVector _allInclusive;
    public static ImageVector _arrowCircleDown;
    public static ImageVector _cable;
    public static ImageVector _copyAll;
    public static ImageVector _errorOutline;
    public static ImageVector _forward5;
    public static ImageVector _info;
    public static ImageVector _keyboardArrowUp;
    public static ImageVector _moreHoriz;
    public static ImageVector _noteAdd;
    public static ImageVector _piano;
    public static ImageVector _replay10;
    public static ImageVector _shuffle;
    public static ImageVector _star;
    public static ImageVector _verified;
    public static ImageVector _visibility;
    public static ImageVector _volumeUp;

    public static DensityImpl Density$default() {
        return new DensityImpl(1.0f, 1.0f);
    }

    public static final void LifecycleEventEffect(Lifecycle.Event event, LifecycleOwner lifecycleOwner, Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-709389590);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(event) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                lifecycleOwner = (LifecycleOwner) composerImpl.consume(LocalLifecycleOwnerKt.LocalLifecycleOwner);
            } else {
                composerImpl.skipToGroupEnd();
            }
            int i3 = i2 & (-113);
            composerImpl.endDefaults();
            if (event == Lifecycle.Event.ON_DESTROY) {
                throw new IllegalArgumentException("LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked.");
            }
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(function0, composerImpl);
            boolean changed = ((i3 & 14) == 4) | composerImpl.changed(rememberUpdatedState) | composerImpl.changedInstance(lifecycleOwner);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changed || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new AppBarKt$settleAppBar$2(lifecycleOwner, event, rememberUpdatedState, 20);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            AnchoredGroupPath.DisposableEffect(lifecycleOwner, (Function1) rememberedValue, composerImpl);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AndroidDialog_androidKt$Dialog$3(event, lifecycleOwner, function0, i);
        }
    }

    /* renamed from: Paragraph-UdtVg6A$default, reason: not valid java name */
    public static AndroidParagraph m570ParagraphUdtVg6A$default(String str, TextStyle textStyle, long j, Density density, FontFamily.Resolver resolver, EmptyList emptyList, int i, int i2) {
        int i3 = i2 & 32;
        EmptyList emptyList2 = EmptyList.INSTANCE;
        return new AndroidParagraph(new AndroidParagraphIntrinsics(str, textStyle, i3 != 0 ? emptyList2 : emptyList, emptyList2, resolver, density), i, false, j);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003e -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object access$awaitFirstRightClickDown(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r8, kotlin.coroutines.jvm.internal.BaseContinuationImpl r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt$awaitFirstRightClickDown$1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt$awaitFirstRightClickDown$1 r0 = (androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt$awaitFirstRightClickDown$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt$awaitFirstRightClickDown$1 r0 = new androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt$awaitFirstRightClickDown$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r8 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            kotlin.ResultKt.throwOnFailure(r9)
        L34:
            r0.L$0 = r8
            r0.label = r3
            androidx.compose.ui.input.pointer.PointerEventPass r9 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            java.lang.Object r9 = r8.awaitPointerEvent(r9, r0)
            if (r9 != r1) goto L41
            goto L6e
        L41:
            androidx.compose.ui.input.pointer.PointerEvent r9 = (androidx.compose.ui.input.pointer.PointerEvent) r9
            int r2 = r9.buttons
            r2 = r2 & 66
            if (r2 == 0) goto L34
            java.lang.Object r9 = r9.changes
            int r2 = r9.size()
            r4 = 0
            r5 = r4
        L51:
            if (r5 >= r2) goto L6a
            java.lang.Object r6 = r9.get(r5)
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            boolean r7 = r6.isConsumed()
            if (r7 != 0) goto L34
            boolean r7 = r6.previousPressed
            if (r7 != 0) goto L34
            boolean r6 = r6.pressed
            if (r6 == 0) goto L34
            int r5 = r5 + 1
            goto L51
        L6a:
            java.lang.Object r1 = r9.get(r4)
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.unit.DensityKt.access$awaitFirstRightClickDown(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    /* renamed from: access$contains-Uv8p0NA, reason: not valid java name */
    public static final boolean m571access$containsUv8p0NA(DragAndDropNode dragAndDropNode, long j) {
        if (!dragAndDropNode.node.isAttached) {
            return false;
        }
        InnerNodeCoordinator innerNodeCoordinator = (InnerNodeCoordinator) Snake.requireLayoutNode(dragAndDropNode).nodes.innerCoordinator;
        if (!innerNodeCoordinator.tail.isAttached) {
            return false;
        }
        long j2 = innerNodeCoordinator.measuredSize;
        long mo422localToRootMKHz9U = innerNodeCoordinator.mo422localToRootMKHz9U(0L);
        float m281getXimpl = Offset.m281getXimpl(mo422localToRootMKHz9U);
        float m282getYimpl = Offset.m282getYimpl(mo422localToRootMKHz9U);
        float f = ((int) (j2 >> 32)) + m281getXimpl;
        float f2 = ((int) (j2 & 4294967295L)) + m282getYimpl;
        float m281getXimpl2 = Offset.m281getXimpl(j);
        if (m281getXimpl > m281getXimpl2 || m281getXimpl2 > f) {
            return false;
        }
        float m282getYimpl2 = Offset.m282getYimpl(j);
        return m282getYimpl <= m282getYimpl2 && m282getYimpl2 <= f2;
    }

    public static final void drawArc(Path path, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        double d10 = d5;
        double d11 = (d7 / 180) * 3.141592653589793d;
        double cos = Math.cos(d11);
        double sin = Math.sin(d11);
        double d12 = ((d2 * sin) + (d * cos)) / d10;
        double d13 = ((d2 * cos) + ((-d) * sin)) / d6;
        double d14 = ((d4 * sin) + (d3 * cos)) / d10;
        double d15 = ((d4 * cos) + ((-d3) * sin)) / d6;
        double d16 = d12 - d14;
        double d17 = d13 - d15;
        double d18 = 2;
        double d19 = (d12 + d14) / d18;
        double d20 = (d13 + d15) / d18;
        double d21 = (d17 * d17) + (d16 * d16);
        if (d21 == 0.0d) {
            return;
        }
        double d22 = (1.0d / d21) - 0.25d;
        if (d22 < 0.0d) {
            double sqrt = (float) (Math.sqrt(d21) / 1.99999d);
            drawArc(path, d, d2, d3, d4, d10 * sqrt, d6 * sqrt, d7, z, z2);
            return;
        }
        double sqrt2 = Math.sqrt(d22);
        double d23 = d16 * sqrt2;
        double d24 = sqrt2 * d17;
        if (z == z2) {
            d8 = d19 - d24;
            d9 = d20 + d23;
        } else {
            d8 = d19 + d24;
            d9 = d20 - d23;
        }
        double atan2 = Math.atan2(d13 - d9, d12 - d8);
        double atan22 = Math.atan2(d15 - d9, d14 - d8) - atan2;
        if (z2 != (atan22 >= 0.0d)) {
            atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
        }
        double d25 = d8 * d10;
        double d26 = d9 * d6;
        double d27 = (d25 * cos) - (d26 * sin);
        double d28 = (d26 * cos) + (d25 * sin);
        double d29 = 4;
        int ceil = (int) Math.ceil(Math.abs((atan22 * d29) / 3.141592653589793d));
        double cos2 = Math.cos(d11);
        double sin2 = Math.sin(d11);
        double cos3 = Math.cos(atan2);
        double sin3 = Math.sin(atan2);
        double d30 = -d10;
        double d31 = d30 * cos2;
        double d32 = d6 * sin2;
        double d33 = (d31 * sin3) - (d32 * cos3);
        double d34 = d30 * sin2;
        double d35 = d6 * cos2;
        double d36 = (cos3 * d35) + (sin3 * d34);
        double d37 = atan22 / ceil;
        double d38 = d;
        double d39 = atan2;
        double d40 = d33;
        int i = 0;
        double d41 = d36;
        double d42 = d2;
        while (i < ceil) {
            double d43 = d39 + d37;
            double sin4 = Math.sin(d43);
            double cos4 = Math.cos(d43);
            double d44 = d37;
            double d45 = (((d10 * cos2) * cos4) + d27) - (d32 * sin4);
            int i2 = ceil;
            double d46 = (d35 * sin4) + (d10 * sin2 * cos4) + d28;
            double d47 = (d31 * sin4) - (d32 * cos4);
            double d48 = (cos4 * d35) + (sin4 * d34);
            double d49 = d43 - d39;
            double tan = Math.tan(d49 / d18);
            double sqrt3 = ((Math.sqrt(((3.0d * tan) * tan) + d29) - 1) * Math.sin(d49)) / 3;
            ((AndroidPath) path).internalPath.cubicTo((float) ((d40 * sqrt3) + d38), (float) ((d41 * sqrt3) + d42), (float) (d45 - (sqrt3 * d47)), (float) (d46 - (sqrt3 * d48)), (float) d45, (float) d46);
            i++;
            sin2 = sin2;
            d34 = d34;
            d38 = d45;
            d42 = d46;
            d39 = d43;
            d41 = d48;
            d40 = d47;
            ceil = i2;
            d37 = d44;
            d10 = d5;
        }
    }

    public static final SavedStateRegistryOwner get(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return (SavedStateRegistryOwner) SequencesKt.firstOrNull(SequencesKt.mapNotNull(SequencesKt.generateSequence(view, ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$1.INSTANCE), ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$1.INSTANCE$1));
    }

    public static final AnnotatedString getSelectedText(TextFieldValue textFieldValue) {
        AnnotatedString annotatedString = textFieldValue.annotatedString;
        annotatedString.getClass();
        long j = textFieldValue.selection;
        return annotatedString.subSequence(TextRange.m524getMinimpl(j), TextRange.m523getMaximpl(j));
    }

    public static final AnnotatedString getTextAfterSelection(TextFieldValue textFieldValue, int i) {
        AnnotatedString annotatedString = textFieldValue.annotatedString;
        long j = textFieldValue.selection;
        return annotatedString.subSequence(TextRange.m523getMaximpl(j), Math.min(TextRange.m523getMaximpl(j) + i, textFieldValue.annotatedString.text.length()));
    }

    public static final AnnotatedString getTextBeforeSelection(TextFieldValue textFieldValue, int i) {
        AnnotatedString annotatedString = textFieldValue.annotatedString;
        long j = textFieldValue.selection;
        return annotatedString.subSequence(Math.max(0, TextRange.m524getMinimpl(j) - i), TextRange.m524getMinimpl(j));
    }

    public static final ImageVector getVolumeUp() {
        ImageVector imageVector = _volumeUp;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("AutoMirrored.Outlined.VolumeUp", 24.0f, 24.0f, 24.0f, 24.0f, true, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack stack = new Stack(1);
        stack.moveTo(3.0f, 9.0f);
        stack.verticalLineToRelative(6.0f);
        stack.horizontalLineToRelative(4.0f);
        stack.lineToRelative(5.0f, 5.0f);
        stack.lineTo(12.0f, 4.0f);
        stack.lineTo(7.0f, 9.0f);
        stack.lineTo(3.0f, 9.0f);
        stack.close();
        stack.moveTo(10.0f, 8.83f);
        stack.verticalLineToRelative(6.34f);
        stack.lineTo(7.83f, 13.0f);
        stack.lineTo(5.0f, 13.0f);
        stack.verticalLineToRelative(-2.0f);
        stack.horizontalLineToRelative(2.83f);
        stack.lineTo(10.0f, 8.83f);
        stack.close();
        stack.moveTo(16.5f, 12.0f);
        stack.curveToRelative(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        stack.verticalLineToRelative(8.05f);
        stack.curveToRelative(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        stack.close();
        stack.moveTo(14.0f, 3.23f);
        stack.verticalLineToRelative(2.06f);
        stack.curveToRelative(2.89f, 0.86f, 5.0f, 3.54f, 5.0f, 6.71f);
        stack.reflectiveCurveToRelative(-2.11f, 5.85f, -5.0f, 6.71f);
        stack.verticalLineToRelative(2.06f);
        stack.curveToRelative(4.01f, -0.91f, 7.0f, -4.49f, 7.0f, -8.77f);
        stack.curveToRelative(0.0f, -4.28f, -2.99f, -7.86f, -7.0f, -8.77f);
        stack.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, stack.backing, solidColor);
        ImageVector build = builder.build();
        _volumeUp = build;
        return build;
    }

    public static boolean isSupported() {
        return BouncyCastlePlatform.isSupported;
    }

    public static void outputSubtitleEvent(Subtitle subtitle, int i, Consumer consumer) {
        long eventTime = subtitle.getEventTime(i);
        List cues = subtitle.getCues(eventTime);
        if (cues.isEmpty()) {
            return;
        }
        if (i == subtitle.getEventTimeCount() - 1) {
            throw new IllegalStateException();
        }
        long eventTime2 = subtitle.getEventTime(i + 1) - subtitle.getEventTime(i);
        if (eventTime2 > 0) {
            consumer.accept(new CuesWithTiming(cues, eventTime, eventTime2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005a A[LOOP:0: B:14:0x0054->B:16:0x005a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void toCuesWithTiming(Subtitle subtitle, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        int nextEventTimeIndex;
        boolean z;
        int i;
        long j = outputOptions.startTimeUs;
        if (j == -9223372036854775807L) {
            nextEventTimeIndex = 0;
        } else {
            nextEventTimeIndex = subtitle.getNextEventTimeIndex(j);
            if (nextEventTimeIndex == -1) {
                nextEventTimeIndex = subtitle.getEventTimeCount();
            }
            if (nextEventTimeIndex > 0 && subtitle.getEventTime(nextEventTimeIndex - 1) == j) {
                nextEventTimeIndex--;
            }
        }
        if (j != -9223372036854775807L && nextEventTimeIndex < subtitle.getEventTimeCount()) {
            List cues = subtitle.getCues(j);
            long eventTime = subtitle.getEventTime(nextEventTimeIndex);
            if (!cues.isEmpty()) {
                long j2 = outputOptions.startTimeUs;
                if (j2 < eventTime) {
                    consumer.accept(new CuesWithTiming(cues, j2, eventTime - j2));
                    z = true;
                    for (i = nextEventTimeIndex; i < subtitle.getEventTimeCount(); i++) {
                        outputSubtitleEvent(subtitle, i, consumer);
                    }
                    if (outputOptions.outputAllCues) {
                        return;
                    }
                    if (z) {
                        nextEventTimeIndex--;
                    }
                    for (int i2 = 0; i2 < nextEventTimeIndex; i2++) {
                        outputSubtitleEvent(subtitle, i2, consumer);
                    }
                    if (z) {
                        consumer.accept(new CuesWithTiming(subtitle.getCues(j), subtitle.getEventTime(nextEventTimeIndex), j - subtitle.getEventTime(nextEventTimeIndex)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < subtitle.getEventTimeCount()) {
        }
        if (outputOptions.outputAllCues) {
        }
    }

    public static final void toPath(List list, Path path) {
        int i;
        AndroidPath androidPath;
        int i2;
        PathNode pathNode;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        List list2 = list;
        AndroidPath androidPath2 = (AndroidPath) path;
        int i3 = androidPath2.internalPath.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
        androidPath2.rewind();
        androidPath2.m306setFillTypeoQ8Xj4U(i3);
        PathNode pathNode2 = list.isEmpty() ? PathNode.Close.INSTANCE : (PathNode) list2.get(0);
        int size = list.size();
        float f10 = 0.0f;
        int i4 = 0;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        while (i4 < size) {
            PathNode pathNode3 = (PathNode) list2.get(i4);
            boolean z = pathNode3 instanceof PathNode.Close;
            android.graphics.Path path2 = androidPath2.internalPath;
            if (z) {
                path2.close();
                pathNode = pathNode3;
                f = f10;
                i = i4;
                androidPath = androidPath2;
                i2 = size;
                f11 = f15;
                f13 = f11;
                f12 = f16;
            } else {
                if (pathNode3 instanceof PathNode.RelativeMoveTo) {
                    PathNode.RelativeMoveTo relativeMoveTo = (PathNode.RelativeMoveTo) pathNode3;
                    float f17 = relativeMoveTo.dx;
                    f11 += f17;
                    float f18 = relativeMoveTo.dy;
                    f12 += f18;
                    path2.rMoveTo(f17, f18);
                    f15 = f11;
                    f16 = f12;
                } else if (pathNode3 instanceof PathNode.MoveTo) {
                    PathNode.MoveTo moveTo = (PathNode.MoveTo) pathNode3;
                    f11 = moveTo.x;
                    float f19 = moveTo.y;
                    androidPath2.moveTo(f11, f19);
                    f12 = f19;
                    f16 = f12;
                    f15 = f11;
                } else if (pathNode3 instanceof PathNode.RelativeLineTo) {
                    PathNode.RelativeLineTo relativeLineTo = (PathNode.RelativeLineTo) pathNode3;
                    float f20 = relativeLineTo.dx;
                    float f21 = relativeLineTo.dy;
                    path2.rLineTo(f20, f21);
                    f11 += relativeLineTo.dx;
                    f12 += f21;
                } else {
                    if (pathNode3 instanceof PathNode.LineTo) {
                        PathNode.LineTo lineTo = (PathNode.LineTo) pathNode3;
                        float f22 = lineTo.x;
                        f12 = lineTo.y;
                        androidPath2.lineTo(f22, f12);
                        f9 = lineTo.x;
                    } else if (pathNode3 instanceof PathNode.RelativeHorizontalTo) {
                        PathNode.RelativeHorizontalTo relativeHorizontalTo = (PathNode.RelativeHorizontalTo) pathNode3;
                        path2.rLineTo(relativeHorizontalTo.dx, f10);
                        f11 += relativeHorizontalTo.dx;
                    } else if (pathNode3 instanceof PathNode.HorizontalTo) {
                        PathNode.HorizontalTo horizontalTo = (PathNode.HorizontalTo) pathNode3;
                        androidPath2.lineTo(horizontalTo.x, f12);
                        f9 = horizontalTo.x;
                    } else {
                        if (pathNode3 instanceof PathNode.RelativeVerticalTo) {
                            PathNode.RelativeVerticalTo relativeVerticalTo = (PathNode.RelativeVerticalTo) pathNode3;
                            path2.rLineTo(f10, relativeVerticalTo.dy);
                            f8 = relativeVerticalTo.dy;
                        } else if (pathNode3 instanceof PathNode.VerticalTo) {
                            PathNode.VerticalTo verticalTo = (PathNode.VerticalTo) pathNode3;
                            androidPath2.lineTo(f11, verticalTo.y);
                            f12 = verticalTo.y;
                        } else if (pathNode3 instanceof PathNode.RelativeCurveTo) {
                            PathNode.RelativeCurveTo relativeCurveTo = (PathNode.RelativeCurveTo) pathNode3;
                            androidPath2.internalPath.rCubicTo(relativeCurveTo.dx1, relativeCurveTo.dy1, relativeCurveTo.dx2, relativeCurveTo.dy2, relativeCurveTo.dx3, relativeCurveTo.dy3);
                            f13 = relativeCurveTo.dx2 + f11;
                            f14 = relativeCurveTo.dy2 + f12;
                            f11 += relativeCurveTo.dx3;
                            f8 = relativeCurveTo.dy3;
                        } else {
                            if (pathNode3 instanceof PathNode.CurveTo) {
                                PathNode.CurveTo curveTo = (PathNode.CurveTo) pathNode3;
                                androidPath2.internalPath.cubicTo(curveTo.x1, curveTo.y1, curveTo.x2, curveTo.y2, curveTo.x3, curveTo.y3);
                                f2 = curveTo.x2;
                                f3 = curveTo.y2;
                                f4 = curveTo.x3;
                                f5 = curveTo.y3;
                            } else if (pathNode3 instanceof PathNode.RelativeReflectiveCurveTo) {
                                if (pathNode2.isCurve) {
                                    f6 = f11 - f13;
                                    f7 = f12 - f14;
                                } else {
                                    f6 = f10;
                                    f7 = f6;
                                }
                                PathNode.RelativeReflectiveCurveTo relativeReflectiveCurveTo = (PathNode.RelativeReflectiveCurveTo) pathNode3;
                                androidPath2.internalPath.rCubicTo(f6, f7, relativeReflectiveCurveTo.dx1, relativeReflectiveCurveTo.dy1, relativeReflectiveCurveTo.dx2, relativeReflectiveCurveTo.dy2);
                                f13 = relativeReflectiveCurveTo.dx1 + f11;
                                f14 = relativeReflectiveCurveTo.dy1 + f12;
                                f11 += relativeReflectiveCurveTo.dx2;
                                f8 = relativeReflectiveCurveTo.dy2;
                            } else if (pathNode3 instanceof PathNode.ReflectiveCurveTo) {
                                if (pathNode2.isCurve) {
                                    float f23 = 2;
                                    f11 = (f11 * f23) - f13;
                                    f12 = (f23 * f12) - f14;
                                }
                                PathNode.ReflectiveCurveTo reflectiveCurveTo = (PathNode.ReflectiveCurveTo) pathNode3;
                                androidPath2.internalPath.cubicTo(f11, f12, reflectiveCurveTo.x1, reflectiveCurveTo.y1, reflectiveCurveTo.x2, reflectiveCurveTo.y2);
                                f2 = reflectiveCurveTo.x1;
                                f3 = reflectiveCurveTo.y1;
                                f4 = reflectiveCurveTo.x2;
                                f5 = reflectiveCurveTo.y2;
                            } else {
                                if (pathNode3 instanceof PathNode.RelativeArcTo) {
                                    PathNode.RelativeArcTo relativeArcTo = (PathNode.RelativeArcTo) pathNode3;
                                    float f24 = relativeArcTo.arcStartDx + f11;
                                    float f25 = relativeArcTo.arcStartDy + f12;
                                    i = i4;
                                    androidPath = androidPath2;
                                    i2 = size;
                                    drawArc(androidPath2, f11, f12, f24, f25, relativeArcTo.horizontalEllipseRadius, relativeArcTo.verticalEllipseRadius, 0.0f, relativeArcTo.isMoreThanHalf, relativeArcTo.isPositiveArc);
                                    pathNode = pathNode3;
                                    f11 = f24;
                                    f13 = f11;
                                    f12 = f25;
                                    f14 = f12;
                                } else {
                                    i = i4;
                                    androidPath = androidPath2;
                                    i2 = size;
                                    if (pathNode3 instanceof PathNode.ArcTo) {
                                        PathNode.ArcTo arcTo = (PathNode.ArcTo) pathNode3;
                                        double d = arcTo.arcStartX;
                                        float f26 = arcTo.arcStartY;
                                        f = 0.0f;
                                        pathNode = pathNode3;
                                        drawArc(androidPath, f11, f12, d, f26, arcTo.horizontalEllipseRadius, arcTo.verticalEllipseRadius, 0.0f, false, arcTo.isPositiveArc);
                                        f11 = arcTo.arcStartX;
                                        f13 = f11;
                                        f12 = f26;
                                    } else {
                                        pathNode = pathNode3;
                                    }
                                }
                                f = 0.0f;
                                i4 = i + 1;
                                list2 = list;
                                f10 = f;
                                androidPath2 = androidPath;
                                size = i2;
                                pathNode2 = pathNode;
                            }
                            f14 = f3;
                            pathNode = pathNode3;
                            f = f10;
                            i = i4;
                            androidPath = androidPath2;
                            i2 = size;
                            f12 = f5;
                            float f27 = f4;
                            f13 = f2;
                            f11 = f27;
                            i4 = i + 1;
                            list2 = list;
                            f10 = f;
                            androidPath2 = androidPath;
                            size = i2;
                            pathNode2 = pathNode;
                        }
                        f12 += f8;
                    }
                    f11 = f9;
                }
                pathNode = pathNode3;
                f = f10;
                i = i4;
                androidPath = androidPath2;
                i2 = size;
                i4 = i + 1;
                list2 = list;
                f10 = f;
                androidPath2 = androidPath;
                size = i2;
                pathNode2 = pathNode;
            }
            f14 = f12;
            i4 = i + 1;
            list2 = list;
            f10 = f;
            androidPath2 = androidPath;
            size = i2;
            pathNode2 = pathNode;
        }
    }

    public abstract boolean casListeners(AbstractResolvableFuture abstractResolvableFuture, AbstractResolvableFuture.Listener listener, AbstractResolvableFuture.Listener listener2);

    public abstract boolean casValue(AbstractResolvableFuture abstractResolvableFuture, Object obj, Object obj2);

    public abstract boolean casWaiters(AbstractResolvableFuture abstractResolvableFuture, AbstractResolvableFuture.Waiter waiter, AbstractResolvableFuture.Waiter waiter2);

    public abstract void putNext(AbstractResolvableFuture.Waiter waiter, AbstractResolvableFuture.Waiter waiter2);

    public abstract void putThread(AbstractResolvableFuture.Waiter waiter, Thread thread);
}
