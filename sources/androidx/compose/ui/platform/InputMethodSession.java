package androidx.compose.ui.platform;

import androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest;
import androidx.compose.runtime.collection.MutableVector;
import java.lang.ref.WeakReference;
import okhttp3.Handshake$peerCertificates$2;

/* loaded from: classes.dex */
public final class InputMethodSession {
    public boolean disposed;
    public final Handshake$peerCertificates$2 onAllConnectionsClosed;
    public final LegacyTextInputMethodRequest request;
    public final Object lock = new Object();
    public final MutableVector connections = new MutableVector(new WeakReference[16]);

    public InputMethodSession(LegacyTextInputMethodRequest legacyTextInputMethodRequest, Handshake$peerCertificates$2 handshake$peerCertificates$2) {
        this.request = legacyTextInputMethodRequest;
        this.onAllConnectionsClosed = handshake$peerCertificates$2;
    }
}
