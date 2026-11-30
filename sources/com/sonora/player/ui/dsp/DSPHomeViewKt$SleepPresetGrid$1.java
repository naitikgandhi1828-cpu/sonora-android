package com.sonora.player.ui.dsp;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.font.FontWeight;
import coil.ImageLoaders;
import coil.util.Bitmaps;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.audio.SleepTimer;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.DriveLibraryStatus;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.tags.ArtworkChange;
import com.sonora.player.ui.common.ButtonRole;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.player.TrackInfoViewKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.tags.AutoTagModel;
import com.sonora.player.ui.tags.AutoTagViewKt$AutoTagView$4$1$1$2$$ExternalSyntheticLambda1;
import com.sonora.player.ui.tags.LookupPhase;
import com.sonora.player.ui.tags.TagEditorModel;
import com.sonora.player.ui.tags.TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class DSPHomeViewKt$SleepPresetGrid$1 implements Function2 {
    public final /* synthetic */ Object $dismiss;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $settings;
    public final /* synthetic */ Object $theme;

    /* renamed from: com.sonora.player.ui.dsp.DSPHomeViewKt$SleepPresetGrid$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements Function3 {
        public final /* synthetic */ double $minutes;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Theme $theme;

        public /* synthetic */ AnonymousClass2(double d, Theme theme, int i) {
            this.$r8$classId = i;
            this.$minutes = d;
            this.$theme = theme;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit unit = Unit.INSTANCE;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Theme theme = this.$theme;
            double d = this.$minutes;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    BoxScope PlainButton = (BoxScope) obj;
                    ComposerImpl composerImpl = (ComposerImpl) obj2;
                    int intValue = ((Number) obj3).intValue();
                    Intrinsics.checkNotNullParameter(PlainButton, "$this$PlainButton");
                    if ((intValue & 17) != 16 || !composerImpl.getSkipping()) {
                        Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(companion, 0.0f, 14, 1);
                        BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                        Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(2), horizontal, composerImpl, 54);
                        int i = composerImpl.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m92paddingVpY3zN4$default);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                        composerImpl.startReusableNode();
                        if (composerImpl.inserting) {
                            composerImpl.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i))) {
                            Scale$$ExternalSyntheticOutline0.m(i, composerImpl, i, composeUiNode$Companion$SetModifier$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                        TextKt.m227Text4IGK_g(String.valueOf((int) d), null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(20, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 0, 3072, 57338);
                        TextKt.m227Text4IGK_g("min", null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(10, null, false, composerImpl, 6), composerImpl, 6, 3072, 57338);
                        composerImpl.end(true);
                        break;
                    } else {
                        composerImpl.skipToGroupEnd();
                        break;
                    }
                    break;
                default:
                    BoxScope PlainButton2 = (BoxScope) obj;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                    int intValue2 = ((Number) obj3).intValue();
                    Intrinsics.checkNotNullParameter(PlainButton2, "$this$PlainButton");
                    if ((intValue2 & 17) != 16 || !composerImpl2.getSkipping()) {
                        TextKt.m227Text4IGK_g(Scale$$ExternalSyntheticOutline0.m((int) d, "+", "m"), OffsetKt.m92paddingVpY3zN4$default(companion, 0.0f, 11, 1), theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(14, FontWeight.SemiBold, false, composerImpl2, 4), composerImpl2, 48, 3072, 57336);
                        break;
                    } else {
                        composerImpl2.skipToGroupEnd();
                        break;
                    }
            }
            return unit;
        }
    }

    public /* synthetic */ DSPHomeViewKt$SleepPresetGrid$1(Object obj, Object obj2, Object obj3, int i) {
        this.$r8$classId = i;
        this.$theme = obj;
        this.$settings = obj2;
        this.$dismiss = obj3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        String str2;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Iterator it = SleepTimer.presets.iterator();
                    while (it.hasNext()) {
                        final double doubleValue = ((Number) it.next()).doubleValue();
                        RoundedCornerShape m129RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(12);
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        Theme theme = (Theme) this.$theme;
                        Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(companion, theme.surfaceElevated, m129RoundedCornerShape0680j_4);
                        composerImpl.startReplaceGroup(-11878373);
                        boolean changed = composerImpl.changed(doubleValue);
                        final AppSettings appSettings = (AppSettings) this.$settings;
                        boolean changedInstance = changed | composerImpl.changedInstance(appSettings);
                        final Function0 function0 = (Function0) this.$dismiss;
                        boolean changed2 = changedInstance | composerImpl.changed(function0);
                        Object rememberedValue = composerImpl.rememberedValue();
                        if (changed2 || rememberedValue == Composer$Companion.Empty) {
                            rememberedValue = new Function0() { // from class: com.sonora.player.ui.dsp.DSPHomeViewKt$SleepPresetGrid$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    DSPHomeViewKt.access$startSleepTimer(doubleValue, appSettings, function0);
                                    return Unit.INSTANCE;
                                }
                            };
                            composerImpl.updateRememberedValue(rememberedValue);
                        }
                        composerImpl.end(false);
                        DurationKt.PlainButton((Function0) rememberedValue, m34backgroundbw27NRU, false, m129RoundedCornerShape0680j_4, ThreadMap_jvmKt.rememberComposableLambda(1234685444, new AnonymousClass2(doubleValue, theme, 0), composerImpl), composerImpl, 24576, 4);
                    }
                }
                break;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    composerImpl2.startReplaceGroup(-670018461);
                    Function0 function02 = (Function0) this.$dismiss;
                    boolean changed3 = composerImpl2.changed(function02);
                    Function0 function03 = (Function0) this.$settings;
                    boolean changed4 = changed3 | composerImpl2.changed(function03);
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (changed4 || rememberedValue2 == Composer$Companion.Empty) {
                        rememberedValue2 = new MenusKt$$ExternalSyntheticLambda0(function02, 21, function03);
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl2.end(false);
                    DurationKt.m738ToolbarTextButtonV9fs2A((String) this.$theme, (Function0) rememberedValue2, null, false, false, 0L, composerImpl2, 0, 60);
                }
                break;
            case 2:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    composerImpl3.startReplaceGroup(1988015428);
                    Object rememberedValue3 = composerImpl3.rememberedValue();
                    Object obj3 = Composer$Companion.Empty;
                    if (rememberedValue3 == obj3) {
                        rememberedValue3 = new MenusKt$$ExternalSyntheticLambda4((MutableState) this.$dismiss, 4);
                        composerImpl3.updateRememberedValue(rememberedValue3);
                    }
                    composerImpl3.end(false);
                    ListsKt.ButtonRow("Download This Folder", null, "arrow.down.circle", null, false, false, null, (Function0) rememberedValue3, composerImpl3, 12583302, 122);
                    GoogleDriveManager googleDriveManager = (GoogleDriveManager) this.$theme;
                    DriveFolderRef driveFolderRef = (DriveFolderRef) this.$settings;
                    boolean isSynced = googleDriveManager.isSynced(driveFolderRef);
                    composerImpl3.startReplaceGroup(1988023049);
                    boolean changedInstance2 = composerImpl3.changedInstance(googleDriveManager) | composerImpl3.changedInstance(driveFolderRef);
                    Object rememberedValue4 = composerImpl3.rememberedValue();
                    if (changedInstance2 || rememberedValue4 == obj3) {
                        rememberedValue4 = new QueueModel$$ExternalSyntheticLambda2(googleDriveManager, 12, driveFolderRef);
                        composerImpl3.updateRememberedValue(rememberedValue4);
                    }
                    composerImpl3.end(false);
                    ListsKt.ToggleRow("Keep This Folder Synced", isSynced, (Function1) rememberedValue4, null, null, "arrow.triangle.2.circlepath", false, composerImpl3, 196614, 88);
                }
                break;
            case 3:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    DriveLibraryStatus driveLibraryStatus = (DriveLibraryStatus) ((State) this.$settings).getValue();
                    if (driveLibraryStatus != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(driveLibraryStatus.listed + " in your library");
                        int i = driveLibraryStatus.merged;
                        if (i > 0) {
                            arrayList.add(i + " merged with the same song you already have");
                        }
                        int i2 = driveLibraryStatus.missing;
                        if (i2 > 0) {
                            arrayList.add(i2 + " not added yet");
                        }
                        str = CollectionsKt.joinToString$default(arrayList, " · ", null, null, null, 62);
                    } else {
                        str = null;
                    }
                    String str3 = str;
                    GoogleDriveManager googleDriveManager2 = (GoogleDriveManager) this.$theme;
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = googleDriveManager2.downloaded$delegate;
                    int size = ((Map) parcelableSnapshotMutableState.getValue()).size();
                    String m = size == 1 ? "1 song" : ErrorCode$EnumUnboxingLocalUtility.m(" songs", size);
                    ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = googleDriveManager2.storageBytes$delegate;
                    ListsKt.m695ThemedRowRioW2k("Downloaded from Drive", null, str3, null, 0L, 0L, ErrorCode$EnumUnboxingLocalUtility.m(m, " · ", Lifecycles.getByteSize(parcelableSnapshotMutableLongState.getLongValue())), 0L, false, false, null, null, null, null, null, composerImpl4, 6, 0, 32698);
                    ButtonRole buttonRole = ButtonRole.destructive;
                    boolean z = (((Map) parcelableSnapshotMutableState.getValue()).isEmpty() && parcelableSnapshotMutableLongState.getLongValue() == 0) ? false : true;
                    composerImpl4.startReplaceGroup(1552889116);
                    Object rememberedValue5 = composerImpl4.rememberedValue();
                    if (rememberedValue5 == Composer$Companion.Empty) {
                        rememberedValue5 = new MenusKt$$ExternalSyntheticLambda4((MutableState) this.$dismiss, 7);
                        composerImpl4.updateRememberedValue(rememberedValue5);
                    }
                    composerImpl4.end(false);
                    ListsKt.ButtonRow("Remove Downloaded Drive Music", null, null, buttonRole, z, false, null, (Function0) rememberedValue5, composerImpl4, 12585990, 102);
                }
                break;
            case 4:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    composerImpl5.startReplaceGroup(420692957);
                    MutableState mutableState = (MutableState) this.$theme;
                    boolean changed5 = composerImpl5.changed(mutableState);
                    Object rememberedValue6 = composerImpl5.rememberedValue();
                    NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                    if (changed5 || rememberedValue6 == neverEqualPolicy) {
                        rememberedValue6 = new TrackInfoViewKt$$ExternalSyntheticLambda2(mutableState, 2);
                        composerImpl5.updateRememberedValue(rememberedValue6);
                    }
                    Function0 function04 = (Function0) rememberedValue6;
                    composerImpl5.end(false);
                    composerImpl5.startReplaceGroup(420694047);
                    MutableState mutableState2 = (MutableState) this.$settings;
                    boolean changed6 = composerImpl5.changed(mutableState2);
                    Object rememberedValue7 = composerImpl5.rememberedValue();
                    if (changed6 || rememberedValue7 == neverEqualPolicy) {
                        rememberedValue7 = new TrackInfoViewKt$$ExternalSyntheticLambda2(mutableState2, 3);
                        composerImpl5.updateRememberedValue(rememberedValue7);
                    }
                    composerImpl5.end(false);
                    Bitmaps.SecondaryRow(function04, (Function0) rememberedValue7, (Function0) this.$dismiss, composerImpl5, 0);
                }
                break;
            case OffsetKt.Right /* 5 */:
                ComposerImpl composerImpl6 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    DurationKt.WarningRow(15, 48, composerImpl6, ((LookupPhase.Failed) ((LookupPhase) this.$theme)).message);
                    AutoTagModel autoTagModel = (AutoTagModel) this.$settings;
                    boolean z2 = autoTagModel.getTrimmedQuery().length() > 0;
                    composerImpl6.startReplaceGroup(-1682977229);
                    boolean changedInstance3 = composerImpl6.changedInstance(autoTagModel);
                    ContextScope contextScope = (ContextScope) this.$dismiss;
                    boolean changedInstance4 = changedInstance3 | composerImpl6.changedInstance(contextScope);
                    Object rememberedValue8 = composerImpl6.rememberedValue();
                    if (changedInstance4 || rememberedValue8 == Composer$Companion.Empty) {
                        rememberedValue8 = new AutoTagViewKt$AutoTagView$4$1$1$2$$ExternalSyntheticLambda1(autoTagModel, contextScope, 1);
                        composerImpl6.updateRememberedValue(rememberedValue8);
                    }
                    composerImpl6.end(false);
                    ListsKt.ButtonRow("Try Again", null, null, null, z2, false, null, (Function0) rememberedValue8, composerImpl6, 6, 110);
                }
                break;
            default:
                ComposerImpl composerImpl7 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl7.getSkipping()) {
                    composerImpl7.skipToGroupEnd();
                } else {
                    Iterator it2 = ((List) this.$theme).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            str2 = ((Track) it2.next()).artworkKey;
                            if (str2 != null) {
                            }
                        } else {
                            str2 = null;
                        }
                    }
                    String str4 = str2;
                    ListsKt.ButtonRow("Choose from Photos", null, "photo.on.rectangle", null, false, false, null, (Function0) this.$dismiss, composerImpl7, 390, 122);
                    TagEditorModel tagEditorModel = (TagEditorModel) this.$settings;
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = tagEditorModel.isLoadingCover$delegate;
                    boolean z3 = !((Boolean) parcelableSnapshotMutableState2.getValue()).booleanValue();
                    boolean booleanValue = ((Boolean) parcelableSnapshotMutableState2.getValue()).booleanValue();
                    composerImpl7.startReplaceGroup(784314128);
                    boolean changedInstance5 = composerImpl7.changedInstance(tagEditorModel);
                    Object rememberedValue9 = composerImpl7.rememberedValue();
                    Object obj4 = Composer$Companion.Empty;
                    if (changedInstance5 || rememberedValue9 == obj4) {
                        rememberedValue9 = new TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2(tagEditorModel, 2);
                        composerImpl7.updateRememberedValue(rememberedValue9);
                    }
                    composerImpl7.end(false);
                    ListsKt.ButtonRow("Find Cover Online", null, "magnifyingglass", null, z3, booleanValue, null, (Function0) rememberedValue9, composerImpl7, 390, 74);
                    composerImpl7.startReplaceGroup(784315640);
                    if (!(tagEditorModel.getArtwork() instanceof ArtworkChange.Remove) && (str4 != null || !(tagEditorModel.getArtwork() instanceof ArtworkChange.Keep))) {
                        ButtonRole buttonRole2 = ButtonRole.destructive;
                        composerImpl7.startReplaceGroup(784322508);
                        boolean changedInstance6 = composerImpl7.changedInstance(tagEditorModel);
                        Object rememberedValue10 = composerImpl7.rememberedValue();
                        if (changedInstance6 || rememberedValue10 == obj4) {
                            rememberedValue10 = new TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2(tagEditorModel, 3);
                            composerImpl7.updateRememberedValue(rememberedValue10);
                        }
                        composerImpl7.end(false);
                        ListsKt.ButtonRow("Remove Cover", null, "trash", buttonRole2, false, false, null, (Function0) rememberedValue10, composerImpl7, 3462, 114);
                    }
                    composerImpl7.end(false);
                    if (!(tagEditorModel.getArtwork() instanceof ArtworkChange.Keep)) {
                        composerImpl7.startReplaceGroup(784328049);
                        boolean changedInstance7 = composerImpl7.changedInstance(tagEditorModel);
                        Object rememberedValue11 = composerImpl7.rememberedValue();
                        if (changedInstance7 || rememberedValue11 == obj4) {
                            rememberedValue11 = new TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2(tagEditorModel, 4);
                            composerImpl7.updateRememberedValue(rememberedValue11);
                        }
                        composerImpl7.end(false);
                        ListsKt.ButtonRow("Keep Current Cover", null, "arrow.uturn.backward", null, false, false, null, (Function0) rememberedValue11, composerImpl7, 390, 122);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ DSPHomeViewKt$SleepPresetGrid$1(Object obj, Function0 function0, Object obj2, int i) {
        this.$r8$classId = i;
        this.$theme = obj;
        this.$dismiss = function0;
        this.$settings = obj2;
    }
}
