package kotlin.collections;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Iterator;
import kotlin.UIntArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.DelimitedRangesSequence;
import kotlin.text.DelimitedRangesSequence$iterator$1;
import kotlinx.serialization.internal.EnumDescriptor;
import okhttp3.Handshake$peerCertificates$2;

/* loaded from: classes.dex */
public final class IndexingIterable implements Iterable, KMappedMarker {
    public final /* synthetic */ int $r8$classId;
    public final Object iteratorFactory;

    public /* synthetic */ IndexingIterable(int i, Object obj) {
        this.$r8$classId = i;
        this.iteratorFactory = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new IndexingIterator(Intrinsics.iterator((Object[]) ((Handshake$peerCertificates$2) this.iteratorFactory).$peerCertificatesFn));
            case 1:
                return new DelimitedRangesSequence$iterator$1((DelimitedRangesSequence) this.iteratorFactory);
            default:
                return new UIntArray.Iterator((EnumDescriptor) this.iteratorFactory);
        }
    }
}
