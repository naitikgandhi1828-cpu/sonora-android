package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.loader.app.LoaderManagerImpl;
import java.util.List;

/* loaded from: classes.dex */
public final class PointerEvent {
    public final int buttons;
    public final Object changes;
    public int type;

    public PointerEvent(List list, LoaderManagerImpl loaderManagerImpl) {
        this.changes = list;
        MotionEvent motionEvent = loaderManagerImpl != null ? (MotionEvent) ((LoaderManagerImpl) loaderManagerImpl.mLoaderViewModel).mLoaderViewModel : null;
        int i = 0;
        this.buttons = motionEvent != null ? motionEvent.getButtonState() : 0;
        MotionEvent motionEvent2 = loaderManagerImpl != null ? (MotionEvent) ((LoaderManagerImpl) loaderManagerImpl.mLoaderViewModel).mLoaderViewModel : null;
        if (motionEvent2 != null) {
            motionEvent2.getMetaState();
        }
        MotionEvent motionEvent3 = loaderManagerImpl != null ? (MotionEvent) ((LoaderManagerImpl) loaderManagerImpl.mLoaderViewModel).mLoaderViewModel : null;
        int i2 = 1;
        if (motionEvent3 == null) {
            int size = list.size();
            while (true) {
                if (i >= size) {
                    i2 = 3;
                    break;
                }
                PointerInputChange pointerInputChange = (PointerInputChange) list.get(i);
                if (PointerType.changedToUpIgnoreConsumed(pointerInputChange)) {
                    i2 = 2;
                    break;
                } else if (PointerType.changedToDownIgnoreConsumed(pointerInputChange)) {
                    break;
                } else {
                    i++;
                }
            }
        } else {
            int actionMasked = motionEvent3.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        switch (actionMasked) {
                            case 8:
                                i = 6;
                                break;
                            case OffsetKt.Start /* 9 */:
                                i = 4;
                                break;
                            case OffsetKt.Left /* 10 */:
                                i = 5;
                                break;
                        }
                        i2 = i;
                    }
                    i = 3;
                    i2 = i;
                }
                i = 2;
                i2 = i;
            }
            i = 1;
            i2 = i;
        }
        this.type = i2;
    }
}
