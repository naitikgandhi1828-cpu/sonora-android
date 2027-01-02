package com.sonora.player.drive;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DriveAccount {
    public final String email;
    public final String name;

    public DriveAccount(String str, String str2) {
        this.email = str;
        this.name = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveAccount)) {
            return false;
        }
        DriveAccount driveAccount = (DriveAccount) obj;
        return Intrinsics.areEqual(this.email, driveAccount.email) && Intrinsics.areEqual(this.name, driveAccount.name);
    }

    public final int hashCode() {
        String str = this.email;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "DriveAccount(email=" + this.email + ", name=" + this.name + ")";
    }
}
