package androidx.compose.foundation.text.selection;

import androidx.collection.MutableLongObjectMap;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.NeverEqualPolicy;

/* loaded from: classes.dex */
public abstract class SelectionRegistrarKt {
    public static final DynamicProvidableCompositionLocal LocalSelectionRegistrar = new DynamicProvidableCompositionLocal(NeverEqualPolicy.INSTANCE$3, SelectionRegistrarKt$LocalSelectionRegistrar$1.INSTANCE);

    public static final boolean hasSelection(SelectionRegistrar selectionRegistrar, long j) {
        MutableLongObjectMap subselections = ((SelectionRegistrarImpl) selectionRegistrar).getSubselections();
        if (subselections != null) {
            return subselections.containsKey(j);
        }
        return false;
    }
}
