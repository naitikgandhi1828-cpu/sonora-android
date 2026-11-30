package androidx.compose.foundation;

import androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2;
import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class CombinedClickableNodeImpl extends AbstractClickableNode {
    public Function0 onDoubleClick;
    public Function0 onLongClick;
    public String onLongClickLabel;

    @Override // androidx.compose.foundation.AbstractClickableNode
    public final void applyAdditionalSemantics(SemanticsConfiguration semanticsConfiguration) {
        if (this.onLongClick != null) {
            String str = this.onLongClickLabel;
            Pending$keyMap$2 pending$keyMap$2 = new Pending$keyMap$2(3, this);
            KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
            semanticsConfiguration.set(SemanticsActions.OnLongClick, new AccessibilityAction(str, pending$keyMap$2));
        }
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public final Object clickPointerInput(SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl, AbstractClickableNode$onPointerEvent$3 abstractClickableNode$onPointerEvent$3) {
        Function1 function1;
        final int i = 1;
        boolean z = this.enabled;
        if (!z || this.onDoubleClick == null) {
            function1 = null;
        } else {
            final int i2 = 0;
            function1 = new Function1(this) { // from class: androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$2
                public final /* synthetic */ CombinedClickableNodeImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i2) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            long j = ((Offset) obj).packedValue;
                            Function0 function0 = this.this$0.onDoubleClick;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            break;
                        case 1:
                            long j2 = ((Offset) obj).packedValue;
                            Function0 function02 = this.this$0.onLongClick;
                            if (function02 != null) {
                                function02.invoke();
                            }
                            break;
                        default:
                            long j3 = ((Offset) obj).packedValue;
                            CombinedClickableNodeImpl combinedClickableNodeImpl = this.this$0;
                            if (combinedClickableNodeImpl.enabled) {
                                combinedClickableNodeImpl.onClick.invoke();
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                }
            };
        }
        Function1 function12 = (!z || this.onLongClick == null) ? null : new Function1(this) { // from class: androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$2
            public final /* synthetic */ CombinedClickableNodeImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        long j = ((Offset) obj).packedValue;
                        Function0 function0 = this.this$0.onDoubleClick;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    case 1:
                        long j2 = ((Offset) obj).packedValue;
                        Function0 function02 = this.this$0.onLongClick;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        break;
                    default:
                        long j3 = ((Offset) obj).packedValue;
                        CombinedClickableNodeImpl combinedClickableNodeImpl = this.this$0;
                        if (combinedClickableNodeImpl.enabled) {
                            combinedClickableNodeImpl.onClick.invoke();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        };
        ClickableNode$clickPointerInput$2 clickableNode$clickPointerInput$2 = new ClickableNode$clickPointerInput$2(this, null, 1);
        final int i3 = 2;
        Function1 function13 = new Function1(this) { // from class: androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$2
            public final /* synthetic */ CombinedClickableNodeImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i3) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        long j = ((Offset) obj).packedValue;
                        Function0 function0 = this.this$0.onDoubleClick;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    case 1:
                        long j2 = ((Offset) obj).packedValue;
                        Function0 function02 = this.this$0.onLongClick;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        break;
                    default:
                        long j3 = ((Offset) obj).packedValue;
                        CombinedClickableNodeImpl combinedClickableNodeImpl = this.this$0;
                        if (combinedClickableNodeImpl.enabled) {
                            combinedClickableNodeImpl.onClick.invoke();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        };
        DraggableKt$NoOpOnDragStarted$1 draggableKt$NoOpOnDragStarted$1 = TapGestureDetectorKt.NoPressGesture;
        Object coroutineScope = JobKt.coroutineScope(new TapGestureDetectorKt$detectTapGestures$2(suspendingPointerInputModifierNodeImpl, clickableNode$clickPointerInput$2, function12, function1, function13, null), abstractClickableNode$onPointerEvent$3);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        if (coroutineScope != coroutineSingletons) {
            coroutineScope = unit;
        }
        return coroutineScope == coroutineSingletons ? coroutineScope : unit;
    }
}
