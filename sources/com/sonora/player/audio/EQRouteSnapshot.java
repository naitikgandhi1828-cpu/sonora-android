package com.sonora.player.audio;

import com.sonora.player.settings.EQBand$$serializer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class EQRouteSnapshot {
    public final List bands;
    public final boolean enabled;
    public final double preampDB;
    public final String presetName;
    public static final Companion Companion = new Companion();
    public static final KSerializer[] $childSerializers = {null, null, new ArrayListSerializer(EQBand$$serializer.INSTANCE), null};

    public final class Companion {
        public final KSerializer serializer() {
            return EQRouteSnapshot$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ EQRouteSnapshot(int i, boolean z, double d, List list, String str) {
        if (15 != (i & 15)) {
            EnumsKt.throwMissingFieldException(i, 15, EQRouteSnapshot$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.enabled = z;
        this.preampDB = d;
        this.bands = list;
        this.presetName = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EQRouteSnapshot)) {
            return false;
        }
        EQRouteSnapshot eQRouteSnapshot = (EQRouteSnapshot) obj;
        return this.enabled == eQRouteSnapshot.enabled && Double.compare(this.preampDB, eQRouteSnapshot.preampDB) == 0 && Intrinsics.areEqual(this.bands, eQRouteSnapshot.bands) && Intrinsics.areEqual(this.presetName, eQRouteSnapshot.presetName);
    }

    public final int hashCode() {
        return this.presetName.hashCode() + ((this.bands.hashCode() + ErrorCode$EnumUnboxingLocalUtility.m(this.preampDB, Boolean.hashCode(this.enabled) * 31, 31)) * 31);
    }

    public final String toString() {
        return "EQRouteSnapshot(enabled=" + this.enabled + ", preampDB=" + this.preampDB + ", bands=" + this.bands + ", presetName=" + this.presetName + ")";
    }

    public EQRouteSnapshot(boolean z, double d, List bands, String presetName) {
        Intrinsics.checkNotNullParameter(bands, "bands");
        Intrinsics.checkNotNullParameter(presetName, "presetName");
        this.enabled = z;
        this.preampDB = d;
        this.bands = bands;
        this.presetName = presetName;
    }
}
