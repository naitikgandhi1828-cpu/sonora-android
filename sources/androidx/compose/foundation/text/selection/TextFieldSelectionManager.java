package androidx.compose.foundation.text.selection;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import android.view.ActionMode;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.UndoManager;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.material3.FabPlacement;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.AndroidClipboardManager;
import androidx.compose.ui.platform.AndroidTextToolbar;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import androidx.media3.extractor.ts.TsUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class TextFieldSelectionManager {
    public ClipboardManager clipboardManager;
    public final ParcelableSnapshotMutableState currentDragPosition$delegate;
    public Integer dragBeginOffsetInText;
    public long dragBeginPosition;
    public long dragTotalDistance;
    public final ParcelableSnapshotMutableState draggingHandle$delegate;
    public final ParcelableSnapshotMutableState editable$delegate;
    public final ParcelableSnapshotMutableState enabled$delegate;
    public FocusRequester focusRequester;
    public HapticFeedback hapticFeedBack;
    public final DrawResult mouseSelectionObserver;
    public TextFieldValue oldValue;
    public int previousRawDragOffset;
    public SingleSelectionLayout previousSelectionLayout;
    public LegacyTextFieldState state;
    public TextToolbar textToolbar;
    public final TextFieldSelectionManager$cursorDragObserver$1 touchSelectionObserver;
    public final UndoManager undoManager;
    public final ParcelableSnapshotMutableState value$delegate;
    public FabPlacement offsetMapping = BasicTextKt.ValidatingEmptyOffsetMappingIdentity;
    public Lambda onValueChange = SelectionRegistrarImpl$Companion$Saver$2.INSTANCE$3;

    public TextFieldSelectionManager(UndoManager undoManager) {
        this.undoManager = undoManager;
        TextFieldValue textFieldValue = new TextFieldValue(7, 0L, (String) null);
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.value$delegate = AnchoredGroupPath.mutableStateOf(textFieldValue, neverEqualPolicy);
        Boolean bool = Boolean.TRUE;
        this.editable$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.enabled$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.dragBeginPosition = 0L;
        this.dragTotalDistance = 0L;
        this.draggingHandle$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.currentDragPosition$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.previousRawDragOffset = -1;
        this.oldValue = new TextFieldValue(7, 0L, (String) null);
        this.touchSelectionObserver = new TextFieldSelectionManager$cursorDragObserver$1(this, 1);
        this.mouseSelectionObserver = new DrawResult(this);
    }

    /* JADX WARN: Type inference failed for: r4v9, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* renamed from: access$updateSelection-8UEBfa8, reason: not valid java name */
    public static final long m182access$updateSelection8UEBfa8(TextFieldSelectionManager textFieldSelectionManager, TextFieldValue textFieldValue, long j, boolean z, boolean z2, SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0, boolean z3) {
        TextLayoutResultProxy layoutResult;
        int i;
        long j2;
        Selection selection;
        boolean z4;
        boolean z5;
        HapticFeedback hapticFeedback;
        int i2;
        LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
        if (legacyTextFieldState == null || (layoutResult = legacyTextFieldState.getLayoutResult()) == null) {
            return TextRange.Zero;
        }
        FabPlacement fabPlacement = textFieldSelectionManager.offsetMapping;
        long j3 = textFieldValue.selection;
        int i3 = TextRange.$r8$clinit;
        int i4 = (int) (j3 >> 32);
        fabPlacement.originalToTransformed(i4);
        FabPlacement fabPlacement2 = textFieldSelectionManager.offsetMapping;
        long j4 = textFieldValue.selection;
        int i5 = (int) (j4 & 4294967295L);
        fabPlacement2.originalToTransformed(i5);
        long TextRange = TextRangeKt.TextRange(i4, i5);
        int m143getOffsetForPosition3MmeM6k = layoutResult.m143getOffsetForPosition3MmeM6k(j, false);
        int i6 = (z2 || z) ? m143getOffsetForPosition3MmeM6k : (int) (TextRange >> 32);
        int i7 = (!z2 || z) ? m143getOffsetForPosition3MmeM6k : (int) (TextRange & 4294967295L);
        SingleSelectionLayout singleSelectionLayout = textFieldSelectionManager.previousSelectionLayout;
        int i8 = (z || singleSelectionLayout == null || (i2 = textFieldSelectionManager.previousRawDragOffset) == -1) ? -1 : i2;
        TextLayoutResult textLayoutResult = layoutResult.value;
        if (z) {
            selection = null;
            j2 = j4;
            i = m143getOffsetForPosition3MmeM6k;
        } else {
            i = m143getOffsetForPosition3MmeM6k;
            int i9 = (int) (TextRange >> 32);
            j2 = j4;
            Selection.AnchorInfo anchorInfo = new Selection.AnchorInfo(SimpleLayoutKt.getTextDirectionForOffset(textLayoutResult, i9), i9, 1L);
            int i10 = (int) (TextRange & 4294967295L);
            selection = new Selection(anchorInfo, new Selection.AnchorInfo(SimpleLayoutKt.getTextDirectionForOffset(textLayoutResult, i10), i10, 1L), TextRange.m525getReversedimpl(TextRange));
        }
        SingleSelectionLayout singleSelectionLayout2 = new SingleSelectionLayout(z2, 1, 1, selection, new SelectableInfo(1L, 1, i6, i7, i8, textLayoutResult));
        if (!singleSelectionLayout2.shouldRecomputeSelection(singleSelectionLayout)) {
            return j2;
        }
        textFieldSelectionManager.previousSelectionLayout = singleSelectionLayout2;
        textFieldSelectionManager.previousRawDragOffset = i;
        Selection adjust = selectionAdjustment$Companion$$ExternalSyntheticLambda0.adjust(singleSelectionLayout2);
        FabPlacement fabPlacement3 = textFieldSelectionManager.offsetMapping;
        int i11 = adjust.start.offset;
        fabPlacement3.transformedToOriginal(i11);
        FabPlacement fabPlacement4 = textFieldSelectionManager.offsetMapping;
        int i12 = adjust.end.offset;
        fabPlacement4.transformedToOriginal(i12);
        long TextRange2 = TextRangeKt.TextRange(i11, i12);
        long j5 = j2;
        if (TextRange.m520equalsimpl0(TextRange2, j5)) {
            return j5;
        }
        boolean z6 = TextRange.m525getReversedimpl(TextRange2) != TextRange.m525getReversedimpl(j5) && TextRange.m520equalsimpl0(TextRangeKt.TextRange((int) (TextRange2 & 4294967295L), (int) (TextRange2 >> 32)), j5);
        boolean z7 = TextRange.m521getCollapsedimpl(TextRange2) && TextRange.m521getCollapsedimpl(j5);
        AnnotatedString annotatedString = textFieldValue.annotatedString;
        if (z3 && annotatedString.text.length() > 0 && !z6 && !z7 && (hapticFeedback = textFieldSelectionManager.hapticFeedBack) != null) {
            ((PlatformHapticFeedback) hapticFeedback).m398performHapticFeedbackCdsT49E();
        }
        textFieldSelectionManager.onValueChange.invoke(m183createTextFieldValueFDrldGo(annotatedString, TextRange2));
        if (!z3) {
            textFieldSelectionManager.updateFloatingToolbar(!TextRange.m521getCollapsedimpl(TextRange2));
        }
        LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
        if (legacyTextFieldState2 != null) {
            legacyTextFieldState2.isInTouchMode$delegate.setValue(Boolean.valueOf(z3));
        }
        LegacyTextFieldState legacyTextFieldState3 = textFieldSelectionManager.state;
        if (legacyTextFieldState3 != null) {
            legacyTextFieldState3.showSelectionHandleStart$delegate.setValue(Boolean.valueOf(!TextRange.m521getCollapsedimpl(TextRange2) && SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true)));
        }
        LegacyTextFieldState legacyTextFieldState4 = textFieldSelectionManager.state;
        if (legacyTextFieldState4 == null) {
            z4 = false;
        } else {
            if (TextRange.m521getCollapsedimpl(TextRange2)) {
                z4 = false;
            } else {
                z4 = false;
                if (SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, false)) {
                    z5 = true;
                    legacyTextFieldState4.showSelectionHandleEnd$delegate.setValue(Boolean.valueOf(z5));
                }
            }
            z5 = z4;
            legacyTextFieldState4.showSelectionHandleEnd$delegate.setValue(Boolean.valueOf(z5));
        }
        LegacyTextFieldState legacyTextFieldState5 = textFieldSelectionManager.state;
        if (legacyTextFieldState5 != null) {
            legacyTextFieldState5.showCursorHandle$delegate.setValue(Boolean.valueOf((TextRange.m521getCollapsedimpl(TextRange2) && SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true)) ? true : z4));
        }
        return TextRange2;
    }

    /* renamed from: createTextFieldValue-FDrldGo, reason: not valid java name */
    public static TextFieldValue m183createTextFieldValueFDrldGo(AnnotatedString annotatedString, long j) {
        return new TextFieldValue(annotatedString, j, (TextRange) null);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void copy$foundation_release(boolean z) {
        if (TextRange.m521getCollapsedimpl(getValue$foundation_release().selection)) {
            return;
        }
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            ((AndroidClipboardManager) clipboardManager).setText(DensityKt.getSelectedText(getValue$foundation_release()));
        }
        if (z) {
            int m523getMaximpl = TextRange.m523getMaximpl(getValue$foundation_release().selection);
            this.onValueChange.invoke(m183createTextFieldValueFDrldGo(getValue$foundation_release().annotatedString, TextRangeKt.TextRange(m523getMaximpl, m523getMaximpl)));
            setHandleState(HandleState.None);
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void cut$foundation_release() {
        if (TextRange.m521getCollapsedimpl(getValue$foundation_release().selection)) {
            return;
        }
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            ((AndroidClipboardManager) clipboardManager).setText(DensityKt.getSelectedText(getValue$foundation_release()));
        }
        AnnotatedString textBeforeSelection = DensityKt.getTextBeforeSelection(getValue$foundation_release(), getValue$foundation_release().annotatedString.text.length());
        AnnotatedString textAfterSelection = DensityKt.getTextAfterSelection(getValue$foundation_release(), getValue$foundation_release().annotatedString.text.length());
        AnnotatedString.Builder builder = new AnnotatedString.Builder(textBeforeSelection);
        builder.append(textAfterSelection);
        AnnotatedString annotatedString = builder.toAnnotatedString();
        int m524getMinimpl = TextRange.m524getMinimpl(getValue$foundation_release().selection);
        this.onValueChange.invoke(m183createTextFieldValueFDrldGo(annotatedString, TextRangeKt.TextRange(m524getMinimpl, m524getMinimpl)));
        setHandleState(HandleState.None);
        this.undoManager.forceNextSnapshot = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* renamed from: deselect-_kEHs6E$foundation_release, reason: not valid java name */
    public final void m184deselect_kEHs6E$foundation_release(Offset offset) {
        int m523getMaximpl;
        if (!TextRange.m521getCollapsedimpl(getValue$foundation_release().selection)) {
            LegacyTextFieldState legacyTextFieldState = this.state;
            TextLayoutResultProxy layoutResult = legacyTextFieldState != null ? legacyTextFieldState.getLayoutResult() : null;
            if (offset == null || layoutResult == null) {
                m523getMaximpl = TextRange.m523getMaximpl(getValue$foundation_release().selection);
            } else {
                FabPlacement fabPlacement = this.offsetMapping;
                m523getMaximpl = layoutResult.m143getOffsetForPosition3MmeM6k(offset.packedValue, true);
                fabPlacement.transformedToOriginal(m523getMaximpl);
            }
            this.onValueChange.invoke(TextFieldValue.m547copy3r_uNRQ$default(getValue$foundation_release(), null, TextRangeKt.TextRange(m523getMaximpl, m523getMaximpl), 5));
        }
        setHandleState((offset == null || getValue$foundation_release().annotatedString.text.length() <= 0) ? HandleState.None : HandleState.Cursor);
        updateFloatingToolbar(false);
    }

    public final void enterSelectionMode$foundation_release(boolean z) {
        FocusRequester focusRequester;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null && !legacyTextFieldState.getHasFocus() && (focusRequester = this.focusRequester) != null) {
            focusRequester.focus$ui_release();
        }
        this.oldValue = getValue$foundation_release();
        updateFloatingToolbar(z);
        setHandleState(HandleState.Selection);
    }

    /* renamed from: getCurrentDragPosition-_m7T9-E, reason: not valid java name */
    public final Offset m185getCurrentDragPosition_m7T9E() {
        return (Offset) this.currentDragPosition$delegate.getValue();
    }

    public final boolean getEnabled() {
        return ((Boolean) this.enabled$delegate.getValue()).booleanValue();
    }

    /* renamed from: getHandlePosition-tuRUvjQ$foundation_release, reason: not valid java name */
    public final long m186getHandlePositiontuRUvjQ$foundation_release(boolean z) {
        TextLayoutResultProxy layoutResult;
        long j;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState == null || (layoutResult = legacyTextFieldState.getLayoutResult()) == null) {
            return 9205357640488583168L;
        }
        TextLayoutResult textLayoutResult = layoutResult.value;
        LegacyTextFieldState legacyTextFieldState2 = this.state;
        AnnotatedString annotatedString = legacyTextFieldState2 != null ? legacyTextFieldState2.textDelegate.text : null;
        if (annotatedString == null) {
            return 9205357640488583168L;
        }
        if (!Intrinsics.areEqual(annotatedString.text, textLayoutResult.layoutInput.text.text)) {
            return 9205357640488583168L;
        }
        TextFieldValue value$foundation_release = getValue$foundation_release();
        if (z) {
            long j2 = value$foundation_release.selection;
            int i = TextRange.$r8$clinit;
            j = j2 >> 32;
        } else {
            long j3 = value$foundation_release.selection;
            int i2 = TextRange.$r8$clinit;
            j = j3 & 4294967295L;
        }
        int i3 = (int) j;
        this.offsetMapping.originalToTransformed(i3);
        return SimpleLayoutKt.getSelectionHandleCoordinates(textLayoutResult, i3, z, TextRange.m525getReversedimpl(getValue$foundation_release().selection));
    }

    public final TextFieldValue getValue$foundation_release() {
        return (TextFieldValue) this.value$delegate.getValue();
    }

    public final void hideSelectionToolbar$foundation_release() {
        TextToolbar textToolbar = this.textToolbar;
        if ((textToolbar != null ? ((AndroidTextToolbar) textToolbar).status : 0) != 1 || textToolbar == null) {
            return;
        }
        AndroidTextToolbar androidTextToolbar = (AndroidTextToolbar) textToolbar;
        androidTextToolbar.status = 2;
        ActionMode actionMode = androidTextToolbar.actionMode;
        if (actionMode != null) {
            actionMode.finish();
        }
        androidTextToolbar.actionMode = null;
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void paste$foundation_release() {
        int i;
        Spanned spanned;
        byte b = 2;
        byte b2 = 1;
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            ClipData primaryClip = ((AndroidClipboardManager) clipboardManager).clipboardManager.getPrimaryClip();
            AnnotatedString annotatedString = null;
            if (primaryClip == null || primaryClip.getItemCount() <= 0) {
                annotatedString = null;
            } else {
                int i2 = 0;
                ClipData.Item itemAt = primaryClip.getItemAt(0);
                CharSequence text = itemAt != null ? itemAt.getText() : null;
                if (text != null) {
                    if (text instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text;
                        Annotation[] annotationArr = (Annotation[]) spanned2.getSpans(0, text.length(), Annotation.class);
                        ArrayList arrayList = new ArrayList();
                        Intrinsics.checkNotNullParameter(annotationArr, "<this>");
                        int length = annotationArr.length - 1;
                        if (length >= 0) {
                            int i3 = 0;
                            while (true) {
                                Annotation annotation = annotationArr[i3];
                                if (Intrinsics.areEqual(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                                    int spanStart = spanned2.getSpanStart(annotation);
                                    int spanEnd = spanned2.getSpanEnd(annotation);
                                    String value = annotation.getValue();
                                    Parcel obtain = Parcel.obtain();
                                    byte[] decode = Base64.decode(value, i2);
                                    obtain.unmarshall(decode, i2, decode.length);
                                    obtain.setDataPosition(i2);
                                    long j = Color.Unspecified;
                                    long j2 = j;
                                    long j3 = TextUnit.Unspecified;
                                    long j4 = j3;
                                    FontWeight fontWeight = null;
                                    FontStyle fontStyle = null;
                                    FontSynthesis fontSynthesis = null;
                                    String str = null;
                                    BaselineShift baselineShift = null;
                                    TextGeometricTransform textGeometricTransform = null;
                                    TextDecoration textDecoration = null;
                                    Shadow shadow = null;
                                    while (obtain.dataAvail() > b2) {
                                        byte readByte = obtain.readByte();
                                        if (readByte != b2) {
                                            spanned = spanned2;
                                            if (readByte != b) {
                                                int i4 = 3;
                                                if (readByte != 3) {
                                                    if (readByte == 4) {
                                                        b2 = 1;
                                                        if (obtain.dataAvail() >= 1) {
                                                            byte readByte2 = obtain.readByte();
                                                            fontStyle = new FontStyle((readByte2 != 0 && readByte2 == 1) ? 1 : 0);
                                                            spanned2 = spanned;
                                                            b = 2;
                                                            i2 = 0;
                                                        }
                                                    } else if (readByte != 5) {
                                                        if (readByte == 6) {
                                                            str = obtain.readString();
                                                        } else if (readByte == 7) {
                                                            if (obtain.dataAvail() >= 5) {
                                                                byte readByte3 = obtain.readByte();
                                                                long j5 = readByte3 == 1 ? 4294967296L : readByte3 == 2 ? 8589934592L : 0L;
                                                                j4 = TextUnitType.m594equalsimpl0(j5, 0L) ? TextUnit.Unspecified : TextUnitKt.pack(obtain.readFloat(), j5);
                                                            }
                                                        } else if (readByte == 8) {
                                                            if (obtain.dataAvail() >= 4) {
                                                                baselineShift = new BaselineShift(obtain.readFloat());
                                                            }
                                                        } else if (readByte == 9) {
                                                            if (obtain.dataAvail() >= 8) {
                                                                textGeometricTransform = new TextGeometricTransform(obtain.readFloat(), obtain.readFloat());
                                                            }
                                                        } else if (readByte != 10) {
                                                            if (readByte != 11) {
                                                                i = 0;
                                                                if (readByte == 12) {
                                                                    if (obtain.dataAvail() < 20) {
                                                                        break;
                                                                    }
                                                                    long readLong = obtain.readLong();
                                                                    int i5 = Color.$r8$clinit;
                                                                    shadow = new Shadow(obtain.readFloat(), readLong, TsUtil.Offset(obtain.readFloat(), obtain.readFloat()));
                                                                }
                                                            } else if (obtain.dataAvail() >= 4) {
                                                                int readInt = obtain.readInt();
                                                                boolean z = (readInt & 2) != 0;
                                                                boolean z2 = (readInt & 1) != 0;
                                                                TextDecoration textDecoration2 = TextDecoration.LineThrough;
                                                                TextDecoration textDecoration3 = TextDecoration.Underline;
                                                                if (z && z2) {
                                                                    List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new TextDecoration[]{textDecoration2, textDecoration3});
                                                                    i = 0;
                                                                    Integer num = 0;
                                                                    int size = listOf.size();
                                                                    for (int i6 = 0; i6 < size; i6++) {
                                                                        num = Integer.valueOf(((TextDecoration) listOf.get(i6)).mask | num.intValue());
                                                                    }
                                                                    textDecoration = new TextDecoration(num.intValue());
                                                                } else {
                                                                    i = 0;
                                                                    textDecoration = z ? textDecoration2 : z2 ? textDecoration3 : TextDecoration.None;
                                                                }
                                                            }
                                                            i2 = i;
                                                            spanned2 = spanned;
                                                            b = 2;
                                                            b2 = 1;
                                                        } else if (obtain.dataAvail() >= 8) {
                                                            j2 = obtain.readLong();
                                                            int i7 = Color.$r8$clinit;
                                                        }
                                                        spanned2 = spanned;
                                                        b = 2;
                                                        b2 = 1;
                                                        i2 = 0;
                                                    } else if (obtain.dataAvail() >= 1) {
                                                        byte readByte4 = obtain.readByte();
                                                        if (readByte4 != 0) {
                                                            if (readByte4 == 1) {
                                                                i4 = 1;
                                                            } else if (readByte4 != 3) {
                                                                if (readByte4 == 2) {
                                                                    i4 = 2;
                                                                }
                                                            }
                                                            fontSynthesis = new FontSynthesis(i4);
                                                            spanned2 = spanned;
                                                            b = 2;
                                                            b2 = 1;
                                                            i2 = 0;
                                                        }
                                                        i4 = 0;
                                                        fontSynthesis = new FontSynthesis(i4);
                                                        spanned2 = spanned;
                                                        b = 2;
                                                        b2 = 1;
                                                        i2 = 0;
                                                    }
                                                    i = 0;
                                                    break;
                                                }
                                                if (obtain.dataAvail() < 4) {
                                                    i = 0;
                                                    break;
                                                }
                                                fontWeight = new FontWeight(obtain.readInt());
                                                spanned2 = spanned;
                                                b = 2;
                                                b2 = 1;
                                                i2 = 0;
                                            } else {
                                                if (obtain.dataAvail() < 5) {
                                                    i = 0;
                                                    break;
                                                }
                                                byte readByte5 = obtain.readByte();
                                                long j6 = readByte5 == b2 ? 4294967296L : readByte5 == b ? 8589934592L : 0L;
                                                j3 = TextUnitType.m594equalsimpl0(j6, 0L) ? TextUnit.Unspecified : TextUnitKt.pack(obtain.readFloat(), j6);
                                                spanned2 = spanned;
                                                b = 2;
                                                b2 = 1;
                                                i2 = 0;
                                            }
                                        } else {
                                            if (obtain.dataAvail() < 8) {
                                                break;
                                            }
                                            j = obtain.readLong();
                                            int i8 = Color.$r8$clinit;
                                        }
                                    }
                                    i = i2;
                                    spanned = spanned2;
                                    arrayList.add(new AnnotatedString.Range(spanStart, spanEnd, new SpanStyle(j, j3, fontWeight, fontStyle, fontSynthesis, (FontFamily) null, str, j4, baselineShift, textGeometricTransform, (LocaleList) null, j2, textDecoration, shadow, 49152)));
                                } else {
                                    i = i2;
                                    spanned = spanned2;
                                }
                                if (i3 == length) {
                                    break;
                                }
                                i3++;
                                b2 = 1;
                                i2 = i;
                                spanned2 = spanned;
                                b = 2;
                            }
                        }
                        annotatedString = new AnnotatedString(text.toString(), arrayList, 4);
                    } else {
                        annotatedString = new AnnotatedString(text.toString(), null, 6);
                    }
                }
            }
            if (annotatedString == null) {
                return;
            }
            AnnotatedString.Builder builder = new AnnotatedString.Builder(DensityKt.getTextBeforeSelection(getValue$foundation_release(), getValue$foundation_release().annotatedString.text.length()));
            builder.append(annotatedString);
            AnnotatedString annotatedString2 = builder.toAnnotatedString();
            AnnotatedString textAfterSelection = DensityKt.getTextAfterSelection(getValue$foundation_release(), getValue$foundation_release().annotatedString.text.length());
            AnnotatedString.Builder builder2 = new AnnotatedString.Builder(annotatedString2);
            builder2.append(textAfterSelection);
            AnnotatedString annotatedString3 = builder2.toAnnotatedString();
            int length2 = annotatedString.text.length() + TextRange.m524getMinimpl(getValue$foundation_release().selection);
            this.onValueChange.invoke(m183createTextFieldValueFDrldGo(annotatedString3, TextRangeKt.TextRange(length2, length2)));
            setHandleState(HandleState.None);
            this.undoManager.forceNextSnapshot = true;
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void selectAll$foundation_release() {
        TextFieldValue m183createTextFieldValueFDrldGo = m183createTextFieldValueFDrldGo(getValue$foundation_release().annotatedString, TextRangeKt.TextRange(0, getValue$foundation_release().annotatedString.text.length()));
        this.onValueChange.invoke(m183createTextFieldValueFDrldGo);
        this.oldValue = TextFieldValue.m547copy3r_uNRQ$default(this.oldValue, null, m183createTextFieldValueFDrldGo.selection, 5);
        enterSelectionMode$foundation_release(true);
    }

    public final void setHandleState(HandleState handleState) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            if (legacyTextFieldState.getHandleState() == handleState) {
                legacyTextFieldState = null;
            }
            if (legacyTextFieldState != null) {
                legacyTextFieldState.handleState$delegate.setValue(handleState);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void showSelectionToolbar$foundation_release() {
        CoreTextFieldKt$CoreTextField$semanticsModifier$1$1.AnonymousClass7 anonymousClass7;
        TextToolbar textToolbar;
        CoreTextFieldKt$CoreTextField$semanticsModifier$1$1.AnonymousClass7 anonymousClass72;
        Rect rect;
        float f;
        LayoutCoordinates layoutCoordinates;
        LayoutCoordinates layoutCoordinates2;
        float f2;
        LayoutCoordinates layoutCoordinates3;
        LayoutCoordinates layoutCoordinates4;
        ClipboardManager clipboardManager;
        if (!getEnabled()) {
            return;
        }
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null && !((Boolean) legacyTextFieldState.isInTouchMode$delegate.getValue()).booleanValue()) {
            return;
        }
        CoreTextFieldKt$CoreTextField$semanticsModifier$1$1.AnonymousClass7 anonymousClass73 = !TextRange.m521getCollapsedimpl(getValue$foundation_release().selection) ? new CoreTextFieldKt$CoreTextField$semanticsModifier$1$1.AnonymousClass7(this, 4) : null;
        boolean m521getCollapsedimpl = TextRange.m521getCollapsedimpl(getValue$foundation_release().selection);
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.editable$delegate;
        CoreTextFieldKt$CoreTextField$semanticsModifier$1$1.AnonymousClass7 anonymousClass74 = (m521getCollapsedimpl || !((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) ? null : new CoreTextFieldKt$CoreTextField$semanticsModifier$1$1.AnonymousClass7(this, 5);
        if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue() && (clipboardManager = this.clipboardManager) != null) {
            ClipDescription primaryClipDescription = ((AndroidClipboardManager) clipboardManager).clipboardManager.getPrimaryClipDescription();
            if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                anonymousClass7 = new CoreTextFieldKt$CoreTextField$semanticsModifier$1$1.AnonymousClass7(this, 6);
                CoreTextFieldKt$CoreTextField$semanticsModifier$1$1.AnonymousClass7 anonymousClass75 = TextRange.m522getLengthimpl(getValue$foundation_release().selection) == getValue$foundation_release().annotatedString.text.length() ? new CoreTextFieldKt$CoreTextField$semanticsModifier$1$1.AnonymousClass7(this, 7) : null;
                textToolbar = this.textToolbar;
                if (textToolbar == null) {
                    LegacyTextFieldState legacyTextFieldState2 = this.state;
                    if (legacyTextFieldState2 != null) {
                        LegacyTextFieldState legacyTextFieldState3 = legacyTextFieldState2.isLayoutResultStale ? null : legacyTextFieldState2;
                        if (legacyTextFieldState3 != null) {
                            FabPlacement fabPlacement = this.offsetMapping;
                            int i = (int) (getValue$foundation_release().selection >> 32);
                            fabPlacement.originalToTransformed(i);
                            FabPlacement fabPlacement2 = this.offsetMapping;
                            int i2 = (int) (getValue$foundation_release().selection & 4294967295L);
                            fabPlacement2.originalToTransformed(i2);
                            LegacyTextFieldState legacyTextFieldState4 = this.state;
                            long j = 0;
                            long mo422localToRootMKHz9U = (legacyTextFieldState4 == null || (layoutCoordinates4 = legacyTextFieldState4.getLayoutCoordinates()) == null) ? 0L : layoutCoordinates4.mo422localToRootMKHz9U(m186getHandlePositiontuRUvjQ$foundation_release(true));
                            LegacyTextFieldState legacyTextFieldState5 = this.state;
                            if (legacyTextFieldState5 != null && (layoutCoordinates3 = legacyTextFieldState5.getLayoutCoordinates()) != null) {
                                j = layoutCoordinates3.mo422localToRootMKHz9U(m186getHandlePositiontuRUvjQ$foundation_release(false));
                            }
                            LegacyTextFieldState legacyTextFieldState6 = this.state;
                            float f3 = 0.0f;
                            if (legacyTextFieldState6 == null || (layoutCoordinates2 = legacyTextFieldState6.getLayoutCoordinates()) == null) {
                                anonymousClass72 = anonymousClass75;
                                f = 0.0f;
                            } else {
                                TextLayoutResultProxy layoutResult = legacyTextFieldState3.getLayoutResult();
                                if (layoutResult != null) {
                                    f2 = layoutResult.value.getCursorRect(i).top;
                                    anonymousClass72 = anonymousClass75;
                                } else {
                                    anonymousClass72 = anonymousClass75;
                                    f2 = 0.0f;
                                }
                                f = Offset.m282getYimpl(layoutCoordinates2.mo422localToRootMKHz9U(TsUtil.Offset(0.0f, f2)));
                            }
                            LegacyTextFieldState legacyTextFieldState7 = this.state;
                            if (legacyTextFieldState7 != null && (layoutCoordinates = legacyTextFieldState7.getLayoutCoordinates()) != null) {
                                TextLayoutResultProxy layoutResult2 = legacyTextFieldState3.getLayoutResult();
                                f3 = Offset.m282getYimpl(layoutCoordinates.mo422localToRootMKHz9U(TsUtil.Offset(0.0f, layoutResult2 != null ? layoutResult2.value.getCursorRect(i2).top : 0.0f)));
                            }
                            rect = new Rect(Math.min(Offset.m281getXimpl(mo422localToRootMKHz9U), Offset.m281getXimpl(j)), Math.min(f, f3), Math.max(Offset.m281getXimpl(mo422localToRootMKHz9U), Offset.m281getXimpl(j)), (legacyTextFieldState3.textDelegate.density.getDensity() * 25) + Math.max(Offset.m282getYimpl(mo422localToRootMKHz9U), Offset.m282getYimpl(j)));
                            ((AndroidTextToolbar) textToolbar).showMenu(rect, anonymousClass73, anonymousClass7, anonymousClass74, anonymousClass72);
                            return;
                        }
                    }
                    anonymousClass72 = anonymousClass75;
                    rect = Rect.Zero;
                    ((AndroidTextToolbar) textToolbar).showMenu(rect, anonymousClass73, anonymousClass7, anonymousClass74, anonymousClass72);
                    return;
                }
                return;
            }
        }
        anonymousClass7 = null;
        if (TextRange.m522getLengthimpl(getValue$foundation_release().selection) == getValue$foundation_release().annotatedString.text.length()) {
        }
        textToolbar = this.textToolbar;
        if (textToolbar == null) {
        }
    }

    public final void updateFloatingToolbar(boolean z) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.showFloatingToolbar$delegate.setValue(Boolean.valueOf(z));
        }
        if (z) {
            showSelectionToolbar$foundation_release();
        } else {
            hideSelectionToolbar$foundation_release();
        }
    }
}
