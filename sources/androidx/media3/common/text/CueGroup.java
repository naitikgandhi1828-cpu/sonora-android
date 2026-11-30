package androidx.media3.common.text;

import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public final class CueGroup {
    public static final CueGroup EMPTY_TIME_ZERO;
    public static final String FIELD_CUES;
    public static final String FIELD_PRESENTATION_TIME_US;
    public final ImmutableList cues;
    public final long presentationTimeUs;

    static {
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        EMPTY_TIME_ZERO = new CueGroup(0L, RegularImmutableList.EMPTY);
        int i = Util.SDK_INT;
        FIELD_CUES = Integer.toString(0, 36);
        FIELD_PRESENTATION_TIME_US = Integer.toString(1, 36);
    }

    public CueGroup(long j, List list) {
        this.cues = ImmutableList.copyOf((Collection) list);
        this.presentationTimeUs = j;
    }
}
