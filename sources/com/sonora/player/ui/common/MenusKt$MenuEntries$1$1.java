package com.sonora.player.ui.common;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.State;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.online.LookupImages;
import com.sonora.player.tags.online.LookupSource;
import com.sonora.player.tags.online.TagLookupError;
import com.sonora.player.ui.browse.SongSelectionKt;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.nav.NavigatorKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.tags.AutoTagModel;
import com.sonora.player.ui.tags.CoverPickerModel;
import java.util.Map;
import kotlin.UIntArray;
import kotlin.Unit;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import sh.calvin.reorderable.ScrollerKt$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final class MenusKt$MenuEntries$1$1 implements Function2 {
    public final /* synthetic */ Object $entry;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MenusKt$MenuEntries$1$1(int i, Object obj) {
        this.$r8$classId = i;
        this.$entry = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String concat;
        Object obj3 = Composer$Companion.Empty;
        Unit unit = Unit.INSTANCE;
        Object obj4 = this.$entry;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl.getSkipping()) {
                    TextKt.m227Text4IGK_g(((MenuItem) obj4).label, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, null, composerImpl, 0, 3120, 120830);
                    break;
                } else {
                    composerImpl.skipToGroupEnd();
                    break;
                }
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl2.getSkipping()) {
                    SongSelectionKt.SelectionCheck(0, composerImpl2, ((Boolean) ((State) obj4).getValue()).booleanValue());
                    break;
                } else {
                    composerImpl2.skipToGroupEnd();
                    break;
                }
            case 2:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl3.getSkipping()) {
                    TextKt.m227Text4IGK_g(((MenuSubmenu) obj4).label, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, composerImpl3, 0, 3120, 120830);
                    break;
                } else {
                    composerImpl3.skipToGroupEnd();
                    break;
                }
                break;
            case 3:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl4.getSkipping()) {
                    composerImpl4.startReplaceGroup(1552798008);
                    Navigator navigator = (Navigator) obj4;
                    boolean changedInstance = composerImpl4.changedInstance(navigator);
                    Object rememberedValue = composerImpl4.rememberedValue();
                    if (changedInstance || rememberedValue == obj3) {
                        rememberedValue = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 8);
                        composerImpl4.updateRememberedValue(rememberedValue);
                    }
                    composerImpl4.end(false);
                    ListsKt.m691NavigationRowCcamzx0("My Drive", null, null, "folder.fill", null, 0L, false, null, (Function0) rememberedValue, composerImpl4, 3078, 246);
                    composerImpl4.startReplaceGroup(1552803709);
                    boolean changedInstance2 = composerImpl4.changedInstance(navigator);
                    Object rememberedValue2 = composerImpl4.rememberedValue();
                    if (changedInstance2 || rememberedValue2 == obj3) {
                        rememberedValue2 = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 9);
                        composerImpl4.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl4.end(false);
                    ListsKt.m691NavigationRowCcamzx0("Shared with me", null, null, "person.2.fill", null, 0L, false, null, (Function0) rememberedValue2, composerImpl4, 3078, 246);
                    break;
                } else {
                    composerImpl4.skipToGroupEnd();
                    break;
                }
                break;
            case 4:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl5.getSkipping()) {
                    ((Function2) obj4).invoke(composerImpl5, 0);
                    break;
                } else {
                    composerImpl5.skipToGroupEnd();
                    break;
                }
                break;
            case OffsetKt.Right /* 5 */:
                ComposerImpl composerImpl6 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl6.getSkipping()) {
                    Function0 function0 = (Function0) composerImpl6.consume(SonoraThemeKt.LocalDismiss);
                    composerImpl6.startReplaceGroup(-852901718);
                    AutoTagModel autoTagModel = (AutoTagModel) obj4;
                    boolean changedInstance3 = composerImpl6.changedInstance(autoTagModel) | composerImpl6.changed(function0);
                    Object rememberedValue3 = composerImpl6.rememberedValue();
                    if (changedInstance3 || rememberedValue3 == obj3) {
                        rememberedValue3 = new ScrollerKt$$ExternalSyntheticLambda0(autoTagModel, 4, function0);
                        composerImpl6.updateRememberedValue(rememberedValue3);
                    }
                    composerImpl6.end(false);
                    DurationKt.m738ToolbarTextButtonV9fs2A("Cancel", (Function0) rememberedValue3, null, false, false, 0L, composerImpl6, 6, 60);
                    break;
                } else {
                    composerImpl6.skipToGroupEnd();
                    break;
                }
            case OffsetKt.End /* 6 */:
                ComposerImpl composerImpl7 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl7.getSkipping()) {
                    LookupSource lookupSource = (LookupSource) obj4;
                    if (lookupSource == null) {
                        int i = TagLookupError.$r8$clinit;
                        concat = LookupImages.getNoResults().kind.errorDescription;
                    } else {
                        concat = lookupSource.getDisplayName().concat(" found nothing. Try All.");
                    }
                    DurationKt.StatusText(concat, composerImpl7, 0);
                    break;
                } else {
                    composerImpl7.skipToGroupEnd();
                    break;
                }
                break;
            case 7:
                ComposerImpl composerImpl8 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl8.getSkipping()) {
                    EnumEntriesList enumEntriesList = LookupSource.$ENTRIES;
                    enumEntriesList.getClass();
                    UIntArray.Iterator iterator = new UIntArray.Iterator(4, enumEntriesList);
                    while (iterator.hasNext()) {
                        LookupSource lookupSource2 = (LookupSource) iterator.next();
                        composerImpl8.startReplaceGroup(-631826202);
                        String str = (String) ((Map) obj4).get(lookupSource2);
                        if (str == null) {
                            composerImpl8.end(false);
                        } else {
                            DurationKt.WarningRow(13, 48, composerImpl8, ErrorCode$EnumUnboxingLocalUtility.m(lookupSource2.getDisplayName(), ": ", str));
                            composerImpl8.end(false);
                        }
                    }
                    break;
                } else {
                    composerImpl8.skipToGroupEnd();
                    break;
                }
            default:
                ComposerImpl composerImpl9 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl9.getSkipping()) {
                    Function0 function02 = (Function0) composerImpl9.consume(SonoraThemeKt.LocalDismiss);
                    composerImpl9.startReplaceGroup(1987609540);
                    CoverPickerModel coverPickerModel = (CoverPickerModel) obj4;
                    boolean changedInstance4 = composerImpl9.changedInstance(coverPickerModel) | composerImpl9.changed(function02);
                    Object rememberedValue4 = composerImpl9.rememberedValue();
                    if (changedInstance4 || rememberedValue4 == obj3) {
                        rememberedValue4 = new ScrollerKt$$ExternalSyntheticLambda0(coverPickerModel, 5, function02);
                        composerImpl9.updateRememberedValue(rememberedValue4);
                    }
                    composerImpl9.end(false);
                    DurationKt.m738ToolbarTextButtonV9fs2A("Cancel", (Function0) rememberedValue4, null, false, false, 0L, composerImpl9, 6, 60);
                    break;
                } else {
                    composerImpl9.skipToGroupEnd();
                    break;
                }
        }
        return unit;
    }
}
