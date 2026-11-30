package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.Tracks;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.container.ReorderingSeiMessageQueue;
import androidx.media3.exoplayer.RendererConfiguration;
import java.util.Objects;

/* loaded from: classes.dex */
public final class TrackSelectorResult {
    public final ReorderingSeiMessageQueue info;
    public final int length;
    public final RendererConfiguration[] rendererConfigurations;
    public final ExoTrackSelection[] selections;
    public final Tracks tracks;

    public TrackSelectorResult(RendererConfiguration[] rendererConfigurationArr, ExoTrackSelection[] exoTrackSelectionArr, Tracks tracks, ReorderingSeiMessageQueue reorderingSeiMessageQueue) {
        Log.checkArgument(rendererConfigurationArr.length == exoTrackSelectionArr.length);
        this.rendererConfigurations = rendererConfigurationArr;
        this.selections = (ExoTrackSelection[]) exoTrackSelectionArr.clone();
        this.tracks = tracks;
        this.info = reorderingSeiMessageQueue;
        this.length = rendererConfigurationArr.length;
    }

    public final boolean isEquivalent(TrackSelectorResult trackSelectorResult, int i) {
        if (trackSelectorResult == null) {
            return false;
        }
        RendererConfiguration rendererConfiguration = this.rendererConfigurations[i];
        RendererConfiguration rendererConfiguration2 = trackSelectorResult.rendererConfigurations[i];
        int i2 = Util.SDK_INT;
        return Objects.equals(rendererConfiguration, rendererConfiguration2) && Objects.equals(this.selections[i], trackSelectorResult.selections[i]);
    }

    public final boolean isRendererEnabled(int i) {
        return this.rendererConfigurations[i] != null;
    }
}
