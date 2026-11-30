package androidx.compose.animation;

import androidx.collection.ArrayMap;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import coil.ImageLoader$Builder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract /* synthetic */ class Scale$$ExternalSyntheticOutline0 {
    public static float m(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static float m$1(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    public static /* synthetic */ String stringValueOf(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "COLLAPSED" : "NOT_CROSSED" : "CROSSED";
    }

    public static int m(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static void m$1(StringBuilder sb, int i, String str, String str2, String str3) {
        sb.append(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        AnchoredGroupPath.throwIllegalStateException(sb.toString());
        throw null;
    }

    public static int m(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static int m(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int m(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static long m(float f, long j, long j2) {
        long Color;
        Color = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), Color.m315getAlphaimpl(j) * f, Color.m317getColorSpaceimpl(j2));
        return Color;
    }

    public static Stack m(float f, float f2) {
        Stack stack = new Stack(1);
        stack.moveTo(f, f2);
        return stack;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static Stack m15m(float f, float f2, float f3, float f4) {
        Stack stack = new Stack(1);
        stack.moveTo(f, f2);
        stack.lineTo(f3, f4);
        return stack;
    }

    public static String m(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String m(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String m(long j, String str) {
        return str + j;
    }

    public static String m(String str, int i) {
        return str + i;
    }

    public static String m(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String m(StringBuilder sb, float f, char c) {
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    public static String m(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String m(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: m, reason: collision with other method in class */
    public static StringBuilder m16m(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder m(String str, String str2) {
        Intrinsics.checkNotNullExpressionValue(str, str2);
        return new StringBuilder();
    }

    public static void m(int i, ArrayMap arrayMap, String str, int i2, String str2) {
        arrayMap.put(str, Integer.valueOf(i));
        arrayMap.put(str2, Integer.valueOf(i2));
    }

    public static void m(int i, ComposerImpl composerImpl, int i2, ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1) {
        composerImpl.updateRememberedValue(Integer.valueOf(i));
        composerImpl.apply(Integer.valueOf(i2), composeUiNode$Companion$SetModifier$1);
    }

    public static void m(long j, StringBuilder sb, String str) {
        sb.append((Object) Color.m320toStringimpl(j));
        sb.append(str);
    }

    public static void m(Stack stack, float f, float f2, float f3, float f4) {
        stack.close();
        stack.moveTo(f, f2);
        stack.lineTo(f3, f4);
    }

    public static void m(ImageLoader$Builder imageLoader$Builder, long j) {
        imageLoader$Builder.getCanvas().restore();
        imageLoader$Builder.m650setSizeuvyYCjk(j);
    }

    public static void m(StringBuilder sb, int i, String str, String str2, String str3) {
        sb.append(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }
}
