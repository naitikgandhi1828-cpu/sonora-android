package androidx.media3.extractor;

/* loaded from: classes.dex */
public interface BinarySearchSeeker$TimestampSeeker {
    default void onSeekFinished() {
    }

    BinarySearchSeeker$TimestampSearchResult searchForTimestamp(DefaultExtractorInput defaultExtractorInput, long j);
}
