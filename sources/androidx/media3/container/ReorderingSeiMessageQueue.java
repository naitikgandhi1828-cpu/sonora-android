package androidx.media3.container;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.TrackGroupArray;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.PriorityQueue;

/* loaded from: classes.dex */
public final class ReorderingSeiMessageQueue {
    public Object lastQueuedMessage;
    public final Serializable pendingSeiMessages;
    public int reorderingQueueSize;
    public final Object seiConsumer;
    public final Object unusedParsableByteArrays;
    public final Object unusedSampleSeiMessages;

    public final class SampleSeiMessages implements Comparable {
        public long presentationTimeUs = -9223372036854775807L;
        public final ArrayList nalBuffers = new ArrayList();

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return Long.compare(this.presentationTimeUs, ((SampleSeiMessages) obj).presentationTimeUs);
        }
    }

    public interface SeiConsumer {
        void consume(long j, ParsableByteArray parsableByteArray);
    }

    public ReorderingSeiMessageQueue(SeiConsumer seiConsumer) {
        this.seiConsumer = seiConsumer;
        this.unusedParsableByteArrays = new ArrayDeque();
        this.unusedSampleSeiMessages = new ArrayDeque();
        this.pendingSeiMessages = new PriorityQueue();
        this.reorderingQueueSize = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r8 < r0.presentationTimeUs) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void add(long j, ParsableByteArray parsableByteArray) {
        int i = this.reorderingQueueSize;
        if (i != 0) {
            PriorityQueue priorityQueue = (PriorityQueue) this.pendingSeiMessages;
            if (i != -1 && priorityQueue.size() >= this.reorderingQueueSize) {
                SampleSeiMessages sampleSeiMessages = (SampleSeiMessages) priorityQueue.peek();
                int i2 = Util.SDK_INT;
            }
            ArrayDeque arrayDeque = (ArrayDeque) this.unusedParsableByteArrays;
            ParsableByteArray parsableByteArray2 = arrayDeque.isEmpty() ? new ParsableByteArray() : (ParsableByteArray) arrayDeque.pop();
            parsableByteArray2.reset(parsableByteArray.bytesLeft());
            System.arraycopy(parsableByteArray.data, parsableByteArray.position, parsableByteArray2.data, 0, parsableByteArray2.bytesLeft());
            SampleSeiMessages sampleSeiMessages2 = (SampleSeiMessages) this.lastQueuedMessage;
            if (sampleSeiMessages2 != null && j == sampleSeiMessages2.presentationTimeUs) {
                sampleSeiMessages2.nalBuffers.add(parsableByteArray2);
                return;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.unusedSampleSeiMessages;
            SampleSeiMessages sampleSeiMessages3 = arrayDeque2.isEmpty() ? new SampleSeiMessages() : (SampleSeiMessages) arrayDeque2.pop();
            sampleSeiMessages3.getClass();
            Log.checkArgument(j != -9223372036854775807L);
            ArrayList arrayList = sampleSeiMessages3.nalBuffers;
            Log.checkState(arrayList.isEmpty());
            sampleSeiMessages3.presentationTimeUs = j;
            arrayList.add(parsableByteArray2);
            priorityQueue.add(sampleSeiMessages3);
            this.lastQueuedMessage = sampleSeiMessages3;
            int i3 = this.reorderingQueueSize;
            if (i3 != -1) {
                flushQueueDownToSize(i3);
                return;
            }
            return;
        }
        ((SeiConsumer) this.seiConsumer).consume(j, parsableByteArray);
    }

    public void flushQueueDownToSize(int i) {
        ArrayList arrayList;
        while (true) {
            PriorityQueue priorityQueue = (PriorityQueue) this.pendingSeiMessages;
            if (priorityQueue.size() <= i) {
                return;
            }
            SampleSeiMessages sampleSeiMessages = (SampleSeiMessages) priorityQueue.poll();
            int i2 = Util.SDK_INT;
            int i3 = 0;
            while (true) {
                int size = sampleSeiMessages.nalBuffers.size();
                arrayList = sampleSeiMessages.nalBuffers;
                if (i3 >= size) {
                    break;
                }
                ((SeiConsumer) this.seiConsumer).consume(sampleSeiMessages.presentationTimeUs, (ParsableByteArray) arrayList.get(i3));
                ((ArrayDeque) this.unusedParsableByteArrays).push((ParsableByteArray) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            SampleSeiMessages sampleSeiMessages2 = (SampleSeiMessages) this.lastQueuedMessage;
            if (sampleSeiMessages2 != null && sampleSeiMessages2.presentationTimeUs == sampleSeiMessages.presentationTimeUs) {
                this.lastQueuedMessage = null;
            }
            ((ArrayDeque) this.unusedSampleSeiMessages).push(sampleSeiMessages);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReorderingSeiMessageQueue(int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
        this.seiConsumer = iArr;
        this.unusedParsableByteArrays = trackGroupArrayArr;
        this.pendingSeiMessages = iArr3;
        this.unusedSampleSeiMessages = iArr2;
        this.lastQueuedMessage = trackGroupArray;
        this.reorderingQueueSize = iArr.length;
    }
}
