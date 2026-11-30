package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.media3.extractor.ts.TsUtil;

/* loaded from: classes.dex */
public final class MotionEventHelper {
    public static final MotionEventHelper INSTANCE = new MotionEventHelper();

    /* renamed from: toRawOffset-dBAh8RU, reason: not valid java name */
    public final long m404toRawOffsetdBAh8RU(MotionEvent motionEvent, int i) {
        return TsUtil.Offset(motionEvent.getRawX(i), motionEvent.getRawY(i));
    }
}
