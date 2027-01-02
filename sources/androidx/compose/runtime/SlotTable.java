package androidx.compose.runtime;

import androidx.collection.MutableIntObjectMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes.dex */
public final class SlotTable implements Iterable, KMappedMarker {
    public MutableIntObjectMap calledByMap;
    public int groupsSize;
    public int readers;
    public int slotsSize;
    public HashMap sourceInformationMap;
    public int version;
    public boolean writer;
    public int[] groups = new int[0];
    public Object[] slots = new Object[0];
    public ArrayList anchors = new ArrayList();

    public final int anchorIndex(Anchor anchor) {
        if (this.writer) {
            AnchoredGroupPath.composeImmediateRuntimeError("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        if (anchor.getValid()) {
            return anchor.location;
        }
        AnchoredGroupPath.throwIllegalArgumentException("Anchor refers to a group that was removed");
        throw null;
    }

    public final void collectSourceInformation() {
        this.sourceInformationMap = new HashMap();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new GroupIterator(this, 0, this.groupsSize);
    }

    public final SlotReader openReader() {
        if (this.writer) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.readers++;
        return new SlotReader(this);
    }

    public final SlotWriter openWriter() {
        if (this.writer) {
            AnchoredGroupPath.composeImmediateRuntimeError("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (this.readers > 0) {
            AnchoredGroupPath.composeImmediateRuntimeError("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.writer = true;
        this.version++;
        return new SlotWriter(this);
    }
}
