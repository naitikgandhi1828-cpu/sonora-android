package androidx.compose.ui.input.pointer;

import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.extractor.ts.TsUtil;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class MotionEventAdapter {
    public long nextId;
    public final SparseLongArray motionEventToComposePointerIdMap = new SparseLongArray();
    public final SparseBooleanArray activeHoverIds = new SparseBooleanArray();
    public final ArrayList pointers = new ArrayList();
    public int previousToolType = -1;
    public int previousSource = -1;

    /* JADX WARN: Removed duplicated region for block: B:63:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LoaderManagerImpl convertToPointerInputEvent$ui_release(MotionEvent motionEvent, AndroidComposeView androidComposeView) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        long j;
        long m404toRawOffsetdBAh8RU;
        long m489screenToLocalMKHz9U;
        int i3;
        int historySize;
        int i4;
        char c;
        long j2;
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.motionEventToComposePointerIdMap;
        SparseBooleanArray sparseBooleanArray = this.activeHoverIds;
        if (actionMasked == 3 || actionMasked == 4) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType != this.previousToolType || source != this.previousSource) {
                this.previousToolType = toolType;
                this.previousSource = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        long j3 = 1;
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j4 = this.nextId;
                this.nextId = j4 + 1;
                sparseLongArray.put(pointerId, j4);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else if (actionMasked2 == 9) {
            int pointerId2 = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                long j5 = this.nextId;
                this.nextId = j5 + 1;
                sparseLongArray.put(pointerId2, j5);
            }
        }
        boolean z3 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z4 = actionMasked == 8;
        if (z3) {
            i = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i = 1;
        }
        int actionIndex2 = actionMasked != i ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.pointers;
        arrayList.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i5 = 0;
        while (i5 < pointerCount) {
            boolean z5 = (z3 || i5 == actionIndex2 || (z4 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i5);
            int indexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (indexOfKey >= 0) {
                z2 = z3;
                z = z4;
                j = sparseLongArray.valueAt(indexOfKey);
            } else {
                z = z4;
                long j6 = this.nextId;
                z2 = z3;
                this.nextId = j6 + j3;
                sparseLongArray.put(pointerId3, j6);
                j = j6;
            }
            float pressure = motionEvent.getPressure(i5);
            long m278copydBAh8RU$default = Offset.m278copydBAh8RU$default(TsUtil.Offset(motionEvent.getX(i5), motionEvent.getY(i5)), 0.0f, 3);
            if (i5 == 0) {
                m404toRawOffsetdBAh8RU = TsUtil.Offset(motionEvent.getRawX(), motionEvent.getRawY());
                m489screenToLocalMKHz9U = androidComposeView.m489screenToLocalMKHz9U(m404toRawOffsetdBAh8RU);
            } else {
                m404toRawOffsetdBAh8RU = MotionEventHelper.INSTANCE.m404toRawOffsetdBAh8RU(motionEvent, i5);
                m489screenToLocalMKHz9U = androidComposeView.m489screenToLocalMKHz9U(m404toRawOffsetdBAh8RU);
            }
            long j7 = m404toRawOffsetdBAh8RU;
            long j8 = m489screenToLocalMKHz9U;
            int toolType2 = motionEvent.getToolType(i5);
            if (toolType2 != 0) {
                if (toolType2 == 1) {
                    i3 = 1;
                } else if (toolType2 == 2) {
                    i3 = 3;
                } else if (toolType2 == 3) {
                    i3 = 2;
                } else if (toolType2 == 4) {
                    i3 = 4;
                }
                ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                for (i4 = 0; i4 < historySize; i4++) {
                    float historicalX = motionEvent.getHistoricalX(i5, i4);
                    float historicalY = motionEvent.getHistoricalY(i5, i4);
                    if (!Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                        long Offset = TsUtil.Offset(historicalX, historicalY);
                        arrayList2.add(new HistoricalChange(motionEvent.getHistoricalEventTime(i4), Offset, Offset));
                    }
                }
                if (motionEvent.getActionMasked() != 8) {
                    c = '\t';
                    j2 = TsUtil.Offset(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                } else {
                    c = '\t';
                    j2 = 0;
                }
                arrayList.add(new PointerInputEventData(j, motionEvent.getEventTime(), j7, j8, z5, pressure, i3, sparseBooleanArray.get(motionEvent.getPointerId(i5), false), arrayList2, j2, m278copydBAh8RU$default));
                i5++;
                z4 = z;
                z3 = z2;
                j3 = 1;
            }
            i3 = 0;
            ArrayList arrayList22 = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            while (i4 < historySize) {
            }
            if (motionEvent.getActionMasked() != 8) {
            }
            arrayList.add(new PointerInputEventData(j, motionEvent.getEventTime(), j7, j8, z5, pressure, i3, sparseBooleanArray.get(motionEvent.getPointerId(i5), false), arrayList22, j2, m278copydBAh8RU$default));
            i5++;
            z4 = z;
            z3 = z2;
            j3 = 1;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            i2 = 0;
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        } else {
            i2 = 0;
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int keyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i6 = i2;
                while (true) {
                    if (i6 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(keyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i6) == keyAt) {
                        break;
                    }
                    i6++;
                }
            }
        }
        motionEvent.getEventTime();
        return new LoaderManagerImpl(arrayList, 8, motionEvent);
    }
}
