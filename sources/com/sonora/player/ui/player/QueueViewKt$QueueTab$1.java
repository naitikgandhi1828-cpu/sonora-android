package com.sonora.player.ui.player;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda11;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda14;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class QueueViewKt$QueueTab$1 implements Function3 {
    public final /* synthetic */ MutableState $editing$delegate;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ QueueViewKt$QueueTab$1(MutableState mutableState, int i) {
        this.$r8$classId = i;
        this.$editing$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                RowScope ThemedScaffold = (RowScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    MutableState mutableState = this.$editing$delegate;
                    String str = ((Boolean) mutableState.getValue()).booleanValue() ? "Done" : "Edit";
                    composerImpl.startReplaceGroup(1784664516);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new TrackInfoViewKt$$ExternalSyntheticLambda2(mutableState, 5);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    DurationKt.m738ToolbarTextButtonV9fs2A(str, (Function0) rememberedValue, null, false, false, 0L, composerImpl, 48, 60);
                }
                break;
            case 1:
                RowScope ThemedScaffold2 = (RowScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold2, "$this$ThemedScaffold");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    MutableState mutableState2 = this.$editing$delegate;
                    String str2 = ((Boolean) mutableState2.getValue()).booleanValue() ? "list.bullet" : "square.grid.2x2";
                    composerImpl2.startReplaceGroup(639849666);
                    boolean changed = composerImpl2.changed(mutableState2);
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (changed || rememberedValue2 == Composer$Companion.Empty) {
                        rememberedValue2 = new ListsKt$$ExternalSyntheticLambda14(mutableState2, 5);
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl2.end(false);
                    DurationKt.m737ToolbarButtonzkFDczg(str2, (Function0) rememberedValue2, null, 0L, false, 0.0f, null, composerImpl2, 0, 124);
                }
                break;
            case 2:
                ColumnScopeInstance ThemedScaffold3 = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold3, "$this$ThemedScaffold");
                if ((intValue3 & 17) == 16 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    MutableState mutableState3 = this.$editing$delegate;
                    String str3 = (String) mutableState3.getValue();
                    composerImpl3.startReplaceGroup(639852792);
                    boolean changed2 = composerImpl3.changed(mutableState3);
                    Object rememberedValue3 = composerImpl3.rememberedValue();
                    if (changed2 || rememberedValue3 == Composer$Companion.Empty) {
                        rememberedValue3 = new DialogsKt$$ExternalSyntheticLambda11(mutableState3, 1);
                        composerImpl3.updateRememberedValue(rememberedValue3);
                    }
                    composerImpl3.end(false);
                    DurationKt.ThemedSearchField(str3, (Function1) rememberedValue3, OffsetKt.m91paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 16, 6), "Search albums", false, null, composerImpl3, 3456);
                }
                break;
            case 3:
                ColumnScopeInstance ThemedScaffold4 = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                int intValue4 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold4, "$this$ThemedScaffold");
                if ((intValue4 & 17) == 16 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    MutableState mutableState4 = this.$editing$delegate;
                    String str4 = (String) mutableState4.getValue();
                    composerImpl4.startReplaceGroup(-1852952100);
                    boolean changed3 = composerImpl4.changed(mutableState4);
                    Object rememberedValue4 = composerImpl4.rememberedValue();
                    if (changed3 || rememberedValue4 == Composer$Companion.Empty) {
                        rememberedValue4 = new DialogsKt$$ExternalSyntheticLambda11(mutableState4, 2);
                        composerImpl4.updateRememberedValue(rememberedValue4);
                    }
                    composerImpl4.end(false);
                    DurationKt.ThemedSearchField(str4, (Function1) rememberedValue4, OffsetKt.m91paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 16, 6), "Search artists", false, null, composerImpl4, 3456);
                }
                break;
            case 4:
                RowScope ThemedScaffold5 = (RowScope) obj;
                ComposerImpl composerImpl5 = (ComposerImpl) obj2;
                int intValue5 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold5, "$this$ThemedScaffold");
                if ((intValue5 & 17) == 16 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    composerImpl5.startReplaceGroup(-1956027051);
                    Object rememberedValue5 = composerImpl5.rememberedValue();
                    if (rememberedValue5 == Composer$Companion.Empty) {
                        rememberedValue5 = new ListsKt$$ExternalSyntheticLambda14(this.$editing$delegate, 6);
                        composerImpl5.updateRememberedValue(rememberedValue5);
                    }
                    composerImpl5.end(false);
                    DurationKt.m737ToolbarButtonzkFDczg("plus", (Function0) rememberedValue5, null, 0L, false, 0.0f, null, composerImpl5, 54, 124);
                }
                break;
            default:
                ColumnScopeInstance SelectableScaffold = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl6 = (ComposerImpl) obj2;
                int intValue6 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(SelectableScaffold, "$this$SelectableScaffold");
                if ((intValue6 & 17) == 16 && composerImpl6.getSkipping()) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    MutableState mutableState5 = this.$editing$delegate;
                    String str5 = (String) mutableState5.getValue();
                    composerImpl6.startReplaceGroup(-1268890471);
                    boolean changed4 = composerImpl6.changed(mutableState5);
                    Object rememberedValue6 = composerImpl6.rememberedValue();
                    if (changed4 || rememberedValue6 == Composer$Companion.Empty) {
                        rememberedValue6 = new DialogsKt$$ExternalSyntheticLambda11(mutableState5, 3);
                        composerImpl6.updateRememberedValue(rememberedValue6);
                    }
                    composerImpl6.end(false);
                    DurationKt.ThemedSearchField(str5, (Function1) rememberedValue6, OffsetKt.m91paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 16, 6), "Filter", false, null, composerImpl6, 3456);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
