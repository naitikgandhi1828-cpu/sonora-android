package com.sonora.player.ui.dsp;

import android.view.FocusFinder;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.text.DeadKeyCombiner;
import androidx.compose.foundation.text.TextFieldKeyInput;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.UndoManager;
import androidx.compose.foundation.text.selection.TextFieldPreparedSelection;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.runtime.RecomposeScopeImpl$end$1$2;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.TextFieldValue;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final /* synthetic */ class DSPHomeViewKt$GainCard$1$2$1 extends FunctionReferenceImpl implements Function1 {
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DSPHomeViewKt$GainCard$1$2$1(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.$r8$classId = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0337  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        CommitTextCommand commitTextCommand;
        int mo135mapZmokQxo;
        Integer valueOf;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                double doubleValue = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return DspFormat.signedDB(doubleValue);
            case 1:
                KeyEvent keyEvent = ((androidx.compose.ui.input.key.KeyEvent) obj).nativeKeyEvent;
                TextFieldKeyInput textFieldKeyInput = (TextFieldKeyInput) this.receiver;
                textFieldKeyInput.getClass();
                boolean z = true;
                if (keyEvent.getAction() == 0 && !Character.isISOControl(keyEvent.getUnicodeChar())) {
                    DeadKeyCombiner deadKeyCombiner = textFieldKeyInput.keyCombiner;
                    deadKeyCombiner.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        deadKeyCombiner.deadKeyCode = Integer.valueOf(unicodeChar & Integer.MAX_VALUE);
                        valueOf = null;
                    } else {
                        Integer num = deadKeyCombiner.deadKeyCode;
                        if (num != null) {
                            deadKeyCombiner.deadKeyCode = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
                            valueOf = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                valueOf = null;
                            }
                            if (valueOf == null) {
                                valueOf = Integer.valueOf(unicodeChar);
                            }
                        } else {
                            valueOf = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (valueOf != null) {
                        commitTextCommand = new CommitTextCommand(new StringBuilder().appendCodePoint(valueOf.intValue()).toString(), 1);
                        TextPreparedSelectionState textPreparedSelectionState = textFieldKeyInput.preparedSelectionState;
                        boolean z2 = textFieldKeyInput.editable;
                        boolean z3 = false;
                        if (commitTextCommand == null) {
                            if (z2) {
                                textFieldKeyInput.apply(Dimension.listOf(commitTextCommand));
                                textPreparedSelectionState.cachedX = null;
                            } else {
                                z = false;
                            }
                            z3 = z;
                        } else if (KeyEventType.m400equalsimpl0(KeyEventType.m402getTypeZmokQxo(keyEvent), 2) && (mo135mapZmokQxo = textFieldKeyInput.keyMapping.mo135mapZmokQxo(keyEvent)) != 0) {
                            boolean z4 = true;
                            switch (mo135mapZmokQxo) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case OffsetKt.Right /* 5 */:
                                case OffsetKt.End /* 6 */:
                                case 7:
                                case 8:
                                case OffsetKt.Start /* 9 */:
                                case OffsetKt.Left /* 10 */:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case OffsetKt.Horizontal /* 15 */:
                                case 16:
                                case 17:
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                case 33:
                                case 34:
                                case 35:
                                case 36:
                                case 37:
                                case 38:
                                case 39:
                                case 40:
                                case 41:
                                case 42:
                                case 43:
                                    z4 = false;
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                case 44:
                                case 45:
                                case 46:
                                case 47:
                                case 48:
                                    if (!z4 || z2) {
                                        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                                        ref$BooleanRef.element = true;
                                        RecomposeScopeImpl$end$1$2 recomposeScopeImpl$end$1$2 = new RecomposeScopeImpl$end$1$2(mo135mapZmokQxo, textFieldKeyInput, ref$BooleanRef);
                                        TextLayoutResultProxy layoutResult = textFieldKeyInput.state.getLayoutResult();
                                        TextFieldValue textFieldValue = textFieldKeyInput.value;
                                        TextFieldPreparedSelection textFieldPreparedSelection = new TextFieldPreparedSelection(textFieldValue, textFieldKeyInput.offsetMapping, layoutResult, textPreparedSelectionState);
                                        recomposeScopeImpl$end$1$2.invoke(textFieldPreparedSelection);
                                        if (!TextRange.m520equalsimpl0(textFieldPreparedSelection.selection, textFieldValue.selection) || !Intrinsics.areEqual(textFieldPreparedSelection.annotatedString, textFieldValue.annotatedString)) {
                                            textFieldKeyInput.onValueChange.invoke(TextFieldValue.m547copy3r_uNRQ$default(textFieldValue, textFieldPreparedSelection.annotatedString, textFieldPreparedSelection.selection, 4));
                                        }
                                        UndoManager undoManager = textFieldKeyInput.undoManager;
                                        if (undoManager != null) {
                                            undoManager.forceNextSnapshot = true;
                                        }
                                        z3 = ref$BooleanRef.element;
                                        break;
                                    }
                                    break;
                                default:
                                    throw null;
                            }
                        }
                        return Boolean.valueOf(z3);
                    }
                }
                commitTextCommand = null;
                TextPreparedSelectionState textPreparedSelectionState2 = textFieldKeyInput.preparedSelectionState;
                boolean z22 = textFieldKeyInput.editable;
                boolean z32 = false;
                if (commitTextCommand == null) {
                }
                return Boolean.valueOf(z32);
            case 2:
                Function0 function0 = (Function0) obj;
                MutableVector mutableVector = ((AndroidComposeView) this.receiver).endApplyChangesListeners;
                if (!mutableVector.contains(function0)) {
                    mutableVector.add(function0);
                }
                return Unit.INSTANCE;
            case 3:
                int i = ((FocusDirection) obj).value;
                AndroidComposeView androidComposeView = (AndroidComposeView) this.receiver;
                androidComposeView.getClass();
                boolean z5 = false;
                if (!FocusDirection.m254equalsimpl0(i, 7) && !FocusDirection.m254equalsimpl0(i, 8)) {
                    Integer m272toAndroidFocusDirection3ESFkO8 = FocusTraversalKt.m272toAndroidFocusDirection3ESFkO8(i);
                    if (m272toAndroidFocusDirection3ESFkO8 == null) {
                        throw new IllegalStateException("Invalid focus direction");
                    }
                    int intValue = m272toAndroidFocusDirection3ESFkO8.intValue();
                    Rect onFetchFocusRect = androidComposeView.onFetchFocusRect();
                    android.graphics.Rect androidRect = onFetchFocusRect != null ? ColorKt.toAndroidRect(onFetchFocusRect) : null;
                    FocusFinder focusFinder = FocusFinder.getInstance();
                    View findNextFocus = androidRect == null ? focusFinder.findNextFocus(androidComposeView, androidComposeView.findFocus(), intValue) : focusFinder.findNextFocusFromRect(androidComposeView, androidRect, intValue);
                    if (findNextFocus != null) {
                        z5 = FocusTraversalKt.requestInteropFocus(findNextFocus, Integer.valueOf(intValue), androidRect);
                    }
                }
                return Boolean.valueOf(z5);
            case 4:
                return ((DspFormat) this.receiver).percentOfOne(((Number) obj).doubleValue());
            case OffsetKt.Right /* 5 */:
                double doubleValue2 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return DspFormat.fixed(doubleValue2, 2, false);
            case OffsetKt.End /* 6 */:
                double doubleValue3 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return DspFormat.fixed(doubleValue3, 2, false);
            case 7:
                double doubleValue4 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return DspFormat.fixed(doubleValue4, 2, false);
            case 8:
                return ((DspFormat) this.receiver).percentOfOne(((Number) obj).doubleValue());
            case OffsetKt.Start /* 9 */:
                double doubleValue5 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return DspFormat.fixed(doubleValue5, 2, false);
            case OffsetKt.Left /* 10 */:
                double doubleValue6 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return DspFormat.fixed(doubleValue6, 2, false);
            case 11:
                double doubleValue7 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return DspFormat.fixed(doubleValue7, 2, false);
            case 12:
                double doubleValue8 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return DspFormat.fixed(doubleValue8, 2, false);
            case 13:
                double doubleValue9 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return ErrorCode$EnumUnboxingLocalUtility.m$1(DspFormat.fixed(doubleValue9, 1, false), " dBFS");
            case 14:
                return ((DspFormat) this.receiver).milliseconds(((Number) obj).doubleValue());
            case OffsetKt.Horizontal /* 15 */:
                double doubleValue10 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return DspFormat.signedDB(doubleValue10);
            case 16:
                double doubleValue11 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return DspFormat.signedDB(doubleValue11);
            case 17:
                double doubleValue12 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return ErrorCode$EnumUnboxingLocalUtility.m$1(DspFormat.fixed(doubleValue12, 0, false), " min");
            case 18:
                double doubleValue13 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return ErrorCode$EnumUnboxingLocalUtility.m$1(DspFormat.fixed(doubleValue13, 0, false), " s");
            case 19:
                return ((DspFormat) this.receiver).percent(((Number) obj).doubleValue());
            case 20:
                return ((DspFormat) this.receiver).percent(((Number) obj).doubleValue());
            case 21:
                return ((DspFormat) this.receiver).percent(((Number) obj).doubleValue());
            case 22:
                return ((DspFormat) this.receiver).percentOfOne(((Number) obj).doubleValue());
            case 23:
                return ((DspFormat) this.receiver).percent(((Number) obj).doubleValue());
            case 24:
                double doubleValue14 = ((Number) obj).doubleValue();
                DspFormat dspFormat = (DspFormat) this.receiver;
                if (doubleValue14 >= 0.02d) {
                    return dspFormat.percentOfOne(doubleValue14);
                }
                dspFormat.getClass();
                return "Mono";
            case 25:
                double doubleValue15 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return Math.abs(doubleValue15) < 0.01d ? "Center" : doubleValue15 < 0.0d ? Scale$$ExternalSyntheticOutline0.m("L ", DspFormat.fixed((-doubleValue15) * 100, 0, false), "%") : Scale$$ExternalSyntheticOutline0.m("R ", DspFormat.fixed(doubleValue15 * 100, 0, false), "%");
            case 26:
                return ((DspFormat) this.receiver).times(((Number) obj).doubleValue());
            case 27:
                double doubleValue16 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return DspFormat.fixed(doubleValue16, 0, true) + " cents (" + DspFormat.fixed(doubleValue16 / 100, 1, true) + " st)";
            case 28:
                return ((DspFormat) this.receiver).kilohertz(((Number) obj).doubleValue());
            default:
                double doubleValue17 = ((Number) obj).doubleValue();
                ((DspFormat) this.receiver).getClass();
                return DspFormat.signedDB(doubleValue17);
        }
    }
}
