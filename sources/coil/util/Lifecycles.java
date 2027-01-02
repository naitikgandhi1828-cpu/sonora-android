package coil.util;

import android.content.Context;
import android.os.BatteryManager;
import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoaders;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.memory.RealStrongMemoryCache;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.signin.zaa;
import com.sonora.player.App;
import com.sonora.player.MainActivity$$ExternalSyntheticLambda1;
import com.sonora.player.MainActivityKt$$ExternalSyntheticLambda0;
import com.sonora.player.audio.PcmDecoder;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.PlayerController$$ExternalSyntheticLambda0;
import com.sonora.player.audio.PlayerController$$ExternalSyntheticLambda1;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.browse.RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1;
import com.sonora.player.ui.browse.SongDeleteRequest;
import com.sonora.player.ui.browse.SongSelection;
import com.sonora.player.ui.browse.TrackActions;
import com.sonora.player.ui.browse.TrackActionsKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.MenusKt$MenuEntries$1$1;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.ThemeManager;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.player.SeekSectionKt$$ExternalSyntheticLambda6;
import com.sonora.player.ui.player.SeekSectionKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.player.SeekSectionKt$WaveformSeek$1$1;
import com.sonora.player.ui.player.Waveform;
import com.sonora.player.ui.tags.TagEditTarget;
import com.sonora.player.ui.tags.TagsEntryKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.visual.DriftClock;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.CoroutineContext$plus$1;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.ClosedDoubleRange;
import kotlin.text.Charsets;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Protocol;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Buffer;
import okio.ByteString;

