package androidx.compose.runtime;

import android.content.Context;
import android.graphics.Typeface;
import android.view.Choreographer;
import androidx.collection.MutableScatterSet;
import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ZIndexNode;
import androidx.compose.ui.graphics.BlockGraphicsLayerModifier;
import androidx.compose.ui.graphics.SimpleGraphicsLayerModifier;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1;
import androidx.compose.ui.platform.AndroidPlatformTextInputSession;
import androidx.compose.ui.platform.AndroidUiDispatcher;
import androidx.compose.ui.platform.AndroidUiFrameClock;
import androidx.compose.ui.platform.AndroidUiFrameClock$withFrameNanos$2$callback$1;
import androidx.compose.ui.platform.InputMethodSession;
import androidx.compose.ui.platform.WrappedComposition;
import androidx.compose.ui.platform.WrappedComposition$setContent$1$1;
import androidx.compose.ui.text.font.DefaultFontFamily;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.GenericFontFamily;
import androidx.compose.ui.text.font.LoadedFontFamily;
import androidx.compose.ui.text.font.TypefaceRequest;
import androidx.compose.ui.text.font.TypefaceResult$Immutable;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.DeleteAllCommand;
import androidx.compose.ui.text.input.DeleteSurroundingTextCommand;
import androidx.compose.ui.text.input.DeleteSurroundingTextInCodePointsCommand;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.FinishComposingTextCommand;
import androidx.compose.ui.text.input.NullableInputConnectionWrapperApi25;
import androidx.compose.ui.text.input.SetComposingRegionCommand;
import androidx.compose.ui.text.input.SetComposingTextCommand;
import androidx.compose.ui.text.input.SetSelectionCommand;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1;
import androidx.compose.ui.window.PopupLayout;
import androidx.compose.ui.window.PopupPositionProvider;
import androidx.lifecycle.Lifecycle;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.extractor.ts.TsUtil;
import coil.disk.DiskLruCache;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.ui.browse.RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.serialization.json.JsonObject$$ExternalSyntheticLambda0;
import okhttp3.Handshake$peerCertificates$2;
import okhttp3.internal.http2.Hpack;

/* loaded from: classes.dex */
public final class Latch$await$2$2 extends Lambda implements Function1 {
    public final /* synthetic */ Object $co;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Latch$await$2$2(Object obj, int i, Object obj2) {
        super(1);
        this.$r8$classId = i;
        this.this$0 = obj;
        this.$co = obj2;
    }

