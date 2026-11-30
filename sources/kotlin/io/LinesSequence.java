package kotlin.io;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.io.FileTreeWalk;
import kotlin.sequences.Sequence;

/* loaded from: classes.dex */
public final class LinesSequence implements Sequence {
    public final /* synthetic */ int $r8$classId;
    public final Object reader;

    public /* synthetic */ LinesSequence(int i, Object obj) {
        this.$r8$classId = i;
        this.reader = obj;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new LinesSequence$iterator$1(this);
            case 1:
                return ((List) this.reader).iterator();
            case 2:
                return new FileTreeWalk.FileTreeWalkIterator(this);
            default:
                return (Iterator) this.reader;
        }
    }
}
