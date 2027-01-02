package androidx.compose.ui.input.pointer.util;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;

/* loaded from: classes.dex */
public final class VelocityTracker {
    public long lastMoveEventTimeStamp;
    public final VelocityTracker1D xVelocityTracker = new VelocityTracker1D();
    public final VelocityTracker1D yVelocityTracker = new VelocityTracker1D();

    /* renamed from: addPosition-Uv8p0NA, reason: not valid java name */
    public final void m412addPositionUv8p0NA(long j, long j2) {
        this.xVelocityTracker.addDataPoint(Offset.m281getXimpl(j2), j);
        this.yVelocityTracker.addDataPoint(Offset.m282getYimpl(j2), j);
    }

    /* renamed from: calculateVelocity-AH228Gc, reason: not valid java name */
    public final long m413calculateVelocityAH228Gc(long j) {
        if (Velocity.m596getXimpl(j) > 0.0f && Velocity.m597getYimpl(j) > 0.0f) {
            return FragmentManager$FragmentIntentSenderContract.Velocity(this.xVelocityTracker.calculateVelocity(Velocity.m596getXimpl(j)), this.yVelocityTracker.calculateVelocity(Velocity.m597getYimpl(j)));
        }
        TsUtil.throwIllegalStateException("maximumVelocity should be a positive value. You specified=" + ((Object) Velocity.m601toStringimpl(j)));
        throw null;
    }
}
