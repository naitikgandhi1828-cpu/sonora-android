package com.sonora.player.library;

import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.request.RequestService;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.dsp.DSPHomeViewKt$$ExternalSyntheticLambda21;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class LibraryEnvironment {
    public final DefaultScheduler background;
    public final RequestService flags;
    public final int groupOffMainAbove;
    public final App$$ExternalSyntheticLambda3 hasStorageAccess;
    public final DSPHomeViewKt$$ExternalSyntheticLambda21 importM3U;
    public final DiskLruCache$$ExternalSyntheticLambda0 importSource;
    public final DefaultIoScheduler io;
    public final HandlerContext main;
    public final DSPHomeViewKt$$ExternalSyntheticLambda21 minimumTrackSeconds;
    public final DSPHomeViewKt$$ExternalSyntheticLambda21 parseCueSheets;
    public final LibraryEnvironment$Companion$android$6 reader;
    public final long saveDelayMillis;
    public final App$$ExternalSyntheticLambda3 sonoraDir;
    public final Long startupDelayMillis;
    public final LibraryEnvironment$Companion$$ExternalSyntheticLambda6 writeTags;

    public final class ImportSource {
        public final String displayName;
        public final MenusKt$$ExternalSyntheticLambda0 open;
        public final String realPath;

        public ImportSource(String displayName, String str, MenusKt$$ExternalSyntheticLambda0 menusKt$$ExternalSyntheticLambda0) {
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            this.displayName = displayName;
            this.realPath = str;
            this.open = menusKt$$ExternalSyntheticLambda0;
        }
    }

    public LibraryEnvironment(File file, App$$ExternalSyntheticLambda3 app$$ExternalSyntheticLambda3, App$$ExternalSyntheticLambda3 app$$ExternalSyntheticLambda32, DSPHomeViewKt$$ExternalSyntheticLambda21 dSPHomeViewKt$$ExternalSyntheticLambda21, DSPHomeViewKt$$ExternalSyntheticLambda21 dSPHomeViewKt$$ExternalSyntheticLambda212, DSPHomeViewKt$$ExternalSyntheticLambda21 dSPHomeViewKt$$ExternalSyntheticLambda213, LibraryEnvironment$Companion$android$6 libraryEnvironment$Companion$android$6, LibraryEnvironment$Companion$$ExternalSyntheticLambda6 libraryEnvironment$Companion$$ExternalSyntheticLambda6, RequestService requestService, DiskLruCache$$ExternalSyntheticLambda0 diskLruCache$$ExternalSyntheticLambda0, HandlerContext main, DefaultIoScheduler io, DefaultScheduler background) {
        Intrinsics.checkNotNullParameter(main, "main");
        Intrinsics.checkNotNullParameter(io, "io");
        Intrinsics.checkNotNullParameter(background, "background");
        this.sonoraDir = app$$ExternalSyntheticLambda3;
        this.hasStorageAccess = app$$ExternalSyntheticLambda32;
        this.parseCueSheets = dSPHomeViewKt$$ExternalSyntheticLambda21;
        this.importM3U = dSPHomeViewKt$$ExternalSyntheticLambda212;
        this.minimumTrackSeconds = dSPHomeViewKt$$ExternalSyntheticLambda213;
        this.reader = libraryEnvironment$Companion$android$6;
        this.writeTags = libraryEnvironment$Companion$$ExternalSyntheticLambda6;
        this.flags = requestService;
        this.importSource = diskLruCache$$ExternalSyntheticLambda0;
        this.main = main;
        this.io = io;
        this.background = background;
        this.startupDelayMillis = 1200L;
        this.saveDelayMillis = 20000L;
        this.groupOffMainAbove = 1500;
    }
}
