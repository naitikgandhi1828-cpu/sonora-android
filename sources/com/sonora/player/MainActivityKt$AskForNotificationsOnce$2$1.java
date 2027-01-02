package com.sonora.player;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.activity.compose.ManagedActivityResultLauncher;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MainActivityKt$AskForNotificationsOnce$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ boolean $isPlaying;
    public final /* synthetic */ ManagedActivityResultLauncher $launcher;
    public /* synthetic */ Object L$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$AskForNotificationsOnce$2$1(boolean z, Context context, ManagedActivityResultLauncher managedActivityResultLauncher, Continuation continuation) {
        super(2, continuation);
        this.$isPlaying = z;
        this.$context = context;
        this.$launcher = managedActivityResultLauncher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MainActivityKt$AskForNotificationsOnce$2$1 mainActivityKt$AskForNotificationsOnce$2$1 = new MainActivityKt$AskForNotificationsOnce$2$1(this.$isPlaying, this.$context, this.$launcher, continuation);
        mainActivityKt$AskForNotificationsOnce$2$1.L$0 = obj;
        return mainActivityKt$AskForNotificationsOnce$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MainActivityKt$AskForNotificationsOnce$2$1 mainActivityKt$AskForNotificationsOnce$2$1 = (MainActivityKt$AskForNotificationsOnce$2$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        mainActivityKt$AskForNotificationsOnce$2$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        Unit unit = Unit.INSTANCE;
        if (!this.$isPlaying) {
            return unit;
        }
        Context context = this.$context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("browse_shell", 0);
        if (sharedPreferences.getBoolean("askedForNotifications", false)) {
            return unit;
        }
        sharedPreferences.edit().putBoolean("askedForNotifications", true).apply();
        if (context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            try {
                this.$launcher.launch("android.permission.POST_NOTIFICATIONS");
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
        return unit;
    }
}
