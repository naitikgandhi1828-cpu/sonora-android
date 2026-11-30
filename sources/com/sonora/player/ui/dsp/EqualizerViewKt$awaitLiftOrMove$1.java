package com.sonora.player.ui.dsp;

import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class EqualizerViewKt$awaitLiftOrMove$1 extends ContinuationImpl {
    public float F$0;
    public long J$0;
    public long J$1;
    public SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine L$0;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DspEntryKt.m704access$awaitLiftOrMoveyWg3dCc(null, 0L, 0L, 0.0f, false, this);
    }
}
