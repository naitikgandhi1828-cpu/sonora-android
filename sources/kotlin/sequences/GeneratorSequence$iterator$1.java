package kotlin.sequences;

import androidx.collection.MutableScatterSet;
import androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes.dex */
public final class GeneratorSequence$iterator$1 implements Iterator, KMappedMarker {
    public final /* synthetic */ int $r8$classId;
    public Object nextItem;
    public int nextState;
    public final Object this$0;

    public GeneratorSequence$iterator$1(Object obj, Map map) {
        this.$r8$classId = 2;
        this.nextItem = obj;
        this.this$0 = map;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public void calcNext$1() {
        Object invoke;
        int i = this.nextState;
        GeneratorSequence generatorSequence = (GeneratorSequence) this.this$0;
        if (i == -2) {
            invoke = generatorSequence.getInitialValue.invoke();
        } else {
            ?? r0 = generatorSequence.getNextValue;
            Object obj = this.nextItem;
            Intrinsics.checkNotNull(obj);
            invoke = r0.invoke(obj);
        }
        this.nextItem = invoke;
        this.nextState = invoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (this.nextState < 0) {
                    calcNext$1();
                }
                return this.nextState == 1;
            case 1:
                return ((SequenceBuilderIterator) this.nextItem).hasNext();
            default:
                return this.nextState < ((Map) this.this$0).size();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (this.nextState < 0) {
                    calcNext$1();
                }
                if (this.nextState == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.nextItem;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.nextState = -1;
                return obj;
            case 1:
                return ((SequenceBuilderIterator) this.nextItem).next();
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.nextItem;
                this.nextState++;
                Object obj3 = ((Map) this.this$0).get(obj2);
                if (obj3 != null) {
                    this.nextItem = ((Links) obj3).next;
                    return obj2;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj2 + ") has changed after it was added to the persistent set.");
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i = this.nextState;
                if (i != -1) {
                    ((MutableScatterSet) this.this$0).removeElementAt(i);
                    this.nextState = -1;
                    return;
                }
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public GeneratorSequence$iterator$1(GeneratorSequence generatorSequence) {
        this.$r8$classId = 0;
        this.this$0 = generatorSequence;
        this.nextState = -2;
    }

    public GeneratorSequence$iterator$1(MutableScatterSet mutableScatterSet) {
        this.$r8$classId = 1;
        this.this$0 = mutableScatterSet;
        this.nextState = -1;
        this.nextItem = Contexts.iterator(new MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1(mutableScatterSet, this, null));
    }
}
