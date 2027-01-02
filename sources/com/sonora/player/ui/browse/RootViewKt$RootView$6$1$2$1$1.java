package com.sonora.player.ui.browse;

import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.Scale;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.Slide;
import androidx.compose.animation.TransitionData;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt$scroll$2;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope$onDrawBehind$1;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollElement;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.util.MathHelpersKt;
import coil.util.Bitmaps;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.Track;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.ui.common.ControlsKt$PullToRefresh$3;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.DialogsKt$ThemedAlert$2;
import com.sonora.player.ui.common.ListsKt$ThemedRow$1;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.dsp.DSPHomeViewKt$SleepPresetGrid$1;
import com.sonora.player.ui.player.NowPlayingMenuActions;
import com.sonora.player.ui.player.NowPlayingViewKt$NowPlayingScreen$2$3$1;
import com.sonora.player.ui.player.PullToDismiss;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RootViewKt$RootView$6$1$2$1$1 implements Function2 {
    public final /* synthetic */ Object $keyboardIsUp$delegate;
    public final /* synthetic */ Object $navigators;
    public final /* synthetic */ Function0 $openPlayer;
    public final /* synthetic */ MutableState $opened$delegate;
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Object $selectedTab$delegate;
    public final /* synthetic */ boolean $showFullPlayer;
    public final /* synthetic */ State $trackLoaded$delegate;
    public final /* synthetic */ Object $transition;

    public RootViewKt$RootView$6$1$2$1$1(PullToDismiss pullToDismiss, MutableState mutableState, Track track, boolean z, NowPlayingMenuActions nowPlayingMenuActions, Function0 function0, MutableState mutableState2, MutableState mutableState3) {
        this.$selectedTab$delegate = pullToDismiss;
        this.$opened$delegate = mutableState;
        this.$navigators = track;
        this.$showFullPlayer = z;
        this.$keyboardIsUp$delegate = nowPlayingMenuActions;
        this.$openPlayer = function0;
        this.$trackLoaded$delegate = mutableState2;
        this.$transition = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier.Companion companion;
        Modifier then;
        Object obj3 = this.$transition;
        State state = this.$trackLoaded$delegate;
        Object obj4 = this.$navigators;
        Object obj5 = this.$keyboardIsUp$delegate;
        NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
        Object obj6 = this.$selectedTab$delegate;
        Unit unit = Unit.INSTANCE;
        final int i = 1;
        final int i2 = 0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl.getSkipping()) {
                    List list = RootViewKt.tabs;
                    ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) obj6;
                    int intValue = parcelableSnapshotMutableIntState.getIntValue();
                    List list2 = (List) this.$opened$delegate.getValue();
                    boolean z = this.$showFullPlayer;
                    RootViewKt.TabStack(intValue, list2, ThreadMap_jvmKt.rememberComposableLambda(-536479778, new ControlsKt$PullToRefresh$3(i, (List) obj4, parcelableSnapshotMutableIntState, z), composerImpl), composerImpl, 384);
                    composerImpl.startReplaceGroup(2126597401);
                    boolean booleanValue = ((Boolean) ((State) obj5).getValue()).booleanValue();
                    BiasAlignment biasAlignment = Alignment.Companion.BottomCenter;
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                    if (booleanValue) {
                        companion = companion2;
                    } else {
                        boolean booleanValue2 = ((Boolean) state.getValue()).booleanValue();
                        Modifier align = boxScopeInstance.align(companion2, biasAlignment);
                        SpringSpec spring$default = AnimatableKt.spring$default(0.85f, 320.0f, null, 4);
                        composerImpl.startReplaceGroup(2126605930);
                        Object rememberedValue = composerImpl.rememberedValue();
                        if (rememberedValue == neverEqualPolicy) {
                            rememberedValue = new ID3TagWriter$$ExternalSyntheticLambda3(21);
                            composerImpl.updateRememberedValue(rememberedValue);
                        }
                        composerImpl.end(false);
                        TwoWayConverterImpl twoWayConverterImpl = EnterExitTransitionKt.TransformOriginVectorConverter;
                        EnterTransitionImpl plus = new EnterTransitionImpl(new TransitionData(null, new Slide(new CacheDrawScope$onDrawBehind$1(4, (Function1) rememberedValue), spring$default), null, null, false, null, 61)).plus(EnterExitTransitionKt.fadeIn$default(null, 3));
                        SpringSpec spring$default2 = AnimatableKt.spring$default(0.85f, 320.0f, null, 4);
                        composerImpl.startReplaceGroup(2126609802);
                        Object rememberedValue2 = composerImpl.rememberedValue();
                        if (rememberedValue2 == neverEqualPolicy) {
                            rememberedValue2 = new ID3TagWriter$$ExternalSyntheticLambda3(21);
                            composerImpl.updateRememberedValue(rememberedValue2);
                        }
                        composerImpl.end(false);
                        companion = companion2;
                        Scale.AnimatedVisibility(booleanValue2, align, plus, new ExitTransitionImpl(new TransitionData(null, new Slide(new CacheDrawScope$onDrawBehind$1(6, (Function1) rememberedValue2), spring$default2), null, null, false, null, 61)).plus(EnterExitTransitionKt.fadeOut$default(null, 3)), null, ThreadMap_jvmKt.rememberComposableLambda(-1077998700, new ListsKt$ThemedRow$1((PlayerTransition) obj3, 5, this.$openPlayer), composerImpl), composerImpl, 200064, 16);
                    }
                    composerImpl.end(false);
                    if (!z) {
                        DialogsKt.ToastHost(OffsetKt.imePadding(boxScopeInstance.align(companion, biasAlignment)), composerImpl, 0);
                        break;
                    }
                } else {
                    composerImpl.skipToGroupEnd();
                    break;
                }
                break;
            default:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl2.getSkipping()) {
                    FillElement fillElement = SizeKt.FillWholeMaxSize;
                    composerImpl2.startReplaceGroup(1847974195);
                    final PullToDismiss pullToDismiss = (PullToDismiss) obj6;
                    boolean changedInstance = composerImpl2.changedInstance(pullToDismiss);
                    Object rememberedValue3 = composerImpl2.rememberedValue();
                    if (changedInstance || rememberedValue3 == neverEqualPolicy) {
                        rememberedValue3 = new Function1() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$NowPlayingScreen$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) {
                                switch (i2) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        pullToDismiss.height = (int) (((IntSize) obj7).packedValue & 4294967295L);
                                        break;
                                    default:
                                        ReusableGraphicsLayerScope graphicsLayer = (ReusableGraphicsLayerScope) obj7;
                                        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
                                        graphicsLayer.setTranslationY(pullToDismiss.offset$delegate.getFloatValue());
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl2.updateRememberedValue(rememberedValue3);
                    }
                    composerImpl2.end(false);
                    Modifier onSizeChanged = LayoutIdKt.onSizeChanged(fillElement, (Function1) rememberedValue3);
                    composerImpl2.startReplaceGroup(1847979436);
                    boolean changedInstance2 = composerImpl2.changedInstance(pullToDismiss);
                    Object rememberedValue4 = composerImpl2.rememberedValue();
                    if (changedInstance2 || rememberedValue4 == neverEqualPolicy) {
                        rememberedValue4 = new Function1() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$NowPlayingScreen$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) {
                                switch (i) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        pullToDismiss.height = (int) (((IntSize) obj7).packedValue & 4294967295L);
                                        break;
                                    default:
                                        ReusableGraphicsLayerScope graphicsLayer = (ReusableGraphicsLayerScope) obj7;
                                        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
                                        graphicsLayer.setTranslationY(pullToDismiss.offset$delegate.getFloatValue());
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl2.updateRememberedValue(rememberedValue4);
                    }
                    composerImpl2.end(false);
                    Modifier graphicsLayer = ColorKt.graphicsLayer(onSizeChanged, (Function1) rememberedValue4);
                    composerImpl2.startReplaceGroup(1847984496);
                    Object rememberedValue5 = composerImpl2.rememberedValue();
                    if (rememberedValue5 == neverEqualPolicy) {
                        rememberedValue5 = new NowPlayingViewKt$NowPlayingScreen$2$3$1(2, null);
                        composerImpl2.updateRememberedValue(rememberedValue5);
                    }
                    composerImpl2.end(false);
                    then = SuspendingPointerInputFilterKt.pointerInput(graphicsLayer, unit, (Function2) rememberedValue5).then(new NestedScrollElement(pullToDismiss, null));
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                    int i3 = composerImpl2.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, then);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i3))) {
                        Scale$$ExternalSyntheticOutline0.m(i3, composerImpl2, i3, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    Bitmaps.NowPlayingBackground(0, composerImpl2);
                    WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                    Modifier windowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(fillElement, Arrangement$End$1.current(composerImpl2).safeDrawing);
                    final NowPlayingMenuActions nowPlayingMenuActions = (NowPlayingMenuActions) obj5;
                    final Function0 function0 = this.$openPlayer;
                    final MutableState mutableState = this.$opened$delegate;
                    final Track track = (Track) obj4;
                    final boolean z2 = this.$showFullPlayer;
                    final MutableState mutableState2 = (MutableState) state;
                    final MutableState mutableState3 = (MutableState) obj3;
                    OffsetKt.BoxWithConstraints(windowInsetsPadding, null, false, ThreadMap_jvmKt.rememberComposableLambda(-292421890, new Function3() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$NowPlayingScreen$2$4$1

                        /* renamed from: com.sonora.player.ui.player.NowPlayingViewKt$NowPlayingScreen$2$4$1$2, reason: invalid class name */
                        public final class AnonymousClass2 implements Function2 {
                            public final /* synthetic */ int $r8$classId;
                            public final /* synthetic */ Track $track;

                            public /* synthetic */ AnonymousClass2(Track track, int i) {
                                this.$r8$classId = i;
                                this.$track = track;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                switch (this.$r8$classId) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        ComposerImpl composerImpl = (ComposerImpl) obj;
                                        if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                                            composerImpl.skipToGroupEnd();
                                        } else {
                                            Bitmaps.TitleBlock(this.$track, composerImpl, 0);
                                        }
                                        break;
                                    case 1:
                                        ComposerImpl composerImpl2 = (ComposerImpl) obj;
                                        if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                            composerImpl2.skipToGroupEnd();
                                        } else {
                                            Lifecycles.SeekSection(this.$track, null, composerImpl2, 0);
                                        }
                                        break;
                                    default:
                                        ComposerImpl composerImpl3 = (ComposerImpl) obj;
                                        if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                            composerImpl3.skipToGroupEnd();
                                        } else {
                                            MathHelpersKt.TrackInfoView(this.$track, composerImpl3, 0);
                                        }
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:31:0x014d, code lost:
                        
                            if (kotlin.jvm.internal.Intrinsics.areEqual(r15.rememberedValue(), java.lang.Integer.valueOf(r10)) == false) goto L36;
                         */
                        @Override // kotlin.jvm.functions.Function3
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke(Object obj7, Object obj8, Object obj9) {
                            Track track2;
                            Modifier composed;
                            int i4 = 4;
                            final int i5 = 0;
                            int i6 = 1;
                            BoxWithConstraintsScopeImpl BoxWithConstraints = (BoxWithConstraintsScopeImpl) obj7;
                            ComposerImpl composerImpl3 = (ComposerImpl) obj8;
                            int intValue2 = ((Number) obj9).intValue();
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((intValue2 & 6) == 0) {
                                intValue2 |= composerImpl3.changed(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((intValue2 & 19) == 18 && composerImpl3.getSkipping()) {
                                composerImpl3.skipToGroupEnd();
                            } else {
                                NowPlayingMenuActions nowPlayingMenuActions2 = nowPlayingMenuActions;
                                Function0 function02 = function0;
                                Track track3 = track;
                                ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(-1977793833, new DialogsKt$ThemedAlert$2(track3, z2, nowPlayingMenuActions2, function02, 4), composerImpl3);
                                composerImpl3.startReplaceGroup(-1443796928);
                                MutableState mutableState4 = MutableState.this;
                                boolean changed = composerImpl3.changed(mutableState4);
                                Object rememberedValue6 = composerImpl3.rememberedValue();
                                Object obj10 = Composer$Companion.Empty;
                                if (changed || rememberedValue6 == obj10) {
                                    rememberedValue6 = new MenusKt$$ExternalSyntheticLambda4(mutableState4, 28);
                                    composerImpl3.updateRememberedValue(rememberedValue6);
                                }
                                final Function0 function03 = (Function0) rememberedValue6;
                                composerImpl3.end(false);
                                float m76getMaxWidthD9Ej5fM = BoxWithConstraints.m76getMaxWidthD9Ej5fM();
                                long j = BoxWithConstraints.constraints;
                                int compare = Float.compare(m76getMaxWidthD9Ej5fM, Constraints.m560getHasBoundedHeightimpl(j) ? BoxWithConstraints.density.mo56toDpu2uoSUM(Constraints.m564getMaxHeightimpl(j)) : Float.POSITIVE_INFINITY);
                                MutableState mutableState5 = mutableState3;
                                MutableState mutableState6 = mutableState2;
                                if (compare <= 0) {
                                    composerImpl3.startReplaceGroup(-1807945037);
                                    int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j);
                                    FillElement fillElement2 = SizeKt.FillWholeMaxSize;
                                    ComposableLambdaImpl rememberComposableLambda2 = ThreadMap_jvmKt.rememberComposableLambda(-895922942, new Function3() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$NowPlayingScreen$2$4$1.1
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                            switch (i5) {
                                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                    float f = ((Dp) obj11).value;
                                                    ComposerImpl composerImpl4 = (ComposerImpl) obj12;
                                                    int intValue3 = ((Number) obj13).intValue();
                                                    if ((intValue3 & 6) == 0) {
                                                        intValue3 |= composerImpl4.changed(f) ? 4 : 2;
                                                    }
                                                    if ((intValue3 & 19) == 18 && composerImpl4.getSkipping()) {
                                                        composerImpl4.skipToGroupEnd();
                                                    } else {
                                                        Bitmaps.m658ArtworkAreakHDZbjc(f, function03, composerImpl4, intValue3 & 14);
                                                    }
                                                    break;
                                                default:
                                                    BoxWithConstraintsScopeImpl BoxWithConstraints2 = (BoxWithConstraintsScopeImpl) obj11;
                                                    ComposerImpl composerImpl5 = (ComposerImpl) obj12;
                                                    int intValue4 = ((Number) obj13).intValue();
                                                    Intrinsics.checkNotNullParameter(BoxWithConstraints2, "$this$BoxWithConstraints");
                                                    if ((intValue4 & 6) == 0) {
                                                        intValue4 |= composerImpl5.changed(BoxWithConstraints2) ? 4 : 2;
                                                    }
                                                    if ((intValue4 & 19) == 18 && composerImpl5.getSkipping()) {
                                                        composerImpl5.skipToGroupEnd();
                                                    } else {
                                                        float m76getMaxWidthD9Ej5fM2 = BoxWithConstraints2.m76getMaxWidthD9Ej5fM();
                                                        long j2 = BoxWithConstraints2.constraints;
                                                        Bitmaps.m658ArtworkAreakHDZbjc(Math.min(Math.min(m76getMaxWidthD9Ej5fM2, Constraints.m560getHasBoundedHeightimpl(j2) ? BoxWithConstraints2.density.mo56toDpu2uoSUM(Constraints.m564getMaxHeightimpl(j2)) : Float.POSITIVE_INFINITY), NowPlayingLayoutKt.MaximumArtworkSide), function03, composerImpl5, 0);
                                                    }
                                                    break;
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, composerImpl3);
                                    ComposableLambdaImpl rememberComposableLambda3 = ThreadMap_jvmKt.rememberComposableLambda(-371843851, new AnonymousClass2(track3, i5), composerImpl3);
                                    ComposableLambdaImpl rememberComposableLambda4 = ThreadMap_jvmKt.rememberComposableLambda(41062356, new AnonymousClass2(track3, i6), composerImpl3);
                                    ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$NowPlayingViewKt.f41lambda1;
                                    NowPlayingLayoutKt.NowPlayingPortraitLayout(m564getMaxHeightimpl, fillElement2, rememberComposableLambda, rememberComposableLambda2, rememberComposableLambda3, rememberComposableLambda4, ThreadMap_jvmKt.rememberComposableLambda(866874770, new DSPHomeViewKt$SleepPresetGrid$1(mutableState6, mutableState5, function03, i4), composerImpl3), composerImpl3, 115043760);
                                    composerImpl3.end(false);
                                } else {
                                    composerImpl3.startReplaceGroup(-1807141238);
                                    Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
                                    FillElement fillElement3 = SizeKt.FillWholeMaxSize;
                                    float f = NowPlayingLayoutKt.NowPlayingSideMargin;
                                    Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(OffsetKt.m92paddingVpY3zN4$default(fillElement3, f, 0.0f, 2), 0.0f, 0.0f, 0.0f, NowPlayingLayoutKt.NowPlayingBottomMargin, 7);
                                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl3, 0);
                                    int i7 = composerImpl3.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
                                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl3, m94paddingqDBjuR0$default);
                                    ComposeUiNode.Companion.getClass();
                                    Function0 function04 = ComposeUiNode.Companion.Constructor;
                                    composerImpl3.startReusableNode();
                                    if (composerImpl3.inserting) {
                                        composerImpl3.createNode(function04);
                                    } else {
                                        composerImpl3.useNode();
                                    }
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetMeasurePolicy;
                                    AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy, composeUiNode$Companion$SetModifier$12);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$13);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                    if (composerImpl3.inserting) {
                                        track2 = track3;
                                    } else {
                                        track2 = track3;
                                    }
                                    Scale$$ExternalSyntheticOutline0.m(i7, composerImpl3, i7, composeUiNode$Companion$SetModifier$14);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetModifier;
                                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier2, composeUiNode$Companion$SetModifier$15);
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    rememberComposableLambda.invoke(composerImpl3, 6);
                                    Modifier then2 = columnScopeInstance.weight(companion3, true).then(SizeKt.FillWholeMaxWidth);
                                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl3, 48);
                                    int i8 = composerImpl3.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl3.currentCompositionLocalScope();
                                    Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl3, then2);
                                    composerImpl3.startReusableNode();
                                    if (composerImpl3.inserting) {
                                        composerImpl3.createNode(function04);
                                    } else {
                                        composerImpl3.useNode();
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl3, rowMeasurePolicy, composeUiNode$Companion$SetModifier$12);
                                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$13);
                                    if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i8))) {
                                        Scale$$ExternalSyntheticOutline0.m(i8, composerImpl3, i8, composeUiNode$Companion$SetModifier$14);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier3, composeUiNode$Companion$SetModifier$15);
                                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                    final int i9 = 1;
                                    Track track4 = track2;
                                    OffsetKt.BoxWithConstraints(OffsetKt.m90padding3ABfNKs(ClipKt.clip(SizeKt.fillMaxHeight(rowScopeInstance.weight(companion3, 0.45f, true), 1.0f), ColorKt.RectangleShape), 8), Alignment.Companion.Center, false, ThreadMap_jvmKt.rememberComposableLambda(-1375258838, new Function3() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$NowPlayingScreen$2$4$1.1
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                            switch (i9) {
                                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                    float f2 = ((Dp) obj11).value;
                                                    ComposerImpl composerImpl4 = (ComposerImpl) obj12;
                                                    int intValue3 = ((Number) obj13).intValue();
                                                    if ((intValue3 & 6) == 0) {
                                                        intValue3 |= composerImpl4.changed(f2) ? 4 : 2;
                                                    }
                                                    if ((intValue3 & 19) == 18 && composerImpl4.getSkipping()) {
                                                        composerImpl4.skipToGroupEnd();
                                                    } else {
                                                        Bitmaps.m658ArtworkAreakHDZbjc(f2, function03, composerImpl4, intValue3 & 14);
                                                    }
                                                    break;
                                                default:
                                                    BoxWithConstraintsScopeImpl BoxWithConstraints2 = (BoxWithConstraintsScopeImpl) obj11;
                                                    ComposerImpl composerImpl5 = (ComposerImpl) obj12;
                                                    int intValue4 = ((Number) obj13).intValue();
                                                    Intrinsics.checkNotNullParameter(BoxWithConstraints2, "$this$BoxWithConstraints");
                                                    if ((intValue4 & 6) == 0) {
                                                        intValue4 |= composerImpl5.changed(BoxWithConstraints2) ? 4 : 2;
                                                    }
                                                    if ((intValue4 & 19) == 18 && composerImpl5.getSkipping()) {
                                                        composerImpl5.skipToGroupEnd();
                                                    } else {
                                                        float m76getMaxWidthD9Ej5fM2 = BoxWithConstraints2.m76getMaxWidthD9Ej5fM();
                                                        long j2 = BoxWithConstraints2.constraints;
                                                        Bitmaps.m658ArtworkAreakHDZbjc(Math.min(Math.min(m76getMaxWidthD9Ej5fM2, Constraints.m560getHasBoundedHeightimpl(j2) ? BoxWithConstraints2.density.mo56toDpu2uoSUM(Constraints.m564getMaxHeightimpl(j2)) : Float.POSITIVE_INFINITY), NowPlayingLayoutKt.MaximumArtworkSide), function03, composerImpl5, 0);
                                                    }
                                                    break;
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, composerImpl3), composerImpl3, 3120, 4);
                                    OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(f));
                                    composed = Actual_jvmKt.composed(SizeKt.fillMaxHeight(rowScopeInstance.weight(companion3, 0.55f, true), 1.0f), new ScrollKt$scroll$2(ImageKt.rememberScrollState(composerImpl3), false, null, true, true));
                                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.Center, Alignment.Companion.CenterHorizontally, composerImpl3, 54);
                                    int i10 = composerImpl3.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl3.currentCompositionLocalScope();
                                    Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl3, composed);
                                    composerImpl3.startReusableNode();
                                    if (composerImpl3.inserting) {
                                        composerImpl3.createNode(function04);
                                    } else {
                                        composerImpl3.useNode();
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$12);
                                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$13);
                                    if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i10))) {
                                        Scale$$ExternalSyntheticOutline0.m(i10, composerImpl3, i10, composeUiNode$Companion$SetModifier$14);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier4, composeUiNode$Companion$SetModifier$15);
                                    Bitmaps.TitleBlock(track4, composerImpl3, 0);
                                    Lifecycles.SeekSection(track4, null, composerImpl3, 0);
                                    Bitmaps.TransportRow(0, composerImpl3);
                                    composerImpl3.startReplaceGroup(-1491342821);
                                    boolean changed2 = composerImpl3.changed(mutableState6);
                                    Object rememberedValue7 = composerImpl3.rememberedValue();
                                    if (changed2 || rememberedValue7 == obj10) {
                                        rememberedValue7 = new MenusKt$$ExternalSyntheticLambda4(mutableState6, 29);
                                        composerImpl3.updateRememberedValue(rememberedValue7);
                                    }
                                    Function0 function05 = (Function0) rememberedValue7;
                                    composerImpl3.end(false);
                                    composerImpl3.startReplaceGroup(-1491341731);
                                    boolean changed3 = composerImpl3.changed(mutableState5);
                                    Object rememberedValue8 = composerImpl3.rememberedValue();
                                    if (changed3 || rememberedValue8 == obj10) {
                                        rememberedValue8 = new TrackInfoViewKt$$ExternalSyntheticLambda2(mutableState5, 1);
                                        composerImpl3.updateRememberedValue(rememberedValue8);
                                    }
                                    composerImpl3.end(false);
                                    Bitmaps.SecondaryRow(function05, (Function0) rememberedValue8, function03, composerImpl3, 0);
                                    OffsetKt.Spacer(composerImpl3, SizeKt.m97height3ABfNKs(companion3, 4));
                                    Bitmaps.BottomBar(0, composerImpl3);
                                    composerImpl3.end(true);
                                    composerImpl3.end(true);
                                    composerImpl3.end(true);
                                    composerImpl3.end(false);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, composerImpl2), composerImpl2, 3072, 6);
                    composerImpl2.end(true);
                    break;
                } else {
                    composerImpl2.skipToGroupEnd();
                    break;
                }
                break;
        }
        return unit;
    }

    public RootViewKt$RootView$6$1$2$1$1(boolean z, ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState, MutableState mutableState, List list, State state, State state2, PlayerTransition playerTransition, Function0 function0) {
        this.$showFullPlayer = z;
        this.$selectedTab$delegate = parcelableSnapshotMutableIntState;
        this.$opened$delegate = mutableState;
        this.$navigators = list;
        this.$keyboardIsUp$delegate = state;
        this.$trackLoaded$delegate = state2;
        this.$transition = playerTransition;
        this.$openPlayer = function0;
    }
}
