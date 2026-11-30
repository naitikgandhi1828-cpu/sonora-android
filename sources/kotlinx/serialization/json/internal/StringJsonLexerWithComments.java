package kotlinx.serialization.json.internal;

import kotlin.text.StringsKt;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public final class StringJsonLexerWithComments extends Dispatcher {
    @Override // okhttp3.Dispatcher
    public final boolean canConsumeValue() {
        char charAt;
        int skipWhitespaces = skipWhitespaces();
        String str = (String) this.runningSyncCalls;
        return (skipWhitespaces >= str.length() || skipWhitespaces == -1 || (charAt = str.charAt(skipWhitespaces)) == ',' || charAt == ':' || charAt == ']' || charAt == '}') ? false : true;
    }

    @Override // okhttp3.Dispatcher
    public final byte consumeNextToken() {
        int skipWhitespaces = skipWhitespaces();
        String str = (String) this.runningSyncCalls;
        if (skipWhitespaces >= str.length() || skipWhitespaces == -1) {
            return (byte) 10;
        }
        this.maxRequestsPerHost = skipWhitespaces + 1;
        return WriteModeKt.charToTokenClass(str.charAt(skipWhitespaces));
    }

    @Override // okhttp3.Dispatcher
    public final byte peekNextToken() {
        int skipWhitespaces = skipWhitespaces();
        String str = (String) this.runningSyncCalls;
        if (skipWhitespaces >= str.length() || skipWhitespaces == -1) {
            return (byte) 10;
        }
        this.maxRequestsPerHost = skipWhitespaces;
        return WriteModeKt.charToTokenClass(str.charAt(skipWhitespaces));
    }

    @Override // okhttp3.Dispatcher
    public final int skipWhitespaces() {
        int i;
        int i2 = this.maxRequestsPerHost;
        if (i2 == -1) {
            return i2;
        }
        while (true) {
            String str = (String) this.runningSyncCalls;
            if (i2 >= str.length()) {
                break;
            }
            char charAt = str.charAt(i2);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                if (charAt != '/' || (i = i2 + 1) >= str.length()) {
                    break;
                }
                char charAt2 = str.charAt(i);
                if (charAt2 == '*') {
                    int indexOf$default = StringsKt.indexOf$default((CharSequence) str, "*/", i2 + 2, false, 4);
                    if (indexOf$default == -1) {
                        this.maxRequestsPerHost = str.length();
                        Dispatcher.fail$default(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6);
                        throw null;
                    }
                    i2 = indexOf$default + 2;
                } else {
                    if (charAt2 != '/') {
                        break;
                    }
                    i2 = StringsKt.indexOf$default((CharSequence) str, '\n', i2 + 2, false, 4);
                    if (i2 == -1) {
                        i2 = str.length();
                    }
                }
            }
            i2++;
        }
        this.maxRequestsPerHost = i2;
        return i2;
    }

    @Override // okhttp3.Dispatcher
    public final void consumeNextToken(char c) {
        int skipWhitespaces = skipWhitespaces();
        String str = (String) this.runningSyncCalls;
        if (skipWhitespaces < str.length() && skipWhitespaces != -1) {
            char charAt = str.charAt(skipWhitespaces);
            this.maxRequestsPerHost = skipWhitespaces + 1;
            if (charAt == c) {
                return;
            }
            unexpectedToken(c);
            throw null;
        }
        this.maxRequestsPerHost = -1;
        unexpectedToken(c);
        throw null;
    }
}
