package androidx.compose.material.ripple;

import android.content.Context;
import android.view.ViewGroup;
import androidx.loader.app.LoaderManagerImpl;
import com.sonora.player.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RippleContainer extends ViewGroup {
    public final int MaxRippleHosts;
    public int nextHostIndex;
    public final LoaderManagerImpl rippleHostMap;
    public final ArrayList rippleHosts;
    public final ArrayList unusedRippleHosts;

    public RippleContainer(Context context) {
        super(context);
        this.MaxRippleHosts = 5;
        ArrayList arrayList = new ArrayList();
        this.rippleHosts = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.unusedRippleHosts = arrayList2;
        this.rippleHostMap = new LoaderManagerImpl(4);
        setClipChildren(false);
        RippleHostView rippleHostView = new RippleHostView(context);
        addView(rippleHostView);
        arrayList.add(rippleHostView);
        arrayList2.add(rippleHostView);
        this.nextHostIndex = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final RippleHostView getRippleHostView(RippleHostKey rippleHostKey) {
        LoaderManagerImpl loaderManagerImpl = this.rippleHostMap;
        RippleHostView rippleHostView = (RippleHostView) ((LinkedHashMap) loaderManagerImpl.mLifecycleOwner).get(rippleHostKey);
        if (rippleHostView != null) {
            return rippleHostView;
        }
        ArrayList arrayList = this.unusedRippleHosts;
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        RippleHostView rippleHostView2 = (RippleHostView) (arrayList.isEmpty() ? null : arrayList.remove(0));
        LinkedHashMap linkedHashMap = (LinkedHashMap) loaderManagerImpl.mLifecycleOwner;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) loaderManagerImpl.mLoaderViewModel;
        if (rippleHostView2 == null) {
            int i = this.nextHostIndex;
            ArrayList arrayList2 = this.rippleHosts;
            if (i > CollectionsKt__CollectionsKt.getLastIndex(arrayList2)) {
                rippleHostView2 = new RippleHostView(getContext());
                addView(rippleHostView2);
                arrayList2.add(rippleHostView2);
            } else {
                rippleHostView2 = (RippleHostView) arrayList2.get(this.nextHostIndex);
                RippleHostKey rippleHostKey2 = (RippleHostKey) linkedHashMap2.get(rippleHostView2);
                if (rippleHostKey2 != null) {
                    rippleHostKey2.onResetRippleHostView();
                    RippleHostView rippleHostView3 = (RippleHostView) linkedHashMap.get(rippleHostKey2);
                    if (rippleHostView3 != null) {
                    }
                    linkedHashMap.remove(rippleHostKey2);
                    rippleHostView2.disposeRipple();
                }
            }
            int i2 = this.nextHostIndex;
            if (i2 < this.MaxRippleHosts - 1) {
                this.nextHostIndex = i2 + 1;
            } else {
                this.nextHostIndex = 0;
            }
        }
        linkedHashMap.put(rippleHostKey, rippleHostView2);
        linkedHashMap2.put(rippleHostView2, rippleHostKey);
        return rippleHostView2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
