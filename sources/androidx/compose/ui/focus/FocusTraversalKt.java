package androidx.compose.ui.focus;

import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState;
import androidx.compose.material3.AlertDialogKt$AlertDialogFlowRow$1$1;
import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.BeyondBoundsLayout$BeyondBoundsScope;
import androidx.compose.ui.layout.BeyondBoundsLayoutKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.node.TailModifierNode;
import androidx.compose.ui.platform.AndroidComposeView;
import coil.network.HttpException;
import com.google.android.gms.tasks.zzr;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.IntRange;

/* loaded from: classes.dex */
public abstract class FocusTraversalKt {
    public static final int[] tempCoordinates = new int[2];

    public static final boolean backwardFocusSearch(FocusTargetNode focusTargetNode, AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2) {
        int ordinal = focusTargetNode.getFocusState().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                FocusTargetNode activeChild = getActiveChild(focusTargetNode);
                if (activeChild == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int ordinal2 = activeChild.getFocusState().ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1) {
                        if (ordinal2 != 2) {
                            if (ordinal2 != 3) {
                                throw new HttpException();
                            }
                            throw new IllegalStateException("ActiveParent must have a focusedChild");
                        }
                    } else if (!backwardFocusSearch(activeChild, appBarKt$settleAppBar$2) && !m264generateAndSearchChildren4C6V_qg(focusTargetNode, activeChild, 2, appBarKt$settleAppBar$2) && (!activeChild.fetchFocusProperties$ui_release().canFocus || !((Boolean) appBarKt$settleAppBar$2.invoke(activeChild)).booleanValue())) {
                        return false;
                    }
                }
                return m264generateAndSearchChildren4C6V_qg(focusTargetNode, activeChild, 2, appBarKt$settleAppBar$2);
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new HttpException();
                }
                if (!pickChildForBackwardSearch(focusTargetNode, appBarKt$settleAppBar$2)) {
                    if (!(focusTargetNode.fetchFocusProperties$ui_release().canFocus ? ((Boolean) appBarKt$settleAppBar$2.invoke(focusTargetNode)).booleanValue() : false)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return pickChildForBackwardSearch(focusTargetNode, appBarKt$settleAppBar$2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x005b, code lost:
    
        if (androidx.compose.ui.focus.FocusDirection.m254equalsimpl0(r19, 3) != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (androidx.compose.ui.focus.FocusDirection.m254equalsimpl0(r19, 4) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0068, code lost:
    
        if (androidx.compose.ui.focus.FocusDirection.m254equalsimpl0(r19, 3) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006a, code lost:
    
        r1 = r0 - r17.right;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008d, code lost:
    
        r1 = java.lang.Math.max(0.0f, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0096, code lost:
    
        if (androidx.compose.ui.focus.FocusDirection.m254equalsimpl0(r19, 3) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0098, code lost:
    
        r0 = r0 - r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00bc, code lost:
    
        if (r1 >= java.lang.Math.max(1.0f, r0)) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (androidx.compose.ui.focus.FocusDirection.m254equalsimpl0(r19, 4) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a0, code lost:
    
        r0 = r2 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a7, code lost:
    
        if (androidx.compose.ui.focus.FocusDirection.m254equalsimpl0(r19, 5) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a9, code lost:
    
        r0 = r5 - r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b0, code lost:
    
        if (androidx.compose.ui.focus.FocusDirection.m254equalsimpl0(r19, 6) == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b2, code lost:
    
        r0 = r13 - r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c7, code lost:
    
        throw new java.lang.IllegalStateException("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0073, code lost:
    
        if (androidx.compose.ui.focus.FocusDirection.m254equalsimpl0(r19, 4) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        r1 = r17.left - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
    
        if (androidx.compose.ui.focus.FocusDirection.m254equalsimpl0(r19, 5) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007f, code lost:
    
        r1 = r5 - r17.bottom;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0088, code lost:
    
        if (androidx.compose.ui.focus.FocusDirection.m254equalsimpl0(r19, 6) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008a, code lost:
    
        r1 = r17.top - r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cd, code lost:
    
        throw new java.lang.IllegalStateException("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x003f, code lost:
    
        if (r7 <= r14) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x004a, code lost:
    
        if (r5 >= r13) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0055, code lost:
    
        if (r15 <= r12) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0034, code lost:
    
        if (r0 >= r2) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x00be, code lost:
    
        return true;
     */
    /* renamed from: beamBeats-I7lrPNg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m260beamBeatsI7lrPNg(Rect rect, Rect rect2, Rect rect3, int i) {
        if (!beamBeats_I7lrPNg$inSourceBeam(i, rect3, rect) && beamBeats_I7lrPNg$inSourceBeam(i, rect2, rect)) {
            boolean m254equalsimpl0 = FocusDirection.m254equalsimpl0(i, 3);
            float f = rect3.top;
            float f2 = rect3.bottom;
            float f3 = rect3.left;
            float f4 = rect3.right;
            float f5 = rect.bottom;
            float f6 = rect.top;
            float f7 = rect.right;
            float f8 = rect.left;
            if (!m254equalsimpl0) {
                if (!FocusDirection.m254equalsimpl0(i, 4)) {
                    if (!FocusDirection.m254equalsimpl0(i, 5)) {
                        if (!FocusDirection.m254equalsimpl0(i, 6)) {
                            throw new IllegalStateException("This function should only be used for 2-D focus search");
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean beamBeats_I7lrPNg$inSourceBeam(int i, Rect rect, Rect rect2) {
        if (FocusDirection.m254equalsimpl0(i, 3) ? true : FocusDirection.m254equalsimpl0(i, 4)) {
            if (rect.bottom > rect2.top && rect.top < rect2.bottom) {
                return true;
            }
        } else {
            if (!(FocusDirection.m254equalsimpl0(i, 5) ? true : FocusDirection.m254equalsimpl0(i, 6))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (rect.right > rect2.left && rect.left < rect2.right) {
                return true;
            }
        }
        return false;
    }

    public static final Rect calculateBoundingRect(View view) {
        int[] iArr = tempCoordinates;
        view.getLocationInWindow(iArr);
        float f = iArr[0];
        return new Rect(f, iArr[1], view.getWidth() + f, iArr[1] + view.getHeight());
    }

    public static final boolean clearFocus(FocusTargetNode focusTargetNode, boolean z, boolean z2) {
        int ordinal = focusTargetNode.getFocusState().ordinal();
        FocusStateImpl focusStateImpl = FocusStateImpl.Inactive;
        if (ordinal == 0) {
            focusTargetNode.setFocusState(focusStateImpl);
            if (z2) {
                refreshFocusEventNodes(focusTargetNode);
            }
        } else if (ordinal == 1) {
            FocusTargetNode activeChild = getActiveChild(focusTargetNode);
            if (!(activeChild != null ? clearFocus(activeChild, z, z2) : true)) {
                return false;
            }
            focusTargetNode.setFocusState(focusStateImpl);
            if (z2) {
                refreshFocusEventNodes(focusTargetNode);
            }
        } else {
            if (ordinal == 2) {
                if (!z) {
                    return z;
                }
                focusTargetNode.setFocusState(focusStateImpl);
                if (!z2) {
                    return z;
                }
                refreshFocusEventNodes(focusTargetNode);
                return z;
            }
            if (ordinal != 3) {
                throw new HttpException();
            }
        }
        return true;
    }

    public static final void collectAccessibleChildren(FocusTargetNode focusTargetNode, MutableVector mutableVector) {
        Modifier.Node node = focusTargetNode.node;
        if (!node.isAttached) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node2 = node.child;
        if (node2 == null) {
            Snake.access$addLayoutNodeChildren(mutableVector2, node);
        } else {
            mutableVector2.add(node2);
        }
        while (mutableVector2.isNotEmpty()) {
            Modifier.Node node3 = (Modifier.Node) mutableVector2.removeAt(mutableVector2.size - 1);
            if ((node3.aggregateChildKindSet & 1024) == 0) {
                Snake.access$addLayoutNodeChildren(mutableVector2, node3);
            } else {
                while (true) {
                    if (node3 == null) {
                        break;
                    }
                    if ((node3.kindSet & 1024) != 0) {
                        MutableVector mutableVector3 = null;
                        while (node3 != null) {
                            if (node3 instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) node3;
                                if (focusTargetNode2.isAttached && !Snake.requireLayoutNode(focusTargetNode2).isDeactivated) {
                                    if (focusTargetNode2.fetchFocusProperties$ui_release().canFocus) {
                                        mutableVector.add(focusTargetNode2);
                                    } else {
                                        collectAccessibleChildren(focusTargetNode2, mutableVector);
                                    }
                                }
                            } else if ((node3.kindSet & 1024) != 0 && (node3 instanceof DelegatingNode)) {
                                int i = 0;
                                for (Modifier.Node node4 = ((DelegatingNode) node3).delegate; node4 != null; node4 = node4.child) {
                                    if ((node4.kindSet & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            node3 = node4;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (node3 != null) {
                                                mutableVector3.add(node3);
                                                node3 = null;
                                            }
                                            mutableVector3.add(node4);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            node3 = Snake.access$pop(mutableVector3);
                        }
                    } else {
                        node3 = node3.child;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0035, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final FocusTargetNode findActiveFocusNode(FocusTargetNode focusTargetNode) {
        int ordinal = focusTargetNode.getFocusState().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                Modifier.Node node = focusTargetNode.node;
                if (!node.isAttached) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
                Modifier.Node node2 = node.child;
                if (node2 == null) {
                    Snake.access$addLayoutNodeChildren(mutableVector, node);
                } else {
                    mutableVector.add(node2);
                }
                while (mutableVector.isNotEmpty()) {
                    Modifier.Node node3 = (Modifier.Node) mutableVector.removeAt(mutableVector.size - 1);
                    if ((node3.aggregateChildKindSet & 1024) == 0) {
                        Snake.access$addLayoutNodeChildren(mutableVector, node3);
                    } else {
                        while (true) {
                            if (node3 == null) {
                                break;
                            }
                            if ((node3.kindSet & 1024) != 0) {
                                MutableVector mutableVector2 = null;
                                while (node3 != null) {
                                    if (node3 instanceof FocusTargetNode) {
                                        FocusTargetNode findActiveFocusNode = findActiveFocusNode((FocusTargetNode) node3);
                                        if (findActiveFocusNode != null) {
                                            return findActiveFocusNode;
                                        }
                                    } else if ((node3.kindSet & 1024) != 0 && (node3 instanceof DelegatingNode)) {
                                        int i = 0;
                                        for (Modifier.Node node4 = ((DelegatingNode) node3).delegate; node4 != null; node4 = node4.child) {
                                            if ((node4.kindSet & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    node3 = node4;
                                                } else {
                                                    if (mutableVector2 == null) {
                                                        mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (node3 != null) {
                                                        mutableVector2.add(node3);
                                                        node3 = null;
                                                    }
                                                    mutableVector2.add(node4);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    node3 = Snake.access$pop(mutableVector2);
                                }
                            } else {
                                node3 = node3.child;
                            }
                        }
                    }
                }
                return null;
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return null;
                }
                throw new HttpException();
            }
        }
        return focusTargetNode;
    }

    /* renamed from: findBestCandidate-4WY_MpI, reason: not valid java name */
    public static final FocusTargetNode m261findBestCandidate4WY_MpI(MutableVector mutableVector, Rect rect, int i) {
        Rect translate;
        if (FocusDirection.m254equalsimpl0(i, 3)) {
            translate = rect.translate(rect.getWidth() + 1, 0.0f);
        } else if (FocusDirection.m254equalsimpl0(i, 4)) {
            translate = rect.translate(-(rect.getWidth() + 1), 0.0f);
        } else if (FocusDirection.m254equalsimpl0(i, 5)) {
            translate = rect.translate(0.0f, rect.getHeight() + 1);
        } else {
            if (!FocusDirection.m254equalsimpl0(i, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            translate = rect.translate(0.0f, -(rect.getHeight() + 1));
        }
        int i2 = mutableVector.size;
        FocusTargetNode focusTargetNode = null;
        if (i2 > 0) {
            Object[] objArr = mutableVector.content;
            int i3 = 0;
            do {
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) objArr[i3];
                if (isEligibleForFocusSearch(focusTargetNode2)) {
                    Rect focusRect = focusRect(focusTargetNode2);
                    if (isBetterCandidate_I7lrPNg$isCandidate(i, focusRect, rect) && (!isBetterCandidate_I7lrPNg$isCandidate(i, translate, rect) || m260beamBeatsI7lrPNg(rect, focusRect, translate, i) || (!m260beamBeatsI7lrPNg(rect, translate, focusRect, i) && isBetterCandidate_I7lrPNg$weightedDistance(i, rect, focusRect) < isBetterCandidate_I7lrPNg$weightedDistance(i, rect, translate)))) {
                        focusTargetNode = focusTargetNode2;
                        translate = focusRect;
                    }
                }
                i3++;
            } while (i3 < i2);
        }
        return focusTargetNode;
    }

    /* renamed from: findChildCorrespondingToFocusEnter--OM-vw8, reason: not valid java name */
    public static final boolean m262findChildCorrespondingToFocusEnterOMvw8(FocusTargetNode focusTargetNode, int i, Function1 function1) {
        Rect rect;
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16]);
        collectAccessibleChildren(focusTargetNode, mutableVector);
        if (mutableVector.size <= 1) {
            FocusTargetNode focusTargetNode2 = (FocusTargetNode) (mutableVector.isEmpty() ? null : mutableVector.content[0]);
            if (focusTargetNode2 != null) {
                return ((Boolean) function1.invoke(focusTargetNode2)).booleanValue();
            }
            return false;
        }
        if (FocusDirection.m254equalsimpl0(i, 7)) {
            i = 4;
        }
        if (FocusDirection.m254equalsimpl0(i, 4) ? true : FocusDirection.m254equalsimpl0(i, 6)) {
            Rect focusRect = focusRect(focusTargetNode);
            float f = focusRect.top;
            float f2 = focusRect.left;
            rect = new Rect(f2, f, f2, f);
        } else {
            if (!(FocusDirection.m254equalsimpl0(i, 3) ? true : FocusDirection.m254equalsimpl0(i, 5))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            Rect focusRect2 = focusRect(focusTargetNode);
            float f3 = focusRect2.bottom;
            float f4 = focusRect2.right;
            rect = new Rect(f4, f3, f4, f3);
        }
        FocusTargetNode m261findBestCandidate4WY_MpI = m261findBestCandidate4WY_MpI(mutableVector, rect, i);
        if (m261findBestCandidate4WY_MpI != null) {
            return ((Boolean) function1.invoke(m261findBestCandidate4WY_MpI)).booleanValue();
        }
        return false;
    }

    public static final Rect focusRect(FocusTargetNode focusTargetNode) {
        NodeCoordinator nodeCoordinator = focusTargetNode.coordinator;
        return nodeCoordinator != null ? LayoutIdKt.findRootCoordinates(nodeCoordinator).localBoundingBoxOf(nodeCoordinator, false) : Rect.Zero;
    }

    public static final Modifier focusRequester(Modifier modifier, FocusRequester focusRequester) {
        return modifier.then(new FocusRequesterElement(focusRequester));
    }

    public static final boolean forwardFocusSearch(FocusTargetNode focusTargetNode, AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2) {
        int ordinal = focusTargetNode.getFocusState().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                FocusTargetNode activeChild = getActiveChild(focusTargetNode);
                if (activeChild != null) {
                    return forwardFocusSearch(activeChild, appBarKt$settleAppBar$2) || m264generateAndSearchChildren4C6V_qg(focusTargetNode, activeChild, 1, appBarKt$settleAppBar$2);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return focusTargetNode.fetchFocusProperties$ui_release().canFocus ? ((Boolean) appBarKt$settleAppBar$2.invoke(focusTargetNode)).booleanValue() : pickChildForForwardSearch(focusTargetNode, appBarKt$settleAppBar$2);
                }
                throw new HttpException();
            }
        }
        return pickChildForForwardSearch(focusTargetNode, appBarKt$settleAppBar$2);
    }

    /* renamed from: generateAndSearchChildren-4C6V_qg, reason: not valid java name */
    public static final boolean m264generateAndSearchChildren4C6V_qg(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i, AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2) {
        if (m271searchChildren4C6V_qg(focusTargetNode, focusTargetNode2, i, appBarKt$settleAppBar$2)) {
            return true;
        }
        Boolean bool = (Boolean) m269searchBeyondBoundsOMvw8(focusTargetNode, i, new AlertDialogKt$AlertDialogFlowRow$1$1.AnonymousClass2(focusTargetNode, focusTargetNode2, i, appBarKt$settleAppBar$2, 5));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x001e, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final FocusTargetNode getActiveChild(FocusTargetNode focusTargetNode) {
        int ordinal;
        Modifier.Node node = focusTargetNode.node;
        boolean z = node.isAttached;
        if (!z) {
            return null;
        }
        if (!z) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node2 = node.child;
        if (node2 == null) {
            Snake.access$addLayoutNodeChildren(mutableVector, node);
        } else {
            mutableVector.add(node2);
        }
        while (mutableVector.isNotEmpty()) {
            Modifier.Node node3 = (Modifier.Node) mutableVector.removeAt(mutableVector.size - 1);
            if ((node3.aggregateChildKindSet & 1024) == 0) {
                Snake.access$addLayoutNodeChildren(mutableVector, node3);
            } else {
                while (true) {
                    if (node3 == null) {
                        break;
                    }
                    if ((node3.kindSet & 1024) != 0) {
                        MutableVector mutableVector2 = null;
                        while (node3 != null) {
                            if (node3 instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) node3;
                                if (focusTargetNode2.node.isAttached && ((ordinal = focusTargetNode2.getFocusState().ordinal()) == 0 || ordinal == 1 || ordinal == 2)) {
                                    return focusTargetNode2;
                                }
                            } else if ((node3.kindSet & 1024) != 0 && (node3 instanceof DelegatingNode)) {
                                int i = 0;
                                for (Modifier.Node node4 = ((DelegatingNode) node3).delegate; node4 != null; node4 = node4.child) {
                                    if ((node4.kindSet & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            node3 = node4;
                                        } else {
                                            if (mutableVector2 == null) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (node3 != null) {
                                                mutableVector2.add(node3);
                                                node3 = null;
                                            }
                                            mutableVector2.add(node4);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            node3 = Snake.access$pop(mutableVector2);
                        }
                    } else {
                        node3 = node3.child;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0075, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final FocusStateImpl getFocusState(FocusEventModifierNode focusEventModifierNode) {
        FocusStateImpl focusState;
        Modifier.Node node = (Modifier.Node) focusEventModifierNode;
        Modifier.Node node2 = node.node;
        MutableVector mutableVector = null;
        while (true) {
            int i = 0;
            if (node2 == null) {
                Modifier.Node node3 = node.node;
                if (!node3.isAttached) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
                Modifier.Node node4 = node3.child;
                if (node4 == null) {
                    Snake.access$addLayoutNodeChildren(mutableVector2, node3);
                } else {
                    mutableVector2.add(node4);
                }
                while (mutableVector2.isNotEmpty()) {
                    Modifier.Node node5 = (Modifier.Node) mutableVector2.removeAt(mutableVector2.size - 1);
                    if ((node5.aggregateChildKindSet & 1024) == 0) {
                        Snake.access$addLayoutNodeChildren(mutableVector2, node5);
                    } else {
                        while (true) {
                            if (node5 == null) {
                                break;
                            }
                            if ((node5.kindSet & 1024) != 0) {
                                MutableVector mutableVector3 = null;
                                while (node5 != null) {
                                    if (node5 instanceof FocusTargetNode) {
                                        FocusStateImpl focusState2 = ((FocusTargetNode) node5).getFocusState();
                                        int ordinal = focusState2.ordinal();
                                        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
                                            return focusState2;
                                        }
                                    } else if ((node5.kindSet & 1024) != 0 && (node5 instanceof DelegatingNode)) {
                                        int i2 = 0;
                                        for (Modifier.Node node6 = ((DelegatingNode) node5).delegate; node6 != null; node6 = node6.child) {
                                            if ((node6.kindSet & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    node5 = node6;
                                                } else {
                                                    if (mutableVector3 == null) {
                                                        mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (node5 != null) {
                                                        mutableVector3.add(node5);
                                                        node5 = null;
                                                    }
                                                    mutableVector3.add(node6);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    node5 = Snake.access$pop(mutableVector3);
                                }
                            } else {
                                node5 = node5.child;
                            }
                        }
                    }
                }
                return FocusStateImpl.Inactive;
            }
            if (node2 instanceof FocusTargetNode) {
                focusState = ((FocusTargetNode) node2).getFocusState();
                int ordinal2 = focusState.ordinal();
                if (ordinal2 == 0 || ordinal2 == 1 || ordinal2 == 2) {
                    break;
                }
            } else if ((node2.kindSet & 1024) != 0 && (node2 instanceof DelegatingNode)) {
                for (Modifier.Node node7 = ((DelegatingNode) node2).delegate; node7 != null; node7 = node7.child) {
                    if ((node7.kindSet & 1024) != 0) {
                        i++;
                        if (i == 1) {
                            node2 = node7;
                        } else {
                            if (mutableVector == null) {
                                mutableVector = new MutableVector(new Modifier.Node[16]);
                            }
                            if (node2 != null) {
                                mutableVector.add(node2);
                                node2 = null;
                            }
                            mutableVector.add(node7);
                        }
                    }
                }
                if (i == 1) {
                }
            }
            node2 = Snake.access$pop(mutableVector);
        }
        return focusState;
    }

    public static final void grantFocus(FocusTargetNode focusTargetNode) {
        Snake.observeReads(focusTargetNode, new FocusTransactionsKt$grantFocus$1(focusTargetNode, 0));
        int ordinal = focusTargetNode.getFocusState().ordinal();
        if (ordinal == 1 || ordinal == 3) {
            focusTargetNode.setFocusState(FocusStateImpl.Active);
        }
    }

    public static final void invalidateFocusTarget(FocusTargetNode focusTargetNode) {
        FocusInvalidationManager focusInvalidationManager = ((FocusOwnerImpl) ((AndroidComposeView) Snake.requireOwner(focusTargetNode)).getFocusOwner()).focusInvalidationManager;
        focusInvalidationManager.scheduleInvalidation(focusInvalidationManager.focusTargetNodes, focusTargetNode);
    }

    public static final boolean isBetterCandidate_I7lrPNg$isCandidate(int i, Rect rect, Rect rect2) {
        boolean m254equalsimpl0 = FocusDirection.m254equalsimpl0(i, 3);
        float f = rect.left;
        float f2 = rect.right;
        if (m254equalsimpl0) {
            float f3 = rect2.right;
            float f4 = rect2.left;
            if ((f3 <= f2 && f4 < f2) || f4 <= f) {
                return false;
            }
        } else if (FocusDirection.m254equalsimpl0(i, 4)) {
            float f5 = rect2.left;
            float f6 = rect2.right;
            if ((f5 >= f && f6 > f) || f6 >= f2) {
                return false;
            }
        } else {
            boolean m254equalsimpl02 = FocusDirection.m254equalsimpl0(i, 5);
            float f7 = rect.top;
            float f8 = rect.bottom;
            if (m254equalsimpl02) {
                float f9 = rect2.bottom;
                float f10 = rect2.top;
                if ((f9 <= f8 && f10 < f8) || f10 <= f7) {
                    return false;
                }
            } else {
                if (!FocusDirection.m254equalsimpl0(i, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                float f11 = rect2.top;
                float f12 = rect2.bottom;
                if ((f11 >= f7 && f12 > f7) || f12 >= f8) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long isBetterCandidate_I7lrPNg$weightedDistance(int i, Rect rect, Rect rect2) {
        float f;
        float f2;
        float f3;
        float width;
        float width2;
        boolean m254equalsimpl0 = FocusDirection.m254equalsimpl0(i, 3);
        float f4 = rect2.top;
        float f5 = rect2.left;
        if (!m254equalsimpl0) {
            if (FocusDirection.m254equalsimpl0(i, 4)) {
                f = f5 - rect.right;
            } else if (FocusDirection.m254equalsimpl0(i, 5)) {
                f2 = rect.top;
                f3 = rect2.bottom;
            } else {
                if (!FocusDirection.m254equalsimpl0(i, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                f = f4 - rect.bottom;
            }
            long abs = (long) Math.abs(Math.max(0.0f, f));
            if (!FocusDirection.m254equalsimpl0(i, 3) ? true : FocusDirection.m254equalsimpl0(i, 4)) {
                if (!(FocusDirection.m254equalsimpl0(i, 5) ? true : FocusDirection.m254equalsimpl0(i, 6))) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                float f6 = 2;
                width = (rect.getWidth() / f6) + rect.left;
                width2 = (rect2.getWidth() / f6) + f5;
            } else {
                float f7 = 2;
                width = (rect.getHeight() / f7) + rect.top;
                width2 = (rect2.getHeight() / f7) + f4;
            }
            long abs2 = (long) Math.abs(width - width2);
            return (abs2 * abs2) + (13 * abs * abs);
        }
        f2 = rect.left;
        f3 = rect2.right;
        f = f2 - f3;
        long abs3 = (long) Math.abs(Math.max(0.0f, f));
        if (!FocusDirection.m254equalsimpl0(i, 3) ? true : FocusDirection.m254equalsimpl0(i, 4)) {
        }
        long abs22 = (long) Math.abs(width - width2);
        return (abs22 * abs22) + (13 * abs3 * abs3);
    }

    public static final boolean isEligibleForFocusSearch(FocusTargetNode focusTargetNode) {
        LayoutNode layoutNode;
        NodeCoordinator nodeCoordinator;
        LayoutNode layoutNode2;
        NodeCoordinator nodeCoordinator2 = focusTargetNode.coordinator;
        return (nodeCoordinator2 == null || (layoutNode = nodeCoordinator2.layoutNode) == null || !layoutNode.isPlaced() || (nodeCoordinator = focusTargetNode.coordinator) == null || (layoutNode2 = nodeCoordinator.layoutNode) == null || !layoutNode2.isAttached()) ? false : true;
    }

    public static final Modifier onFocusChanged(Modifier modifier, Function1 function1) {
        return modifier.then(new FocusChangedElement(function1));
    }

    /* renamed from: performCustomClearFocus-Mxy_nc0, reason: not valid java name */
    public static final int m265performCustomClearFocusMxy_nc0(FocusTargetNode focusTargetNode, int i) {
        int ordinal = focusTargetNode.getFocusState().ordinal();
        if (ordinal == 0) {
            return 1;
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                return 2;
            }
            if (ordinal == 3) {
                return 1;
            }
            throw new HttpException();
        }
        FocusTargetNode activeChild = getActiveChild(focusTargetNode);
        if (activeChild == null) {
            throw new IllegalArgumentException("ActiveParent with no focused child");
        }
        int m265performCustomClearFocusMxy_nc0 = m265performCustomClearFocusMxy_nc0(activeChild, i);
        if (m265performCustomClearFocusMxy_nc0 == 1) {
            m265performCustomClearFocusMxy_nc0 = 0;
        }
        if (m265performCustomClearFocusMxy_nc0 != 0) {
            return m265performCustomClearFocusMxy_nc0;
        }
        if (focusTargetNode.isProcessingCustomExit) {
            return 1;
        }
        focusTargetNode.isProcessingCustomExit = true;
        try {
            focusTargetNode.fetchFocusProperties$ui_release().exit.getClass();
            FocusRequester focusRequester = FocusRequester.Default;
            return 1;
        } finally {
            focusTargetNode.isProcessingCustomExit = false;
        }
    }

    /* renamed from: performCustomEnter-Mxy_nc0, reason: not valid java name */
    public static final void m266performCustomEnterMxy_nc0(FocusTargetNode focusTargetNode) {
        if (focusTargetNode.isProcessingCustomEnter) {
            return;
        }
        focusTargetNode.isProcessingCustomEnter = true;
        try {
            focusTargetNode.fetchFocusProperties$ui_release().enter.getClass();
            FocusRequester focusRequester = FocusRequester.Default;
        } finally {
            focusTargetNode.isProcessingCustomEnter = false;
        }
    }

    /* renamed from: performCustomRequestFocus-Mxy_nc0, reason: not valid java name */
    public static final int m267performCustomRequestFocusMxy_nc0(FocusTargetNode focusTargetNode, int i) {
        Modifier.Node node;
        NodeChain nodeChain;
        int ordinal = focusTargetNode.getFocusState().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                FocusTargetNode activeChild = getActiveChild(focusTargetNode);
                if (activeChild != null) {
                    return m265performCustomClearFocusMxy_nc0(activeChild, i);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new HttpException();
                }
                Modifier.Node node2 = focusTargetNode.node;
                if (!node2.isAttached) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                Modifier.Node node3 = node2.parent;
                LayoutNode requireLayoutNode = Snake.requireLayoutNode(focusTargetNode);
                loop0: while (true) {
                    node = null;
                    if (requireLayoutNode == null) {
                        break;
                    }
                    if ((((Modifier.Node) requireLayoutNode.nodes.head).aggregateChildKindSet & 1024) != 0) {
                        while (node3 != null) {
                            if ((node3.kindSet & 1024) != 0) {
                                Modifier.Node node4 = node3;
                                MutableVector mutableVector = null;
                                while (node4 != null) {
                                    if (node4 instanceof FocusTargetNode) {
                                        node = node4;
                                        break loop0;
                                    }
                                    if ((node4.kindSet & 1024) != 0 && (node4 instanceof DelegatingNode)) {
                                        int i2 = 0;
                                        for (Modifier.Node node5 = ((DelegatingNode) node4).delegate; node5 != null; node5 = node5.child) {
                                            if ((node5.kindSet & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    node4 = node5;
                                                } else {
                                                    if (mutableVector == null) {
                                                        mutableVector = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (node4 != null) {
                                                        mutableVector.add(node4);
                                                        node4 = null;
                                                    }
                                                    mutableVector.add(node5);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    node4 = Snake.access$pop(mutableVector);
                                }
                            }
                            node3 = node3.parent;
                        }
                    }
                    requireLayoutNode = requireLayoutNode.getParent$ui_release();
                    node3 = (requireLayoutNode == null || (nodeChain = requireLayoutNode.nodes) == null) ? null : (TailModifierNode) nodeChain.tail;
                }
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) node;
                if (focusTargetNode2 == null) {
                    return 1;
                }
                int ordinal2 = focusTargetNode2.getFocusState().ordinal();
                if (ordinal2 == 0) {
                    m266performCustomEnterMxy_nc0(focusTargetNode2);
                    return 1;
                }
                if (ordinal2 == 1) {
                    return m267performCustomRequestFocusMxy_nc0(focusTargetNode2, i);
                }
                if (ordinal2 == 2) {
                    return 2;
                }
                if (ordinal2 != 3) {
                    throw new HttpException();
                }
                int m267performCustomRequestFocusMxy_nc0 = m267performCustomRequestFocusMxy_nc0(focusTargetNode2, i);
                int i3 = m267performCustomRequestFocusMxy_nc0 != 1 ? m267performCustomRequestFocusMxy_nc0 : 0;
                if (i3 != 0) {
                    return i3;
                }
                m266performCustomEnterMxy_nc0(focusTargetNode2);
                return 1;
            }
        }
        return 1;
    }

    public static final boolean performRequestFocus(FocusTargetNode focusTargetNode) {
        Modifier.Node node;
        NodeChain nodeChain;
        int ordinal = focusTargetNode.getFocusState().ordinal();
        boolean z = true;
        if (ordinal != 0) {
            if (ordinal == 1) {
                FocusTargetNode activeChild = getActiveChild(focusTargetNode);
                if (activeChild != null ? clearFocus(activeChild, false, true) : true) {
                    grantFocus(focusTargetNode);
                }
                z = false;
            } else if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new HttpException();
                }
                Modifier.Node node2 = focusTargetNode.node;
                if (!node2.isAttached) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                Modifier.Node node3 = node2.parent;
                LayoutNode requireLayoutNode = Snake.requireLayoutNode(focusTargetNode);
                loop0: while (true) {
                    if (requireLayoutNode == null) {
                        node = null;
                        break;
                    }
                    if ((((Modifier.Node) requireLayoutNode.nodes.head).aggregateChildKindSet & 1024) != 0) {
                        while (node3 != null) {
                            if ((node3.kindSet & 1024) != 0) {
                                node = node3;
                                MutableVector mutableVector = null;
                                while (node != null) {
                                    if (node instanceof FocusTargetNode) {
                                        break loop0;
                                    }
                                    if ((node.kindSet & 1024) != 0 && (node instanceof DelegatingNode)) {
                                        int i = 0;
                                        for (Modifier.Node node4 = ((DelegatingNode) node).delegate; node4 != null; node4 = node4.child) {
                                            if ((node4.kindSet & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    node = node4;
                                                } else {
                                                    if (mutableVector == null) {
                                                        mutableVector = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (node != null) {
                                                        mutableVector.add(node);
                                                        node = null;
                                                    }
                                                    mutableVector.add(node4);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    node = Snake.access$pop(mutableVector);
                                }
                            }
                            node3 = node3.parent;
                        }
                    }
                    requireLayoutNode = requireLayoutNode.getParent$ui_release();
                    node3 = (requireLayoutNode == null || (nodeChain = requireLayoutNode.nodes) == null) ? null : (TailModifierNode) nodeChain.tail;
                }
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) node;
                if (focusTargetNode2 != null) {
                    FocusStateImpl focusState = focusTargetNode2.getFocusState();
                    z = requestFocusForChild(focusTargetNode2, focusTargetNode);
                    if (z && focusState != focusTargetNode2.getFocusState()) {
                        refreshFocusEventNodes(focusTargetNode2);
                    }
                } else {
                    if (((Boolean) ((FocusOwnerImpl) ((AndroidComposeView) Snake.requireOwner(focusTargetNode)).getFocusOwner()).onRequestFocusForOwner.invoke(null, null)).booleanValue()) {
                        grantFocus(focusTargetNode);
                    }
                    z = false;
                }
            }
        }
        if (z) {
            refreshFocusEventNodes(focusTargetNode);
        }
        return z;
    }

    public static final boolean pickChildForBackwardSearch(FocusTargetNode focusTargetNode, AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2) {
        Object[] objArr = new FocusTargetNode[16];
        Modifier.Node node = focusTargetNode.node;
        if (!node.isAttached) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node2 = node.child;
        if (node2 == null) {
            Snake.access$addLayoutNodeChildren(mutableVector, node);
        } else {
            mutableVector.add(node2);
        }
        int i = 0;
        while (mutableVector.isNotEmpty()) {
            Modifier.Node node3 = (Modifier.Node) mutableVector.removeAt(mutableVector.size - 1);
            if ((node3.aggregateChildKindSet & 1024) == 0) {
                Snake.access$addLayoutNodeChildren(mutableVector, node3);
            } else {
                while (true) {
                    if (node3 == null) {
                        break;
                    }
                    if ((node3.kindSet & 1024) != 0) {
                        MutableVector mutableVector2 = null;
                        while (node3 != null) {
                            if (node3 instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) node3;
                                int i2 = i + 1;
                                if (objArr.length < i2) {
                                    objArr = Arrays.copyOf(objArr, Math.max(i2, objArr.length * 2));
                                    Intrinsics.checkNotNullExpressionValue(objArr, "copyOf(this, newSize)");
                                }
                                objArr[i] = focusTargetNode2;
                                i = i2;
                            } else if ((node3.kindSet & 1024) != 0 && (node3 instanceof DelegatingNode)) {
                                int i3 = 0;
                                for (Modifier.Node node4 = ((DelegatingNode) node3).delegate; node4 != null; node4 = node4.child) {
                                    if ((node4.kindSet & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            node3 = node4;
                                        } else {
                                            if (mutableVector2 == null) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (node3 != null) {
                                                mutableVector2.add(node3);
                                                node3 = null;
                                            }
                                            mutableVector2.add(node4);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            node3 = Snake.access$pop(mutableVector2);
                        }
                    } else {
                        node3 = node3.child;
                    }
                }
            }
        }
        FocusableChildrenComparator focusableChildrenComparator = FocusableChildrenComparator.INSTANCE;
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Arrays.sort(objArr, 0, i, focusableChildrenComparator);
        if (i > 0) {
            int i4 = i - 1;
            do {
                FocusTargetNode focusTargetNode3 = (FocusTargetNode) objArr[i4];
                if (isEligibleForFocusSearch(focusTargetNode3) && backwardFocusSearch(focusTargetNode3, appBarKt$settleAppBar$2)) {
                    return true;
                }
                i4--;
            } while (i4 >= 0);
        }
        return false;
    }

    public static final boolean pickChildForForwardSearch(FocusTargetNode focusTargetNode, AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2) {
        Object[] objArr = new FocusTargetNode[16];
        Modifier.Node node = focusTargetNode.node;
        if (!node.isAttached) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node2 = node.child;
        if (node2 == null) {
            Snake.access$addLayoutNodeChildren(mutableVector, node);
        } else {
            mutableVector.add(node2);
        }
        int i = 0;
        while (mutableVector.isNotEmpty()) {
            Modifier.Node node3 = (Modifier.Node) mutableVector.removeAt(mutableVector.size - 1);
            if ((node3.aggregateChildKindSet & 1024) == 0) {
                Snake.access$addLayoutNodeChildren(mutableVector, node3);
            } else {
                while (true) {
                    if (node3 == null) {
                        break;
                    }
                    if ((node3.kindSet & 1024) != 0) {
                        MutableVector mutableVector2 = null;
                        while (node3 != null) {
                            if (node3 instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) node3;
                                int i2 = i + 1;
                                if (objArr.length < i2) {
                                    objArr = Arrays.copyOf(objArr, Math.max(i2, objArr.length * 2));
                                    Intrinsics.checkNotNullExpressionValue(objArr, "copyOf(this, newSize)");
                                }
                                objArr[i] = focusTargetNode2;
                                i = i2;
                            } else if ((node3.kindSet & 1024) != 0 && (node3 instanceof DelegatingNode)) {
                                int i3 = 0;
                                for (Modifier.Node node4 = ((DelegatingNode) node3).delegate; node4 != null; node4 = node4.child) {
                                    if ((node4.kindSet & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            node3 = node4;
                                        } else {
                                            if (mutableVector2 == null) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (node3 != null) {
                                                mutableVector2.add(node3);
                                                node3 = null;
                                            }
                                            mutableVector2.add(node4);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            node3 = Snake.access$pop(mutableVector2);
                        }
                    } else {
                        node3 = node3.child;
                    }
                }
            }
        }
        FocusableChildrenComparator focusableChildrenComparator = FocusableChildrenComparator.INSTANCE;
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Arrays.sort(objArr, 0, i, focusableChildrenComparator);
        if (i <= 0) {
            return false;
        }
        int i4 = 0;
        do {
            FocusTargetNode focusTargetNode3 = (FocusTargetNode) objArr[i4];
            if (isEligibleForFocusSearch(focusTargetNode3) && forwardFocusSearch(focusTargetNode3, appBarKt$settleAppBar$2)) {
                return true;
            }
            i4++;
        } while (i4 < i);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.runtime.collection.MutableVector] */
    public static final void refreshFocusEventNodes(FocusTargetNode focusTargetNode) {
        NodeChain nodeChain;
        Modifier.Node node = focusTargetNode.node;
        if (!node.isAttached) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        LayoutNode requireLayoutNode = Snake.requireLayoutNode(focusTargetNode);
        Modifier.Node node2 = node;
        while (requireLayoutNode != null) {
            if ((((Modifier.Node) requireLayoutNode.nodes.head).aggregateChildKindSet & 5120) != 0) {
                while (node2 != null) {
                    int i = node2.kindSet;
                    if ((i & 5120) != 0) {
                        if (node2 != node && (i & 1024) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            DelegatingNode delegatingNode = node2;
                            ?? r4 = 0;
                            while (delegatingNode != 0) {
                                if (delegatingNode instanceof FocusEventModifierNode) {
                                    FocusEventModifierNode focusEventModifierNode = (FocusEventModifierNode) delegatingNode;
                                    focusEventModifierNode.onFocusEvent(getFocusState(focusEventModifierNode));
                                } else if ((delegatingNode.kindSet & 4096) != 0 && (delegatingNode instanceof DelegatingNode)) {
                                    Modifier.Node node3 = delegatingNode.delegate;
                                    int i2 = 0;
                                    delegatingNode = delegatingNode;
                                    r4 = r4;
                                    while (node3 != null) {
                                        if ((node3.kindSet & 4096) != 0) {
                                            i2++;
                                            r4 = r4;
                                            if (i2 == 1) {
                                                delegatingNode = node3;
                                            } else {
                                                if (r4 == 0) {
                                                    r4 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (delegatingNode != 0) {
                                                    r4.add(delegatingNode);
                                                    delegatingNode = 0;
                                                }
                                                r4.add(node3);
                                            }
                                        }
                                        node3 = node3.child;
                                        delegatingNode = delegatingNode;
                                        r4 = r4;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                delegatingNode = Snake.access$pop(r4);
                            }
                        }
                    }
                    node2 = node2.parent;
                }
            }
            requireLayoutNode = requireLayoutNode.getParent$ui_release();
            node2 = (requireLayoutNode == null || (nodeChain = requireLayoutNode.nodes) == null) ? null : (TailModifierNode) nodeChain.tail;
        }
    }

    public static final boolean requestFocus(FocusTargetNode focusTargetNode) {
        Boolean m268requestFocusMxy_nc0 = m268requestFocusMxy_nc0(focusTargetNode, 7);
        if (m268requestFocusMxy_nc0 != null) {
            return m268requestFocusMxy_nc0.booleanValue();
        }
        return false;
    }

    /* renamed from: requestFocus-Mxy_nc0, reason: not valid java name */
    public static final Boolean m268requestFocusMxy_nc0(FocusTargetNode focusTargetNode, int i) {
        Boolean valueOf;
        zzr requireTransactionManager = requireTransactionManager(focusTargetNode);
        FocusTransactionsKt$grantFocus$1 focusTransactionsKt$grantFocus$1 = new FocusTransactionsKt$grantFocus$1(focusTargetNode, 1);
        try {
            if (requireTransactionManager.zzc) {
                zzr.access$cancelTransaction(requireTransactionManager);
            }
            requireTransactionManager.zzc = true;
            ((MutableVector) requireTransactionManager.zzb).add(focusTransactionsKt$grantFocus$1);
            int ordinal = Transition$$ExternalSyntheticOutline0.ordinal(m267performCustomRequestFocusMxy_nc0(focusTargetNode, i));
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        valueOf = Boolean.TRUE;
                    } else if (ordinal != 3) {
                        throw new HttpException();
                    }
                }
                valueOf = null;
            } else {
                valueOf = Boolean.valueOf(performRequestFocus(focusTargetNode));
            }
            return valueOf;
        } finally {
            zzr.access$commitTransaction(requireTransactionManager);
        }
    }

    public static final boolean requestFocusForChild(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2) {
        Modifier.Node node;
        Modifier.Node node2;
        NodeChain nodeChain;
        NodeChain nodeChain2;
        Modifier.Node node3 = focusTargetNode2.node;
        if (!node3.isAttached) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node node4 = node3.parent;
        LayoutNode requireLayoutNode = Snake.requireLayoutNode(focusTargetNode2);
        loop0: while (true) {
            if (requireLayoutNode == null) {
                node = null;
                break;
            }
            if ((((Modifier.Node) requireLayoutNode.nodes.head).aggregateChildKindSet & 1024) != 0) {
                while (node4 != null) {
                    if ((node4.kindSet & 1024) != 0) {
                        node = node4;
                        MutableVector mutableVector = null;
                        while (node != null) {
                            if (node instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((node.kindSet & 1024) != 0 && (node instanceof DelegatingNode)) {
                                int i = 0;
                                for (Modifier.Node node5 = ((DelegatingNode) node).delegate; node5 != null; node5 = node5.child) {
                                    if ((node5.kindSet & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            node = node5;
                                        } else {
                                            if (mutableVector == null) {
                                                mutableVector = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (node != null) {
                                                mutableVector.add(node);
                                                node = null;
                                            }
                                            mutableVector.add(node5);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            node = Snake.access$pop(mutableVector);
                        }
                    }
                    node4 = node4.parent;
                }
            }
            requireLayoutNode = requireLayoutNode.getParent$ui_release();
            node4 = (requireLayoutNode == null || (nodeChain2 = requireLayoutNode.nodes) == null) ? null : (TailModifierNode) nodeChain2.tail;
        }
        if (!Intrinsics.areEqual(node, focusTargetNode)) {
            throw new IllegalStateException("Non child node cannot request focus.");
        }
        int ordinal = focusTargetNode.getFocusState().ordinal();
        FocusStateImpl focusStateImpl = FocusStateImpl.ActiveParent;
        if (ordinal == 0) {
            grantFocus(focusTargetNode2);
            focusTargetNode.setFocusState(focusStateImpl);
        } else if (ordinal != 1) {
            if (ordinal == 2) {
                return false;
            }
            if (ordinal != 3) {
                throw new HttpException();
            }
            Modifier.Node node6 = focusTargetNode.node;
            if (!node6.isAttached) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node7 = node6.parent;
            LayoutNode requireLayoutNode2 = Snake.requireLayoutNode(focusTargetNode);
            loop4: while (true) {
                if (requireLayoutNode2 == null) {
                    node2 = null;
                    break;
                }
                if ((((Modifier.Node) requireLayoutNode2.nodes.head).aggregateChildKindSet & 1024) != 0) {
                    while (node7 != null) {
                        if ((node7.kindSet & 1024) != 0) {
                            node2 = node7;
                            MutableVector mutableVector2 = null;
                            while (node2 != null) {
                                if (node2 instanceof FocusTargetNode) {
                                    break loop4;
                                }
                                if ((node2.kindSet & 1024) != 0 && (node2 instanceof DelegatingNode)) {
                                    int i2 = 0;
                                    for (Modifier.Node node8 = ((DelegatingNode) node2).delegate; node8 != null; node8 = node8.child) {
                                        if ((node8.kindSet & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                node2 = node8;
                                            } else {
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (node2 != null) {
                                                    mutableVector2.add(node2);
                                                    node2 = null;
                                                }
                                                mutableVector2.add(node8);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                node2 = Snake.access$pop(mutableVector2);
                            }
                        }
                        node7 = node7.parent;
                    }
                }
                requireLayoutNode2 = requireLayoutNode2.getParent$ui_release();
                node7 = (requireLayoutNode2 == null || (nodeChain = requireLayoutNode2.nodes) == null) ? null : (TailModifierNode) nodeChain.tail;
            }
            FocusTargetNode focusTargetNode3 = (FocusTargetNode) node2;
            if (focusTargetNode3 != null || !((Boolean) ((FocusOwnerImpl) ((AndroidComposeView) Snake.requireOwner(focusTargetNode)).getFocusOwner()).onRequestFocusForOwner.invoke(null, null)).booleanValue()) {
                if (focusTargetNode3 == null || !requestFocusForChild(focusTargetNode3, focusTargetNode)) {
                    return false;
                }
                boolean requestFocusForChild = requestFocusForChild(focusTargetNode, focusTargetNode2);
                if (focusTargetNode.getFocusState() != focusStateImpl) {
                    throw new IllegalStateException("Deactivated node is focused");
                }
                if (!requestFocusForChild) {
                    return requestFocusForChild;
                }
                refreshFocusEventNodes(focusTargetNode3);
                return requestFocusForChild;
            }
            grantFocus(focusTargetNode2);
            focusTargetNode.setFocusState(focusStateImpl);
        } else {
            if (getActiveChild(focusTargetNode) == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            FocusTargetNode activeChild = getActiveChild(focusTargetNode);
            if (!(activeChild != null ? clearFocus(activeChild, false, true) : true)) {
                return false;
            }
            grantFocus(focusTargetNode2);
        }
        return true;
    }

    public static final boolean requestInteropFocus(View view, Integer num, android.graphics.Rect rect) {
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if ((!viewGroup.isFocusable() || view.hasFocus()) && !(view instanceof AndroidComposeView)) {
            if (rect != null) {
                View findNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
                return findNextFocusFromRect != null ? findNextFocusFromRect.requestFocus(num.intValue(), rect) : view.requestFocus(num.intValue(), rect);
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
            return findNextFocus != null ? findNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
        }
        return view.requestFocus(num.intValue(), rect);
    }

    public static final zzr requireTransactionManager(FocusTargetNode focusTargetNode) {
        return ((FocusOwnerImpl) ((AndroidComposeView) Snake.requireOwner(focusTargetNode)).getFocusOwner()).focusTransactionManager;
    }

    /* renamed from: searchBeyondBounds--OM-vw8, reason: not valid java name */
    public static final Object m269searchBeyondBoundsOMvw8(FocusTargetNode focusTargetNode, int i, Function1 function1) {
        final int i2;
        Object obj;
        Modifier.Node node;
        LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsState;
        NodeChain nodeChain;
        Modifier.Node node2 = focusTargetNode.node;
        if (!node2.isAttached) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node node3 = node2.parent;
        LayoutNode requireLayoutNode = Snake.requireLayoutNode(focusTargetNode);
        loop0: while (true) {
            i2 = 1;
            obj = null;
            if (requireLayoutNode == null) {
                node = null;
                break;
            }
            if ((((Modifier.Node) requireLayoutNode.nodes.head).aggregateChildKindSet & 1024) != 0) {
                while (node3 != null) {
                    if ((node3.kindSet & 1024) != 0) {
                        node = node3;
                        MutableVector mutableVector = null;
                        while (node != null) {
                            if (node instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((node.kindSet & 1024) != 0 && (node instanceof DelegatingNode)) {
                                int i3 = 0;
                                for (Modifier.Node node4 = ((DelegatingNode) node).delegate; node4 != null; node4 = node4.child) {
                                    if ((node4.kindSet & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            node = node4;
                                        } else {
                                            if (mutableVector == null) {
                                                mutableVector = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (node != null) {
                                                mutableVector.add(node);
                                                node = null;
                                            }
                                            mutableVector.add(node4);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            node = Snake.access$pop(mutableVector);
                        }
                    }
                    node3 = node3.parent;
                }
            }
            requireLayoutNode = requireLayoutNode.getParent$ui_release();
            node3 = (requireLayoutNode == null || (nodeChain = requireLayoutNode.nodes) == null) ? null : (TailModifierNode) nodeChain.tail;
        }
        FocusTargetNode focusTargetNode2 = (FocusTargetNode) node;
        if (focusTargetNode2 != null) {
            ProvidableModifierLocal providableModifierLocal = BeyondBoundsLayoutKt.ModifierLocalBeyondBoundsLayout;
            if (Intrinsics.areEqual((LazyLayoutBeyondBoundsModifierLocal) focusTargetNode2.getCurrent(providableModifierLocal), (LazyLayoutBeyondBoundsModifierLocal) focusTargetNode.getCurrent(providableModifierLocal))) {
                return null;
            }
        }
        final LazyLayoutBeyondBoundsModifierLocal lazyLayoutBeyondBoundsModifierLocal = (LazyLayoutBeyondBoundsModifierLocal) focusTargetNode.getCurrent(BeyondBoundsLayoutKt.ModifierLocalBeyondBoundsLayout);
        if (lazyLayoutBeyondBoundsModifierLocal == null) {
            return null;
        }
        int i4 = 5;
        if (!FocusDirection.m254equalsimpl0(i, 5)) {
            i4 = 6;
            if (!FocusDirection.m254equalsimpl0(i, 6)) {
                i4 = 3;
                if (!FocusDirection.m254equalsimpl0(i, 3)) {
                    i4 = 4;
                    if (!FocusDirection.m254equalsimpl0(i, 4)) {
                        if (FocusDirection.m254equalsimpl0(i, 1)) {
                            i2 = 2;
                        } else if (!FocusDirection.m254equalsimpl0(i, 2)) {
                            throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                        }
                        lazyLayoutBeyondBoundsState = lazyLayoutBeyondBoundsModifierLocal.state;
                        if (lazyLayoutBeyondBoundsState.getItemCount() > 0 || !lazyLayoutBeyondBoundsState.getHasVisibleItems()) {
                            return function1.invoke(LazyLayoutBeyondBoundsModifierLocal.emptyBeyondBoundsScope);
                        }
                        int lastPlacedIndex = lazyLayoutBeyondBoundsModifierLocal.m118isForward4vf7U8o(i2) ? lazyLayoutBeyondBoundsState.getLastPlacedIndex() : lazyLayoutBeyondBoundsState.getFirstPlacedIndex();
                        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo = lazyLayoutBeyondBoundsModifierLocal.beyondBoundsInfo;
                        lazyLayoutBeyondBoundsInfo.getClass();
                        LazyLayoutBeyondBoundsInfo.Interval interval = new LazyLayoutBeyondBoundsInfo.Interval(lastPlacedIndex, lastPlacedIndex);
                        MutableVector mutableVector2 = lazyLayoutBeyondBoundsInfo.beyondBoundsItems;
                        mutableVector2.add(interval);
                        ref$ObjectRef.element = interval;
                        while (obj == null && lazyLayoutBeyondBoundsModifierLocal.m117hasMoreContentFR3nfPY((LazyLayoutBeyondBoundsInfo.Interval) ref$ObjectRef.element, i2)) {
                            LazyLayoutBeyondBoundsInfo.Interval interval2 = (LazyLayoutBeyondBoundsInfo.Interval) ref$ObjectRef.element;
                            int i5 = interval2.start;
                            boolean m118isForward4vf7U8o = lazyLayoutBeyondBoundsModifierLocal.m118isForward4vf7U8o(i2);
                            int i6 = interval2.end;
                            if (m118isForward4vf7U8o) {
                                i6++;
                            } else {
                                i5--;
                            }
                            LazyLayoutBeyondBoundsInfo.Interval interval3 = new LazyLayoutBeyondBoundsInfo.Interval(i5, i6);
                            mutableVector2.add(interval3);
                            mutableVector2.remove((LazyLayoutBeyondBoundsInfo.Interval) ref$ObjectRef.element);
                            ref$ObjectRef.element = interval3;
                            lazyLayoutBeyondBoundsState.remeasure();
                            obj = function1.invoke(new BeyondBoundsLayout$BeyondBoundsScope() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$layout$2
                                @Override // androidx.compose.ui.layout.BeyondBoundsLayout$BeyondBoundsScope
                                public final boolean getHasMoreContent() {
                                    return LazyLayoutBeyondBoundsModifierLocal.this.m117hasMoreContentFR3nfPY((LazyLayoutBeyondBoundsInfo.Interval) ref$ObjectRef.element, i2);
                                }
                            });
                        }
                        mutableVector2.remove((LazyLayoutBeyondBoundsInfo.Interval) ref$ObjectRef.element);
                        lazyLayoutBeyondBoundsState.remeasure();
                        return obj;
                    }
                }
            }
        }
        i2 = i4;
        lazyLayoutBeyondBoundsState = lazyLayoutBeyondBoundsModifierLocal.state;
        if (lazyLayoutBeyondBoundsState.getItemCount() > 0) {
        }
        return function1.invoke(LazyLayoutBeyondBoundsModifierLocal.emptyBeyondBoundsScope);
    }

    /* renamed from: searchChildren-4C6V_qg, reason: not valid java name */
    public static final boolean m271searchChildren4C6V_qg(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i, AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2) {
        Modifier.Node node;
        NodeChain nodeChain;
        if (focusTargetNode.getFocusState() != FocusStateImpl.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        Object[] objArr = new FocusTargetNode[16];
        Modifier.Node node2 = focusTargetNode.node;
        if (!node2.isAttached) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node3 = node2.child;
        if (node3 == null) {
            Snake.access$addLayoutNodeChildren(mutableVector, node2);
        } else {
            mutableVector.add(node3);
        }
        int i2 = 0;
        while (mutableVector.isNotEmpty()) {
            Modifier.Node node4 = (Modifier.Node) mutableVector.removeAt(mutableVector.size - 1);
            if ((node4.aggregateChildKindSet & 1024) == 0) {
                Snake.access$addLayoutNodeChildren(mutableVector, node4);
            } else {
                while (true) {
                    if (node4 == null) {
                        break;
                    }
                    if ((node4.kindSet & 1024) != 0) {
                        MutableVector mutableVector2 = null;
                        while (node4 != null) {
                            if (node4 instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode3 = (FocusTargetNode) node4;
                                int i3 = i2 + 1;
                                if (objArr.length < i3) {
                                    objArr = Arrays.copyOf(objArr, Math.max(i3, objArr.length * 2));
                                    Intrinsics.checkNotNullExpressionValue(objArr, "copyOf(this, newSize)");
                                }
                                objArr[i2] = focusTargetNode3;
                                i2 = i3;
                            } else if ((node4.kindSet & 1024) != 0 && (node4 instanceof DelegatingNode)) {
                                int i4 = 0;
                                for (Modifier.Node node5 = ((DelegatingNode) node4).delegate; node5 != null; node5 = node5.child) {
                                    if ((node5.kindSet & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            node4 = node5;
                                        } else {
                                            if (mutableVector2 == null) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (node4 != null) {
                                                mutableVector2.add(node4);
                                                node4 = null;
                                            }
                                            mutableVector2.add(node5);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            node4 = Snake.access$pop(mutableVector2);
                        }
                    } else {
                        node4 = node4.child;
                    }
                }
            }
        }
        FocusableChildrenComparator focusableChildrenComparator = FocusableChildrenComparator.INSTANCE;
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Arrays.sort(objArr, 0, i2, focusableChildrenComparator);
        if (FocusDirection.m254equalsimpl0(i, 1)) {
            int i5 = new IntRange(0, i2 - 1, 1).last;
            if (i5 >= 0) {
                boolean z = false;
                int i6 = 0;
                while (true) {
                    if (z) {
                        FocusTargetNode focusTargetNode4 = (FocusTargetNode) objArr[i6];
                        if (isEligibleForFocusSearch(focusTargetNode4) && forwardFocusSearch(focusTargetNode4, appBarKt$settleAppBar$2)) {
                            return true;
                        }
                    }
                    if (Intrinsics.areEqual(objArr[i6], focusTargetNode2)) {
                        z = true;
                    }
                    if (i6 == i5) {
                        break;
                    }
                    i6++;
                }
            }
        } else {
            if (!FocusDirection.m254equalsimpl0(i, 2)) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            int i7 = new IntRange(0, i2 - 1, 1).last;
            if (i7 >= 0) {
                boolean z2 = false;
                while (true) {
                    if (z2) {
                        FocusTargetNode focusTargetNode5 = (FocusTargetNode) objArr[i7];
                        if (isEligibleForFocusSearch(focusTargetNode5) && backwardFocusSearch(focusTargetNode5, appBarKt$settleAppBar$2)) {
                            return true;
                        }
                    }
                    if (Intrinsics.areEqual(objArr[i7], focusTargetNode2)) {
                        z2 = true;
                    }
                    if (i7 == 0) {
                        break;
                    }
                    i7--;
                }
            }
        }
        if (!FocusDirection.m254equalsimpl0(i, 1) && focusTargetNode.fetchFocusProperties$ui_release().canFocus) {
            Modifier.Node node6 = focusTargetNode.node;
            if (!node6.isAttached) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node7 = node6.parent;
            LayoutNode requireLayoutNode = Snake.requireLayoutNode(focusTargetNode);
            loop5: while (true) {
                if (requireLayoutNode == null) {
                    node = null;
                    break;
                }
                if ((((Modifier.Node) requireLayoutNode.nodes.head).aggregateChildKindSet & 1024) != 0) {
                    while (node7 != null) {
                        if ((node7.kindSet & 1024) != 0) {
                            Modifier.Node node8 = node7;
                            MutableVector mutableVector3 = null;
                            while (node8 != null) {
                                if (node8 instanceof FocusTargetNode) {
                                    node = node8;
                                    break loop5;
                                }
                                if ((node8.kindSet & 1024) != 0 && (node8 instanceof DelegatingNode)) {
                                    int i8 = 0;
                                    for (Modifier.Node node9 = ((DelegatingNode) node8).delegate; node9 != null; node9 = node9.child) {
                                        if ((node9.kindSet & 1024) != 0) {
                                            i8++;
                                            if (i8 == 1) {
                                                node8 = node9;
                                            } else {
                                                if (mutableVector3 == null) {
                                                    mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (node8 != null) {
                                                    mutableVector3.add(node8);
                                                    node8 = null;
                                                }
                                                mutableVector3.add(node9);
                                            }
                                        }
                                    }
                                    if (i8 == 1) {
                                    }
                                }
                                node8 = Snake.access$pop(mutableVector3);
                            }
                        }
                        node7 = node7.parent;
                    }
                }
                requireLayoutNode = requireLayoutNode.getParent$ui_release();
                node7 = (requireLayoutNode == null || (nodeChain = requireLayoutNode.nodes) == null) ? null : (TailModifierNode) nodeChain.tail;
            }
            if (node != null) {
                return ((Boolean) appBarKt$settleAppBar$2.invoke(focusTargetNode)).booleanValue();
            }
        }
        return false;
    }

    /* renamed from: toAndroidFocusDirection-3ESFkO8, reason: not valid java name */
    public static final Integer m272toAndroidFocusDirection3ESFkO8(int i) {
        if (FocusDirection.m254equalsimpl0(i, 5)) {
            return 33;
        }
        if (FocusDirection.m254equalsimpl0(i, 6)) {
            return 130;
        }
        if (FocusDirection.m254equalsimpl0(i, 3)) {
            return 17;
        }
        if (FocusDirection.m254equalsimpl0(i, 4)) {
            return 66;
        }
        if (FocusDirection.m254equalsimpl0(i, 1)) {
            return 2;
        }
        return FocusDirection.m254equalsimpl0(i, 2) ? 1 : null;
    }

    public static final FocusDirection toFocusDirection(int i) {
        if (i == 1) {
            return new FocusDirection(2);
        }
        if (i == 2) {
            return new FocusDirection(1);
        }
        if (i == 17) {
            return new FocusDirection(3);
        }
        if (i == 33) {
            return new FocusDirection(5);
        }
        if (i == 66) {
            return new FocusDirection(4);
        }
        if (i != 130) {
            return null;
        }
        return new FocusDirection(6);
    }

    /* renamed from: twoDimensionalFocusSearch-sMXa3k8, reason: not valid java name */
    public static final Boolean m273twoDimensionalFocusSearchsMXa3k8(int i, AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2, FocusTargetNode focusTargetNode, Rect rect) {
        int ordinal = focusTargetNode.getFocusState().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                FocusTargetNode activeChild = getActiveChild(focusTargetNode);
                if (activeChild == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int ordinal2 = activeChild.getFocusState().ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 == 1) {
                        Boolean m273twoDimensionalFocusSearchsMXa3k8 = m273twoDimensionalFocusSearchsMXa3k8(i, appBarKt$settleAppBar$2, activeChild, rect);
                        if (!Intrinsics.areEqual(m273twoDimensionalFocusSearchsMXa3k8, Boolean.FALSE)) {
                            return m273twoDimensionalFocusSearchsMXa3k8;
                        }
                        if (rect == null) {
                            if (activeChild.getFocusState() != FocusStateImpl.ActiveParent) {
                                throw new IllegalStateException("Searching for active node in inactive hierarchy");
                            }
                            FocusTargetNode findActiveFocusNode = findActiveFocusNode(activeChild);
                            if (findActiveFocusNode == null) {
                                throw new IllegalStateException("ActiveParent must have a focusedChild");
                            }
                            rect = focusRect(findActiveFocusNode);
                        }
                        return Boolean.valueOf(m263generateAndSearchChildren4C6V_qg(i, appBarKt$settleAppBar$2, focusTargetNode, rect));
                    }
                    if (ordinal2 != 2) {
                        if (ordinal2 != 3) {
                            throw new HttpException();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                }
                if (rect == null) {
                    rect = focusRect(activeChild);
                }
                return Boolean.valueOf(m263generateAndSearchChildren4C6V_qg(i, appBarKt$settleAppBar$2, focusTargetNode, rect));
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return focusTargetNode.fetchFocusProperties$ui_release().canFocus ? (Boolean) appBarKt$settleAppBar$2.invoke(focusTargetNode) : rect == null ? Boolean.valueOf(m262findChildCorrespondingToFocusEnterOMvw8(focusTargetNode, i, appBarKt$settleAppBar$2)) : Boolean.valueOf(m270searchChildren4C6V_qg(i, appBarKt$settleAppBar$2, focusTargetNode, rect));
                }
                throw new HttpException();
            }
        }
        return Boolean.valueOf(m262findChildCorrespondingToFocusEnterOMvw8(focusTargetNode, i, appBarKt$settleAppBar$2));
    }

    /* renamed from: generateAndSearchChildren-4C6V_qg, reason: not valid java name */
    public static final boolean m263generateAndSearchChildren4C6V_qg(int i, AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2, FocusTargetNode focusTargetNode, Rect rect) {
        if (m270searchChildren4C6V_qg(i, appBarKt$settleAppBar$2, focusTargetNode, rect)) {
            return true;
        }
        Boolean bool = (Boolean) m269searchBeyondBoundsOMvw8(focusTargetNode, i, new AlertDialogKt$AlertDialogFlowRow$1$1.AnonymousClass2(focusTargetNode, rect, i, appBarKt$settleAppBar$2, 6));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: searchChildren-4C6V_qg, reason: not valid java name */
    public static final boolean m270searchChildren4C6V_qg(int i, AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2, FocusTargetNode focusTargetNode, Rect rect) {
        FocusTargetNode m261findBestCandidate4WY_MpI;
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16]);
        Modifier.Node node = focusTargetNode.node;
        if (node.isAttached) {
            MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
            Modifier.Node node2 = node.child;
            if (node2 == null) {
                Snake.access$addLayoutNodeChildren(mutableVector2, node);
            } else {
                mutableVector2.add(node2);
            }
            while (mutableVector2.isNotEmpty()) {
                Modifier.Node node3 = (Modifier.Node) mutableVector2.removeAt(mutableVector2.size - 1);
                if ((node3.aggregateChildKindSet & 1024) == 0) {
                    Snake.access$addLayoutNodeChildren(mutableVector2, node3);
                } else {
                    while (true) {
                        if (node3 == null) {
                            break;
                        }
                        if ((node3.kindSet & 1024) != 0) {
                            MutableVector mutableVector3 = null;
                            while (node3 != null) {
                                if (node3 instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode2 = (FocusTargetNode) node3;
                                    if (focusTargetNode2.isAttached) {
                                        mutableVector.add(focusTargetNode2);
                                    }
                                } else if ((node3.kindSet & 1024) != 0 && (node3 instanceof DelegatingNode)) {
                                    int i2 = 0;
                                    for (Modifier.Node node4 = ((DelegatingNode) node3).delegate; node4 != null; node4 = node4.child) {
                                        if ((node4.kindSet & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                node3 = node4;
                                            } else {
                                                if (mutableVector3 == null) {
                                                    mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (node3 != null) {
                                                    mutableVector3.add(node3);
                                                    node3 = null;
                                                }
                                                mutableVector3.add(node4);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                node3 = Snake.access$pop(mutableVector3);
                            }
                        } else {
                            node3 = node3.child;
                        }
                    }
                }
            }
            while (mutableVector.isNotEmpty() && (m261findBestCandidate4WY_MpI = m261findBestCandidate4WY_MpI(mutableVector, rect, i)) != null) {
                if (m261findBestCandidate4WY_MpI.fetchFocusProperties$ui_release().canFocus) {
                    return ((Boolean) appBarKt$settleAppBar$2.invoke(m261findBestCandidate4WY_MpI)).booleanValue();
                }
                if (m263generateAndSearchChildren4C6V_qg(i, appBarKt$settleAppBar$2, m261findBestCandidate4WY_MpI, rect)) {
                    return true;
                }
                mutableVector.remove(m261findBestCandidate4WY_MpI);
            }
            return false;
        }
        throw new IllegalStateException("visitChildren called on an unattached node");
    }
}