    private final Object invoke$androidx$compose$ui$text$font$TypefaceRequestCache$runCached$currentTypefaceResult$1(Object obj) {
        TypefaceResult$Immutable typefaceResult$Immutable = (TypefaceResult$Immutable) obj;
        LoaderManagerImpl loaderManagerImpl = (LoaderManagerImpl) this.this$0;
        Lock lock = (Lock) loaderManagerImpl.mLifecycleOwner;
        TypefaceRequest typefaceRequest = (TypefaceRequest) this.$co;
        synchronized (lock) {
            try {
                if (typefaceResult$Immutable.cacheable) {
                    ((Hpack.Reader) loaderManagerImpl.mLoaderViewModel).put(typefaceRequest, typefaceResult$Immutable);
                } else {
                    ((Hpack.Reader) loaderManagerImpl.mLoaderViewModel).remove(typefaceRequest);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d4  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        RecordingInputConnection recordingInputConnection;
        Typeface typeface;
        String concat;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DiskLruCache.Editor editor = (DiskLruCache.Editor) this.this$0;
                Object obj2 = editor.entry;
                CancellableContinuationImpl cancellableContinuationImpl = (CancellableContinuationImpl) this.$co;
                synchronized (obj2) {
                    ((ArrayList) editor.written).remove(cancellableContinuationImpl);
                }
                return Unit.INSTANCE;
            case 1:
                Throwable th = (Throwable) obj;
                Recomposer recomposer = (Recomposer) this.this$0;
                Object obj3 = recomposer.stateLock;
                Throwable th2 = (Throwable) this.$co;
                synchronized (obj3) {
                    if (th2 == null) {
                        th2 = null;
                    } else if (th != null) {
                        try {
                            if (th instanceof CancellationException) {
                                th = null;
                            }
                            if (th != null) {
                                ResultKt.addSuppressed(th2, th);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    recomposer.closeCause = th2;
                    StateFlowImpl stateFlowImpl = recomposer._state;
                    Recomposer.State state = Recomposer.State.ShutDown;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, state);
                }
                return Unit.INSTANCE;
            case 2:
                ((CompositionImpl) this.this$0).recordWriteOf(obj);
                MutableScatterSet mutableScatterSet = (MutableScatterSet) this.$co;
                if (mutableScatterSet != null) {
                    mutableScatterSet.add(obj);
                }
                return Unit.INSTANCE;
            case 3:
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                float f = ((ZIndexNode) this.$co).zIndex;
                Placeable placeable = (Placeable) this.this$0;
                placementScope.getClass();
                long IntOffset = TsUtil.IntOffset(0, 0);
                Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(IntOffset, placeable.apparentToRealOffset), f, (Function1) null);
                return Unit.INSTANCE;
            case 4:
                Placeable.PlacementScope.placeWithLayer$default((Placeable.PlacementScope) obj, (Placeable) this.this$0, 0, 0, ((BlockGraphicsLayerModifier) this.$co).layerBlock, 4);
                return Unit.INSTANCE;
            case OffsetKt.Right /* 5 */:
                Placeable.PlacementScope.placeWithLayer$default((Placeable.PlacementScope) obj, (Placeable) this.this$0, 0, 0, ((SimpleGraphicsLayerModifier) this.$co).layerBlock, 4);
                return Unit.INSTANCE;
            case OffsetKt.End /* 6 */:
                Context context = (Context) this.this$0;
                Context applicationContext = context.getApplicationContext();
                AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 = (AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1) this.$co;
                applicationContext.registerComponentCallbacks(androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1);
                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(context, 8, androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1);
            case 7:
                Context context2 = (Context) this.this$0;
                Context applicationContext2 = context2.getApplicationContext();
                AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1 androidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1 = (AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1) this.$co;
                applicationContext2.registerComponentCallbacks(androidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1);
                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(context2, 9, androidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1);
            case 8:
                return new InputMethodSession((LegacyTextInputMethodRequest) this.this$0, new Handshake$peerCertificates$2(7, (AndroidPlatformTextInputSession) this.$co));
            case OffsetKt.Start /* 9 */:
                InputMethodSession inputMethodSession = (InputMethodSession) this.this$0;
                synchronized (inputMethodSession.lock) {
                    try {
                        inputMethodSession.disposed = true;
                        MutableVector mutableVector = inputMethodSession.connections;
                        int i = mutableVector.size;
                        if (i > 0) {
                            Object[] objArr = mutableVector.content;
                            int i2 = 0;
                            do {
                                NullableInputConnectionWrapperApi25 nullableInputConnectionWrapperApi25 = (NullableInputConnectionWrapperApi25) ((java.lang.ref.WeakReference) objArr[i2]).get();
                                if (nullableInputConnectionWrapperApi25 != null && (recordingInputConnection = nullableInputConnectionWrapperApi25.delegate) != null) {
                                    nullableInputConnectionWrapperApi25.closeDelegate(recordingInputConnection);
                                    nullableInputConnectionWrapperApi25.delegate = null;
                                }
                                i2++;
                            } while (i2 < i);
                        }
                        inputMethodSession.connections.clear();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                ((AndroidPlatformTextInputSession) this.$co).textInputService.platformTextInputService.stopInput();
                return Unit.INSTANCE;
            case OffsetKt.Left /* 10 */:
                AndroidUiDispatcher androidUiDispatcher = (AndroidUiDispatcher) this.this$0;
                AndroidUiFrameClock$withFrameNanos$2$callback$1 androidUiFrameClock$withFrameNanos$2$callback$1 = (AndroidUiFrameClock$withFrameNanos$2$callback$1) this.$co;
                synchronized (androidUiDispatcher.lock) {
                    androidUiDispatcher.toRunOnFrame.remove(androidUiFrameClock$withFrameNanos$2$callback$1);
                }
                return Unit.INSTANCE;
            case 11:
                ((Choreographer) ((AndroidUiFrameClock) this.this$0).choreographer).removeFrameCallback((AndroidUiFrameClock$withFrameNanos$2$callback$1) this.$co);
                return Unit.INSTANCE;
            case 12:
                AndroidComposeView.ViewTreeOwners viewTreeOwners = (AndroidComposeView.ViewTreeOwners) obj;
                WrappedComposition wrappedComposition = (WrappedComposition) this.this$0;
                if (!wrappedComposition.disposed) {
                    Lifecycle lifecycle = viewTreeOwners.lifecycleOwner.getLifecycle();
                    ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.$co;
                    wrappedComposition.lastContent = composableLambdaImpl;
                    if (wrappedComposition.addedToLifecycle == null) {
                        wrappedComposition.addedToLifecycle = lifecycle;
                        lifecycle.addObserver(wrappedComposition);
                    } else if (lifecycle.getCurrentState().compareTo(Lifecycle.State.CREATED) >= 0) {
                        wrappedComposition.original.composeInitial(new ComposableLambdaImpl(-2000640158, new WrappedComposition$setContent$1$1(wrappedComposition, composableLambdaImpl, 0), true));
                    }
                }
                return Unit.INSTANCE;
            case 13:
                FontFamilyResolverImpl fontFamilyResolverImpl = (FontFamilyResolverImpl) this.this$0;
                fontFamilyResolverImpl.fontListFontFamilyTypefaceAdapter.getClass();
                TypefaceRequest typefaceRequest = (TypefaceRequest) this.$co;
                fontFamilyResolverImpl.platformFamilyTypefaceAdapter.getClass();
                FontFamily fontFamily = typefaceRequest.fontFamily;
                boolean z = fontFamily == null ? true : fontFamily instanceof DefaultFontFamily;
                TypefaceResult$Immutable typefaceResult$Immutable = null;
                int i3 = typefaceRequest.fontStyle;
                FontWeight fontWeight = typefaceRequest.fontWeight;
                if (z) {
                    typeface = Lock.m6createAndroidTypefaceApi28RetOiIg(null, fontWeight, i3);
                } else {
                    if (!(fontFamily instanceof GenericFontFamily)) {
                        if (fontFamily instanceof LoadedFontFamily) {
                            typeface = (Typeface) ((LoadedFontFamily) fontFamily).typeface.impl;
                        }
                        if (typefaceResult$Immutable == null) {
                            return typefaceResult$Immutable;
                        }
                        throw new IllegalStateException("Could not load font");
                    }
                    typeface = Lock.m6createAndroidTypefaceApi28RetOiIg(((GenericFontFamily) fontFamily).name, fontWeight, i3);
                }
                typefaceResult$Immutable = new TypefaceResult$Immutable(typeface, true);
                if (typefaceResult$Immutable == null) {
                }
            case 14:
                return invoke$androidx$compose$ui$text$font$TypefaceRequestCache$runCached$currentTypefaceResult$1(obj);
            case OffsetKt.Horizontal /* 15 */:
                EditCommand editCommand = (EditCommand) obj;
                String str = ((EditCommand) this.this$0) == editCommand ? " > " : "   ";
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                ((LoaderManagerImpl) this.$co).getClass();
                if (editCommand instanceof CommitTextCommand) {
                    StringBuilder sb2 = new StringBuilder("CommitTextCommand(text.length=");
                    CommitTextCommand commitTextCommand = (CommitTextCommand) editCommand;
                    sb2.append(commitTextCommand.annotatedString.text.length());
                    sb2.append(", newCursorPosition=");
                    concat = Scale$$ExternalSyntheticOutline0.m(sb2, commitTextCommand.newCursorPosition, ')');
                } else if (editCommand instanceof SetComposingTextCommand) {
                    StringBuilder sb3 = new StringBuilder("SetComposingTextCommand(text.length=");
                    SetComposingTextCommand setComposingTextCommand = (SetComposingTextCommand) editCommand;
                    sb3.append(setComposingTextCommand.annotatedString.text.length());
                    sb3.append(", newCursorPosition=");
                    concat = Scale$$ExternalSyntheticOutline0.m(sb3, setComposingTextCommand.newCursorPosition, ')');
                } else if (editCommand instanceof SetComposingRegionCommand) {
                    concat = editCommand.toString();
                } else if (editCommand instanceof DeleteSurroundingTextCommand) {
                    concat = editCommand.toString();
                } else if (editCommand instanceof DeleteSurroundingTextInCodePointsCommand) {
                    concat = editCommand.toString();
                } else if (editCommand instanceof SetSelectionCommand) {
                    concat = editCommand.toString();
                } else if (editCommand instanceof FinishComposingTextCommand) {
                    ((FinishComposingTextCommand) editCommand).getClass();
                    concat = "FinishComposingTextCommand()";
                } else if (editCommand instanceof DeleteAllCommand) {
                    ((DeleteAllCommand) editCommand).getClass();
                    concat = "DeleteAllCommand()";
                } else {
                    String simpleName = Reflection.getOrCreateKotlinClass(editCommand.getClass()).getSimpleName();
                    if (simpleName == null) {
                        simpleName = "{anonymous EditCommand}";
                    }
                    concat = "Unknown EditCommand: ".concat(simpleName);
                }
                sb.append(concat);
                return sb.toString();
            case 16:
                PopupLayout popupLayout = (PopupLayout) this.this$0;
                popupLayout.setPositionProvider((PopupPositionProvider) this.$co);
                popupLayout.updatePosition();
                return new AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1();
            case 17:
                return ((ID3TagWriter$$ExternalSyntheticLambda3) this.this$0).invoke(((List) this.$co).get(((Number) obj).intValue()));
            case 18:
                ((ID3TagWriter$$ExternalSyntheticLambda3) this.this$0).invoke(((List) this.$co).get(((Number) obj).intValue()));
                return "album";
            case 19:
                int intValue = ((Number) obj).intValue();
                return ((CoroutineContextKt$$ExternalSyntheticLambda0) this.this$0).invoke(Integer.valueOf(intValue), ((List) this.$co).get(intValue));
            case 20:
                return ((ID3TagWriter$$ExternalSyntheticLambda3) this.this$0).invoke(((List) this.$co).get(((Number) obj).intValue()));
            case 21:
                ((ID3TagWriter$$ExternalSyntheticLambda3) this.this$0).invoke(((List) this.$co).get(((Number) obj).intValue()));
                return "recent";
            case 22:
                int intValue2 = ((Number) obj).intValue();
                return ((CoroutineContextKt$$ExternalSyntheticLambda0) this.this$0).invoke(Integer.valueOf(intValue2), ((List) this.$co).get(intValue2));
            default:
                return ((JsonObject$$ExternalSyntheticLambda0) this.this$0).invoke(((List) this.$co).get(((Number) obj).intValue()));
        }
    }
}
