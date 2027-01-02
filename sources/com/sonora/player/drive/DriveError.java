package com.sonora.player.drive;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.network.HttpException;
import coil.util.Lifecycles;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class DriveError extends Exception {
    public static final /* synthetic */ int $r8$clinit = 0;

    public final class Api extends DriveError {
        public final String text;

        public Api(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Api) && Intrinsics.areEqual(this.text, ((Api) obj).text);
        }

        public final int hashCode() {
            return this.text.hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return Scale$$ExternalSyntheticOutline0.m(new StringBuilder("Api(text="), this.text, ")");
        }
    }

    public final class BadResponse extends DriveError {
        public static final BadResponse INSTANCE = new BadResponse();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BadResponse);
        }

        public final int hashCode() {
            return -1729538414;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "BadResponse";
        }
    }

    public final class Cancelled extends DriveError {
        public static final Cancelled INSTANCE = new Cancelled();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Cancelled);
        }

        public final int hashCode() {
            return -1453311107;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Cancelled";
        }
    }

    public final class Network extends DriveError {
        public final String text;

        public Network(String str) {
            this.text = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Network) && Intrinsics.areEqual(this.text, ((Network) obj).text);
        }

        public final int hashCode() {
            return this.text.hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return Scale$$ExternalSyntheticOutline0.m(new StringBuilder("Network(text="), this.text, ")");
        }
    }

    public final class NotConnected extends DriveError {
        public static final NotConnected INSTANCE = new NotConnected();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NotConnected);
        }

        public final int hashCode() {
            return -1677945910;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "NotConnected";
        }
    }

    public final class NotEnoughSpace extends DriveError {
        public final long free;
        public final long needed;

        public NotEnoughSpace(long j, long j2) {
            this.needed = j;
            this.free = j2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NotEnoughSpace)) {
                return false;
            }
            NotEnoughSpace notEnoughSpace = (NotEnoughSpace) obj;
            return this.needed == notEnoughSpace.needed && this.free == notEnoughSpace.free;
        }

        public final int hashCode() {
            return Long.hashCode(this.free) + (Long.hashCode(this.needed) * 31);
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "NotEnoughSpace(needed=" + this.needed + ", free=" + this.free + ")";
        }
    }

    public final class NotSetUp extends DriveError {
        public static final NotSetUp INSTANCE = new NotSetUp();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NotSetUp);
        }

        public final int hashCode() {
            return -852533282;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "NotSetUp";
        }
    }

    public final class SignInExpired extends DriveError {
        public static final SignInExpired INSTANCE = new SignInExpired();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SignInExpired);
        }

        public final int hashCode() {
            return 2093650223;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "SignInExpired";
        }
    }

    public final class SignInFailed extends DriveError {
        public final String text;

        public SignInFailed(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SignInFailed) && Intrinsics.areEqual(this.text, ((SignInFailed) obj).text);
        }

        public final int hashCode() {
            return this.text.hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return Scale$$ExternalSyntheticOutline0.m(new StringBuilder("SignInFailed(text="), this.text, ")");
        }
    }

    public final class Unauthorized extends DriveError {
        public static final Unauthorized INSTANCE = new Unauthorized();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Unauthorized);
        }

        public final int hashCode() {
            return -582154424;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Unauthorized";
        }
    }

    public DriveError() {
        super(null, null, false, false);
    }

    public final String getErrorDescription() {
        if (equals(NotSetUp.INSTANCE)) {
            return "Google doesn't know this app yet. The Android OAuth client for package com.sonora.player with this app's SHA-1 hasn't been created in Google Cloud yet.";
        }
        if (equals(NotConnected.INSTANCE)) {
            return "Connect Google Drive first.";
        }
        if (equals(Cancelled.INSTANCE)) {
            return "Sign-in was cancelled.";
        }
        if (equals(SignInExpired.INSTANCE)) {
            return "Google sign-in expired — connect again.";
        }
        if (equals(Unauthorized.INSTANCE)) {
            return "Google didn't accept the sign-in. Try connecting again.";
        }
        if (this instanceof SignInFailed) {
            return ((SignInFailed) this).text;
        }
        if (this instanceof Network) {
            return ((Network) this).text;
        }
        if (this instanceof Api) {
            return ((Api) this).text;
        }
        if (!(this instanceof NotEnoughSpace)) {
            if (equals(BadResponse.INSTANCE)) {
                return "Google Drive sent an answer Sonora couldn't read. Try again.";
            }
            throw new HttpException();
        }
        NotEnoughSpace notEnoughSpace = (NotEnoughSpace) this;
        return "Not enough free space: these songs need " + Lifecycles.getByteSize(notEnoughSpace.needed) + " and this phone has " + Lifecycles.getByteSize(notEnoughSpace.free) + " free.";
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return getErrorDescription();
    }
}
