package com.sonora.player.ui.settings;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.sonora.player.core.AppIcon;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.common.Haptics;
import com.sonora.player.ui.common.Toasts;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class AppIconPickerViewKt$AppIconPickerView$choose$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $appContext;
    public final /* synthetic */ MutableState $currentDark$delegate;
    public final /* synthetic */ MutableState $currentId$delegate;
    public final /* synthetic */ boolean $dark;
    public final /* synthetic */ AppIcon $icon;
    public final /* synthetic */ MutableState $isChanging$delegate;
    public final /* synthetic */ MutableState $problem$delegate;
    public final /* synthetic */ AppSettings $settings;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppIconPickerViewKt$AppIconPickerView$choose$1(AppIcon appIcon, boolean z, AppSettings appSettings, Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, Continuation continuation) {
        super(2, continuation);
        this.$icon = appIcon;
        this.$dark = z;
        this.$settings = appSettings;
        this.$appContext = context;
        this.$currentId$delegate = mutableState;
        this.$currentDark$delegate = mutableState2;
        this.$problem$delegate = mutableState3;
        this.$isChanging$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppIconPickerViewKt$AppIconPickerView$choose$1(this.$icon, this.$dark, this.$settings, this.$appContext, this.$currentId$delegate, this.$currentDark$delegate, this.$problem$delegate, this.$isChanging$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppIconPickerViewKt$AppIconPickerView$choose$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        boolean z = this.$dark;
        AppIcon appIcon = this.$icon;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
            AppIconPickerViewKt$AppIconPickerView$choose$1$changed$1 appIconPickerViewKt$AppIconPickerView$choose$1$changed$1 = new AppIconPickerViewKt$AppIconPickerView$choose$1$changed$1(this.$appContext, appIcon, z, null);
            this.label = 1;
            obj = JobKt.withContext(defaultIoScheduler, appIconPickerViewKt$AppIconPickerView$choose$1$changed$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            String str = appIcon.id;
            float f = AppIconPickerViewKt.thumbnailSize;
            this.$currentId$delegate.setValue(str);
            this.$currentDark$delegate.setValue(Boolean.valueOf(z));
            String str2 = appIcon.id;
            AppSettings appSettings = this.$settings;
            KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
            appSettings.appIconId$delegate.setValue(kPropertyArr[92], str2);
            appSettings.appIconDark$delegate.setValue(kPropertyArr[93], Boolean.valueOf(z));
            Haptics.success();
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = Toasts.current$delegate;
            Toasts.show(2500L, "App icon changed to " + appIcon.name + " (" + (z ? "Dark" : "Light") + ")", "checkmark.circle.fill");
        } else {
            float f2 = AppIconPickerViewKt.thumbnailSize;
            this.$problem$delegate.setValue("Android couldn't change the icon.");
        }
        this.$isChanging$delegate.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }
}
