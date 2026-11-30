package com.sonora.player.ui.browse;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TabLifecycleOwner implements LifecycleOwner {
    public final LifecycleRegistry registry = new LifecycleRegistry(this);

    public final void follow(Lifecycle.State parentState, boolean z) {
        Intrinsics.checkNotNullParameter(parentState, "parentState");
        LifecycleRegistry lifecycleRegistry = this.registry;
        Lifecycle.State state = lifecycleRegistry.state;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state == state2) {
            return;
        }
        if (parentState == state2) {
            parentState = state2;
        } else if (!z) {
            Lifecycle.State state3 = Lifecycle.State.CREATED;
            if (parentState.compareTo(state3) >= 0) {
                parentState = state3;
            }
        }
        Lifecycle.State state4 = Lifecycle.State.INITIALIZED;
        if (parentState == state4) {
            return;
        }
        if ((parentState == state2 && state == state4) || parentState == state) {
            return;
        }
        lifecycleRegistry.setCurrentState(parentState);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.registry;
    }
}
