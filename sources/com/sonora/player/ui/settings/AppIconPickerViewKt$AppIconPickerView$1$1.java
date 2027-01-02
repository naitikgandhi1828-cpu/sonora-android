package com.sonora.player.ui.settings;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.compose.runtime.MutableState;
import com.sonora.player.core.AppIcon;
import com.sonora.player.core.AppIcons;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class AppIconPickerViewKt$AppIconPickerView$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $appContext;
    public final /* synthetic */ MutableState $currentDark$delegate;
    public final /* synthetic */ MutableState $currentId$delegate;
    public final /* synthetic */ MutableState $showDark$delegate;
    public final /* synthetic */ MutableState $styleTouched$delegate;
    public int label;

    /* renamed from: com.sonora.player.ui.settings.AppIconPickerViewKt$AppIconPickerView$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Context $appContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, Continuation continuation) {
            super(2, continuation);
            this.$appContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$appContext, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResultKt.throwOnFailure(obj);
            List list = AppIcons.all;
            Context context = this.$appContext;
            Intrinsics.checkNotNull(context);
            PackageManager packageManager = context.getPackageManager();
            for (AppIcon appIcon : AppIcons.all) {
                for (Boolean bool : CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.FALSE, Boolean.TRUE})) {
                    boolean booleanValue = bool.booleanValue();
                    int componentEnabledSetting = packageManager.getComponentEnabledSetting(AppIcons.component(context, appIcon.id, booleanValue));
                    String str = appIcon.id;
                    boolean z = str.equals("03") && !booleanValue;
                    if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && z)) {
                        return new Pair(str, bool);
                    }
                }
            }
            return new Pair("03", Boolean.FALSE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppIconPickerViewKt$AppIconPickerView$1$1(Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, Continuation continuation) {
        super(2, continuation);
        this.$appContext = context;
        this.$currentId$delegate = mutableState;
        this.$currentDark$delegate = mutableState2;
        this.$styleTouched$delegate = mutableState3;
        this.$showDark$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppIconPickerViewKt$AppIconPickerView$1$1(this.$appContext, this.$currentId$delegate, this.$currentDark$delegate, this.$styleTouched$delegate, this.$showDark$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppIconPickerViewKt$AppIconPickerView$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$appContext, null);
            this.label = 1;
            obj = JobKt.withContext(defaultIoScheduler, anonymousClass1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Pair pair = (Pair) obj;
        String str = (String) pair.first;
        Boolean bool = (Boolean) pair.second;
        bool.booleanValue();
        float f = AppIconPickerViewKt.thumbnailSize;
        this.$currentId$delegate.setValue(str);
        this.$currentDark$delegate.setValue(bool);
        if (!((Boolean) this.$styleTouched$delegate.getValue()).booleanValue()) {
            this.$showDark$delegate.setValue(bool);
        }
        return Unit.INSTANCE;
    }
}
