package com.sonora.player.ui.browse;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.font.FontWeight;
import coil.ImageLoaders;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.settings.StudioReverbPreset;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.dsp.DspFormat;
import com.sonora.player.ui.dsp.StudioReverbViewKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class SongSelectionKt$BarButton$1 implements Function3 {
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ Object $icon;
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ long $tint;
    public final /* synthetic */ Object $title;

    public SongSelectionKt$BarButton$1(StudioReverbPreset studioReverbPreset, long j, boolean z, Theme theme) {
        this.$title = studioReverbPreset;
        this.$tint = j;
        this.$enabled = z;
        this.$icon = theme;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str;
        Unit unit = Unit.INSTANCE;
        Object obj4 = this.$icon;
        Object obj5 = this.$title;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                BoxScope PlainButton = (BoxScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton, "$this$PlainButton");
                if ((intValue & 17) != 16 || !composerImpl.getSkipping()) {
                    SongSelectionKt.m684BarLabelww6aTOc((String) obj5, (String) obj4, this.$enabled, this.$tint, composerImpl, 0, 0);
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
                    float f = 4;
                    Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(Modifier.Companion.$$INSTANCE, f, 10);
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                    Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(f), horizontal, composerImpl2, 54);
                    int i = composerImpl2.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, m91paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i))) {
                        Scale$$ExternalSyntheticOutline0.m(i, composerImpl2, i, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    StudioReverbPreset studioReverbPreset = (StudioReverbPreset) obj5;
                    String str2 = studioReverbPreset.name;
                    StudioReverbPreset studioReverbPreset2 = StudioReverbViewKt.defaults;
                    String str3 = "waveform";
                    switch (str2.hashCode()) {
                        case -1974575504:
                            if (str2.equals("Bright Plate")) {
                                str = "sun.max";
                                str3 = str;
                                break;
                            }
                            break;
                        case -1919505131:
                            if (str2.equals("Drum Room")) {
                                str = "music.note";
                                str3 = str;
                                break;
                            }
                            break;
                        case -1891404930:
                            if (str2.equals("Chamber")) {
                                str = "building.columns";
                                str3 = str;
                                break;
                            }
                            break;
                        case -1822047522:
                            if (str2.equals("Ambience")) {
                                str = "sparkles";
                                str3 = str;
                                break;
                            }
                            break;
                        case -1420693540:
                            if (str2.equals("Dark Space")) {
                                str = "moon.stars";
                                str3 = str;
                                break;
                            }
                            break;
                        case -1130678124:
                            if (str2.equals("Small Room")) {
                                str = "square";
                                str3 = str;
                                break;
                            }
                            break;
                        case -641443092:
                            if (str2.equals("Cathedral")) {
                                str = "building";
                                str3 = str;
                                break;
                            }
                            break;
                        case 63525607:
                            if (str2.equals("Arena")) {
                                str = "sportscourt";
                                str3 = str;
                                break;
                            }
                            break;
                        case 167738612:
                            if (str2.equals("Warm Hall")) {
                                str = "flame";
                                str3 = str;
                                break;
                            }
                            break;
                        case 237817396:
                            if (str2.equals("Infinite")) {
                                str = "infinity";
                                str3 = str;
                                break;
                            }
                            break;
                        case 789007883:
                            if (str2.equals("Vocal Booth")) {
                                str = "mic";
                                str3 = str;
                                break;
                            }
                            break;
                        case 801834347:
                            str2.equals("Vocal Plate");
                            break;
                        case 853652915:
                            if (str2.equals("Concert Hall")) {
                                str = "music.mic";
                                str3 = str;
                                break;
                            }
                            break;
                    }
                    long j = this.$tint;
                    Dimension.m657SFIcon_UE9MAk(str3, null, 20, j, null, composerImpl2, 384, 18);
                    boolean z = this.$enabled;
                    TextKt.m227Text4IGK_g(str2, null, j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(11, z ? FontWeight.SemiBold : FontWeight.Normal, false, composerImpl2, 4), composerImpl2, 0, 3120, 55290);
                    TextKt.m227Text4IGK_g(ErrorCode$EnumUnboxingLocalUtility.m$1(DspFormat.fixed(studioReverbPreset.decay, 1, false), " s"), null, z ? ColorKt.Color(Color.m319getRedimpl(j), Color.m318getGreenimpl(j), Color.m316getBlueimpl(j), 0.8f, Color.m317getColorSpaceimpl(j)) : ((Theme) obj4).textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(10, null, true, composerImpl2, 2), composerImpl2, 0, 3072, 57338);
                    composerImpl2.end(true);
                    break;
                } else {
                    composerImpl2.skipToGroupEnd();
                    break;
                }
                break;
        }
        return unit;
    }

    public SongSelectionKt$BarButton$1(String str, String str2, boolean z, long j) {
        this.$title = str;
        this.$icon = str2;
        this.$enabled = z;
        this.$tint = j;
    }
}
