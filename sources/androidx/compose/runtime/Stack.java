package androidx.compose.runtime;

import androidx.compose.ui.graphics.vector.PathNode;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class Stack {
    public final ArrayList backing;

    public Stack(int i) {
        switch (i) {
            case 1:
                this.backing = new ArrayList(32);
                break;
            default:
                this.backing = new ArrayList();
                break;
        }
    }

    public void arcToRelative(float f, float f2, float f3, float f4, boolean z) {
        this.backing.add(new PathNode.RelativeArcTo(f, f2, false, z, f3, f4));
    }

    public void close() {
        this.backing.add(PathNode.Close.INSTANCE);
    }

    public void curveTo(float f, float f2, float f3, float f4, float f5, float f6) {
        this.backing.add(new PathNode.CurveTo(f, f2, f3, f4, f5, f6));
    }

    public void curveToRelative(float f, float f2, float f3, float f4, float f5, float f6) {
        this.backing.add(new PathNode.RelativeCurveTo(f, f2, f3, f4, f5, f6));
    }

    public void horizontalLineTo(float f) {
        this.backing.add(new PathNode.HorizontalTo(f));
    }

    public void horizontalLineToRelative(float f) {
        this.backing.add(new PathNode.RelativeHorizontalTo(f));
    }

    public void lineTo(float f, float f2) {
        this.backing.add(new PathNode.LineTo(f, f2));
    }

    public void lineToRelative(float f, float f2) {
        this.backing.add(new PathNode.RelativeLineTo(f, f2));
    }

    public void moveTo(float f, float f2) {
        this.backing.add(new PathNode.MoveTo(f, f2));
    }

    public void reflectiveCurveTo(float f, float f2, float f3, float f4) {
        this.backing.add(new PathNode.ReflectiveCurveTo(f, f2, f3, f4));
    }

    public void reflectiveCurveToRelative(float f, float f2, float f3, float f4) {
        this.backing.add(new PathNode.RelativeReflectiveCurveTo(f, f2, f3, f4));
    }

    public void verticalLineTo(float f) {
        this.backing.add(new PathNode.VerticalTo(f));
    }

    public void verticalLineToRelative(float f) {
        this.backing.add(new PathNode.RelativeVerticalTo(f));
    }
}
