package com.sonora.player.ui.tags;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.online.LookupSource;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.MenuBuilder;
import com.sonora.player.ui.common.MenuSection;
import kotlin.UIntArray;
import kotlin.Unit;
import kotlin.enums.EnumEntriesList;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final /* synthetic */ class AutoTagViewKt$AutoTagView$3$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AutoTagModel f$0;
    public final /* synthetic */ ContextScope f$1;

    public /* synthetic */ AutoTagViewKt$AutoTagView$3$$ExternalSyntheticLambda0(AutoTagModel autoTagModel, ContextScope contextScope, int i) {
        this.$r8$classId = i;
        this.f$0 = autoTagModel;
        this.f$1 = contextScope;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MenuBuilder section = (MenuBuilder) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(section, "$this$section");
                EnumEntriesList enumEntriesList = LookupSource.$ENTRIES;
                enumEntriesList.getClass();
                UIntArray.Iterator iterator = new UIntArray.Iterator(4, enumEntriesList);
                while (iterator.hasNext()) {
                    LookupSource lookupSource = (LookupSource) iterator.next();
                    String displayName = lookupSource.getDisplayName();
                    AutoTagModel autoTagModel = this.f$0;
                    MenuBuilder.toggle$default(section, displayName, autoTagModel.isOn(lookupSource), new DialogsKt$$ExternalSyntheticLambda8((Object) autoTagModel, this.f$1, (Object) lookupSource, 12));
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(section, "$this$MenuButton");
                section.entries.add(new MenuSection("Search these catalogues", CloseableKt.buildMenu(new AutoTagViewKt$AutoTagView$3$$ExternalSyntheticLambda0(this.f$0, this.f$1, 0))));
                break;
        }
        return Unit.INSTANCE;
    }
}
