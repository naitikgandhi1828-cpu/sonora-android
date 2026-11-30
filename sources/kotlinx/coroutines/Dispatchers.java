package kotlinx.coroutines;

import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public abstract class Dispatchers {
    public static final DefaultScheduler Default = DefaultScheduler.INSTANCE;

    static {
        int i = Unconfined.$r8$clinit;
    }
}
