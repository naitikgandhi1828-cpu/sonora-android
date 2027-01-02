package coil.compose;

import android.content.Context;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil.request.ImageRequest;
import coil.size.RealSizeResolver;
import coil.size.Size;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public abstract class UtilsKt {
    public static final RealSizeResolver OriginalSizeResolver;
    public static final long ZeroConstraints = MathKt.createConstraints(0, 0, 0, 0);

    static {
        Size size = Size.ORIGINAL;
        OriginalSizeResolver = new RealSizeResolver();
    }

    public static final ImageRequest requestOf(ImageRequest imageRequest, ComposerImpl composerImpl) {
        composerImpl.startReplaceableGroup(1087186730);
        if (imageRequest != null) {
            composerImpl.end(false);
            return imageRequest;
        }
        Context context = (Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext);
        composerImpl.startReplaceableGroup(-1245195153);
        boolean changed = composerImpl.changed(context) | composerImpl.changed(imageRequest);
        Object rememberedValue = composerImpl.rememberedValue();
        if (changed || rememberedValue == Composer$Companion.Empty) {
            ImageRequest.Builder builder = new ImageRequest.Builder(context);
            builder.data = imageRequest;
            rememberedValue = builder.build();
            composerImpl.updateRememberedValue(rememberedValue);
        }
        ImageRequest imageRequest2 = (ImageRequest) rememberedValue;
        composerImpl.end(false);
        composerImpl.end(false);
        return imageRequest2;
    }
}
