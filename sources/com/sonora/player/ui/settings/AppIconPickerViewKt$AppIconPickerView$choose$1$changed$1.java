package com.sonora.player.ui.settings;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.sonora.player.core.AppIcon;
import com.sonora.player.core.AppIcons;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class AppIconPickerViewKt$AppIconPickerView$choose$1$changed$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $appContext;
    public final /* synthetic */ boolean $dark;
    public final /* synthetic */ AppIcon $icon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppIconPickerViewKt$AppIconPickerView$choose$1$changed$1(Context context, AppIcon appIcon, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$appContext = context;
        this.$icon = appIcon;
        this.$dark = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppIconPickerViewKt$AppIconPickerView$choose$1$changed$1(this.$appContext, this.$icon, this.$dark, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppIconPickerViewKt$AppIconPickerView$choose$1$changed$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createFailure;
        ResultKt.throwOnFailure(obj);
        List list = AppIcons.all;
        Context context = this.$appContext;
        Intrinsics.checkNotNull(context);
        String str = this.$icon.id;
        boolean z = this.$dark;
        try {
            PackageManager packageManager = context.getPackageManager();
            String str2 = AppIcons.named(str).id;
            packageManager.setComponentEnabledSetting(AppIcons.component(context, str2, z), 1, 1);
            for (AppIcon appIcon : AppIcons.all) {
                Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.FALSE, Boolean.TRUE}).iterator();
                while (it.hasNext()) {
                    boolean booleanValue = ((Boolean) it.next()).booleanValue();
                    if (!appIcon.id.equals(str2) || booleanValue != z) {
                        ComponentName component = AppIcons.component(context, appIcon.id, booleanValue);
                        if (packageManager.getComponentEnabledSetting(component) != 2) {
                            packageManager.setComponentEnabledSetting(component, 2, 1);
                        }
                    }
                }
            }
            createFailure = Boolean.TRUE;
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        Object obj2 = Boolean.FALSE;
        if (createFailure instanceof Result.Failure) {
            createFailure = obj2;
        }
        return (Boolean) createFailure;
    }
}
