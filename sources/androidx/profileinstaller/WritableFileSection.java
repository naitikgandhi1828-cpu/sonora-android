package androidx.profileinstaller;

/* loaded from: classes.dex */
public final class WritableFileSection {
    public final byte[] mContents;
    public final boolean mNeedsCompression;
    public final int mType;

    public WritableFileSection(int i, boolean z, byte[] bArr) {
        this.mType = i;
        this.mContents = bArr;
        this.mNeedsCompression = z;
    }
}
