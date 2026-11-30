package com.sonora.player.drive;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.MP4TagWriter$Item;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* loaded from: classes.dex */
public final /* synthetic */ class DriveAPI$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;
    public final /* synthetic */ String f$1;

    public /* synthetic */ DriveAPI$$ExternalSyntheticLambda3(int i, String str, String str2) {
        this.$r8$classId = i;
        this.f$0 = str;
        this.f$1 = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                HttpUrl.Builder url = (HttpUrl.Builder) obj;
                Intrinsics.checkNotNullParameter(url, "$this$url");
                url.addQueryParameter("q", this.f$0);
                url.addQueryParameter("fields", "nextPageToken,files(id,name,mimeType,size,modifiedTime,md5Checksum,shortcutDetails)");
                url.addQueryParameter("pageSize", "1000");
                url.addQueryParameter("orderBy", "folder,name");
                url.addQueryParameter("supportsAllDrives", "true");
                url.addQueryParameter("includeItemsFromAllDrives", "true");
                String str = this.f$1;
                if (str != null) {
                    url.addQueryParameter("pageToken", str);
                }
                return Unit.INSTANCE;
            default:
                MP4TagWriter$Item it = (MP4TagWriter$Item) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                String str2 = it.type;
                return Boolean.valueOf(Intrinsics.areEqual(str2, this.f$0) || Intrinsics.areEqual(str2, this.f$1));
        }
    }
}
