package androidx.compose.ui.text.input;

import androidx.compose.foundation.text.LegacyTextFieldState$onValueChange$1;
import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.material3.FabPlacement;
import androidx.compose.runtime.Recomposer$effectJob$1$1;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;

/* loaded from: classes.dex */
public interface PlatformTextInputService {
    void hideSoftwareKeyboard();

    void notifyFocusedRect(Rect rect);

    void showSoftwareKeyboard();

    void startInput();

    void startInput(TextFieldValue textFieldValue, ImeOptions imeOptions, AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2, LegacyTextFieldState$onValueChange$1 legacyTextFieldState$onValueChange$1);

    void stopInput();

    void updateState(TextFieldValue textFieldValue, TextFieldValue textFieldValue2);

    void updateTextLayoutResult(TextFieldValue textFieldValue, FabPlacement fabPlacement, TextLayoutResult textLayoutResult, Recomposer$effectJob$1$1 recomposer$effectJob$1$1, Rect rect, Rect rect2);
}
