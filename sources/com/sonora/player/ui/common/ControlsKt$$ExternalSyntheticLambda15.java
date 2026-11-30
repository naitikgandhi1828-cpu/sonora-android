package com.sonora.player.ui.common;

import androidx.compose.foundation.text.KeyboardActionRunner;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.text.input.ImeAction;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PcmDecoder;
import com.sonora.player.audio.WaveformAccumulator;
import com.sonora.player.library.Track;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.player.NowPlayingMenuActions;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda5;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final /* synthetic */ class ControlsKt$$ExternalSyntheticLambda15 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ int f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ ControlsKt$$ExternalSyntheticLambda15(Object obj, int i, Object obj2, int i2) {
        this.$r8$classId = i2;
        this.f$1 = i;
        this.f$0 = obj;
        this.f$2 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SoftwareKeyboardController softwareKeyboardController;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                KeyboardActionRunner KeyboardActions = (KeyboardActionRunner) obj;
                Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
                Function0 function0 = (Function0) this.f$0;
                if (function0 != null) {
                    function0.invoke();
                }
                int i = this.f$1;
                KeyboardActions.m136defaultKeyboardActionKlQnJC8(i);
                if ((ImeAction.m541equalsimpl0(i, 3) || ImeAction.m541equalsimpl0(i, 2) || ImeAction.m541equalsimpl0(i, 4)) && (softwareKeyboardController = (SoftwareKeyboardController) this.f$2) != null) {
                    ((DelegatingSoftwareKeyboardController) softwareKeyboardController).hide();
                }
                return Unit.INSTANCE;
            case 1:
                PcmDecoder.Format format = (PcmDecoder.Format) obj;
                Intrinsics.checkNotNullParameter(format, "format");
                ((Ref$IntRef) this.f$0).element = format.channels;
                int i2 = this.f$1;
                long j = format.totalFrames;
                ((Ref$ObjectRef) this.f$2).element = new WaveformAccumulator(j, i2);
                return Boolean.valueOf(j > 0);
            case 2:
                DisposableEffectScope DisposableEffect = (DisposableEffectScope) obj;
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                final Navigator navigator = (Navigator) this.f$0;
                final SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) this.f$2;
                final int i3 = this.f$1;
                return new DisposableEffectResult() { // from class: com.sonora.player.ui.nav.NavigatorKt$NavigatorHost$2$2$invoke$lambda$5$lambda$4$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void dispose() {
                        ListBuilder.Itr itr;
                        int i4 = i3;
                        if (i4 != 0) {
                            SnapshotStateList snapshotStateList = navigator.stack;
                            if (snapshotStateList == null || !snapshotStateList.isEmpty()) {
                                ListIterator listIterator = snapshotStateList.listIterator();
                                do {
                                    itr = (ListBuilder.Itr) listIterator;
                                    if (itr.hasNext()) {
                                    }
                                } while (((Navigator.Entry) itr.next()).id != i4);
                                return;
                            }
                            saveableStateHolderImpl.removeState(Integer.valueOf(i4));
                        }
                    }
                };
            default:
                MenuBuilder submenu = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(submenu, "$this$submenu");
                int i4 = 5;
                while (-1 < i4) {
                    MenuBuilder.item$default(submenu, i4 == 0 ? "No rating" : StringsKt__StringsJVMKt.repeat("★", i4), null, false, false, this.f$1 == i4, new QueueViewKt$$ExternalSyntheticLambda5((NowPlayingMenuActions) this.f$0, (Track) this.f$2, i4, 2), 14);
                    i4--;
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ ControlsKt$$ExternalSyntheticLambda15(Function0 function0, int i, SoftwareKeyboardController softwareKeyboardController) {
        this.$r8$classId = 0;
        this.f$0 = function0;
        this.f$1 = i;
        this.f$2 = softwareKeyboardController;
    }

    public /* synthetic */ ControlsKt$$ExternalSyntheticLambda15(Ref$IntRef ref$IntRef, Ref$ObjectRef ref$ObjectRef, int i) {
        this.$r8$classId = 1;
        this.f$0 = ref$IntRef;
        this.f$2 = ref$ObjectRef;
        this.f$1 = i;
    }
}
