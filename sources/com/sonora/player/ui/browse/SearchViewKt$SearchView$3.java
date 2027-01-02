package com.sonora.player.ui.browse;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda11;
import com.sonora.player.ui.tags.TagsUiSupportKt$$ExternalSyntheticLambda0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlinx.serialization.json.JsonObject$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final class SearchViewKt$SearchView$3 implements Function3 {
    public final /* synthetic */ MutableState $query$delegate;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MutableState $scope$delegate;

    public /* synthetic */ SearchViewKt$SearchView$3(MutableState mutableState, MutableState mutableState2, int i) {
        this.$r8$classId = i;
        this.$query$delegate = mutableState;
        this.$scope$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ColumnScopeInstance SelectableScaffold = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(SelectableScaffold, "$this$SelectableScaffold");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    MutableState mutableState = this.$query$delegate;
                    String str = (String) mutableState.getValue();
                    composerImpl.startReplaceGroup(1206540956);
                    boolean changed = composerImpl.changed(mutableState);
                    Object rememberedValue = composerImpl.rememberedValue();
                    Object obj4 = Composer$Companion.Empty;
                    if (changed || rememberedValue == obj4) {
                        rememberedValue = new DialogsKt$$ExternalSyntheticLambda11(mutableState, 7);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    float f = 16;
                    DurationKt.ThemedSearchField(str, (Function1) rememberedValue, OffsetKt.m91paddingVpY3zN4(companion, f, 6), "Songs, albums, artists", false, null, composerImpl, 3456);
                    if (((String) mutableState.getValue()).length() > 0) {
                        EnumEntriesList enumEntriesList = SearchScope.$ENTRIES;
                        MutableState mutableState2 = this.$scope$delegate;
                        SearchScope searchScope = (SearchScope) mutableState2.getValue();
                        composerImpl.startReplaceGroup(1206548444);
                        boolean changed2 = composerImpl.changed(mutableState2);
                        Object rememberedValue2 = composerImpl.rememberedValue();
                        if (changed2 || rememberedValue2 == obj4) {
                            rememberedValue2 = new DialogsKt$$ExternalSyntheticLambda11(mutableState2, 8);
                            composerImpl.updateRememberedValue(rememberedValue2);
                        }
                        Function1 function1 = (Function1) rememberedValue2;
                        composerImpl.end(false);
                        Modifier m93paddingqDBjuR0 = OffsetKt.m93paddingqDBjuR0(companion, f, 2, f, 8);
                        composerImpl.startReplaceGroup(1206552317);
                        Object rememberedValue3 = composerImpl.rememberedValue();
                        if (rememberedValue3 == obj4) {
                            rememberedValue3 = new ID3TagWriter$$ExternalSyntheticLambda3(22);
                            composerImpl.updateRememberedValue(rememberedValue3);
                        }
                        composerImpl.end(false);
                        DurationKt.SegmentedPicker(enumEntriesList, searchScope, function1, m93paddingqDBjuR0, false, (Function1) rememberedValue3, composerImpl, 196608, 16);
                    }
                }
                break;
            default:
                ColumnScopeInstance ThemedScaffold = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.FALSE, Boolean.TRUE});
                    MutableState mutableState3 = this.$query$delegate;
                    Boolean bool = (Boolean) mutableState3.getValue();
                    bool.booleanValue();
                    composerImpl2.startReplaceGroup(-529979963);
                    Object rememberedValue4 = composerImpl2.rememberedValue();
                    NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                    if (rememberedValue4 == neverEqualPolicy) {
                        rememberedValue4 = new TagsUiSupportKt$$ExternalSyntheticLambda0(this.$scope$delegate, mutableState3, 1);
                        composerImpl2.updateRememberedValue(rememberedValue4);
                    }
                    Function1 function12 = (Function1) rememberedValue4;
                    composerImpl2.end(false);
                    Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 18, 8);
                    composerImpl2.startReplaceGroup(-529972766);
                    Object rememberedValue5 = composerImpl2.rememberedValue();
                    if (rememberedValue5 == neverEqualPolicy) {
                        rememberedValue5 = new JsonObject$$ExternalSyntheticLambda0(8);
                        composerImpl2.updateRememberedValue(rememberedValue5);
                    }
                    composerImpl2.end(false);
                    DurationKt.SegmentedPicker(listOf, bool, function12, m91paddingVpY3zN4, false, (Function1) rememberedValue5, composerImpl2, 200070, 16);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
