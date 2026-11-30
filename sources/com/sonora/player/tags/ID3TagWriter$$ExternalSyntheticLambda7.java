package com.sonora.player.tags;

import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoader$Builder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.ArtworkAnchor;
import com.sonora.player.ui.visual.VinylDiscViewKt;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final /* synthetic */ class ID3TagWriter$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ long f$2;
    public final /* synthetic */ Object f$3;

    public /* synthetic */ ID3TagWriter$$ExternalSyntheticLambda7(int i, long j, Object obj, Object obj2, Object obj3) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$2 = j;
        this.f$1 = obj2;
        this.f$3 = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RandomAccessFile randomAccessFile;
        long Color;
        long Color2;
        long Color3;
        AndroidImageBitmap androidImageBitmap;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.f$3;
        Object obj3 = this.f$1;
        Object obj4 = this.f$0;
        boolean z = false;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                OutputStream out = (OutputStream) obj;
                Intrinsics.checkNotNullParameter(out, "out");
                out.write(new byte[]{73, 68, 51, 3, 0, 0});
                List list = ID3.genres;
                ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) obj4;
                int size = byteArrayOutputStream.size();
                out.write(new byte[]{(byte) ((size >> 21) & 127), (byte) ((size >> 14) & 127), (byte) ((size >> 7) & 127), (byte) (size & 127)});
                byteArrayOutputStream.writeTo(out);
                Ref$LongRef ref$LongRef = (Ref$LongRef) obj3;
                long j = ref$LongRef.element;
                long j2 = this.f$2;
                if (j > j2) {
                    randomAccessFile = new RandomAccessFile((File) obj2, "r");
                    try {
                        BytesKt.copyRange(randomAccessFile, j2, ref$LongRef.element, out);
                        CloseableKt.closeFinally(randomAccessFile, null);
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                return unit;
            case 1:
                OutputStream out2 = (OutputStream) obj;
                Intrinsics.checkNotNullParameter(out2, "out");
                out2.write(new byte[]{102, 76, 97, 67});
                ArrayList<FLACTagWriter$Block> arrayList = (ArrayList) obj4;
                int i = 0;
                for (FLACTagWriter$Block fLACTagWriter$Block : arrayList) {
                    int i2 = i + 1;
                    out2.write((i == arrayList.size() - 1 ? 128 : 0) | (fLACTagWriter$Block.type & 127));
                    byte[] bArr = fLACTagWriter$Block.body;
                    int length = bArr.length;
                    out2.write((length >> 16) & 255);
                    out2.write((length >> 8) & 255);
                    out2.write(length & 255);
                    out2.write(bArr);
                    i = i2;
                }
                FLACTagWriter$Parsed fLACTagWriter$Parsed = (FLACTagWriter$Parsed) obj3;
                long j3 = this.f$2;
                if (j3 < fLACTagWriter$Parsed.fileLength) {
                    randomAccessFile = new RandomAccessFile((File) obj2, "r");
                    try {
                        BytesKt.copyRange(randomAccessFile, j3, fLACTagWriter$Parsed.fileLength, out2);
                        CloseableKt.closeFinally(randomAccessFile, null);
                    } finally {
                    }
                }
                return unit;
            default:
                DrawScope Canvas = (DrawScope) obj;
                Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                float f = 2;
                float m293getMinDimensionimpl = Size.m293getMinDimensionimpl(Canvas.mo391getSizeNHjbRc()) / f;
                if (m293getMinDimensionimpl > 0.0f) {
                    long mo390getCenterF1C5BW0 = Canvas.mo390getCenterF1C5BW0();
                    Canvas.mo368drawCircleVaOC9Bg(VinylDiscViewKt.RecordColour, m293getMinDimensionimpl, (r20 & 4) != 0 ? Canvas.mo390getCenterF1C5BW0() : mo390getCenterF1C5BW0, (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
                    Color = ColorKt.Color(Color.m319getRedimpl(r13), Color.m318getGreenimpl(r13), Color.m316getBlueimpl(r13), 0.055f, Color.m317getColorSpaceimpl(Color.White));
                    Stroke stroke = new Stroke(Canvas.mo59toPx0680j_4((float) 0.6d), 0.0f, 0, 0, null, 30);
                    float max = Math.max(Canvas.mo59toPx0680j_4((float) 2.2d), 0.018f * m293getMinDimensionimpl);
                    for (float f2 = 0.97f * m293getMinDimensionimpl; f2 > 0.7f * m293getMinDimensionimpl; f2 -= max) {
                        Canvas.mo368drawCircleVaOC9Bg(Color, f2, (r20 & 4) != 0 ? Canvas.mo390getCenterF1C5BW0() : mo390getCenterF1C5BW0, (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : stroke, null, 3);
                    }
                    float f3 = 0.66f * m293getMinDimensionimpl;
                    ArtworkAnchor artworkAnchor = (ArtworkAnchor) obj4;
                    if (artworkAnchor != null && ((Boolean) artworkAnchor.hidden$delegate.getValue()).booleanValue()) {
                        z = true;
                    }
                    if (!z) {
                        Canvas.mo368drawCircleVaOC9Bg(this.f$2, f3, (r20 & 4) != 0 ? Canvas.mo390getCenterF1C5BW0() : mo390getCenterF1C5BW0, (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
                    }
                    if (!z && (androidImageBitmap = (AndroidImageBitmap) obj3) != null) {
                        Bitmap bitmap = androidImageBitmap.bitmap;
                        if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
                            float floatValue = ((Number) ((Animatable) obj2).getValue()).floatValue();
                            Canvas.mo368drawCircleVaOC9Bg(Color.Black, f3, (r20 & 4) != 0 ? Canvas.mo390getCenterF1C5BW0() : mo390getCenterF1C5BW0, (r20 & 8) != 0 ? 1.0f : floatValue, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
                            int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
                            AndroidPath Path = ColorKt.Path();
                            float m281getXimpl = Offset.m281getXimpl(mo390getCenterF1C5BW0) - f3;
                            float m282getYimpl = Offset.m282getYimpl(mo390getCenterF1C5BW0) - f3;
                            float m281getXimpl2 = Offset.m281getXimpl(mo390getCenterF1C5BW0) + f3;
                            float m282getYimpl2 = Offset.m282getYimpl(mo390getCenterF1C5BW0) + f3;
                            if (Path.rectF == null) {
                                Path.rectF = new RectF();
                            }
                            RectF rectF = Path.rectF;
                            Intrinsics.checkNotNull(rectF);
                            rectF.set(m281getXimpl, m282getYimpl, m281getXimpl2, m282getYimpl2);
                            RectF rectF2 = Path.rectF;
                            Intrinsics.checkNotNull(rectF2);
                            Path.internalPath.addOval(rectF2, ColorKt.access$toPlatformPathDirection(1));
                            ImageLoader$Builder drawContext = Canvas.getDrawContext();
                            long m649getSizeNHjbRc = drawContext.m649getSizeNHjbRc();
                            drawContext.getCanvas().save();
                            try {
                                ((ImageLoader$Builder) ((DrawResult) drawContext.applicationContext).block).getCanvas().mo297clipPathmtrdDE(Path, 1);
                                float f4 = f * f3;
                                Canvas.mo369drawImageAZ2fEMs(androidImageBitmap, (r32 & 2) != 0 ? 0L : TsUtil.IntOffset((bitmap.getWidth() - min) / 2, (bitmap.getHeight() - min) / 2), r18, (r32 & 8) != 0 ? 0L : TsUtil.IntOffset(MathKt.roundToInt(Offset.m281getXimpl(mo390getCenterF1C5BW0) - f3), MathKt.roundToInt(Offset.m282getYimpl(mo390getCenterF1C5BW0) - f3)), (r32 & 16) != 0 ? IntSizeKt.IntSize(min, min) : IntSizeKt.IntSize(MathKt.roundToInt(f4), MathKt.roundToInt(f4)), (r32 & 32) != 0 ? 1.0f : floatValue, Fill.INSTANCE, (r32 & 128) != 0 ? null : null, 3, (r32 & 512) != 0 ? 1 : 2);
                            } finally {
                                Scale$$ExternalSyntheticOutline0.m(drawContext, m649getSizeNHjbRc);
                            }
                        }
                    }
                    Color2 = ColorKt.Color(Color.m319getRedimpl(r7), Color.m318getGreenimpl(r7), Color.m316getBlueimpl(r7), 0.35f, Color.m317getColorSpaceimpl(Color.Black));
                    Canvas.mo368drawCircleVaOC9Bg(Color2, f3, (r20 & 4) != 0 ? Canvas.mo390getCenterF1C5BW0() : mo390getCenterF1C5BW0, (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : new Stroke(Canvas.mo59toPx0680j_4((float) 1.5d), 0.0f, 0, 0, null, 30), null, 3);
                    float max2 = Math.max(Canvas.mo59toPx0680j_4(4), m293getMinDimensionimpl * 0.045f);
                    Canvas.mo368drawCircleVaOC9Bg(VinylDiscViewKt.SpindleColour, max2, (r20 & 4) != 0 ? Canvas.mo390getCenterF1C5BW0() : mo390getCenterF1C5BW0, (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
                    Color3 = ColorKt.Color(Color.m319getRedimpl(r2), Color.m318getGreenimpl(r2), Color.m316getBlueimpl(r2), 0.18f, Color.m317getColorSpaceimpl(Color.White));
                    Canvas.mo368drawCircleVaOC9Bg(Color3, max2, (r20 & 4) != 0 ? Canvas.mo390getCenterF1C5BW0() : mo390getCenterF1C5BW0, (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : new Stroke(Canvas.mo59toPx0680j_4(1), 0.0f, 0, 0, null, 30), null, 3);
                }
                return unit;
        }
    }

    public /* synthetic */ ID3TagWriter$$ExternalSyntheticLambda7(ByteArrayOutputStream byteArrayOutputStream, Ref$LongRef ref$LongRef, long j, File file) {
        this.$r8$classId = 0;
        this.f$0 = byteArrayOutputStream;
        this.f$1 = ref$LongRef;
        this.f$2 = j;
        this.f$3 = file;
    }
}
