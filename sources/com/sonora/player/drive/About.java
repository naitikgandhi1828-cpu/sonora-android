package com.sonora.player.drive;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;

/* loaded from: classes.dex */
public final class About {
    public static final Companion Companion = new Companion();
    public final User user;

    public final class Companion {
        public final KSerializer serializer() {
            return About$$serializer.INSTANCE;
        }
    }

    public final class User {
        public static final Companion Companion = new Companion();
        public final String displayName;
        public final String emailAddress;

        public final class Companion {
            public final KSerializer serializer() {
                return About$User$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ User(int i, String str, String str2) {
            if ((i & 1) == 0) {
                this.emailAddress = null;
            } else {
                this.emailAddress = str;
            }
            if ((i & 2) == 0) {
                this.displayName = null;
            } else {
                this.displayName = str2;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof User)) {
                return false;
            }
            User user = (User) obj;
            return Intrinsics.areEqual(this.emailAddress, user.emailAddress) && Intrinsics.areEqual(this.displayName, user.displayName);
        }

        public final int hashCode() {
            String str = this.emailAddress;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.displayName;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            return "User(emailAddress=" + this.emailAddress + ", displayName=" + this.displayName + ")";
        }
    }

    public /* synthetic */ About(int i, User user) {
        if ((i & 1) == 0) {
            this.user = null;
        } else {
            this.user = user;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof About) && Intrinsics.areEqual(this.user, ((About) obj).user);
    }

    public final int hashCode() {
        User user = this.user;
        if (user == null) {
            return 0;
        }
        return user.hashCode();
    }

    public final String toString() {
        return "About(user=" + this.user + ")";
    }
}
