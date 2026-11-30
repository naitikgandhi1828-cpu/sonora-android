package androidx.compose.material3;

import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.Scale;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.layout.InsetsPaddingValues;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1;
import androidx.compose.material3.internal.MutableWindowInsets;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class ScaffoldKt$Scaffold$2 extends Lambda implements Function2 {
    public final /* synthetic */ Object $bottomBar;
    public final /* synthetic */ ComposableLambdaImpl $content;
    public final /* synthetic */ Object $floatingActionButton;
    public final /* synthetic */ int $floatingActionButtonPosition;
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object $safeInsets;
    public final /* synthetic */ Object $snackbarHost;
    public final /* synthetic */ Object $topBar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaffoldKt$Scaffold$2(int i, Function2 function2, ComposableLambdaImpl composableLambdaImpl, Function2 function22, Function2 function23, MutableWindowInsets mutableWindowInsets, Function2 function24) {
        super(2);
        this.$floatingActionButtonPosition = i;
        this.$topBar = function2;
        this.$content = composableLambdaImpl;
        this.$snackbarHost = function22;
        this.$floatingActionButton = function23;
        this.$safeInsets = mutableWindowInsets;
        this.$bottomBar = function24;
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Integer num;
        Object obj3;
        Object obj4;
        Object obj5;
        ArrayList arrayList;
        FabPlacement fabPlacement;
        Object obj6;
        Integer num2;
        int mo53roundToPx0680j_4;
        int bottom;
        Object obj7;
        Object obj8;
        int mo53roundToPx0680j_42;
        int mo53roundToPx0680j_43;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ScaffoldKt.m221access$ScaffoldLayoutFMILGgc(this.$floatingActionButtonPosition, (Function2) this.$topBar, this.$content, (Function2) this.$snackbarHost, (Function2) this.$floatingActionButton, (MutableWindowInsets) this.$safeInsets, (Function2) this.$bottomBar, composerImpl, 0);
                }
                return Unit.INSTANCE;
            case 1:
                ((Number) obj2).intValue();
                Scale.AnimatedContent((Transition) this.$topBar, (Modifier) this.$snackbarHost, (Function1) this.$floatingActionButton, (Alignment) this.$bottomBar, (Function1) this.$safeInsets, this.$content, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.$floatingActionButtonPosition | 1));
                return Unit.INSTANCE;
            case 2:
                ((Number) obj2).intValue();
                Scale.AnimatedVisibilityImpl((Transition) this.$topBar, (Lambda) this.$snackbarHost, (Modifier) this.$floatingActionButton, (EnterTransitionImpl) this.$bottomBar, (ExitTransitionImpl) this.$safeInsets, this.$content, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.$floatingActionButtonPosition | 1));
                return Unit.INSTANCE;
            case 3:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    WindowInsets windowInsets = (WindowInsets) this.$topBar;
                    SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) this.$snackbarHost;
                    InsetsPaddingValues insetsPaddingValues = new InsetsPaddingValues(windowInsets, subcomposeMeasureScope);
                    this.$content.invoke((Object) new PaddingValuesImpl(OffsetKt.calculateStartPadding(insetsPaddingValues, subcomposeMeasureScope.getLayoutDirection()), ((ArrayList) this.$floatingActionButton).isEmpty() ? insetsPaddingValues.mo85calculateTopPaddingD9Ej5fM() : subcomposeMeasureScope.mo56toDpu2uoSUM(this.$floatingActionButtonPosition), OffsetKt.calculateEndPadding(insetsPaddingValues, subcomposeMeasureScope.getLayoutDirection()), (((ArrayList) this.$bottomBar).isEmpty() || (num = (Integer) this.$safeInsets) == null) ? insetsPaddingValues.mo82calculateBottomPaddingD9Ej5fM() : subcomposeMeasureScope.mo56toDpu2uoSUM(num.intValue())), (Object) composerImpl2, (Object) 0);
                }
                return Unit.INSTANCE;
            default:
                final SubcomposeMeasureScope subcomposeMeasureScope2 = (SubcomposeMeasureScope) obj;
                long j = ((Constraints) obj2).value;
                final int m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(j);
                int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j);
                long m558copyZbe2FdA$default = Constraints.m558copyZbe2FdA$default(j, 0, 0, 0, 0, 10);
                List subcompose = subcomposeMeasureScope2.subcompose(ScaffoldLayoutContent.TopBar, (Function2) this.$topBar);
                final ArrayList arrayList2 = new ArrayList(subcompose.size());
                int size = subcompose.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(((Measurable) subcompose.get(i)).mo415measureBRTryo0(m558copyZbe2FdA$default));
                }
                if (arrayList2.isEmpty()) {
                    obj3 = null;
                } else {
                    obj3 = arrayList2.get(0);
                    int i2 = ((Placeable) obj3).height;
                    int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(arrayList2);
                    if (1 <= lastIndex) {
                        int i3 = 1;
                        while (true) {
                            Object obj9 = arrayList2.get(i3);
                            int i4 = ((Placeable) obj9).height;
                            if (i2 < i4) {
                                obj3 = obj9;
                                i2 = i4;
                            }
                            if (i3 != lastIndex) {
                                i3++;
                            }
                        }
                    }
                }
                Placeable placeable = (Placeable) obj3;
                int i5 = placeable != null ? placeable.height : 0;
                List subcompose2 = subcomposeMeasureScope2.subcompose(ScaffoldLayoutContent.Snackbar, (Function2) this.$snackbarHost);
                ArrayList arrayList3 = new ArrayList(subcompose2.size());
                int size2 = subcompose2.size();
                int i6 = 0;
                while (true) {
                    WindowInsets windowInsets2 = (WindowInsets) this.$safeInsets;
                    if (i6 >= size2) {
                        final int i7 = m564getMaxHeightimpl;
                        if (arrayList3.isEmpty()) {
                            obj4 = null;
                        } else {
                            obj4 = arrayList3.get(0);
                            int i8 = ((Placeable) obj4).height;
                            int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(arrayList3);
                            if (1 <= lastIndex2) {
                                Object obj10 = obj4;
                                int i9 = i8;
                                int i10 = 1;
                                while (true) {
                                    Object obj11 = arrayList3.get(i10);
                                    int i11 = ((Placeable) obj11).height;
                                    if (i9 < i11) {
                                        obj10 = obj11;
                                        i9 = i11;
                                    }
                                    if (i10 != lastIndex2) {
                                        i10++;
                                    } else {
                                        obj4 = obj10;
                                    }
                                }
                            }
                        }
                        Placeable placeable2 = (Placeable) obj4;
                        int i12 = placeable2 != null ? placeable2.height : 0;
                        if (arrayList3.isEmpty()) {
                            obj5 = null;
                        } else {
                            obj5 = arrayList3.get(0);
                            int i13 = ((Placeable) obj5).width;
                            int lastIndex3 = CollectionsKt__CollectionsKt.getLastIndex(arrayList3);
                            if (1 <= lastIndex3) {
                                Object obj12 = obj5;
                                int i14 = i13;
                                int i15 = 1;
                                while (true) {
                                    Object obj13 = arrayList3.get(i15);
                                    int i16 = ((Placeable) obj13).width;
                                    if (i14 < i16) {
                                        obj12 = obj13;
                                        i14 = i16;
                                    }
                                    if (i15 != lastIndex3) {
                                        i15++;
                                    } else {
                                        obj5 = obj12;
                                    }
                                }
                            }
                        }
                        Placeable placeable3 = (Placeable) obj5;
                        int i17 = placeable3 != null ? placeable3.width : 0;
                        List subcompose3 = subcomposeMeasureScope2.subcompose(ScaffoldLayoutContent.Fab, (Function2) this.$floatingActionButton);
                        ArrayList arrayList4 = new ArrayList(subcompose3.size());
                        int size3 = subcompose3.size();
                        int i18 = 0;
                        while (i18 < size3) {
                            List list = subcompose3;
                            int i19 = size3;
                            ArrayList arrayList5 = arrayList3;
                            Placeable mo415measureBRTryo0 = ((Measurable) subcompose3.get(i18)).mo415measureBRTryo0(MathKt.m722offsetNN6EwU((-windowInsets2.getLeft(subcomposeMeasureScope2, subcomposeMeasureScope2.getLayoutDirection())) - windowInsets2.getRight(subcomposeMeasureScope2, subcomposeMeasureScope2.getLayoutDirection()), -windowInsets2.getBottom(subcomposeMeasureScope2), m558copyZbe2FdA$default));
                            if (mo415measureBRTryo0.height == 0 || mo415measureBRTryo0.width == 0) {
                                mo415measureBRTryo0 = null;
                            }
                            if (mo415measureBRTryo0 != null) {
                                arrayList4.add(mo415measureBRTryo0);
                            }
                            i18++;
                            subcompose3 = list;
                            size3 = i19;
                            arrayList3 = arrayList5;
                        }
                        final ArrayList arrayList6 = arrayList3;
                        boolean isEmpty = arrayList4.isEmpty();
                        int i20 = this.$floatingActionButtonPosition;
                        if (isEmpty) {
                            arrayList = arrayList4;
                            fabPlacement = null;
                        } else {
                            if (arrayList4.isEmpty()) {
                                obj7 = null;
                            } else {
                                obj7 = arrayList4.get(0);
                                int i21 = ((Placeable) obj7).width;
                                int lastIndex4 = CollectionsKt__CollectionsKt.getLastIndex(arrayList4);
                                if (1 <= lastIndex4) {
                                    int i22 = i21;
                                    int i23 = 1;
                                    while (true) {
                                        Object obj14 = arrayList4.get(i23);
                                        Object obj15 = obj7;
                                        int i24 = ((Placeable) obj14).width;
                                        if (i22 < i24) {
                                            i22 = i24;
                                            obj7 = obj14;
                                        } else {
                                            obj7 = obj15;
                                        }
                                        if (i23 != lastIndex4) {
                                            i23++;
                                        }
                                    }
                                }
                            }
                            Intrinsics.checkNotNull(obj7);
                            int i25 = ((Placeable) obj7).width;
                            if (arrayList4.isEmpty()) {
                                arrayList = arrayList4;
                                obj8 = null;
                            } else {
                                obj8 = arrayList4.get(0);
                                int i26 = ((Placeable) obj8).height;
                                int lastIndex5 = CollectionsKt__CollectionsKt.getLastIndex(arrayList4);
                                if (1 <= lastIndex5) {
                                    int i27 = 1;
                                    Object obj16 = obj8;
                                    int i28 = i26;
                                    while (true) {
                                        Object obj17 = arrayList4.get(i27);
                                        arrayList = arrayList4;
                                        int i29 = ((Placeable) obj17).height;
                                        if (i28 < i29) {
                                            i28 = i29;
                                            obj16 = obj17;
                                        }
                                        if (i27 != lastIndex5) {
                                            i27++;
                                            arrayList4 = arrayList;
                                        } else {
                                            obj8 = obj16;
                                        }
                                    }
                                } else {
                                    arrayList = arrayList4;
                                }
                            }
                            Intrinsics.checkNotNull(obj8);
                            int i30 = ((Placeable) obj8).height;
                            boolean z = i20 == 0;
                            LayoutDirection layoutDirection = LayoutDirection.Ltr;
                            if (!z) {
                                if (i20 != 2 && i20 != 3) {
                                    mo53roundToPx0680j_42 = (m565getMaxWidthimpl - i25) / 2;
                                } else if (subcomposeMeasureScope2.getLayoutDirection() == layoutDirection) {
                                    mo53roundToPx0680j_43 = subcomposeMeasureScope2.mo53roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                    mo53roundToPx0680j_42 = (m565getMaxWidthimpl - mo53roundToPx0680j_43) - i25;
                                } else {
                                    mo53roundToPx0680j_42 = subcomposeMeasureScope2.mo53roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                }
                                fabPlacement = new FabPlacement(mo53roundToPx0680j_42, i30);
                            } else if (subcomposeMeasureScope2.getLayoutDirection() == layoutDirection) {
                                mo53roundToPx0680j_42 = subcomposeMeasureScope2.mo53roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                fabPlacement = new FabPlacement(mo53roundToPx0680j_42, i30);
                            } else {
                                mo53roundToPx0680j_43 = subcomposeMeasureScope2.mo53roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                mo53roundToPx0680j_42 = (m565getMaxWidthimpl - mo53roundToPx0680j_43) - i25;
                                fabPlacement = new FabPlacement(mo53roundToPx0680j_42, i30);
                            }
                        }
                        final int i31 = i17;
                        List subcompose4 = subcomposeMeasureScope2.subcompose(ScaffoldLayoutContent.BottomBar, new ComposableLambdaImpl(-2146438447, new MenuKt$DropdownMenuItemContent$1$1.AnonymousClass1(4, (Function2) this.$bottomBar), true));
                        final ArrayList arrayList7 = new ArrayList(subcompose4.size());
                        int size4 = subcompose4.size();
                        for (int i32 = 0; i32 < size4; i32++) {
                            arrayList7.add(((Measurable) subcompose4.get(i32)).mo415measureBRTryo0(m558copyZbe2FdA$default));
                        }
                        if (arrayList7.isEmpty()) {
                            obj6 = null;
                        } else {
                            obj6 = arrayList7.get(0);
                            int i33 = ((Placeable) obj6).height;
                            int lastIndex6 = CollectionsKt__CollectionsKt.getLastIndex(arrayList7);
                            int i34 = 1;
                            if (1 <= lastIndex6) {
                                while (true) {
                                    Object obj18 = arrayList7.get(i34);
                                    Object obj19 = obj6;
                                    int i35 = ((Placeable) obj18).height;
                                    if (i33 < i35) {
                                        i33 = i35;
                                        obj6 = obj18;
                                    } else {
                                        obj6 = obj19;
                                    }
                                    if (i34 != lastIndex6) {
                                        i34++;
                                    }
                                }
                            }
                        }
                        Placeable placeable4 = (Placeable) obj6;
                        Integer valueOf = placeable4 != null ? Integer.valueOf(placeable4.height) : null;
                        if (fabPlacement != null) {
                            int i36 = fabPlacement.height;
                            if (valueOf == null || i20 == 3) {
                                mo53roundToPx0680j_4 = subcomposeMeasureScope2.mo53roundToPx0680j_4(ScaffoldKt.FabSpacing) + i36;
                                bottom = windowInsets2.getBottom(subcomposeMeasureScope2);
                            } else {
                                mo53roundToPx0680j_4 = valueOf.intValue() + i36;
                                bottom = subcomposeMeasureScope2.mo53roundToPx0680j_4(ScaffoldKt.FabSpacing);
                            }
                            num2 = Integer.valueOf(bottom + mo53roundToPx0680j_4);
                        } else {
                            num2 = null;
                        }
                        int intValue = i12 != 0 ? i12 + (num2 != null ? num2.intValue() : valueOf != null ? valueOf.intValue() : windowInsets2.getBottom(subcomposeMeasureScope2)) : 0;
                        final FabPlacement fabPlacement2 = fabPlacement;
                        List subcompose5 = subcomposeMeasureScope2.subcompose(ScaffoldLayoutContent.MainContent, new ComposableLambdaImpl(-1213360416, new ScaffoldKt$Scaffold$2((WindowInsets) this.$safeInsets, subcomposeMeasureScope2, arrayList2, i5, arrayList7, valueOf, this.$content), true));
                        final ArrayList arrayList8 = new ArrayList(subcompose5.size());
                        int size5 = subcompose5.size();
                        for (int i37 = 0; i37 < size5; i37++) {
                            arrayList8.add(((Measurable) subcompose5.get(i37)).mo415measureBRTryo0(m558copyZbe2FdA$default));
                        }
                        final WindowInsets windowInsets3 = (WindowInsets) this.$safeInsets;
                        final int i38 = intValue;
                        final ArrayList arrayList9 = arrayList;
                        final Integer num3 = valueOf;
                        final Integer num4 = num2;
                        return subcomposeMeasureScope2.layout$1(m565getMaxWidthimpl, i7, EmptyMap.INSTANCE, new Function1() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj20) {
                                int i39;
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj20;
                                ArrayList arrayList10 = arrayList8;
                                int size6 = arrayList10.size();
                                for (int i40 = 0; i40 < size6; i40++) {
                                    Placeable.PlacementScope.place$default(placementScope, (Placeable) arrayList10.get(i40), 0, 0);
                                }
                                ArrayList arrayList11 = arrayList2;
                                int size7 = arrayList11.size();
                                for (int i41 = 0; i41 < size7; i41++) {
                                    Placeable.PlacementScope.place$default(placementScope, (Placeable) arrayList11.get(i41), 0, 0);
                                }
                                ArrayList arrayList12 = arrayList6;
                                int size8 = arrayList12.size();
                                int i42 = 0;
                                while (true) {
                                    i39 = i7;
                                    if (i42 >= size8) {
                                        break;
                                    }
                                    Placeable placeable5 = (Placeable) arrayList12.get(i42);
                                    int i43 = (m565getMaxWidthimpl - i31) / 2;
                                    SubcomposeMeasureScope subcomposeMeasureScope3 = subcomposeMeasureScope2;
                                    Placeable.PlacementScope.place$default(placementScope, placeable5, windowInsets3.getLeft(subcomposeMeasureScope3, subcomposeMeasureScope3.getLayoutDirection()) + i43, i39 - i38);
                                    i42++;
                                }
                                ArrayList arrayList13 = arrayList7;
                                int size9 = arrayList13.size();
                                for (int i44 = 0; i44 < size9; i44++) {
                                    Placeable placeable6 = (Placeable) arrayList13.get(i44);
                                    Integer num5 = num3;
                                    Placeable.PlacementScope.place$default(placementScope, placeable6, 0, i39 - (num5 != null ? num5.intValue() : 0));
                                }
                                FabPlacement fabPlacement3 = fabPlacement2;
                                if (fabPlacement3 != null) {
                                    ArrayList arrayList14 = arrayList9;
                                    int size10 = arrayList14.size();
                                    for (int i45 = 0; i45 < size10; i45++) {
                                        Placeable placeable7 = (Placeable) arrayList14.get(i45);
                                        Integer num6 = num4;
                                        Intrinsics.checkNotNull(num6);
                                        Placeable.PlacementScope.place$default(placementScope, placeable7, fabPlacement3.left, i39 - num6.intValue());
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    arrayList3.add(((Measurable) subcompose2.get(i6)).mo415measureBRTryo0(MathKt.m722offsetNN6EwU((-windowInsets2.getLeft(subcomposeMeasureScope2, subcomposeMeasureScope2.getLayoutDirection())) - windowInsets2.getRight(subcomposeMeasureScope2, subcomposeMeasureScope2.getLayoutDirection()), -windowInsets2.getBottom(subcomposeMeasureScope2), m558copyZbe2FdA$default)));
                    i6++;
                    m564getMaxHeightimpl = m564getMaxHeightimpl;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaffoldKt$Scaffold$2(Transition transition, Modifier modifier, Function1 function1, Alignment alignment, Function1 function12, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.$topBar = transition;
        this.$snackbarHost = modifier;
        this.$floatingActionButton = function1;
        this.$bottomBar = alignment;
        this.$safeInsets = function12;
        this.$content = composableLambdaImpl;
        this.$floatingActionButtonPosition = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ScaffoldKt$Scaffold$2(Transition transition, Function1 function1, Modifier modifier, EnterTransitionImpl enterTransitionImpl, ExitTransitionImpl exitTransitionImpl, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.$topBar = transition;
        this.$snackbarHost = (Lambda) function1;
        this.$floatingActionButton = modifier;
        this.$bottomBar = enterTransitionImpl;
        this.$safeInsets = exitTransitionImpl;
        this.$content = composableLambdaImpl;
        this.$floatingActionButtonPosition = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaffoldKt$Scaffold$2(WindowInsets windowInsets, SubcomposeMeasureScope subcomposeMeasureScope, ArrayList arrayList, int i, ArrayList arrayList2, Integer num, ComposableLambdaImpl composableLambdaImpl) {
        super(2);
        this.$topBar = windowInsets;
        this.$snackbarHost = subcomposeMeasureScope;
        this.$floatingActionButton = arrayList;
        this.$floatingActionButtonPosition = i;
        this.$bottomBar = arrayList2;
        this.$safeInsets = num;
        this.$content = composableLambdaImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaffoldKt$Scaffold$2(Function2 function2, Function2 function22, Function2 function23, int i, WindowInsets windowInsets, Function2 function24, ComposableLambdaImpl composableLambdaImpl) {
        super(2);
        this.$topBar = function2;
        this.$snackbarHost = function22;
        this.$floatingActionButton = function23;
        this.$floatingActionButtonPosition = i;
        this.$safeInsets = windowInsets;
        this.$bottomBar = function24;
        this.$content = composableLambdaImpl;
    }
}
