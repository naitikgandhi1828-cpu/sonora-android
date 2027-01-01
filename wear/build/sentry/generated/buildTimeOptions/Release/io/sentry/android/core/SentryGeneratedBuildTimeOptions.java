  package io.sentry.android.core;

  import java.util.HashMap;
  import java.util.Map;

  public final class SentryGeneratedBuildTimeOptions {
    private SentryGeneratedBuildTimeOptions() {}

    public static Map<String, Boolean> getClassAvailability() {
      Map<String, Boolean> availability = new HashMap<>();
      availability.put("androidx.compose.ui.node.Owner", true);
availability.put("androidx.core.view.ScrollingView", true);
availability.put("androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks", true);
availability.put("androidx.lifecycle.Lifecycle", true);
availability.put("io.sentry.android.distribution.DistributionIntegration", false);
availability.put("io.sentry.android.fragment.FragmentLifecycleIntegration", false);
availability.put("io.sentry.android.replay.ReplayIntegration", true);
availability.put("io.sentry.android.timber.SentryTimberIntegration", false);
availability.put("io.sentry.compose.gestures.ComposeGestureTargetLocator", false);
availability.put("io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter", false);
availability.put("timber.log.Timber", false);
      return availability;
    }

    public static Map<String, Object> getManifestMetadata() {
      Map<String, Object> metadata = new HashMap<>();
      metadata.put("io.sentry.auto-init", false);
metadata.put("io.sentry.gradle-plugin-integrations", "AppStartInstrumentation,DatabaseInstrumentation,LogcatInstrumentation");
      return metadata;
    }
  }
