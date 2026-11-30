package androidx.compose.ui.text;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.activity.ComponentDialog;
import androidx.activity.OnBackPressedDispatcher;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.runtime.Stack;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.input.pointer.HistoricalChange;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTracker1D;
import androidx.customview.poolingcontainer.PoolingContainerListenerHolder;
import androidx.fragment.app.FragmentManager$1;
import androidx.media3.common.util.Log;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.ts.TsUtil;
import coil.util.Collections;
import coil.util.Lifecycles;
import com.sonora.player.R;
import java.util.List;
import java.util.Objects;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class TextRangeKt {
    public static ImageVector _accountBalance;
    public static ImageVector _arrowDownward;
    public static ImageVector _arrowForward;
    public static ImageVector _cancel;
    public static ImageVector _checkBox;
    public static ImageVector _delete;
    public static ImageVector _favorite;
    public static ImageVector _gridView;
    public static ImageVector _language;
    public static ImageVector _mic;
    public static ImageVector _musicNote;
    public static ImageVector _playCircle;
    public static ImageVector _playlistAdd;
    public static ImageVector _replay5;
    public static ImageVector _skipNext;
    public static ImageVector _storage;
    public static ImageVector _warningAmber;

    public static final long TextRange(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i + ", end: " + i2 + ']').toString());
        }
        if (i2 >= 0) {
            long j = (i2 & 4294967295L) | (i << 32);
            int i3 = TextRange.$r8$clinit;
            return j;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i + ", end: " + i2 + ']').toString());
    }

    public static void addCallback$default(OnBackPressedDispatcher onBackPressedDispatcher, ComponentDialog componentDialog, Function1 function1) {
        Intrinsics.checkNotNullParameter(onBackPressedDispatcher, "<this>");
        onBackPressedDispatcher.addCallback(componentDialog, new FragmentManager$1(function1, true));
    }

    public static void addOrReplaceSpan(SpannableStringBuilder spannableStringBuilder, Object obj, int i, int i2) {
        for (Object obj2 : spannableStringBuilder.getSpans(i, i2, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i && spannableStringBuilder.getSpanEnd(obj2) == i2 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i, i2, 33);
    }

    public static final void addPointerInputChange(VelocityTracker velocityTracker, PointerInputChange pointerInputChange) {
        boolean changedToDownIgnoreConsumed = PointerType.changedToDownIgnoreConsumed(pointerInputChange);
        VelocityTracker1D velocityTracker1D = velocityTracker.yVelocityTracker;
        VelocityTracker1D velocityTracker1D2 = velocityTracker.xVelocityTracker;
        if (changedToDownIgnoreConsumed) {
            ArraysKt.fill(r2, 0, velocityTracker1D2.samples.length);
            velocityTracker1D2.index = 0;
            ArraysKt.fill(r2, 0, velocityTracker1D.samples.length);
            velocityTracker1D.index = 0;
            velocityTracker.lastMoveEventTimeStamp = 0L;
        }
        boolean changedToUpIgnoreConsumed = PointerType.changedToUpIgnoreConsumed(pointerInputChange);
        long j = pointerInputChange.uptimeMillis;
        if (!changedToUpIgnoreConsumed) {
            List list = pointerInputChange._historical;
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                HistoricalChange historicalChange = (HistoricalChange) list.get(i);
                velocityTracker.m412addPositionUv8p0NA(historicalChange.uptimeMillis, historicalChange.originalEventPosition);
            }
            velocityTracker.m412addPositionUv8p0NA(j, pointerInputChange.originalEventPosition);
        }
        if (PointerType.changedToUpIgnoreConsumed(pointerInputChange) && j - velocityTracker.lastMoveEventTimeStamp > 40) {
            ArraysKt.fill(r1, 0, velocityTracker1D2.samples.length);
            velocityTracker1D2.index = 0;
            ArraysKt.fill(r1, 0, velocityTracker1D.samples.length);
            velocityTracker1D.index = 0;
            velocityTracker.lastMoveEventTimeStamp = 0L;
        }
        velocityTracker.lastMoveEventTimeStamp = j;
    }

    public static int checkSelfPermission(Context context, String str) {
        int noteProxyOpNoThrow;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) == -1) {
            return -1;
        }
        String permissionToOp = AppOpsManager.permissionToOp(str);
        if (permissionToOp != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int myUid2 = Process.myUid();
            String packageName2 = context.getPackageName();
            if (myUid2 == myUid && Objects.equals(packageName2, packageName)) {
                AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                noteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(permissionToOp, Binder.getCallingUid(), packageName);
                if (noteProxyOpNoThrow == 0) {
                    noteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(permissionToOp, myUid, context.getOpPackageName()) : 1;
                }
            } else {
                noteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(permissionToOp, packageName);
            }
            if (noteProxyOpNoThrow != 0) {
                return -2;
            }
        }
        return 0;
    }

    public static final void close(ContextMenuState contextMenuState) {
        contextMenuState.status$delegate.setValue(ContextMenuState.Status.Closed.INSTANCE);
    }

    /* renamed from: coerceIn-8ffj60Q, reason: not valid java name */
    public static final long m527coerceIn8ffj60Q(long j, int i) {
        int i2 = TextRange.$r8$clinit;
        int i3 = (int) (j >> 32);
        int coerceIn = Collections.coerceIn(i3, 0, i);
        int i4 = (int) (4294967295L & j);
        int coerceIn2 = Collections.coerceIn(i4, 0, i);
        return (coerceIn == i3 && coerceIn2 == i4) ? j : TextRange(coerceIn, coerceIn2);
    }

    public static final float dot(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = 0.0f;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m528equalsimpl0(int i, int i2) {
        return i == i2;
    }

    public static final ImageVector getMusicNote() {
        ImageVector imageVector = _musicNote;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Rounded.MusicNote", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack stack = new Stack(1);
        stack.moveTo(12.0f, 5.0f);
        stack.verticalLineToRelative(8.55f);
        stack.curveToRelative(-0.94f, -0.54f, -2.1f, -0.75f, -3.33f, -0.32f);
        stack.curveToRelative(-1.34f, 0.48f, -2.37f, 1.67f, -2.61f, 3.07f);
        stack.curveToRelative(-0.46f, 2.74f, 1.86f, 5.08f, 4.59f, 4.65f);
        stack.curveToRelative(1.96f, -0.31f, 3.35f, -2.11f, 3.35f, -4.1f);
        stack.verticalLineTo(7.0f);
        stack.horizontalLineToRelative(2.0f);
        stack.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        stack.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        stack.horizontalLineToRelative(-2.0f);
        stack.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        stack.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, stack.backing, solidColor);
        ImageVector build = builder.build();
        _musicNote = build;
        return build;
    }

    public static final ImageVector getPlaylistAdd() {
        ImageVector imageVector = _playlistAdd;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("AutoMirrored.Rounded.PlaylistAdd", 24.0f, 24.0f, 24.0f, 24.0f, true, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack m15m = Scale$$ExternalSyntheticOutline0.m15m(13.0f, 10.0f, 3.0f, 10.0f);
        m15m.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        m15m.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        m15m.horizontalLineToRelative(10.0f);
        m15m.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        m15m.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        Scale$$ExternalSyntheticOutline0.m(m15m, 13.0f, 6.0f, 3.0f, 6.0f);
        m15m.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        m15m.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        m15m.horizontalLineToRelative(10.0f);
        m15m.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        m15m.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        m15m.close();
        m15m.moveTo(18.0f, 14.0f);
        m15m.verticalLineToRelative(-3.0f);
        m15m.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        m15m.reflectiveCurveToRelative(-1.0f, 0.45f, -1.0f, 1.0f);
        m15m.verticalLineToRelative(3.0f);
        m15m.horizontalLineToRelative(-3.0f);
        m15m.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        m15m.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        m15m.horizontalLineToRelative(3.0f);
        m15m.verticalLineToRelative(3.0f);
        m15m.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        m15m.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        m15m.verticalLineToRelative(-3.0f);
        m15m.horizontalLineToRelative(3.0f);
        m15m.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        m15m.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        m15m.horizontalLineToRelative(-3.0f);
        m15m.close();
        m15m.moveTo(3.0f, 16.0f);
        m15m.horizontalLineToRelative(6.0f);
        m15m.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        m15m.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        m15m.lineTo(3.0f, 14.0f);
        m15m.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        m15m.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        m15m.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, m15m.backing, solidColor);
        ImageVector build = builder.build();
        _playlistAdd = build;
        return build;
    }

    public static final PoolingContainerListenerHolder getPoolingContainerListenerHolder(View view) {
        PoolingContainerListenerHolder poolingContainerListenerHolder = (PoolingContainerListenerHolder) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (poolingContainerListenerHolder != null) {
            return poolingContainerListenerHolder;
        }
        PoolingContainerListenerHolder poolingContainerListenerHolder2 = new PoolingContainerListenerHolder();
        view.setTag(R.id.pooling_container_listener_holder_tag, poolingContainerListenerHolder2);
        return poolingContainerListenerHolder2;
    }

    public static final ImageVector getSkipNext() {
        ImageVector imageVector = _skipNext;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Rounded.SkipNext", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack stack = new Stack(1);
        stack.moveTo(7.58f, 16.89f);
        stack.lineToRelative(5.77f, -4.07f);
        stack.curveToRelative(0.56f, -0.4f, 0.56f, -1.24f, 0.0f, -1.63f);
        stack.lineTo(7.58f, 7.11f);
        stack.curveTo(6.91f, 6.65f, 6.0f, 7.12f, 6.0f, 7.93f);
        stack.verticalLineToRelative(8.14f);
        stack.curveToRelative(0.0f, 0.81f, 0.91f, 1.28f, 1.58f, 0.82f);
        stack.close();
        stack.moveTo(16.0f, 7.0f);
        stack.verticalLineToRelative(10.0f);
        stack.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        stack.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        stack.verticalLineTo(7.0f);
        stack.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        stack.reflectiveCurveToRelative(-1.0f, 0.45f, -1.0f, 1.0f);
        stack.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, stack.backing, solidColor);
        ImageVector build = builder.build();
        _skipNext = build;
        return build;
    }

    public static final void polyFitLeastSquares(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            TsUtil.throwIllegalArgumentException("At least one point must be provided");
            throw null;
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] destination = fArr5[i9];
            float[] fArr7 = fArr4[i9];
            Intrinsics.checkNotNullParameter(fArr7, "<this>");
            Intrinsics.checkNotNullParameter(destination, "destination");
            System.arraycopy(fArr7, 0, destination, 0, i);
            for (int i10 = 0; i10 < i9; i10++) {
                float[] fArr8 = fArr5[i10];
                float dot = dot(destination, fArr8);
                for (int i11 = 0; i11 < i; i11++) {
                    destination[i11] = destination[i11] - (fArr8[i11] * dot);
                }
            }
            float sqrt = (float) Math.sqrt(dot(destination, destination));
            if (sqrt < 1.0E-6f) {
                sqrt = 1.0E-6f;
            }
            float f = 1.0f / sqrt;
            for (int i12 = 0; i12 < i; i12++) {
                destination[i12] = destination[i12] * f;
            }
            float[] fArr9 = fArr6[i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr9[i13] = i13 < i9 ? 0.0f : dot(destination, fArr4[i13]);
                i13++;
            }
            i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float dot2 = dot(fArr5[i14], fArr2);
            float[] fArr10 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    dot2 -= fArr10[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = dot2 / fArr10[i14];
        }
    }

    public static int readEscapedIntValue(VorbisBitArray vorbisBitArray, int i, int i2, int i3) {
        Log.checkArgument(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        Lifecycles.checkedAdd(Lifecycles.checkedAdd(i4, i5), 1 << i3);
        if (vorbisBitArray.bitsLeft() < i) {
            return -1;
        }
        int readBits = vorbisBitArray.readBits(i);
        if (readBits != i4) {
            return readBits;
        }
        if (vorbisBitArray.bitsLeft() < i2) {
            return -1;
        }
        int readBits2 = vorbisBitArray.readBits(i2);
        int i6 = readBits + readBits2;
        if (readBits2 != i5) {
            return i6;
        }
        if (vorbisBitArray.bitsLeft() < i3) {
            return -1;
        }
        return i6 + vorbisBitArray.readBits(i3);
    }

    public static void skipSbrConfig(VorbisBitArray vorbisBitArray) {
        vorbisBitArray.skipBits(3);
        vorbisBitArray.skipBits(8);
        boolean readBit = vorbisBitArray.readBit();
        boolean readBit2 = vorbisBitArray.readBit();
        if (readBit) {
            vorbisBitArray.skipBits(5);
        }
        if (readBit2) {
            vorbisBitArray.skipBits(6);
        }
    }

    public static void skipSpeakerConfig3d(VorbisBitArray vorbisBitArray) {
        int readBits;
        int readBits2 = vorbisBitArray.readBits(2);
        if (readBits2 == 0) {
            vorbisBitArray.skipBits(6);
            return;
        }
        int readEscapedIntValue = readEscapedIntValue(vorbisBitArray, 5, 8, 16) + 1;
        if (readBits2 == 1) {
            vorbisBitArray.skipBits(readEscapedIntValue * 7);
            return;
        }
        if (readBits2 == 2) {
            boolean readBit = vorbisBitArray.readBit();
            int i = readBit ? 1 : 5;
            int i2 = readBit ? 7 : 5;
            int i3 = readBit ? 8 : 6;
            int i4 = 0;
            while (i4 < readEscapedIntValue) {
                if (vorbisBitArray.readBit()) {
                    vorbisBitArray.skipBits(7);
                    readBits = 0;
                } else {
                    if (vorbisBitArray.readBits(2) == 3 && vorbisBitArray.readBits(i2) * i != 0) {
                        vorbisBitArray.skipBit();
                    }
                    readBits = vorbisBitArray.readBits(i3) * i;
                    if (readBits != 0 && readBits != 180) {
                        vorbisBitArray.skipBit();
                    }
                    vorbisBitArray.skipBit();
                }
                if (readBits != 0 && readBits != 180 && vorbisBitArray.readBit()) {
                    i4++;
                }
                i4++;
            }
        }
    }

    public static final void throwIllegalArgumentException(String str) {
        throw new IllegalArgumentException(str);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m529toStringimpl(int i) {
        return m528equalsimpl0(i, 1) ? "Hyphens.None" : m528equalsimpl0(i, 2) ? "Hyphens.Auto" : m528equalsimpl0(i, Integer.MIN_VALUE) ? "Hyphens.Unspecified" : "Invalid";
    }

    public static final String toStringAsFixed(float f) {
        if (Float.isNaN(f)) {
            return "NaN";
        }
        if (Float.isInfinite(f)) {
            return f < 0.0f ? "-Infinity" : "Infinity";
        }
        int max = Math.max(1, 0);
        float pow = (float) Math.pow(10.0f, max);
        float f2 = f * pow;
        int i = (int) f2;
        if (f2 - i >= 0.5f) {
            i++;
        }
        float f3 = i / pow;
        return max > 0 ? String.valueOf(f3) : String.valueOf((int) f3);
    }

    public static Bundle unparcelWithClassLoader(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(TextRangeKt.class.getClassLoader());
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            android.util.Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }
}
