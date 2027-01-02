package com.sonora.player.drive;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.EnumsKt;

/* loaded from: classes.dex */
public final class DriveJournalRecord {
    public final DriveIndexEntry entry;
    public final Long expected;
    public final boolean fresh;
    public final String id;
    public final Kind kind;
    public final boolean video;
    public static final Companion Companion = new Companion();
    public static final KSerializer[] $childSerializers = {Kind.Companion.serializer(), null, null, null, null, null};

    public final class Companion {
        public final KSerializer serializer() {
            return DriveJournalRecord$$serializer.INSTANCE;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public final class Kind {
        public static final /* synthetic */ Kind[] $VALUES;
        public static final Object $cachedSerializer$delegate;
        public static final Companion Companion;
        public static final Kind begin;
        public static final Kind done;
        public static final Kind fail;
        public static final Kind forget;

        public final class Companion {
            /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
            public final KSerializer serializer() {
                return (KSerializer) Kind.$cachedSerializer$delegate.getValue();
            }
        }

        static {
            Kind kind = new Kind("begin", 0);
            begin = kind;
            Kind kind2 = new Kind("done", 1);
            done = kind2;
            Kind kind3 = new Kind("fail", 2);
            fail = kind3;
            Kind kind4 = new Kind("forget", 3);
            forget = kind4;
            $VALUES = new Kind[]{kind, kind2, kind3, kind4};
            Companion = new Companion();
            $cachedSerializer$delegate = ResultKt.lazy(LazyThreadSafetyMode.PUBLICATION, new App$$ExternalSyntheticLambda3(10));
        }

        public static Kind valueOf(String str) {
            return (Kind) Enum.valueOf(Kind.class, str);
        }

        public static Kind[] values() {
            return (Kind[]) $VALUES.clone();
        }
    }

    public /* synthetic */ DriveJournalRecord(int i, Kind kind, String str, DriveIndexEntry driveIndexEntry, boolean z, boolean z2, Long l) {
        if (3 != (i & 3)) {
            EnumsKt.throwMissingFieldException(i, 3, DriveJournalRecord$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.kind = kind;
        this.id = str;
        if ((i & 4) == 0) {
            this.entry = null;
        } else {
            this.entry = driveIndexEntry;
        }
        if ((i & 8) == 0) {
            this.fresh = false;
        } else {
            this.fresh = z;
        }
        if ((i & 16) == 0) {
            this.video = false;
        } else {
            this.video = z2;
        }
        if ((i & 32) == 0) {
            this.expected = null;
        } else {
            this.expected = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveJournalRecord)) {
            return false;
        }
        DriveJournalRecord driveJournalRecord = (DriveJournalRecord) obj;
        return this.kind == driveJournalRecord.kind && Intrinsics.areEqual(this.id, driveJournalRecord.id) && Intrinsics.areEqual(this.entry, driveJournalRecord.entry) && this.fresh == driveJournalRecord.fresh && this.video == driveJournalRecord.video && Intrinsics.areEqual(this.expected, driveJournalRecord.expected);
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(this.kind.hashCode() * 31, 31, this.id);
        DriveIndexEntry driveIndexEntry = this.entry;
        int m2 = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((m + (driveIndexEntry == null ? 0 : driveIndexEntry.hashCode())) * 31, 31, this.fresh), 31, this.video);
        Long l = this.expected;
        return m2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "DriveJournalRecord(kind=" + this.kind + ", id=" + this.id + ", entry=" + this.entry + ", fresh=" + this.fresh + ", video=" + this.video + ", expected=" + this.expected + ")";
    }

    public /* synthetic */ DriveJournalRecord(Kind kind, String str, DriveIndexEntry driveIndexEntry, int i) {
        this(kind, str, (i & 4) != 0 ? null : driveIndexEntry, false, false, null);
    }

    public DriveJournalRecord(Kind kind, String id, DriveIndexEntry driveIndexEntry, boolean z, boolean z2, Long l) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.kind = kind;
        this.id = id;
        this.entry = driveIndexEntry;
        this.fresh = z;
        this.video = z2;
        this.expected = l;
    }
}
