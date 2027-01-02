package com.sonora.player.ui.browse;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.font.FontWeight;
import coil.ImageLoaders;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveSyncedFolder;
import com.sonora.player.ui.common.Theme;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class DuplicatesViewKt$BigButton$1 implements Function3 {
    public final /* synthetic */ long $foreground;
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object $symbol;
    public final /* synthetic */ Object $title;

    public DuplicatesViewKt$BigButton$1(long j, String str, String str2) {
        this.$symbol = str;
        this.$foreground = j;
        this.$title = str2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                BoxScope PlainButton = (BoxScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton, "$this$PlainButton");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 12, 13);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
                    int i = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4);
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
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i))) {
                        Scale$$ExternalSyntheticOutline0.m(i, composerImpl, i, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    String str3 = (String) this.$symbol;
                    long j = this.$foreground;
                    Dimension.m657SFIcon_UE9MAk(str3, null, 20, j, null, composerImpl, 384, 18);
                    OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(8));
                    TextKt.m227Text4IGK_g((String) this.$title, null, j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(16, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 0, 3120, 55290);
                    composerImpl.end(true);
                }
                break;
            default:
                RowScope SwipeToDeleteRow = (RowScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(SwipeToDeleteRow, "$this$SwipeToDeleteRow");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= composerImpl2.changed(SwipeToDeleteRow) ? 4 : 2;
                }
                if ((intValue2 & 19) == 18 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier m91paddingVpY3zN42 = OffsetKt.m91paddingVpY3zN4(SizeKt.m99heightInVpY3zN4$default(SwipeToDeleteRow.weight(companion, 1.0f, true), 44, 0.0f, 2), 16, 9);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl2, 48);
                    int i2 = composerImpl2.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, m91paddingVpY3zN42);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl2.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl2, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$12);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$13);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i2))) {
                        Scale$$ExternalSyntheticOutline0.m(i2, composerImpl2, i2, composeUiNode$Companion$SetModifier$14);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$15);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(24);
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int i3 = composerImpl2.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
                    Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl2, m107width3ABfNKs);
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl2.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$12);
                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$13);
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i3))) {
                        Scale$$ExternalSyntheticOutline0.m(i3, composerImpl2, i3, composeUiNode$Companion$SetModifier$14);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier3, composeUiNode$Companion$SetModifier$15);
                    Theme theme = (Theme) this.$symbol;
                    Dimension.m657SFIcon_UE9MAk("arrow.triangle.2.circlepath", null, 22, theme.accent, null, composerImpl2, 390, 18);
                    composerImpl2.end(true);
                    OffsetKt.Spacer(composerImpl2, SizeKt.m107width3ABfNKs(12));
                    Modifier weight = rowScopeInstance.weight(companion, 1.0f, true);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl2, 0);
                    int i4 = composerImpl2.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl2.currentCompositionLocalScope();
                    Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl2, weight);
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl2.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$12);
                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$13);
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i4))) {
                        Scale$$ExternalSyntheticOutline0.m(i4, composerImpl2, i4, composeUiNode$Companion$SetModifier$14);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier4, composeUiNode$Companion$SetModifier$15);
                    DriveSyncedFolder driveSyncedFolder = (DriveSyncedFolder) this.$title;
                    TextKt.m227Text4IGK_g(driveSyncedFolder.name, null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ImageLoaders.system(15, null, false, composerImpl2, 6), composerImpl2, 0, 3120, 55290);
                    OffsetKt.Spacer(composerImpl2, SizeKt.m97height3ABfNKs(companion, 2));
                    Long l = driveSyncedFolder.lastSynced;
                    String str4 = driveSyncedFolder.displayPath;
                    if (l != null) {
                        long longValue = (this.$foreground - l.longValue()) / 1000;
                        if (longValue < 5) {
                            str2 = "now";
                        } else if (longValue < 60) {
                            str2 = longValue + " seconds ago";
                        } else {
                            long j2 = 60;
                            long j3 = longValue / j2;
                            if (j3 >= 60) {
                                long j4 = j3 / j2;
                                if (j4 >= 24) {
                                    long j5 = j4 / 24;
                                    if (j5 == 1) {
                                        str2 = "yesterday";
                                    } else if (j5 < 7) {
                                        str2 = j5 + " days ago";
                                    } else {
                                        long j6 = j5 / 7;
                                        if (j5 >= 30) {
                                            long j7 = j5 / 30;
                                            if (j5 >= 365) {
                                                long j8 = j5 / 365;
                                                if (j8 == 1) {
                                                    str2 = "last year";
                                                } else {
                                                    str2 = j8 + " years ago";
                                                }
                                            } else if (j7 == 1) {
                                                str2 = "last month";
                                            } else {
                                                str2 = j7 + " months ago";
                                            }
                                        } else if (j6 == 1) {
                                            str2 = "last week";
                                        } else {
                                            str2 = j6 + " weeks ago";
                                        }
                                    }
                                } else if (j4 == 1) {
                                    str2 = "1 hour ago";
                                } else {
                                    str2 = j4 + " hours ago";
                                }
                            } else if (j3 == 1) {
                                str2 = "1 minute ago";
                            } else {
                                str2 = j3 + " minutes ago";
                            }
                        }
                        str = ErrorCode$EnumUnboxingLocalUtility.m(str4, " · synced ", str2);
                    } else {
                        str = str4;
                    }
                    TextKt.m227Text4IGK_g(str, null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ImageLoaders.system(11, null, false, composerImpl2, 6), composerImpl2, 0, 3120, 55290);
                    composerImpl2.end(true);
                    composerImpl2.end(true);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public DuplicatesViewKt$BigButton$1(Theme theme, DriveSyncedFolder driveSyncedFolder, long j) {
        this.$symbol = theme;
        this.$title = driveSyncedFolder;
        this.$foreground = j;
    }
}
