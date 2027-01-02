package kotlinx.coroutines;

import androidx.compose.foundation.layout.OffsetKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.dsp.DspFormat;
import com.sonora.player.ui.settings.SettingsText;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final /* synthetic */ class JobKt__JobKt$invokeOnCompletion$1 extends FunctionReferenceImpl implements Function1 {
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ JobKt__JobKt$invokeOnCompletion$1(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.$r8$classId = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((JobNode) this.receiver).invoke((Throwable) obj);
                return Unit.INSTANCE;
            case 1:
                double doubleValue = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return ErrorCode$EnumUnboxingLocalUtility.m$1(DspFormat.fixed(doubleValue, 0, false), " Hz");
            case 2:
                double doubleValue2 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return DspFormat.signedDB(doubleValue2);
            case 3:
                double doubleValue3 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return ErrorCode$EnumUnboxingLocalUtility.m$1(DspFormat.fixed(doubleValue3, 2, false), " oct");
            case 4:
                double doubleValue4 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return DspFormat.signedDB(doubleValue4);
            case OffsetKt.Right /* 5 */:
                return ((DspFormat) this.receiver).percentOfOne(((Number) obj).doubleValue());
            case OffsetKt.End /* 6 */:
                return ((DspFormat) this.receiver).percentOfOne(((Number) obj).doubleValue());
            case 7:
                return ((DspFormat) this.receiver).percentOfOne(((Number) obj).doubleValue());
            case 8:
                return ((DspFormat) this.receiver).percentOfOne(((Number) obj).doubleValue());
            case OffsetKt.Start /* 9 */:
                return ((DspFormat) this.receiver).percentOfOne(((Number) obj).doubleValue());
            case OffsetKt.Left /* 10 */:
                return ((DspFormat) this.receiver).seconds(((Number) obj).doubleValue());
            case 11:
                return ((DspFormat) this.receiver).percentOfOne(((Number) obj).doubleValue());
            case 12:
                return ((DspFormat) this.receiver).percentOfOne(((Number) obj).doubleValue());
            case 13:
                return ((DspFormat) this.receiver).milliseconds(((Number) obj).doubleValue());
            case 14:
                return ((DspFormat) this.receiver).percentOfOne(((Number) obj).doubleValue());
            case OffsetKt.Horizontal /* 15 */:
                double doubleValue5 = ((Number) obj).doubleValue();
                DspFormat dspFormat = (DspFormat) this.receiver;
                dspFormat.getClass();
                return doubleValue5 < 0.34d ? "Close" : doubleValue5 < 0.67d ? dspFormat.percentOfOne(doubleValue5) : "Deep";
            case 16:
                return ((DspFormat) this.receiver).kilohertz(((Number) obj).doubleValue());
            case 17:
                return ((DspFormat) this.receiver).times(((Number) obj).doubleValue());
            case 18:
                return ((DspFormat) this.receiver).times(((Number) obj).doubleValue());
            case 19:
                double doubleValue6 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return ErrorCode$EnumUnboxingLocalUtility.m$1(DspFormat.fixed(doubleValue6, 0, false), " Hz");
            case 20:
                double doubleValue7 = ((Number) obj).doubleValue();
                SettingsText settingsText = (SettingsText) this.receiver;
                if (doubleValue7 == 0.0d) {
                    settingsText.getClass();
                    return "No limit";
                }
                settingsText.getClass();
                return SettingsText.wholeSeconds(doubleValue7);
            case 21:
                double doubleValue8 = ((Number) obj).doubleValue();
                ((SettingsText) this.receiver).getClass();
                return SettingsText.wholeSeconds(doubleValue8);
            case 22:
                double doubleValue9 = ((Number) obj).doubleValue();
                SettingsText settingsText2 = (SettingsText) this.receiver;
                if (doubleValue9 == 0.0d) {
                    settingsText2.getClass();
                    return "Never";
                }
                settingsText2.getClass();
                return SettingsText.wholeSeconds(doubleValue9);
            default:
                double doubleValue10 = ((Number) obj).doubleValue();
                ((SettingsText) this.receiver).getClass();
                return String.format(Locale.US, "%.1f s", Arrays.copyOf(new Object[]{Double.valueOf(doubleValue10)}, 1));
        }
    }
}
