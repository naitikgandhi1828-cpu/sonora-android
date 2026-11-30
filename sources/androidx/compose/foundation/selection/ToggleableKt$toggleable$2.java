package androidx.compose.foundation.selection;

import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.Role;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ToggleableKt$toggleable$2 extends Lambda implements Function3 {
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ Function1 $onValueChange;
    public final /* synthetic */ Role $role;
    public final /* synthetic */ boolean $value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleableKt$toggleable$2(boolean z, boolean z2, Role role, Function1 function1) {
        super(3);
        this.$value = z;
        this.$enabled = z2;
        this.$role = role;
        this.$onValueChange = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MutableInteractionSourceImpl mutableInteractionSourceImpl;
        Modifier then;
        ComposerImpl composerImpl = (ComposerImpl) obj2;
        ((Number) obj3).intValue();
        composerImpl.startReplaceGroup(290332169);
        final Indication indication = (Indication) composerImpl.consume(IndicationKt.LocalIndication);
        if (indication instanceof IndicationNodeFactory) {
            composerImpl.startReplaceGroup(-2130154122);
            composerImpl.end(false);
            mutableInteractionSourceImpl = null;
        } else {
            composerImpl.startReplaceGroup(-2130046149);
            Object rememberedValue = composerImpl.rememberedValue();
            if (rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new MutableInteractionSourceImpl();
                composerImpl.updateRememberedValue(rememberedValue);
            }
            mutableInteractionSourceImpl = (MutableInteractionSourceImpl) rememberedValue;
            composerImpl.end(false);
        }
        MutableInteractionSourceImpl mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        final Role role = this.$role;
        final Function1 function1 = this.$onValueChange;
        final boolean z = this.$value;
        final boolean z2 = this.$enabled;
        if (indication instanceof IndicationNodeFactory) {
            then = new ToggleableElement(z, mutableInteractionSourceImpl2, (IndicationNodeFactory) indication, z2, role, function1);
        } else if (indication == null) {
            then = new ToggleableElement(z, mutableInteractionSourceImpl2, null, z2, role, function1);
        } else {
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            then = mutableInteractionSourceImpl2 != null ? IndicationKt.indication(companion2, mutableInteractionSourceImpl2, indication).then(new ToggleableElement(z, mutableInteractionSourceImpl2, null, z2, role, function1)) : Actual_jvmKt.composed(companion2, new Function3() { // from class: androidx.compose.foundation.selection.ToggleableKt$toggleable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                    ComposerImpl composerImpl2 = (ComposerImpl) obj5;
                    ((Number) obj6).intValue();
                    composerImpl2.startReplaceGroup(-1525724089);
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (rememberedValue2 == Composer$Companion.Empty) {
                        rememberedValue2 = new MutableInteractionSourceImpl();
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    MutableInteractionSourceImpl mutableInteractionSourceImpl3 = (MutableInteractionSourceImpl) rememberedValue2;
                    Modifier then2 = IndicationKt.indication(Modifier.Companion.$$INSTANCE, mutableInteractionSourceImpl3, Indication.this).then(new ToggleableElement(z, mutableInteractionSourceImpl3, null, z2, role, function1));
                    composerImpl2.end(false);
                    return then2;
                }
            });
        }
        companion.then(then);
        composerImpl.end(false);
        return then;
    }
}
