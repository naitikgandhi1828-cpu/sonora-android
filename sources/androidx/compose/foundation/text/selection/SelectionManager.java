package androidx.compose.foundation.text.selection;

import android.graphics.Typeface;
import android.view.ActionMode;
import androidx.activity.OnBackPressedDispatcher$addCallback$1;
import androidx.activity.compose.BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1;
import androidx.collection.LongIntMapKt;
import androidx.collection.LongObjectMapKt;
import androidx.collection.MutableLongIntMap;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.AndroidClipboardManager;
import androidx.compose.ui.platform.AndroidTextToolbar;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.TypefaceResult$Immutable;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoader$Builder;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveNameOrder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SelectionManager {
    public final ParcelableSnapshotMutableState _isInTouchMode;
    public final ParcelableSnapshotMutableState _selection;
    public ClipboardManager clipboardManager;
    public LayoutCoordinates containerLayoutCoordinates;
    public final ParcelableSnapshotMutableState currentDragPosition$delegate;
    public final ParcelableSnapshotMutableState dragBeginPosition$delegate;
    public final ParcelableSnapshotMutableState dragTotalDistance$delegate;
    public final ParcelableSnapshotMutableState draggingHandle$delegate;
    public final ParcelableSnapshotMutableState endHandlePosition$delegate;
    public final FocusRequester focusRequester;
    public HapticFeedback hapticFeedBack;
    public final ParcelableSnapshotMutableState hasFocus$delegate;
    public Lambda onSelectionChange;
    public Offset previousPosition;
    public SelectionLayout previousSelectionLayout;
    public final SelectionRegistrarImpl selectionRegistrar;
    public boolean showToolbar;
    public final ParcelableSnapshotMutableState startHandlePosition$delegate;
    public TextToolbar textToolbar;

    /* renamed from: androidx.compose.foundation.text.selection.SelectionManager$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ SelectionManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(SelectionManager selectionManager, int i) {
            super(1);
            this.$r8$classId = i;
            this.this$0 = selectionManager;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Selection.AnchorInfo anchorInfo;
            Selection.AnchorInfo anchorInfo2;
            boolean z;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    long longValue = ((Number) obj).longValue();
                    SelectionManager selectionManager = this.this$0;
                    if (selectionManager.selectionRegistrar.getSubselections().contains(longValue)) {
                        selectionManager.updateHandleOffsets();
                        selectionManager.updateSelectionToolbar();
                    }
                    return Unit.INSTANCE;
                case 1:
                    return new BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1(6, this.this$0);
                case 2:
                    long longValue2 = ((Number) obj).longValue();
                    SelectionManager selectionManager2 = this.this$0;
                    if (selectionManager2.selectionRegistrar.getSubselections().contains(longValue2)) {
                        selectionManager2.onRelease();
                        selectionManager2.setSelection(null);
                    }
                    return Unit.INSTANCE;
                case 3:
                    long longValue3 = ((Number) obj).longValue();
                    SelectionManager selectionManager3 = this.this$0;
                    Selection selection = selectionManager3.getSelection();
                    if (selection != null && (anchorInfo2 = selection.start) != null && longValue3 == anchorInfo2.selectableId) {
                        selectionManager3.startHandlePosition$delegate.setValue(null);
                    }
                    Selection selection2 = selectionManager3.getSelection();
                    if (selection2 != null && (anchorInfo = selection2.end) != null && longValue3 == anchorInfo.selectableId) {
                        selectionManager3.endHandlePosition$delegate.setValue(null);
                    }
                    if (selectionManager3.selectionRegistrar.getSubselections().contains(longValue3)) {
                        selectionManager3.updateSelectionToolbar();
                    }
                    return Unit.INSTANCE;
                case 4:
                    LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
                    SelectionManager selectionManager4 = this.this$0;
                    selectionManager4.containerLayoutCoordinates = layoutCoordinates;
                    if (selectionManager4.getHasFocus() && selectionManager4.getSelection() != null) {
                        Offset offset = layoutCoordinates != null ? new Offset(layoutCoordinates.mo423localToWindowMKHz9U(0L)) : null;
                        if (!Intrinsics.areEqual(selectionManager4.previousPosition, offset)) {
                            selectionManager4.previousPosition = offset;
                            selectionManager4.updateHandleOffsets();
                            selectionManager4.updateSelectionToolbar();
                        }
                    }
                    return Unit.INSTANCE;
                case OffsetKt.Right /* 5 */:
                    FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                    boolean isFocused = focusStateImpl.isFocused();
                    SelectionManager selectionManager5 = this.this$0;
                    if (!isFocused && selectionManager5.getHasFocus()) {
                        selectionManager5.onRelease();
                    }
                    selectionManager5.hasFocus$delegate.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                    return Unit.INSTANCE;
                case OffsetKt.End /* 6 */:
                    this.this$0.setInTouchMode(((Boolean) obj).booleanValue());
                    return Unit.INSTANCE;
                case 7:
                    if (BasicTextKt.platformDefaultKeyMapping.mo135mapZmokQxo(((KeyEvent) obj).nativeKeyEvent) == 17) {
                        this.this$0.copy$foundation_release();
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                default:
                    this.this$0.setSelection((Selection) obj);
                    return Unit.INSTANCE;
            }
        }
    }

    /* renamed from: androidx.compose.foundation.text.selection.SelectionManager$2, reason: invalid class name */
    public final class AnonymousClass2 extends Lambda implements Function4 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(int i, Object obj) {
            super(4);
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
        
            if (r13 <= r12) goto L33;
         */
        @Override // kotlin.jvm.functions.Function4
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    boolean booleanValue = ((Boolean) obj).booleanValue();
                    LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj2;
                    long j = ((Offset) obj3).packedValue;
                    SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0 = (SelectionAdjustment$Companion$$ExternalSyntheticLambda0) obj4;
                    long mo420getSizeYbymL2g = layoutCoordinates.mo420getSizeYbymL2g();
                    float f = (int) (mo420getSizeYbymL2g >> 32);
                    float f2 = (int) (mo420getSizeYbymL2g & 4294967295L);
                    float m281getXimpl = Offset.m281getXimpl(j);
                    if (0.0f <= m281getXimpl && m281getXimpl <= f) {
                        float m282getYimpl = Offset.m282getYimpl(j);
                        if (0.0f <= m282getYimpl) {
                            break;
                        }
                    }
                    if (Offset.m281getXimpl(j) < 0.0f) {
                        f = 0.0f;
                    } else if (Offset.m281getXimpl(j) <= f) {
                        f = Offset.m281getXimpl(j);
                    }
                    if (Offset.m282getYimpl(j) < 0.0f) {
                        f2 = 0.0f;
                    } else if (Offset.m282getYimpl(j) <= f2) {
                        f2 = Offset.m282getYimpl(j);
                    }
                    j = TsUtil.Offset(f, f2);
                    SelectionManager selectionManager = (SelectionManager) this.this$0;
                    long m174access$convertToContainerCoordinatesR5De75A = SelectionManager.m174access$convertToContainerCoordinatesR5De75A(selectionManager, layoutCoordinates, j);
                    if (TsUtil.m632isSpecifiedk4lQ0M(m174access$convertToContainerCoordinatesR5De75A)) {
                        selectionManager.setInTouchMode(booleanValue);
                        selectionManager.previousSelectionLayout = null;
                        selectionManager.m175updateSelectionjyLRC_s$foundation_release(m174access$convertToContainerCoordinatesR5De75A, 9205357640488583168L, false, selectionAdjustment$Companion$$ExternalSyntheticLambda0);
                        selectionManager.focusRequester.focus$ui_release();
                        selectionManager.showToolbar = false;
                        selectionManager.updateSelectionToolbar();
                    }
                    return Unit.INSTANCE;
                default:
                    int i = ((FontStyle) obj3).value;
                    AndroidParagraphIntrinsics androidParagraphIntrinsics = (AndroidParagraphIntrinsics) this.this$0;
                    TypefaceResult$Immutable m537resolveDPcqOEQ = ((FontFamilyResolverImpl) androidParagraphIntrinsics.fontFamilyResolver).m537resolveDPcqOEQ((FontFamily) obj, (FontWeight) obj2, i, ((FontSynthesis) obj4).value);
                    if (m537resolveDPcqOEQ instanceof TypefaceResult$Immutable) {
                        Object obj5 = m537resolveDPcqOEQ.value;
                        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                        return (Typeface) obj5;
                    }
                    ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder(m537resolveDPcqOEQ, androidParagraphIntrinsics.resolvedTypefaces);
                    androidParagraphIntrinsics.resolvedTypefaces = imageLoader$Builder;
                    Object obj6 = imageLoader$Builder.options;
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
                    return (Typeface) obj6;
            }
        }
    }

    /* renamed from: androidx.compose.foundation.text.selection.SelectionManager$4, reason: invalid class name */
    public final class AnonymousClass4 extends Lambda implements Function6 {
        public AnonymousClass4() {
            super(6);
        }
    }

    /* renamed from: androidx.compose.foundation.text.selection.SelectionManager$5, reason: invalid class name */
    public final class AnonymousClass5 extends Lambda implements Function0 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ SelectionManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass5(SelectionManager selectionManager, int i) {
            super(0);
            this.$r8$classId = i;
            this.this$0 = selectionManager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    SelectionManager selectionManager = this.this$0;
                    selectionManager.showToolbar = true;
                    selectionManager.updateSelectionToolbar();
                    selectionManager.draggingHandle$delegate.setValue(null);
                    selectionManager.currentDragPosition$delegate.setValue(null);
                    return Unit.INSTANCE;
                case 1:
                    Offset offset = (Offset) this.this$0.startHandlePosition$delegate.getValue();
                    return new Offset(offset != null ? offset.packedValue : 9205357640488583168L);
                case 2:
                    Offset offset2 = (Offset) this.this$0.endHandlePosition$delegate.getValue();
                    return new Offset(offset2 != null ? offset2.packedValue : 9205357640488583168L);
                default:
                    this.this$0.onRelease();
                    return Unit.INSTANCE;
            }
        }
    }

    public SelectionManager(SelectionRegistrarImpl selectionRegistrarImpl) {
        this.selectionRegistrar = selectionRegistrarImpl;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this._selection = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this._isInTouchMode = AnchoredGroupPath.mutableStateOf(Boolean.TRUE, neverEqualPolicy);
        this.onSelectionChange = new AnonymousClass1(this, 8);
        this.focusRequester = new FocusRequester();
        this.hasFocus$delegate = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
        this.dragBeginPosition$delegate = AnchoredGroupPath.mutableStateOf(new Offset(0L), neverEqualPolicy);
        this.dragTotalDistance$delegate = AnchoredGroupPath.mutableStateOf(new Offset(0L), neverEqualPolicy);
        this.startHandlePosition$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.endHandlePosition$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.draggingHandle$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.currentDragPosition$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        selectionRegistrarImpl.onPositionChangeCallback = new AnonymousClass1(this, 0);
        selectionRegistrarImpl.onSelectionUpdateStartCallback = new AnonymousClass2(0, this);
        selectionRegistrarImpl.onSelectionUpdateCallback = new AnonymousClass4();
        selectionRegistrarImpl.onSelectionUpdateEndCallback = new AnonymousClass5(this, 0);
        selectionRegistrarImpl.onSelectableChangeCallback = new AnonymousClass1(this, 2);
        selectionRegistrarImpl.afterSelectableUnsubscribe = new AnonymousClass1(this, 3);
    }

    /* renamed from: access$convertToContainerCoordinates-R5De75A, reason: not valid java name */
    public static final long m174access$convertToContainerCoordinatesR5De75A(SelectionManager selectionManager, LayoutCoordinates layoutCoordinates, long j) {
        LayoutCoordinates layoutCoordinates2 = selectionManager.containerLayoutCoordinates;
        if (layoutCoordinates2 == null || !layoutCoordinates2.isAttached()) {
            return 9205357640488583168L;
        }
        return selectionManager.requireContainerCoordinates$foundation_release().mo421localPositionOfR5De75A(layoutCoordinates, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void copy$foundation_release() {
        AnnotatedString annotatedString;
        ClipboardManager clipboardManager;
        if (getSelection() != null) {
            SelectionRegistrarImpl selectionRegistrarImpl = this.selectionRegistrar;
            if (selectionRegistrarImpl.getSubselections()._size != 0) {
                AnnotatedString.Builder builder = new AnnotatedString.Builder();
                ArrayList sort = selectionRegistrarImpl.sort(requireContainerCoordinates$foundation_release());
                int size = sort.size();
                for (int i = 0; i < size; i++) {
                    MultiWidgetSelectionDelegate multiWidgetSelectionDelegate = (MultiWidgetSelectionDelegate) sort.get(i);
                    Selection selection = (Selection) selectionRegistrarImpl.getSubselections().get(multiWidgetSelectionDelegate.selectableId);
                    if (selection != null) {
                        AnnotatedString text = multiWidgetSelectionDelegate.getText();
                        boolean z = selection.handlesCrossed;
                        Selection.AnchorInfo anchorInfo = selection.start;
                        Selection.AnchorInfo anchorInfo2 = selection.end;
                        builder.append(z ? text.subSequence(anchorInfo2.offset, anchorInfo.offset) : text.subSequence(anchorInfo.offset, anchorInfo2.offset));
                    }
                }
                annotatedString = builder.toAnnotatedString();
                if (annotatedString == null) {
                    AnnotatedString annotatedString2 = annotatedString.text.length() > 0 ? annotatedString : null;
                    if (annotatedString2 == null || (clipboardManager = this.clipboardManager) == null) {
                        return;
                    }
                    ((AndroidClipboardManager) clipboardManager).setText(annotatedString2);
                    return;
                }
                return;
            }
        }
        annotatedString = null;
        if (annotatedString == null) {
        }
    }

    public final Handle getDraggingHandle() {
        return (Handle) this.draggingHandle$delegate.getValue();
    }

    public final boolean getHasFocus() {
        return ((Boolean) this.hasFocus$delegate.getValue()).booleanValue();
    }

    public final Selection getSelection() {
        return (Selection) this._selection.getValue();
    }

    public final boolean isEntireContainerSelected$foundation_release() {
        Selection selection;
        LayoutCoordinates requireContainerCoordinates$foundation_release = requireContainerCoordinates$foundation_release();
        SelectionRegistrarImpl selectionRegistrarImpl = this.selectionRegistrar;
        ArrayList sort = selectionRegistrarImpl.sort(requireContainerCoordinates$foundation_release);
        if (sort.isEmpty()) {
            return true;
        }
        int size = sort.size();
        for (int i = 0; i < size; i++) {
            MultiWidgetSelectionDelegate multiWidgetSelectionDelegate = (MultiWidgetSelectionDelegate) sort.get(i);
            AnnotatedString text = multiWidgetSelectionDelegate.getText();
            if (text.text.length() != 0 && ((selection = (Selection) selectionRegistrarImpl.getSubselections().get(multiWidgetSelectionDelegate.selectableId)) == null || Math.abs(selection.start.offset - selection.end.offset) != text.text.length())) {
                return false;
            }
        }
        return true;
    }

    public final boolean isInTouchMode() {
        return ((Boolean) this._isInTouchMode.getValue()).booleanValue();
    }

    public final boolean isNonEmptySelection$foundation_release() {
        Selection selection = getSelection();
        if (selection == null) {
            return false;
        }
        Selection.AnchorInfo anchorInfo = selection.start;
        Selection.AnchorInfo anchorInfo2 = selection.end;
        if (Intrinsics.areEqual(anchorInfo, anchorInfo2)) {
            return false;
        }
        if (anchorInfo.selectableId == anchorInfo2.selectableId) {
            return true;
        }
        LayoutCoordinates requireContainerCoordinates$foundation_release = requireContainerCoordinates$foundation_release();
        SelectionRegistrarImpl selectionRegistrarImpl = this.selectionRegistrar;
        ArrayList sort = selectionRegistrarImpl.sort(requireContainerCoordinates$foundation_release);
        int size = sort.size();
        for (int i = 0; i < size; i++) {
            Selection selection2 = (Selection) selectionRegistrarImpl.getSubselections().get(((MultiWidgetSelectionDelegate) sort.get(i)).selectableId);
            if (selection2 != null && selection2.start.offset != selection2.end.offset) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void onRelease() {
        HapticFeedback hapticFeedback;
        MutableLongObjectMap mutableLongObjectMap = LongObjectMapKt.EmptyLongObjectMap;
        Intrinsics.checkNotNull(mutableLongObjectMap, "null cannot be cast to non-null type androidx.collection.LongObjectMap<V of androidx.collection.LongObjectMapKt.emptyLongObjectMap>");
        this.selectionRegistrar.subselections$delegate.setValue(mutableLongObjectMap);
        this.showToolbar = false;
        updateSelectionToolbar();
        if (getSelection() != null) {
            this.onSelectionChange.invoke(null);
            if (!isInTouchMode() || (hapticFeedback = this.hapticFeedBack) == null) {
                return;
            }
            ((PlatformHapticFeedback) hapticFeedback).m398performHapticFeedbackCdsT49E();
        }
    }

    public final LayoutCoordinates requireContainerCoordinates$foundation_release() {
        LayoutCoordinates layoutCoordinates = this.containerLayoutCoordinates;
        if (layoutCoordinates == null) {
            throw new IllegalArgumentException("null coordinates");
        }
        if (layoutCoordinates.isAttached()) {
            return layoutCoordinates;
        }
        throw new IllegalArgumentException("unattached coordinates");
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void selectAll$foundation_release() {
        Selection selection;
        ArrayList arrayList;
        LayoutCoordinates requireContainerCoordinates$foundation_release = requireContainerCoordinates$foundation_release();
        SelectionRegistrarImpl selectionRegistrarImpl = this.selectionRegistrar;
        ArrayList sort = selectionRegistrarImpl.sort(requireContainerCoordinates$foundation_release);
        if (sort.isEmpty()) {
            return;
        }
        MutableLongObjectMap mutableLongObjectMap = LongObjectMapKt.EmptyLongObjectMap;
        MutableLongObjectMap mutableLongObjectMap2 = new MutableLongObjectMap();
        int size = sort.size();
        int i = 0;
        Selection selection2 = null;
        Selection selection3 = null;
        while (i < size) {
            MultiWidgetSelectionDelegate multiWidgetSelectionDelegate = (MultiWidgetSelectionDelegate) sort.get(i);
            TextLayoutResult textLayoutResult = (TextLayoutResult) multiWidgetSelectionDelegate.layoutResultCallback.invoke();
            long j = multiWidgetSelectionDelegate.selectableId;
            if (textLayoutResult == null) {
                arrayList = sort;
                selection = null;
            } else {
                int length = textLayoutResult.layoutInput.text.text.length();
                arrayList = sort;
                selection = new Selection(new Selection.AnchorInfo(textLayoutResult.getBidiRunDirection(0), 0, j), new Selection.AnchorInfo(textLayoutResult.getBidiRunDirection(Math.max(length - 1, 0)), length, j), false);
            }
            if (selection != null) {
                if (selection2 == null) {
                    selection2 = selection;
                }
                int findAbsoluteInsertIndex = mutableLongObjectMap2.findAbsoluteInsertIndex(j);
                Object[] objArr = mutableLongObjectMap2.values;
                Object obj = objArr[findAbsoluteInsertIndex];
                mutableLongObjectMap2.keys[findAbsoluteInsertIndex] = j;
                objArr[findAbsoluteInsertIndex] = selection;
                selection3 = selection;
            }
            i++;
            sort = arrayList;
        }
        if (mutableLongObjectMap2._size == 0) {
            return;
        }
        if (selection2 != selection3) {
            Intrinsics.checkNotNull(selection2);
            Intrinsics.checkNotNull(selection3);
            selection2 = new Selection(selection2.start, selection3.end, false);
        }
        selectionRegistrarImpl.subselections$delegate.setValue(mutableLongObjectMap2);
        this.onSelectionChange.invoke(selection2);
        this.previousSelectionLayout = null;
    }

    public final void setInTouchMode(boolean z) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this._isInTouchMode;
        if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue() != z) {
            parcelableSnapshotMutableState.setValue(Boolean.valueOf(z));
            updateSelectionToolbar();
        }
    }

    public final void setSelection(Selection selection) {
        this._selection.setValue(selection);
        if (selection != null) {
            updateHandleOffsets();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (androidx.compose.foundation.text.selection.SimpleLayoutKt.m179containsInclusiveUv8p0NA(r9, r4) == false) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateHandleOffsets() {
        Offset offset;
        Selection.AnchorInfo anchorInfo;
        Selection.AnchorInfo anchorInfo2;
        Selection selection = getSelection();
        LayoutCoordinates layoutCoordinates = this.containerLayoutCoordinates;
        SelectionRegistrarImpl selectionRegistrarImpl = this.selectionRegistrar;
        Offset offset2 = null;
        MultiWidgetSelectionDelegate multiWidgetSelectionDelegate = (selection == null || (anchorInfo2 = selection.start) == null) ? null : (MultiWidgetSelectionDelegate) selectionRegistrarImpl._selectableMap.get(anchorInfo2.selectableId);
        MultiWidgetSelectionDelegate multiWidgetSelectionDelegate2 = (selection == null || (anchorInfo = selection.end) == null) ? null : (MultiWidgetSelectionDelegate) selectionRegistrarImpl._selectableMap.get(anchorInfo.selectableId);
        LayoutCoordinates layoutCoordinates2 = multiWidgetSelectionDelegate != null ? multiWidgetSelectionDelegate.getLayoutCoordinates() : null;
        LayoutCoordinates layoutCoordinates3 = multiWidgetSelectionDelegate2 != null ? multiWidgetSelectionDelegate2.getLayoutCoordinates() : null;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.endHandlePosition$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.startHandlePosition$delegate;
        if (selection == null || layoutCoordinates == null || !layoutCoordinates.isAttached() || (layoutCoordinates2 == null && layoutCoordinates3 == null)) {
            parcelableSnapshotMutableState2.setValue(null);
            parcelableSnapshotMutableState.setValue(null);
            return;
        }
        Rect visibleBounds = SimpleLayoutKt.visibleBounds(layoutCoordinates);
        if (layoutCoordinates2 != null) {
            long m172getHandlePositiondBAh8RU = multiWidgetSelectionDelegate.m172getHandlePositiondBAh8RU(selection, true);
            if (!TsUtil.m633isUnspecifiedk4lQ0M(m172getHandlePositiondBAh8RU)) {
                long mo421localPositionOfR5De75A = layoutCoordinates.mo421localPositionOfR5De75A(layoutCoordinates2, m172getHandlePositiondBAh8RU);
                offset = new Offset(mo421localPositionOfR5De75A);
                if (getDraggingHandle() != Handle.SelectionStart) {
                }
                parcelableSnapshotMutableState2.setValue(offset);
                if (layoutCoordinates3 != null) {
                    long m172getHandlePositiondBAh8RU2 = multiWidgetSelectionDelegate2.m172getHandlePositiondBAh8RU(selection, false);
                    if (!TsUtil.m633isUnspecifiedk4lQ0M(m172getHandlePositiondBAh8RU2)) {
                        long mo421localPositionOfR5De75A2 = layoutCoordinates.mo421localPositionOfR5De75A(layoutCoordinates3, m172getHandlePositiondBAh8RU2);
                        Offset offset3 = new Offset(mo421localPositionOfR5De75A2);
                        if (getDraggingHandle() == Handle.SelectionEnd || SimpleLayoutKt.m179containsInclusiveUv8p0NA(visibleBounds, mo421localPositionOfR5De75A2)) {
                            offset2 = offset3;
                        }
                    }
                }
                parcelableSnapshotMutableState.setValue(offset2);
            }
        }
        offset = null;
        parcelableSnapshotMutableState2.setValue(offset);
        if (layoutCoordinates3 != null) {
        }
        parcelableSnapshotMutableState.setValue(offset2);
    }

    /* JADX WARN: Type inference failed for: r2v16, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* renamed from: updateSelection-jyLRC_s$foundation_release, reason: not valid java name */
    public final boolean m175updateSelectionjyLRC_s$foundation_release(long j, long j2, boolean z, SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0) {
        ArrayList arrayList;
        SelectionLayout singleSelectionLayout;
        SelectionRegistrarImpl selectionRegistrarImpl;
        TextLayoutResult textLayoutResult;
        SelectionRegistrarImpl selectionRegistrarImpl2;
        int i;
        ArrayList arrayList2;
        SelectionLayoutBuilder selectionLayoutBuilder;
        int appendSelectableInfo_Parwq6A$otherDirection;
        int i2;
        ArrayList arrayList3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Selection.AnchorInfo anchorInfo;
        Selection.AnchorInfo anchorInfo2;
        Selection.AnchorInfo anchorInfo3;
        int i9 = 1;
        this.draggingHandle$delegate.setValue(z ? Handle.SelectionStart : Handle.SelectionEnd);
        this.currentDragPosition$delegate.setValue(new Offset(j));
        LayoutCoordinates requireContainerCoordinates$foundation_release = requireContainerCoordinates$foundation_release();
        SelectionRegistrarImpl selectionRegistrarImpl3 = this.selectionRegistrar;
        ArrayList sort = selectionRegistrarImpl3.sort(requireContainerCoordinates$foundation_release);
        int i10 = LongIntMapKt.$r8$clinit;
        MutableLongIntMap mutableLongIntMap = new MutableLongIntMap(6);
        int size = sort.size();
        for (int i11 = 0; i11 < size; i11++) {
            mutableLongIntMap.set(((MultiWidgetSelectionDelegate) sort.get(i11)).selectableId, i11);
        }
        SelectionLayoutBuilder selectionLayoutBuilder2 = new SelectionLayoutBuilder(j, j2, requireContainerCoordinates$foundation_release, z, TsUtil.m633isUnspecifiedk4lQ0M(j2) ? null : getSelection(), new DriveNameOrder(i9, mutableLongIntMap));
        int size2 = sort.size();
        int i12 = 0;
        while (true) {
            arrayList = selectionLayoutBuilder2.infoList;
            if (i12 >= size2) {
                break;
            }
            MultiWidgetSelectionDelegate multiWidgetSelectionDelegate = (MultiWidgetSelectionDelegate) sort.get(i12);
            LayoutCoordinates layoutCoordinates = multiWidgetSelectionDelegate.getLayoutCoordinates();
            if (layoutCoordinates == null || (textLayoutResult = (TextLayoutResult) multiWidgetSelectionDelegate.layoutResultCallback.invoke()) == null) {
                i = size2;
                i2 = i12;
                selectionRegistrarImpl2 = selectionRegistrarImpl3;
                arrayList2 = sort;
                selectionLayoutBuilder = selectionLayoutBuilder2;
            } else {
                long mo421localPositionOfR5De75A = selectionLayoutBuilder2.containerCoordinates.mo421localPositionOfR5De75A(layoutCoordinates, 0L);
                selectionRegistrarImpl2 = selectionRegistrarImpl3;
                long m284minusMKHz9U = Offset.m284minusMKHz9U(selectionLayoutBuilder2.currentPosition, mo421localPositionOfR5De75A);
                i = size2;
                long j3 = selectionLayoutBuilder2.previousHandlePosition;
                long m284minusMKHz9U2 = TsUtil.m633isUnspecifiedk4lQ0M(j3) ? 9205357640488583168L : Offset.m284minusMKHz9U(j3, mo421localPositionOfR5De75A);
                long j4 = textLayoutResult.size;
                arrayList2 = sort;
                float f = (int) (4294967295L & j4);
                int i13 = Offset.m281getXimpl(m284minusMKHz9U) < 0.0f ? 1 : Offset.m281getXimpl(m284minusMKHz9U) > ((float) ((int) (j4 >> 32))) ? 3 : 2;
                int i14 = Offset.m282getYimpl(m284minusMKHz9U) < 0.0f ? 1 : Offset.m282getYimpl(m284minusMKHz9U) > f ? 3 : 2;
                boolean z2 = selectionLayoutBuilder2.isStartHandle;
                long j5 = multiWidgetSelectionDelegate.selectableId;
                Selection selection = selectionLayoutBuilder2.previousSelection;
                if (z2) {
                    if (selection != null) {
                        anchorInfo3 = selection.end;
                        selectionLayoutBuilder = selectionLayoutBuilder2;
                    } else {
                        selectionLayoutBuilder = selectionLayoutBuilder2;
                        anchorInfo3 = null;
                    }
                    appendSelectableInfo_Parwq6A$otherDirection = SimpleLayoutKt.appendSelectableInfo_Parwq6A$otherDirection(i13, i14, selectionLayoutBuilder, j5, anchorInfo3);
                    i2 = i12;
                    arrayList3 = arrayList;
                    i5 = i13;
                    i6 = i14;
                    i3 = appendSelectableInfo_Parwq6A$otherDirection;
                    i4 = i3;
                } else {
                    selectionLayoutBuilder = selectionLayoutBuilder2;
                    appendSelectableInfo_Parwq6A$otherDirection = SimpleLayoutKt.appendSelectableInfo_Parwq6A$otherDirection(i13, i14, selectionLayoutBuilder, j5, selection != null ? selection.start : null);
                    i2 = i12;
                    arrayList3 = arrayList;
                    i3 = i13;
                    i4 = i14;
                    i5 = appendSelectableInfo_Parwq6A$otherDirection;
                    i6 = i5;
                }
                int resolve2dDirection = SimpleLayoutKt.resolve2dDirection(i13, i14);
                if (resolve2dDirection == 2 || resolve2dDirection != appendSelectableInfo_Parwq6A$otherDirection) {
                    int length = textLayoutResult.layoutInput.text.text.length();
                    DriveNameOrder driveNameOrder = selectionLayoutBuilder.selectableIdOrderingComparator;
                    if (z2) {
                        int m181getOffsetForPosition3MmeM6k = SimpleLayoutKt.m181getOffsetForPosition3MmeM6k(m284minusMKHz9U, textLayoutResult);
                        if (selection == null || (anchorInfo2 = selection.end) == null) {
                            length = m181getOffsetForPosition3MmeM6k;
                        } else {
                            int compare = driveNameOrder.compare(Long.valueOf(anchorInfo2.selectableId), Long.valueOf(j5));
                            if (compare < 0) {
                                length = 0;
                            } else if (compare <= 0) {
                                length = anchorInfo2.offset;
                            }
                        }
                        i8 = length;
                        i7 = m181getOffsetForPosition3MmeM6k;
                    } else {
                        int m181getOffsetForPosition3MmeM6k2 = SimpleLayoutKt.m181getOffsetForPosition3MmeM6k(m284minusMKHz9U, textLayoutResult);
                        if (selection == null || (anchorInfo = selection.start) == null) {
                            length = m181getOffsetForPosition3MmeM6k2;
                        } else {
                            int compare2 = driveNameOrder.compare(Long.valueOf(anchorInfo.selectableId), Long.valueOf(j5));
                            if (compare2 < 0) {
                                length = 0;
                            } else if (compare2 <= 0) {
                                length = anchorInfo.offset;
                            }
                        }
                        i7 = length;
                        i8 = m181getOffsetForPosition3MmeM6k2;
                    }
                    int m181getOffsetForPosition3MmeM6k3 = TsUtil.m633isUnspecifiedk4lQ0M(m284minusMKHz9U2) ? -1 : SimpleLayoutKt.m181getOffsetForPosition3MmeM6k(m284minusMKHz9U2, textLayoutResult);
                    int i15 = selectionLayoutBuilder.currentSlot + 2;
                    selectionLayoutBuilder.currentSlot = i15;
                    SelectableInfo selectableInfo = new SelectableInfo(j5, i15, i7, i8, m181getOffsetForPosition3MmeM6k3, textLayoutResult);
                    selectionLayoutBuilder.startSlot = selectionLayoutBuilder.updateSlot(selectionLayoutBuilder.startSlot, i5, i6);
                    selectionLayoutBuilder.endSlot = selectionLayoutBuilder.updateSlot(selectionLayoutBuilder.endSlot, i3, i4);
                    selectionLayoutBuilder.selectableIdToInfoListIndex.set(j5, arrayList3.size());
                    arrayList3.add(selectableInfo);
                }
                i9 = 1;
            }
            i12 = i2 + 1;
            size2 = i;
            selectionLayoutBuilder2 = selectionLayoutBuilder;
            selectionRegistrarImpl3 = selectionRegistrarImpl2;
            sort = arrayList2;
        }
        SelectionRegistrarImpl selectionRegistrarImpl4 = selectionRegistrarImpl3;
        SelectionLayoutBuilder selectionLayoutBuilder3 = selectionLayoutBuilder2;
        int i16 = selectionLayoutBuilder3.currentSlot + i9;
        int size3 = arrayList.size();
        if (size3 == 0) {
            throw new IllegalStateException("SelectionLayout must not be empty.");
        }
        if (size3 != i9) {
            int i17 = selectionLayoutBuilder3.startSlot;
            int i18 = i17 == -1 ? i16 : i17;
            int i19 = selectionLayoutBuilder3.endSlot;
            singleSelectionLayout = new MultiSelectionLayout(selectionLayoutBuilder3.selectableIdToInfoListIndex, arrayList, i18, i19 == -1 ? i16 : i19, selectionLayoutBuilder3.isStartHandle, selectionLayoutBuilder3.previousSelection);
        } else {
            SelectableInfo selectableInfo2 = (SelectableInfo) CollectionsKt.single(arrayList);
            int i20 = selectionLayoutBuilder3.startSlot;
            int i21 = i20 == -1 ? i16 : i20;
            int i22 = selectionLayoutBuilder3.endSlot;
            singleSelectionLayout = new SingleSelectionLayout(selectionLayoutBuilder3.isStartHandle, i21, i22 == -1 ? i16 : i22, selectionLayoutBuilder3.previousSelection, selectableInfo2);
        }
        if (!singleSelectionLayout.shouldRecomputeSelection(this.previousSelectionLayout)) {
            return false;
        }
        Selection adjust = selectionAdjustment$Companion$$ExternalSyntheticLambda0.adjust(singleSelectionLayout);
        if (!Intrinsics.areEqual(adjust, getSelection())) {
            if (isInTouchMode()) {
                selectionRegistrarImpl = selectionRegistrarImpl4;
                ArrayList arrayList4 = selectionRegistrarImpl._selectables;
                int size4 = arrayList4.size();
                int i23 = 0;
                while (true) {
                    if (i23 >= size4) {
                        break;
                    }
                    if (((MultiWidgetSelectionDelegate) arrayList4.get(i23)).getText().text.length() > 0) {
                        HapticFeedback hapticFeedback = this.hapticFeedBack;
                        if (hapticFeedback != null) {
                            ((PlatformHapticFeedback) hapticFeedback).m398performHapticFeedbackCdsT49E();
                        }
                    } else {
                        i23++;
                    }
                }
            } else {
                selectionRegistrarImpl = selectionRegistrarImpl4;
            }
            selectionRegistrarImpl.subselections$delegate.setValue(singleSelectionLayout.createSubSelections(adjust));
            this.onSelectionChange.invoke(adjust);
        }
        this.previousSelectionLayout = singleSelectionLayout;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01ed A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01ee  */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateSelectionToolbar() {
        TextToolbar textToolbar;
        LayoutCoordinates layoutCoordinates;
        TextToolbar textToolbar2;
        Rect rect;
        Rect rect2;
        int i;
        Rect rect3;
        ArrayList arrayList;
        TextToolbar textToolbar3;
        LayoutCoordinates layoutCoordinates2;
        int[] iArr;
        MultiWidgetSelectionDelegate multiWidgetSelectionDelegate;
        Rect rect4;
        Rect boundingBox;
        Rect copy$default;
        if (!getHasFocus() || (textToolbar = this.textToolbar) == null) {
            return;
        }
        int i2 = 1;
        if (!this.showToolbar || !isInTouchMode()) {
            AndroidTextToolbar androidTextToolbar = (AndroidTextToolbar) textToolbar;
            if (androidTextToolbar.status == 1) {
                androidTextToolbar.status = 2;
                ActionMode actionMode = androidTextToolbar.actionMode;
                if (actionMode != null) {
                    actionMode.finish();
                }
                androidTextToolbar.actionMode = null;
                return;
            }
            return;
        }
        if (getSelection() != null && (layoutCoordinates = this.containerLayoutCoordinates) != null && layoutCoordinates.isAttached()) {
            LayoutCoordinates requireContainerCoordinates$foundation_release = requireContainerCoordinates$foundation_release();
            SelectionRegistrarImpl selectionRegistrarImpl = this.selectionRegistrar;
            ArrayList sort = selectionRegistrarImpl.sort(requireContainerCoordinates$foundation_release);
            ArrayList arrayList2 = new ArrayList(sort.size());
            int size = sort.size();
            for (int i3 = 0; i3 < size; i3++) {
                MultiWidgetSelectionDelegate multiWidgetSelectionDelegate2 = (MultiWidgetSelectionDelegate) sort.get(i3);
                Selection selection = (Selection) selectionRegistrarImpl.getSubselections().get(multiWidgetSelectionDelegate2.selectableId);
                Pair pair = selection != null ? new Pair(multiWidgetSelectionDelegate2, selection) : null;
                if (pair != null) {
                    arrayList2.add(pair);
                }
            }
            int size2 = arrayList2.size();
            ArrayList arrayList3 = arrayList2;
            arrayList3 = arrayList2;
            if (size2 != 0 && size2 != 1) {
                arrayList3 = CollectionsKt__CollectionsKt.listOf(CollectionsKt.first((List) arrayList2), CollectionsKt.last(arrayList2));
            }
            if (!arrayList3.isEmpty()) {
                boolean isEmpty = arrayList3.isEmpty();
                Rect rect5 = SimpleLayoutKt.invertedInfiniteRect;
                if (isEmpty) {
                    rect = rect5;
                    rect2 = rect;
                    textToolbar2 = textToolbar;
                } else {
                    int size3 = arrayList3.size();
                    float f = Float.NEGATIVE_INFINITY;
                    int i4 = 0;
                    float f2 = Float.POSITIVE_INFINITY;
                    float f3 = Float.POSITIVE_INFINITY;
                    float f4 = Float.NEGATIVE_INFINITY;
                    ArrayList arrayList4 = arrayList3;
                    while (i4 < size3) {
                        Pair pair2 = (Pair) arrayList4.get(i4);
                        MultiWidgetSelectionDelegate multiWidgetSelectionDelegate3 = (MultiWidgetSelectionDelegate) pair2.first;
                        Selection selection2 = (Selection) pair2.second;
                        int i5 = selection2.start.offset;
                        int i6 = selection2.end.offset;
                        if (i5 == i6 || (layoutCoordinates2 = multiWidgetSelectionDelegate3.getLayoutCoordinates()) == null) {
                            i = size3;
                            rect3 = rect5;
                            arrayList = arrayList4;
                            textToolbar3 = textToolbar;
                        } else {
                            i = size3;
                            int min = Math.min(i5, i6);
                            int max = Math.max(i5, i6) - i2;
                            if (min == max) {
                                iArr = new int[i2];
                                iArr[0] = min;
                                arrayList = arrayList4;
                            } else {
                                arrayList = arrayList4;
                                iArr = new int[]{min, max};
                            }
                            int length = iArr.length;
                            textToolbar3 = textToolbar;
                            float f5 = Float.POSITIVE_INFINITY;
                            float f6 = Float.POSITIVE_INFINITY;
                            float f7 = Float.NEGATIVE_INFINITY;
                            float f8 = Float.NEGATIVE_INFINITY;
                            int i7 = 0;
                            while (i7 < length) {
                                int i8 = length;
                                int i9 = iArr[i7];
                                int[] iArr2 = iArr;
                                TextLayoutResult textLayoutResult = (TextLayoutResult) multiWidgetSelectionDelegate3.layoutResultCallback.invoke();
                                Rect rect6 = Rect.Zero;
                                if (textLayoutResult == null) {
                                    rect4 = rect5;
                                    multiWidgetSelectionDelegate = multiWidgetSelectionDelegate3;
                                } else {
                                    multiWidgetSelectionDelegate = multiWidgetSelectionDelegate3;
                                    int length2 = textLayoutResult.layoutInput.text.text.length();
                                    rect4 = rect5;
                                    if (length2 >= 1) {
                                        boundingBox = textLayoutResult.getBoundingBox(Collections.coerceIn(i9, 0, length2 - 1));
                                        f5 = Math.min(f5, boundingBox.left);
                                        f6 = Math.min(f6, boundingBox.top);
                                        f7 = Math.max(f7, boundingBox.right);
                                        f8 = Math.max(f8, boundingBox.bottom);
                                        i7++;
                                        length = i8;
                                        iArr = iArr2;
                                        multiWidgetSelectionDelegate3 = multiWidgetSelectionDelegate;
                                        rect5 = rect4;
                                    }
                                }
                                boundingBox = rect6;
                                f5 = Math.min(f5, boundingBox.left);
                                f6 = Math.min(f6, boundingBox.top);
                                f7 = Math.max(f7, boundingBox.right);
                                f8 = Math.max(f8, boundingBox.bottom);
                                i7++;
                                length = i8;
                                iArr = iArr2;
                                multiWidgetSelectionDelegate3 = multiWidgetSelectionDelegate;
                                rect5 = rect4;
                            }
                            rect3 = rect5;
                            long Offset = TsUtil.Offset(f5, f6);
                            long Offset2 = TsUtil.Offset(f7, f8);
                            long mo421localPositionOfR5De75A = layoutCoordinates.mo421localPositionOfR5De75A(layoutCoordinates2, Offset);
                            long mo421localPositionOfR5De75A2 = layoutCoordinates.mo421localPositionOfR5De75A(layoutCoordinates2, Offset2);
                            f2 = Math.min(f2, Offset.m281getXimpl(mo421localPositionOfR5De75A));
                            f3 = Math.min(f3, Offset.m282getYimpl(mo421localPositionOfR5De75A));
                            f4 = Math.max(f4, Offset.m281getXimpl(mo421localPositionOfR5De75A2));
                            f = Math.max(f, Offset.m282getYimpl(mo421localPositionOfR5De75A2));
                        }
                        i4++;
                        size3 = i;
                        arrayList4 = arrayList;
                        textToolbar = textToolbar3;
                        rect5 = rect3;
                        i2 = 1;
                    }
                    textToolbar2 = textToolbar;
                    rect = new Rect(f2, f3, f4, f);
                    rect2 = rect5;
                }
                if (!rect.equals(rect2)) {
                    Rect intersect = SimpleLayoutKt.visibleBounds(layoutCoordinates).intersect(rect);
                    if (intersect.getWidth() >= 0.0f && intersect.getHeight() >= 0.0f) {
                        Rect m290translatek4lQ0M = intersect.m290translatek4lQ0M(layoutCoordinates.mo422localToRootMKHz9U(0L));
                        copy$default = Rect.copy$default(m290translatek4lQ0M, 0.0f, 0.0f, 0.0f, (SelectionHandlesKt.HandleHeight * 4) + m290translatek4lQ0M.bottom, 7);
                        if (copy$default == null) {
                            return;
                        }
                        ((AndroidTextToolbar) textToolbar2).showMenu(copy$default, isNonEmptySelection$foundation_release() ? new OnBackPressedDispatcher$addCallback$1(0, this, SelectionManager.class, "toolbarCopy", "toolbarCopy()V", 0, 2) : null, null, null, isEntireContainerSelected$foundation_release() ? null : new OnBackPressedDispatcher$addCallback$1(0, this, SelectionManager.class, "selectAll", "selectAll$foundation_release()V", 0, 3));
                        return;
                    }
                }
                copy$default = null;
                if (copy$default == null) {
                }
            }
        }
        textToolbar2 = textToolbar;
        copy$default = null;
        if (copy$default == null) {
        }
    }
}
