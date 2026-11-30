package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.loader.app.LoaderManagerImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UndoManager {
    public boolean forceNextSnapshot;
    public Long lastSnapshot;
    public final int maxStoredCharacters = 100000;
    public LoaderManagerImpl redoStack;
    public int storedCharacters;
    public LoaderManagerImpl undoStack;

    /* JADX WARN: Removed duplicated region for block: B:29:0x006d A[LOOP:0: B:24:0x005d->B:29:0x006d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072 A[EDGE_INSN: B:30:0x0072->B:31:0x0072 BREAK  A[LOOP:0: B:24:0x005d->B:29:0x006d], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void makeSnapshot(TextFieldValue textFieldValue) {
        LoaderManagerImpl loaderManagerImpl;
        this.forceNextSnapshot = false;
        LoaderManagerImpl loaderManagerImpl2 = this.undoStack;
        if (textFieldValue.equals(loaderManagerImpl2 != null ? (TextFieldValue) loaderManagerImpl2.mLoaderViewModel : null)) {
            return;
        }
        AnnotatedString annotatedString = textFieldValue.annotatedString;
        String str = annotatedString.text;
        LoaderManagerImpl loaderManagerImpl3 = this.undoStack;
        if (Intrinsics.areEqual(str, loaderManagerImpl3 != null ? ((TextFieldValue) loaderManagerImpl3.mLoaderViewModel).annotatedString.text : null)) {
            LoaderManagerImpl loaderManagerImpl4 = this.undoStack;
            if (loaderManagerImpl4 == null) {
                return;
            }
            loaderManagerImpl4.mLoaderViewModel = textFieldValue;
            return;
        }
        this.undoStack = new LoaderManagerImpl(this.undoStack, 3, textFieldValue);
        this.redoStack = null;
        int length = annotatedString.text.length() + this.storedCharacters;
        this.storedCharacters = length;
        if (length > this.maxStoredCharacters) {
            LoaderManagerImpl loaderManagerImpl5 = this.undoStack;
            if ((loaderManagerImpl5 != null ? (LoaderManagerImpl) loaderManagerImpl5.mLifecycleOwner : null) == null) {
                return;
            }
            while (true) {
                if (loaderManagerImpl5 != null) {
                    LoaderManagerImpl loaderManagerImpl6 = (LoaderManagerImpl) loaderManagerImpl5.mLifecycleOwner;
                    if (loaderManagerImpl6 != null) {
                        loaderManagerImpl = (LoaderManagerImpl) loaderManagerImpl6.mLifecycleOwner;
                        if (loaderManagerImpl != null) {
                            break;
                        } else {
                            loaderManagerImpl5 = (LoaderManagerImpl) loaderManagerImpl5.mLifecycleOwner;
                        }
                    }
                }
                loaderManagerImpl = null;
                if (loaderManagerImpl != null) {
                }
            }
            if (loaderManagerImpl5 == null) {
                return;
            }
            loaderManagerImpl5.mLifecycleOwner = null;
        }
    }
}
