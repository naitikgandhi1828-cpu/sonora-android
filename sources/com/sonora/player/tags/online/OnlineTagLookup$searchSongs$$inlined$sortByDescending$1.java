package com.sonora.player.tags.online;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.online.MusicBrainzLookup;
import java.util.Comparator;
import okio.Okio;

/* loaded from: classes.dex */
public final class OnlineTagLookup$searchSongs$$inlined$sortByDescending$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OnlineTagLookup$searchSongs$$inlined$sortByDescending$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Okio.compareValues(Double.valueOf(((TagLookupCandidate) obj2).score), Double.valueOf(((TagLookupCandidate) obj).score));
            case 1:
                Integer num = ((MusicBrainzLookup.Tag) obj2).count;
                Integer valueOf = Integer.valueOf(num != null ? num.intValue() : 0);
                Integer num2 = ((MusicBrainzLookup.Tag) obj).count;
                return Okio.compareValues(valueOf, Integer.valueOf(num2 != null ? num2.intValue() : 0));
            default:
                return Okio.compareValues(Double.valueOf(((CoverCandidate) obj2).score), Double.valueOf(((CoverCandidate) obj).score));
        }
    }
}
