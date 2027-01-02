package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SnapSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.material3.tokens.CheckboxTokens;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.state.ToggleableState;
import coil.network.HttpException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public abstract class CheckboxKt {
    public static final float CheckboxDefaultPadding;
    public static final float CheckboxSize = 20;
    public static final float RadiusSize;
    public static final float StrokeWidth;

    static {
        float f = 2;
        CheckboxDefaultPadding = f;
        StrokeWidth = f;
        RadiusSize = f;
    }

    public static final void Checkbox(final boolean z, Modifier modifier, boolean z2, final CheckboxColors checkboxColors, MutableInteractionSourceImpl mutableInteractionSourceImpl, ComposerImpl composerImpl, final int i) {
        int i2;
        Modifier modifier2;
        MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        boolean z3;
        final Modifier modifier3;
        final boolean z4;
        final MutableInteractionSourceImpl mutableInteractionSourceImpl3;
        composerImpl.startRestartGroup(-1406741137);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(null) ? 32 : 16;
        }
        int i3 = i2 | 3456;
        if ((i & 24576) == 0) {
            i3 |= composerImpl.changed(checkboxColors) ? 16384 : 8192;
        }
        int i4 = i3 | 196608;
        if ((74899 & i4) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier3 = modifier;
            z4 = z2;
            mutableInteractionSourceImpl3 = mutableInteractionSourceImpl;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                modifier2 = Modifier.Companion.$$INSTANCE;
                mutableInteractionSourceImpl2 = null;
                z3 = true;
            } else {
                composerImpl.skipToGroupEnd();
                modifier2 = modifier;
                z3 = z2;
                mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
            }
            composerImpl.endDefaults();
            ToggleableState toggleableState = z ? ToggleableState.On : ToggleableState.Off;
            composerImpl.startReplaceGroup(1046936362);
            composerImpl.end(false);
            TriStateCheckbox(toggleableState, null, modifier2, z3, checkboxColors, mutableInteractionSourceImpl2, composerImpl, i4 & 524160);
            modifier3 = modifier2;
            z4 = z3;
            mutableInteractionSourceImpl3 = mutableInteractionSourceImpl2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    Modifier modifier4 = modifier3;
                    boolean z5 = z4;
                    CheckboxKt.Checkbox(z, modifier4, z5, checkboxColors, mutableInteractionSourceImpl3, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x013d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f0  */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CheckboxImpl(final boolean z, final ToggleableState toggleableState, final Modifier modifier, final CheckboxColors checkboxColors, ComposerImpl composerImpl, final int i) {
        int i2;
        float f;
        int ordinal;
        float f2;
        Object initialState;
        ToggleableState toggleableState2;
        FiniteAnimationSpec spring$default;
        int ordinal2;
        float f3;
        int ordinal3;
        float f4;
        Object rememberedValue;
        Object obj;
        long j;
        State state;
        ToggleableState toggleableState3;
        ?? r15;
        Object rememberUpdatedState;
        long j2;
        Object obj2;
        Object rememberUpdatedState2;
        boolean changed;
        Object rememberedValue2;
        composerImpl.startRestartGroup(2007131616);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(toggleableState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(checkboxColors) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Transition updateTransition = TransitionKt.updateTransition(toggleableState, null, composerImpl, (i2 >> 3) & 14, 2);
            TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
            ToggleableState toggleableState4 = (ToggleableState) updateTransition.getCurrentState();
            composerImpl.startReplaceGroup(1800065638);
            int ordinal4 = toggleableState4.ordinal();
            if (ordinal4 != 0) {
                if (ordinal4 == 1) {
                    f = 0.0f;
                    composerImpl.end(false);
                    Float valueOf = Float.valueOf(f);
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = updateTransition.targetState$delegate;
                    ToggleableState toggleableState5 = (ToggleableState) parcelableSnapshotMutableState.getValue();
                    composerImpl.startReplaceGroup(1800065638);
                    ordinal = toggleableState5.ordinal();
                    if (ordinal != 0) {
                        if (ordinal == 1) {
                            f2 = 0.0f;
                            composerImpl.end(false);
                            Float valueOf2 = Float.valueOf(f2);
                            Transition.Segment segment = updateTransition.getSegment();
                            composerImpl.startReplaceGroup(1373301606);
                            initialState = segment.getInitialState();
                            toggleableState2 = ToggleableState.Off;
                            if (initialState == toggleableState2) {
                                spring$default = AnimatableKt.tween$default(100, 0, null, 6);
                            } else if (segment.getTargetState() == toggleableState2) {
                                spring$default = new SnapSpec(100);
                            } else {
                                spring$default = AnimatableKt.spring$default(0.0f, 0.0f, null, 7);
                                composerImpl.end(false);
                                Transition.TransitionAnimationState createTransitionAnimation = TransitionKt.createTransitionAnimation(updateTransition, valueOf, valueOf2, spring$default, composerImpl);
                                ToggleableState toggleableState6 = (ToggleableState) updateTransition.getCurrentState();
                                composerImpl.startReplaceGroup(-1426969489);
                                ordinal2 = toggleableState6.ordinal();
                                if (ordinal2 != 0 || ordinal2 == 1) {
                                    f3 = 0.0f;
                                } else {
                                    if (ordinal2 != 2) {
                                        throw new HttpException();
                                    }
                                    f3 = 1.0f;
                                }
                                composerImpl.end(false);
                                Float valueOf3 = Float.valueOf(f3);
                                ToggleableState toggleableState7 = (ToggleableState) parcelableSnapshotMutableState.getValue();
                                composerImpl.startReplaceGroup(-1426969489);
                                ordinal3 = toggleableState7.ordinal();
                                if (ordinal3 != 0 && ordinal3 != 1) {
                                    if (ordinal3 == 2) {
                                        throw new HttpException();
                                    }
                                    f4 = 1.0f;
                                    composerImpl.end(false);
                                    Float valueOf4 = Float.valueOf(f4);
                                    Transition.Segment segment2 = updateTransition.getSegment();
                                    composerImpl.startReplaceGroup(-1324481169);
                                    FiniteAnimationSpec snapSpec = segment2.getInitialState() == toggleableState2 ? new SnapSpec(0) : segment2.getTargetState() == toggleableState2 ? new SnapSpec(100) : AnimatableKt.tween$default(100, 0, null, 6);
                                    composerImpl.end(false);
                                    Transition.TransitionAnimationState createTransitionAnimation2 = TransitionKt.createTransitionAnimation(updateTransition, valueOf3, valueOf4, snapSpec, composerImpl);
                                    rememberedValue = composerImpl.rememberedValue();
                                    obj = Composer$Companion.Empty;
                                    if (rememberedValue == obj) {
                                        rememberedValue = new CheckDrawingCache();
                                        composerImpl.updateRememberedValue(rememberedValue);
                                    }
                                    CheckDrawingCache checkDrawingCache = (CheckDrawingCache) rememberedValue;
                                    State m17animateColorAsStateeuL9pac = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(toggleableState == toggleableState2 ? checkboxColors.uncheckedCheckmarkColor : checkboxColors.checkedCheckmarkColor, AnimatableKt.tween$default(toggleableState != toggleableState2 ? 50 : 100, 0, null, 6), null, composerImpl, 0, 12);
                                    if (z) {
                                        int ordinal5 = toggleableState.ordinal();
                                        if (ordinal5 != 0) {
                                            if (ordinal5 == 1) {
                                                j = checkboxColors.uncheckedBoxColor;
                                            } else if (ordinal5 != 2) {
                                                throw new HttpException();
                                            }
                                        }
                                        j = checkboxColors.checkedBoxColor;
                                    } else {
                                        int ordinal6 = toggleableState.ordinal();
                                        if (ordinal6 == 0) {
                                            j = checkboxColors.disabledCheckedBoxColor;
                                        } else if (ordinal6 == 1) {
                                            j = checkboxColors.disabledUncheckedBoxColor;
                                        } else {
                                            if (ordinal6 != 2) {
                                                throw new HttpException();
                                            }
                                            j = checkboxColors.disabledIndeterminateBoxColor;
                                        }
                                    }
                                    if (z) {
                                        composerImpl.startReplaceGroup(-392211906);
                                        r15 = 0;
                                        toggleableState3 = toggleableState2;
                                        state = m17animateColorAsStateeuL9pac;
                                        rememberUpdatedState = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j, AnimatableKt.tween$default(toggleableState == toggleableState2 ? 100 : 50, 0, null, 6), null, composerImpl, 0, 12);
                                        composerImpl.end(false);
                                    } else {
                                        state = m17animateColorAsStateeuL9pac;
                                        toggleableState3 = toggleableState2;
                                        r15 = 0;
                                        composerImpl.startReplaceGroup(-392031362);
                                        rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(new Color(j), composerImpl);
                                        composerImpl.end(false);
                                    }
                                    Object obj3 = rememberUpdatedState;
                                    if (z) {
                                        int ordinal7 = toggleableState.ordinal();
                                        if (ordinal7 != 0) {
                                            if (ordinal7 == 1) {
                                                j2 = checkboxColors.uncheckedBorderColor;
                                            } else if (ordinal7 != 2) {
                                                throw new HttpException();
                                            }
                                        }
                                        j2 = checkboxColors.checkedBorderColor;
                                    } else {
                                        int ordinal8 = toggleableState.ordinal();
                                        if (ordinal8 == 0) {
                                            j2 = checkboxColors.disabledBorderColor;
                                        } else if (ordinal8 == 1) {
                                            j2 = checkboxColors.disabledUncheckedBorderColor;
                                        } else {
                                            if (ordinal8 != 2) {
                                                throw new HttpException();
                                            }
                                            j2 = checkboxColors.disabledIndeterminateBorderColor;
                                        }
                                    }
                                    if (z) {
                                        composerImpl.startReplaceGroup(-1725816497);
                                        obj2 = obj3;
                                        rememberUpdatedState2 = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j2, AnimatableKt.tween$default(toggleableState == toggleableState3 ? 100 : 50, r15, null, 6), null, composerImpl, 0, 12);
                                        composerImpl.end(r15);
                                    } else {
                                        obj2 = obj3;
                                        composerImpl.startReplaceGroup(-1725635953);
                                        rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState(new Color(j2), composerImpl);
                                        composerImpl.end(r15);
                                    }
                                    Modifier m100requiredSize3ABfNKs = SizeKt.m100requiredSize3ABfNKs(SizeKt.wrapContentSize$default(modifier), CheckboxSize);
                                    Object obj4 = obj2;
                                    State state2 = state;
                                    changed = composerImpl.changed(obj4) | composerImpl.changed(rememberUpdatedState2) | composerImpl.changed(state2) | composerImpl.changed(createTransitionAnimation) | composerImpl.changed(createTransitionAnimation2);
                                    rememberedValue2 = composerImpl.rememberedValue();
                                    if (!changed || rememberedValue2 == obj) {
                                        rememberedValue2 = new CheckboxKt$CheckboxImpl$1$1(obj4, rememberUpdatedState2, state2, createTransitionAnimation, createTransitionAnimation2, checkDrawingCache, 0);
                                        composerImpl.updateRememberedValue(rememberedValue2);
                                    }
                                    ImageKt.Canvas(m100requiredSize3ABfNKs, (Function1) rememberedValue2, composerImpl, r15);
                                }
                                f4 = 0.0f;
                                composerImpl.end(false);
                                Float valueOf42 = Float.valueOf(f4);
                                Transition.Segment segment22 = updateTransition.getSegment();
                                composerImpl.startReplaceGroup(-1324481169);
                                if (segment22.getInitialState() == toggleableState2) {
                                }
                                composerImpl.end(false);
                                Transition.TransitionAnimationState createTransitionAnimation22 = TransitionKt.createTransitionAnimation(updateTransition, valueOf3, valueOf42, snapSpec, composerImpl);
                                rememberedValue = composerImpl.rememberedValue();
                                obj = Composer$Companion.Empty;
                                if (rememberedValue == obj) {
                                }
                                CheckDrawingCache checkDrawingCache2 = (CheckDrawingCache) rememberedValue;
                                State m17animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(toggleableState == toggleableState2 ? checkboxColors.uncheckedCheckmarkColor : checkboxColors.checkedCheckmarkColor, AnimatableKt.tween$default(toggleableState != toggleableState2 ? 50 : 100, 0, null, 6), null, composerImpl, 0, 12);
                                if (z) {
                                }
                                if (z) {
                                }
                                Object obj32 = rememberUpdatedState;
                                if (z) {
                                }
                                if (z) {
                                }
                                Modifier m100requiredSize3ABfNKs2 = SizeKt.m100requiredSize3ABfNKs(SizeKt.wrapContentSize$default(modifier), CheckboxSize);
                                Object obj42 = obj2;
                                State state22 = state;
                                changed = composerImpl.changed(obj42) | composerImpl.changed(rememberUpdatedState2) | composerImpl.changed(state22) | composerImpl.changed(createTransitionAnimation) | composerImpl.changed(createTransitionAnimation22);
                                rememberedValue2 = composerImpl.rememberedValue();
                                if (!changed) {
                                }
                                rememberedValue2 = new CheckboxKt$CheckboxImpl$1$1(obj42, rememberUpdatedState2, state22, createTransitionAnimation, createTransitionAnimation22, checkDrawingCache2, 0);
                                composerImpl.updateRememberedValue(rememberedValue2);
                                ImageKt.Canvas(m100requiredSize3ABfNKs2, (Function1) rememberedValue2, composerImpl, r15);
                            }
                            composerImpl.end(false);
                            Transition.TransitionAnimationState createTransitionAnimation3 = TransitionKt.createTransitionAnimation(updateTransition, valueOf, valueOf2, spring$default, composerImpl);
                            ToggleableState toggleableState62 = (ToggleableState) updateTransition.getCurrentState();
                            composerImpl.startReplaceGroup(-1426969489);
                            ordinal2 = toggleableState62.ordinal();
                            if (ordinal2 != 0) {
                            }
                            f3 = 0.0f;
                            composerImpl.end(false);
                            Float valueOf32 = Float.valueOf(f3);
                            ToggleableState toggleableState72 = (ToggleableState) parcelableSnapshotMutableState.getValue();
                            composerImpl.startReplaceGroup(-1426969489);
                            ordinal3 = toggleableState72.ordinal();
                            if (ordinal3 != 0) {
                                if (ordinal3 == 2) {
                                }
                            }
                            f4 = 0.0f;
                            composerImpl.end(false);
                            Float valueOf422 = Float.valueOf(f4);
                            Transition.Segment segment222 = updateTransition.getSegment();
                            composerImpl.startReplaceGroup(-1324481169);
                            if (segment222.getInitialState() == toggleableState2) {
                            }
                            composerImpl.end(false);
                            Transition.TransitionAnimationState createTransitionAnimation222 = TransitionKt.createTransitionAnimation(updateTransition, valueOf32, valueOf422, snapSpec, composerImpl);
                            rememberedValue = composerImpl.rememberedValue();
                            obj = Composer$Companion.Empty;
                            if (rememberedValue == obj) {
                            }
                            CheckDrawingCache checkDrawingCache22 = (CheckDrawingCache) rememberedValue;
                            State m17animateColorAsStateeuL9pac22 = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(toggleableState == toggleableState2 ? checkboxColors.uncheckedCheckmarkColor : checkboxColors.checkedCheckmarkColor, AnimatableKt.tween$default(toggleableState != toggleableState2 ? 50 : 100, 0, null, 6), null, composerImpl, 0, 12);
                            if (z) {
                            }
                            if (z) {
                            }
                            Object obj322 = rememberUpdatedState;
                            if (z) {
                            }
                            if (z) {
                            }
                            Modifier m100requiredSize3ABfNKs22 = SizeKt.m100requiredSize3ABfNKs(SizeKt.wrapContentSize$default(modifier), CheckboxSize);
                            Object obj422 = obj2;
                            State state222 = state;
                            changed = composerImpl.changed(obj422) | composerImpl.changed(rememberUpdatedState2) | composerImpl.changed(state222) | composerImpl.changed(createTransitionAnimation3) | composerImpl.changed(createTransitionAnimation222);
                            rememberedValue2 = composerImpl.rememberedValue();
                            if (!changed) {
                            }
                            rememberedValue2 = new CheckboxKt$CheckboxImpl$1$1(obj422, rememberUpdatedState2, state222, createTransitionAnimation3, createTransitionAnimation222, checkDrawingCache22, 0);
                            composerImpl.updateRememberedValue(rememberedValue2);
                            ImageKt.Canvas(m100requiredSize3ABfNKs22, (Function1) rememberedValue2, composerImpl, r15);
                        } else if (ordinal != 2) {
                            throw new HttpException();
                        }
                    }
                    f2 = 1.0f;
                    composerImpl.end(false);
                    Float valueOf22 = Float.valueOf(f2);
                    Transition.Segment segment3 = updateTransition.getSegment();
                    composerImpl.startReplaceGroup(1373301606);
                    initialState = segment3.getInitialState();
                    toggleableState2 = ToggleableState.Off;
                    if (initialState == toggleableState2) {
                    }
                    composerImpl.end(false);
                    Transition.TransitionAnimationState createTransitionAnimation32 = TransitionKt.createTransitionAnimation(updateTransition, valueOf, valueOf22, spring$default, composerImpl);
                    ToggleableState toggleableState622 = (ToggleableState) updateTransition.getCurrentState();
                    composerImpl.startReplaceGroup(-1426969489);
                    ordinal2 = toggleableState622.ordinal();
                    if (ordinal2 != 0) {
                    }
                    f3 = 0.0f;
                    composerImpl.end(false);
                    Float valueOf322 = Float.valueOf(f3);
                    ToggleableState toggleableState722 = (ToggleableState) parcelableSnapshotMutableState.getValue();
                    composerImpl.startReplaceGroup(-1426969489);
                    ordinal3 = toggleableState722.ordinal();
                    if (ordinal3 != 0) {
                    }
                    f4 = 0.0f;
                    composerImpl.end(false);
                    Float valueOf4222 = Float.valueOf(f4);
                    Transition.Segment segment2222 = updateTransition.getSegment();
                    composerImpl.startReplaceGroup(-1324481169);
                    if (segment2222.getInitialState() == toggleableState2) {
                    }
                    composerImpl.end(false);
                    Transition.TransitionAnimationState createTransitionAnimation2222 = TransitionKt.createTransitionAnimation(updateTransition, valueOf322, valueOf4222, snapSpec, composerImpl);
                    rememberedValue = composerImpl.rememberedValue();
                    obj = Composer$Companion.Empty;
                    if (rememberedValue == obj) {
                    }
                    CheckDrawingCache checkDrawingCache222 = (CheckDrawingCache) rememberedValue;
                    State m17animateColorAsStateeuL9pac222 = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(toggleableState == toggleableState2 ? checkboxColors.uncheckedCheckmarkColor : checkboxColors.checkedCheckmarkColor, AnimatableKt.tween$default(toggleableState != toggleableState2 ? 50 : 100, 0, null, 6), null, composerImpl, 0, 12);
                    if (z) {
                    }
                    if (z) {
                    }
                    Object obj3222 = rememberUpdatedState;
                    if (z) {
                    }
                    if (z) {
                    }
                    Modifier m100requiredSize3ABfNKs222 = SizeKt.m100requiredSize3ABfNKs(SizeKt.wrapContentSize$default(modifier), CheckboxSize);
                    Object obj4222 = obj2;
                    State state2222 = state;
                    changed = composerImpl.changed(obj4222) | composerImpl.changed(rememberUpdatedState2) | composerImpl.changed(state2222) | composerImpl.changed(createTransitionAnimation32) | composerImpl.changed(createTransitionAnimation2222);
                    rememberedValue2 = composerImpl.rememberedValue();
                    if (!changed) {
                    }
                    rememberedValue2 = new CheckboxKt$CheckboxImpl$1$1(obj4222, rememberUpdatedState2, state2222, createTransitionAnimation32, createTransitionAnimation2222, checkDrawingCache222, 0);
                    composerImpl.updateRememberedValue(rememberedValue2);
                    ImageKt.Canvas(m100requiredSize3ABfNKs222, (Function1) rememberedValue2, composerImpl, r15);
                } else if (ordinal4 != 2) {
                    throw new HttpException();
                }
            }
            f = 1.0f;
            composerImpl.end(false);
            Float valueOf5 = Float.valueOf(f);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = updateTransition.targetState$delegate;
            ToggleableState toggleableState52 = (ToggleableState) parcelableSnapshotMutableState2.getValue();
            composerImpl.startReplaceGroup(1800065638);
            ordinal = toggleableState52.ordinal();
            if (ordinal != 0) {
            }
            f2 = 1.0f;
            composerImpl.end(false);
            Float valueOf222 = Float.valueOf(f2);
            Transition.Segment segment32 = updateTransition.getSegment();
            composerImpl.startReplaceGroup(1373301606);
            initialState = segment32.getInitialState();
            toggleableState2 = ToggleableState.Off;
            if (initialState == toggleableState2) {
            }
            composerImpl.end(false);
            Transition.TransitionAnimationState createTransitionAnimation322 = TransitionKt.createTransitionAnimation(updateTransition, valueOf5, valueOf222, spring$default, composerImpl);
            ToggleableState toggleableState6222 = (ToggleableState) updateTransition.getCurrentState();
            composerImpl.startReplaceGroup(-1426969489);
            ordinal2 = toggleableState6222.ordinal();
            if (ordinal2 != 0) {
            }
            f3 = 0.0f;
            composerImpl.end(false);
            Float valueOf3222 = Float.valueOf(f3);
            ToggleableState toggleableState7222 = (ToggleableState) parcelableSnapshotMutableState2.getValue();
            composerImpl.startReplaceGroup(-1426969489);
            ordinal3 = toggleableState7222.ordinal();
            if (ordinal3 != 0) {
            }
            f4 = 0.0f;
            composerImpl.end(false);
            Float valueOf42222 = Float.valueOf(f4);
            Transition.Segment segment22222 = updateTransition.getSegment();
            composerImpl.startReplaceGroup(-1324481169);
            if (segment22222.getInitialState() == toggleableState2) {
            }
            composerImpl.end(false);
            Transition.TransitionAnimationState createTransitionAnimation22222 = TransitionKt.createTransitionAnimation(updateTransition, valueOf3222, valueOf42222, snapSpec, composerImpl);
            rememberedValue = composerImpl.rememberedValue();
            obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
            }
            CheckDrawingCache checkDrawingCache2222 = (CheckDrawingCache) rememberedValue;
            State m17animateColorAsStateeuL9pac2222 = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(toggleableState == toggleableState2 ? checkboxColors.uncheckedCheckmarkColor : checkboxColors.checkedCheckmarkColor, AnimatableKt.tween$default(toggleableState != toggleableState2 ? 50 : 100, 0, null, 6), null, composerImpl, 0, 12);
            if (z) {
            }
            if (z) {
            }
            Object obj32222 = rememberUpdatedState;
            if (z) {
            }
            if (z) {
            }
            Modifier m100requiredSize3ABfNKs2222 = SizeKt.m100requiredSize3ABfNKs(SizeKt.wrapContentSize$default(modifier), CheckboxSize);
            Object obj42222 = obj2;
            State state22222 = state;
            changed = composerImpl.changed(obj42222) | composerImpl.changed(rememberUpdatedState2) | composerImpl.changed(state22222) | composerImpl.changed(createTransitionAnimation322) | composerImpl.changed(createTransitionAnimation22222);
            rememberedValue2 = composerImpl.rememberedValue();
            if (!changed) {
            }
            rememberedValue2 = new CheckboxKt$CheckboxImpl$1$1(obj42222, rememberUpdatedState2, state22222, createTransitionAnimation322, createTransitionAnimation22222, checkDrawingCache2222, 0);
            composerImpl.updateRememberedValue(rememberedValue2);
            ImageKt.Canvas(m100requiredSize3ABfNKs2222, (Function1) rememberedValue2, composerImpl, r15);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.CheckboxKt$CheckboxImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj5, Object obj6) {
                    ((Number) obj6).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    Modifier modifier2 = modifier;
                    CheckboxColors checkboxColors2 = checkboxColors;
                    CheckboxKt.CheckboxImpl(z, toggleableState, modifier2, checkboxColors2, (ComposerImpl) obj5, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void TriStateCheckbox(ToggleableState toggleableState, Function0 function0, Modifier modifier, boolean z, CheckboxColors checkboxColors, MutableInteractionSourceImpl mutableInteractionSourceImpl, ComposerImpl composerImpl, int i) {
        int i2;
        boolean z2;
        Modifier modifier2;
        composerImpl.startRestartGroup(-1608358065);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(toggleableState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(checkboxColors) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changed(mutableInteractionSourceImpl) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((74899 & i3) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startDefaults();
            if ((i & 1) != 0 && !composerImpl.getDefaultsInvalid()) {
                composerImpl.skipToGroupEnd();
            }
            composerImpl.endDefaults();
            composerImpl.startReplaceGroup(-97239746);
            Modifier modifier3 = Modifier.Companion.$$INSTANCE;
            if (function0 != null) {
                z2 = false;
                modifier2 = SelectableKt.m127triStateToggleableO2vRcR0(toggleableState, mutableInteractionSourceImpl, RippleKt.m219rippleOrFallbackImplementation9IZ8Weo(false, CheckboxTokens.StateLayerSize / 2, composerImpl, 54, 4), z, new Role(1), function0);
            } else {
                z2 = false;
                modifier2 = modifier3;
            }
            composerImpl.end(z2);
            if (function0 != null) {
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = InteractiveComponentSizeKt.LocalMinimumInteractiveComponentSize;
                modifier3 = MinimumInteractiveModifier.INSTANCE;
            }
            CheckboxImpl(z, toggleableState, OffsetKt.m90padding3ABfNKs(modifier.then(modifier3).then(modifier2), CheckboxDefaultPadding), checkboxColors, composerImpl, ((i3 >> 9) & 14) | ((i3 << 3) & 112) | ((i3 >> 3) & 7168));
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new SliderKt$SliderImpl$3(toggleableState, function0, modifier, z, checkboxColors, mutableInteractionSourceImpl, i);
        }
    }
}
