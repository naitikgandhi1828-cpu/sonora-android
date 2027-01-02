package com.sonora.player.ui.browse;

import androidx.compose.runtime.State;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.ThemeManager;
import kotlin.jvm.functions.Function3;

/* loaded from: classes.dex */
public final class BrowseViewsKt$LinkRow$1 implements Function3 {
    public final /* synthetic */ Object $leading;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $subtitle;
    public final /* synthetic */ Object $subtitleSize;
    public final /* synthetic */ Object $theme;
    public final /* synthetic */ Object $title;

    public BrowseViewsKt$LinkRow$1(ThemeManager themeManager, PlayerController playerController, AppSettings appSettings, Theme theme, State state) {
        this.$r8$classId = 3;
        this.$leading = themeManager;
        this.$title = playerController;
        this.$subtitle = appSettings;
        this.$theme = theme;
        this.$subtitleSize = state;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v37 ??, still in use, count: 1, list:
          (r1v37 ?? I:java.lang.Object) from 0x0134: INVOKE (r8v8 ?? I:androidx.compose.runtime.ComposerImpl), (r1v37 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v37 ??, still in use, count: 1, list:
          (r1v37 ?? I:java.lang.Object) from 0x0134: INVOKE (r8v8 ?? I:androidx.compose.runtime.ComposerImpl), (r1v37 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r31v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public /* synthetic */ BrowseViewsKt$LinkRow$1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$r8$classId = i;
        this.$leading = obj;
        this.$theme = obj2;
        this.$title = obj3;
        this.$subtitle = obj4;
        this.$subtitleSize = obj5;
    }
}
