package androidx.activity;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Process;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.ComponentActivity;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.internal.Lock;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material.ripple.RippleHostView;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.compose.ui.platform.SemanticsNodeCopy;
import androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds;
import androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat;
import androidx.compose.ui.platform.coreshims.ViewCompatShims$Api26Impl;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.provider.FontsContractCompat$FontInfo;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.audio.MediaCodecAudioRenderer;
import androidx.media3.exoplayer.drm.DefaultDrmSession;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.FrameworkMediaDrm$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecCallback;
import androidx.media3.exoplayer.video.PlaybackVideoGraphWrapper;
import androidx.media3.extractor.ts.TsUtil;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerImplBase;
import coil.ImageLoader$Builder;
import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.SonoraAudioProcessor;
import com.sonora.player.library.ArtworkStore;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class ComponentDialog$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ComponentDialog$$ExternalSyntheticLambda1(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    private final void run$androidx$media3$exoplayer$mediacodec$AsynchronousMediaCodecCallback$$ExternalSyntheticLambda0() {
        AsynchronousMediaCodecCallback asynchronousMediaCodecCallback = (AsynchronousMediaCodecCallback) this.f$0;
        synchronized (asynchronousMediaCodecCallback.lock) {
            try {
                if (asynchronousMediaCodecCallback.shutDown) {
                    return;
                }
                long j = asynchronousMediaCodecCallback.pendingFlushCount - 1;
                asynchronousMediaCodecCallback.pendingFlushCount = j;
                if (j > 0) {
                    return;
                }
                if (j >= 0) {
                    asynchronousMediaCodecCallback.flushInternal();
                    return;
                }
                IllegalStateException illegalStateException = new IllegalStateException();
                synchronized (asynchronousMediaCodecCallback.lock) {
                    asynchronousMediaCodecCallback.internalException = illegalStateException;
                }
            } finally {
            }
        }
    }

    private final void run$com$sonora$player$audio$SonoraAudioProcessor$$ExternalSyntheticLambda0() {
        Function1 function1;
        SonoraAudioProcessor sonoraAudioProcessor = (SonoraAudioProcessor) this.f$0;
        float[] fArr = new float[24];
        synchronized (sonoraAudioProcessor.publishLock) {
            System.arraycopy(sonoraAudioProcessor.published, 0, fArr, 0, 24);
        }
        if (!sonoraAudioProcessor.metersEnabled || (function1 = sonoraAudioProcessor.onLevels) == null) {
            return;
        }
        function1.invoke(fArr);
    }

    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r2v51, types: [java.lang.Object, kotlin.Lazy] */
    @Override // java.lang.Runnable
    public final void run() {
        MutableIntObjectMap mutableIntObjectMap;
        int[] iArr;
        long[] jArr;
        MutableIntObjectMap mutableIntObjectMap2;
        int[] iArr2;
        long[] jArr2;
        int i;
        SemanticsNodeCopy semanticsNodeCopy;
        Iterator it;
        int[] iArr3;
        long[] jArr3;
        Iterator it2;
        Boolean bool;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComponentDialog.$r8$lambda$qrzmfDOyDuplJFtpJLozn3P9EZI((ComponentDialog) this.f$0);
                return;
            case 1:
                ComponentActivity.ReportFullyDrawnExecutorImpl this$0 = (ComponentActivity.ReportFullyDrawnExecutorImpl) this.f$0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Runnable runnable = this$0.currentRunnable;
                if (runnable != null) {
                    runnable.run();
                    this$0.currentRunnable = null;
                    return;
                }
                return;
            case 2:
                RippleHostView.setRippleState$lambda$2((RippleHostView) this.f$0);
                return;
            case 3:
                AndroidContentCaptureManager androidContentCaptureManager = (AndroidContentCaptureManager) this.f$0;
                if (androidContentCaptureManager.isEnabled$ui_release()) {
                    AndroidComposeView androidComposeView = androidContentCaptureManager.view;
                    androidComposeView.measureAndLayout(true);
                    androidContentCaptureManager.sendSemanticsStructureChangeEvents(androidComposeView.getSemanticsOwner().getUnmergedRootSemanticsNode(), androidContentCaptureManager.previousSemanticsRoot);
                    androidContentCaptureManager.sendContentCaptureStructureChangeEvents(androidComposeView.getSemanticsOwner().getUnmergedRootSemanticsNode(), androidContentCaptureManager.previousSemanticsRoot);
                    MutableIntObjectMap currentSemanticsNodes$ui_release = androidContentCaptureManager.getCurrentSemanticsNodes$ui_release();
                    int[] iArr4 = currentSemanticsNodes$ui_release.keys;
                    long[] jArr4 = currentSemanticsNodes$ui_release.metadata;
                    int length = jArr4.length - 2;
                    MutableIntObjectMap mutableIntObjectMap3 = androidContentCaptureManager.previousSemanticsNodes;
                    int i2 = 8;
                    long j = -9187201950435737472L;
                    char c = 7;
                    if (length >= 0) {
                        int i3 = 0;
                        while (true) {
                            long j2 = jArr4[i3];
                            if ((((~j2) << c) & j2 & j) != j) {
                                int i4 = 8 - ((~(i3 - length)) >>> 31);
                                int i5 = 0;
                                while (i5 < i4) {
                                    if ((j2 & 255) < 128) {
                                        int i6 = iArr4[(i3 << 3) + i5];
                                        SemanticsNodeCopy semanticsNodeCopy2 = (SemanticsNodeCopy) mutableIntObjectMap3.get(i6);
                                        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) currentSemanticsNodes$ui_release.get(i6);
                                        SemanticsNode semanticsNode = semanticsNodeWithAdjustedBounds != null ? semanticsNodeWithAdjustedBounds.semanticsNode : null;
                                        if (semanticsNode == null) {
                                            TsUtil.throwIllegalStateExceptionForNullCheck("no value for specified key");
                                            throw null;
                                        }
                                        SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
                                        int i7 = semanticsNode.id;
                                        LinkedHashMap linkedHashMap = semanticsConfiguration.props;
                                        if (semanticsNodeCopy2 == null) {
                                            Iterator it3 = semanticsConfiguration.iterator();
                                            while (it3.hasNext()) {
                                                Object key = ((Map.Entry) it3.next()).getKey();
                                                MutableIntObjectMap mutableIntObjectMap4 = currentSemanticsNodes$ui_release;
                                                SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.Text;
                                                if (Intrinsics.areEqual(key, semanticsPropertyKey)) {
                                                    Object obj = linkedHashMap.get(semanticsPropertyKey);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    List list = (List) obj;
                                                    String valueOf = String.valueOf(list != null ? (AnnotatedString) CollectionsKt.firstOrNull(list) : null);
                                                    ContentCaptureSessionCompat contentCaptureSessionCompat = androidContentCaptureManager.contentCaptureSession;
                                                    if (contentCaptureSessionCompat == null) {
                                                        iArr3 = iArr4;
                                                        jArr3 = jArr4;
                                                        it2 = it3;
                                                    } else {
                                                        iArr3 = iArr4;
                                                        jArr3 = jArr4;
                                                        it2 = it3;
                                                        ContentCaptureSession contentCaptureSession = contentCaptureSessionCompat.mWrappedObj;
                                                        AutofillId newAutofillId = ContentCaptureSessionCompat.Api29Impl.newAutofillId(contentCaptureSession, ViewCompatShims$Api26Impl.getAutofillId(contentCaptureSessionCompat.mView), i7);
                                                        if (newAutofillId == null) {
                                                            TsUtil.throwIllegalStateExceptionForNullCheck("Invalid content capture ID");
                                                            throw null;
                                                        }
                                                        ContentCaptureSessionCompat.Api29Impl.notifyViewTextChanged(contentCaptureSession, newAutofillId, valueOf);
                                                    }
                                                    currentSemanticsNodes$ui_release = mutableIntObjectMap4;
                                                    iArr4 = iArr3;
                                                    jArr4 = jArr3;
                                                    it3 = it2;
                                                } else {
                                                    currentSemanticsNodes$ui_release = mutableIntObjectMap4;
                                                }
                                            }
                                            mutableIntObjectMap2 = currentSemanticsNodes$ui_release;
                                            iArr2 = iArr4;
                                            jArr2 = jArr4;
                                        } else {
                                            mutableIntObjectMap2 = currentSemanticsNodes$ui_release;
                                            iArr2 = iArr4;
                                            jArr2 = jArr4;
                                            Iterator it4 = semanticsConfiguration.iterator();
                                            while (it4.hasNext()) {
                                                SemanticsPropertyKey semanticsPropertyKey2 = (SemanticsPropertyKey) ((Map.Entry) it4.next()).getKey();
                                                SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.Text;
                                                if (Intrinsics.areEqual(semanticsPropertyKey2, semanticsPropertyKey3)) {
                                                    Object obj2 = semanticsNodeCopy2.unmergedConfig.props.get(semanticsPropertyKey3);
                                                    if (obj2 == null) {
                                                        obj2 = null;
                                                    }
                                                    List list2 = (List) obj2;
                                                    AnnotatedString annotatedString = list2 != null ? (AnnotatedString) CollectionsKt.firstOrNull(list2) : null;
                                                    Object obj3 = linkedHashMap.get(semanticsPropertyKey3);
                                                    if (obj3 == null) {
                                                        obj3 = null;
                                                    }
                                                    List list3 = (List) obj3;
                                                    AnnotatedString annotatedString2 = list3 != null ? (AnnotatedString) CollectionsKt.firstOrNull(list3) : null;
                                                    if (Intrinsics.areEqual(annotatedString, annotatedString2)) {
                                                        continue;
                                                    } else {
                                                        String valueOf2 = String.valueOf(annotatedString2);
                                                        ContentCaptureSessionCompat contentCaptureSessionCompat2 = androidContentCaptureManager.contentCaptureSession;
                                                        if (contentCaptureSessionCompat2 == null) {
                                                            it = it4;
                                                            semanticsNodeCopy = semanticsNodeCopy2;
                                                        } else {
                                                            semanticsNodeCopy = semanticsNodeCopy2;
                                                            it = it4;
                                                            ContentCaptureSession contentCaptureSession2 = contentCaptureSessionCompat2.mWrappedObj;
                                                            AutofillId newAutofillId2 = ContentCaptureSessionCompat.Api29Impl.newAutofillId(contentCaptureSession2, ViewCompatShims$Api26Impl.getAutofillId(contentCaptureSessionCompat2.mView), i7);
                                                            if (newAutofillId2 == null) {
                                                                TsUtil.throwIllegalStateExceptionForNullCheck("Invalid content capture ID");
                                                                throw null;
                                                            }
                                                            ContentCaptureSessionCompat.Api29Impl.notifyViewTextChanged(contentCaptureSession2, newAutofillId2, valueOf2);
                                                        }
                                                        semanticsNodeCopy2 = semanticsNodeCopy;
                                                        it4 = it;
                                                    }
                                                }
                                            }
                                        }
                                        i = 8;
                                    } else {
                                        mutableIntObjectMap2 = currentSemanticsNodes$ui_release;
                                        iArr2 = iArr4;
                                        jArr2 = jArr4;
                                        i = i2;
                                    }
                                    j2 >>= i;
                                    i5++;
                                    i2 = i;
                                    currentSemanticsNodes$ui_release = mutableIntObjectMap2;
                                    iArr4 = iArr2;
                                    jArr4 = jArr2;
                                }
                                mutableIntObjectMap = currentSemanticsNodes$ui_release;
                                iArr = iArr4;
                                jArr = jArr4;
                                if (i4 != i2) {
                                }
                            } else {
                                mutableIntObjectMap = currentSemanticsNodes$ui_release;
                                iArr = iArr4;
                                jArr = jArr4;
                            }
                            if (i3 != length) {
                                i3++;
                                currentSemanticsNodes$ui_release = mutableIntObjectMap;
                                iArr4 = iArr;
                                jArr4 = jArr;
                                i2 = 8;
                                j = -9187201950435737472L;
                                c = 7;
                            }
                        }
                    }
                    mutableIntObjectMap3.clear();
                    MutableIntObjectMap currentSemanticsNodes$ui_release2 = androidContentCaptureManager.getCurrentSemanticsNodes$ui_release();
                    int[] iArr5 = currentSemanticsNodes$ui_release2.keys;
                    Object[] objArr = currentSemanticsNodes$ui_release2.values;
                    long[] jArr5 = currentSemanticsNodes$ui_release2.metadata;
                    int length2 = jArr5.length - 2;
                    if (length2 >= 0) {
                        int i8 = 0;
                        while (true) {
                            long j3 = jArr5[i8];
                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                for (int i10 = 0; i10 < i9; i10++) {
                                    if ((j3 & 255) < 128) {
                                        int i11 = (i8 << 3) + i10;
                                        mutableIntObjectMap3.set(iArr5[i11], new SemanticsNodeCopy(((SemanticsNodeWithAdjustedBounds) objArr[i11]).semanticsNode, androidContentCaptureManager.getCurrentSemanticsNodes$ui_release()));
                                    }
                                    j3 >>= 8;
                                }
                                if (i9 != 8) {
                                }
                            }
                            if (i8 != length2) {
                                i8++;
                            }
                        }
                    }
                    androidContentCaptureManager.previousSemanticsRoot = new SemanticsNodeCopy(androidComposeView.getSemanticsOwner().getUnmergedRootSemanticsNode(), androidContentCaptureManager.getCurrentSemanticsNodes$ui_release());
                    androidContentCaptureManager.checkingForSemanticsChanges = false;
                    return;
                }
                return;
            case 4:
                AndroidComposeView androidComposeView2 = (AndroidComposeView) this.f$0;
                androidComposeView2.hoverExitReceived = false;
                MotionEvent motionEvent = androidComposeView2.previousMotionEvent;
                Intrinsics.checkNotNull(motionEvent);
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
                }
                androidComposeView2.m490sendMotionEvent8iAsVTc(motionEvent);
                return;
            case OffsetKt.Right /* 5 */:
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = (AndroidComposeViewAccessibilityDelegateCompat) this.f$0;
                Trace.beginSection("measureAndLayout");
                try {
                    androidComposeViewAccessibilityDelegateCompat.view.measureAndLayout(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        androidComposeViewAccessibilityDelegateCompat.checkForSemanticsChanges();
                        Trace.endSection();
                        androidComposeViewAccessibilityDelegateCompat.checkingForSemanticsChanges = false;
                        return;
                    } finally {
                    }
                } finally {
                }
            case OffsetKt.End /* 6 */:
                TextInputServiceAndroid textInputServiceAndroid = (TextInputServiceAndroid) this.f$0;
                Boolean bool2 = null;
                textInputServiceAndroid.frameCallback = null;
                MutableVector mutableVector = textInputServiceAndroid.textInputCommandQueue;
                int i12 = mutableVector.size;
                if (i12 > 0) {
                    Object[] objArr2 = mutableVector.content;
                    bool = null;
                    int i13 = 0;
                    do {
                        TextInputServiceAndroid.TextInputCommand textInputCommand = (TextInputServiceAndroid.TextInputCommand) objArr2[i13];
                        int ordinal = textInputCommand.ordinal();
                        if (ordinal == 0) {
                            bool2 = Boolean.TRUE;
                        } else if (ordinal != 1) {
                            if ((ordinal == 2 || ordinal == 3) && !Intrinsics.areEqual(bool2, Boolean.FALSE)) {
                                bool = Boolean.valueOf(textInputCommand == TextInputServiceAndroid.TextInputCommand.ShowKeyboard);
                            }
                            i13++;
                        } else {
                            bool2 = Boolean.FALSE;
                        }
                        bool = bool2;
                        i13++;
                    } while (i13 < i12);
                } else {
                    bool = null;
                }
                mutableVector.clear();
                boolean areEqual = Intrinsics.areEqual(bool2, Boolean.TRUE);
                ImageLoader$Builder imageLoader$Builder = textInputServiceAndroid.inputMethodManager;
                if (areEqual) {
                    ((InputMethodManager) imageLoader$Builder.defaults.getValue()).restartInput((View) imageLoader$Builder.applicationContext);
                }
                if (bool != null) {
                    if (bool.booleanValue()) {
                        ((ViewModelProvider) ((DrawResult) imageLoader$Builder.options).block).show();
                    } else {
                        ((ViewModelProvider) ((DrawResult) imageLoader$Builder.options).block).hide();
                    }
                }
                if (Intrinsics.areEqual(bool2, Boolean.FALSE)) {
                    ((InputMethodManager) imageLoader$Builder.defaults.getValue()).restartInput((View) imageLoader$Builder.applicationContext);
                    return;
                }
                return;
            case 7:
                View view = (View) this.f$0;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 8:
                FontRequestEmojiCompatConfig.FontRequestMetadataLoader fontRequestMetadataLoader = (FontRequestEmojiCompatConfig.FontRequestMetadataLoader) this.f$0;
                synchronized (fontRequestMetadataLoader.mLock) {
                    try {
                        if (fontRequestMetadataLoader.mCallback == null) {
                            return;
                        }
                        try {
                            FontsContractCompat$FontInfo retrieveFontInfo = fontRequestMetadataLoader.retrieveFontInfo();
                            int i14 = retrieveFontInfo.mResultCode;
                            if (i14 == 2) {
                                synchronized (fontRequestMetadataLoader.mLock) {
                                }
                            }
                            if (i14 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i14 + ")");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Lock lock = fontRequestMetadataLoader.mFontProviderHelper;
                                Context context = fontRequestMetadataLoader.mContext;
                                lock.getClass();
                                Typeface createFromFontInfo = TypefaceCompat.createFromFontInfo(context, new FontsContractCompat$FontInfo[]{retrieveFontInfo});
                                MappedByteBuffer mmap = IntSizeKt.mmap(fontRequestMetadataLoader.mContext, retrieveFontInfo.mUri);
                                if (mmap == null || createFromFontInfo == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                MetadataRepo metadataRepo = new MetadataRepo(createFromFontInfo, FragmentManager$FragmentIntentSenderContract.read(mmap));
                                Trace.endSection();
                                synchronized (fontRequestMetadataLoader.mLock) {
                                    try {
                                        IntSizeKt intSizeKt = fontRequestMetadataLoader.mCallback;
                                        if (intSizeKt != null) {
                                            intSizeKt.onLoaded(metadataRepo);
                                        }
                                    } finally {
                                    }
                                }
                                fontRequestMetadataLoader.cleanUp();
                                return;
                            } catch (Throwable th) {
                                throw th;
                            } finally {
                            }
                        } catch (Throwable th2) {
                            synchronized (fontRequestMetadataLoader.mLock) {
                                try {
                                    IntSizeKt intSizeKt2 = fontRequestMetadataLoader.mCallback;
                                    if (intSizeKt2 != null) {
                                        intSizeKt2.onFailed(th2);
                                    }
                                    fontRequestMetadataLoader.cleanUp();
                                    return;
                                } finally {
                                }
                            }
                        }
                    } finally {
                    }
                }
            case OffsetKt.Start /* 9 */:
                ProcessLifecycleOwner this$02 = (ProcessLifecycleOwner) this.f$0;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                int i15 = this$02.resumedCounter;
                LifecycleRegistry lifecycleRegistry = this$02.registry;
                if (i15 == 0) {
                    this$02.pauseSent = true;
                    lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
                }
                if (this$02.startedCounter == 0 && this$02.pauseSent) {
                    lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
                    this$02.stopSent = true;
                    return;
                }
                return;
            case OffsetKt.Left /* 10 */:
                DefaultAnalyticsCollector defaultAnalyticsCollector = (DefaultAnalyticsCollector) this.f$0;
                defaultAnalyticsCollector.sendEvent(defaultAnalyticsCollector.generateCurrentPlayerMediaPeriodEventTime(), 1028, new FrameworkMediaDrm$$ExternalSyntheticLambda0(5));
                defaultAnalyticsCollector.listeners.release();
                return;
            case 11:
                DefaultAudioSink defaultAudioSink = (DefaultAudioSink) this.f$0;
                if (defaultAudioSink.accumulatedSkippedSilenceDurationUs >= 300000) {
                    ((MediaCodecAudioRenderer) defaultAudioSink.listener.block).hasPendingReportedSkippedSilence = true;
                    defaultAudioSink.accumulatedSkippedSilenceDurationUs = 0L;
                    return;
                }
                return;
            case 12:
                DefaultDrmSessionManager.PreacquiredSessionReference preacquiredSessionReference = (DefaultDrmSessionManager.PreacquiredSessionReference) this.f$0;
                if (preacquiredSessionReference.isReleased) {
                    return;
                }
                DrmSession drmSession = preacquiredSessionReference.session;
                if (drmSession != null) {
                    drmSession.release(preacquiredSessionReference.eventDispatcher);
                }
                DefaultDrmSessionManager.this.preacquiredSessionReferences.remove(preacquiredSessionReference);
                preacquiredSessionReference.isReleased = true;
                return;
            case 13:
                ((DefaultDrmSession) this.f$0).release(null);
                return;
            case 14:
                run$androidx$media3$exoplayer$mediacodec$AsynchronousMediaCodecCallback$$ExternalSyntheticLambda0();
                return;
            case OffsetKt.Horizontal /* 15 */:
                PlaybackVideoGraphWrapper playbackVideoGraphWrapper = (PlaybackVideoGraphWrapper) this.f$0;
                playbackVideoGraphWrapper.pendingFlushCount--;
                return;
            case 16:
                ((MediaController) this.f$0).release();
                return;
            case 17:
                MediaControllerImplBase mediaControllerImplBase = (MediaControllerImplBase) this.f$0;
                mediaControllerImplBase.getClass();
                mediaControllerImplBase.controllerStub.controller.clear();
                return;
            case 18:
                ((NodeChain.Differ) this.f$0).release();
                return;
            case 19:
                try {
                    Process.setThreadPriority(10);
                } catch (Throwable th3) {
                    ResultKt.createFailure(th3);
                }
                ((Runnable) this.f$0).run();
                return;
            case 20:
                run$com$sonora$player$audio$SonoraAudioProcessor$$ExternalSyntheticLambda0();
                return;
            case 21:
                try {
                    ((File) this.f$0).delete();
                    return;
                } catch (Throwable th4) {
                    ResultKt.createFailure(th4);
                    return;
                }
            default:
                ArtworkStore artworkStore = (ArtworkStore) this.f$0;
                artworkStore.bumpPending.set(false);
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = artworkStore.revision$delegate;
                parcelableSnapshotMutableIntState.setIntValue(parcelableSnapshotMutableIntState.getIntValue() + 1);
                return;
        }
    }

    public /* synthetic */ ComponentDialog$$ExternalSyntheticLambda1(RealStrongMemoryCache realStrongMemoryCache, File file) {
        this.$r8$classId = 21;
        this.f$0 = file;
    }
}
