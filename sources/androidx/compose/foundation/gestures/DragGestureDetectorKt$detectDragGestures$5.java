package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.ConsumedInsetsModifier;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class DragGestureDetectorKt$detectDragGestures$5 extends Lambda implements Function3 {
    public final /* synthetic */ Function1 $onDragStart;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DragGestureDetectorKt$detectDragGestures$5(int i, Function1 function1) {
        super(3);
        this.$r8$classId = i;
        this.$onDragStart = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                long j = ((Offset) obj3).packedValue;
                this.$onDragStart.invoke(new Offset(((PointerInputChange) obj2).position));
                return Unit.INSTANCE;
            default:
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                composerImpl.startReplaceGroup(-1608161351);
                Function1 function1 = this.$onDragStart;
                boolean changed = composerImpl.changed(function1);
                Object rememberedValue = composerImpl.rememberedValue();
                if (changed || rememberedValue == Composer$Companion.Empty) {
                    rememberedValue = new ConsumedInsetsModifier(function1);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                ConsumedInsetsModifier consumedInsetsModifier = (ConsumedInsetsModifier) rememberedValue;
                composerImpl.end(false);
                return consumedInsetsModifier;
        }
    }
}