/* renamed from: coil.util.-Lifecycles, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class Lifecycles {
    public final /* synthetic */ int $r8$classId = 12;

    public static final void AmbientGlowView(final List list, final boolean z, final boolean z2, final Modifier modifier, ComposerImpl composerImpl, final int i) {
        int i2;
        composerImpl.startRestartGroup(-898441075);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(modifier) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            if (list.isEmpty()) {
                RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    final int i3 = 0;
                    endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.visual.AmbientGlowViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i3) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    ((Integer) obj2).getClass();
                                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                                    List list2 = list;
                                    boolean z3 = z2;
                                    Modifier modifier2 = modifier;
                                    Lifecycles.AmbientGlowView(list2, z, z3, modifier2, (ComposerImpl) obj, updateChangedFlags);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i | 1);
                                    List list3 = list;
                                    boolean z4 = z2;
                                    Modifier modifier3 = modifier;
                                    Lifecycles.AmbientGlowView(list3, z, z4, modifier3, (ComposerImpl) obj, updateChangedFlags2);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            final float f = z2 ? 0.55f : 0.42f;
            boolean z3 = z && !SonoraThemeKt.rememberReduceMotion(composerImpl);
            composerImpl.startReplaceGroup(-1697787017);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = new DriftClock();
                composerImpl.updateRememberedValue(rememberedValue);
            }
            final DriftClock driftClock = (DriftClock) rememberedValue;
            composerImpl.end(false);
            if (!z3) {
                driftClock.lastTick = Double.NaN;
            }
            composerImpl.startReplaceGroup(-1697782770);
            boolean changedInstance = composerImpl.changedInstance(driftClock);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == obj) {
                rememberedValue2 = new DiskLruCache$$ExternalSyntheticLambda0(22, driftClock);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            ComponentsKt.TickWhileVisible(24, 48, composerImpl, (Function1) rememberedValue2, z3);
            TweenSpec tween$default = AnimatableKt.tween$default(900, 0, null, 6);
            final State m17animateColorAsStateeuL9pac = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(((Color) list.get(0)).value, tween$default, "glow0", composerImpl, 432, 8);
            final State m17animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(((Color) list.get(1 % list.size())).value, tween$default, "glow1", composerImpl, 432, 8);
            final State m17animateColorAsStateeuL9pac3 = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(((Color) list.get(2 % list.size())).value, tween$default, "glow2", composerImpl, 432, 8);
            Modifier clipToBounds = ClipKt.clipToBounds(modifier);
            composerImpl.startReplaceGroup(-1697760396);
            boolean changedInstance2 = composerImpl.changedInstance(driftClock) | composerImpl.changed(m17animateColorAsStateeuL9pac) | composerImpl.changed(m17animateColorAsStateeuL9pac2) | composerImpl.changed(m17animateColorAsStateeuL9pac3) | composerImpl.changed(f);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue3 == obj) {
                Object obj2 = new Function1() { // from class: com.sonora.player.ui.visual.AmbientGlowViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        boolean z4;
                        int i4;
                        long Color;
                        long Color2;
                        long Color3;
                        AmbientGlowViewKt$$ExternalSyntheticLambda2 ambientGlowViewKt$$ExternalSyntheticLambda2 = this;
                        DrawScope Canvas = (DrawScope) obj3;
                        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                        float m294getWidthimpl = Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc());
                        float m292getHeightimpl = Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc());
                        if (m294getWidthimpl > 0.0f && m292getHeightimpl > 0.0f) {
                            double doubleValue = DriftClock.this.seconds.getDoubleValue();
                            float max = Math.max(m294getWidthimpl, m292getHeightimpl) * 0.95f;
                            int i5 = 0;
                            while (i5 < 3) {
                                long j = ((Color) (i5 != 0 ? i5 != 1 ? m17animateColorAsStateeuL9pac3 : m17animateColorAsStateeuL9pac2 : m17animateColorAsStateeuL9pac).getValue()).value;
                                long j2 = AmbientGlowMotion.anchors[i5].packedValue;
                                float m281getXimpl = Offset.m281getXimpl(j2);
                                float f2 = i5 % 2 == 0 ? 0.2f : -0.2f;
                                float f3 = 2;
                                DrawScope drawScope = Canvas;
                                double[] dArr = AmbientGlowMotion.periodsX;
                                float backAndForth = ((AmbientGlowMotion.backAndForth(doubleValue, dArr[i5 % dArr.length]) * f2 * f3) + (-f2) + m281getXimpl) * m294getWidthimpl;
                                float m282getYimpl = Offset.m282getYimpl(j2);
                                float f4 = i5 == 1 ? -0.1f : 0.1f;
                                double[] dArr2 = AmbientGlowMotion.periodsY;
                                float f5 = m294getWidthimpl;
                                long Offset = TsUtil.Offset(backAndForth, ((AmbientGlowMotion.backAndForth(doubleValue, dArr2[i5 % dArr2.length]) * f4 * f3) + (-f4) + m282getYimpl) * m292getHeightimpl);
                                int i6 = i5 + 1;
                                float backAndForth2 = ((AmbientGlowMotion.backAndForth(doubleValue, dArr2[i6 % dArr2.length]) * 0.18f) + 0.92f) * (max / f3);
                                if (backAndForth2 > 0.0f) {
                                    Float valueOf = Float.valueOf(0.0f);
                                    float f6 = f;
                                    i4 = i6;
                                    Color = ColorKt.Color(Color.m319getRedimpl(j), Color.m318getGreenimpl(j), Color.m316getBlueimpl(j), f6, Color.m317getColorSpaceimpl(j));
                                    Pair pair = new Pair(valueOf, new Color(Color));
                                    Float valueOf2 = Float.valueOf(0.45f);
                                    Color2 = ColorKt.Color(Color.m319getRedimpl(j), Color.m318getGreenimpl(j), Color.m316getBlueimpl(j), f6 * 0.45f, Color.m317getColorSpaceimpl(j));
                                    Pair pair2 = new Pair(valueOf2, new Color(Color2));
                                    Float valueOf3 = Float.valueOf(1.0f);
                                    z4 = false;
                                    Color3 = ColorKt.Color(Color.m319getRedimpl(j), Color.m318getGreenimpl(j), Color.m316getBlueimpl(j), 0.0f, Color.m317getColorSpaceimpl(j));
                                    DrawScope.m378drawCircleV9BoPsw$default(drawScope, Lock.m8radialGradientP_VxKs$default(new Pair[]{pair, pair2, new Pair(valueOf3, new Color(Color3))}, Offset, backAndForth2), backAndForth2, Offset, null, 120);
                                } else {
                                    z4 = false;
                                    i4 = i6;
                                }
                                ambientGlowViewKt$$ExternalSyntheticLambda2 = this;
                                i5 = i4;
                                Canvas = drawScope;
                                m294getWidthimpl = f5;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(obj2);
                rememberedValue3 = obj2;
            }
            composerImpl.end(false);
            ImageKt.Canvas(clipToBounds, (Function1) rememberedValue3, composerImpl, 0);
        }
        RecomposeScopeImpl endRestartGroup2 = composerImpl.endRestartGroup();
        if (endRestartGroup2 != null) {
            final int i4 = 1;
            endRestartGroup2.block = new Function2() { // from class: com.sonora.player.ui.visual.AmbientGlowViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj22) {
                    switch (i4) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            ((Integer) obj22).getClass();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                            List list2 = list;
                            boolean z32 = z2;
                            Modifier modifier2 = modifier;
                            Lifecycles.AmbientGlowView(list2, z, z32, modifier2, (ComposerImpl) obj3, updateChangedFlags);
                            break;
                        default:
                            ((Integer) obj22).getClass();
                            int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i | 1);
                            List list3 = list;
                            boolean z4 = z2;
                            Modifier modifier3 = modifier;
                            Lifecycles.AmbientGlowView(list3, z, z4, modifier3, (ComposerImpl) obj3, updateChangedFlags2);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ec A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0240 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BrowseTrackRow(final Track track, final TrackActions actions, Modifier modifier, boolean z, Function2 function2, final Function0 onClick, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        Function2 function22;
        Modifier modifier3;
        boolean z3;
        Function2 function23;
        boolean changed;
        Object rememberedValue;
        State state;
        boolean changed2;
        Object rememberedValue2;
        State state2;
        SongSelection songSelection;
        boolean z4;
        Object rememberedValue3;
        final Modifier modifier4;
        final boolean z5;
        final Function2 function24;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        composerImpl.startRestartGroup(-1501326416);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(track) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(actions) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                z2 = z;
                i3 |= composerImpl.changed(z2) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    function22 = function2;
                    i3 |= composerImpl.changedInstance(function22) ? 16384 : 8192;
                    if ((196608 & i) == 0) {
                        i3 |= composerImpl.changedInstance(onClick) ? 131072 : 65536;
                    }
                    if ((74899 & i3) == 74898 || !composerImpl.getSkipping()) {
                        modifier3 = i6 == 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                        z3 = i4 == 0 ? false : z2;
                        function23 = i5 == 0 ? null : function22;
                        PlayerController player = App.getPlayer();
                        composerImpl.startReplaceGroup(1145833832);
                        Object obj = track.id;
                        changed = composerImpl.changed(obj);
                        rememberedValue = composerImpl.rememberedValue();
                        Object obj2 = Composer$Companion.Empty;
                        if (!changed || rememberedValue == obj2) {
                            rememberedValue = AnchoredGroupPath.derivedStateOf(new PlayerController$$ExternalSyntheticLambda1(player, track, 3));
                            composerImpl.updateRememberedValue(rememberedValue);
                        }
                        state = (State) rememberedValue;
                        composerImpl.end(false);
                        composerImpl.startReplaceGroup(1145837020);
                        changed2 = composerImpl.changed(obj);
                        rememberedValue2 = composerImpl.rememberedValue();
                        if (!changed2 || rememberedValue2 == obj2) {
                            rememberedValue2 = AnchoredGroupPath.derivedStateOf(new PlayerController$$ExternalSyntheticLambda1(player, track, 4));
                            composerImpl.updateRememberedValue(rememberedValue2);
                        }
                        state2 = (State) rememberedValue2;
                        composerImpl.end(false);
                        composerImpl.startReplaceGroup(1145841965);
                        songSelection = actions.selection;
                        if (songSelection == null && ((Boolean) songSelection.active$delegate.getValue()).booleanValue()) {
                            composerImpl.startReplaceGroup(1145846190);
                            boolean changed3 = composerImpl.changed(obj) | composerImpl.changed(songSelection);
                            Object rememberedValue4 = composerImpl.rememberedValue();
                            if (changed3 || rememberedValue4 == obj2) {
                                rememberedValue4 = AnchoredGroupPath.derivedStateOf(new TrackActionsKt$$ExternalSyntheticLambda8(songSelection, track, 0));
                                composerImpl.updateRememberedValue(rememberedValue4);
                            }
                            composerImpl.end(false);
                            boolean booleanValue = ((Boolean) state.getValue()).booleanValue();
                            boolean booleanValue2 = ((Boolean) state2.getValue()).booleanValue();
                            ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(-1963517423, new MenusKt$MenuEntries$1$1(1, (State) rememberedValue4), composerImpl);
                            composerImpl.startReplaceGroup(1145857433);
                            int i7 = i3 & 14;
                            boolean changed4 = composerImpl.changed(songSelection) | (i7 == 4);
                            Object rememberedValue5 = composerImpl.rememberedValue();
                            if (changed4 || rememberedValue5 == obj2) {
                                rememberedValue5 = new TrackActionsKt$$ExternalSyntheticLambda8(songSelection, track, 2);
                                composerImpl.updateRememberedValue(rememberedValue5);
                            }
                            composerImpl.end(false);
                            ComponentsKt.TrackRow(track, modifier3, false, z3, booleanValue, booleanValue2, false, null, rememberComposableLambda, null, null, (Function0) rememberedValue5, composerImpl, 100663296 | i7 | ((i3 >> 3) & 112) | (i3 & 7168), 0, 1732);
                            composerImpl.end(false);
                            RecomposeScopeImpl endRestartGroup2 = composerImpl.endRestartGroup();
                            if (endRestartGroup2 != null) {
                                final int i8 = 0;
                                final Modifier modifier5 = modifier3;
                                final boolean z6 = z3;
                                final Function2 function25 = function23;
                                endRestartGroup2.block = new Function2() { // from class: com.sonora.player.ui.browse.TrackActionsKt$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj3, Object obj4) {
                                        switch (i8) {
                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                ((Integer) obj4).getClass();
                                                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                                                Function0 function0 = onClick;
                                                Lifecycles.BrowseTrackRow(track, actions, modifier5, z6, function25, function0, (ComposerImpl) obj3, updateChangedFlags, i2);
                                                break;
                                            default:
                                                ((Integer) obj4).getClass();
                                                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i | 1);
                                                Function0 function02 = onClick;
                                                Lifecycles.BrowseTrackRow(track, actions, modifier5, z6, function25, function02, (ComposerImpl) obj3, updateChangedFlags2, i2);
                                                break;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        composerImpl.end(false);
                        boolean booleanValue3 = ((Boolean) state.getValue()).booleanValue();
                        boolean booleanValue4 = ((Boolean) state2.getValue()).booleanValue();
                        composerImpl.startReplaceGroup(1145866335);
                        int i9 = i3 & 14;
                        z4 = (i9 != 4) | ((i3 & 112) == 32);
                        rememberedValue3 = composerImpl.rememberedValue();
                        if (!z4 || rememberedValue3 == obj2) {
                            rememberedValue3 = new QueueModel$$ExternalSyntheticLambda2(track, 7, actions);
                            composerImpl.updateRememberedValue(rememberedValue3);
                        }
                        composerImpl.end(false);
                        ComponentsKt.TrackRow(track, modifier3, false, z3, booleanValue3, booleanValue4, false, null, function23, (Function1) rememberedValue3, null, onClick, composerImpl, ((i3 >> 3) & 112) | i9 | (i3 & 7168) | ((i3 << 12) & 234881024), (i3 >> 12) & 112, 1220);
                        modifier4 = modifier3;
                        z5 = z3;
                        function24 = function23;
                    } else {
                        composerImpl.skipToGroupEnd();
                        modifier4 = modifier2;
                        z5 = z2;
                        function24 = function22;
                    }
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                        final int i10 = 1;
                        endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.browse.TrackActionsKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                switch (i10) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        ((Integer) obj4).getClass();
                                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                                        Function0 function0 = onClick;
                                        Lifecycles.BrowseTrackRow(track, actions, modifier4, z5, function24, function0, (ComposerImpl) obj3, updateChangedFlags, i2);
                                        break;
                                    default:
                                        ((Integer) obj4).getClass();
                                        int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i | 1);
                                        Function0 function02 = onClick;
                                        Lifecycles.BrowseTrackRow(track, actions, modifier4, z5, function24, function02, (ComposerImpl) obj3, updateChangedFlags2, i2);
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        return;
                    }
                    return;
                }
                function22 = function2;
                if ((196608 & i) == 0) {
                }
                if ((74899 & i3) == 74898) {
                }
                if (i6 == 0) {
                }
                if (i4 == 0) {
                }
                if (i5 == 0) {
                }
                PlayerController player2 = App.getPlayer();
                composerImpl.startReplaceGroup(1145833832);
                Object obj3 = track.id;
                changed = composerImpl.changed(obj3);
                rememberedValue = composerImpl.rememberedValue();
                Object obj22 = Composer$Companion.Empty;
                if (!changed) {
                }
                rememberedValue = AnchoredGroupPath.derivedStateOf(new PlayerController$$ExternalSyntheticLambda1(player2, track, 3));
                composerImpl.updateRememberedValue(rememberedValue);
                state = (State) rememberedValue;
                composerImpl.end(false);
                composerImpl.startReplaceGroup(1145837020);
                changed2 = composerImpl.changed(obj3);
                rememberedValue2 = composerImpl.rememberedValue();
                if (!changed2) {
                }
                rememberedValue2 = AnchoredGroupPath.derivedStateOf(new PlayerController$$ExternalSyntheticLambda1(player2, track, 4));
                composerImpl.updateRememberedValue(rememberedValue2);
                state2 = (State) rememberedValue2;
                composerImpl.end(false);
                composerImpl.startReplaceGroup(1145841965);
                songSelection = actions.selection;
                if (songSelection == null) {
                }
                composerImpl.end(false);
                boolean booleanValue32 = ((Boolean) state.getValue()).booleanValue();
                boolean booleanValue42 = ((Boolean) state2.getValue()).booleanValue();
                composerImpl.startReplaceGroup(1145866335);
                int i92 = i3 & 14;
                z4 = (i92 != 4) | ((i3 & 112) == 32);
                rememberedValue3 = composerImpl.rememberedValue();
                if (!z4) {
                }
                rememberedValue3 = new QueueModel$$ExternalSyntheticLambda2(track, 7, actions);
                composerImpl.updateRememberedValue(rememberedValue3);
                composerImpl.end(false);
                ComponentsKt.TrackRow(track, modifier3, false, z3, booleanValue32, booleanValue42, false, null, function23, (Function1) rememberedValue3, null, onClick, composerImpl, ((i3 >> 3) & 112) | i92 | (i3 & 7168) | ((i3 << 12) & 234881024), (i3 >> 12) & 112, 1220);
                modifier4 = modifier3;
                z5 = z3;
                function24 = function23;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            z2 = z;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            function22 = function2;
            if ((196608 & i) == 0) {
            }
            if ((74899 & i3) == 74898) {
            }
            if (i6 == 0) {
            }
            if (i4 == 0) {
            }
            if (i5 == 0) {
            }
            PlayerController player22 = App.getPlayer();
            composerImpl.startReplaceGroup(1145833832);
            Object obj32 = track.id;
            changed = composerImpl.changed(obj32);
            rememberedValue = composerImpl.rememberedValue();
            Object obj222 = Composer$Companion.Empty;
            if (!changed) {
            }
            rememberedValue = AnchoredGroupPath.derivedStateOf(new PlayerController$$ExternalSyntheticLambda1(player22, track, 3));
            composerImpl.updateRememberedValue(rememberedValue);
            state = (State) rememberedValue;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(1145837020);
            changed2 = composerImpl.changed(obj32);
            rememberedValue2 = composerImpl.rememberedValue();
            if (!changed2) {
            }
            rememberedValue2 = AnchoredGroupPath.derivedStateOf(new PlayerController$$ExternalSyntheticLambda1(player22, track, 4));
            composerImpl.updateRememberedValue(rememberedValue2);
            state2 = (State) rememberedValue2;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(1145841965);
            songSelection = actions.selection;
            if (songSelection == null) {
            }
            composerImpl.end(false);
            boolean booleanValue322 = ((Boolean) state.getValue()).booleanValue();
            boolean booleanValue422 = ((Boolean) state2.getValue()).booleanValue();
            composerImpl.startReplaceGroup(1145866335);
            int i922 = i3 & 14;
            z4 = (i922 != 4) | ((i3 & 112) == 32);
            rememberedValue3 = composerImpl.rememberedValue();
            if (!z4) {
            }
            rememberedValue3 = new QueueModel$$ExternalSyntheticLambda2(track, 7, actions);
            composerImpl.updateRememberedValue(rememberedValue3);
            composerImpl.end(false);
            ComponentsKt.TrackRow(track, modifier3, false, z3, booleanValue322, booleanValue422, false, null, function23, (Function1) rememberedValue3, null, onClick, composerImpl, ((i3 >> 3) & 112) | i922 | (i3 & 7168) | ((i3 << 12) & 234881024), (i3 >> 12) & 112, 1220);
            modifier4 = modifier3;
            z5 = z3;
            function24 = function23;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z2 = z;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        function22 = function2;
        if ((196608 & i) == 0) {
        }
        if ((74899 & i3) == 74898) {
        }
        if (i6 == 0) {
        }
        if (i4 == 0) {
        }
        if (i5 == 0) {
        }
        PlayerController player222 = App.getPlayer();
        composerImpl.startReplaceGroup(1145833832);
        Object obj322 = track.id;
        changed = composerImpl.changed(obj322);
        rememberedValue = composerImpl.rememberedValue();
        Object obj2222 = Composer$Companion.Empty;
        if (!changed) {
        }
        rememberedValue = AnchoredGroupPath.derivedStateOf(new PlayerController$$ExternalSyntheticLambda1(player222, track, 3));
        composerImpl.updateRememberedValue(rememberedValue);
        state = (State) rememberedValue;
        composerImpl.end(false);
        composerImpl.startReplaceGroup(1145837020);
        changed2 = composerImpl.changed(obj322);
        rememberedValue2 = composerImpl.rememberedValue();
        if (!changed2) {
        }
        rememberedValue2 = AnchoredGroupPath.derivedStateOf(new PlayerController$$ExternalSyntheticLambda1(player222, track, 4));
        composerImpl.updateRememberedValue(rememberedValue2);
        state2 = (State) rememberedValue2;
        composerImpl.end(false);
        composerImpl.startReplaceGroup(1145841965);
        songSelection = actions.selection;
        if (songSelection == null) {
        }
        composerImpl.end(false);
        boolean booleanValue3222 = ((Boolean) state.getValue()).booleanValue();
        boolean booleanValue4222 = ((Boolean) state2.getValue()).booleanValue();
        composerImpl.startReplaceGroup(1145866335);
        int i9222 = i3 & 14;
        z4 = (i9222 != 4) | ((i3 & 112) == 32);
        rememberedValue3 = composerImpl.rememberedValue();
        if (!z4) {
        }
        rememberedValue3 = new QueueModel$$ExternalSyntheticLambda2(track, 7, actions);
        composerImpl.updateRememberedValue(rememberedValue3);
        composerImpl.end(false);
        ComponentsKt.TrackRow(track, modifier3, false, z3, booleanValue3222, booleanValue4222, false, null, function23, (Function1) rememberedValue3, null, onClick, composerImpl, ((i3 >> 3) & 112) | i9222 | (i3 & 7168) | ((i3 << 12) & 234881024), (i3 >> 12) & 112, 1220);
        modifier4 = modifier3;
        z5 = z3;
        function24 = function23;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void GoogleDriveView(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(787990658);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            ImageLoaders.GoogleDriveScreen(0, composerImpl);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 19);
        }
    }

    public static final void SeekSection(Track track, Modifier modifier, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(2037118891);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(track) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            modifier = Modifier.Companion.$$INSTANCE;
            AppSettings settings = App.getSettings();
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(4), Alignment.Companion.Start, composerImpl, 6);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, fillElement);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            if (((Boolean) settings.showWaveformSeekBar$delegate.getValue(AppSettings.$$delegatedProperties[86])).booleanValue()) {
                composerImpl.startReplaceGroup(-1435213130);
                WaveformSeek(track, composerImpl, i3 & 14);
                composerImpl.end(false);
            } else {
                composerImpl.startReplaceGroup(-1435164739);
                SliderSeek(0, composerImpl);
                composerImpl.end(false);
            }
            TimeLabels(0, composerImpl);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(track, modifier, i, 11);
        }
    }

    public static final void SliderSeek(int i, ComposerImpl composerImpl) {
        Double d;
        composerImpl.startRestartGroup(66594699);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            final PlayerController player = App.getPlayer();
            ThemeManager themeManager = (ThemeManager) composerImpl.consume(SonoraThemeKt.LocalThemeManager);
            RealStrongMemoryCache realStrongMemoryCache = player.clock;
            double doubleValue = ((ParcelableSnapshotMutableDoubleState) realStrongMemoryCache.weakMemoryCache).getDoubleValue();
            ((ParcelableSnapshotMutableDoubleState) realStrongMemoryCache.cache).getDoubleValue();
            double elapsed = player.elapsed(doubleValue);
            double trackStart = player.getTrackStart() + 0.01d;
            Track currentTrack = player.getCurrentTrack();
            double max = Math.max(Math.max(trackStart, (currentTrack == null || (d = currentTrack.cueEnd) == null) ? player.duration : d.doubleValue()) - player.getTrackStart(), 0.01d);
            composerImpl.startReplaceGroup(-440545082);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            Object obj2 = rememberedValue;
            if (rememberedValue == obj) {
                boolean[] zArr = {false};
                composerImpl.updateRememberedValue(zArr);
                obj2 = zArr;
            }
            final boolean[] zArr2 = (boolean[]) obj2;
            composerImpl.end(false);
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceGroup(-440538894);
            boolean changedInstance = composerImpl.changedInstance(zArr2) | composerImpl.changedInstance(player);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == obj) {
                final int i2 = 0;
                rememberedValue2 = new Function1() { // from class: com.sonora.player.ui.player.SeekSectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        switch (i2) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                DisposableEffectScope DisposableEffect = (DisposableEffectScope) obj3;
                                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(zArr2, 13, player);
                            default:
                                boolean booleanValue = ((Boolean) obj3).booleanValue();
                                zArr2[0] = booleanValue;
                                PlayerController playerController = player;
                                if (booleanValue) {
                                    playerController.isScrubbing = true;
                                } else {
                                    double d2 = playerController.position;
                                    playerController.isScrubbing = false;
                                    playerController.seek(d2);
                                }
                                return Unit.INSTANCE;
                        }
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            AnchoredGroupPath.DisposableEffect(unit, (Function1) rememberedValue2, composerImpl);
            double min = Math.min(elapsed, max);
            composerImpl.startReplaceGroup(-440530861);
            boolean changedInstance2 = composerImpl.changedInstance(player);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue3 == obj) {
                rememberedValue3 = new PlayerController$$ExternalSyntheticLambda0(player, 16);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            Function1 function1 = (Function1) rememberedValue3;
            composerImpl.end(false);
            ClosedDoubleRange closedDoubleRange = new ClosedDoubleRange(0.0d, max);
            Modifier m97height3ABfNKs = SizeKt.m97height3ABfNKs(SizeKt.FillWholeMaxWidth, 52);
            long m698getPlayerAccent0d7_KjU = themeManager.m698getPlayerAccent0d7_KjU();
            composerImpl.startReplaceGroup(-440524395);
            boolean changedInstance3 = composerImpl.changedInstance(zArr2) | composerImpl.changedInstance(player);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue4 == obj) {
                final int i3 = 1;
                rememberedValue4 = new Function1() { // from class: com.sonora.player.ui.player.SeekSectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        switch (i3) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                DisposableEffectScope DisposableEffect = (DisposableEffectScope) obj3;
                                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(zArr2, 13, player);
                            default:
                                boolean booleanValue = ((Boolean) obj3).booleanValue();
                                zArr2[0] = booleanValue;
                                PlayerController playerController = player;
                                if (booleanValue) {
                                    playerController.isScrubbing = true;
                                } else {
                                    double d2 = playerController.position;
                                    playerController.isScrubbing = false;
                                    playerController.seek(d2);
                                }
                                return Unit.INSTANCE;
                        }
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            DurationKt.m734ThemedSlider3csKH6Y(min, function1, closedDoubleRange, m97height3ABfNKs, 0.0d, false, m698getPlayerAccent0d7_KjU, (Function1) rememberedValue4, composerImpl, 3072, 48);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 9);
        }
    }

    public static final void TimeLabels(int i, ComposerImpl composerImpl) {
        Double d;
        composerImpl.startRestartGroup(-552624130);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            RealStrongMemoryCache realStrongMemoryCache = player.clock;
            ((ParcelableSnapshotMutableDoubleState) realStrongMemoryCache.cache).getDoubleValue();
            double elapsed = player.elapsed(((ParcelableSnapshotMutableDoubleState) realStrongMemoryCache.weakMemoryCache).getDoubleValue());
            double trackStart = player.getTrackStart() + 0.01d;
            Track currentTrack = player.getCurrentTrack();
            double max = Math.max(trackStart, (currentTrack == null || (d = currentTrack.cueEnd) == null) ? player.duration : d.doubleValue()) - player.getTrackStart();
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.SpaceBetween, Alignment.Companion.Top, composerImpl, 6);
            int i2 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, fillElement);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i2))) {
                Scale$$ExternalSyntheticOutline0.m(i2, composerImpl, i2, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            TextKt.m227Text4IGK_g(getTimecode(elapsed), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(11, null, true, composerImpl, 2), composerImpl, 0, 3072, 57338);
            TextKt.m227Text4IGK_g("-".concat(getTimecode(Math.max(0.0d, max - elapsed))), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(11, null, true, composerImpl, 2), composerImpl, 0, 3072, 57338);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 8);
        }
    }

    public static final void TrackActionsHost(final TrackActions actions, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(actions, "actions");
        composerImpl.startRestartGroup(697296780);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(actions) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            SongDeleteRequest songDeleteRequest = (SongDeleteRequest) actions.deleteRequest$delegate.getValue();
            composerImpl.startReplaceGroup(807152540);
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (z || rememberedValue == neverEqualPolicy) {
                final int i4 = 0;
                rememberedValue = new Function0() { // from class: com.sonora.player.ui.browse.TrackActionsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i4) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                actions.deleteRequest$delegate.setValue(null);
                                break;
                            case 1:
                                actions.infoTrack$delegate.setValue(null);
                                break;
                            default:
                                actions.editTarget$delegate.setValue(null);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            zaa.DeleteSongDialog(songDeleteRequest, (Function0) rememberedValue, null, composerImpl, 0, 4);
            Track track = (Track) actions.infoTrack$delegate.getValue();
            composerImpl.startReplaceGroup(807154572);
            if (track != null) {
                Track track2 = App.getLibrary().track(track.id);
                if (track2 != null) {
                    track = track2;
                }
                composerImpl.startReplaceGroup(-1522592681);
                boolean z2 = i3 == 4;
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (z2 || rememberedValue2 == neverEqualPolicy) {
                    final int i5 = 1;
                    rememberedValue2 = new Function0() { // from class: com.sonora.player.ui.browse.TrackActionsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i5) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    actions.deleteRequest$delegate.setValue(null);
                                    break;
                                case 1:
                                    actions.infoTrack$delegate.setValue(null);
                                    break;
                                default:
                                    actions.editTarget$delegate.setValue(null);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                composerImpl.end(false);
                Collections.TrackInfoSheet(track, (Function0) rememberedValue2, composerImpl, 0);
            }
            composerImpl.end(false);
            TagEditTarget tagEditTarget = (TagEditTarget) actions.editTarget$delegate.getValue();
            if (tagEditTarget != null) {
                composerImpl.startReplaceGroup(-1522588872);
                boolean z3 = i3 == 4;
                Object rememberedValue3 = composerImpl.rememberedValue();
                if (z3 || rememberedValue3 == neverEqualPolicy) {
                    final int i6 = 2;
                    rememberedValue3 = new Function0() { // from class: com.sonora.player.ui.browse.TrackActionsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i6) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    actions.deleteRequest$delegate.setValue(null);
                                    break;
                                case 1:
                                    actions.infoTrack$delegate.setValue(null);
                                    break;
                                default:
                                    actions.editTarget$delegate.setValue(null);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    composerImpl.updateRememberedValue(rememberedValue3);
                }
                composerImpl.end(false);
                Contexts.TagEditorSheet(tagEditTarget, (Function0) rememberedValue3, composerImpl, 0);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivity$$ExternalSyntheticLambda1(i, 5, actions);
        }
    }

    public static final void WaveformBar(Track track, Waveform waveform, ComposerImpl composerImpl, int i) {
        int i2;
        Double d;
        composerImpl.startRestartGroup(-957257906);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(track) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(waveform) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            float[] fArr = waveform != null ? waveform.peaks : null;
            RealStrongMemoryCache realStrongMemoryCache = player.clock;
            double doubleValue = ((ParcelableSnapshotMutableDoubleState) realStrongMemoryCache.weakMemoryCache).getDoubleValue();
            double max = Math.max(((ParcelableSnapshotMutableDoubleState) realStrongMemoryCache.cache).getDoubleValue(), 0.01d);
            Modifier m97height3ABfNKs = SizeKt.m97height3ABfNKs(Modifier.Companion.$$INSTANCE, 52);
            float[] fArr2 = waveform != null ? waveform.rms : null;
            double doubleValue2 = (track == null || (d = track.cueStart) == null) ? 0.0d : d.doubleValue();
            Double d2 = track != null ? track.cueEnd : null;
            composerImpl.startReplaceGroup(-1959522206);
            boolean changedInstance = composerImpl.changedInstance(player);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (changedInstance || rememberedValue == obj) {
                rememberedValue = new SeekSectionKt$$ExternalSyntheticLambda8(player, 0);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-1959520602);
            boolean changedInstance2 = composerImpl.changedInstance(player);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue2 == obj) {
                rememberedValue2 = new PlayerController$$ExternalSyntheticLambda0(player, 17);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-1959518937);
            boolean changedInstance3 = composerImpl.changedInstance(player);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue3 == obj) {
                rememberedValue3 = new PlayerController$$ExternalSyntheticLambda0(player, 15);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            zaa.m672WaveformSeekBarHpvrbLA(fArr, doubleValue, max, m97height3ABfNKs, fArr2, doubleValue2, d2, 0L, 0L, 0L, function0, function1, (Function1) rememberedValue3, composerImpl, 3072, 0);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(track, waveform, i, 12);
        }
    }

    public static final void WaveformSeek(Track track, ComposerImpl composerImpl, int i) {
        int i2;
        boolean z;
        boolean z2;
        composerImpl.startRestartGroup(-88080570);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(track) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            AppSettings settings = App.getSettings();
            composerImpl.startReplaceGroup(-130310913);
            boolean batterySaverActive = settings.getBatterySaverActive();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            NeverEqualPolicy neverEqualPolicy2 = NeverEqualPolicy.INSTANCE$3;
            if (batterySaverActive) {
                composerImpl.startReplaceGroup(-1052744848);
                Context applicationContext = ((Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext)).getApplicationContext();
                composerImpl.startReplaceGroup(-1606301723);
                Object rememberedValue = composerImpl.rememberedValue();
                if (rememberedValue == neverEqualPolicy) {
                    Context context = PcmDecoder.appContext;
                    if (context != null) {
                        Object systemService = context.getSystemService("batterymanager");
                        BatteryManager batteryManager = systemService instanceof BatteryManager ? (BatteryManager) systemService : null;
                        if (batteryManager != null && batteryManager.isCharging()) {
                            z2 = true;
                            rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(z2), neverEqualPolicy2);
                            composerImpl.updateRememberedValue(rememberedValue);
                        }
                    }
                    z2 = false;
                    rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(z2), neverEqualPolicy2);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                MutableState mutableState = (MutableState) rememberedValue;
                composerImpl.end(false);
                composerImpl.startReplaceGroup(-1606298380);
                boolean changedInstance = composerImpl.changedInstance(applicationContext);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (changedInstance || rememberedValue2 == neverEqualPolicy) {
                    rememberedValue2 = new QueueModel$$ExternalSyntheticLambda2(mutableState, 15, applicationContext);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                composerImpl.end(false);
                AnchoredGroupPath.DisposableEffect(applicationContext, (Function1) rememberedValue2, composerImpl);
                z = ((Boolean) mutableState.getValue()).booleanValue();
                composerImpl.end(false);
            } else {
                z = true;
            }
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(-130308212, composerImpl, false);
            if (m == neverEqualPolicy) {
                m = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy2);
                composerImpl.updateRememberedValue(m);
            }
            MutableState mutableState2 = (MutableState) m;
            composerImpl.end(false);
            String str = track != null ? track.id : null;
            Boolean valueOf = Boolean.valueOf(z);
            composerImpl.startReplaceGroup(-130299792);
            int i3 = i2 & 14;
            boolean changed = composerImpl.changed(z) | (i3 == 4);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changed || rememberedValue3 == neverEqualPolicy) {
                rememberedValue3 = new SeekSectionKt$WaveformSeek$1$1(track, z, mutableState2, null);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(str, valueOf, (Function2) rememberedValue3, composerImpl);
            WaveformBar(track, (Waveform) mutableState2.getValue(), composerImpl, i3);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new SeekSectionKt$$ExternalSyntheticLambda6(track, i, 0);
        }
    }

    public static final boolean access$isCaseSensitive(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Intrinsics.compare(charAt, 128) >= 0 || Character.isLetter(charAt)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitStarted(Lifecycle lifecycle, ContinuationImpl continuationImpl) {
        Lifecycles$awaitStarted$1 lifecycles$awaitStarted$1;
        int i;
        Lifecycle lifecycle2;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        LifecycleObserver lifecycleObserver;
        LifecycleObserver lifecycleObserver2;
        if (continuationImpl instanceof Lifecycles$awaitStarted$1) {
            lifecycles$awaitStarted$1 = (Lifecycles$awaitStarted$1) continuationImpl;
            int i2 = lifecycles$awaitStarted$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lifecycles$awaitStarted$1.label = i2 - Integer.MIN_VALUE;
                Object obj = lifecycles$awaitStarted$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = lifecycles$awaitStarted$1.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (lifecycle.getCurrentState().compareTo(Lifecycle.State.STARTED) >= 0) {
                        return unit;
                    }
                    Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                    try {
                        lifecycles$awaitStarted$1.L$0 = lifecycle;
                        lifecycles$awaitStarted$1.L$1 = ref$ObjectRef2;
                        lifecycles$awaitStarted$1.label = 1;
                        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ImageLoaders.intercepted(lifecycles$awaitStarted$1));
                        cancellableContinuationImpl.initCancellability();
                        DefaultLifecycleObserver defaultLifecycleObserver = new DefaultLifecycleObserver() { // from class: coil.util.-Lifecycles$awaitStarted$2$1
                            @Override // androidx.lifecycle.DefaultLifecycleObserver
                            public final void onStart(LifecycleOwner lifecycleOwner) {
                                CancellableContinuationImpl.this.resumeWith(Unit.INSTANCE);
                            }
                        };
                        ref$ObjectRef2.element = defaultLifecycleObserver;
                        lifecycle.addObserver(defaultLifecycleObserver);
                        if (cancellableContinuationImpl.getResult() == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        lifecycle2 = lifecycle;
                        ref$ObjectRef = ref$ObjectRef2;
                    } catch (Throwable th2) {
                        lifecycle2 = lifecycle;
                        ref$ObjectRef = ref$ObjectRef2;
                        th = th2;
                        lifecycleObserver = (LifecycleObserver) ref$ObjectRef.element;
                        if (lifecycleObserver != null) {
                            lifecycle2.removeObserver(lifecycleObserver);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ref$ObjectRef = lifecycles$awaitStarted$1.L$1;
                    lifecycle2 = lifecycles$awaitStarted$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        lifecycleObserver = (LifecycleObserver) ref$ObjectRef.element;
                        if (lifecycleObserver != null) {
                        }
                        throw th;
                    }
                }
                lifecycleObserver2 = (LifecycleObserver) ref$ObjectRef.element;
                if (lifecycleObserver2 != null) {
                    lifecycle2.removeObserver(lifecycleObserver2);
                }
                return unit;
            }
        }
        lifecycles$awaitStarted$1 = new Lifecycles$awaitStarted$1(continuationImpl);
        Object obj2 = lifecycles$awaitStarted$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = lifecycles$awaitStarted$1.label;
        Unit unit2 = Unit.INSTANCE;
        if (i != 0) {
        }
        lifecycleObserver2 = (LifecycleObserver) ref$ObjectRef.element;
        if (lifecycleObserver2 != null) {
        }
        return unit2;
    }

    public static void buildTrieRecursive(long j, Buffer buffer, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        int i6;
        int i7;
        Buffer buffer2;
        int i8 = i;
        if (i2 >= i3) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i9 = i2; i9 < i3; i9++) {
            if (((ByteString) arrayList.get(i9)).getSize$okio() < i8) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        ByteString byteString = (ByteString) arrayList.get(i2);
        ByteString byteString2 = (ByteString) arrayList.get(i3 - 1);
        int i10 = -1;
        if (i8 == byteString.getSize$okio()) {
            int intValue = ((Number) arrayList2.get(i2)).intValue();
            int i11 = i2 + 1;
            ByteString byteString3 = (ByteString) arrayList.get(i11);
            i4 = i11;
            i5 = intValue;
            byteString = byteString3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (byteString.internalGet$okio(i8) == byteString2.internalGet$okio(i8)) {
            int min = Math.min(byteString.getSize$okio(), byteString2.getSize$okio());
            int i12 = 0;
            for (int i13 = i8; i13 < min && byteString.internalGet$okio(i13) == byteString2.internalGet$okio(i13); i13++) {
                i12++;
            }
            long j2 = 4;
            long j3 = (buffer.size / j2) + j + 2 + i12 + 1;
            buffer.writeInt(-i12);
            buffer.writeInt(i5);
            int i14 = i12 + i8;
            while (i8 < i14) {
                buffer.writeInt(byteString.internalGet$okio(i8) & 255);
                i8++;
            }
            if (i4 + 1 == i3) {
                if (i14 != ((ByteString) arrayList.get(i4)).getSize$okio()) {
                    throw new IllegalStateException("Check failed.");
                }
                buffer.writeInt(((Number) arrayList2.get(i4)).intValue());
                return;
            } else {
                Buffer buffer3 = new Buffer();
                buffer.writeInt(((int) ((buffer3.size / j2) + j3)) * (-1));
                buildTrieRecursive(j3, buffer3, i14, arrayList, i4, i3, arrayList2);
                buffer.writeAll(buffer3);
                return;
            }
        }
        int i15 = 1;
        for (int i16 = i4 + 1; i16 < i3; i16++) {
            if (((ByteString) arrayList.get(i16 - 1)).internalGet$okio(i8) != ((ByteString) arrayList.get(i16)).internalGet$okio(i8)) {
                i15++;
            }
        }
        long j4 = 4;
        long j5 = (buffer.size / j4) + j + 2 + (i15 * 2);
        buffer.writeInt(i15);
        buffer.writeInt(i5);
        for (int i17 = i4; i17 < i3; i17++) {
            int internalGet$okio = ((ByteString) arrayList.get(i17)).internalGet$okio(i8);
            if (i17 == i4 || internalGet$okio != ((ByteString) arrayList.get(i17 - 1)).internalGet$okio(i8)) {
                buffer.writeInt(internalGet$okio & 255);
            }
        }
        Buffer buffer4 = new Buffer();
        int i18 = i4;
        while (i18 < i3) {
            byte internalGet$okio2 = ((ByteString) arrayList.get(i18)).internalGet$okio(i8);
            int i19 = i18 + 1;
            int i20 = i19;
            while (true) {
                if (i20 >= i3) {
                    i6 = i3;
                    break;
                } else {
                    if (internalGet$okio2 != ((ByteString) arrayList.get(i20)).internalGet$okio(i8)) {
                        i6 = i20;
                        break;
                    }
                    i20++;
                }
            }
            if (i19 == i6 && i8 + 1 == ((ByteString) arrayList.get(i18)).getSize$okio()) {
                buffer.writeInt(((Number) arrayList2.get(i18)).intValue());
                i7 = i6;
                buffer2 = buffer4;
            } else {
                buffer.writeInt(((int) ((buffer4.size / j4) + j5)) * i10);
                i7 = i6;
                buffer2 = buffer4;
                buildTrieRecursive(j5, buffer4, i8 + 1, arrayList, i18, i6, arrayList2);
            }
            buffer4 = buffer2;
            i18 = i7;
            i10 = -1;
        }
        buffer.writeAll(buffer4);
    }

    public static int checkedAdd(int i, int i2) {
        long j = i + i2;
        int i3 = (int) j;
        if (j == ((long) i3)) {
            return i3;
        }
        throw new ArithmeticException("overflow: checkedAdd(" + i + ", " + i2 + ")");
    }

    public static CoroutineContext.Element get(CoroutineContext.Element element, CoroutineContext.Key key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(element.getKey(), key)) {
            return element;
        }
        return null;
    }

    public static final String getByteSize(long j) {
        double d = j / 1048576.0d;
        return d >= 1024.0d ? String.format("%.2f GB", Arrays.copyOf(new Object[]{Double.valueOf(d / 1024)}, 1)) : String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    public static final String getLongFormat(double d) {
        if (Double.isInfinite(d) || Double.isNaN(d) || d < 0.0d || d >= 1.0E12d) {
            return "0m";
        }
        long round = Math.round(d);
        long j = 86400;
        long j2 = round / j;
        long j3 = 3600;
        long j4 = (round % j) / j3;
        long j5 = (round % j3) / 60;
        if (j2 > 0) {
            return j2 + "d " + j4 + "h";
        }
        if (j4 <= 0) {
            return j5 + "m";
        }
        return j4 + "h " + j5 + "m";
    }

    public static final String getTimecode(double d) {
        if (Double.isInfinite(d) || Double.isNaN(d) || d < 0.0d || d >= 1.0E9d) {
            return "0:00";
        }
        int round = (int) Math.round(d);
        int i = round / 3600;
        int i2 = (round % 3600) / 60;
        int i3 = round % 60;
        return i > 0 ? String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)}, 3)) : String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3)}, 2));
    }

    public static String hash$app_release(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        String lowerCase = s.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        byte[] bytes = lowerCase.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        StringBuilder sb = new StringBuilder(digest.length * 2);
        for (byte b : digest) {
            sb.append("0123456789abcdef".charAt((b & 255) >> 4));
            sb.append("0123456789abcdef".charAt(b & 15));
        }
        String substring = sb.substring(0, 24);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static CoroutineContext minusKey(CoroutineContext.Element element, CoroutineContext.Key key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Intrinsics.areEqual(element.getKey(), key) ? EmptyCoroutineContext.INSTANCE : element;
    }

    public static final String newId() {
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        return uuid;
    }

    public static CoroutineContext plus(CoroutineContext.Element element, CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context == EmptyCoroutineContext.INSTANCE ? element : (CoroutineContext) context.fold(element, CoroutineContext$plus$1.INSTANCE);
    }

    public static final TrackActions rememberTrackActions(SongSelection songSelection, ComposerImpl composerImpl) {
        composerImpl.startReplaceGroup(1740513576);
        composerImpl.startReplaceGroup(101545808);
        boolean changed = composerImpl.changed(songSelection);
        Object rememberedValue = composerImpl.rememberedValue();
        if (changed || rememberedValue == Composer$Companion.Empty) {
            rememberedValue = new TrackActions(songSelection);
            composerImpl.updateRememberedValue(rememberedValue);
        }
        TrackActions trackActions = (TrackActions) rememberedValue;
        composerImpl.end(false);
        composerImpl.end(false);
        return trackActions;
    }

    public static final int ringSize(int i) {
        int i2 = 16;
        while (i2 < i) {
            i2 <<= 1;
        }
        return i2;
    }

    public static int zzb(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static long zzc(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    public int hashCode() {
        switch (this.$r8$classId) {
            case 12:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 12:
                String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
                Intrinsics.checkNotNull(simpleName);
                return simpleName;
            default:
                return super.toString();
        }
    }

    public static Protocol get(String str) {
        if (str.equals("http/1.0")) {
            return Protocol.HTTP_1_0;
        }
        if (str.equals("http/1.1")) {
            return Protocol.HTTP_1_1;
        }
        if (str.equals("h2_prior_knowledge")) {
            return Protocol.H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals("h2")) {
            return Protocol.HTTP_2;
        }
        if (str.equals("spdy/3.1")) {
            return Protocol.SPDY_3;
        }
        if (str.equals("quic")) {
            return Protocol.QUIC;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }
}
