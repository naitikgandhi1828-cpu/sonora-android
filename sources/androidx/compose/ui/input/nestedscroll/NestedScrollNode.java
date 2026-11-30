package androidx.compose.ui.input.nestedscroll;

import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.unit.Velocity;
import coil.ImageLoader$Builder;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class NestedScrollNode extends Modifier.Node implements TraversableNode, NestedScrollConnection {
    public NestedScrollConnection connection;
    public ImageLoader$Builder resolvedDispatcher;
    public final String traverseKey;

    public NestedScrollNode(NestedScrollConnection nestedScrollConnection, ImageLoader$Builder imageLoader$Builder) {
        this.connection = nestedScrollConnection;
        this.resolvedDispatcher = imageLoader$Builder == null ? new ImageLoader$Builder(6) : imageLoader$Builder;
        this.traverseKey = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    public final CoroutineScope getNestedCoroutineScope() {
        NestedScrollNode nestedScrollNode = this.isAttached ? (NestedScrollNode) Snake.findNearestAncestor(this) : null;
        if (nestedScrollNode != null) {
            return nestedScrollNode.getNestedCoroutineScope();
        }
        CoroutineScope coroutineScope = (CoroutineScope) this.resolvedDispatcher.options;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public final Object getTraverseKey() {
        return this.traverseKey;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        ImageLoader$Builder imageLoader$Builder = this.resolvedDispatcher;
        imageLoader$Builder.applicationContext = this;
        imageLoader$Builder.defaults = new Pending$keyMap$2(28, this);
        imageLoader$Builder.options = getCoroutineScope();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        ImageLoader$Builder imageLoader$Builder = this.resolvedDispatcher;
        if (((NestedScrollNode) imageLoader$Builder.applicationContext) == this) {
            imageLoader$Builder.applicationContext = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo64onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        NestedScrollNode$onPostFling$1 nestedScrollNode$onPostFling$1;
        int i;
        long j3;
        long j4;
        long j5;
        NestedScrollNode nestedScrollNode;
        long j6;
        long j7;
        NestedScrollNode nestedScrollNode2 = this;
        if (continuation instanceof NestedScrollNode$onPostFling$1) {
            nestedScrollNode$onPostFling$1 = (NestedScrollNode$onPostFling$1) continuation;
            int i2 = nestedScrollNode$onPostFling$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nestedScrollNode$onPostFling$1.label = i2 - Integer.MIN_VALUE;
                Object obj = nestedScrollNode$onPostFling$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = nestedScrollNode$onPostFling$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    NestedScrollConnection nestedScrollConnection = nestedScrollNode2.connection;
                    nestedScrollNode$onPostFling$1.L$0 = nestedScrollNode2;
                    j3 = j;
                    nestedScrollNode$onPostFling$1.J$0 = j3;
                    j4 = j2;
                    nestedScrollNode$onPostFling$1.J$1 = j4;
                    nestedScrollNode$onPostFling$1.label = 1;
                    obj = nestedScrollConnection.mo64onPostFlingRZ2iAVY(j, j2, nestedScrollNode$onPostFling$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j7 = nestedScrollNode$onPostFling$1.J$0;
                        ResultKt.throwOnFailure(obj);
                        j6 = ((Velocity) obj).packedValue;
                        j5 = j7;
                        return new Velocity(Velocity.m599plusAH228Gc(j5, j6));
                    }
                    long j8 = nestedScrollNode$onPostFling$1.J$1;
                    long j9 = nestedScrollNode$onPostFling$1.J$0;
                    nestedScrollNode2 = nestedScrollNode$onPostFling$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    j4 = j8;
                    j3 = j9;
                }
                j5 = ((Velocity) obj).packedValue;
                boolean z = nestedScrollNode2.isAttached;
                nestedScrollNode = (z || !z) ? null : (NestedScrollNode) Snake.findNearestAncestor(nestedScrollNode2);
                if (nestedScrollNode != null) {
                    j6 = 0;
                    return new Velocity(Velocity.m599plusAH228Gc(j5, j6));
                }
                long m599plusAH228Gc = Velocity.m599plusAH228Gc(j3, j5);
                long m598minusAH228Gc = Velocity.m598minusAH228Gc(j4, j5);
                nestedScrollNode$onPostFling$1.L$0 = null;
                nestedScrollNode$onPostFling$1.J$0 = j5;
                nestedScrollNode$onPostFling$1.label = 2;
                obj = nestedScrollNode.mo64onPostFlingRZ2iAVY(m599plusAH228Gc, m598minusAH228Gc, nestedScrollNode$onPostFling$1);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                j7 = j5;
                j6 = ((Velocity) obj).packedValue;
                j5 = j7;
                return new Velocity(Velocity.m599plusAH228Gc(j5, j6));
            }
        }
        nestedScrollNode$onPostFling$1 = new NestedScrollNode$onPostFling$1(this, (ContinuationImpl) continuation);
        Object obj2 = nestedScrollNode$onPostFling$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = nestedScrollNode$onPostFling$1.label;
        if (i != 0) {
        }
        j5 = ((Velocity) obj2).packedValue;
        boolean z2 = nestedScrollNode2.isAttached;
        if (z2) {
        }
        if (nestedScrollNode != null) {
        }
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo65onPostScrollDzOQY0M(int i, long j, long j2) {
        long mo65onPostScrollDzOQY0M = this.connection.mo65onPostScrollDzOQY0M(i, j, j2);
        boolean z = this.isAttached;
        NestedScrollNode nestedScrollNode = null;
        if (z && z) {
            nestedScrollNode = (NestedScrollNode) Snake.findNearestAncestor(this);
        }
        NestedScrollNode nestedScrollNode2 = nestedScrollNode;
        return Offset.m285plusMKHz9U(mo65onPostScrollDzOQY0M, nestedScrollNode2 != null ? nestedScrollNode2.mo65onPostScrollDzOQY0M(i, Offset.m285plusMKHz9U(j, mo65onPostScrollDzOQY0M), Offset.m284minusMKHz9U(j2, mo65onPostScrollDzOQY0M)) : 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo222onPreFlingQWom1Mo(long j, Continuation continuation) {
        NestedScrollNode$onPreFling$1 nestedScrollNode$onPreFling$1;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        int i;
        long j2;
        long j3;
        if (continuation instanceof NestedScrollNode$onPreFling$1) {
            nestedScrollNode$onPreFling$1 = (NestedScrollNode$onPreFling$1) continuation;
            int i2 = nestedScrollNode$onPreFling$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nestedScrollNode$onPreFling$1.label = i2 - Integer.MIN_VALUE;
                obj = nestedScrollNode$onPreFling$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = nestedScrollNode$onPreFling$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean z = this.isAttached;
                    NestedScrollNode nestedScrollNode = (z && z) ? (NestedScrollNode) Snake.findNearestAncestor(this) : null;
                    if (nestedScrollNode == null) {
                        j2 = 0;
                        long j4 = j;
                        NestedScrollNode nestedScrollNode2 = this;
                        j3 = j2;
                        NestedScrollConnection nestedScrollConnection = nestedScrollNode2.connection;
                        long m598minusAH228Gc = Velocity.m598minusAH228Gc(j4, j3);
                        nestedScrollNode$onPreFling$1.L$0 = null;
                        nestedScrollNode$onPreFling$1.J$0 = j3;
                        nestedScrollNode$onPreFling$1.label = 2;
                        obj = nestedScrollConnection.mo222onPreFlingQWom1Mo(m598minusAH228Gc, nestedScrollNode$onPreFling$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return new Velocity(Velocity.m599plusAH228Gc(j3, ((Velocity) obj).packedValue));
                    }
                    nestedScrollNode$onPreFling$1.L$0 = this;
                    nestedScrollNode$onPreFling$1.J$0 = j;
                    nestedScrollNode$onPreFling$1.label = 1;
                    obj = nestedScrollNode.mo222onPreFlingQWom1Mo(j, nestedScrollNode$onPreFling$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j3 = nestedScrollNode$onPreFling$1.J$0;
                        ResultKt.throwOnFailure(obj);
                        return new Velocity(Velocity.m599plusAH228Gc(j3, ((Velocity) obj).packedValue));
                    }
                    j = nestedScrollNode$onPreFling$1.J$0;
                    this = nestedScrollNode$onPreFling$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                j2 = ((Velocity) obj).packedValue;
                long j42 = j;
                NestedScrollNode nestedScrollNode22 = this;
                j3 = j2;
                NestedScrollConnection nestedScrollConnection2 = nestedScrollNode22.connection;
                long m598minusAH228Gc2 = Velocity.m598minusAH228Gc(j42, j3);
                nestedScrollNode$onPreFling$1.L$0 = null;
                nestedScrollNode$onPreFling$1.J$0 = j3;
                nestedScrollNode$onPreFling$1.label = 2;
                obj = nestedScrollConnection2.mo222onPreFlingQWom1Mo(m598minusAH228Gc2, nestedScrollNode$onPreFling$1);
                if (obj == coroutineSingletons) {
                }
                return new Velocity(Velocity.m599plusAH228Gc(j3, ((Velocity) obj).packedValue));
            }
        }
        nestedScrollNode$onPreFling$1 = new NestedScrollNode$onPreFling$1(this, (ContinuationImpl) continuation);
        obj = nestedScrollNode$onPreFling$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = nestedScrollNode$onPreFling$1.label;
        if (i != 0) {
        }
        j2 = ((Velocity) obj).packedValue;
        long j422 = j;
        NestedScrollNode nestedScrollNode222 = this;
        j3 = j2;
        NestedScrollConnection nestedScrollConnection22 = nestedScrollNode222.connection;
        long m598minusAH228Gc22 = Velocity.m598minusAH228Gc(j422, j3);
        nestedScrollNode$onPreFling$1.L$0 = null;
        nestedScrollNode$onPreFling$1.J$0 = j3;
        nestedScrollNode$onPreFling$1.label = 2;
        obj = nestedScrollConnection22.mo222onPreFlingQWom1Mo(m598minusAH228Gc22, nestedScrollNode$onPreFling$1);
        if (obj == coroutineSingletons) {
        }
        return new Velocity(Velocity.m599plusAH228Gc(j3, ((Velocity) obj).packedValue));
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public final long mo208onPreScrollOzD1aCk(long j, int i) {
        boolean z = this.isAttached;
        NestedScrollNode nestedScrollNode = null;
        if (z && z) {
            nestedScrollNode = (NestedScrollNode) Snake.findNearestAncestor(this);
        }
        long mo208onPreScrollOzD1aCk = nestedScrollNode != null ? nestedScrollNode.mo208onPreScrollOzD1aCk(j, i) : 0L;
        return Offset.m285plusMKHz9U(mo208onPreScrollOzD1aCk, this.connection.mo208onPreScrollOzD1aCk(Offset.m284minusMKHz9U(j, mo208onPreScrollOzD1aCk), i));
    }
}
