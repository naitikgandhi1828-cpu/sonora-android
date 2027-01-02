package com.sonora.player.tags.online;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.util.Lifecycles;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OnlineLyrics {
    public final String albumName;
    public final String artistName;
    public final Double duration;
    public final String id;
    public final boolean isInstrumental;
    public final String text;
    public final String trackName;

    public OnlineLyrics(String str, String str2, String str3, Double d, boolean z, String str4) {
        String newId = Lifecycles.newId();
        this.trackName = str;
        this.artistName = str2;
        this.albumName = str3;
        this.duration = d;
        this.isInstrumental = z;
        this.text = str4;
        this.id = newId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineLyrics)) {
            return false;
        }
        OnlineLyrics onlineLyrics = (OnlineLyrics) obj;
        return Intrinsics.areEqual(this.trackName, onlineLyrics.trackName) && Intrinsics.areEqual(this.artistName, onlineLyrics.artistName) && Intrinsics.areEqual(this.albumName, onlineLyrics.albumName) && Intrinsics.areEqual(this.duration, onlineLyrics.duration) && this.isInstrumental == onlineLyrics.isInstrumental && Intrinsics.areEqual(this.text, onlineLyrics.text) && Intrinsics.areEqual(this.id, onlineLyrics.id);
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.trackName.hashCode() * 31, 31, this.artistName), 31, this.albumName);
        Double d = this.duration;
        return this.id.hashCode() + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((m + (d == null ? 0 : d.hashCode())) * 31, 31, this.isInstrumental), 31, this.text);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OnlineLyrics(trackName=");
        sb.append(this.trackName);
        sb.append(", artistName=");
        sb.append(this.artistName);
        sb.append(", albumName=");
        sb.append(this.albumName);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", isInstrumental=");
        sb.append(this.isInstrumental);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", id=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.id, ")");
    }
}
