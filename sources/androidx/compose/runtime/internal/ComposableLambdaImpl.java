package androidx.compose.runtime.internal;

import androidx.compose.foundation.CanvasKt$Canvas$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$3;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes.dex */
public final class ComposableLambdaImpl implements Function2, Function3, Function4, Function6, Function {
    public Object _block;
    public final int key;
    public RecomposeScopeImpl scope;
    public ArrayList scopes;
    public final boolean tracked;

    public ComposableLambdaImpl(int i, Object obj, boolean z) {
        this.key = i;
        this.tracked = z;
        this._block = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposerImpl composerImpl = (ComposerImpl) obj;
        int intValue = ((Number) obj2).intValue();
        composerImpl.startRestartGroup(this.key);
        trackRead(composerImpl);
        int bitsForSlot = intValue | (composerImpl.changed(this) ? ThreadMap_jvmKt.bitsForSlot(2, 0) : ThreadMap_jvmKt.bitsForSlot(1, 0));
        Object obj3 = this._block;
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, obj3);
        Object invoke = ((Function2) obj3).invoke(composerImpl, Integer.valueOf(bitsForSlot));
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, this);
            endRestartGroup.block = this;
        }
        return invoke;
    }

    public final void trackRead(ComposerImpl composerImpl) {
        RecomposeScopeImpl currentRecomposeScope$runtime_release;
        if (!this.tracked || (currentRecomposeScope$runtime_release = composerImpl.getCurrentRecomposeScope$runtime_release()) == null) {
            return;
        }
        composerImpl.getClass();
        currentRecomposeScope$runtime_release.flags |= 1;
        if (ThreadMap_jvmKt.replacableWith(this.scope, currentRecomposeScope$runtime_release)) {
            this.scope = currentRecomposeScope$runtime_release;
            return;
        }
        ArrayList arrayList = this.scopes;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.scopes = arrayList2;
            arrayList2.add(currentRecomposeScope$runtime_release);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (ThreadMap_jvmKt.replacableWith((RecomposeScopeImpl) arrayList.get(i), currentRecomposeScope$runtime_release)) {
                arrayList.set(i, currentRecomposeScope$runtime_release);
                return;
            }
        }
        arrayList.add(currentRecomposeScope$runtime_release);
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke(obj, (ComposerImpl) obj2, ((Number) obj3).intValue());
    }

    @Override // kotlin.jvm.functions.Function4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return invoke(obj, obj2, (ComposerImpl) obj3, ((Number) obj4).intValue());
    }

    public final Object invoke(Object obj, ComposerImpl composerImpl, int i) {
        int bitsForSlot;
        composerImpl.startRestartGroup(this.key);
        trackRead(composerImpl);
        if (composerImpl.changed(this)) {
            bitsForSlot = ThreadMap_jvmKt.bitsForSlot(2, 1);
        } else {
            bitsForSlot = ThreadMap_jvmKt.bitsForSlot(1, 1);
        }
        Object obj2 = this._block;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, obj2);
        Object invoke = ((Function3) obj2).invoke(obj, composerImpl, Integer.valueOf(bitsForSlot | i));
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new CanvasKt$Canvas$1(this, obj, i, 9);
        }
        return invoke;
    }

    public final Object invoke(Object obj, Object obj2, ComposerImpl composerImpl, int i) {
        int bitsForSlot;
        composerImpl.startRestartGroup(this.key);
        trackRead(composerImpl);
        if (composerImpl.changed(this)) {
            bitsForSlot = ThreadMap_jvmKt.bitsForSlot(2, 2);
        } else {
            bitsForSlot = ThreadMap_jvmKt.bitsForSlot(1, 2);
        }
        Object obj3 = this._block;
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(4, obj3);
        Object invoke = ((Function4) obj3).invoke(obj, obj2, composerImpl, Integer.valueOf(bitsForSlot | i));
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AndroidDialog_androidKt$Dialog$3(this, obj, obj2, i);
        }
        return invoke;
    }
}
