package androidx.profileinstaller;

import java.io.Serializable;

/* loaded from: classes.dex */
public interface ProfileInstaller$DiagnosticsCallback {
    void onDiagnosticReceived();

    void onResultReceived(int i, Serializable serializable);
}
