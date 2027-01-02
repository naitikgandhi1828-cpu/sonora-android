package okio.internal;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.RealBufferedSource;

/* loaded from: classes.dex */
public final class ZipFilesKt$readOrSkipLocalHeader$1 extends Lambda implements Function2 {
    public final /* synthetic */ Ref$ObjectRef $extendedCreatedAtSeconds;
    public final /* synthetic */ Ref$ObjectRef $extendedLastAccessedAtSeconds;
    public final /* synthetic */ Ref$ObjectRef $extendedLastModifiedAtSeconds;
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ RealBufferedSource $this_readOrSkipLocalHeader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZipFilesKt$readOrSkipLocalHeader$1(Ref$ObjectRef ref$ObjectRef, RealBufferedSource realBufferedSource, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3) {
        super(2);
        this.$extendedLastModifiedAtSeconds = ref$ObjectRef;
        this.$this_readOrSkipLocalHeader = realBufferedSource;
        this.$extendedLastAccessedAtSeconds = ref$ObjectRef2;
        this.$extendedCreatedAtSeconds = ref$ObjectRef3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int intValue = ((Number) obj).intValue();
                long longValue = ((Number) obj2).longValue();
                if (intValue == 21589) {
                    if (longValue < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    RealBufferedSource realBufferedSource = this.$this_readOrSkipLocalHeader;
                    byte readByte = realBufferedSource.readByte();
                    boolean z = (readByte & 1) == 1;
                    boolean z2 = (readByte & 2) == 2;
                    boolean z3 = (readByte & 4) == 4;
                    long j = z ? 5L : 1L;
                    if (z2) {
                        j += 4;
                    }
                    if (z3) {
                        j += 4;
                    }
                    if (longValue < j) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z) {
                        this.$extendedLastModifiedAtSeconds.element = Integer.valueOf(realBufferedSource.readIntLe());
                    }
                    if (z2) {
                        this.$extendedLastAccessedAtSeconds.element = Integer.valueOf(realBufferedSource.readIntLe());
                    }
                    if (z3) {
                        this.$extendedCreatedAtSeconds.element = Integer.valueOf(realBufferedSource.readIntLe());
                    }
                }
                return Unit.INSTANCE;
            default:
                int intValue2 = ((Number) obj).intValue();
                long longValue2 = ((Number) obj2).longValue();
                if (intValue2 == 1) {
                    Ref$ObjectRef ref$ObjectRef = this.$extendedLastModifiedAtSeconds;
                    if (ref$ObjectRef.element != null) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
                    }
                    if (longValue2 != 24) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                    }
                    RealBufferedSource realBufferedSource2 = this.$this_readOrSkipLocalHeader;
                    ref$ObjectRef.element = Long.valueOf(realBufferedSource2.readLongLe());
                    this.$extendedLastAccessedAtSeconds.element = Long.valueOf(realBufferedSource2.readLongLe());
                    this.$extendedCreatedAtSeconds.element = Long.valueOf(realBufferedSource2.readLongLe());
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZipFilesKt$readOrSkipLocalHeader$1(RealBufferedSource realBufferedSource, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3) {
        super(2);
        this.$this_readOrSkipLocalHeader = realBufferedSource;
        this.$extendedLastModifiedAtSeconds = ref$ObjectRef;
        this.$extendedLastAccessedAtSeconds = ref$ObjectRef2;
        this.$extendedCreatedAtSeconds = ref$ObjectRef3;
    }
}
