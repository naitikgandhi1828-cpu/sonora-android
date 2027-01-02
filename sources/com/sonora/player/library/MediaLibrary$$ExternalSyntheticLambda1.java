package com.sonora.player.library;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.core.JsonStore;
import com.sonora.player.library.MediaLibrary;
import java.io.File;
import kotlinx.serialization.json.JsonImpl;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaLibrary$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaLibrary f$0;
    public final /* synthetic */ File f$1;

    public /* synthetic */ MediaLibrary$$ExternalSyntheticLambda1(MediaLibrary mediaLibrary, File file, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaLibrary;
        this.f$1 = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file = this.f$1;
        MediaLibrary mediaLibrary = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MediaLibrary.DuplicateSnapshot duplicateSnapshot = (MediaLibrary.DuplicateSnapshot) mediaLibrary.pendingDuplicates.getAndSet(null);
                if (duplicateSnapshot != null) {
                    JsonImpl jsonImpl = JsonStore.json;
                    JsonStore.save(file, MediaLibrary.DuplicateSnapshot.Companion.serializer(), duplicateSnapshot);
                    break;
                }
                break;
            case 1:
                MediaLibrary.OverrideSnapshot overrideSnapshot = (MediaLibrary.OverrideSnapshot) mediaLibrary.pendingOverrides.getAndSet(null);
                if (overrideSnapshot != null) {
                    JsonImpl jsonImpl2 = JsonStore.json;
                    JsonStore.save(file, MediaLibrary.OverrideSnapshot.Companion.serializer(), overrideSnapshot);
                    break;
                }
                break;
            default:
                MediaLibrary.LibrarySnapshot librarySnapshot = (MediaLibrary.LibrarySnapshot) mediaLibrary.pendingLibrary.getAndSet(null);
                if (librarySnapshot != null) {
                    JsonImpl jsonImpl3 = JsonStore.json;
                    JsonStore.save(file, MediaLibrary.LibrarySnapshot.Companion.serializer(), librarySnapshot);
                    break;
                }
                break;
        }
    }
}
