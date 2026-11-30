package androidx.compose.material3;

import android.view.DragEvent;
import androidx.activity.ComponentActivity$$ExternalSyntheticLambda5;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.compose.BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1;
import androidx.activity.compose.BackHandlerKt$BackHandler$backCallback$1$1;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.EnterExitState;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData;
import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.OffsetNode;
import androidx.compose.foundation.layout.OffsetPxNode;
import androidx.compose.foundation.layout.PaddingNode;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesModifier;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.LegacyTextFieldState$onValueChange$1;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.selection.MultiSelectionLayout;
import androidx.compose.foundation.text.selection.SelectableInfo;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.material3.internal.DraggableAnchorsNode;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.draganddrop.DragAndDropNode;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.DragAndDropModifierOnDragListener;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.extractor.ts.TsUtil;
import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveAuthHostKt$DriveAuthHost$lambda$6$lambda$5$$inlined$onDispose$1;
import com.sonora.player.ui.browse.RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public final class AppBarKt$settleAppBar$2 extends Lambda implements Function1 {
    public final /* synthetic */ Object $lastValue;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $remainingVelocity;
    public final /* synthetic */ Object $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AppBarKt$settleAppBar$2(FocusTargetNode focusTargetNode, FocusOwnerImpl focusOwnerImpl, Function1 function1) {
        super(1);
        this.$r8$classId = 19;
        this.$lastValue = focusTargetNode;
        this.$remainingVelocity = focusOwnerImpl;
        this.$state = (Lambda) function1;
    }

    /* JADX WARN: Type inference failed for: r11v87, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean booleanValue;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                AnimationScope animationScope = (AnimationScope) obj;
                float floatValue = ((Number) animationScope.value$delegate.getValue()).floatValue();
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) this.$lastValue;
                float f = floatValue - ref$FloatRef.element;
                TopAppBarState topAppBarState = (TopAppBarState) this.$state;
                float floatValue2 = topAppBarState._heightOffset.getFloatValue();
                topAppBarState.setHeightOffset(floatValue2 + f);
                float abs = Math.abs(floatValue2 - topAppBarState._heightOffset.getFloatValue());
                ref$FloatRef.element = ((Number) animationScope.value$delegate.getValue()).floatValue();
                ((Ref$FloatRef) this.$remainingVelocity).element = ((Number) animationScope.typeConverter.convertFromVector.invoke(animationScope.velocityVector)).floatValue();
                if (Math.abs(f - abs) > 0.5f) {
                    animationScope.cancelAnimation();
                }
                return Unit.INSTANCE;
            case 1:
                OnBackPressedDispatcher onBackPressedDispatcher = (OnBackPressedDispatcher) this.$lastValue;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.$remainingVelocity;
                BackHandlerKt$BackHandler$backCallback$1$1 backHandlerKt$BackHandler$backCallback$1$1 = (BackHandlerKt$BackHandler$backCallback$1$1) this.$state;
                onBackPressedDispatcher.addCallback(lifecycleOwner, backHandlerKt$BackHandler$backCallback$1$1);
                return new BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1(0, backHandlerKt$BackHandler$backCallback$1$1);
            case 2:
                return new DriveAuthHostKt$DriveAuthHost$lambda$6$lambda$5$$inlined$onDispose$1((SnapshotStateList) this.$lastValue, this.$remainingVelocity, (AnimatedContentTransitionScopeImpl) this.$state, 1);
            case 3:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
                Transition.DeferredAnimation.DeferredAnimationData deferredAnimationData = (Transition.DeferredAnimation.DeferredAnimationData) this.$lastValue;
                reusableGraphicsLayerScope.setAlpha(deferredAnimationData != null ? ((Number) deferredAnimationData.getValue()).floatValue() : 1.0f);
                Transition.DeferredAnimation.DeferredAnimationData deferredAnimationData2 = (Transition.DeferredAnimation.DeferredAnimationData) this.$remainingVelocity;
                reusableGraphicsLayerScope.setScaleX(deferredAnimationData2 != null ? ((Number) deferredAnimationData2.getValue()).floatValue() : 1.0f);
                reusableGraphicsLayerScope.setScaleY(deferredAnimationData2 != null ? ((Number) deferredAnimationData2.getValue()).floatValue() : 1.0f);
                Transition.DeferredAnimation.DeferredAnimationData deferredAnimationData3 = (Transition.DeferredAnimation.DeferredAnimationData) this.$state;
                reusableGraphicsLayerScope.m352setTransformOrigin__ExYCQ(deferredAnimationData3 != null ? ((TransformOrigin) deferredAnimationData3.getValue()).packedValue : TransformOrigin.Center);
                return Unit.INSTANCE;
            case 4:
                int ordinal = ((EnterExitState) obj).ordinal();
                TransformOrigin transformOrigin = null;
                ExitTransitionImpl exitTransitionImpl = (ExitTransitionImpl) this.$state;
                if (ordinal == 0) {
                    TransitionData transitionData = exitTransitionImpl.data;
                } else if (ordinal == 1) {
                    transformOrigin = (TransformOrigin) this.$lastValue;
                } else {
                    if (ordinal != 2) {
                        throw new HttpException();
                    }
                    TransitionData transitionData2 = exitTransitionImpl.data;
                }
                return new TransformOrigin(transformOrigin != null ? transformOrigin.packedValue : TransformOrigin.Center);
            case OffsetKt.Right /* 5 */:
                float floatValue3 = ((Number) obj).floatValue();
                ContentInViewNode contentInViewNode = (ContentInViewNode) this.$lastValue;
                float f2 = contentInViewNode.reverseDirection ? 1.0f : -1.0f;
                ScrollingLogic scrollingLogic = contentInViewNode.scrollingLogic;
                long m68reverseIfNeededMKHz9U = scrollingLogic.m68reverseIfNeededMKHz9U(scrollingLogic.m70toOffsettuRUvjQ(f2 * floatValue3));
                ScrollingLogic scrollingLogic2 = ((ScrollingLogic$nestedScrollScope$1) this.$state).this$0;
                float m69toFloatk4lQ0M = scrollingLogic.m69toFloatk4lQ0M(scrollingLogic.m68reverseIfNeededMKHz9U(ScrollingLogic.m66access$performScroll3eAAhYA(scrollingLogic2, scrollingLogic2.outerStateScope, m68reverseIfNeededMKHz9U, 1))) * f2;
                if (Math.abs(m69toFloatk4lQ0M) < Math.abs(floatValue3)) {
                    Job job = (Job) this.$remainingVelocity;
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + m69toFloatk4lQ0M + " < " + floatValue3 + ')');
                    cancellationException.initCause(null);
                    job.cancel(cancellationException);
                }
                return Unit.INSTANCE;
            case OffsetKt.End /* 6 */:
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                OffsetNode offsetNode = (OffsetNode) this.$lastValue;
                boolean z = offsetNode.rtlAware;
                MeasureScope measureScope = (MeasureScope) this.$state;
                Placeable placeable = (Placeable) this.$remainingVelocity;
                if (z) {
                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable, measureScope.mo53roundToPx0680j_4(offsetNode.x), measureScope.mo53roundToPx0680j_4(offsetNode.y));
                } else {
                    Placeable.PlacementScope.place$default(placementScope, placeable, measureScope.mo53roundToPx0680j_4(offsetNode.x), measureScope.mo53roundToPx0680j_4(offsetNode.y));
                }
                return Unit.INSTANCE;
            case 7:
                Placeable.PlacementScope placementScope2 = (Placeable.PlacementScope) obj;
                OffsetPxNode offsetPxNode = (OffsetPxNode) this.$lastValue;
                long j = ((IntOffset) offsetPxNode.offset.invoke((MeasureScope) this.$remainingVelocity)).packedValue;
                boolean z2 = offsetPxNode.rtlAware;
                Placeable placeable2 = (Placeable) this.$state;
                if (z2) {
                    Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope2, placeable2, (int) (j >> 32), (int) (j & 4294967295L));
                } else {
                    Placeable.PlacementScope.placeWithLayer$default(placementScope2, placeable2, (int) (j >> 32), (int) (j & 4294967295L), null, 12);
                }
                return Unit.INSTANCE;
            case 8:
                Placeable.PlacementScope placementScope3 = (Placeable.PlacementScope) obj;
                PaddingNode paddingNode = (PaddingNode) this.$lastValue;
                boolean z3 = paddingNode.rtlAware;
                MeasureScope measureScope2 = (MeasureScope) this.$state;
                Placeable placeable3 = (Placeable) this.$remainingVelocity;
                if (z3) {
                    Placeable.PlacementScope.placeRelative$default(placementScope3, placeable3, measureScope2.mo53roundToPx0680j_4(paddingNode.start), measureScope2.mo53roundToPx0680j_4(paddingNode.top));
                } else {
                    Placeable.PlacementScope.place$default(placementScope3, placeable3, measureScope2.mo53roundToPx0680j_4(paddingNode.start), measureScope2.mo53roundToPx0680j_4(paddingNode.top));
                }
                return Unit.INSTANCE;
            case OffsetKt.Start /* 9 */:
                PaddingValuesModifier paddingValuesModifier = (PaddingValuesModifier) this.$state;
                PaddingValues paddingValues = paddingValuesModifier.paddingValues;
                MeasureScope measureScope3 = (MeasureScope) this.$remainingVelocity;
                Placeable.PlacementScope.place$default((Placeable.PlacementScope) obj, (Placeable) this.$lastValue, measureScope3.mo53roundToPx0680j_4(paddingValues.mo83calculateLeftPaddingu2uoSUM(measureScope3.getLayoutDirection())), measureScope3.mo53roundToPx0680j_4(paddingValuesModifier.paddingValues.mo85calculateTopPaddingD9Ej5fM()));
                return Unit.INSTANCE;
            case OffsetKt.Left /* 10 */:
                TextFieldValue textFieldValue = (TextFieldValue) obj;
                ((MutableState) this.$remainingVelocity).setValue(textFieldValue);
                MutableState mutableState = (MutableState) this.$state;
                boolean areEqual = Intrinsics.areEqual((String) mutableState.getValue(), textFieldValue.annotatedString.text);
                AnnotatedString annotatedString = textFieldValue.annotatedString;
                mutableState.setValue(annotatedString.text);
                if (!areEqual) {
                    ((Function1) this.$lastValue).invoke(annotatedString.text);
                }
                return Unit.INSTANCE;
            case 11:
                DrawScope drawScope = (DrawScope) obj;
                LegacyTextFieldState legacyTextFieldState = (LegacyTextFieldState) this.$lastValue;
                TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
                if (layoutResult != null) {
                    Canvas canvas = drawScope.getDrawContext().getCanvas();
                    long j2 = ((TextRange) legacyTextFieldState.selectionPreviewHighlightRange$delegate.getValue()).packedValue;
                    long j3 = ((TextRange) legacyTextFieldState.deletionPreviewHighlightRange$delegate.getValue()).packedValue;
                    long j4 = legacyTextFieldState.selectionBackgroundColor;
                    boolean m521getCollapsedimpl = TextRange.m521getCollapsedimpl(j2);
                    FabPlacement fabPlacement = (FabPlacement) this.$state;
                    TextLayoutResult textLayoutResult = layoutResult.value;
                    TextLayoutInput textLayoutInput = textLayoutResult.layoutInput;
                    Dispatcher dispatcher = legacyTextFieldState.highlightPaint;
                    if (!m521getCollapsedimpl) {
                        dispatcher.m751setColor8_81llA(j4);
                        int m524getMinimpl = TextRange.m524getMinimpl(j2);
                        fabPlacement.originalToTransformed(m524getMinimpl);
                        int m523getMaximpl = TextRange.m523getMaximpl(j2);
                        fabPlacement.originalToTransformed(m523getMaximpl);
                        if (m524getMinimpl != m523getMaximpl) {
                            canvas.drawPath(textLayoutResult.getPathForRange(m524getMinimpl, m523getMaximpl), dispatcher);
                        }
                    } else if (TextRange.m521getCollapsedimpl(j3)) {
                        long j5 = ((TextFieldValue) this.$remainingVelocity).selection;
                        if (!TextRange.m521getCollapsedimpl(j5)) {
                            dispatcher.m751setColor8_81llA(j4);
                            int m524getMinimpl2 = TextRange.m524getMinimpl(j5);
                            fabPlacement.originalToTransformed(m524getMinimpl2);
                            int m523getMaximpl2 = TextRange.m523getMaximpl(j5);
                            fabPlacement.originalToTransformed(m523getMaximpl2);
                            if (m524getMinimpl2 != m523getMaximpl2) {
                                canvas.drawPath(textLayoutResult.getPathForRange(m524getMinimpl2, m523getMaximpl2), dispatcher);
                            }
                        }
                    } else {
                        long m532getColor0d7_KjU = textLayoutInput.style.m532getColor0d7_KjU();
                        Color color = new Color(m532getColor0d7_KjU);
                        if (m532getColor0d7_KjU == 16) {
                            color = null;
                        }
                        long j6 = color != null ? color.value : Color.Black;
                        dispatcher.m751setColor8_81llA(Scale$$ExternalSyntheticOutline0.m(0.2f, j6, j6));
                        int m524getMinimpl3 = TextRange.m524getMinimpl(j3);
                        fabPlacement.originalToTransformed(m524getMinimpl3);
                        int m523getMaximpl3 = TextRange.m523getMaximpl(j3);
                        fabPlacement.originalToTransformed(m523getMaximpl3);
                        if (m524getMinimpl3 != m523getMaximpl3) {
                            canvas.drawPath(textLayoutResult.getPathForRange(m524getMinimpl3, m523getMaximpl3), dispatcher);
                        }
                    }
                    boolean z4 = textLayoutResult.getHasVisualOverflow() && !WindowCompat.m608equalsimpl0$1(textLayoutInput.overflow, 3);
                    if (z4) {
                        long j7 = textLayoutResult.size;
                        Rect m585Recttz77jQw = IntSizeKt.m585Recttz77jQw(0L, FragmentManager$FragmentIntentSenderContract.Size((int) (j7 >> 32), (int) (j7 & 4294967295L)));
                        canvas.save();
                        Canvas.m311clipRectmtrdDE$default(canvas, m585Recttz77jQw);
                    }
                    SpanStyle spanStyle = textLayoutInput.style.spanStyle;
                    TextDecoration textDecoration = spanStyle.textDecoration;
                    TextForegroundStyle textForegroundStyle = spanStyle.textForegroundStyle;
                    if (textDecoration == null) {
                        textDecoration = TextDecoration.None;
                    }
                    TextDecoration textDecoration2 = textDecoration;
                    Shadow shadow = spanStyle.shadow;
                    if (shadow == null) {
                        shadow = Shadow.None;
                    }
                    Shadow shadow2 = shadow;
                    DrawStyle drawStyle = spanStyle.drawStyle;
                    if (drawStyle == null) {
                        drawStyle = Fill.INSTANCE;
                    }
                    DrawStyle drawStyle2 = drawStyle;
                    try {
                        Brush brush = textForegroundStyle.getBrush();
                        TextForegroundStyle.Unspecified unspecified = TextForegroundStyle.Unspecified.INSTANCE;
                        MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
                        if (brush != null) {
                            multiParagraph.m514painthn5TExg(canvas, brush, textForegroundStyle != unspecified ? textForegroundStyle.getAlpha() : 1.0f, shadow2, textDecoration2, drawStyle2, 3);
                        } else {
                            multiParagraph.m513paintLG529CI(canvas, textForegroundStyle != unspecified ? textForegroundStyle.mo552getColor0d7_KjU() : Color.Black, shadow2, textDecoration2, drawStyle2, 3);
                        }
                        if (z4) {
                            canvas.restore();
                        }
                    } catch (Throwable th) {
                        if (z4) {
                            canvas.restore();
                        }
                        throw th;
                    }
                }
                return Unit.INSTANCE;
            case 12:
                TextInputSession textInputSession = (TextInputSession) ((Ref$ObjectRef) this.$state).element;
                TextFieldValue apply = ((LoaderManagerImpl) this.$lastValue).apply((List) obj);
                if (textInputSession != null) {
                    textInputSession.updateState(null, apply);
                }
                ((LegacyTextFieldState$onValueChange$1) this.$remainingVelocity).invoke(apply);
                return Unit.INSTANCE;
            case 13:
                SelectableInfo selectableInfo = (SelectableInfo) obj;
                int length = selectableInfo.textLayoutResult.layoutInput.text.text.length();
                MutableLongObjectMap mutableLongObjectMap = (MutableLongObjectMap) this.$remainingVelocity;
                ((MultiSelectionLayout) this.$lastValue).getClass();
                MultiSelectionLayout.createAndPutSubSelection(mutableLongObjectMap, (Selection) this.$state, selectableInfo, 0, length);
                return Unit.INSTANCE;
            case 14:
                float floatValue4 = ((Number) obj).floatValue();
                SheetState sheetState = (SheetState) this.$remainingVelocity;
                JobKt.launch$default((ContextScope) this.$lastValue, null, null, new ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1(sheetState, floatValue4, null), 3).invokeOnCompletion(new ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$2(sheetState, (Function0) this.$state, 0));
                return Unit.INSTANCE;
            case OffsetKt.Horizontal /* 15 */:
                return new SwipeToDismissBoxState((SwipeToDismissBoxValue) obj, (Density) this.$lastValue, (Function1) this.$remainingVelocity, (Function1) this.$state);
            case 16:
                Placeable.PlacementScope placementScope4 = (Placeable.PlacementScope) obj;
                boolean isLookingAhead = ((MeasureScope) this.$lastValue).isLookingAhead();
                DraggableAnchorsNode draggableAnchorsNode = (DraggableAnchorsNode) this.$remainingVelocity;
                float positionOf = isLookingAhead ? draggableAnchorsNode.state.getAnchors().positionOf(draggableAnchorsNode.state.targetValue$delegate.getValue()) : draggableAnchorsNode.state.requireOffset();
                Orientation orientation = draggableAnchorsNode.orientation;
                float f3 = orientation == Orientation.Horizontal ? positionOf : 0.0f;
                if (orientation != Orientation.Vertical) {
                    positionOf = 0.0f;
                }
                Placeable.PlacementScope.place$default(placementScope4, (Placeable) this.$state, MathKt.roundToInt(f3), MathKt.roundToInt(positionOf));
                return Unit.INSTANCE;
            case 17:
                SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) this.$lastValue;
                LinkedHashMap linkedHashMap = saveableStateHolderImpl.registryHolders;
                Object obj2 = this.$remainingVelocity;
                if (linkedHashMap.containsKey(obj2)) {
                    throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
                }
                saveableStateHolderImpl.savedStates.remove(obj2);
                LinkedHashMap linkedHashMap2 = saveableStateHolderImpl.registryHolders;
                SaveableStateHolderImpl.RegistryHolder registryHolder = (SaveableStateHolderImpl.RegistryHolder) this.$state;
                linkedHashMap2.put(obj2, registryHolder);
                return new DriveAuthHostKt$DriveAuthHost$lambda$6$lambda$5$$inlined$onDispose$1(registryHolder, saveableStateHolderImpl, obj2, 2);
            case 18:
                TraversableNode traversableNode = (TraversableNode) obj;
                DragAndDropNode dragAndDropNode = (DragAndDropNode) traversableNode;
                if (((DragAndDropModifierOnDragListener) ((AndroidComposeView) Snake.requireOwner((DragAndDropNode) this.$remainingVelocity)).getDragAndDropManager()).interestedNodes.contains(dragAndDropNode)) {
                    DragEvent dragEvent = (DragEvent) ((ViewModelProvider) this.$state).impl;
                    if (DensityKt.m571access$containsUv8p0NA(dragAndDropNode, TsUtil.Offset(dragEvent.getX(), dragEvent.getY()))) {
                        ((Ref$ObjectRef) this.$lastValue).element = traversableNode;
                        return TraversableNode$Companion$TraverseDescendantsAction.CancelTraversal;
                    }
                }
                return TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
            case 19:
                FocusTargetNode focusTargetNode = (FocusTargetNode) obj;
                if (Intrinsics.areEqual(focusTargetNode, (FocusTargetNode) this.$lastValue)) {
                    booleanValue = false;
                } else {
                    if (Intrinsics.areEqual(focusTargetNode, ((FocusOwnerImpl) this.$remainingVelocity).rootFocusNode)) {
                        throw new IllegalStateException("Focus search landed at the root.");
                    }
                    booleanValue = ((Boolean) ((Lambda) this.$state).invoke(focusTargetNode)).booleanValue();
                }
                return Boolean.valueOf(booleanValue);
            default:
                ComponentActivity$$ExternalSyntheticLambda5 componentActivity$$ExternalSyntheticLambda5 = new ComponentActivity$$ExternalSyntheticLambda5((Lifecycle.Event) this.$remainingVelocity, 1, (MutableState) this.$state);
                LifecycleOwner lifecycleOwner2 = (LifecycleOwner) this.$lastValue;
                lifecycleOwner2.getLifecycle().addObserver(componentActivity$$ExternalSyntheticLambda5);
                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(lifecycleOwner2, 10, componentActivity$$ExternalSyntheticLambda5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AppBarKt$settleAppBar$2(Object obj, Object obj2, Object obj3, int i) {
        super(1);
        this.$r8$classId = i;
        this.$lastValue = obj;
        this.$remainingVelocity = obj2;
        this.$state = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBarKt$settleAppBar$2(Ref$FloatRef ref$FloatRef, TopAppBarState topAppBarState, Ref$FloatRef ref$FloatRef2) {
        super(1);
        this.$r8$classId = 0;
        this.$lastValue = ref$FloatRef;
        this.$state = topAppBarState;
        this.$remainingVelocity = ref$FloatRef2;
    }
}
