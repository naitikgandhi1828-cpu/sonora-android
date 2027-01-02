package androidx.media3.session.legacy;

import android.os.Bundle;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import androidx.compose.ui.draw.DrawResult;
import androidx.media3.session.legacy.MediaBrowserServiceCompat;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2 extends MediaBrowserServiceCompat.Result {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ DrawResult val$resultWrapper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2(String str, DrawResult drawResult, int i) {
        super(str);
        this.$r8$classId = i;
        this.val$resultWrapper = drawResult;
    }

    @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat.Result
    public final void detach() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((MediaBrowserService.Result) this.val$resultWrapper.block).detach();
                break;
            case 1:
                ((MediaBrowserService.Result) this.val$resultWrapper.block).detach();
                break;
            default:
                ((MediaBrowserService.Result) this.val$resultWrapper.block).detach();
                break;
        }
    }

    @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat.Result
    public final void onResultSent(Object obj) {
        ArrayList arrayList;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                List<MediaBrowserCompat$MediaItem> list = (List) obj;
                if (list == null) {
                    arrayList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    for (MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem : list) {
                        Parcel obtain = Parcel.obtain();
                        mediaBrowserCompat$MediaItem.writeToParcel(obtain, 0);
                        arrayList2.add(obtain);
                    }
                    arrayList = arrayList2;
                }
                this.val$resultWrapper.sendResult(arrayList);
                break;
            case 1:
                MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem2 = (MediaBrowserCompat$MediaItem) obj;
                DrawResult drawResult = this.val$resultWrapper;
                if (mediaBrowserCompat$MediaItem2 == null) {
                    drawResult.sendResult(null);
                    break;
                } else {
                    Parcel obtain2 = Parcel.obtain();
                    mediaBrowserCompat$MediaItem2.writeToParcel(obtain2, 0);
                    drawResult.sendResult(obtain2);
                    break;
                }
            default:
                List<MediaBrowserCompat$MediaItem> list2 = (List) obj;
                DrawResult drawResult2 = this.val$resultWrapper;
                if (list2 == null) {
                    drawResult2.sendResult(null);
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList(list2.size());
                    for (MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem3 : list2) {
                        Parcel obtain3 = Parcel.obtain();
                        mediaBrowserCompat$MediaItem3.writeToParcel(obtain3, 0);
                        arrayList3.add(obtain3);
                    }
                    drawResult2.sendResult(arrayList3);
                    break;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2(MediaBrowserServiceCompat.MediaBrowserServiceImplApi28 mediaBrowserServiceImplApi28, String str, DrawResult drawResult, Bundle bundle) {
        super(str);
        this.$r8$classId = 2;
        this.val$resultWrapper = drawResult;
    }
}
