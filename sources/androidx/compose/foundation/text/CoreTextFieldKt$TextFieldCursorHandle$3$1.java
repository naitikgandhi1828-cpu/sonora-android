package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.SelectionHandleInfo;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.material3.ThumbNode$measure$3;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.BlendModeColorFilterHelper;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class CoreTextFieldKt$TextFieldCursorHandle$3$1 extends Lambda implements Function1 {
    public final /* synthetic */ long $position;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CoreTextFieldKt$TextFieldCursorHandle$3$1(long j, int i) {
        super(1);
        this.$r8$classId = i;
        this.$position = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((SemanticsConfiguration) obj).set(SelectionHandlesKt.SelectionHandleInfoKey, new SelectionHandleInfo(Handle.Cursor, this.$position, 2, true));
                return Unit.INSTANCE;
            default:
                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
                float m294getWidthimpl = Size.m294getWidthimpl(cacheDrawScope.cacheParams.mo244getSizeNHjbRc()) / 2.0f;
                AndroidImageBitmap createHandleImage = SimpleLayoutKt.createHandleImage(cacheDrawScope, m294getWidthimpl);
                BlendModeColorFilterHelper blendModeColorFilterHelper = BlendModeColorFilterHelper.INSTANCE;
                long j = this.$position;
                return cacheDrawScope.onDrawWithContent(new ThumbNode$measure$3(m294getWidthimpl, createHandleImage, new BlendModeColorFilter(j, 5, blendModeColorFilterHelper.m308BlendModeColorFilterxETnrds(j, 5)), 3));
        }
    }
}
