package com.sonora.player.ui.browse;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Modifier;
import coil.ImageLoaders;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.FolderNode;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.player.QueueViewKt$QueueList$2$1$1$3$1$1$2$1$3;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final class BrowseViewsKt$FolderBrowserView$4 implements Function3 {
    public final /* synthetic */ TrackActions $actions;
    public final /* synthetic */ Object $folderToRemove$delegate;
    public final /* synthetic */ int $generation;
    public final /* synthetic */ Object $library;
    public final /* synthetic */ Object $live;
    public final /* synthetic */ Object $nav;
    public final /* synthetic */ PlayerController $player;
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ State $tracks$delegate;

    public BrowseViewsKt$FolderBrowserView$4(int i, MutableState mutableState, State state, PlayerController playerController, FolderNode folderNode, MediaLibrary mediaLibrary, TrackActions trackActions, Navigator navigator) {
        this.$live = folderNode;
        this.$generation = i;
        this.$nav = navigator;
        this.$player = playerController;
        this.$library = mediaLibrary;
        this.$tracks$delegate = state;
        this.$actions = trackActions;
        this.$folderToRemove$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                BoxScope SelectableScaffold = (BoxScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(SelectableScaffold, "$this$SelectableScaffold");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    composerImpl.startReplaceGroup(438479570);
                    final FolderNode folderNode = (FolderNode) this.$live;
                    boolean changedInstance = composerImpl.changedInstance(folderNode) | composerImpl.changed(this.$generation) | composerImpl.changedInstance((Navigator) this.$nav);
                    final PlayerController playerController = this.$player;
                    boolean changedInstance2 = changedInstance | composerImpl.changedInstance(playerController);
                    final MediaLibrary mediaLibrary = (MediaLibrary) this.$library;
                    boolean changedInstance3 = changedInstance2 | composerImpl.changedInstance(mediaLibrary);
                    final State state = this.$tracks$delegate;
                    boolean changed = changedInstance3 | composerImpl.changed(state) | composerImpl.changed(this.$actions);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changed || rememberedValue == Composer$Companion.Empty) {
                        final MutableState mutableState = (MutableState) this.$folderToRemove$delegate;
                        final int i = this.$generation;
                        final Navigator navigator = (Navigator) this.$nav;
                        final TrackActions trackActions = this.$actions;
                        rememberedValue = new Function1() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$FolderBrowserView$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj4;
                                Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                                FolderNode folderNode2 = folderNode;
                                List list = CollectionsKt.toList(folderNode2.children);
                                CoroutineContextKt$$ExternalSyntheticLambda0 coroutineContextKt$$ExternalSyntheticLambda0 = new CoroutineContextKt$$ExternalSyntheticLambda0(8);
                                final PlayerController playerController2 = playerController;
                                final MediaLibrary mediaLibrary2 = mediaLibrary;
                                final MutableState mutableState2 = mutableState;
                                final int i2 = i;
                                final Navigator navigator2 = navigator;
                                ListsKt.sectionItems(ThemedList, list, "Folders", null, coroutineContextKt$$ExternalSyntheticLambda0, new ComposableLambdaImpl(-693551982, new Function4() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$FolderBrowserView$4$1$1$2
                                    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                                        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v6 ??, still in use, count: 1, list:
                                          (r11v6 ?? I:java.lang.Object) from 0x0170: INVOKE (r7v1 ?? I:androidx.compose.runtime.ComposerImpl), (r11v6 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
                                        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
                                        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
                                        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
                                        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
                                        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                                        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
                                        */
                                    @Override // kotlin.jvm.functions.Function4
                                    public final java.lang.Object invoke(
                                    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                                        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v6 ??, still in use, count: 1, list:
                                          (r11v6 ?? I:java.lang.Object) from 0x0170: INVOKE (r7v1 ?? I:androidx.compose.runtime.ComposerImpl), (r11v6 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
                                        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
                                        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
                                        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
                                        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
                                        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                                        */
                                    /*  JADX ERROR: Method generation error
                                        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v0 ??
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
                                }, true));
                                State state2 = state;
                                ListsKt.sectionItems(ThemedList, (List) state2.getValue(), "Tracks", null, new CoroutineContextKt$$ExternalSyntheticLambda0(9), new ComposableLambdaImpl(-1171068026, new SearchViewKt$SearchView$4$1$1$6(trackActions, playerController2, state2, folderNode2, 2), true));
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    ListsKt.ThemedList(null, null, null, false, null, (Function1) rememberedValue, composerImpl, 0, 31);
                }
                break;
            default:
                RowScope SwipeToDeleteRow = (RowScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(SwipeToDeleteRow, "$this$SwipeToDeleteRow");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= composerImpl2.changed(SwipeToDeleteRow) ? 4 : 2;
                }
                if ((intValue2 & 19) == 18 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Track track = ((TrackEntry) this.$live).track;
                    Modifier weight = SwipeToDeleteRow.weight(Modifier.Companion.$$INSTANCE, 1.0f, true);
                    ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(1411568871, new QueueViewKt$QueueList$2$1$1$3$1$1$2$1$3((Modifier) this.$library, (Theme) this.$folderToRemove$delegate, 1), composerImpl2);
                    composerImpl2.startReplaceGroup(-1830098531);
                    final PlayerController playerController2 = this.$player;
                    boolean changedInstance4 = composerImpl2.changedInstance(playerController2);
                    final String str = (String) this.$nav;
                    boolean changed2 = changedInstance4 | composerImpl2.changed(str);
                    final State state2 = this.$tracks$delegate;
                    boolean changed3 = changed2 | composerImpl2.changed(state2);
                    final int i2 = this.$generation;
                    boolean changed4 = changed3 | composerImpl2.changed(i2);
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (changed4 || rememberedValue2 == Composer$Companion.Empty) {
                        rememberedValue2 = new Function0() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$1$1$5$1$1$2$2$1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                List list = (List) state2.getValue();
                                ImageLoaders.access$TrackListView$play(i2, playerController2, str, list);
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl2.end(false);
                    Lifecycles.BrowseTrackRow(track, this.$actions, weight, false, rememberComposableLambda, (Function0) rememberedValue2, composerImpl2, 24576, 8);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public BrowseViewsKt$FolderBrowserView$4(TrackEntry trackEntry, TrackActions trackActions, PlayerController playerController, String str, State state, int i, Modifier modifier, Theme theme) {
        this.$live = trackEntry;
        this.$actions = trackActions;
        this.$player = playerController;
        this.$nav = str;
        this.$tracks$delegate = state;
        this.$generation = i;
        this.$library = modifier;
        this.$folderToRemove$delegate = theme;
    }
}
