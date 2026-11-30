package androidx.compose.material3;

import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.material.ripple.AndroidRippleNode;
import androidx.compose.material.ripple.CommonRippleNode;
import androidx.compose.material.ripple.RippleAlpha;
import androidx.compose.material.ripple.RippleNode;
import androidx.compose.material.ripple.Ripple_androidKt;
import androidx.compose.ui.node.Snake;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class DelegatingThemeAwareRippleNode$updateConfiguration$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ DelegatingThemeAwareRippleNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DelegatingThemeAwareRippleNode$updateConfiguration$1(DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode, int i) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = delegatingThemeAwareRippleNode;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RippleAlpha rippleAlpha;
        DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode = this.this$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (((RippleConfiguration) Snake.currentValueOf(delegatingThemeAwareRippleNode, RippleKt.LocalRippleConfiguration)) == null) {
                    RippleNode rippleNode = delegatingThemeAwareRippleNode.rippleNode;
                    if (rippleNode != null) {
                        delegatingThemeAwareRippleNode.undelegate(rippleNode);
                    }
                } else if (delegatingThemeAwareRippleNode.rippleNode == null) {
                    ViewModelProvider viewModelProvider = new ViewModelProvider(delegatingThemeAwareRippleNode);
                    DelegatingThemeAwareRippleNode$updateConfiguration$1 delegatingThemeAwareRippleNode$updateConfiguration$1 = new DelegatingThemeAwareRippleNode$updateConfiguration$1(delegatingThemeAwareRippleNode, 1);
                    TweenSpec tweenSpec = androidx.compose.material.ripple.RippleKt.DefaultTweenSpec;
                    boolean z = Ripple_androidKt.IsRunningInPreview;
                    InteractionSource interactionSource = delegatingThemeAwareRippleNode.interactionSource;
                    boolean z2 = delegatingThemeAwareRippleNode.bounded;
                    float f = delegatingThemeAwareRippleNode.radius;
                    RippleNode commonRippleNode = z ? new CommonRippleNode(interactionSource, z2, f, viewModelProvider, delegatingThemeAwareRippleNode$updateConfiguration$1) : new AndroidRippleNode(interactionSource, z2, f, viewModelProvider, delegatingThemeAwareRippleNode$updateConfiguration$1);
                    delegatingThemeAwareRippleNode.delegate(commonRippleNode);
                    delegatingThemeAwareRippleNode.rippleNode = commonRippleNode;
                }
                return Unit.INSTANCE;
            default:
                RippleConfiguration rippleConfiguration = (RippleConfiguration) Snake.currentValueOf(delegatingThemeAwareRippleNode, RippleKt.LocalRippleConfiguration);
                return (rippleConfiguration == null || (rippleAlpha = rippleConfiguration.rippleAlpha) == null) ? DividerKt.RippleAlpha : rippleAlpha;
        }
    }
}
