package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class AndroidCursorHandle_androidKt$CursorHandle$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ long $minTouchTargetSize;
    public final /* synthetic */ Object $modifier;
    public final /* synthetic */ Object $offsetProvider;
    public final /* synthetic */ int $r8$classId = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidCursorHandle_androidKt$CursorHandle$2(long j, TextStyle textStyle, Function2 function2, int i) {
        super(2);
        this.$minTouchTargetSize = j;
        this.$offsetProvider = textStyle;
        this.$modifier = function2;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj2).intValue();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                long j = this.$minTouchTargetSize;
                AndroidCursorHandle_androidKt.m131CursorHandleUSBMPiE((OffsetProvider) this.$offsetProvider, (Modifier) this.$modifier, j, (ComposerImpl) obj, updateChangedFlags);
                break;
            default:
                ((Number) obj2).intValue();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                TextStyle textStyle = (TextStyle) this.$offsetProvider;
                Function2 function2 = (Function2) this.$modifier;
                Strings_androidKt.m231ProvideContentColorTextStyle3JVO9M(this.$minTouchTargetSize, textStyle, function2, (ComposerImpl) obj, updateChangedFlags2);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidCursorHandle_androidKt$CursorHandle$2(OffsetProvider offsetProvider, Modifier modifier, long j, int i) {
        super(2);
        this.$offsetProvider = offsetProvider;
        this.$modifier = modifier;
        this.$minTouchTargetSize = j;
        this.$$changed = i;
    }
}
