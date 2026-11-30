package androidx.compose.ui.platform;

import androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1;
import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryImpl;
import coil.ImageLoader$Builder;

/* loaded from: classes.dex */
public final class DisposableSaveableStateRegistry implements SaveableStateRegistry {
    public final /* synthetic */ SaveableStateRegistryImpl $$delegate_0;
    public final CoreTextFieldKt$CoreTextField$semanticsModifier$1$1.AnonymousClass6 onDispose;

    public DisposableSaveableStateRegistry(SaveableStateRegistryImpl saveableStateRegistryImpl, CoreTextFieldKt$CoreTextField$semanticsModifier$1$1.AnonymousClass6 anonymousClass6) {
        this.onDispose = anonymousClass6;
        this.$$delegate_0 = saveableStateRegistryImpl;
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final boolean canBeSaved(Object obj) {
        return this.$$delegate_0.canBeSaved(obj);
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final Object consumeRestored(String str) {
        return this.$$delegate_0.consumeRestored(str);
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final ImageLoader$Builder registerProvider(String str, Pending$keyMap$2 pending$keyMap$2) {
        return this.$$delegate_0.registerProvider(str, pending$keyMap$2);
    }
}
