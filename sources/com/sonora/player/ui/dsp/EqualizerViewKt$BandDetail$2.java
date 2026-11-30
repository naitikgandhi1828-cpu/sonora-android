package com.sonora.player.ui.dsp;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt$scroll$2;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.GridCells$Adaptive;
import androidx.compose.foundation.lazy.grid.LazyGridInterval;
import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl;
import androidx.compose.foundation.lazy.grid.LazyGridState$Companion$Saver$1;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import coil.ImageLoaders;
import coil.network.HttpException;
import coil.size.Dimension;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.EQBand;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.tags.MP4TagWriter$$ExternalSyntheticLambda0;
import com.sonora.player.tags.online.CoverCandidate;
import com.sonora.player.ui.browse.BrowseViewsKt$AlbumsView$3;
import com.sonora.player.ui.browse.DuplicatesViewKt$Ask$6$3;
import com.sonora.player.ui.browse.LibraryHomeViewKt$NavRow$2$1$2;
import com.sonora.player.ui.common.AlertButton;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.ListsKt$ThemedRow$1;
import com.sonora.player.ui.common.ListsKt$sectionItems$$inlined$itemsIndexed$2;
import com.sonora.player.ui.common.ListsKt$sectionItems$1;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.tags.CoverPickerModel;
import com.sonora.player.ui.tags.LookupPhase;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedDoubleRange;
import kotlin.time.DurationKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt$invokeOnCompletion$1;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.serialization.json.JsonObject$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final class EqualizerViewKt$BandDetail$2 implements Function3 {
    public final /* synthetic */ Object $band;
    public final /* synthetic */ Serializable $index;
    public final /* synthetic */ Object $markCustom;
    public final /* synthetic */ Object $onClose;
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Object $settings;
    public final /* synthetic */ Object $theme;

    public EqualizerViewKt$BandDetail$2(Track track, Function1 function1, ArrayList arrayList, MediaLibrary mediaLibrary, Theme theme, Function0 function0) {
        this.$band = track;
        this.$settings = function1;
        this.$index = arrayList;
        this.$onClose = mediaLibrary;
        this.$theme = theme;
        this.$markCustom = function0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0158, code lost:
    
        if (r15 == r25) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x023a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1.rememberedValue(), java.lang.Integer.valueOf(r14)) == false) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [boolean, int] */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        Object obj4;
        boolean z2;
        Object obj5;
        long Color;
        Modifier composed;
        Serializable serializable;
        Arrangement$Top$1 arrangement$Top$1;
        ?? r3;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        boolean z3;
        boolean z4;
        boolean z5;
        NeverEqualPolicy neverEqualPolicy;
        Object obj6;
        Modifier weight;
        Object obj7;
        NeverEqualPolicy neverEqualPolicy2 = Composer$Companion.Empty;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        Object obj8 = this.$onClose;
        Object obj9 = this.$theme;
        Object obj10 = this.$markCustom;
        Serializable serializable2 = this.$index;
        Object obj11 = this.$settings;
        Object obj12 = this.$band;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ColumnScopeInstance DspCard = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(DspCard, "$this$DspCard");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
                    int i = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, companion);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i))) {
                        Scale$$ExternalSyntheticOutline0.m(i, composerImpl, i, composeUiNode$Companion$SetModifier$12);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    final Integer num = (Integer) serializable2;
                    int intValue2 = num.intValue() + 1;
                    DspFormat dspFormat = DspFormat.INSTANCE;
                    EQBand eQBand = (EQBand) obj12;
                    Theme theme = (Theme) obj9;
                    TextKt.m227Text4IGK_g("Band " + intValue2 + " · " + dspFormat.frequencyLabel(eQBand.frequency), rowScopeInstance.weight(companion, 1.0f, true), theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(14, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 0, 3120, 55288);
                    DurationKt.PlainButton((Function0) obj8, SizeKt.m103size3ABfNKs(companion, (float) 32), false, RoundedCornerShapeKt.CircleShape, ThreadMap_jvmKt.rememberComposableLambda(1276806027, new DuplicatesViewKt$Ask$6$3(theme, 8), composerImpl), composerImpl, 24624, 4);
                    composerImpl.end(true);
                    String str = eQBand.type.label;
                    composerImpl.startReplaceGroup(1686892600);
                    final AppSettings appSettings = (AppSettings) obj11;
                    final Function0 function0 = (Function0) obj10;
                    boolean changed = composerImpl.changed(eQBand) | composerImpl.changedInstance(appSettings) | composerImpl.changed(num) | composerImpl.changed(function0);
                    Object rememberedValue = composerImpl.rememberedValue();
                    Object obj13 = rememberedValue;
                    if (changed || rememberedValue == neverEqualPolicy2) {
                        MP4TagWriter$$ExternalSyntheticLambda0 mP4TagWriter$$ExternalSyntheticLambda0 = new MP4TagWriter$$ExternalSyntheticLambda0(eQBand, appSettings, num, function0, 6);
                        composerImpl.updateRememberedValue(mP4TagWriter$$ExternalSyntheticLambda0);
                        obj13 = mP4TagWriter$$ExternalSyntheticLambda0;
                    }
                    composerImpl.end(false);
                    DspEntryKt.MenuPickerLabel(str, null, (Function1) obj13, composerImpl, 0);
                    double d = eQBand.frequency;
                    composerImpl.startReplaceGroup(1686903507);
                    boolean changedInstance = composerImpl.changedInstance(appSettings) | composerImpl.changed(num) | composerImpl.changed(function0);
                    Object rememberedValue2 = composerImpl.rememberedValue();
                    if (changedInstance || rememberedValue2 == neverEqualPolicy2) {
                        z = false;
                        final boolean z6 = false ? 1 : 0;
                        Function1 function1 = new Function1() { // from class: com.sonora.player.ui.dsp.EqualizerViewKt$BandDetail$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj14) {
                                Double d2 = (Double) obj14;
                                switch (z6) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        double doubleValue = d2.doubleValue();
                                        int intValue3 = num.intValue();
                                        AppSettings appSettings2 = appSettings;
                                        List eqBands = appSettings2.getEqBands();
                                        if (intValue3 >= 0 && intValue3 < eqBands.size()) {
                                            EQBand it = (EQBand) eqBands.get(intValue3);
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            EQBand copy$default = EQBand.copy$default(it, (float) doubleValue, 0.0f, 0.0f, null, false, 61);
                                            if (!copy$default.equals(eqBands.get(intValue3))) {
                                                ArrayList mutableList = CollectionsKt.toMutableList((Collection) eqBands);
                                                mutableList.set(intValue3, copy$default);
                                                appSettings2.setEqBands(mutableList);
                                            }
                                        }
                                        function0.invoke();
                                        break;
                                    default:
                                        double doubleValue2 = d2.doubleValue();
                                        int intValue4 = num.intValue();
                                        AppSettings appSettings3 = appSettings;
                                        List eqBands2 = appSettings3.getEqBands();
                                        if (intValue4 >= 0 && intValue4 < eqBands2.size()) {
                                            EQBand it2 = (EQBand) eqBands2.get(intValue4);
                                            Intrinsics.checkNotNullParameter(it2, "it");
                                            EQBand copy$default2 = EQBand.copy$default(it2, 0.0f, 0.0f, (float) doubleValue2, null, false, 55);
                                            if (!copy$default2.equals(eqBands2.get(intValue4))) {
                                                ArrayList mutableList2 = CollectionsKt.toMutableList((Collection) eqBands2);
                                                mutableList2.set(intValue4, copy$default2);
                                                appSettings3.setEqBands(mutableList2);
                                            }
                                        }
                                        function0.invoke();
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl.updateRememberedValue(function1);
                        obj4 = function1;
                    } else {
                        z = false;
                        obj4 = rememberedValue2;
                    }
                    Function1 function12 = (Function1) obj4;
                    composerImpl.end(z);
                    ClosedDoubleRange closedDoubleRange = new ClosedDoubleRange(20.0d, 20000.0d);
                    composerImpl.startReplaceGroup(1686908734);
                    Object rememberedValue3 = composerImpl.rememberedValue();
                    Object obj14 = rememberedValue3;
                    if (rememberedValue3 == neverEqualPolicy2) {
                        ID3TagWriter$$ExternalSyntheticLambda3 iD3TagWriter$$ExternalSyntheticLambda3 = new ID3TagWriter$$ExternalSyntheticLambda3(28);
                        composerImpl.updateRememberedValue(iD3TagWriter$$ExternalSyntheticLambda3);
                        obj14 = iD3TagWriter$$ExternalSyntheticLambda3;
                    }
                    Function1 function13 = (Function1) obj14;
                    composerImpl.end(false);
                    composerImpl.startReplaceGroup(1686911449);
                    boolean changed2 = composerImpl.changed(num) | composerImpl.changedInstance(appSettings);
                    Object rememberedValue4 = composerImpl.rememberedValue();
                    Object obj15 = rememberedValue4;
                    if (changed2 || rememberedValue4 == neverEqualPolicy2) {
                        EqualizerViewKt$BandDetail$2$$ExternalSyntheticLambda3 equalizerViewKt$BandDetail$2$$ExternalSyntheticLambda3 = new EqualizerViewKt$BandDetail$2$$ExternalSyntheticLambda3(num, appSettings);
                        composerImpl.updateRememberedValue(equalizerViewKt$BandDetail$2$$ExternalSyntheticLambda3);
                        obj15 = equalizerViewKt$BandDetail$2$$ExternalSyntheticLambda3;
                    }
                    composerImpl.end(false);
                    ComponentsKt.LabeledSlider("Frequency", d, function12, closedDoubleRange, null, 0.0d, false, function13, (Function0) obj15, composerImpl, 12582918, 112);
                    double d2 = eQBand.bandwidth;
                    composerImpl.startReplaceGroup(1686924531);
                    boolean changedInstance2 = composerImpl.changedInstance(appSettings) | composerImpl.changed(num) | composerImpl.changed(function0);
                    Object rememberedValue5 = composerImpl.rememberedValue();
                    Object obj16 = rememberedValue5;
                    if (changedInstance2 || rememberedValue5 == neverEqualPolicy2) {
                        final int i2 = 1;
                        Function1 function14 = new Function1() { // from class: com.sonora.player.ui.dsp.EqualizerViewKt$BandDetail$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj142) {
                                Double d22 = (Double) obj142;
                                switch (i2) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        double doubleValue = d22.doubleValue();
                                        int intValue3 = num.intValue();
                                        AppSettings appSettings2 = appSettings;
                                        List eqBands = appSettings2.getEqBands();
                                        if (intValue3 >= 0 && intValue3 < eqBands.size()) {
                                            EQBand it = (EQBand) eqBands.get(intValue3);
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            EQBand copy$default = EQBand.copy$default(it, (float) doubleValue, 0.0f, 0.0f, null, false, 61);
                                            if (!copy$default.equals(eqBands.get(intValue3))) {
                                                ArrayList mutableList = CollectionsKt.toMutableList((Collection) eqBands);
                                                mutableList.set(intValue3, copy$default);
                                                appSettings2.setEqBands(mutableList);
                                            }
                                        }
                                        function0.invoke();
                                        break;
                                    default:
                                        double doubleValue2 = d22.doubleValue();
                                        int intValue4 = num.intValue();
                                        AppSettings appSettings3 = appSettings;
                                        List eqBands2 = appSettings3.getEqBands();
                                        if (intValue4 >= 0 && intValue4 < eqBands2.size()) {
                                            EQBand it2 = (EQBand) eqBands2.get(intValue4);
                                            Intrinsics.checkNotNullParameter(it2, "it");
                                            EQBand copy$default2 = EQBand.copy$default(it2, 0.0f, 0.0f, (float) doubleValue2, null, false, 55);
                                            if (!copy$default2.equals(eqBands2.get(intValue4))) {
                                                ArrayList mutableList2 = CollectionsKt.toMutableList((Collection) eqBands2);
                                                mutableList2.set(intValue4, copy$default2);
                                                appSettings3.setEqBands(mutableList2);
                                            }
                                        }
                                        function0.invoke();
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl.updateRememberedValue(function14);
                        obj16 = function14;
                    }
                    Function1 function15 = (Function1) obj16;
                    composerImpl.end(false);
                    ClosedDoubleRange closedDoubleRange2 = new ClosedDoubleRange(0.05d, 5.0d);
                    composerImpl.startReplaceGroup(1686929606);
                    Object rememberedValue6 = composerImpl.rememberedValue();
                    Object obj17 = rememberedValue6;
                    if (rememberedValue6 == neverEqualPolicy2) {
                        JobKt__JobKt$invokeOnCompletion$1 jobKt__JobKt$invokeOnCompletion$1 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat, DspFormat.class, "octaves", "octaves(D)Ljava/lang/String;", 0, 3);
                        composerImpl.updateRememberedValue(jobKt__JobKt$invokeOnCompletion$1);
                        obj17 = jobKt__JobKt$invokeOnCompletion$1;
                    }
                    composerImpl.end(false);
                    Function1 function16 = (Function1) ((FunctionReferenceImpl) obj17);
                    composerImpl.startReplaceGroup(1686931313);
                    boolean changedInstance3 = composerImpl.changedInstance(appSettings) | composerImpl.changed(num);
                    Object rememberedValue7 = composerImpl.rememberedValue();
                    Object obj18 = rememberedValue7;
                    if (changedInstance3 || rememberedValue7 == neverEqualPolicy2) {
                        EqualizerViewKt$BandDetail$2$$ExternalSyntheticLambda3 equalizerViewKt$BandDetail$2$$ExternalSyntheticLambda32 = new EqualizerViewKt$BandDetail$2$$ExternalSyntheticLambda3(appSettings, num);
                        composerImpl.updateRememberedValue(equalizerViewKt$BandDetail$2$$ExternalSyntheticLambda32);
                        obj18 = equalizerViewKt$BandDetail$2$$ExternalSyntheticLambda32;
                    }
                    composerImpl.end(false);
                    ComponentsKt.LabeledSlider("Bandwidth (Q)", d2, function15, closedDoubleRange2, null, 0.0d, false, function16, (Function0) obj18, composerImpl, 6, 112);
                    composerImpl.startReplaceGroup(1686934994);
                    boolean changedInstance4 = composerImpl.changedInstance(appSettings) | composerImpl.changed(num);
                    Object rememberedValue8 = composerImpl.rememberedValue();
                    Object obj19 = rememberedValue8;
                    if (changedInstance4 || rememberedValue8 == neverEqualPolicy2) {
                        QueueModel$$ExternalSyntheticLambda2 queueModel$$ExternalSyntheticLambda2 = new QueueModel$$ExternalSyntheticLambda2(appSettings, 13, num);
                        composerImpl.updateRememberedValue(queueModel$$ExternalSyntheticLambda2);
                        obj19 = queueModel$$ExternalSyntheticLambda2;
                    }
                    composerImpl.end(false);
                    DspEntryKt.DspToggle("Bypass this band", eQBand.bypass, (Function1) obj19, null, composerImpl, 6);
                }
                return unit;
            case 1:
                AnimatedVisibilityScope AnimatedVisibility = (AnimatedVisibilityScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(SizeKt.FillWholeMaxWidth, 16, 0.0f, 4, 10, 2);
                Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(8), Alignment.Companion.Start, composerImpl2, 6);
                int i3 = composerImpl2.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, m94paddingqDBjuR0$default);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                composerImpl2.startReusableNode();
                if (composerImpl2.inserting) {
                    composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                } else {
                    composerImpl2.useNode();
                }
                AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i3))) {
                    Scale$$ExternalSyntheticOutline0.m(i3, composerImpl2, i3, composeUiNode$Companion$SetModifier$13);
                }
                AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                composerImpl2.startReplaceGroup(988637566);
                final Function1 function17 = (Function1) obj11;
                final Track track = (Track) obj12;
                boolean changed3 = composerImpl2.changed(function17) | composerImpl2.changed(track);
                Object rememberedValue9 = composerImpl2.rememberedValue();
                if (changed3 || rememberedValue9 == neverEqualPolicy2) {
                    z2 = false;
                    final boolean z7 = false ? 1 : 0;
                    Function0 function02 = new Function0() { // from class: com.sonora.player.ui.browse.DuplicatesViewKt$MergedGroupRow$1$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (z7) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    function17.invoke(track);
                                    break;
                                default:
                                    function17.invoke(track);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    composerImpl2.updateRememberedValue(function02);
                    obj5 = function02;
                } else {
                    z2 = false;
                    obj5 = rememberedValue9;
                }
                composerImpl2.end(z2);
                DurationKt.CopyLine(track, "Shown in the library", true, (Function0) obj5, composerImpl2, 432);
                composerImpl2.startReplaceGroup(988639102);
                ArrayList arrayList = (ArrayList) serializable2;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    final Track track2 = ((MediaLibrary) obj8).track((String) it.next());
                    composerImpl2.startReplaceGroup(988641905);
                    if (track2 != null) {
                        composerImpl2.startReplaceGroup(988644508);
                        boolean changed4 = composerImpl2.changed(function17) | composerImpl2.changed(track2);
                        Object rememberedValue10 = composerImpl2.rememberedValue();
                        Object obj20 = rememberedValue10;
                        if (changed4 || rememberedValue10 == neverEqualPolicy2) {
                            final int i4 = 1;
                            Function0 function03 = new Function0() { // from class: com.sonora.player.ui.browse.DuplicatesViewKt$MergedGroupRow$1$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (i4) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            function17.invoke(track2);
                                            break;
                                        default:
                                            function17.invoke(track2);
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            composerImpl2.updateRememberedValue(function03);
                            obj20 = function03;
                        }
                        composerImpl2.end(false);
                        DurationKt.CopyLine(track2, "Hidden copy", false, (Function0) obj20, composerImpl2, 432);
                    }
                    composerImpl2.end(false);
                }
                composerImpl2.end(false);
                FillElement fillElement = SizeKt.FillWholeMaxWidth;
                RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.End, Alignment.Companion.Top, composerImpl2, 6);
                int i5 = composerImpl2.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
                Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl2, fillElement);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
                composerImpl2.startReusableNode();
                if (composerImpl2.inserting) {
                    composerImpl2.createNode(layoutNode$Companion$Constructor$13);
                } else {
                    composerImpl2.useNode();
                }
                AnchoredGroupPath.m237setimpl(composerImpl2, rowMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i5))) {
                    Scale$$ExternalSyntheticOutline0.m(i5, composerImpl2, i5, composeUiNode$Companion$SetModifier$14);
                }
                AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier3, ComposeUiNode.Companion.SetModifier);
                DurationKt.m730SmallTextButton3IgeMak(arrayList.size() == 1 ? "Delete Copy" : Scale$$ExternalSyntheticOutline0.m(arrayList.size(), "Delete ", " Copies"), Contexts.getDestructive((Theme) obj9), (Function0) obj10, composerImpl2, 0, 0);
                composerImpl2.end(true);
                composerImpl2.end(true);
                return unit;
            case 2:
                BoxScope PlainButton = (BoxScope) obj;
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton, "$this$PlainButton");
                if ((intValue3 & 17) == 16 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    float f = 14;
                    Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, f, 13);
                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl3, 48);
                    int i6 = composerImpl3.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl3.currentCompositionLocalScope();
                    Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl3, m91paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$14 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$14);
                    } else {
                        composerImpl3.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl3, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$15);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$16);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i6))) {
                        Scale$$ExternalSyntheticOutline0.m(i6, composerImpl3, i6, composeUiNode$Companion$SetModifier$17);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier4, composeUiNode$Companion$SetModifier$18);
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(24);
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int i7 = composerImpl3.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope5 = composerImpl3.currentCompositionLocalScope();
                    Modifier materializeModifier5 = Actual_jvmKt.materializeModifier(composerImpl3, m107width3ABfNKs);
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$14);
                    } else {
                        composerImpl3.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl3, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$15);
                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope5, composeUiNode$Companion$SetModifier$16);
                    if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i7))) {
                        Scale$$ExternalSyntheticOutline0.m(i7, composerImpl3, i7, composeUiNode$Companion$SetModifier$17);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier5, composeUiNode$Companion$SetModifier$18);
                    Theme theme2 = (Theme) obj9;
                    Dimension.m657SFIcon_UE9MAk((String) obj8, null, 20, theme2.accent, null, composerImpl3, 384, 18);
                    composerImpl3.end(true);
                    OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(f));
                    TextKt.m227Text4IGK_g((String) obj12, rowScopeInstance2.weight(companion, 1.0f, true), theme2.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(15, null, false, composerImpl3, 6), composerImpl3, 0, 3120, 55288);
                    OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(8));
                    TextKt.m227Text4IGK_g((String) obj11, null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(13, null, false, composerImpl3, 6), composerImpl3, 0, 3072, 57338);
                    composerImpl3.startReplaceGroup(-1713064555);
                    String str2 = (String) serializable2;
                    if (str2 != null) {
                        OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(4));
                        DurationKt.PlainButton((Function0) obj10, null, false, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(6), ThreadMap_jvmKt.rememberComposableLambda(-827443635, new LibraryHomeViewKt$NavRow$2$1$2(0, theme2, str2), composerImpl3), composerImpl3, 24576, 6);
                    }
                    composerImpl3.end(false);
                    OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(6));
                    Color = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), 0.6f, Color.m317getColorSpaceimpl(theme2.textSecondary));
                    Dimension.m657SFIcon_UE9MAk("chevron.right", null, 18, Color, null, composerImpl3, 390, 18);
                    composerImpl3.end(true);
                }
                return unit;
            case 3:
                ColumnScopeInstance ModalBottomSheet = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                int intValue4 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
                if ((intValue4 & 17) == 16 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    FillElement fillElement2 = SizeKt.FillWholeMaxWidth;
                    composed = Actual_jvmKt.composed(fillElement2, new ScrollKt$scroll$2(ImageKt.rememberScrollState(composerImpl4), false, null, true, true));
                    float f2 = 12;
                    float f3 = 14;
                    Modifier m93paddingqDBjuR0 = OffsetKt.m93paddingqDBjuR0(composed, f2, f3, f2, 10);
                    Arrangement$Top$1 arrangement$Top$12 = Arrangement.Top;
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$Top$12, horizontal, composerImpl4, 0);
                    int i8 = composerImpl4.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope6 = composerImpl4.currentCompositionLocalScope();
                    Modifier materializeModifier6 = Actual_jvmKt.materializeModifier(composerImpl4, m93paddingqDBjuR0);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$15 = ComposeUiNode.Companion.Constructor;
                    composerImpl4.startReusableNode();
                    BiasAlignment.Horizontal horizontal2 = horizontal;
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$15);
                    } else {
                        composerImpl4.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$19);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope6, composeUiNode$Companion$SetModifier$110);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$111 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (!composerImpl4.inserting) {
                        serializable = serializable2;
                        break;
                    } else {
                        serializable = serializable2;
                    }
                    Scale$$ExternalSyntheticOutline0.m(i8, composerImpl4, i8, composeUiNode$Companion$SetModifier$111);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$112 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier6, composeUiNode$Companion$SetModifier$112);
                    composerImpl4.startReplaceGroup(704009873);
                    Theme theme3 = (Theme) obj9;
                    String str3 = (String) obj12;
                    String str4 = (String) obj11;
                    if ((str3 == null || str3.length() == 0) && (str4 == null || str4.length() == 0)) {
                        arrangement$Top$1 = arrangement$Top$12;
                        r3 = 0;
                        composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                    } else {
                        Modifier m94paddingqDBjuR0$default2 = OffsetKt.m94paddingqDBjuR0$default(OffsetKt.m92paddingVpY3zN4$default(fillElement2, f3, 0.0f, 2), 0.0f, 0.0f, 0.0f, f2, 7);
                        ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement$Top$12, Alignment.Companion.CenterHorizontally, composerImpl4, 48);
                        int i9 = composerImpl4.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope7 = composerImpl4.currentCompositionLocalScope();
                        Modifier materializeModifier7 = Actual_jvmKt.materializeModifier(composerImpl4, m94paddingqDBjuR0$default2);
                        composerImpl4.startReusableNode();
                        arrangement$Top$1 = arrangement$Top$12;
                        if (composerImpl4.inserting) {
                            composerImpl4.createNode(layoutNode$Companion$Constructor$15);
                        } else {
                            composerImpl4.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$19);
                        AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope7, composeUiNode$Companion$SetModifier$110);
                        if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i9))) {
                            Scale$$ExternalSyntheticOutline0.m(i9, composerImpl4, i9, composeUiNode$Companion$SetModifier$111);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier7, composeUiNode$Companion$SetModifier$112);
                        composerImpl4.startReplaceGroup(1320688596);
                        if (str3 == null || str3.length() == 0) {
                            composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                        } else {
                            composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                            TextKt.m227Text4IGK_g(str3, null, theme3.textPrimary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(14, FontWeight.SemiBold, false, composerImpl4, 4), composerImpl4, 0, 0, 65018);
                        }
                        composerImpl4.end(false);
                        composerImpl4.startReplaceGroup(1320696382);
                        if (str4 != null && str4.length() != 0) {
                            OffsetKt.Spacer(composerImpl4, SizeKt.m97height3ABfNKs(companion, 5));
                            TextKt.m227Text4IGK_g(str4, null, theme3.textSecondary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(13, null, false, composerImpl4, 6), composerImpl4, 0, 0, 65018);
                        }
                        r3 = 0;
                        composerImpl4.end(false);
                        composerImpl4.end(true);
                    }
                    composerImpl4.end(r3);
                    composerImpl4.startReplaceGroup(704034261);
                    ArrayList arrayList2 = (ArrayList) serializable;
                    Function1 function18 = (Function1) obj8;
                    if (arrayList2.isEmpty()) {
                        z3 = r3;
                    } else {
                        Modifier m739cardBackgroundwH6b6FI = DurationKt.m739cardBackgroundwH6b6FI(fillElement2, theme3, f3);
                        ColumnMeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal2, composerImpl4, r3);
                        int i10 = composerImpl4.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope8 = composerImpl4.currentCompositionLocalScope();
                        Modifier materializeModifier8 = Actual_jvmKt.materializeModifier(composerImpl4, m739cardBackgroundwH6b6FI);
                        composerImpl4.startReusableNode();
                        horizontal2 = horizontal2;
                        if (composerImpl4.inserting) {
                            composerImpl4.createNode(layoutNode$Companion$Constructor$15);
                        } else {
                            composerImpl4.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy4, composeUiNode$Companion$SetModifier$19);
                        AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope8, composeUiNode$Companion$SetModifier$110);
                        if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i10))) {
                            Scale$$ExternalSyntheticOutline0.m(i10, composerImpl4, i10, composeUiNode$Companion$SetModifier$111);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier8, composeUiNode$Companion$SetModifier$1);
                        composerImpl4.startReplaceGroup(1320709455);
                        Iterator it2 = arrayList2.iterator();
                        int i11 = 0;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i12 = i11 + 1;
                            if (i11 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                throw null;
                            }
                            AlertButton alertButton = (AlertButton) next;
                            composerImpl4.startReplaceGroup(1320711156);
                            if (i11 > 0) {
                                z5 = false;
                                DurationKt.m732ThemedDividerrAjV9yQ(null, 0.0f, composerImpl4, 0, 3);
                            } else {
                                z5 = false;
                            }
                            composerImpl4.end(z5);
                            DialogsKt.SheetChoice(alertButton, z5, function18, composerImpl4, 48);
                            i11 = i12;
                        }
                        z3 = false;
                        composerImpl4.end(false);
                        composerImpl4.end(true);
                    }
                    composerImpl4.end(z3);
                    composerImpl4.startReplaceGroup(704045775);
                    AlertButton alertButton2 = (AlertButton) obj10;
                    if (alertButton2 != null) {
                        OffsetKt.Spacer(composerImpl4, SizeKt.m97height3ABfNKs(companion, 8));
                        Modifier m739cardBackgroundwH6b6FI2 = DurationKt.m739cardBackgroundwH6b6FI(SizeKt.FillWholeMaxWidth, theme3, f3);
                        ColumnMeasurePolicy columnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.Top, horizontal2, composerImpl4, 0);
                        int i13 = composerImpl4.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope9 = composerImpl4.currentCompositionLocalScope();
                        Modifier materializeModifier9 = Actual_jvmKt.materializeModifier(composerImpl4, m739cardBackgroundwH6b6FI2);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$16 = ComposeUiNode.Companion.Constructor;
                        composerImpl4.startReusableNode();
                        if (composerImpl4.inserting) {
                            composerImpl4.createNode(layoutNode$Companion$Constructor$16);
                        } else {
                            composerImpl4.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy5, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope9, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$113 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i13))) {
                            Scale$$ExternalSyntheticOutline0.m(i13, composerImpl4, i13, composeUiNode$Companion$SetModifier$113);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier9, ComposeUiNode.Companion.SetModifier);
                        z4 = true;
                        DialogsKt.SheetChoice(alertButton2, true, function18, composerImpl4, 48);
                        composerImpl4.end(true);
                    } else {
                        z4 = true;
                    }
                    composerImpl4.end(false);
                    composerImpl4.end(z4);
                }
                return unit;
            default:
                ColumnScopeInstance ThemedSheet = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl5 = (ComposerImpl) obj2;
                int intValue5 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedSheet, "$this$ThemedSheet");
                if ((intValue5 & 6) == 0) {
                    intValue5 |= composerImpl5.changed(ThemedSheet) ? 4 : 2;
                }
                if ((intValue5 & 19) == 18 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                    return unit;
                }
                final Function0 function04 = (Function0) composerImpl5.consume(SonoraThemeKt.LocalDismiss);
                final Theme theme4 = (Theme) composerImpl5.consume(SonoraThemeKt.LocalTheme);
                CoverPickerModel coverPickerModel = (CoverPickerModel) obj12;
                final LookupPhase lookupPhase = (LookupPhase) coverPickerModel.phase$delegate.getValue();
                final List list = (List) coverPickerModel.covers$delegate.getValue();
                final Map map = (Map) coverPickerModel.failures$delegate.getValue();
                final String str5 = (String) coverPickerModel.downloadError$delegate.getValue();
                final String str6 = (String) coverPickerModel.downloadingID$delegate.getValue();
                composerImpl5.startReplaceGroup(1987624147);
                Object rememberedValue11 = composerImpl5.rememberedValue();
                if (rememberedValue11 == neverEqualPolicy2) {
                    neverEqualPolicy = neverEqualPolicy2;
                    JsonObject$$ExternalSyntheticLambda0 jsonObject$$ExternalSyntheticLambda0 = new JsonObject$$ExternalSyntheticLambda0(15);
                    composerImpl5.updateRememberedValue(jsonObject$$ExternalSyntheticLambda0);
                    obj6 = jsonObject$$ExternalSyntheticLambda0;
                } else {
                    neverEqualPolicy = neverEqualPolicy2;
                    obj6 = rememberedValue11;
                }
                final Function1 function19 = (Function1) obj6;
                composerImpl5.end(false);
                GridCells$Adaptive gridCells$Adaptive = new GridCells$Adaptive(104);
                weight = ThemedSheet.weight(companion, true);
                Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(weight.then(SizeKt.FillWholeMaxWidth), theme4.background, ColorKt.RectangleShape);
                float f4 = 16;
                PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(f4, f4, f4, f4);
                Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
                Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(12);
                Arrangement.SpacedAligned spacedAligned2 = new Arrangement.SpacedAligned(14);
                composerImpl5.startReplaceGroup(1987640407);
                boolean changed5 = composerImpl5.changed((String) obj11) | composerImpl5.changed((String) serializable2) | composerImpl5.changed(theme4) | composerImpl5.changed((String) obj10) | composerImpl5.changed(lookupPhase) | composerImpl5.changedInstance(coverPickerModel);
                final ContextScope contextScope = (ContextScope) obj8;
                boolean changedInstance5 = changed5 | composerImpl5.changedInstance(contextScope) | composerImpl5.changedInstance(list) | composerImpl5.changed(str6) | composerImpl5.changed((Function1) obj9) | composerImpl5.changed(function04) | composerImpl5.changed(str5) | composerImpl5.changedInstance(map);
                Object rememberedValue12 = composerImpl5.rememberedValue();
                if (!changedInstance5) {
                    obj7 = rememberedValue12;
                    break;
                }
                final String str7 = (String) obj10;
                final CoverPickerModel coverPickerModel2 = (CoverPickerModel) obj12;
                final String str8 = (String) obj11;
                final String str9 = (String) serializable2;
                final Function1 function110 = (Function1) obj9;
                Function1 function111 = new Function1() { // from class: com.sonora.player.ui.tags.CoverPickerViewKt$CoverPickerView$3$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj21) {
                        LazyGridIntervalContent LazyVerticalGrid = (LazyGridIntervalContent) obj21;
                        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
                        Theme theme5 = theme4;
                        ComposableLambdaImpl composableLambdaImpl = new ComposableLambdaImpl(1375011180, new BrowseViewsKt$AlbumsView$3(str8, str9, theme5, str7), true);
                        Function1 function112 = Function1.this;
                        LazyGridIntervalContent.item$default(LazyVerticalGrid, "header", function112, composableLambdaImpl);
                        LookupPhase.Idle idle = LookupPhase.Idle.INSTANCE;
                        LookupPhase lookupPhase2 = lookupPhase;
                        boolean areEqual = Intrinsics.areEqual(lookupPhase2, idle);
                        final CoverPickerModel coverPickerModel3 = coverPickerModel2;
                        if (areEqual || Intrinsics.areEqual(lookupPhase2, LookupPhase.Searching.INSTANCE)) {
                            LazyGridIntervalContent.item$default(LazyVerticalGrid, "status", function112, new ComposableLambdaImpl(1612956388, new ListsKt$ThemedRow$1(coverPickerModel3, 13, theme5), true));
                        } else {
                            boolean z8 = lookupPhase2 instanceof LookupPhase.Failed;
                            final ContextScope contextScope2 = contextScope;
                            if (z8) {
                                LazyGridIntervalContent.item$default(LazyVerticalGrid, "status", function112, new ComposableLambdaImpl(-1282071731, new MenusKt$ThemedMenu$1(lookupPhase2, coverPickerModel3, contextScope2, 7), true));
                            } else {
                                if (!Intrinsics.areEqual(lookupPhase2, LookupPhase.Loaded.INSTANCE)) {
                                    throw new HttpException();
                                }
                                final List list2 = list;
                                if (list2.isEmpty()) {
                                    LazyGridIntervalContent.item$default(LazyVerticalGrid, "status", function112, new ComposableLambdaImpl(188526023, new DuplicatesViewKt$Ask$6$3(theme5, 11), true));
                                } else {
                                    JsonObject$$ExternalSyntheticLambda0 jsonObject$$ExternalSyntheticLambda02 = new JsonObject$$ExternalSyntheticLambda0(14);
                                    int size = list2.size();
                                    Latch$await$2$2 latch$await$2$2 = new Latch$await$2$2(jsonObject$$ExternalSyntheticLambda02, 23, list2);
                                    ListsKt$sectionItems$$inlined$itemsIndexed$2 listsKt$sectionItems$$inlined$itemsIndexed$2 = new ListsKt$sectionItems$$inlined$itemsIndexed$2(4, list2);
                                    final Function1 function113 = function110;
                                    final Function0 function05 = function04;
                                    final String str10 = str6;
                                    LazyVerticalGrid.intervals.addInterval(size, new LazyGridInterval(latch$await$2$2, LazyGridState$Companion$Saver$1.INSTANCE$1, listsKt$sectionItems$$inlined$itemsIndexed$2, new ComposableLambdaImpl(699646206, new Function4() { // from class: com.sonora.player.ui.tags.CoverPickerViewKt$CoverPickerView$3$invoke$lambda$6$lambda$5$$inlined$items$default$5
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(4);
                                        }

                                        @Override // kotlin.jvm.functions.Function4
                                        public final Object invoke(Object obj22, Object obj23, Object obj24, Object obj25) {
                                            int i14;
                                            LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj22;
                                            int intValue6 = ((Number) obj23).intValue();
                                            ComposerImpl composerImpl6 = (ComposerImpl) obj24;
                                            int intValue7 = ((Number) obj25).intValue();
                                            if ((intValue7 & 6) == 0) {
                                                i14 = (composerImpl6.changed(lazyGridItemScopeImpl) ? 4 : 2) | intValue7;
                                            } else {
                                                i14 = intValue7;
                                            }
                                            if ((intValue7 & 48) == 0) {
                                                i14 |= composerImpl6.changed(intValue6) ? 32 : 16;
                                            }
                                            if ((i14 & 147) == 146 && composerImpl6.getSkipping()) {
                                                composerImpl6.skipToGroupEnd();
                                            } else {
                                                final CoverCandidate coverCandidate = (CoverCandidate) list2.get(intValue6);
                                                composerImpl6.startReplaceGroup(-899095785);
                                                String str11 = coverCandidate.id;
                                                String str12 = str10;
                                                boolean areEqual2 = Intrinsics.areEqual(str12, str11);
                                                boolean z9 = str12 == null;
                                                composerImpl6.startReplaceGroup(2049211138);
                                                boolean changedInstance6 = composerImpl6.changedInstance(coverPickerModel3);
                                                final ContextScope contextScope3 = contextScope2;
                                                boolean changedInstance7 = changedInstance6 | composerImpl6.changedInstance(contextScope3) | composerImpl6.changed(coverCandidate) | composerImpl6.changed(function113) | composerImpl6.changed(function05);
                                                Object rememberedValue13 = composerImpl6.rememberedValue();
                                                if (changedInstance7 || rememberedValue13 == Composer$Companion.Empty) {
                                                    final Function1 function114 = function113;
                                                    final Function0 function06 = function05;
                                                    final CoverPickerModel coverPickerModel4 = coverPickerModel3;
                                                    Function0 function07 = new Function0() { // from class: com.sonora.player.ui.tags.CoverPickerViewKt$CoverPickerView$3$1$1$6$1$1
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            CoverPickerModel coverPickerModel5 = CoverPickerModel.this;
                                                            coverPickerModel5.getClass();
                                                            ContextScope contextScope4 = contextScope3;
                                                            CoverCandidate coverCandidate2 = coverCandidate;
                                                            Function1 onPick = function114;
                                                            Intrinsics.checkNotNullParameter(onPick, "onPick");
                                                            Function0 dismiss = function06;
                                                            Intrinsics.checkNotNullParameter(dismiss, "dismiss");
                                                            ParcelableSnapshotMutableState parcelableSnapshotMutableState = coverPickerModel5.downloadingID$delegate;
                                                            if (((String) parcelableSnapshotMutableState.getValue()) == null) {
                                                                parcelableSnapshotMutableState.setValue(coverCandidate2.id);
                                                                coverPickerModel5.downloadError$delegate.setValue(null);
                                                                JobKt.launch$default(contextScope4, null, null, new CoverPickerModel$choose$1(coverCandidate2, coverPickerModel5, onPick, dismiss, null), 3);
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    };
                                                    composerImpl6.updateRememberedValue(function07);
                                                    rememberedValue13 = function07;
                                                }
                                                composerImpl6.end(false);
                                                CloseableKt.CoverTile(coverCandidate, areEqual2, z9, (Function0) rememberedValue13, composerImpl6, 0);
                                                composerImpl6.end(false);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, true)));
                                }
                            }
                        }
                        String str11 = str5;
                        if (str11 != null) {
                            LazyGridIntervalContent.item$default(LazyVerticalGrid, "download-error", function112, new ComposableLambdaImpl(-298632121, new ListsKt$sectionItems$1(str11, 3), true));
                        }
                        Map map2 = map;
                        if (!map2.isEmpty()) {
                            LazyGridIntervalContent.item$default(LazyVerticalGrid, "failures", function112, new ComposableLambdaImpl(-1752302018, new ListsKt$ThemedRow$1(map2, 14, theme5), true));
                        }
                        LazyGridIntervalContent.item$default(LazyVerticalGrid, "footnote", function112, new ComposableLambdaImpl(301141539, new DuplicatesViewKt$Ask$6$3(theme5, 12), true));
                        return Unit.INSTANCE;
                    }
                };
                composerImpl5.updateRememberedValue(function111);
                obj7 = function111;
                composerImpl5.end(false);
                FragmentManager$FragmentIntentSenderContract.LazyVerticalGrid(gridCells$Adaptive, m34backgroundbw27NRU, null, paddingValuesImpl, false, spacedAligned2, spacedAligned, null, false, (Function1) obj7, composerImpl5, 1772544);
                return unit;
        }
    }

    public EqualizerViewKt$BandDetail$2(EQBand eQBand, AppSettings appSettings, Integer num, Function0 function0, Theme theme, Function0 function02) {
        this.$band = eQBand;
        this.$settings = appSettings;
        this.$index = num;
        this.$markCustom = function0;
        this.$theme = theme;
        this.$onClose = function02;
    }

    public EqualizerViewKt$BandDetail$2(Theme theme, String str, String str2, String str3, Function0 function0, String str4) {
        this.$theme = theme;
        this.$band = str;
        this.$settings = str2;
        this.$index = str3;
        this.$markCustom = function0;
        this.$onClose = str4;
    }

    public EqualizerViewKt$BandDetail$2(CoverPickerModel coverPickerModel, String str, String str2, String str3, ContextScope contextScope, Function1 function1) {
        this.$band = coverPickerModel;
        this.$settings = str;
        this.$index = str2;
        this.$markCustom = str3;
        this.$onClose = contextScope;
        this.$theme = function1;
    }

    public EqualizerViewKt$BandDetail$2(String str, String str2, ArrayList arrayList, Theme theme, AlertButton alertButton, Function1 function1) {
        this.$band = str;
        this.$settings = str2;
        this.$index = arrayList;
        this.$theme = theme;
        this.$markCustom = alertButton;
        this.$onClose = function1;
    }
}
