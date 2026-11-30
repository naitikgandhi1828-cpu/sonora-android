package com.sonora.player.drive;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class DrivePlan {
    public final LinkedHashMap adopted;
    public final int alreadyHave;
    public final ArrayList jobs;

    public DrivePlan(ArrayList arrayList, LinkedHashMap linkedHashMap, int i) {
        this.jobs = arrayList;
        this.adopted = linkedHashMap;
        this.alreadyHave = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrivePlan)) {
            return false;
        }
        DrivePlan drivePlan = (DrivePlan) obj;
        return this.jobs.equals(drivePlan.jobs) && this.adopted.equals(drivePlan.adopted) && this.alreadyHave == drivePlan.alreadyHave;
    }

    public final int hashCode() {
        return Integer.hashCode(this.alreadyHave) + ((this.adopted.hashCode() + (this.jobs.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DrivePlan(jobs=" + this.jobs + ", adopted=" + this.adopted + ", alreadyHave=" + this.alreadyHave + ")";
    }
}
