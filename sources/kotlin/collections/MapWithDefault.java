package kotlin.collections;

import java.util.Map;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes.dex */
public interface MapWithDefault extends Map, KMappedMarker {
    Object getOrImplicitDefault();
}
