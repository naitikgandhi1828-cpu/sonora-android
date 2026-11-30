package androidx.compose.ui.node;

import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import androidx.collection.ArrayMap;
import androidx.collection.CircularIntArray;
import androidx.collection.MutableIntList;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoInfo;
import androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecCallback;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer;
import androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecAdapter$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.video.MediaCodecVideoRenderer;
import androidx.media3.extractor.ts.TsUtil;
import androidx.media3.session.SequencedFutureManager$SequencedFuture;
import androidx.media3.session.SessionResult;
import coil.ImageLoader$Builder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.GeneratorSequence$iterator$1;

/* loaded from: classes.dex */
public final class NodeChain {
    public final /* synthetic */ int $r8$classId;
    public Object buffer;
    public Object cachedDiffer;
    public RandomAccess current;
    public Object head;
    public final Object innerCoordinator;
    public final Object layoutNode;
    public Object outerCoordinator;
    public final Object tail;

    public final class Differ implements MediaCodecAdapter {
        public final /* synthetic */ int $r8$classId;
        public Object after;
        public Object before;
        public Object node;
        public int offset;
        public boolean shouldAttachOnInsert;
        public Object this$0;

        public Differ() {
            this.$r8$classId = 2;
            this.node = new Object();
            this.before = new ArrayMap(0);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0059, code lost:
        
            if (r6 == false) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static void access$100(Differ differ, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
            ImageLoader$Builder imageLoader$Builder;
            boolean addMediaCodec;
            AsynchronousMediaCodecCallback asynchronousMediaCodecCallback = (AsynchronousMediaCodecCallback) differ.before;
            Log.checkState(asynchronousMediaCodecCallback.handler == null);
            HandlerThread handlerThread = asynchronousMediaCodecCallback.callbackThread;
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            MediaCodec mediaCodec = (MediaCodec) differ.node;
            mediaCodec.setCallback(asynchronousMediaCodecCallback, handler);
            asynchronousMediaCodecCallback.handler = handler;
            Trace.beginSection("configureCodec");
            mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
            Trace.endSection();
            ((MediaCodecBufferEnqueuer) differ.after).start();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            if (Util.SDK_INT >= 35 && (imageLoader$Builder = (ImageLoader$Builder) differ.this$0) != null) {
                LoudnessCodecController loudnessCodecController = (LoudnessCodecController) imageLoader$Builder.options;
                if (loudnessCodecController != null) {
                    addMediaCodec = loudnessCodecController.addMediaCodec(mediaCodec);
                }
                Log.checkState(((HashSet) imageLoader$Builder.applicationContext).add(mediaCodec));
            }
            differ.offset = 1;
        }

        public static String createThreadLabel(String str, int i) {
            StringBuilder sb = new StringBuilder(str);
            if (i == 1) {
                sb.append("Audio");
            } else if (i == 2) {
                sb.append("Video");
            } else {
                sb.append("Unknown(");
                sb.append(i);
                sb.append(")");
            }
            return sb.toString();
        }

        public boolean areItemsTheSame(int i, int i2) {
            MutableVector mutableVector = (MutableVector) this.before;
            int i3 = this.offset;
            Modifier.Element element = (Modifier.Element) mutableVector.content[i + i3];
            Modifier.Element element2 = (Modifier.Element) ((MutableVector) this.after).content[i3 + i2];
            NodeChainKt$SentinelHead$1 nodeChainKt$SentinelHead$1 = NodeChainKt.SentinelHead;
            return Intrinsics.areEqual(element, element2) || Actual_jvmKt.areObjectsOfSameType(element, element2);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0030 A[Catch: all -> 0x0032, DONT_GENERATE, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:22:0x0034, B:27:0x004e, B:29:0x0042, B:30:0x0050, B:31:0x0055, B:33:0x0056, B:34:0x0058, B:35:0x0059, B:36:0x005b, B:37:0x005c, B:38:0x005e), top: B:3:0x000e }] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0034 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:22:0x0034, B:27:0x004e, B:29:0x0042, B:30:0x0050, B:31:0x0055, B:33:0x0056, B:34:0x0058, B:35:0x0059, B:36:0x005b, B:37:0x005c, B:38:0x005e), top: B:3:0x000e }] */
        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int dequeueInputBufferIndex() {
            boolean z;
            int i;
            ((MediaCodecBufferEnqueuer) this.after).maybeThrowException();
            AsynchronousMediaCodecCallback asynchronousMediaCodecCallback = (AsynchronousMediaCodecCallback) this.before;
            synchronized (asynchronousMediaCodecCallback.lock) {
                try {
                    IllegalStateException illegalStateException = asynchronousMediaCodecCallback.internalException;
                    if (illegalStateException != null) {
                        asynchronousMediaCodecCallback.internalException = null;
                        throw illegalStateException;
                    }
                    MediaCodec.CodecException codecException = asynchronousMediaCodecCallback.mediaCodecException;
                    if (codecException != null) {
                        asynchronousMediaCodecCallback.mediaCodecException = null;
                        throw codecException;
                    }
                    MediaCodec.CryptoException cryptoException = asynchronousMediaCodecCallback.mediaCodecCryptoException;
                    if (cryptoException != null) {
                        asynchronousMediaCodecCallback.mediaCodecCryptoException = null;
                        throw cryptoException;
                    }
                    if (asynchronousMediaCodecCallback.pendingFlushCount <= 0 && !asynchronousMediaCodecCallback.shutDown) {
                        z = false;
                        i = -1;
                        if (z) {
                            CircularIntArray circularIntArray = asynchronousMediaCodecCallback.availableInputBuffers;
                            int i2 = circularIntArray.head;
                            int i3 = circularIntArray.tail;
                            if (!(i2 == i3)) {
                                if (i2 == i3) {
                                    throw new ArrayIndexOutOfBoundsException();
                                }
                                i = ((int[]) circularIntArray.elements)[i2];
                                circularIntArray.head = (i2 + 1) & circularIntArray.capacityBitmask;
                            }
                        }
                    }
                    z = true;
                    i = -1;
                    if (z) {
                    }
                } finally {
                }
            }
            return i;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0030 A[Catch: all -> 0x0032, DONT_GENERATE, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:22:0x0034, B:26:0x003f, B:29:0x0043, B:31:0x0051, B:32:0x0078, B:35:0x006e, B:36:0x007a, B:37:0x007f, B:39:0x0080, B:40:0x0082, B:41:0x0083, B:42:0x0085, B:43:0x0086, B:44:0x0088), top: B:3:0x000e }] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0034 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:22:0x0034, B:26:0x003f, B:29:0x0043, B:31:0x0051, B:32:0x0078, B:35:0x006e, B:36:0x007a, B:37:0x007f, B:39:0x0080, B:40:0x0082, B:41:0x0083, B:42:0x0085, B:43:0x0086, B:44:0x0088), top: B:3:0x000e }] */
        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
            boolean z;
            int i;
            ((MediaCodecBufferEnqueuer) this.after).maybeThrowException();
            AsynchronousMediaCodecCallback asynchronousMediaCodecCallback = (AsynchronousMediaCodecCallback) this.before;
            synchronized (asynchronousMediaCodecCallback.lock) {
                try {
                    IllegalStateException illegalStateException = asynchronousMediaCodecCallback.internalException;
                    if (illegalStateException != null) {
                        asynchronousMediaCodecCallback.internalException = null;
                        throw illegalStateException;
                    }
                    MediaCodec.CodecException codecException = asynchronousMediaCodecCallback.mediaCodecException;
                    if (codecException != null) {
                        asynchronousMediaCodecCallback.mediaCodecException = null;
                        throw codecException;
                    }
                    MediaCodec.CryptoException cryptoException = asynchronousMediaCodecCallback.mediaCodecCryptoException;
                    if (cryptoException != null) {
                        asynchronousMediaCodecCallback.mediaCodecCryptoException = null;
                        throw cryptoException;
                    }
                    if (asynchronousMediaCodecCallback.pendingFlushCount <= 0 && !asynchronousMediaCodecCallback.shutDown) {
                        z = false;
                        i = -1;
                        if (z) {
                            CircularIntArray circularIntArray = asynchronousMediaCodecCallback.availableOutputBuffers;
                            int i2 = circularIntArray.head;
                            int i3 = circularIntArray.tail;
                            if (!(i2 == i3)) {
                                if (i2 == i3) {
                                    throw new ArrayIndexOutOfBoundsException();
                                }
                                i = ((int[]) circularIntArray.elements)[i2];
                                circularIntArray.head = circularIntArray.capacityBitmask & (i2 + 1);
                                if (i >= 0) {
                                    Log.checkStateNotNull(asynchronousMediaCodecCallback.currentFormat);
                                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) asynchronousMediaCodecCallback.bufferInfos.remove();
                                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                                } else if (i == -2) {
                                    asynchronousMediaCodecCallback.currentFormat = (MediaFormat) asynchronousMediaCodecCallback.formats.remove();
                                }
                            }
                        }
                    }
                    z = true;
                    i = -1;
                    if (z) {
                    }
                } finally {
                }
            }
            return i;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public void detachOutputSurface() {
            ((MediaCodec) this.node).detachOutputSurface();
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public void flush() {
            ((MediaCodecBufferEnqueuer) this.after).flush();
            ((MediaCodec) this.node).flush();
            AsynchronousMediaCodecCallback asynchronousMediaCodecCallback = (AsynchronousMediaCodecCallback) this.before;
            synchronized (asynchronousMediaCodecCallback.lock) {
                asynchronousMediaCodecCallback.pendingFlushCount++;
                Handler handler = asynchronousMediaCodecCallback.handler;
                int i = Util.SDK_INT;
                handler.post(new ComponentDialog$$ExternalSyntheticLambda1(14, asynchronousMediaCodecCallback));
            }
            ((MediaCodec) this.node).start();
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public ByteBuffer getInputBuffer(int i) {
            return ((MediaCodec) this.node).getInputBuffer(i);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public ByteBuffer getOutputBuffer(int i) {
            return ((MediaCodec) this.node).getOutputBuffer(i);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public MediaFormat getOutputFormat() {
            MediaFormat mediaFormat;
            AsynchronousMediaCodecCallback asynchronousMediaCodecCallback = (AsynchronousMediaCodecCallback) this.before;
            synchronized (asynchronousMediaCodecCallback.lock) {
                try {
                    mediaFormat = asynchronousMediaCodecCallback.currentFormat;
                    if (mediaFormat == null) {
                        throw new IllegalStateException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return mediaFormat;
        }

        public int obtainNextSequenceNumber() {
            int i;
            synchronized (this.node) {
                i = this.offset;
                this.offset = i + 1;
            }
            return i;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public void queueInputBuffer(int i, int i2, int i3, long j) {
            ((MediaCodecBufferEnqueuer) this.after).queueInputBuffer(i, i2, i3, j);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public void queueSecureInputBuffer(int i, CryptoInfo cryptoInfo, long j, int i2) {
            ((MediaCodecBufferEnqueuer) this.after).queueSecureInputBuffer(i, cryptoInfo, j, i2);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public boolean registerOnBufferAvailableListener(ViewModelProvider viewModelProvider) {
            AsynchronousMediaCodecCallback asynchronousMediaCodecCallback = (AsynchronousMediaCodecCallback) this.before;
            synchronized (asynchronousMediaCodecCallback.lock) {
                asynchronousMediaCodecCallback.onBufferAvailableListener = viewModelProvider;
            }
            return true;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public void release() {
            ImageLoader$Builder imageLoader$Builder;
            ImageLoader$Builder imageLoader$Builder2;
            ArrayList arrayList;
            switch (this.$r8$classId) {
                case 1:
                    try {
                        if (this.offset == 1) {
                            ((MediaCodecBufferEnqueuer) this.after).shutdown();
                            AsynchronousMediaCodecCallback asynchronousMediaCodecCallback = (AsynchronousMediaCodecCallback) this.before;
                            synchronized (asynchronousMediaCodecCallback.lock) {
                                asynchronousMediaCodecCallback.shutDown = true;
                                asynchronousMediaCodecCallback.callbackThread.quit();
                                asynchronousMediaCodecCallback.flushInternal();
                            }
                        }
                        this.offset = 2;
                        if (this.shouldAttachOnInsert) {
                            return;
                        }
                        try {
                            int i = Util.SDK_INT;
                            if (i >= 30 && i < 33) {
                                ((MediaCodec) this.node).stop();
                            }
                            if (i >= 35 && (imageLoader$Builder2 = (ImageLoader$Builder) this.this$0) != null) {
                                imageLoader$Builder2.removeMediaCodec((MediaCodec) this.node);
                            }
                            ((MediaCodec) this.node).release();
                            this.shouldAttachOnInsert = true;
                            return;
                        } finally {
                        }
                    } catch (Throwable th) {
                        if (!this.shouldAttachOnInsert) {
                            try {
                                int i2 = Util.SDK_INT;
                                if (i2 >= 30 && i2 < 33) {
                                    ((MediaCodec) this.node).stop();
                                }
                                if (i2 >= 35 && (imageLoader$Builder = (ImageLoader$Builder) this.this$0) != null) {
                                    imageLoader$Builder.removeMediaCodec((MediaCodec) this.node);
                                }
                                ((MediaCodec) this.node).release();
                                this.shouldAttachOnInsert = true;
                            } finally {
                            }
                        }
                        throw th;
                    }
                default:
                    synchronized (this.node) {
                        try {
                            this.shouldAttachOnInsert = true;
                            arrayList = new ArrayList(((ArrayMap) this.before).values());
                            ((ArrayMap) this.before).clear();
                            if (((ComponentDialog$$ExternalSyntheticLambda1) this.after) != null) {
                                Handler handler = (Handler) this.this$0;
                                handler.getClass();
                                handler.post((ComponentDialog$$ExternalSyntheticLambda1) this.after);
                                this.after = null;
                                this.this$0 = null;
                            }
                        } finally {
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((SequencedFutureManager$SequencedFuture) it.next()).setWithTheValueOfResultWhenClosed();
                    }
                    return;
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public void releaseOutputBuffer(int i) {
            ((MediaCodec) this.node).releaseOutputBuffer(i, false);
        }

        public void setFutureResult(int i, Object obj) {
            synchronized (this.node) {
                try {
                    SequencedFutureManager$SequencedFuture sequencedFutureManager$SequencedFuture = (SequencedFutureManager$SequencedFuture) ((ArrayMap) this.before).remove(Integer.valueOf(i));
                    if (sequencedFutureManager$SequencedFuture != null) {
                        if (SessionResult.class == obj.getClass()) {
                            sequencedFutureManager$SequencedFuture.set(obj);
                        } else {
                            Log.w("SequencedFutureManager", "Type mismatch, expected " + SessionResult.class + ", but was " + obj.getClass());
                        }
                    }
                    if (((ComponentDialog$$ExternalSyntheticLambda1) this.after) != null && ((ArrayMap) this.before).isEmpty()) {
                        release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public void setOnFrameRenderedListener(MediaCodecVideoRenderer.OnFrameRenderedListenerV23 onFrameRenderedListenerV23, Handler handler) {
            ((MediaCodec) this.node).setOnFrameRenderedListener(new SynchronousMediaCodecAdapter$$ExternalSyntheticLambda0(this, onFrameRenderedListenerV23, 1), handler);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public void setOutputSurface(Surface surface) {
            ((MediaCodec) this.node).setOutputSurface(surface);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public void setParameters(Bundle bundle) {
            ((MediaCodecBufferEnqueuer) this.after).setParameters(bundle);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public void setVideoScalingMode(int i) {
            ((MediaCodec) this.node).setVideoScalingMode(i);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
        public void releaseOutputBuffer(long j, int i) {
            ((MediaCodec) this.node).releaseOutputBuffer(i, j);
        }

        public Differ(MediaCodec mediaCodec, HandlerThread handlerThread, MediaCodecBufferEnqueuer mediaCodecBufferEnqueuer, ImageLoader$Builder imageLoader$Builder) {
            this.$r8$classId = 1;
            this.node = mediaCodec;
            this.before = new AsynchronousMediaCodecCallback(handlerThread);
            this.after = mediaCodecBufferEnqueuer;
            this.this$0 = imageLoader$Builder;
            this.offset = 0;
        }

        public Differ(NodeChain nodeChain, Modifier.Node node, int i, MutableVector mutableVector, MutableVector mutableVector2, boolean z) {
            this.$r8$classId = 0;
            this.this$0 = nodeChain;
            this.node = node;
            this.offset = i;
            this.before = mutableVector;
            this.after = mutableVector2;
            this.shouldAttachOnInsert = z;
        }
    }

    public NodeChain(LayoutNode layoutNode) {
        this.$r8$classId = 0;
        this.layoutNode = layoutNode;
        InnerNodeCoordinator innerNodeCoordinator = new InnerNodeCoordinator(layoutNode);
        this.innerCoordinator = innerNodeCoordinator;
        this.outerCoordinator = innerNodeCoordinator;
        TailModifierNode tailModifierNode = innerNodeCoordinator.tail;
        this.tail = tailModifierNode;
        this.head = tailModifierNode;
    }

    public static final void access$propagateCoordinator(NodeChain nodeChain, Modifier.Node node, NodeCoordinator nodeCoordinator) {
        nodeChain.getClass();
        for (Modifier.Node node2 = node.parent; node2 != null; node2 = node2.parent) {
            if (node2 == NodeChainKt.SentinelHead) {
                LayoutNode parent$ui_release = ((LayoutNode) nodeChain.layoutNode).getParent$ui_release();
                nodeCoordinator.wrappedBy = parent$ui_release != null ? (InnerNodeCoordinator) parent$ui_release.nodes.innerCoordinator : null;
                nodeChain.outerCoordinator = nodeCoordinator;
                return;
            } else {
                if ((node2.kindSet & 2) != 0) {
                    return;
                }
                node2.updateCoordinator$ui_release(nodeCoordinator);
            }
        }
    }

    public static Modifier.Node createAndInsertNodeAsChild(Modifier.Element element, Modifier.Node node) {
        Modifier.Node node2;
        if (element instanceof ModifierNodeElement) {
            node2 = ((ModifierNodeElement) element).create();
            node2.kindSet = NodeKindKt.calculateNodeKindSetFromIncludingDelegates(node2);
        } else {
            BackwardsCompatNode backwardsCompatNode = new BackwardsCompatNode();
            backwardsCompatNode.kindSet = NodeKindKt.calculateNodeKindSetFrom(element);
            backwardsCompatNode.element = element;
            backwardsCompatNode.readValues = new HashSet();
            node2 = backwardsCompatNode;
        }
        if (node2.isAttached) {
            TsUtil.throwIllegalStateException("A ModifierNodeElement cannot return an already attached node from create() ");
            throw null;
        }
        node2.insertedNodeAwaitingAttachForInvalidation = true;
        Modifier.Node node3 = node.child;
        if (node3 != null) {
            node3.parent = node2;
            node2.child = node3;
        }
        node.child = node2;
        node2.parent = node;
        return node2;
    }

    public static Modifier.Node detachAndRemoveNode(Modifier.Node node) {
        boolean z = node.isAttached;
        if (z) {
            MutableObjectIntMap mutableObjectIntMap = NodeKindKt.classToKindSetMap;
            if (!z) {
                TsUtil.throwIllegalStateException("autoInvalidateRemovedNode called on unattached node");
                throw null;
            }
            NodeKindKt.autoInvalidateNodeIncludingDelegates(node, -1, 2);
            node.runDetachLifecycle$ui_release();
            node.markAsDetached$ui_release();
        }
        Modifier.Node node2 = node.child;
        Modifier.Node node3 = node.parent;
        if (node2 != null) {
            node2.parent = node3;
            node.child = null;
        }
        if (node3 != null) {
            node3.child = node2;
            node.parent = null;
        }
        Intrinsics.checkNotNull(node3);
        return node3;
    }

    public static void updateNode(Modifier.Element element, Modifier.Element element2, Modifier.Node node) {
        if ((element instanceof ModifierNodeElement) && (element2 instanceof ModifierNodeElement)) {
            NodeChainKt$SentinelHead$1 nodeChainKt$SentinelHead$1 = NodeChainKt.SentinelHead;
            Intrinsics.checkNotNull(node, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((ModifierNodeElement) element2).update(node);
            if (node.isAttached) {
                NodeKindKt.autoInvalidateUpdatedNode(node);
                return;
            } else {
                node.updatedNodeAwaitingAttachForInvalidation = true;
                return;
            }
        }
        if (!(node instanceof BackwardsCompatNode)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) node;
        if (backwardsCompatNode.isAttached) {
            backwardsCompatNode.unInitializeModifier();
        }
        backwardsCompatNode.element = element2;
        backwardsCompatNode.kindSet = NodeKindKt.calculateNodeKindSetFrom(element2);
        if (backwardsCompatNode.isAttached) {
            backwardsCompatNode.initializeModifier(false);
        }
        if (node.isAttached) {
            NodeKindKt.autoInvalidateUpdatedNode(node);
        } else {
            node.updatedNodeAwaitingAttachForInvalidation = true;
        }
    }

    public void dispatchAbandons() {
        MutableScatterSet.MutableSetWrapper mutableSetWrapper = (MutableScatterSet.MutableSetWrapper) this.layoutNode;
        if (mutableSetWrapper.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = mutableSetWrapper.iterator();
            while (true) {
                GeneratorSequence$iterator$1 generatorSequence$iterator$1 = (GeneratorSequence$iterator$1) it;
                if (!generatorSequence$iterator$1.hasNext()) {
                    return;
                }
                RememberObserver rememberObserver = (RememberObserver) generatorSequence$iterator$1.next();
                generatorSequence$iterator$1.remove();
                rememberObserver.onAbandoned();
            }
        } finally {
            Trace.endSection();
        }
    }

    public void dispatchRememberObservers() {
        processPendingLeaving(Integer.MIN_VALUE);
        ArrayList arrayList = (ArrayList) this.outerCoordinator;
        boolean isEmpty = arrayList.isEmpty();
        MutableScatterSet.MutableSetWrapper mutableSetWrapper = (MutableScatterSet.MutableSetWrapper) this.layoutNode;
        if (!isEmpty) {
            Trace.beginSection("Compose:onForgotten");
            try {
                MutableScatterSet mutableScatterSet = (MutableScatterSet) this.head;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(size);
                    if (obj instanceof RememberObserver) {
                        mutableSetWrapper.remove(obj);
                        ((RememberObserver) obj).onForgotten();
                    }
                    if (obj instanceof ComposeNodeLifecycleCallback) {
                        if (mutableScatterSet == null || !mutableScatterSet.contains(obj)) {
                            ((ComposeNodeLifecycleCallback) obj).onDeactivate();
                        } else {
                            ((ComposeNodeLifecycleCallback) obj).onRelease();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.innerCoordinator;
        if (arrayList2.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:onRemembered");
        try {
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                RememberObserver rememberObserver = (RememberObserver) arrayList2.get(i);
                mutableSetWrapper.remove(rememberObserver);
                rememberObserver.onRemembered();
            }
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: has-H91voCI$ui_release, reason: not valid java name */
    public boolean m457hasH91voCI$ui_release(int i) {
        return (((Modifier.Node) this.head).aggregateChildKindSet & i) != 0;
    }

    public void processPendingLeaving(int i) {
        ArrayList arrayList = (ArrayList) this.current;
        if (arrayList.isEmpty()) {
            return;
        }
        int i2 = 0;
        ArrayList arrayList2 = null;
        int i3 = 0;
        MutableIntList mutableIntList = null;
        MutableIntList mutableIntList2 = null;
        while (true) {
            MutableIntList mutableIntList3 = (MutableIntList) this.cachedDiffer;
            if (i3 >= mutableIntList3._size) {
                break;
            }
            if (i <= mutableIntList3.get(i3)) {
                Object remove = arrayList.remove(i3);
                int removeAt = mutableIntList3.removeAt(i3);
                int removeAt2 = ((MutableIntList) this.buffer).removeAt(i3);
                if (arrayList2 == null) {
                    arrayList2 = CollectionsKt__CollectionsKt.mutableListOf(remove);
                    mutableIntList2 = new MutableIntList();
                    mutableIntList2.add(removeAt);
                    mutableIntList = new MutableIntList();
                    mutableIntList.add(removeAt2);
                } else {
                    Intrinsics.checkNotNull(mutableIntList, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                    Intrinsics.checkNotNull(mutableIntList2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                    arrayList2.add(remove);
                    mutableIntList2.add(removeAt);
                    mutableIntList.add(removeAt2);
                }
            } else {
                i3++;
            }
        }
        if (arrayList2 != null) {
            Intrinsics.checkNotNull(mutableIntList, "null cannot be cast to non-null type androidx.collection.MutableIntList");
            Intrinsics.checkNotNull(mutableIntList2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
            int size = arrayList2.size() - 1;
            while (i2 < size) {
                int i4 = i2 + 1;
                int size2 = arrayList2.size();
                for (int i5 = i4; i5 < size2; i5++) {
                    int i6 = mutableIntList2.get(i2);
                    int i7 = mutableIntList2.get(i5);
                    if (i6 < i7 || (i7 == i6 && mutableIntList.get(i2) < mutableIntList.get(i5))) {
                        Object obj = arrayList2.get(i2);
                        arrayList2.set(i2, arrayList2.get(i5));
                        arrayList2.set(i5, obj);
                        int i8 = mutableIntList.get(i2);
                        mutableIntList.set(i2, mutableIntList.get(i5));
                        mutableIntList.set(i5, i8);
                        int i9 = mutableIntList2.get(i2);
                        mutableIntList2.set(i2, mutableIntList2.get(i5));
                        mutableIntList2.set(i5, i9);
                    }
                }
                i2 = i4;
            }
            ((ArrayList) this.outerCoordinator).addAll(arrayList2);
        }
    }

    public void recordLeaving(Object obj, int i, int i2, int i3) {
        processPendingLeaving(i);
        if (i3 < 0 || i3 >= i) {
            ((ArrayList) this.outerCoordinator).add(obj);
            return;
        }
        ((ArrayList) this.current).add(obj);
        ((MutableIntList) this.buffer).add(i2);
        ((MutableIntList) this.cachedDiffer).add(i3);
    }

    public void runAttachLifecycle() {
        for (Modifier.Node node = (Modifier.Node) this.head; node != null; node = node.child) {
            node.runAttachLifecycle$ui_release();
            if (node.insertedNodeAwaitingAttachForInvalidation) {
                NodeKindKt.autoInvalidateInsertedNode(node);
            }
            if (node.updatedNodeAwaitingAttachForInvalidation) {
                NodeKindKt.autoInvalidateUpdatedNode(node);
            }
            node.insertedNodeAwaitingAttachForInvalidation = false;
            node.updatedNodeAwaitingAttachForInvalidation = false;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v16 ??, still in use, count: 1, list:
          (r11v16 ?? I:java.lang.Object) from 0x0020: IPUT (r11v16 ?? I:java.lang.Object), (r29v0 'this' ?? I:androidx.compose.ui.node.NodeChain A[IMMUTABLE_TYPE, THIS]) androidx.compose.ui.node.NodeChain.cachedDiffer java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public void structuralUpdate(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v16 ??, still in use, count: 1, list:
          (r11v16 ?? I:java.lang.Object) from 0x0020: IPUT (r11v16 ?? I:java.lang.Object), (r29v0 'this' ?? I:androidx.compose.ui.node.NodeChain A[IMMUTABLE_TYPE, THIS]) androidx.compose.ui.node.NodeChain.cachedDiffer java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public void syncCoordinators() {
        LayoutNode layoutNode;
        LayoutModifierNodeCoordinator layoutModifierNodeCoordinator;
        Modifier.Node node = ((TailModifierNode) this.tail).parent;
        NodeCoordinator nodeCoordinator = (InnerNodeCoordinator) this.innerCoordinator;
        Modifier.Node node2 = node;
        while (true) {
            layoutNode = (LayoutNode) this.layoutNode;
            if (node2 == null) {
                break;
            }
            LayoutModifierNode asLayoutModifierNode = Snake.asLayoutModifierNode(node2);
            if (asLayoutModifierNode != null) {
                NodeCoordinator nodeCoordinator2 = node2.coordinator;
                if (nodeCoordinator2 != null) {
                    LayoutModifierNodeCoordinator layoutModifierNodeCoordinator2 = (LayoutModifierNodeCoordinator) nodeCoordinator2;
                    LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator2.layoutModifierNode;
                    layoutModifierNodeCoordinator2.setLayoutModifierNode$ui_release(asLayoutModifierNode);
                    layoutModifierNodeCoordinator = layoutModifierNodeCoordinator2;
                    if (layoutModifierNode != node2) {
                        OwnedLayer ownedLayer = layoutModifierNodeCoordinator2.layer;
                        layoutModifierNodeCoordinator = layoutModifierNodeCoordinator2;
                        if (ownedLayer != null) {
                            ownedLayer.invalidate();
                            layoutModifierNodeCoordinator = layoutModifierNodeCoordinator2;
                        }
                    }
                } else {
                    LayoutModifierNodeCoordinator layoutModifierNodeCoordinator3 = new LayoutModifierNodeCoordinator(layoutNode, asLayoutModifierNode);
                    node2.updateCoordinator$ui_release(layoutModifierNodeCoordinator3);
                    layoutModifierNodeCoordinator = layoutModifierNodeCoordinator3;
                }
                nodeCoordinator.wrappedBy = layoutModifierNodeCoordinator;
                layoutModifierNodeCoordinator.wrapped = nodeCoordinator;
                nodeCoordinator = layoutModifierNodeCoordinator;
            } else {
                node2.updateCoordinator$ui_release(nodeCoordinator);
            }
            node2 = node2.parent;
        }
        LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
        nodeCoordinator.wrappedBy = parent$ui_release != null ? (InnerNodeCoordinator) parent$ui_release.nodes.innerCoordinator : null;
        this.outerCoordinator = nodeCoordinator;
    }

    public String toString() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                StringBuilder sb = new StringBuilder("[");
                Modifier.Node node = (Modifier.Node) this.head;
                TailModifierNode tailModifierNode = (TailModifierNode) this.tail;
                if (node == tailModifierNode) {
                    sb.append("]");
                } else {
                    while (true) {
                        if (node != null && node != tailModifierNode) {
                            sb.append(String.valueOf(node));
                            if (node.child == tailModifierNode) {
                                sb.append("]");
                            } else {
                                sb.append(",");
                                node = node.child;
                            }
                        }
                    }
                }
                String sb2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
                return sb2;
            default:
                return super.toString();
        }
    }

    public NodeChain(MutableScatterSet.MutableSetWrapper mutableSetWrapper) {
        this.$r8$classId = 1;
        this.layoutNode = mutableSetWrapper;
        this.innerCoordinator = new ArrayList();
        this.outerCoordinator = new ArrayList();
        this.tail = new ArrayList();
        this.current = new ArrayList();
        this.buffer = new MutableIntList();
        this.cachedDiffer = new MutableIntList();
    }
}
