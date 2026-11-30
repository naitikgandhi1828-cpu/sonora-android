package okhttp3;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.modifier.ModifierLocalManager;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.node.BackwardsCompatNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.LookaheadAlignmentLines;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidPlatformTextInputSession;
import androidx.compose.ui.platform.AndroidTextToolbar;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.compose.ui.text.platform.style.ShaderBrushSpan;
import androidx.compose.ui.window.PopupLayout;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStoreOwner;
import coil.ImageLoader$Builder;
import com.google.accompanist.drawablepainter.DrawablePainter;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.JobKt;
import okio.FileSystem;
import okio.JvmFileHandle;
import okio.Okio;
import okio.Path;
import okio.RealBufferedSource;
import okio.ZipFileSystem;
import okio.internal.EocdRecord;
import okio.internal.ResourceFileSystem;
import okio.internal.ZipEntry;
import okio.internal.ZipFilesKt;

/* loaded from: classes.dex */
public final class Handshake$peerCertificates$2 extends Lambda implements Function0 {
    public final /* synthetic */ Object $peerCertificatesFn;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Handshake$peerCertificates$2(int i, Object obj) {
        super(0);
        this.$r8$classId = i;
        this.$peerCertificatesFn = obj;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LayoutCoordinates parentLayoutCoordinates;
        int lastIndexOf$default;
        long size;
        long j;
        Iterator it;
        ArrayList arrayList;
        Throwable th;
        Pair pair;
        Throwable th2;
        Throwable th3;
        int readIntLe;
        Pair pair2;
        boolean z = false;
        Unit unit = Unit.INSTANCE;
        Object obj = this.$peerCertificatesFn;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                try {
                    return (List) ((Lambda) obj).invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return EmptyList.INSTANCE;
                }
            case 1:
                ModifierLocalManager modifierLocalManager = (ModifierLocalManager) obj;
                int i = 0;
                modifierLocalManager.invalidated = false;
                HashSet hashSet = new HashSet();
                MutableVector mutableVector = modifierLocalManager.removed;
                int i2 = mutableVector.size;
                MutableVector mutableVector2 = modifierLocalManager.removedLocal;
                if (i2 > 0) {
                    Object[] objArr = mutableVector.content;
                    int i3 = 0;
                    do {
                        LayoutNode layoutNode = (LayoutNode) objArr[i3];
                        ProvidableModifierLocal providableModifierLocal = (ProvidableModifierLocal) mutableVector2.content[i3];
                        Modifier.Node node = (Modifier.Node) layoutNode.nodes.head;
                        if (node.isAttached) {
                            ModifierLocalManager.invalidateConsumersOfNodeForKey(node, providableModifierLocal, hashSet);
                        }
                        i3++;
                    } while (i3 < i2);
                }
                mutableVector.clear();
                mutableVector2.clear();
                MutableVector mutableVector3 = modifierLocalManager.inserted;
                int i4 = mutableVector3.size;
                MutableVector mutableVector4 = modifierLocalManager.insertedLocal;
                if (i4 > 0) {
                    Object[] objArr2 = mutableVector3.content;
                    do {
                        BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) objArr2[i];
                        ProvidableModifierLocal providableModifierLocal2 = (ProvidableModifierLocal) mutableVector4.content[i];
                        if (backwardsCompatNode.isAttached) {
                            ModifierLocalManager.invalidateConsumersOfNodeForKey(backwardsCompatNode, providableModifierLocal2, hashSet);
                        }
                        i++;
                    } while (i < i4);
                }
                mutableVector3.clear();
                mutableVector4.clear();
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((BackwardsCompatNode) it2.next()).updateModifierLocalConsumer();
                }
                return unit;
            case 2:
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = ((LayoutNode) obj).layoutDelegate;
                layoutNodeLayoutDelegate.measurePassDelegate.childDelegatesDirty = true;
                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.lookaheadPassDelegate;
                if (lookaheadPassDelegate != null) {
                    lookaheadPassDelegate.childDelegatesDirty = true;
                }
                return unit;
            case 3:
                LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = (LayoutNodeLayoutDelegate.MeasurePassDelegate) obj;
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = LayoutNodeLayoutDelegate.this;
                layoutNodeLayoutDelegate2.nextChildPlaceOrder = 0;
                MutableVector mutableVector5 = layoutNodeLayoutDelegate2.layoutNode.get_children$ui_release();
                int i5 = mutableVector5.size;
                if (i5 > 0) {
                    Object[] objArr3 = mutableVector5.content;
                    int i6 = 0;
                    do {
                        LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate2 = ((LayoutNode) objArr3[i6]).layoutDelegate.measurePassDelegate;
                        measurePassDelegate2.previousPlaceOrder = measurePassDelegate2.placeOrder;
                        measurePassDelegate2.placeOrder = Integer.MAX_VALUE;
                        measurePassDelegate2.isPlacedByParent = false;
                        if (measurePassDelegate2.measuredByParent == 2) {
                            measurePassDelegate2.measuredByParent = 3;
                        }
                        i6++;
                    } while (i6 < i5);
                }
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate3 = LayoutNodeLayoutDelegate.this;
                MutableVector mutableVector6 = layoutNodeLayoutDelegate3.layoutNode.get_children$ui_release();
                int i7 = mutableVector6.size;
                if (i7 > 0) {
                    Object[] objArr4 = mutableVector6.content;
                    int i8 = 0;
                    do {
                        ((LayoutNode) objArr4[i8]).layoutDelegate.measurePassDelegate.alignmentLines.usedDuringParentLayout = false;
                        i8++;
                    } while (i8 < i7);
                }
                measurePassDelegate.getInnerCoordinator().getMeasureResult$ui_release().placeChildren();
                LayoutNode layoutNode2 = layoutNodeLayoutDelegate3.layoutNode;
                MutableVector mutableVector7 = layoutNode2.get_children$ui_release();
                int i9 = mutableVector7.size;
                if (i9 > 0) {
                    Object[] objArr5 = mutableVector7.content;
                    int i10 = 0;
                    do {
                        LayoutNode layoutNode3 = (LayoutNode) objArr5[i10];
                        if (layoutNode3.layoutDelegate.measurePassDelegate.previousPlaceOrder != layoutNode3.getPlaceOrder$ui_release()) {
                            layoutNode2.onZSortedChildrenInvalidated$ui_release();
                            layoutNode2.invalidateLayer$ui_release();
                            if (layoutNode3.getPlaceOrder$ui_release() == Integer.MAX_VALUE) {
                                layoutNode3.layoutDelegate.measurePassDelegate.markSubtreeAsNotPlaced$1();
                            }
                        }
                        i10++;
                    } while (i10 < i9);
                }
                MutableVector mutableVector8 = layoutNode2.get_children$ui_release();
                int i11 = mutableVector8.size;
                if (i11 > 0) {
                    Object[] objArr6 = mutableVector8.content;
                    int i12 = 0;
                    do {
                        LookaheadAlignmentLines lookaheadAlignmentLines = ((LayoutNode) objArr6[i12]).layoutDelegate.measurePassDelegate.alignmentLines;
                        lookaheadAlignmentLines.previousUsedDuringParentLayout = lookaheadAlignmentLines.usedDuringParentLayout;
                        i12++;
                    } while (i12 < i11);
                }
                return unit;
            case 4:
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate4 = (LayoutNodeLayoutDelegate) obj;
                layoutNodeLayoutDelegate4.getOuterCoordinator().mo415measureBRTryo0(layoutNodeLayoutDelegate4.performMeasureConstraints);
                return unit;
            case OffsetKt.Right /* 5 */:
                NodeCoordinator nodeCoordinator = ((NodeCoordinator) obj).wrappedBy;
                if (nodeCoordinator != null) {
                    nodeCoordinator.invalidateLayer();
                }
                return unit;
            case OffsetKt.End /* 6 */:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = NodeCoordinator.graphicsLayerScope;
                ((Function1) obj).invoke(reusableGraphicsLayerScope);
                reusableGraphicsLayerScope.outline = reusableGraphicsLayerScope.shape.mo11createOutlinePq9zytI(reusableGraphicsLayerScope.size, reusableGraphicsLayerScope.layoutDirection, reusableGraphicsLayerScope.graphicsDensity);
                return unit;
            case 7:
                JobKt.cancel(((AndroidPlatformTextInputSession) obj).coroutineScope, null);
                return unit;
            case 8:
                ((AndroidTextToolbar) obj).actionMode = null;
                return unit;
            case OffsetKt.Start /* 9 */:
                Object systemService = ((View) ((ImageLoader$Builder) obj).applicationContext).getContext().getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService;
            case OffsetKt.Left /* 10 */:
                return new BaseInputConnection(((TextInputServiceAndroid) obj).view, false);
            case 11:
                ShaderBrushSpan shaderBrushSpan = (ShaderBrushSpan) obj;
                if (((Size) shaderBrushSpan.size$delegate.getValue()).packedValue != 9205357640488583168L) {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = shaderBrushSpan.size$delegate;
                    if (!Size.m295isEmptyimpl(((Size) parcelableSnapshotMutableState.getValue()).packedValue)) {
                        return shaderBrushSpan.shaderBrush.mo310createShaderuvyYCjk(((Size) parcelableSnapshotMutableState.getValue()).packedValue);
                    }
                }
                return null;
            case 12:
                PopupLayout popupLayout = (PopupLayout) obj;
                parentLayoutCoordinates = popupLayout.getParentLayoutCoordinates();
                return Boolean.valueOf((((parentLayoutCoordinates == null || !parentLayoutCoordinates.isAttached()) ? null : parentLayoutCoordinates) == null || popupLayout.m605getPopupContentSizebOM6tXw() == null) ? false : true);
            case 13:
                return Lifecycle.getSavedStateHandlesVM((ViewModelStoreOwner) obj);
            case 14:
                return ((LayoutNode$Companion$Constructor$1) obj).invoke();
            case OffsetKt.Horizontal /* 15 */:
                final DrawablePainter drawablePainter = (DrawablePainter) obj;
                return new Drawable.Callback() { // from class: com.google.accompanist.drawablepainter.DrawablePainter$callback$2$1
                    @Override // android.graphics.drawable.Drawable.Callback
                    public final void invalidateDrawable(Drawable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                        DrawablePainter drawablePainter2 = DrawablePainter.this;
                        drawablePainter2.drawInvalidateTick$delegate.setValue(Integer.valueOf(((Number) drawablePainter2.drawInvalidateTick$delegate.getValue()).intValue() + 1));
                        Object obj2 = DrawablePainterKt.MAIN_HANDLER$delegate;
                        Drawable drawable = drawablePainter2.drawable;
                        drawablePainter2.drawableIntrinsicSize$delegate.setValue(new Size((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? 9205357640488583168L : FragmentManager$FragmentIntentSenderContract.Size(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())));
                    }

                    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.Lazy] */
                    @Override // android.graphics.drawable.Drawable.Callback
                    public final void scheduleDrawable(Drawable d, Runnable what, long j2) {
                        Intrinsics.checkNotNullParameter(d, "d");
                        Intrinsics.checkNotNullParameter(what, "what");
                        ((Handler) DrawablePainterKt.MAIN_HANDLER$delegate.getValue()).postAtTime(what, j2);
                    }

                    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.Lazy] */
                    @Override // android.graphics.drawable.Drawable.Callback
                    public final void unscheduleDrawable(Drawable d, Runnable what) {
                        Intrinsics.checkNotNullParameter(d, "d");
                        Intrinsics.checkNotNullParameter(what, "what");
                        ((Handler) DrawablePainterKt.MAIN_HANDLER$delegate.getValue()).removeCallbacks(what);
                    }
                };
            case 16:
                return Intrinsics.iterator((Object[]) obj);
            case 17:
                return obj;
            case 18:
                return (List) obj;
            default:
                ResourceFileSystem resourceFileSystem = (ResourceFileSystem) obj;
                ClassLoader classLoader = resourceFileSystem.classLoader;
                Enumeration<URL> resources = classLoader.getResources("");
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                ArrayList list = Collections.list(resources);
                Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = list.iterator();
                while (true) {
                    boolean hasNext = it3.hasNext();
                    FileSystem fileSystem = resourceFileSystem.systemFileSystem;
                    if (!hasNext) {
                        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                        ArrayList list2 = Collections.list(resources2);
                        Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it4 = list2.iterator();
                        while (it4.hasNext()) {
                            URL url = (URL) it4.next();
                            Intrinsics.checkNotNull(url);
                            String url2 = url.toString();
                            Intrinsics.checkNotNullExpressionValue(url2, "toString(...)");
                            if (StringsKt__StringsJVMKt.startsWith(url2, "jar:file:", z) && (lastIndexOf$default = StringsKt.lastIndexOf$default(6, url2, "!")) != -1) {
                                String str = Path.DIRECTORY_SEPARATOR;
                                String substring = url2.substring(4, lastIndexOf$default);
                                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                                Path path = Path.Companion.get$default(new File(URI.create(substring)));
                                JvmFileHandle openReadOnly = fileSystem.openReadOnly(path);
                                try {
                                    size = openReadOnly.size() - 22;
                                    j = 0;
                                } finally {
                                }
                                if (size < 0) {
                                    throw new IOException("not a zip: size=" + openReadOnly.size());
                                }
                                long max = Math.max(size - 65536, 0L);
                                while (true) {
                                    RealBufferedSource buffer = Okio.buffer(openReadOnly.source(size));
                                    try {
                                        if (buffer.readIntLe() == 101010256) {
                                            int readShortLe = buffer.readShortLe() & 65535;
                                            int readShortLe2 = buffer.readShortLe() & 65535;
                                            it = it4;
                                            long readShortLe3 = buffer.readShortLe() & 65535;
                                            if (readShortLe3 != (buffer.readShortLe() & 65535) || readShortLe != 0 || readShortLe2 != 0) {
                                                throw new IOException("unsupported zip: spanned");
                                            }
                                            arrayList = arrayList2;
                                            buffer.skip(4L);
                                            int readShortLe4 = buffer.readShortLe() & 65535;
                                            EocdRecord eocdRecord = new EocdRecord(readShortLe4, readShortLe3, buffer.readIntLe() & 4294967295L);
                                            buffer.readUtf8(readShortLe4);
                                            buffer.close();
                                            long j2 = size - 20;
                                            long j3 = 0;
                                            if (j2 > 0) {
                                                buffer = Okio.buffer(openReadOnly.source(j2));
                                                try {
                                                    if (buffer.readIntLe() == 117853008) {
                                                        int readIntLe2 = buffer.readIntLe();
                                                        long readLongLe = buffer.readLongLe();
                                                        if (buffer.readIntLe() != 1 || readIntLe2 != 0) {
                                                            throw new IOException("unsupported zip: spanned");
                                                        }
                                                        buffer = Okio.buffer(openReadOnly.source(readLongLe));
                                                        try {
                                                            readIntLe = buffer.readIntLe();
                                                        } catch (Throwable th4) {
                                                            try {
                                                            } catch (Throwable th5) {
                                                                ResultKt.addSuppressed(th4, th5);
                                                            }
                                                            th3 = th4;
                                                        }
                                                        if (readIntLe != 101075792) {
                                                            throw new IOException("bad zip: expected " + ZipFilesKt.getHex(101075792) + " but was " + ZipFilesKt.getHex(readIntLe));
                                                        }
                                                        buffer.skip(12L);
                                                        int readIntLe3 = buffer.readIntLe();
                                                        int readIntLe4 = buffer.readIntLe();
                                                        long readLongLe2 = buffer.readLongLe();
                                                        if (readLongLe2 != buffer.readLongLe() || readIntLe3 != 0 || readIntLe4 != 0) {
                                                            throw new IOException("unsupported zip: spanned");
                                                        }
                                                        buffer.skip(8L);
                                                        EocdRecord eocdRecord2 = new EocdRecord(readShortLe4, readLongLe2, buffer.readLongLe());
                                                        try {
                                                            th3 = null;
                                                        } catch (Throwable th6) {
                                                            th3 = th6;
                                                        }
                                                        eocdRecord = eocdRecord2;
                                                        if (th3 != null) {
                                                            throw th3;
                                                        }
                                                    }
                                                    try {
                                                        th2 = null;
                                                    } catch (Throwable th7) {
                                                        th2 = th7;
                                                    }
                                                } catch (Throwable th8) {
                                                    try {
                                                    } catch (Throwable th9) {
                                                        ResultKt.addSuppressed(th8, th9);
                                                    }
                                                    th2 = th8;
                                                    eocdRecord = eocdRecord;
                                                }
                                                if (th2 != null) {
                                                    throw th2;
                                                }
                                            }
                                            ArrayList arrayList4 = new ArrayList();
                                            buffer = Okio.buffer(openReadOnly.source(eocdRecord.centralDirectoryOffset));
                                            try {
                                                long j4 = eocdRecord.entryCount;
                                                while (j3 < j4) {
                                                    ZipEntry readCentralDirectoryZipEntry = ZipFilesKt.readCentralDirectoryZipEntry(buffer);
                                                    long j5 = j4;
                                                    if (readCentralDirectoryZipEntry.offset >= eocdRecord.centralDirectoryOffset) {
                                                        throw new IOException("bad zip: local file header offset >= central directory offset");
                                                        break;
                                                    } else {
                                                        Path path2 = ResourceFileSystem.ROOT;
                                                        if (Path.Companion.access$keepPath(readCentralDirectoryZipEntry.canonicalPath)) {
                                                            arrayList4.add(readCentralDirectoryZipEntry);
                                                        }
                                                        j3++;
                                                        j4 = j5;
                                                    }
                                                }
                                                try {
                                                    th = null;
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                }
                                            } catch (Throwable th11) {
                                                try {
                                                } catch (Throwable th12) {
                                                    ResultKt.addSuppressed(th11, th12);
                                                }
                                                th = th11;
                                            }
                                            if (th != null) {
                                                throw th;
                                            }
                                            ZipFileSystem zipFileSystem = new ZipFileSystem(path, fileSystem, ZipFilesKt.buildIndex(arrayList4));
                                            try {
                                                openReadOnly.close();
                                            } catch (Throwable unused2) {
                                            }
                                            pair = new Pair(zipFileSystem, ResourceFileSystem.ROOT);
                                        } else {
                                            Iterator it5 = it4;
                                            long j6 = j;
                                            ArrayList arrayList5 = arrayList2;
                                            buffer.close();
                                            size--;
                                            if (size < max) {
                                                throw new IOException("not a zip: end of central directory signature not found");
                                            }
                                            arrayList2 = arrayList5;
                                            j = j6;
                                            it4 = it5;
                                        }
                                    } finally {
                                        buffer.close();
                                    }
                                }
                            } else {
                                it = it4;
                                arrayList = arrayList2;
                                pair = null;
                            }
                            if (pair != null) {
                                arrayList3.add(pair);
                            }
                            arrayList2 = arrayList;
                            it4 = it;
                            z = false;
                        }
                        return CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList3);
                    }
                    URL url3 = (URL) it3.next();
                    Intrinsics.checkNotNull(url3);
                    if (Intrinsics.areEqual(url3.getProtocol(), "file")) {
                        String str2 = Path.DIRECTORY_SEPARATOR;
                        pair2 = new Pair(fileSystem, Path.Companion.get$default(new File(url3.toURI())));
                    } else {
                        pair2 = null;
                    }
                    if (pair2 != null) {
                        arrayList2.add(pair2);
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Handshake$peerCertificates$2(Function0 function0) {
        super(0);
        this.$r8$classId = 0;
        this.$peerCertificatesFn = (Lambda) function0;
    }
}
