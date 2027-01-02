package com.sonora.player.ui.common;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.core.view.SoftwareKeyboardControllerCompat$Impl30;
import androidx.core.view.WindowInsetsControllerCompat$Impl26;
import androidx.core.view.WindowInsetsControllerCompat$Impl30;
import androidx.core.view.WindowInsetsControllerCompat$Impl35;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.Track;
import com.sonora.player.library.TrackSort;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.ui.browse.AlbumSection;
import com.sonora.player.ui.browse.BrowseLogic;
import com.sonora.player.ui.browse.SearchResults;
import com.sonora.player.ui.browse.TrackEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final /* synthetic */ class MenuBuilder$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;

    public /* synthetic */ MenuBuilder$$ExternalSyntheticLambda0(int i, Object obj, boolean z) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Activity activity;
        Window window;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Function1) this.f$0).invoke(Boolean.valueOf(!this.f$1));
                return Unit.INSTANCE;
            case 1:
                if (!this.f$1) {
                    return EmptyList.INSTANCE;
                }
                List<TrackEntry> entries = (List) ((State) this.f$0).getValue();
                Intrinsics.checkNotNullParameter(entries, "entries");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (TrackEntry trackEntry : entries) {
                    String albumKey = trackEntry.track.getAlbumKey();
                    Object obj = linkedHashMap.get(albumKey);
                    if (obj == null) {
                        obj = new ArrayList();
                        linkedHashMap.put(albumKey, obj);
                    }
                    ((List) obj).add(trackEntry);
                }
                Set keySet = linkedHashMap.keySet();
                Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
                List<String> sorted = CollectionsKt.sorted(keySet);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sorted, 10));
                for (String str : sorted) {
                    List sorted2 = BrowseLogic.sorted((List) MapsKt__MapsKt.getValue(str, linkedHashMap), TrackSort.trackNumber, true, new ID3TagWriter$$ExternalSyntheticLambda3(12));
                    TrackEntry trackEntry2 = (TrackEntry) CollectionsKt.firstOrNull(sorted2);
                    arrayList.add(new AlbumSection(str, trackEntry2 != null ? trackEntry2.track.getDisplayAlbum() : "", sorted2));
                }
                return arrayList;
            case 2:
                if (!this.f$1) {
                    return EmptyList.INSTANCE;
                }
                List list = ((SearchResults) ((MutableState) this.f$0).getValue()).tracks;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((Track) it.next()).id);
                }
                return arrayList2;
            default:
                View view = (View) this.f$0;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                if (activity != null && (window = activity.getWindow()) != null) {
                    if (Build.VERSION.SDK_INT >= 30) {
                        new SoftwareKeyboardControllerCompat$Impl30(view).mView = view;
                    }
                    int i = Build.VERSION.SDK_INT;
                    MathKt windowInsetsControllerCompat$Impl35 = i >= 35 ? new WindowInsetsControllerCompat$Impl35(window) : i >= 30 ? new WindowInsetsControllerCompat$Impl30(window) : new WindowInsetsControllerCompat$Impl26(window);
                    boolean z = this.f$1;
                    windowInsetsControllerCompat$Impl35.setAppearanceLightStatusBars(z);
                    windowInsetsControllerCompat$Impl35.setAppearanceLightNavigationBars(z);
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ MenuBuilder$$ExternalSyntheticLambda0(boolean z, State state, int i) {
        this.$r8$classId = i;
        this.f$1 = z;
        this.f$0 = state;
    }
}
