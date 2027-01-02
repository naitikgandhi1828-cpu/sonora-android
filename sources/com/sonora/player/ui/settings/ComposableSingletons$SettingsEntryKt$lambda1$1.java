package com.sonora.player.ui.settings;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.signin.zaa;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.dsp.DspEntryKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;

/* renamed from: com.sonora.player.ui.settings.ComposableSingletons$SettingsEntryKt$lambda-1$1, reason: invalid class name */
/* loaded from: classes.dex */
public final class ComposableSingletons$SettingsEntryKt$lambda1$1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE = new ComposableSingletons$SettingsEntryKt$lambda1$1(0);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$1 = new ComposableSingletons$SettingsEntryKt$lambda1$1(1);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$2 = new ComposableSingletons$SettingsEntryKt$lambda1$1(2);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$3 = new ComposableSingletons$SettingsEntryKt$lambda1$1(3);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$4 = new ComposableSingletons$SettingsEntryKt$lambda1$1(4);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$5 = new ComposableSingletons$SettingsEntryKt$lambda1$1(5);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$6 = new ComposableSingletons$SettingsEntryKt$lambda1$1(6);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$7 = new ComposableSingletons$SettingsEntryKt$lambda1$1(7);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$8 = new ComposableSingletons$SettingsEntryKt$lambda1$1(8);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$9 = new ComposableSingletons$SettingsEntryKt$lambda1$1(9);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$10 = new ComposableSingletons$SettingsEntryKt$lambda1$1(10);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$11 = new ComposableSingletons$SettingsEntryKt$lambda1$1(11);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$12 = new ComposableSingletons$SettingsEntryKt$lambda1$1(12);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$13 = new ComposableSingletons$SettingsEntryKt$lambda1$1(13);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$14 = new ComposableSingletons$SettingsEntryKt$lambda1$1(14);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$15 = new ComposableSingletons$SettingsEntryKt$lambda1$1(15);
    public static final ComposableSingletons$SettingsEntryKt$lambda1$1 INSTANCE$16 = new ComposableSingletons$SettingsEntryKt$lambda1$1(16);

    public /* synthetic */ ComposableSingletons$SettingsEntryKt$lambda1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ImageLoaders.DriveSection(0, composerImpl);
                }
                break;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Lifecycles.GoogleDriveView(0, composerImpl2);
                }
                break;
            case 2:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    DurationKt.DuplicateSettingsView(0, composerImpl3);
                }
                break;
            case 3:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    DspEntryKt.DSPHomeView(0, composerImpl4);
                }
                break;
            case 4:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    ThemePickerViewKt.ThemePickerView(0, composerImpl5);
                }
                break;
            case OffsetKt.Right /* 5 */:
                ComposerImpl composerImpl6 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    AppIconPickerViewKt.AppIconPickerView(0, composerImpl6);
                }
                break;
            case OffsetKt.End /* 6 */:
                ComposerImpl composerImpl7 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl7.getSkipping()) {
                    composerImpl7.skipToGroupEnd();
                } else {
                    zaa.VisualEffectsView(0, composerImpl7);
                }
                break;
            case 7:
                ComposerImpl composerImpl8 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl8.getSkipping()) {
                    composerImpl8.skipToGroupEnd();
                } else {
                    ImageLoaders.DuplicatesSection(0, composerImpl8);
                }
                break;
            case 8:
                ComposerImpl composerImpl9 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl9.getSkipping()) {
                    composerImpl9.skipToGroupEnd();
                } else {
                    ImageLoaders.BatterySection(0, composerImpl9);
                }
                break;
            case OffsetKt.Start /* 9 */:
                ComposerImpl composerImpl10 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl10.getSkipping()) {
                    composerImpl10.skipToGroupEnd();
                } else {
                    ImageLoaders.SoundSection(0, composerImpl10);
                }
                break;
            case OffsetKt.Left /* 10 */:
                ComposerImpl composerImpl11 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl11.getSkipping()) {
                    composerImpl11.skipToGroupEnd();
                } else {
                    ImageLoaders.PlaybackSection(0, composerImpl11);
                }
                break;
            case 11:
                ComposerImpl composerImpl12 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl12.getSkipping()) {
                    composerImpl12.skipToGroupEnd();
                } else {
                    ImageLoaders.AppearanceSection(0, composerImpl12);
                }
                break;
            case 12:
                ComposerImpl composerImpl13 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl13.getSkipping()) {
                    composerImpl13.skipToGroupEnd();
                } else {
                    ImageLoaders.LibrarySection(0, composerImpl13);
                }
                break;
            case 13:
                ComposerImpl composerImpl14 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl14.getSkipping()) {
                    composerImpl14.skipToGroupEnd();
                } else {
                    ImageLoaders.ArtworkSection(0, composerImpl14);
                }
                break;
            case 14:
                ComposerImpl composerImpl15 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl15.getSkipping()) {
                    composerImpl15.skipToGroupEnd();
                } else {
                    ImageLoaders.AboutSection(0, composerImpl15);
                }
                break;
            case OffsetKt.Horizontal /* 15 */:
                ComposerImpl composerImpl16 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl16.getSkipping()) {
                    composerImpl16.skipToGroupEnd();
                } else {
                    List list = Theme.all;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        if (((Theme) obj3).isDark) {
                            arrayList.add(obj3);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Theme theme = (Theme) it.next();
                        composerImpl16.startMovableGroup(46916832, theme.id);
                        ThemePickerViewKt.ThemeChoiceRow(theme, composerImpl16, 0);
                        composerImpl16.end(false);
                    }
                }
                break;
            default:
                ComposerImpl composerImpl17 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl17.getSkipping()) {
                    composerImpl17.skipToGroupEnd();
                } else {
                    List list2 = Theme.all;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : list2) {
                        if (!((Theme) obj4).isDark) {
                            arrayList2.add(obj4);
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Theme theme2 = (Theme) it2.next();
                        composerImpl17.startMovableGroup(1554473505, theme2.id);
                        ThemePickerViewKt.ThemeChoiceRow(theme2, composerImpl17, 0);
                        composerImpl17.end(false);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
