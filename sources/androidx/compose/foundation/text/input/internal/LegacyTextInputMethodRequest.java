package androidx.compose.foundation.text.input.internal;

import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.emoji2.text.EmojiCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManagerImpl;
import androidx.tracing.Trace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LegacyTextInputMethodRequest {
    public final LegacyCursorAnchorInfoController cursorAnchorInfoController;
    public Rect focusedRect;
    public final LoaderManagerImpl inputMethodManager;
    public LegacyTextFieldState legacyTextFieldState;
    public TextFieldSelectionManager textFieldSelectionManager;
    public final View view;
    public ViewConfiguration viewConfiguration;
    public Lambda onEditCommand = LegacyTextInputMethodRequest$onEditCommand$1.INSTANCE;
    public Lambda onImeActionPerformed = LegacyTextInputMethodRequest$onEditCommand$1.INSTANCE$2;
    public TextFieldValue state = new TextFieldValue(4, TextRange.Zero, "");
    public ImeOptions imeOptions = ImeOptions.Default;
    public final ArrayList ics = new ArrayList();
    public final Object baseInputConnection$delegate = ResultKt.lazy(LazyThreadSafetyMode.NONE, new Pending$keyMap$2(13, this));

    public LegacyTextInputMethodRequest(View view, AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1 androidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1, LoaderManagerImpl loaderManagerImpl) {
        this.view = view;
        this.inputMethodManager = loaderManagerImpl;
        this.cursorAnchorInfoController = new LegacyCursorAnchorInfoController(androidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1, loaderManagerImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RecordingInputConnection createInputConnection(EditorInfo editorInfo) {
        int i;
        int i2;
        int i3;
        TextFieldValue textFieldValue = this.state;
        String str = textFieldValue.annotatedString.text;
        ImeOptions imeOptions = this.imeOptions;
        int i4 = imeOptions.imeAction;
        boolean m541equalsimpl0 = ImeAction.m541equalsimpl0(i4, 1);
        boolean z = imeOptions.singleLine;
        if (!m541equalsimpl0) {
            if (ImeAction.m541equalsimpl0(i4, 0)) {
                i = 1;
            } else if (ImeAction.m541equalsimpl0(i4, 2)) {
                i = 2;
            } else if (ImeAction.m541equalsimpl0(i4, 6)) {
                i = 5;
            } else if (ImeAction.m541equalsimpl0(i4, 5)) {
                i = 7;
            } else if (ImeAction.m541equalsimpl0(i4, 3)) {
                i = 3;
            } else if (ImeAction.m541equalsimpl0(i4, 4)) {
                i = 4;
            } else {
                if (!ImeAction.m541equalsimpl0(i4, 7)) {
                    throw new IllegalStateException("invalid ImeAction");
                }
                i = 6;
            }
            editorInfo.imeOptions = i;
            LocaleListHelper.INSTANCE.setHintLocales(editorInfo, imeOptions.hintLocales);
            i2 = imeOptions.keyboardType;
            if (!KeyboardType.m545equalsimpl0(i2, 1)) {
            }
            i3 = 1;
            editorInfo.inputType = i3;
            if (!z) {
            }
            if ((editorInfo.inputType & 1) == 1) {
            }
            int i5 = TextRange.$r8$clinit;
            long j = textFieldValue.selection;
            editorInfo.initialSelStart = (int) (j >> 32);
            editorInfo.initialSelEnd = (int) (j & 4294967295L);
            Trace.setInitialSurroundingText(editorInfo, str);
            editorInfo.imeOptions |= 33554432;
            if (StylusHandwriting_androidKt.isStylusHandwritingSupported) {
            }
            Trace.setStylusHandwritingEnabled(editorInfo, false);
            LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 legacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 = LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory;
            if (EmojiCompat.isConfigured()) {
            }
            RecordingInputConnection recordingInputConnection = new RecordingInputConnection(this.state, new ViewModelProvider(this), this.imeOptions.autoCorrect, this.legacyTextFieldState, this.textFieldSelectionManager, this.viewConfiguration);
            this.ics.add(new WeakReference(recordingInputConnection));
            return recordingInputConnection;
        }
        if (!z) {
            i = 0;
            editorInfo.imeOptions = i;
            LocaleListHelper.INSTANCE.setHintLocales(editorInfo, imeOptions.hintLocales);
            i2 = imeOptions.keyboardType;
            if (!KeyboardType.m545equalsimpl0(i2, 1)) {
                if (!KeyboardType.m545equalsimpl0(i2, 2)) {
                    if (KeyboardType.m545equalsimpl0(i2, 3)) {
                        i3 = 2;
                    } else if (KeyboardType.m545equalsimpl0(i2, 4)) {
                        i3 = 3;
                    } else if (KeyboardType.m545equalsimpl0(i2, 5)) {
                        i3 = 17;
                    } else if (KeyboardType.m545equalsimpl0(i2, 6)) {
                        i3 = 33;
                    } else if (KeyboardType.m545equalsimpl0(i2, 7)) {
                        i3 = 129;
                    } else if (KeyboardType.m545equalsimpl0(i2, 8)) {
                        i3 = 18;
                    } else {
                        if (!KeyboardType.m545equalsimpl0(i2, 9)) {
                            throw new IllegalStateException("Invalid Keyboard Type");
                        }
                        i3 = 8194;
                    }
                    editorInfo.inputType = i3;
                    if (!z && (i3 & 1) == 1) {
                        editorInfo.inputType = i3 | 131072;
                        if (ImeAction.m541equalsimpl0(imeOptions.imeAction, 1)) {
                            editorInfo.imeOptions |= 1073741824;
                        }
                    }
                    if ((editorInfo.inputType & 1) == 1) {
                        int i6 = imeOptions.capitalization;
                        if (KeyboardCapitalization.m543equalsimpl0(i6, 1)) {
                            editorInfo.inputType |= 4096;
                        } else if (KeyboardCapitalization.m543equalsimpl0(i6, 2)) {
                            editorInfo.inputType |= 8192;
                        } else if (KeyboardCapitalization.m543equalsimpl0(i6, 3)) {
                            editorInfo.inputType |= 16384;
                        }
                        if (imeOptions.autoCorrect) {
                            editorInfo.inputType |= 32768;
                        }
                    }
                    int i52 = TextRange.$r8$clinit;
                    long j2 = textFieldValue.selection;
                    editorInfo.initialSelStart = (int) (j2 >> 32);
                    editorInfo.initialSelEnd = (int) (j2 & 4294967295L);
                    Trace.setInitialSurroundingText(editorInfo, str);
                    editorInfo.imeOptions |= 33554432;
                    if (StylusHandwriting_androidKt.isStylusHandwritingSupported || KeyboardType.m545equalsimpl0(i2, 7) || KeyboardType.m545equalsimpl0(i2, 8)) {
                        Trace.setStylusHandwritingEnabled(editorInfo, false);
                    } else {
                        Trace.setStylusHandwritingEnabled(editorInfo, true);
                        EditorInfoApi34.INSTANCE.setHandwritingGestures(editorInfo);
                    }
                    LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 legacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$12 = LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory;
                    if (EmojiCompat.isConfigured()) {
                        EmojiCompat.get().updateEditorInfo(editorInfo);
                    }
                    RecordingInputConnection recordingInputConnection2 = new RecordingInputConnection(this.state, new ViewModelProvider(this), this.imeOptions.autoCorrect, this.legacyTextFieldState, this.textFieldSelectionManager, this.viewConfiguration);
                    this.ics.add(new WeakReference(recordingInputConnection2));
                    return recordingInputConnection2;
                }
                editorInfo.imeOptions |= Integer.MIN_VALUE;
            }
            i3 = 1;
            editorInfo.inputType = i3;
            if (!z) {
                editorInfo.inputType = i3 | 131072;
                if (ImeAction.m541equalsimpl0(imeOptions.imeAction, 1)) {
                }
            }
            if ((editorInfo.inputType & 1) == 1) {
            }
            int i522 = TextRange.$r8$clinit;
            long j22 = textFieldValue.selection;
            editorInfo.initialSelStart = (int) (j22 >> 32);
            editorInfo.initialSelEnd = (int) (j22 & 4294967295L);
            Trace.setInitialSurroundingText(editorInfo, str);
            editorInfo.imeOptions |= 33554432;
            if (StylusHandwriting_androidKt.isStylusHandwritingSupported) {
            }
            Trace.setStylusHandwritingEnabled(editorInfo, false);
            LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 legacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$122 = LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory;
            if (EmojiCompat.isConfigured()) {
            }
            RecordingInputConnection recordingInputConnection22 = new RecordingInputConnection(this.state, new ViewModelProvider(this), this.imeOptions.autoCorrect, this.legacyTextFieldState, this.textFieldSelectionManager, this.viewConfiguration);
            this.ics.add(new WeakReference(recordingInputConnection22));
            return recordingInputConnection22;
        }
        i = 6;
        editorInfo.imeOptions = i;
        LocaleListHelper.INSTANCE.setHintLocales(editorInfo, imeOptions.hintLocales);
        i2 = imeOptions.keyboardType;
        if (!KeyboardType.m545equalsimpl0(i2, 1)) {
        }
        i3 = 1;
        editorInfo.inputType = i3;
        if (!z) {
        }
        if ((editorInfo.inputType & 1) == 1) {
        }
        int i5222 = TextRange.$r8$clinit;
        long j222 = textFieldValue.selection;
        editorInfo.initialSelStart = (int) (j222 >> 32);
        editorInfo.initialSelEnd = (int) (j222 & 4294967295L);
        Trace.setInitialSurroundingText(editorInfo, str);
        editorInfo.imeOptions |= 33554432;
        if (StylusHandwriting_androidKt.isStylusHandwritingSupported) {
        }
        Trace.setStylusHandwritingEnabled(editorInfo, false);
        LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 legacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1222 = LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory;
        if (EmojiCompat.isConfigured()) {
        }
        RecordingInputConnection recordingInputConnection222 = new RecordingInputConnection(this.state, new ViewModelProvider(this), this.imeOptions.autoCorrect, this.legacyTextFieldState, this.textFieldSelectionManager, this.viewConfiguration);
        this.ics.add(new WeakReference(recordingInputConnection222));
        return recordingInputConnection222;
    }
}
