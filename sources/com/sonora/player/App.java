package com.sonora.player;

import android.app.Application;
import coil.util.Lifecycles;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.library.ArtworkStore;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.tags.online.ArtworkFinder;
import com.sonora.player.ui.common.ThemeManager;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorJobImpl;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okio.Path;

/* loaded from: classes.dex */
public abstract class App {
    public static ArtworkStore artwork;
    public static ArtworkFinder artworkFinder;
    public static Application context;
    public static GoogleDriveManager drive;
    public static MediaLibrary library;
    public static PlayerController player;
    public static final ContextScope scope;
    public static AppSettings settings;
    public static ThemeManager themes;

    static {
        SupervisorJobImpl SupervisorJob$default = JobKt.SupervisorJob$default();
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        scope = JobKt.CoroutineScope(Lifecycles.plus(SupervisorJob$default, MainDispatcherLoader.dispatcher.immediate));
    }

    public static ArtworkStore getArtwork() {
        ArtworkStore artworkStore = artwork;
        if (artworkStore != null) {
            return artworkStore;
        }
        Intrinsics.throwUninitializedPropertyAccessException("artwork");
        throw null;
    }

    public static GoogleDriveManager getDrive() {
        GoogleDriveManager googleDriveManager = drive;
        if (googleDriveManager != null) {
            return googleDriveManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("drive");
        throw null;
    }

    public static MediaLibrary getLibrary() {
        MediaLibrary mediaLibrary = library;
        if (mediaLibrary != null) {
            return mediaLibrary;
        }
        Intrinsics.throwUninitializedPropertyAccessException("library");
        throw null;
    }

    public static PlayerController getPlayer() {
        PlayerController playerController = player;
        if (playerController != null) {
            return playerController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("player");
        throw null;
    }

    public static AppSettings getSettings() {
        AppSettings appSettings = settings;
        if (appSettings != null) {
            return appSettings;
        }
        Intrinsics.throwUninitializedPropertyAccessException("settings");
        throw null;
    }

    public static boolean isReady() {
        return settings != null;
    }

    public static void start(Application application) {
        if (isReady()) {
            return;
        }
        context = application;
        settings = new AppSettings(application);
        artwork = new ArtworkStore(application);
        library = new MediaLibrary(application, getSettings(), getArtwork());
        player = new PlayerController(application, getLibrary(), getSettings(), getArtwork());
        themes = new ThemeManager(getSettings(), getArtwork());
        drive = new GoogleDriveManager(application, getSettings(), getLibrary(), getPlayer());
        getLibrary().drive = getDrive();
        artworkFinder = new ArtworkFinder(new Path.Companion(21), scope);
        PlayerController player2 = getPlayer();
        App$$ExternalSyntheticLambda0 app$$ExternalSyntheticLambda0 = new App$$ExternalSyntheticLambda0(0);
        player2.onTrackStarted = app$$ExternalSyntheticLambda0;
        Track currentTrack = player2.getCurrentTrack();
        if (currentTrack != null) {
            app$$ExternalSyntheticLambda0.invoke(currentTrack);
        }
        ArtworkFinder artworkFinder2 = artworkFinder;
        if (artworkFinder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("artworkFinder");
            throw null;
        }
        artworkFinder2.onArtworkFound = new App$$ExternalSyntheticLambda0(3);
        getLibrary().onTracksWillBeDeleted = new App$$ExternalSyntheticLambda0(4);
        getLibrary().onTracksForgotten = new App$$ExternalSyntheticLambda3(0);
        getLibrary().onLibraryWiped = new App$$ExternalSyntheticLambda3(3);
        getLibrary().onTracksEdited = new App$$ExternalSyntheticLambda0(5);
    }
}
