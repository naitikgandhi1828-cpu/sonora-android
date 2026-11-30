package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DuplicateQuestion {
    public final DuplicateDoubt doubt;
    public final String first;
    public final String id;
    public final String second;

    public DuplicateQuestion(String id, DuplicateDoubt duplicateDoubt, String first, String second) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        this.id = id;
        this.doubt = duplicateDoubt;
        this.first = first;
        this.second = second;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DuplicateQuestion)) {
            return false;
        }
        DuplicateQuestion duplicateQuestion = (DuplicateQuestion) obj;
        return Intrinsics.areEqual(this.id, duplicateQuestion.id) && this.doubt == duplicateQuestion.doubt && Intrinsics.areEqual(this.first, duplicateQuestion.first) && Intrinsics.areEqual(this.second, duplicateQuestion.second);
    }

    public final int hashCode() {
        return this.second.hashCode() + Scale$$ExternalSyntheticOutline0.m((this.doubt.hashCode() + (this.id.hashCode() * 31)) * 31, 31, this.first);
    }

    public final String toString() {
        return "DuplicateQuestion(id=" + this.id + ", doubt=" + this.doubt + ", first=" + this.first + ", second=" + this.second + ")";
    }
}
