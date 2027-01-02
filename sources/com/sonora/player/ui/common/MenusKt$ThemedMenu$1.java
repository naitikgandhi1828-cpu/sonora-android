package com.sonora.player.ui.common;

import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt$scroll$2;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MenuDefaults;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.LinearGradient;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import coil.ImageLoaders;
import coil.network.HttpException;
import coil.size.Dimension;
import coil.util.Contexts;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.DriveItem;
import com.sonora.player.drive.DriveItemState$Downloaded;
import com.sonora.player.drive.DriveItemState$Downloading;
import com.sonora.player.drive.DriveItemState$NotDownloaded;
import com.sonora.player.drive.DriveItemState$Queued;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.tags.online.OnlineLyrics;
import com.sonora.player.ui.browse.LibraryHomeViewKt$LibraryHomeView$1$$ExternalSyntheticLambda1;
import com.sonora.player.ui.dsp.DspEntryKt;
import com.sonora.player.ui.player.InfoRow;
import com.sonora.player.ui.tags.AutoTagModel;
import com.sonora.player.ui.tags.AutoTagViewKt$AutoTagView$3$$ExternalSyntheticLambda0;
import com.sonora.player.ui.tags.CoverPickerModel;
import com.sonora.player.ui.tags.LookupPhase;
import com.sonora.player.ui.tags.LyricsModel;
import com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.tags.TagEditorLogic;
import com.sonora.player.ui.tags.TagEditorModel;
import com.sonora.player.ui.tags.TagEditorViewKt$TagEditorForm$1$1$7$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.math.MathKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Okio;
import sh.calvin.reorderable.ScrollerKt$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final class MenusKt$ThemedMenu$1 implements Function3 {
    public final /* synthetic */ Object $content;
    public final /* synthetic */ Object $onDismissRequest;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $theme;

    /* renamed from: com.sonora.player.ui.common.MenusKt$ThemedMenu$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function2 {
        public final /* synthetic */ Object $depth;
        public final /* synthetic */ Object $path$delegate;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(Object obj, int i, Object obj2) {
            this.$r8$classId = i;
            this.$depth = obj;
            this.$path$delegate = obj2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            boolean z;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            int i = 12;
            int i2 = 14;
            Object obj3 = Composer$Companion.Empty;
            int i3 = 1;
            Unit unit = Unit.INSTANCE;
            Object obj4 = this.$depth;
            Object obj5 = this.$path$delegate;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    ComposerImpl composerImpl = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl.getSkipping()) {
                        TextKt.m227Text4IGK_g((String) ((List) ((MutableState) obj5).getValue()).get(((Ref$IntRef) obj4).element - 1), null, 0L, 0L, null, FontWeight.SemiBold, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, composerImpl, 196608, 3120, 120798);
                        break;
                    } else {
                        composerImpl.skipToGroupEnd();
                        break;
                    }
                case 1:
                    ComposerImpl composerImpl2 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl2.getSkipping()) {
                        DialogsKt.AlertTextButton((AlertButton) obj4, false, (Function1) obj5, composerImpl2, 48);
                        break;
                    } else {
                        composerImpl2.skipToGroupEnd();
                        break;
                    }
                case 2:
                    ComposerImpl composerImpl3 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl3.getSkipping()) {
                        Function2 function2 = (Function2) obj4;
                        if (function2 == null) {
                            if (((Function0) obj5) != null) {
                                composerImpl3.startReplaceGroup(-2013780274);
                                DurationKt.m737ToolbarButtonzkFDczg("chevron.backward", (Function0) obj5, null, 0L, false, 0.0f, "Back", composerImpl3, 1572870, 60);
                                z = false;
                            } else {
                                z = false;
                                composerImpl3.startReplaceGroup(1997397828);
                            }
                            composerImpl3.end(z);
                            break;
                        } else {
                            composerImpl3.startReplaceGroup(-2013781938);
                            function2.invoke(composerImpl3, 0);
                            composerImpl3.end(false);
                            break;
                        }
                    } else {
                        composerImpl3.skipToGroupEnd();
                        break;
                    }
                    break;
                case 3:
                    ComposerImpl composerImpl4 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl4.getSkipping()) {
                        AnchoredGroupPath.CompositionLocalProvider(ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(((Theme) obj4).textPrimary)), (ComposableLambdaImpl) obj5, composerImpl4, 8);
                        break;
                    } else {
                        composerImpl4.skipToGroupEnd();
                        break;
                    }
                    break;
                case 4:
                    ComposerImpl composerImpl5 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl5.getSkipping()) {
                        DriveFolderRef driveFolderRef = (DriveFolderRef) obj4;
                        driveFolderRef.getClass();
                        DriveItem item = (DriveItem) obj5;
                        Intrinsics.checkNotNullParameter(item, "item");
                        DriveFolderRef.Kind kind = DriveFolderRef.Kind.folder;
                        List list = driveFolderRef.pathComponents;
                        String str = item.name;
                        Okio.DriveBrowserView(new DriveFolderRef(kind, item.id, str, CollectionsKt.plus(str, list)), composerImpl5, 0);
                        break;
                    } else {
                        composerImpl5.skipToGroupEnd();
                        break;
                    }
                case OffsetKt.Right /* 5 */:
                    ComposerImpl composerImpl6 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl6.getSkipping()) {
                        DspEntryKt.CardTitle((String) obj4, (String) obj5, null, composerImpl6, 0, 4);
                        break;
                    } else {
                        composerImpl6.skipToGroupEnd();
                        break;
                    }
                    break;
                case OffsetKt.End /* 6 */:
                    ComposerImpl composerImpl7 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl7.getSkipping()) {
                        Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(1), Alignment.Companion.Start, composerImpl7, 6);
                        int i4 = composerImpl7.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl7.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl7, companion);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                        composerImpl7.startReusableNode();
                        if (composerImpl7.inserting) {
                            composerImpl7.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl7.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl7, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl7, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl7.inserting || !Intrinsics.areEqual(composerImpl7.rememberedValue(), Integer.valueOf(i4))) {
                            Scale$$ExternalSyntheticOutline0.m(i4, composerImpl7, i4, composeUiNode$Companion$SetModifier$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl7, materializeModifier, ComposeUiNode.Companion.SetModifier);
                        Theme theme = (Theme) obj4;
                        TextKt.m227Text4IGK_g("Equalizer", null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(16, FontWeight.SemiBold, false, composerImpl7, 4), composerImpl7, 6, 0, 65530);
                        TextKt.m227Text4IGK_g(((AppSettings) obj5).getSelectedPresetName(), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(12, null, false, composerImpl7, 6), composerImpl7, 0, 3120, 55290);
                        composerImpl7.end(true);
                        break;
                    } else {
                        composerImpl7.skipToGroupEnd();
                        break;
                    }
                    break;
                case 7:
                    ComposerImpl composerImpl8 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl8.getSkipping()) {
                        TextKt.m227Text4IGK_g(((InfoRow) obj4).value, SizeKt.FillWholeMaxWidth, ((Theme) obj5).textPrimary, 0L, null, null, null, 0L, null, new TextAlign(6), 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl8, 6), composerImpl8, 48, 0, 65016);
                        break;
                    } else {
                        composerImpl8.skipToGroupEnd();
                        break;
                    }
                case 8:
                    ComposerImpl composerImpl9 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl9.getSkipping()) {
                        composerImpl9.startReplaceGroup(-718116351);
                        Track track = (Track) obj4;
                        boolean changed = composerImpl9.changed(track);
                        Object rememberedValue = composerImpl9.rememberedValue();
                        if (changed || rememberedValue == obj3) {
                            rememberedValue = new MenusKt$$ExternalSyntheticLambda0(track, 29, (MutableState) obj5);
                            composerImpl9.updateRememberedValue(rememberedValue);
                        }
                        composerImpl9.end(false);
                        DurationKt.m737ToolbarButtonzkFDczg("tag", (Function0) rememberedValue, null, 0L, false, 0.0f, "Edit Tags", composerImpl9, 1572870, 60);
                        break;
                    } else {
                        composerImpl9.skipToGroupEnd();
                        break;
                    }
                case OffsetKt.Start /* 9 */:
                    ComposerImpl composerImpl10 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl10.getSkipping()) {
                        Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 12);
                        RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl10, 48);
                        int i5 = composerImpl10.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl10.currentCompositionLocalScope();
                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl10, m91paddingVpY3zN4);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                        composerImpl10.startReusableNode();
                        if (composerImpl10.inserting) {
                            composerImpl10.createNode(layoutNode$Companion$Constructor$12);
                        } else {
                            composerImpl10.useNode();
                        }
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetMeasurePolicy;
                        AnchoredGroupPath.m237setimpl(composerImpl10, rowMeasurePolicy, composeUiNode$Companion$SetModifier$12);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                        AnchoredGroupPath.m237setimpl(composerImpl10, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$13);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl10.inserting || !Intrinsics.areEqual(composerImpl10.rememberedValue(), Integer.valueOf(i5))) {
                            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl10, i5, composeUiNode$Companion$SetModifier$14);
                        }
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetModifier;
                        AnchoredGroupPath.m237setimpl(composerImpl10, materializeModifier2, composeUiNode$Companion$SetModifier$15);
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        Track track2 = (Track) obj4;
                        ComponentsKt.m686ArtworkView1yyLQnY(84, 10, 28032, 34, composerImpl10, null, track2.artworkKey, null, false);
                        OffsetKt.Spacer(composerImpl10, SizeKt.m107width3ABfNKs(14));
                        Modifier weight = rowScopeInstance.weight(companion, 1.0f, true);
                        ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(4), Alignment.Companion.Start, composerImpl10, 6);
                        int i6 = composerImpl10.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl10.currentCompositionLocalScope();
                        Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl10, weight);
                        composerImpl10.startReusableNode();
                        if (composerImpl10.inserting) {
                            composerImpl10.createNode(layoutNode$Companion$Constructor$12);
                        } else {
                            composerImpl10.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl10, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$12);
                        AnchoredGroupPath.m237setimpl(composerImpl10, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$13);
                        if (composerImpl10.inserting || !Intrinsics.areEqual(composerImpl10.rememberedValue(), Integer.valueOf(i6))) {
                            Scale$$ExternalSyntheticOutline0.m(i6, composerImpl10, i6, composeUiNode$Companion$SetModifier$14);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl10, materializeModifier3, composeUiNode$Companion$SetModifier$15);
                        Theme theme2 = (Theme) obj5;
                        TextKt.m227Text4IGK_g(track2.getDisplayTitle(), null, theme2.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ImageLoaders.system(17, FontWeight.SemiBold, false, composerImpl10, 4), composerImpl10, 0, 3120, 55290);
                        TextKt.m227Text4IGK_g(track2.getDisplayArtist(), null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getSubheadline(composerImpl10), composerImpl10, 0, 0, 65530);
                        TextKt.m227Text4IGK_g(track2.getDisplayAlbum(), null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getCaption(composerImpl10), composerImpl10, 0, 0, 65530);
                        composerImpl10.end(true);
                        composerImpl10.end(true);
                        break;
                    } else {
                        composerImpl10.skipToGroupEnd();
                        break;
                    }
                    break;
                case OffsetKt.Left /* 10 */:
                    ComposerImpl composerImpl11 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl11.getSkipping()) {
                        composerImpl11.startReplaceGroup(-852895794);
                        AutoTagModel autoTagModel = (AutoTagModel) obj4;
                        ContextScope contextScope = (ContextScope) obj5;
                        boolean changedInstance = composerImpl11.changedInstance(autoTagModel) | composerImpl11.changedInstance(contextScope);
                        Object rememberedValue2 = composerImpl11.rememberedValue();
                        if (changedInstance || rememberedValue2 == obj3) {
                            rememberedValue2 = new AutoTagViewKt$AutoTagView$3$$ExternalSyntheticLambda0(autoTagModel, contextScope, i3);
                            composerImpl11.updateRememberedValue(rememberedValue2);
                        }
                        composerImpl11.end(false);
                        CloseableKt.m710MenuButtonT042LqI(null, "line.3.horizontal.decrease.circle", 0L, false, (Function1) rememberedValue2, composerImpl11, 48, 13);
                        break;
                    } else {
                        composerImpl11.skipToGroupEnd();
                        break;
                    }
                    break;
                case 11:
                    ComposerImpl composerImpl12 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl12.getSkipping()) {
                        ListsKt.ThemedRow(null, false, null, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(939324176, new ListsKt$ThemedRow$1((ArrayList) obj4, i, (Theme) obj5), composerImpl12), composerImpl12, 1572864, 63);
                        break;
                    } else {
                        composerImpl12.skipToGroupEnd();
                        break;
                    }
                case 12:
                    ComposerImpl composerImpl13 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl13.getSkipping()) {
                        TagEditorModel tagEditorModel = (TagEditorModel) obj4;
                        boolean booleanValue = ((Boolean) tagEditorModel.writeToFiles$delegate.getValue()).booleanValue();
                        composerImpl13.startReplaceGroup(784433168);
                        boolean changedInstance2 = composerImpl13.changedInstance(tagEditorModel);
                        Object rememberedValue3 = composerImpl13.rememberedValue();
                        if (changedInstance2 || rememberedValue3 == obj3) {
                            rememberedValue3 = new TagEditorViewKt$TagEditorForm$1$1$7$$ExternalSyntheticLambda0(tagEditorModel, 1);
                            composerImpl13.updateRememberedValue(rememberedValue3);
                        }
                        Function1 function1 = (Function1) rememberedValue3;
                        composerImpl13.end(false);
                        Regex regex = TagEditorLogic.plainInteger;
                        ListsKt.ToggleRow("Save into the music file", booleanValue, function1, null, null, null, TagEditorLogic.writableCount((List) obj5) > 0, composerImpl13, 6, 56);
                        break;
                    } else {
                        composerImpl13.skipToGroupEnd();
                        break;
                    }
                default:
                    ComposerImpl composerImpl14 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl14.getSkipping()) {
                        Function0 function0 = (Function0) composerImpl14.consume(SonoraThemeKt.LocalDismiss);
                        FocusOwner focusOwner = (FocusOwner) composerImpl14.consume(CompositionLocalsKt.LocalFocusManager);
                        TagEditorModel tagEditorModel2 = (TagEditorModel) obj4;
                        boolean z2 = (tagEditorModel2.isSaving() || ((Boolean) tagEditorModel2.isLoadingCover$delegate.getValue()).booleanValue() || ((List) ((State) obj5).getValue()).isEmpty()) ? false : true;
                        composerImpl14.startReplaceGroup(653841664);
                        boolean changedInstance3 = composerImpl14.changedInstance(focusOwner) | composerImpl14.changedInstance(tagEditorModel2) | composerImpl14.changed(function0);
                        Object rememberedValue4 = composerImpl14.rememberedValue();
                        if (changedInstance3 || rememberedValue4 == obj3) {
                            rememberedValue4 = new LyricsViewKt$$ExternalSyntheticLambda1(focusOwner, tagEditorModel2, function0, i2);
                            composerImpl14.updateRememberedValue(rememberedValue4);
                        }
                        composerImpl14.end(false);
                        DurationKt.m738ToolbarTextButtonV9fs2A("Save", (Function0) rememberedValue4, null, true, z2, 0L, composerImpl14, 3078, 36);
                        break;
                    } else {
                        composerImpl14.skipToGroupEnd();
                        break;
                    }
                    break;
            }
            return unit;
        }
    }

    public MenusKt$ThemedMenu$1(MediaLibrary mediaLibrary, FolderRoot folderRoot, Function1 function1) {
        this.$r8$classId = 5;
        this.$theme = mediaLibrary;
        this.$onDismissRequest = folderRoot;
        this.$content = function1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ef, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4.rememberedValue(), java.lang.Integer.valueOf(r13)) == false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0b42  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        long Color;
        String str;
        Modifier weight;
        Modifier composed;
        LyricsModel lyricsModel;
        LyricsModel lyricsModel2;
        int i = 10;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Object obj5 = Composer$Companion.Empty;
        Unit unit = Unit.INSTANCE;
        Object obj6 = this.$onDismissRequest;
        Object obj7 = this.$theme;
        Object obj8 = this.$content;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ColumnScopeInstance DropdownMenu = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    composerImpl.startReplaceGroup(676401482);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (rememberedValue == obj5) {
                        rememberedValue = AnchoredGroupPath.mutableStateOf(EmptyList.INSTANCE, NeverEqualPolicy.INSTANCE$3);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    MutableState mutableState = (MutableState) rememberedValue;
                    composerImpl.end(false);
                    List buildMenu = CloseableKt.buildMenu((Function1) obj8);
                    Ref$IntRef ref$IntRef = new Ref$IntRef();
                    for (String str2 : (List) mutableState.getValue()) {
                        Iterator it = CloseableKt.flattened(buildMenu).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj4 = it.next();
                                MenuEntry menuEntry = (MenuEntry) obj4;
                                if (!(menuEntry instanceof MenuSubmenu) || !((MenuSubmenu) menuEntry).label.equals(str2)) {
                                }
                            } else {
                                obj4 = null;
                            }
                        }
                        MenuSubmenu menuSubmenu = obj4 instanceof MenuSubmenu ? (MenuSubmenu) obj4 : null;
                        if (menuSubmenu != null) {
                            ref$IntRef.element++;
                            buildMenu = menuSubmenu.items;
                        } else {
                            composerImpl.startReplaceGroup(676414327);
                            if (ref$IntRef.element > 0) {
                                ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(-26320608, new AnonymousClass1(ref$IntRef, 0, mutableState), composerImpl);
                                MenusKt$$ExternalSyntheticLambda0 menusKt$$ExternalSyntheticLambda0 = new MenusKt$$ExternalSyntheticLambda0(ref$IntRef, 20, mutableState);
                                ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$MenusKt.f26lambda1;
                                PaddingValuesImpl paddingValuesImpl = MenuDefaults.DropdownMenuItemContentPadding;
                                Theme theme = (Theme) obj7;
                                AndroidMenu_androidKt.DropdownMenuItem(rememberComposableLambda, menusKt$$ExternalSyntheticLambda0, null, composableLambdaImpl, null, false, MenuDefaults.m211itemColors5tl4gsc(theme.textPrimary, theme.textSecondary, 0L, 0L, 0L, 0L, composerImpl, 60), null, null, composerImpl, 3078, 436);
                                DividerKt.m207HorizontalDivider9IZ8Weo(null, 0.0f, theme.separator, composerImpl, 0);
                            }
                            composerImpl.end(false);
                            CloseableKt.MenuEntries(buildMenu, (Function0) obj6, new QueueModel$$ExternalSyntheticLambda2(ref$IntRef, 9, mutableState), composerImpl, 0);
                        }
                    }
                    composerImpl.startReplaceGroup(676414327);
                    if (ref$IntRef.element > 0) {
                    }
                    composerImpl.end(false);
                    CloseableKt.MenuEntries(buildMenu, (Function0) obj6, new QueueModel$$ExternalSyntheticLambda2(ref$IntRef, 9, mutableState), composerImpl, 0);
                }
                return unit;
            case 1:
                Modifier modifier = (Modifier) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(modifier, "modifier");
                if ((6 & intValue2) == 0) {
                    intValue2 |= composerImpl2.changed(modifier) ? 4 : 2;
                }
                if ((intValue2 & 19) == 18 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    composerImpl2.startReplaceGroup(621916465);
                    ManagedActivityResultLauncher managedActivityResultLauncher = (ManagedActivityResultLauncher) obj8;
                    boolean changedInstance = composerImpl2.changedInstance(managedActivityResultLauncher);
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (changedInstance || rememberedValue2 == obj5) {
                        rememberedValue2 = new LibraryHomeViewKt$LibraryHomeView$1$$ExternalSyntheticLambda1(managedActivityResultLauncher, (MutableState) obj7, (MutableState) obj6, 2);
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl2.end(false);
                    ComponentsKt.EmptyStateView("folder.badge.plus", "No music yet", "Add a folder from the phone's storage, an SD card or a USB drive and Sonora will index everything inside it.", modifier, "Add Folder", (Function0) rememberedValue2, composerImpl2, ((intValue2 << 9) & 7168) | 25014, 0);
                }
                return unit;
            case 2:
                RowScope ThemedRow = (RowScope) obj;
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                if ((intValue3 & 6) == 0) {
                    intValue3 |= composerImpl3.changed(ThemedRow) ? 4 : 2;
                }
                if ((intValue3 & 19) == 18 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(24);
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int i2 = composerImpl3.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, m107width3ABfNKs);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl3.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl3, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i2))) {
                        Scale$$ExternalSyntheticOutline0.m(i2, composerImpl3, i2, composeUiNode$Companion$SetModifier$13);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, composeUiNode$Companion$SetModifier$14);
                    Theme theme2 = (Theme) obj7;
                    Dimension.m657SFIcon_UE9MAk("music.note", null, 22, theme2.accent, null, composerImpl3, 390, 18);
                    composerImpl3.end(true);
                    OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(12));
                    Modifier weight2 = ThemedRow.weight(companion, 1.0f, true);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl3, 0);
                    int i3 = composerImpl3.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl3, weight2);
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl3.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
                    if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i3))) {
                        Scale$$ExternalSyntheticOutline0.m(i3, composerImpl3, i3, composeUiNode$Companion$SetModifier$13);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier2, composeUiNode$Companion$SetModifier$14);
                    DriveItem driveItem = (DriveItem) obj6;
                    TextKt.m227Text4IGK_g(driveItem.name, null, theme2.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ImageLoaders.system(15, null, false, composerImpl3, 6), composerImpl3, 0, 3120, 55290);
                    OffsetKt.Spacer(composerImpl3, SizeKt.m97height3ABfNKs(companion, 2));
                    ArrayList arrayList = new ArrayList();
                    Long l = driveItem.size;
                    if (l != null) {
                        arrayList.add(Lifecycles.getByteSize(l.longValue()));
                    }
                    if (driveItem.isVideo) {
                        arrayList.add("Video, saved as audio");
                    }
                    Contexts contexts = (Contexts) obj8;
                    if (!contexts.equals(DriveItemState$NotDownloaded.INSTANCE)) {
                        if (contexts.equals(DriveItemState$Queued.INSTANCE)) {
                            arrayList.add("Waiting");
                        } else if (contexts instanceof DriveItemState$Downloading) {
                            Double d = ((DriveItemState$Downloading) contexts).fraction;
                            arrayList.add(d != null ? Scale$$ExternalSyntheticOutline0.m(MathKt.roundToInt(d.doubleValue() * 100), "Downloading ", "%") : "Downloading");
                        } else {
                            if (!contexts.equals(DriveItemState$Downloaded.INSTANCE)) {
                                throw new HttpException();
                            }
                            arrayList.add("On this phone");
                        }
                    }
                    TextKt.m227Text4IGK_g(arrayList.isEmpty() ? "Song" : CollectionsKt.joinToString$default(arrayList, " · ", null, null, null, 62), null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(11, null, false, composerImpl3, 6), composerImpl3, 0, 3120, 55290);
                    composerImpl3.end(true);
                    OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(8));
                    Okio.DriveStateIcon(contexts, null, composerImpl3, 0);
                }
                return unit;
            case 3:
                ColumnScopeInstance ThemedScrollColumn = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                int intValue4 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScrollColumn, "$this$ThemedScrollColumn");
                if ((intValue4 & 17) == 16 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    AppSettings appSettings = (AppSettings) obj8;
                    DspEntryKt.EnableRow(appSettings, composerImpl4, 0);
                    DspEntryKt.OutputRow(appSettings, composerImpl4, 0);
                    MutableState mutableState2 = (MutableState) obj7;
                    DspEntryKt.ResponseCurve(appSettings, (Integer) mutableState2.getValue(), composerImpl4, 0);
                    Integer num = (Integer) mutableState2.getValue();
                    composerImpl4.startReplaceGroup(-1552670862);
                    Object rememberedValue3 = composerImpl4.rememberedValue();
                    if (rememberedValue3 == obj5) {
                        rememberedValue3 = new DialogsKt$$ExternalSyntheticLambda11(mutableState2, i);
                        composerImpl4.updateRememberedValue(rememberedValue3);
                    }
                    composerImpl4.end(false);
                    DspEntryKt.BandSliders(appSettings, num, (Function1) rememberedValue3, composerImpl4, 384);
                    Integer num2 = (Integer) mutableState2.getValue();
                    composerImpl4.startReplaceGroup(-1552665762);
                    Object rememberedValue4 = composerImpl4.rememberedValue();
                    if (rememberedValue4 == obj5) {
                        rememberedValue4 = new MenusKt$$ExternalSyntheticLambda4(mutableState2, 10);
                        composerImpl4.updateRememberedValue(rememberedValue4);
                    }
                    composerImpl4.end(false);
                    DspEntryKt.BandDetail(appSettings, num2, (Function0) rememberedValue4, composerImpl4, 384);
                    DspEntryKt.PreampRow(appSettings, composerImpl4, 0);
                    composerImpl4.startReplaceGroup(-1552662752);
                    Object rememberedValue5 = composerImpl4.rememberedValue();
                    if (rememberedValue5 == obj5) {
                        rememberedValue5 = new MenusKt$$ExternalSyntheticLambda4((MutableState) obj6, 11);
                        composerImpl4.updateRememberedValue(rememberedValue5);
                    }
                    Function0 function0 = (Function0) rememberedValue5;
                    Object m = ErrorCode$EnumUnboxingLocalUtility.m(-1552661314, composerImpl4, false);
                    if (m == obj5) {
                        m = new MenusKt$$ExternalSyntheticLambda4(mutableState2, 12);
                        composerImpl4.updateRememberedValue(m);
                    }
                    composerImpl4.end(false);
                    DspEntryKt.PresetSection(appSettings, function0, (Function0) m, composerImpl4, 432);
                }
                return unit;
            case 4:
                RowScope ThemedRow2 = (RowScope) obj;
                ComposerImpl composerImpl5 = (ComposerImpl) obj2;
                int intValue5 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedRow2, "$this$ThemedRow");
                if ((intValue5 & 6) == 0) {
                    intValue5 |= composerImpl5.changed(ThemedRow2) ? 4 : 2;
                }
                if ((intValue5 & 19) == 18 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    InfoRow infoRow = (InfoRow) obj8;
                    Theme theme3 = (Theme) obj7;
                    TextKt.m227Text4IGK_g(infoRow.label, null, theme3.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(14, null, false, composerImpl5, 6), composerImpl5, 0, 3072, 57338);
                    OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                    if (((Function0) obj6) != null) {
                        composerImpl5.startReplaceGroup(1227989285);
                        TextKt.m227Text4IGK_g(infoRow.value, ThemedRow2.weight(companion, 1.0f, true), theme3.textPrimary, 0L, null, null, null, 0L, null, new TextAlign(6), 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl5, 6), composerImpl5, 0, 0, 65016);
                        OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(4));
                        Color = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), 0.6f, Color.m317getColorSpaceimpl(theme3.textSecondary));
                        Dimension.m657SFIcon_UE9MAk("chevron.right", null, 20, Color, null, composerImpl5, 390, 18);
                        composerImpl5.end(false);
                    } else {
                        composerImpl5.startReplaceGroup(1228388689);
                        SimpleLayoutKt.SelectionContainer(ThemedRow2.weight(companion, 1.0f, true), ThreadMap_jvmKt.rememberComposableLambda(-1678100504, new AnonymousClass1(infoRow, 7, theme3), composerImpl5), composerImpl5, 48, 0);
                        composerImpl5.end(false);
                    }
                }
                return unit;
            case OffsetKt.Right /* 5 */:
                ComposerImpl composerImpl6 = (ComposerImpl) obj2;
                int intValue6 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter((RowScope) obj, "$this$ThemedRow");
                if ((intValue6 & 17) == 16 && composerImpl6.getSkipping()) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    composerImpl6.startReplaceGroup(-960980466);
                    MediaLibrary mediaLibrary = (MediaLibrary) obj7;
                    FolderRoot folderRoot = (FolderRoot) obj6;
                    Function1 function1 = (Function1) obj8;
                    boolean changedInstance2 = composerImpl6.changedInstance(mediaLibrary) | composerImpl6.changed(folderRoot) | composerImpl6.changed(function1);
                    Object rememberedValue6 = composerImpl6.rememberedValue();
                    if (changedInstance2 || rememberedValue6 == obj5) {
                        rememberedValue6 = new DialogsKt$$ExternalSyntheticLambda8(mediaLibrary, folderRoot, function1, 11);
                        composerImpl6.updateRememberedValue(rememberedValue6);
                    }
                    composerImpl6.end(false);
                    CloseableKt.m710MenuButtonT042LqI(null, "ellipsis.circle", 0L, false, (Function1) rememberedValue6, composerImpl6, 48, 13);
                }
                return unit;
            case OffsetKt.End /* 6 */:
                RowScope ThemedRow3 = (RowScope) obj;
                ComposerImpl composerImpl7 = (ComposerImpl) obj2;
                int intValue7 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedRow3, "$this$ThemedRow");
                if ((intValue7 & 6) == 0) {
                    intValue7 |= composerImpl7.changed(ThemedRow3) ? 4 : 2;
                }
                if ((intValue7 & 19) == 18 && composerImpl7.getSkipping()) {
                    composerImpl7.skipToGroupEnd();
                } else {
                    float f = 8;
                    RoundedCornerShape m129RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f);
                    Modifier clip = ClipKt.clip(SizeKt.m103size3ABfNKs(companion, 46), m129RoundedCornerShape0680j_4);
                    Theme theme4 = (Theme) obj7;
                    Lock lock = ColorKt.RectangleShape;
                    long j = theme4.separator;
                    Modifier m35borderxT4_qwU = ImageKt.m35borderxT4_qwU(ImageKt.m34backgroundbw27NRU(clip, theme4.background, lock), 1, j, m129RoundedCornerShape0680j_4);
                    MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int i4 = composerImpl7.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl7.currentCompositionLocalScope();
                    Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl7, m35borderxT4_qwU);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                    composerImpl7.startReusableNode();
                    if (composerImpl7.inserting) {
                        composerImpl7.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl7.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl7, maybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$15);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl7, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$16);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl7.inserting || !Intrinsics.areEqual(composerImpl7.rememberedValue(), Integer.valueOf(i4))) {
                        Scale$$ExternalSyntheticOutline0.m(i4, composerImpl7, i4, composeUiNode$Companion$SetModifier$17);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl7, materializeModifier3, composeUiNode$Companion$SetModifier$18);
                    Modifier m103size3ABfNKs = SizeKt.m103size3ABfNKs(companion, 22);
                    long j2 = j;
                    long j3 = theme4.accent;
                    Color color = new Color(j3);
                    long j4 = theme4.accentSecondary;
                    BoxKt.Box(ImageKt.background$default(m103size3ABfNKs, new LinearGradient(CollectionsKt__CollectionsKt.listOf((Object[]) new Color[]{color, new Color(j4)}), null, 0L, 9187343241974906880L, 0), RoundedCornerShapeKt.CircleShape, 4), composerImpl7, 0);
                    composerImpl7.end(true);
                    float f2 = 14;
                    OffsetKt.Spacer(composerImpl7, SizeKt.m107width3ABfNKs(f2));
                    Modifier weight3 = ThemedRow3.weight(companion, 1.0f, true);
                    Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                    float f3 = 4;
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(f3), Alignment.Companion.Start, composerImpl7, 6);
                    int i5 = composerImpl7.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl7.currentCompositionLocalScope();
                    Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl7, weight3);
                    composerImpl7.startReusableNode();
                    float f4 = f3;
                    if (composerImpl7.inserting) {
                        composerImpl7.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl7.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl7, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$15);
                    AnchoredGroupPath.m237setimpl(composerImpl7, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$16);
                    if (composerImpl7.inserting || !Intrinsics.areEqual(composerImpl7.rememberedValue(), Integer.valueOf(i5))) {
                        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl7, i5, composeUiNode$Companion$SetModifier$17);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl7, materializeModifier4, composeUiNode$Companion$SetModifier$18);
                    Theme theme5 = (Theme) obj6;
                    TextKt.m227Text4IGK_g(theme4.name, null, theme5.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(15, null, false, composerImpl7, 6), composerImpl7, 0, 3120, 55290);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(3), Alignment.Companion.Top, composerImpl7, 6);
                    int i6 = composerImpl7.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope5 = composerImpl7.currentCompositionLocalScope();
                    Modifier materializeModifier5 = Actual_jvmKt.materializeModifier(composerImpl7, companion);
                    composerImpl7.startReusableNode();
                    if (composerImpl7.inserting) {
                        composerImpl7.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl7.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl7, rowMeasurePolicy, composeUiNode$Companion$SetModifier$15);
                    AnchoredGroupPath.m237setimpl(composerImpl7, currentCompositionLocalScope5, composeUiNode$Companion$SetModifier$16);
                    if (composerImpl7.inserting || !Intrinsics.areEqual(composerImpl7.rememberedValue(), Integer.valueOf(i6))) {
                        Scale$$ExternalSyntheticOutline0.m(i6, composerImpl7, i6, composeUiNode$Companion$SetModifier$17);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl7, materializeModifier5, composeUiNode$Companion$SetModifier$18);
                    composerImpl7.startReplaceGroup(996217937);
                    Iterator it2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Color[]{new Color(theme4.surface), new Color(theme4.textPrimary), new Color(j3), new Color(j4)}).iterator();
                    while (it2.hasNext()) {
                        long j5 = ((Color) it2.next()).value;
                        float f5 = f4;
                        Modifier m104sizeVpY3zN4 = SizeKt.m104sizeVpY3zN4(companion, f2, f5);
                        RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                        long j6 = j2;
                        BoxKt.Box(ImageKt.m35borderxT4_qwU(ImageKt.m34backgroundbw27NRU(m104sizeVpY3zN4, j5, roundedCornerShape), (float) 0.5d, j6, roundedCornerShape), composerImpl7, 0);
                        f4 = f5;
                        j2 = j6;
                    }
                    composerImpl7.end(false);
                    composerImpl7.end(true);
                    composerImpl7.end(true);
                    if (Intrinsics.areEqual(((ThemeManager) obj8).settings.getThemeID(), theme4.id)) {
                        OffsetKt.Spacer(composerImpl7, SizeKt.m107width3ABfNKs(f));
                        Dimension.m657SFIcon_UE9MAk("checkmark", null, 20, theme5.accent, null, composerImpl7, 390, 18);
                    }
                }
                return unit;
            case 7:
                LazyGridItemScopeImpl item = (LazyGridItemScopeImpl) obj;
                ComposerImpl composerImpl8 = (ComposerImpl) obj2;
                int intValue8 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((intValue8 & 17) == 16 && composerImpl8.getSkipping()) {
                    composerImpl8.skipToGroupEnd();
                } else {
                    Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(SizeKt.FillWholeMaxWidth, 0.0f, 20, 1);
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                    Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
                    ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(10), horizontal, composerImpl8, 54);
                    int i7 = composerImpl8.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope6 = composerImpl8.currentCompositionLocalScope();
                    Modifier materializeModifier6 = Actual_jvmKt.materializeModifier(composerImpl8, m92paddingVpY3zN4$default);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
                    composerImpl8.startReusableNode();
                    if (composerImpl8.inserting) {
                        composerImpl8.createNode(layoutNode$Companion$Constructor$13);
                    } else {
                        composerImpl8.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl8, columnMeasurePolicy3, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl8, currentCompositionLocalScope6, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl8.inserting || !Intrinsics.areEqual(composerImpl8.rememberedValue(), Integer.valueOf(i7))) {
                        Scale$$ExternalSyntheticOutline0.m(i7, composerImpl8, i7, composeUiNode$Companion$SetModifier$19);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl8, materializeModifier6, ComposeUiNode.Companion.SetModifier);
                    CloseableKt.WarningLine(17, 48, composerImpl8, ((LookupPhase.Failed) ((LookupPhase) obj8)).message);
                    composerImpl8.startReplaceGroup(-885839319);
                    CoverPickerModel coverPickerModel = (CoverPickerModel) obj7;
                    ContextScope contextScope = (ContextScope) obj6;
                    boolean changedInstance3 = composerImpl8.changedInstance(coverPickerModel) | composerImpl8.changedInstance(contextScope);
                    Object rememberedValue7 = composerImpl8.rememberedValue();
                    if (changedInstance3 || rememberedValue7 == obj5) {
                        rememberedValue7 = new ScrollerKt$$ExternalSyntheticLambda0(coverPickerModel, 6, contextScope);
                        composerImpl8.updateRememberedValue(rememberedValue7);
                    }
                    composerImpl8.end(false);
                    DurationKt.ThemedButton("Try Again", (Function0) rememberedValue7, null, null, ThemedButtonStyle.tinted, false, false, false, composerImpl8, 24582, 236);
                    composerImpl8.end(true);
                }
                return unit;
            default:
                ColumnScopeInstance ThemedSheet = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl9 = (ComposerImpl) obj2;
                int intValue9 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedSheet, "$this$ThemedSheet");
                if ((intValue9 & 6) == 0) {
                    intValue9 |= composerImpl9.changed(ThemedSheet) ? 4 : 2;
                }
                if ((intValue9 & 19) == 18 && composerImpl9.getSkipping()) {
                    composerImpl9.skipToGroupEnd();
                } else {
                    Theme theme6 = (Theme) composerImpl9.consume(SonoraThemeKt.LocalTheme);
                    Track track = (Track) obj8;
                    if (track == null || (str = track.lyrics) == null) {
                        str = "";
                    }
                    String obj9 = StringsKt.trim(str).toString();
                    LyricsModel lyricsModel3 = (LyricsModel) obj7;
                    OnlineLyrics onlineLyrics = (OnlineLyrics) lyricsModel3.found$delegate.getValue();
                    String str3 = (String) lyricsModel3.message$delegate.getValue();
                    weight = ThemedSheet.weight(companion, true);
                    composed = Actual_jvmKt.composed(ImageKt.m34backgroundbw27NRU(weight.then(SizeKt.FillWholeMaxWidth), theme6.background, ColorKt.RectangleShape), new ScrollKt$scroll$2(ImageKt.rememberScrollState(composerImpl9), false, null, true, true));
                    Modifier m90padding3ABfNKs = OffsetKt.m90padding3ABfNKs(composed, 20);
                    Arrangement$End$1 arrangement$End$13 = Arrangement.Start;
                    Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(16);
                    BiasAlignment.Horizontal horizontal2 = Alignment.Companion.Start;
                    ColumnMeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(spacedAligned, horizontal2, composerImpl9, 6);
                    int i8 = composerImpl9.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope7 = composerImpl9.currentCompositionLocalScope();
                    Modifier materializeModifier7 = Actual_jvmKt.materializeModifier(composerImpl9, m90padding3ABfNKs);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$14 = ComposeUiNode.Companion.Constructor;
                    composerImpl9.startReusableNode();
                    if (composerImpl9.inserting) {
                        composerImpl9.createNode(layoutNode$Companion$Constructor$14);
                    } else {
                        composerImpl9.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl9, columnMeasurePolicy4, composeUiNode$Companion$SetModifier$110);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$111 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl9, currentCompositionLocalScope7, composeUiNode$Companion$SetModifier$111);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$112 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (!composerImpl9.inserting) {
                        lyricsModel = lyricsModel3;
                        break;
                    } else {
                        lyricsModel = lyricsModel3;
                    }
                    Scale$$ExternalSyntheticOutline0.m(i8, composerImpl9, i8, composeUiNode$Companion$SetModifier$112);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$113 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl9, materializeModifier7, composeUiNode$Companion$SetModifier$113);
                    composerImpl9.startReplaceGroup(-1187005555);
                    if (track != null) {
                        ColumnMeasurePolicy columnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(3), horizontal2, composerImpl9, 6);
                        int i9 = composerImpl9.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope8 = composerImpl9.currentCompositionLocalScope();
                        Modifier materializeModifier8 = Actual_jvmKt.materializeModifier(composerImpl9, companion);
                        composerImpl9.startReusableNode();
                        if (composerImpl9.inserting) {
                            composerImpl9.createNode(layoutNode$Companion$Constructor$14);
                        } else {
                            composerImpl9.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl9, columnMeasurePolicy5, composeUiNode$Companion$SetModifier$110);
                        AnchoredGroupPath.m237setimpl(composerImpl9, currentCompositionLocalScope8, composeUiNode$Companion$SetModifier$111);
                        if (composerImpl9.inserting || !Intrinsics.areEqual(composerImpl9.rememberedValue(), Integer.valueOf(i9))) {
                            Scale$$ExternalSyntheticOutline0.m(i9, composerImpl9, i9, composeUiNode$Companion$SetModifier$112);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl9, materializeModifier8, composeUiNode$Companion$SetModifier$113);
                        TextKt.m227Text4IGK_g(track.getDisplayTitle(), null, theme6.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m530copyp1EtxEg$default(ImageLoaders.system(20, null, false, composerImpl9, 6), 0L, 0L, FontWeight.Bold, null, null, 0L, 0, 0L, null, null, 16777211), composerImpl9, 0, 0, 65530);
                        TextKt.m227Text4IGK_g(track.getDisplayArtist(), null, theme6.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getSubheadline(composerImpl9), composerImpl9, 0, 0, 65530);
                        composerImpl9.end(true);
                    }
                    composerImpl9.end(false);
                    if (obj9.length() > 0) {
                        composerImpl9.startReplaceGroup(1857949140);
                        composerImpl9.startReplaceGroup(-1186991637);
                        if (str3 != null) {
                            TextKt.m227Text4IGK_g(str3, null, theme6.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getFootnote(composerImpl9), composerImpl9, 0, 0, 65530);
                        }
                        composerImpl9.end(false);
                        Dimension.LyricsText(obj9, composerImpl9, 0);
                        composerImpl9.end(false);
                    } else {
                        if (track == null || onlineLyrics == null) {
                            lyricsModel2 = lyricsModel;
                        } else {
                            lyricsModel2 = lyricsModel;
                            if (Intrinsics.areEqual((String) lyricsModel2.foundForTrackID$delegate.getValue(), track.id)) {
                                composerImpl9.startReplaceGroup(1858217848);
                                Dimension.FoundLyrics(lyricsModel2, onlineLyrics, track, composerImpl9, 0);
                                composerImpl9.end(false);
                            }
                        }
                        composerImpl9.startReplaceGroup(1858287257);
                        Dimension.EmptyState(lyricsModel2, (ContextScope) obj6, track, composerImpl9, 0);
                        composerImpl9.end(false);
                    }
                    composerImpl9.end(true);
                }
                return unit;
        }
    }

    public MenusKt$ThemedMenu$1(Theme theme, ThemeManager themeManager, Theme theme2) {
        this.$r8$classId = 6;
        this.$theme = theme;
        this.$content = themeManager;
        this.$onDismissRequest = theme2;
    }

    public /* synthetic */ MenusKt$ThemedMenu$1(Object obj, Object obj2, Object obj3, int i) {
        this.$r8$classId = i;
        this.$content = obj;
        this.$theme = obj2;
        this.$onDismissRequest = obj3;
    }
}
