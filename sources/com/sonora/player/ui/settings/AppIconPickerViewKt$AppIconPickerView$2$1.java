package com.sonora.player.ui.settings;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import com.sonora.player.core.AppIcon;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class AppIconPickerViewKt$AppIconPickerView$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $appContext;
    public final /* synthetic */ int $pixelSide;
    public final /* synthetic */ SnapshotStateMap $previews;
    public final /* synthetic */ MutableState $showDark$delegate;
    public int I$0;
    public Resources L$0;
    public Iterator L$1;
    public Iterator L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppIconPickerViewKt$AppIconPickerView$2$1(Context context, SnapshotStateMap snapshotStateMap, MutableState mutableState, int i, Continuation continuation) {
        super(2, continuation);
        this.$appContext = context;
        this.$previews = snapshotStateMap;
        this.$showDark$delegate = mutableState;
        this.$pixelSide = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppIconPickerViewKt$AppIconPickerView$2$1(this.$appContext, this.$previews, this.$showDark$delegate, this.$pixelSide, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppIconPickerViewKt$AppIconPickerView$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
    
        r6 = kotlinx.coroutines.Dispatchers.Default;
        r6 = kotlinx.coroutines.scheduling.DefaultIoScheduler.INSTANCE;
        r7 = new com.sonora.player.ui.settings.AppIconPickerViewKt$AppIconPickerView$2$1$image$1(r13, r5, r12.$pixelSide, null);
        r12.L$0 = r13;
        r12.L$1 = r1;
        r12.L$2 = r4;
        r12.I$0 = r5;
        r12.label = 1;
        r6 = kotlinx.coroutines.JobKt.withContext(r6, r7, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0087, code lost:
    
        if (r6 != r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0089, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008a, code lost:
    
        r6 = r13;
        r13 = r6;
        r11 = r5;
        r5 = r1;
        r1 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0035 -> B:9:0x0041). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008a -> B:5:0x0090). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Resources resources;
        Iterator it;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        SnapshotStateMap snapshotStateMap = this.$previews;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            resources = this.$appContext.getResources();
            it = AppIconFamily.all.iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = this.I$0;
            Iterator it2 = this.L$2;
            Iterator it3 = this.L$1;
            Resources resources2 = this.L$0;
            ResultKt.throwOnFailure(obj);
            AndroidImageBitmap androidImageBitmap = (AndroidImageBitmap) obj;
            if (androidImageBitmap != null) {
                snapshotStateMap.put(new Integer(i2), androidImageBitmap);
            }
            it = it3;
            resources = resources2;
            while (it2.hasNext()) {
                AppIcon appIcon = (AppIcon) it2.next();
                MutableState mutableState = this.$showDark$delegate;
                float f = AppIconPickerViewKt.thumbnailSize;
                int i3 = ((Boolean) mutableState.getValue()).booleanValue() ? appIcon.darkRes : appIcon.lightRes;
                if (!snapshotStateMap.containsKey(new Integer(i3))) {
                    break;
                }
            }
            if (it.hasNext()) {
                it2 = ((AppIconFamily) it.next()).choices.iterator();
                while (it2.hasNext()) {
                }
                if (it.hasNext()) {
                    return Unit.INSTANCE;
                }
            }
        }
    }
}
