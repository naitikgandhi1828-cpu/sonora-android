package com.sonora.player.tags.online;

/* loaded from: classes.dex */
public final class TagLookupError extends Exception {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Kind kind;

    public enum Kind {
        offline("You appear to be offline. Connect to the internet and try again."),
        badResponse("The online catalogue didn't answer properly. Try again in a moment."),
        noResults("No matches found. Try fewer or different words."),
        emptyQuery("Type an artist and song title to search."),
        badImage("The cover couldn't be downloaded."),
        timedOut("The online catalogue took too long to answer. Try again in a moment.");

        public final String errorDescription;

        Kind(String str) {
            this.errorDescription = str;
        }
    }

    public TagLookupError(Kind kind) {
        super(kind.errorDescription);
        this.kind = kind;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TagLookupError) && ((TagLookupError) obj).kind == this.kind;
    }

    public final int hashCode() {
        return this.kind.hashCode();
    }
}
