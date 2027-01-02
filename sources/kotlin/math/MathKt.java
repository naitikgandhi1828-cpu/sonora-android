package kotlin.math;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt$contextMenuGestures$1;
import androidx.compose.foundation.contextmenu.ContextMenuKey;
import androidx.compose.foundation.contextmenu.ContextMenuPopupPositionProvider;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.text.modifiers.MinLinesConstrainer;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.saveable.SaveableStateHolderKt$rememberSaveableStateHolder$1;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.ParagraphInfo;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityImpl;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$3;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1;
import androidx.compose.ui.window.AndroidDialog_androidKt$DialogLayout$2;
import androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1;
import androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1;
import androidx.compose.ui.window.DialogLayout;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.DialogWrapper;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.ts.TsUtil;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public abstract class MathKt {
    public static ImageVector _accountCircle;
    public static ImageVector _album;
    public static ImageVector _brush;
    public static ImageVector _contentPaste;
    public static ImageVector _edit;
    public static ImageVector _forward30;
    public static ImageVector _image;
    public static ImageVector _keyboardArrowDown;
    public static ImageVector _manageSearch;
    public static ImageVector _micExternalOn;
    public static ImageVector _personOutline;
    public static ImageVector _repeatOne;
    public static ImageVector _share;
    public static ImageVector _starBorder;
    public static ImageVector _stopCircle;
    public static ImageVector _unfoldMore;

    /* renamed from: BitmapPainter-QZhYCtY$default, reason: not valid java name */
    public static BitmapPainter m714BitmapPainterQZhYCtY$default(AndroidImageBitmap androidImageBitmap, int i) {
        BitmapPainter bitmapPainter = new BitmapPainter(androidImageBitmap, 0L, IntSizeKt.IntSize(androidImageBitmap.bitmap.getWidth(), androidImageBitmap.bitmap.getHeight()));
        bitmapPainter.filterQuality = i;
        return bitmapPainter;
    }

    public static final long Constraints(int i, int i2, int i3, int i4) {
        boolean z = false;
        if (!(i2 >= i)) {
            TextRangeKt.throwIllegalArgumentException("maxWidth(" + i2 + ") must be >= than minWidth(" + i + ')');
            throw null;
        }
        if (!(i4 >= i3)) {
            TextRangeKt.throwIllegalArgumentException("maxHeight(" + i4 + ") must be >= than minHeight(" + i3 + ')');
            throw null;
        }
        if (i >= 0 && i3 >= 0) {
            z = true;
        }
        if (z) {
            return createConstraints(i, i2, i3, i4);
        }
        TextRangeKt.throwIllegalArgumentException("minWidth(" + i + ") and minHeight(" + i3 + ") must be >= 0");
        throw null;
    }

    public static /* synthetic */ long Constraints$default(int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i3 & 8) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return Constraints(0, i, 0, i2);
    }

    public static final void ContextMenu(final ContextMenuState contextMenuState, final Function0 function0, Modifier modifier, final Function1 function1, ComposerImpl composerImpl, final int i) {
        int i2;
        final Modifier modifier2;
        composerImpl.startRestartGroup(645832757);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(contextMenuState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            final Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            ContextMenuState.Status status = (ContextMenuState.Status) contextMenuState.status$delegate.getValue();
            if (!(status instanceof ContextMenuState.Status.Open)) {
                RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    final int i4 = 0;
                    endRestartGroup.block = new Function2(contextMenuState, function0, companion, function1, i, i4) { // from class: androidx.compose.foundation.contextmenu.ContextMenuArea_androidKt$ContextMenu$1
                        public final /* synthetic */ int $$changed;
                        public final /* synthetic */ Lambda $contextMenuBuilderBlock;
                        public final /* synthetic */ Modifier $modifier;
                        public final /* synthetic */ Function0 $onDismiss;
                        public final /* synthetic */ int $r8$classId;
                        public final /* synthetic */ ContextMenuState $state;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                            this.$r8$classId = i4;
                            switch (i4) {
                                case 1:
                                    this.$state = contextMenuState;
                                    this.$onDismiss = function0;
                                    this.$modifier = companion;
                                    this.$contextMenuBuilderBlock = (Lambda) function1;
                                    this.$$changed = i;
                                    super(2);
                                    break;
                                default:
                                    this.$state = contextMenuState;
                                    this.$onDismiss = function0;
                                    this.$modifier = companion;
                                    this.$contextMenuBuilderBlock = (Lambda) function1;
                                    this.$$changed = i;
                                    break;
                            }
                        }

                        /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                        /* JADX WARN: Type inference failed for: r4v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (this.$r8$classId) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    ((Number) obj2).intValue();
                                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                                    ?? r3 = this.$contextMenuBuilderBlock;
                                    MathKt.ContextMenu(this.$state, this.$onDismiss, this.$modifier, r3, (ComposerImpl) obj, updateChangedFlags);
                                    break;
                                default:
                                    ((Number) obj2).intValue();
                                    int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                                    ?? r4 = this.$contextMenuBuilderBlock;
                                    MathKt.ContextMenu(this.$state, this.$onDismiss, this.$modifier, r4, (ComposerImpl) obj, updateChangedFlags2);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            boolean changed = composerImpl.changed(status);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changed || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new ContextMenuPopupPositionProvider(TsUtil.m634roundk4lQ0M(((ContextMenuState.Status.Open) status).offset));
                composerImpl.updateRememberedValue(rememberedValue);
            }
            ContextMenuUi_androidKt.ContextMenuPopup((ContextMenuPopupPositionProvider) rememberedValue, function0, companion, function1, composerImpl, i3 & 8176);
            modifier2 = companion;
        }
        RecomposeScopeImpl endRestartGroup2 = composerImpl.endRestartGroup();
        if (endRestartGroup2 != null) {
            final int i5 = 1;
            endRestartGroup2.block = new Function2(contextMenuState, function0, modifier2, function1, i, i5) { // from class: androidx.compose.foundation.contextmenu.ContextMenuArea_androidKt$ContextMenu$1
                public final /* synthetic */ int $$changed;
                public final /* synthetic */ Lambda $contextMenuBuilderBlock;
                public final /* synthetic */ Modifier $modifier;
                public final /* synthetic */ Function0 $onDismiss;
                public final /* synthetic */ int $r8$classId;
                public final /* synthetic */ ContextMenuState $state;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                    this.$r8$classId = i5;
                    switch (i5) {
                        case 1:
                            this.$state = contextMenuState;
                            this.$onDismiss = function0;
                            this.$modifier = modifier2;
                            this.$contextMenuBuilderBlock = (Lambda) function1;
                            this.$$changed = i;
                            super(2);
                            break;
                        default:
                            this.$state = contextMenuState;
                            this.$onDismiss = function0;
                            this.$modifier = modifier2;
                            this.$contextMenuBuilderBlock = (Lambda) function1;
                            this.$$changed = i;
                            break;
                    }
                }

                /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                /* JADX WARN: Type inference failed for: r4v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.$r8$classId) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            ((Number) obj2).intValue();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                            ?? r3 = this.$contextMenuBuilderBlock;
                            MathKt.ContextMenu(this.$state, this.$onDismiss, this.$modifier, r3, (ComposerImpl) obj, updateChangedFlags);
                            break;
                        default:
                            ((Number) obj2).intValue();
                            int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                            ?? r4 = this.$contextMenuBuilderBlock;
                            MathKt.ContextMenu(this.$state, this.$onDismiss, this.$modifier, r4, (ComposerImpl) obj, updateChangedFlags2);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ContextMenuArea(ContextMenuState contextMenuState, Function0 function0, Function1 function1, Modifier modifier, boolean z, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        Modifier modifier2;
        boolean z3;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(-84584070);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(contextMenuState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changedInstance(function1) ? 256 : 128;
        }
        int i5 = i3 | 3072;
        int i6 = i2 & 16;
        if (i6 != 0) {
            i5 = i3 | 27648;
        } else if ((i & 24576) == 0) {
            z2 = z;
            i5 |= composerImpl.changed(z2) ? 16384 : 8192;
            if ((196608 & i) == 0) {
                i5 |= composerImpl.changedInstance(composableLambdaImpl) ? 131072 : 65536;
            }
            if ((74899 & i5) == 74898 || !composerImpl.getSkipping()) {
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                boolean z4 = i6 == 0 ? true : z2;
                Modifier pointerInput = !z4 ? SuspendingPointerInputFilterKt.pointerInput(companion, ContextMenuKey.INSTANCE, new ContextMenuGestures_androidKt$contextMenuGestures$1(contextMenuState, null)) : companion;
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
                i4 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, pointerInput);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.useNode();
                } else {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                    Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                composableLambdaImpl.invoke(composerImpl, Integer.valueOf((i5 >> 15) & 14));
                ContextMenu(contextMenuState, function0, null, function1, composerImpl, (i5 & 126) | ((i5 << 3) & 7168));
                composerImpl.end(true);
                modifier2 = companion;
                z3 = z4;
            } else {
                composerImpl.skipToGroupEnd();
                modifier2 = modifier;
                z3 = z2;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new AnimatedVisibilityKt$AnimatedVisibility$2(contextMenuState, function0, function1, modifier2, z3, composableLambdaImpl, i, i2);
                return;
            }
            return;
        }
        z2 = z;
        if ((196608 & i) == 0) {
        }
        if ((74899 & i5) == 74898) {
        }
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        if (i6 == 0) {
        }
        if (!z4) {
        }
        MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
        i4 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, pointerInput);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$12);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
        composableLambdaImpl.invoke(composerImpl, Integer.valueOf((i5 >> 15) & 14));
        ContextMenu(contextMenuState, function0, null, function1, composerImpl, (i5 & 126) | ((i5 << 3) & 7168));
        composerImpl.end(true);
        modifier2 = companion2;
        z3 = z4;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void Dialog(Function0 function0, DialogProperties dialogProperties, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        int i3;
        int i4;
        Object obj;
        composerImpl.startRestartGroup(-2032877254);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(dialogProperties) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 256 : 128;
        }
        int i5 = i2;
        if ((i5 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            View view = (View) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalView);
            Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
            ComposerImpl.CompositionContextImpl rememberCompositionContext = AnchoredGroupPath.rememberCompositionContext(composerImpl);
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(composableLambdaImpl, composerImpl);
            UUID uuid = (UUID) MathHelpersKt.rememberSaveable(new Object[0], null, AndroidPopup_androidKt$Popup$popupId$1.INSTANCE$1, composerImpl, 3072, 6);
            boolean changed = composerImpl.changed(view) | composerImpl.changed(density);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            if (changed || rememberedValue == obj2) {
                i3 = i5;
                i4 = 32;
                DialogWrapper dialogWrapper = new DialogWrapper(function0, dialogProperties, view, layoutDirection, density, uuid);
                ComposableLambdaImpl composableLambdaImpl2 = new ComposableLambdaImpl(488261145, new AndroidDialog_androidKt$Dialog$dialog$1$1$1(rememberUpdatedState, 0), true);
                DialogLayout dialogLayout = dialogWrapper.dialogLayout;
                dialogLayout.setParentCompositionContext(rememberCompositionContext);
                dialogLayout.content$delegate.setValue(composableLambdaImpl2);
                dialogLayout.shouldCreateCompositionOnAttachedToWindow = true;
                dialogLayout.createComposition();
                composerImpl.updateRememberedValue(dialogWrapper);
                obj = dialogWrapper;
            } else {
                i3 = i5;
                i4 = 32;
                obj = rememberedValue;
            }
            DialogWrapper dialogWrapper2 = (DialogWrapper) obj;
            boolean changedInstance = composerImpl.changedInstance(dialogWrapper2);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == obj2) {
                rememberedValue2 = new DialogWrapper.AnonymousClass2(dialogWrapper2, 1);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            AnchoredGroupPath.DisposableEffect(dialogWrapper2, (Function1) rememberedValue2, composerImpl);
            boolean changedInstance2 = composerImpl.changedInstance(dialogWrapper2) | ((i3 & 14) == 4) | ((i3 & 112) == i4) | composerImpl.changed(layoutDirection);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue3 == obj2) {
                rememberedValue3 = new AndroidDialog_androidKt$Dialog$2$1(dialogWrapper2, function0, dialogProperties, layoutDirection, 0);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            AnchoredGroupPath.SideEffect((Function0) rememberedValue3, composerImpl);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AndroidDialog_androidKt$Dialog$3(function0, dialogProperties, composableLambdaImpl, i, 0);
        }
    }

    public static final void access$DialogLayout(Modifier modifier, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1177876616);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            AndroidPopup_androidKt$SimpleStack$1 androidPopup_androidKt$SimpleStack$1 = AndroidPopup_androidKt$SimpleStack$1.INSTANCE$1;
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, modifier);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            int i4 = (((((i2 << 3) & 112) | (((i2 >> 3) & 14) | 384)) << 6) & 896) | 6;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, androidPopup_androidKt$SimpleStack$1, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            composableLambdaImpl.invoke(composerImpl, Integer.valueOf((i4 >> 6) & 14));
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AndroidDialog_androidKt$DialogLayout$2(modifier, composableLambdaImpl, i, 0);
        }
    }

    public static final int access$maxAllowedForSize(int i) {
        if (i < 8191) {
            return 262142;
        }
        if (i < 32767) {
            return 65534;
        }
        if (i < 65535) {
            return 32766;
        }
        if (i < 262143) {
            return 8190;
        }
        throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(i, "Can't represent a size of ", " in Constraints"));
    }

    public static final int bitsNeedForSizeUnchecked(int i) {
        if (i < 8191) {
            return 13;
        }
        if (i < 32767) {
            return 15;
        }
        if (i < 65535) {
            return 16;
        }
        return i < 262143 ? 18 : 255;
    }

    /* renamed from: constrain-4WqzIAM, reason: not valid java name */
    public static final long m715constrain4WqzIAM(long j, long j2) {
        return IntSizeKt.IntSize(Collections.coerceIn((int) (j2 >> 32), Constraints.m567getMinWidthimpl(j), Constraints.m565getMaxWidthimpl(j)), Collections.coerceIn((int) (j2 & 4294967295L), Constraints.m566getMinHeightimpl(j), Constraints.m564getMaxHeightimpl(j)));
    }

    /* renamed from: constrain-N9IONVI, reason: not valid java name */
    public static final long m716constrainN9IONVI(long j, long j2) {
        return Constraints(Collections.coerceIn(Constraints.m567getMinWidthimpl(j2), Constraints.m567getMinWidthimpl(j), Constraints.m565getMaxWidthimpl(j)), Collections.coerceIn(Constraints.m565getMaxWidthimpl(j2), Constraints.m567getMinWidthimpl(j), Constraints.m565getMaxWidthimpl(j)), Collections.coerceIn(Constraints.m566getMinHeightimpl(j2), Constraints.m566getMinHeightimpl(j), Constraints.m564getMaxHeightimpl(j)), Collections.coerceIn(Constraints.m564getMaxHeightimpl(j2), Constraints.m566getMinHeightimpl(j), Constraints.m564getMaxHeightimpl(j)));
    }

    /* renamed from: constrainHeight-K40F9xA, reason: not valid java name */
    public static final int m717constrainHeightK40F9xA(long j, int i) {
        return Collections.coerceIn(i, Constraints.m566getMinHeightimpl(j), Constraints.m564getMaxHeightimpl(j));
    }

    /* renamed from: constrainWidth-K40F9xA, reason: not valid java name */
    public static final int m718constrainWidthK40F9xA(long j, int i) {
        return Collections.coerceIn(i, Constraints.m567getMinWidthimpl(j), Constraints.m565getMaxWidthimpl(j));
    }

    public static Parcelable convert(Parcelable parcelable, Parcelable.Creator creator) {
        if (parcelable == null) {
            return null;
        }
        Parcelable parcelable2 = (Parcelable) maybeApplyMediaDescriptionParcelableBugWorkaround(parcelable);
        Parcel obtain = Parcel.obtain();
        try {
            parcelable2.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            return (Parcelable) maybeApplyMediaDescriptionParcelableBugWorkaround((Parcelable) creator.createFromParcel(obtain));
        } finally {
            obtain.recycle();
        }
    }

    public static ArrayList convertList(List list, Parcelable.Creator creator) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(convert((Parcelable) list.get(i), creator));
        }
        return arrayList;
    }

    public static final long createConstraints(int i, int i2, int i3, int i4) {
        int i5 = i4 == Integer.MAX_VALUE ? i3 : i4;
        int bitsNeedForSizeUnchecked = bitsNeedForSizeUnchecked(i5);
        int i6 = i2 == Integer.MAX_VALUE ? i : i2;
        int bitsNeedForSizeUnchecked2 = bitsNeedForSizeUnchecked(i6);
        if (bitsNeedForSizeUnchecked + bitsNeedForSizeUnchecked2 > 31) {
            throw new IllegalArgumentException("Can't represent a width of " + i6 + " and height of " + i5 + " in Constraints");
        }
        int i7 = i2 + 1;
        int i8 = i7 & (~(i7 >> 31));
        int i9 = i4 + 1;
        int i10 = i9 & (~(i9 >> 31));
        int i11 = 0;
        if (bitsNeedForSizeUnchecked2 != 13) {
            if (bitsNeedForSizeUnchecked2 == 18) {
                i11 = 3;
            } else if (bitsNeedForSizeUnchecked2 == 15) {
                i11 = 1;
            } else if (bitsNeedForSizeUnchecked2 == 16) {
                i11 = 2;
            }
        }
        int i12 = (((i11 & 2) >> 1) * 3) + ((i11 & 1) << 1);
        return (i8 << 33) | i11 | (i << 2) | (i3 << (i12 + 15)) | (i10 << (i12 + 46));
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m719equalsimpl0(int i, int i2) {
        return i == i2;
    }

    public static final int findParagraphByIndex(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            ParagraphInfo paragraphInfo = (ParagraphInfo) list.get(i3);
            char c = paragraphInfo.startIndex > i ? (char) 1 : paragraphInfo.endIndex <= i ? (char) 65535 : (char) 0;
            if (c < 0) {
                i2 = i3 + 1;
            } else {
                if (c <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int findParagraphByLineIndex(int i, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i3);
            char c = paragraphInfo.startLineIndex > i ? (char) 1 : paragraphInfo.endLineIndex <= i ? (char) 65535 : (char) 0;
            if (c < 0) {
                i2 = i3 + 1;
            } else {
                if (c <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int findParagraphByY(ArrayList arrayList, float f) {
        if (f <= 0.0f) {
            return 0;
        }
        if (f >= ((ParagraphInfo) CollectionsKt.last(arrayList)).bottom) {
            return CollectionsKt__CollectionsKt.getLastIndex(arrayList);
        }
        int size = arrayList.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i2);
            char c = paragraphInfo.top > f ? (char) 1 : paragraphInfo.bottom <= f ? (char) 65535 : (char) 0;
            if (c < 0) {
                i = i2 + 1;
            } else {
                if (c <= 0) {
                    return i2;
                }
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    /* renamed from: findParagraphsByRange-Sb-Bc2M, reason: not valid java name */
    public static final void m720findParagraphsByRangeSbBc2M(ArrayList arrayList, long j, Function1 function1) {
        int size = arrayList.size();
        for (int findParagraphByIndex = findParagraphByIndex(TextRange.m524getMinimpl(j), arrayList); findParagraphByIndex < size; findParagraphByIndex++) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(findParagraphByIndex);
            if (paragraphInfo.startIndex >= TextRange.m523getMaximpl(j)) {
                return;
            }
            if (paragraphInfo.startIndex != paragraphInfo.endIndex) {
                function1.invoke(paragraphInfo);
            }
        }
    }

    public static MinLinesConstrainer from(MinLinesConstrainer minLinesConstrainer, LayoutDirection layoutDirection, TextStyle textStyle, Density density, FontFamily.Resolver resolver) {
        if (minLinesConstrainer != null && layoutDirection == minLinesConstrainer.layoutDirection && Intrinsics.areEqual(textStyle, minLinesConstrainer.inputTextStyle) && density.getDensity() == minLinesConstrainer.density.density && resolver == minLinesConstrainer.fontFamilyResolver) {
            return minLinesConstrainer;
        }
        MinLinesConstrainer minLinesConstrainer2 = MinLinesConstrainer.last;
        if (minLinesConstrainer2 != null && layoutDirection == minLinesConstrainer2.layoutDirection && Intrinsics.areEqual(textStyle, minLinesConstrainer2.inputTextStyle) && density.getDensity() == minLinesConstrainer2.density.density && resolver == minLinesConstrainer2.fontFamilyResolver) {
            return minLinesConstrainer2;
        }
        MinLinesConstrainer minLinesConstrainer3 = new MinLinesConstrainer(layoutDirection, TsUtil.resolveDefaults(textStyle, layoutDirection), new DensityImpl(density.getDensity(), density.getFontScale()), resolver);
        MinLinesConstrainer.last = minLinesConstrainer3;
        return minLinesConstrainer3;
    }

    public static final ImageVector getAlbum() {
        ImageVector imageVector = _album;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Rounded.Album", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack m = Scale$$ExternalSyntheticOutline0.m(12.0f, 2.0f);
        m.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        m.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
        m.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        m.reflectiveCurveTo(17.52f, 2.0f, 12.0f, 2.0f);
        m.close();
        m.moveTo(12.0f, 16.5f);
        m.curveToRelative(-2.49f, 0.0f, -4.5f, -2.01f, -4.5f, -4.5f);
        m.reflectiveCurveTo(9.51f, 7.5f, 12.0f, 7.5f);
        m.reflectiveCurveToRelative(4.5f, 2.01f, 4.5f, 4.5f);
        m.reflectiveCurveToRelative(-2.01f, 4.5f, -4.5f, 4.5f);
        m.close();
        m.moveTo(12.0f, 11.0f);
        m.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        m.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        m.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        m.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        m.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, m.backing, solidColor);
        ImageVector build = builder.build();
        _album = build;
        return build;
    }

    /* renamed from: isSatisfiedBy-4WqzIAM, reason: not valid java name */
    public static final boolean m721isSatisfiedBy4WqzIAM(long j, long j2) {
        int m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j);
        int m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(j);
        int i = (int) (j2 >> 32);
        if (m567getMinWidthimpl <= i && i <= m565getMaxWidthimpl) {
            int m566getMinHeightimpl = Constraints.m566getMinHeightimpl(j);
            int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j);
            int i2 = (int) (j2 & 4294967295L);
            if (m566getMinHeightimpl <= i2 && i2 <= m564getMaxHeightimpl) {
                return true;
            }
        }
        return false;
    }

    public static Object maybeApplyMediaDescriptionParcelableBugWorkaround(Parcelable parcelable) {
        int i = Util.SDK_INT;
        if (i >= 21 && i < 23) {
            if (parcelable instanceof MediaBrowserCompat$MediaItem) {
                MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem = (MediaBrowserCompat$MediaItem) parcelable;
                MediaDescriptionCompat mediaDescriptionCompat = mediaBrowserCompat$MediaItem.mDescription;
                return new MediaBrowserCompat$MediaItem(new MediaDescriptionCompat(mediaDescriptionCompat.mMediaId, mediaDescriptionCompat.mTitle, mediaDescriptionCompat.mSubtitle, mediaDescriptionCompat.mDescription, mediaDescriptionCompat.mIcon, mediaDescriptionCompat.mIconUri, mediaDescriptionCompat.mExtras, mediaDescriptionCompat.mMediaUri), mediaBrowserCompat$MediaItem.mFlags);
            }
            if (parcelable instanceof MediaDescriptionCompat) {
                MediaDescriptionCompat mediaDescriptionCompat2 = (MediaDescriptionCompat) parcelable;
                return new MediaDescriptionCompat(mediaDescriptionCompat2.mMediaId, mediaDescriptionCompat2.mTitle, mediaDescriptionCompat2.mSubtitle, mediaDescriptionCompat2.mDescription, mediaDescriptionCompat2.mIcon, mediaDescriptionCompat2.mIconUri, mediaDescriptionCompat2.mExtras, mediaDescriptionCompat2.mMediaUri);
            }
        }
        return parcelable;
    }

    /* renamed from: offset-NN6Ew-U, reason: not valid java name */
    public static final long m722offsetNN6EwU(int i, int i2, long j) {
        int m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j) + i;
        if (m567getMinWidthimpl < 0) {
            m567getMinWidthimpl = 0;
        }
        int m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(j);
        if (m565getMaxWidthimpl != Integer.MAX_VALUE && (m565getMaxWidthimpl = m565getMaxWidthimpl + i) < 0) {
            m565getMaxWidthimpl = 0;
        }
        int m566getMinHeightimpl = Constraints.m566getMinHeightimpl(j) + i2;
        if (m566getMinHeightimpl < 0) {
            m566getMinHeightimpl = 0;
        }
        int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j);
        if (m564getMaxHeightimpl != Integer.MAX_VALUE) {
            int i3 = m564getMaxHeightimpl + i2;
            m564getMaxHeightimpl = i3 >= 0 ? i3 : 0;
        }
        return Constraints(m567getMinWidthimpl, m565getMaxWidthimpl, m566getMinHeightimpl, m564getMaxHeightimpl);
    }

    public static final SaveableStateHolderImpl rememberSaveableStateHolder(ComposerImpl composerImpl) {
        composerImpl.startReplaceGroup(-796080049);
        SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) MathHelpersKt.rememberSaveable(new Object[0], SaveableStateHolderImpl.Saver, SaveableStateHolderKt$rememberSaveableStateHolder$1.INSTANCE, composerImpl, 3072, 4);
        saveableStateHolderImpl.parentSaveableStateRegistry = (SaveableStateRegistry) composerImpl.consume(SaveableStateRegistryKt.LocalSaveableStateRegistry);
        composerImpl.end(false);
        return saveableStateHolderImpl;
    }

    public static int roundToInt(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    public static long roundToLong(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d);
    }

    public static final ExtractedText toExtractedText(TextFieldValue textFieldValue) {
        ExtractedText extractedText = new ExtractedText();
        String str = textFieldValue.annotatedString.text;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = textFieldValue.selection;
        extractedText.selectionStart = TextRange.m524getMinimpl(j);
        extractedText.selectionEnd = TextRange.m523getMaximpl(j);
        extractedText.flags = !StringsKt.contains$default(textFieldValue.annotatedString.text, '\n') ? 1 : 0;
        return extractedText;
    }

    public Metadata decode(MetadataInputBuffer metadataInputBuffer) {
        ByteBuffer byteBuffer = metadataInputBuffer.data;
        byteBuffer.getClass();
        Log.checkArgument(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return decode(metadataInputBuffer, byteBuffer);
    }

    public abstract Metadata decode(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer);

    public abstract View onFindViewById(int i);

    public abstract boolean onHasView();

    public abstract void setAppearanceLightNavigationBars(boolean z);

    public abstract void setAppearanceLightStatusBars(boolean z);

    public static int roundToInt(float f) {
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f);
    }
}
