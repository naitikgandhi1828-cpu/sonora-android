package sh.calvin.reorderable;

import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.unit.Dp;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.ui.browse.SelectionDialogs;
import com.sonora.player.ui.browse.SongSelection;
import com.sonora.player.ui.browse.SongSelectionKt;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda14;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.drive.DriveBrowserState;
import com.sonora.player.ui.nav.NavigatorKt$NavigatorHost$2$2$2$1;
import com.sonora.player.ui.player.TrackInfoViewKt$$ExternalSyntheticLambda1;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class DraggableKt$draggable$3 implements Function3 {
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ Object $interactionSource;
    public final /* synthetic */ Object $key1;
    public final /* synthetic */ Object $onDrag;
    public final /* synthetic */ Object $onDragStarted;
    public final /* synthetic */ Object $onDragStopped;
    public final /* synthetic */ int $r8$classId;

    public DraggableKt$draggable$3(ReorderableLazyListState reorderableLazyListState, MutableInteractionSourceImpl mutableInteractionSourceImpl, Function0 function0, boolean z, Function1 function1, Function2 function2) {
        this.$r8$classId = 0;
        this.$key1 = reorderableLazyListState;
        this.$interactionSource = mutableInteractionSourceImpl;
        this.$onDragStopped = function0;
        this.$enabled = z;
        this.$onDragStarted = function1;
        this.$onDrag = function2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        Unit unit = Unit.INSTANCE;
        Object obj5 = this.$onDrag;
        Object obj6 = Composer$Companion.Empty;
        Object obj7 = this.$onDragStarted;
        Object obj8 = this.$onDragStopped;
        Object obj9 = this.$key1;
        boolean z = this.$enabled;
        Object obj10 = this.$interactionSource;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Modifier composed = (Modifier) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                composerImpl.startReplaceGroup(251188795);
                Object rememberedValue = composerImpl.rememberedValue();
                if (rememberedValue == obj6) {
                    rememberedValue = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
                }
                ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).coroutineScope;
                composerImpl.startReplaceGroup(-98755228);
                Object rememberedValue2 = composerImpl.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
                if (rememberedValue2 == obj6) {
                    rememberedValue2 = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                MutableState mutableState = (MutableState) rememberedValue2;
                Object m = ErrorCode$EnumUnboxingLocalUtility.m(-98752659, composerImpl, false);
                if (m == obj6) {
                    m = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                    composerImpl.updateRememberedValue(m);
                }
                MutableState mutableState2 = (MutableState) m;
                composerImpl.end(false);
                composerImpl.startReplaceGroup(-98750263);
                Object obj11 = (MutableInteractionSourceImpl) obj10;
                Function0 function0 = (Function0) obj8;
                boolean changedInstance = composerImpl.changedInstance(contextScope) | composerImpl.changed(obj11) | composerImpl.changed(function0);
                Object rememberedValue3 = composerImpl.rememberedValue();
                if (changedInstance || rememberedValue3 == obj6) {
                    obj4 = obj11;
                    Object trackInfoViewKt$$ExternalSyntheticLambda1 = new TrackInfoViewKt$$ExternalSyntheticLambda1(function0, mutableState2, mutableState, contextScope, (MutableInteractionSourceImpl) obj10, 4);
                    composerImpl.updateRememberedValue(trackInfoViewKt$$ExternalSyntheticLambda1);
                    rememberedValue3 = trackInfoViewKt$$ExternalSyntheticLambda1;
                } else {
                    obj4 = obj11;
                }
                composerImpl.end(false);
                ReorderableLazyListState reorderableLazyListState = (ReorderableLazyListState) obj9;
                AnchoredGroupPath.DisposableEffect(reorderableLazyListState, (Function1) rememberedValue3, composerImpl);
                Boolean valueOf = Boolean.valueOf(z);
                composerImpl.startReplaceGroup(-98735032);
                Function1 function1 = (Function1) obj7;
                Function2 function2 = (Function2) obj5;
                boolean changed = composerImpl.changed(function2) | composerImpl.changed(z) | composerImpl.changedInstance(contextScope) | composerImpl.changed(obj4) | composerImpl.changed(function1) | composerImpl.changed(function0);
                Object rememberedValue4 = composerImpl.rememberedValue();
                if (changed || rememberedValue4 == obj6) {
                    rememberedValue4 = new DraggableKt$draggable$3$2$1(this.$enabled, function2, function1, mutableState2, contextScope, (MutableInteractionSourceImpl) obj10, mutableState, function0, null);
                    composerImpl.updateRememberedValue(rememberedValue4);
                }
                composerImpl.end(false);
                PointerEvent pointerEvent = SuspendingPointerInputFilterKt.EmptyPointerEvent;
                Modifier then = composed.then(new SuspendPointerInputElement(reorderableLazyListState, valueOf, (Function2) rememberedValue4, 4));
                composerImpl.end(false);
                break;
            case 1:
                BoxScope ThemedScaffold = (BoxScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                if ((intValue & 6) == 0) {
                    intValue |= composerImpl2.changed(ThemedScaffold) ? 4 : 2;
                }
                if ((intValue & 19) != 18 || !composerImpl2.getSkipping()) {
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = SonoraThemeKt.LocalMiniPlayerClearance;
                    float f = ((Dp) composerImpl2.consume(dynamicProvidableCompositionLocal)).value;
                    AnchoredGroupPath.CompositionLocalProvider(dynamicProvidableCompositionLocal.defaultProvidedValue$runtime_release(new Dp((z ? SongSelectionKt.SelectionBarHeight : 0) + f)), ThreadMap_jvmKt.rememberComposableLambda(2035504555, new NavigatorKt$NavigatorHost$2$2$2$1.AnonymousClass1((ComposableLambdaImpl) obj5, 1), composerImpl2), composerImpl2, 56);
                    if (z) {
                        composerImpl2.startReplaceGroup(-1491209279);
                        MutableState mutableState3 = (MutableState) obj8;
                        boolean changed2 = composerImpl2.changed(mutableState3);
                        Object rememberedValue5 = composerImpl2.rememberedValue();
                        if (changed2 || rememberedValue5 == obj6) {
                            rememberedValue5 = new ListsKt$$ExternalSyntheticLambda14(mutableState3, 26);
                            composerImpl2.updateRememberedValue(rememberedValue5);
                        }
                        composerImpl2.end(false);
                        SongSelectionKt.SelectionBar((SongSelection) obj9, (SelectionDialogs) obj10, (Function0) rememberedValue5, (String) obj7, OffsetKt.m94paddingqDBjuR0$default(ThemedScaffold.align(Modifier.Companion.$$INSTANCE, Alignment.Companion.BottomCenter), 0.0f, 0.0f, 0.0f, f, 7), composerImpl2, 48);
                        break;
                    }
                } else {
                    composerImpl2.skipToGroupEnd();
                    break;
                }
                break;
            default:
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter((RowScope) obj, "$this$ThemedScaffold");
                if ((intValue2 & 17) != 16 || !composerImpl3.getSkipping()) {
                    if (z) {
                        composerImpl3.startReplaceGroup(-1891695090);
                        GoogleDriveManager googleDriveManager = (GoogleDriveManager) obj9;
                        ContextScope contextScope2 = (ContextScope) obj8;
                        DriveBrowserState driveBrowserState = (DriveBrowserState) obj7;
                        boolean changedInstance2 = composerImpl3.changedInstance(googleDriveManager) | composerImpl3.changedInstance((DriveFolderRef) obj10) | composerImpl3.changedInstance(contextScope2) | composerImpl3.changedInstance(driveBrowserState);
                        Object rememberedValue6 = composerImpl3.rememberedValue();
                        if (changedInstance2 || rememberedValue6 == obj6) {
                            rememberedValue6 = new TrackInfoViewKt$$ExternalSyntheticLambda1(googleDriveManager, (DriveFolderRef) obj10, (MutableState) obj5, contextScope2, driveBrowserState, 2);
                            composerImpl3.updateRememberedValue(rememberedValue6);
                        }
                        composerImpl3.end(false);
                        CloseableKt.m710MenuButtonT042LqI(null, null, 0L, false, (Function1) rememberedValue6, composerImpl3, 0, 15);
                        break;
                    }
                } else {
                    composerImpl3.skipToGroupEnd();
                    break;
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ DraggableKt$draggable$3(boolean z, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$r8$classId = i;
        this.$enabled = z;
        this.$key1 = obj;
        this.$interactionSource = obj2;
        this.$onDragStopped = obj3;
        this.$onDragStarted = obj4;
        this.$onDrag = obj5;
    }
}
