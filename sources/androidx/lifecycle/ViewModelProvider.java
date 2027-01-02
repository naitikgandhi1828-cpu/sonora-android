package androidx.lifecycle;

import android.R;
import android.app.Application;
import android.app.Notification;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.collection.ArraySetKt;
import androidx.collection.LongSparseArray;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import androidx.collection.internal.Lock;
import androidx.collection.internal.RuntimeHelpersKt;
import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.Animations;
import androidx.compose.animation.core.ArcSpline$Arc;
import androidx.compose.animation.core.FloatAnimationSpec;
import androidx.compose.animation.core.FloatSpringSpec;
import androidx.compose.animation.core.VectorizedFiniteAnimationSpec;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.DelegatingThemeAwareRippleNode;
import androidx.compose.material3.RippleConfiguration;
import androidx.compose.material3.RippleKt;
import androidx.compose.material3.RippleNodeFactory;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputChangeEventProducer$PointerInputData;
import androidx.compose.ui.input.pointer.PointerInputEventData;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity$HostCallbacks;
import androidx.fragment.app.FragmentManager$LaunchedFragmentInfo;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.lifecycle.viewmodel.CreationExtras$Empty;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher;
import androidx.media3.exoplayer.drm.FrameworkMediaDrm$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.image.ImageDecoder$Factory;
import androidx.media3.exoplayer.text.SubtitleDecoderFactory;
import androidx.media3.exoplayer.video.MediaCodecVideoRenderer;
import androidx.media3.exoplayer.video.VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda3;
import androidx.media3.exoplayer.video.VideoSink$Listener;
import coil.ImageLoader$Builder;
import coil.util.Bitmaps;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.common.zzf;
import com.google.android.gms.common.zzj;
import com.google.android.gms.common.zzk;
import com.google.android.gms.common.zzm;
import com.google.android.gms.common.zzn;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okhttp3.Headers;
import okhttp3.internal.http2.Hpack;
import okio.Path;

/* loaded from: classes.dex */
public class ViewModelProvider implements Animations, VectorizedFiniteAnimationSpec, ColorProducer, ActivityResultCallback, ImageDecoder$Factory, SubtitleDecoderFactory, VideoSink$Listener {
    public static ViewModelProvider zza;
    public final Object impl;

    public /* synthetic */ ViewModelProvider(Object obj) {
        this.impl = obj;
    }

    public static ViewModelProvider getInstance(Context context) {
        zzah.checkNotNull(context);
        synchronized (ViewModelProvider.class) {
            if (zza == null) {
                zzf zzfVar = zzn.zzc;
                synchronized (zzn.class) {
                    if (zzn.zzg == null) {
                        zzn.zzg = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                zza = new ViewModelProvider(context);
            }
        }
        return zza;
    }

    public static final zzj zza(PackageInfo packageInfo, zzj... zzjVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            zzk zzkVar = new zzk(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < zzjVarArr.length; i++) {
                if (zzjVarArr[i].equals(zzkVar)) {
                    return zzjVarArr[i];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean zzb(PackageInfo packageInfo, boolean z) {
        PackageInfo packageInfo2;
        if (z) {
            if (packageInfo == null) {
                packageInfo2 = null;
                if (packageInfo != null && packageInfo2.signatures != null) {
                    if ((!z ? zza(packageInfo2, zzm.zza) : zza(packageInfo2, zzm.zza[0])) == null) {
                        return true;
                    }
                }
                return false;
            }
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
        }
        packageInfo2 = packageInfo;
        if (packageInfo != null) {
            if ((!z ? zza(packageInfo2, zzm.zza) : zza(packageInfo2, zzm.zza[0])) == null) {
            }
        }
        return false;
    }

    public void add(Object obj, Object obj2) {
        MutableScatterMap mutableScatterMap = (MutableScatterMap) this.impl;
        int findInsertIndex = mutableScatterMap.findInsertIndex(obj);
        boolean z = findInsertIndex < 0;
        Object obj3 = z ? null : mutableScatterMap.values[findInsertIndex];
        if (obj3 != null) {
            if (obj3 instanceof MutableScatterSet) {
                ((MutableScatterSet) obj3).add(obj2);
            } else if (obj3 != obj2) {
                MutableScatterSet mutableScatterSet = new MutableScatterSet();
                mutableScatterSet.add(obj3);
                mutableScatterSet.add(obj2);
                obj2 = mutableScatterSet;
            }
            obj2 = obj3;
        }
        if (!z) {
            mutableScatterMap.values[findInsertIndex] = obj2;
            return;
        }
        int i = ~findInsertIndex;
        mutableScatterMap.keys[i] = obj;
        mutableScatterMap.values[i] = obj2;
    }

    public ViewModel get(Class cls) {
        String str;
        ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(cls);
        Class jClass = orCreateKotlinClass.jClass;
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        String str2 = null;
        if (!jClass.isAnonymousClass() && !jClass.isLocalClass()) {
            boolean isArray = jClass.isArray();
            HashMap hashMap = ClassReference.classFqNames;
            if (isArray) {
                Class<?> componentType = jClass.getComponentType();
                if (componentType.isPrimitive() && (str = (String) hashMap.get(componentType.getName())) != null) {
                    str2 = str.concat("Array");
                }
                if (str2 == null) {
                    str2 = "kotlin.Array";
                }
            } else {
                str2 = (String) hashMap.get(jClass.getName());
                if (str2 == null) {
                    str2 = jClass.getCanonicalName();
                }
            }
        }
        if (str2 != null) {
            return ((ImageLoader$Builder) this.impl).getViewModel$lifecycle_viewmodel_release(orCreateKotlinClass, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str2));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    public List getClosedCaptionFormats(Splitter splitter) {
        String str;
        int i;
        List list;
        ParsableByteArray parsableByteArray = new ParsableByteArray((byte[]) splitter.strategy);
        ArrayList arrayList = (ImmutableList) this.impl;
        while (parsableByteArray.bytesLeft() > 0) {
            int readUnsignedByte = parsableByteArray.readUnsignedByte();
            int readUnsignedByte2 = parsableByteArray.position + parsableByteArray.readUnsignedByte();
            if (readUnsignedByte == 134) {
                arrayList = new ArrayList();
                int readUnsignedByte3 = parsableByteArray.readUnsignedByte() & 31;
                for (int i2 = 0; i2 < readUnsignedByte3; i2++) {
                    String readString = parsableByteArray.readString(3, StandardCharsets.UTF_8);
                    int readUnsignedByte4 = parsableByteArray.readUnsignedByte();
                    boolean z = (readUnsignedByte4 & 128) != 0;
                    if (z) {
                        i = readUnsignedByte4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte readUnsignedByte5 = (byte) parsableByteArray.readUnsignedByte();
                    parsableByteArray.skipBytes(1);
                    if (z) {
                        boolean z2 = (readUnsignedByte5 & 64) != 0;
                        byte[] bArr = CodecSpecificDataUtil.NAL_START_CODE;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    Format.Builder builder = new Format.Builder();
                    builder.sampleMimeType = MimeTypes.normalizeMimeType(str);
                    builder.language = readString;
                    builder.accessibilityChannel = i;
                    builder.initializationData = list;
                    arrayList.add(new Format(builder));
                }
            }
            parsableByteArray.setPosition(readUnsignedByte2);
            arrayList = arrayList;
        }
        return arrayList;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public long getDurationNanos(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return ((MetadataRepo) this.impl).getDurationNanos(animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getEndVelocity(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return ((MetadataRepo) this.impl).getEndVelocity(animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return ((MetadataRepo) this.impl).getValueFromNanos(j, animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return ((MetadataRepo) this.impl).getVelocityFromNanos(j, animationVector, animationVector2, animationVector3);
    }

    public void hide() {
        View view = (View) this.impl;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // androidx.compose.ui.graphics.ColorProducer
    /* renamed from: invoke-0d7_KjU */
    public long mo248invoke0d7_KjU() {
        DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode = (DelegatingThemeAwareRippleNode) this.impl;
        long j = ((RippleNodeFactory) delegatingThemeAwareRippleNode.color.block).color;
        if (j != 16) {
            return j;
        }
        RippleConfiguration rippleConfiguration = (RippleConfiguration) Snake.currentValueOf(delegatingThemeAwareRippleNode, RippleKt.LocalRippleConfiguration);
        if (rippleConfiguration != null) {
            long j2 = rippleConfiguration.color;
            if (j2 != 16) {
                return j2;
            }
        }
        return ((Color) Snake.currentValueOf(delegatingThemeAwareRippleNode, ContentColorKt.LocalContentColor)).value;
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public boolean isInfinite() {
        ((MetadataRepo) this.impl).getClass();
        return false;
    }

    public void noteStateNotSaved() {
        ((FragmentActivity$HostCallbacks) this.impl).mFragmentManager.noteStateNotSaved();
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        ActivityResult activityResult = (ActivityResult) obj;
        FragmentManagerImpl fragmentManagerImpl = (FragmentManagerImpl) this.impl;
        FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl.mLaunchedFragments.pollFirst();
        if (fragmentManager$LaunchedFragmentInfo == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = fragmentManager$LaunchedFragmentInfo.mWho;
        Fragment findFragmentByWho = fragmentManagerImpl.mFragmentStore.findFragmentByWho(str);
        if (findFragmentByWho != null) {
            findFragmentByWho.onActivityResult(fragmentManager$LaunchedFragmentInfo.mRequestCode, activityResult.resultCode, activityResult.data);
        } else {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    @Override // androidx.media3.exoplayer.video.VideoSink$Listener
    public void onFirstFrameRendered() {
        MediaCodecVideoRenderer mediaCodecVideoRenderer = (MediaCodecVideoRenderer) this.impl;
        Surface surface = mediaCodecVideoRenderer.displaySurface;
        if (surface != null) {
            AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = mediaCodecVideoRenderer.eventDispatcher;
            Handler handler = audioRendererEventListener$EventDispatcher.handler;
            if (handler != null) {
                handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda3(audioRendererEventListener$EventDispatcher, surface, SystemClock.elapsedRealtime()));
            }
            mediaCodecVideoRenderer.haveReportedFirstFrameRenderedForCurrentSurface = true;
        }
    }

    @Override // androidx.media3.exoplayer.video.VideoSink$Listener
    public void onFrameDropped() {
        MediaCodecVideoRenderer mediaCodecVideoRenderer = (MediaCodecVideoRenderer) this.impl;
        if (mediaCodecVideoRenderer.displaySurface != null) {
            mediaCodecVideoRenderer.updateDroppedBufferCounters(0, 1);
        }
    }

    public LoaderManagerImpl produce(LoaderManagerImpl loaderManagerImpl, AndroidComposeView androidComposeView) {
        Object obj;
        boolean z;
        long j;
        long j2;
        ArrayList arrayList;
        int i;
        int i2;
        ArrayList arrayList2 = (ArrayList) loaderManagerImpl.mLifecycleOwner;
        LongSparseArray longSparseArray = new LongSparseArray(arrayList2.size());
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            PointerInputEventData pointerInputEventData = (PointerInputEventData) arrayList2.get(i3);
            long j3 = pointerInputEventData.id;
            LongSparseArray longSparseArray2 = (LongSparseArray) this.impl;
            int binarySearch = RuntimeHelpersKt.binarySearch(longSparseArray2.keys, longSparseArray2.size, j3);
            if (binarySearch < 0 || (obj = longSparseArray2.values[binarySearch]) == ArraySetKt.DELETED) {
                obj = null;
            }
            PointerInputChangeEventProducer$PointerInputData pointerInputChangeEventProducer$PointerInputData = (PointerInputChangeEventProducer$PointerInputData) obj;
            if (pointerInputChangeEventProducer$PointerInputData == null) {
                j2 = pointerInputEventData.uptime;
                j = pointerInputEventData.position;
                z = false;
            } else {
                long m489screenToLocalMKHz9U = androidComposeView.m489screenToLocalMKHz9U(pointerInputChangeEventProducer$PointerInputData.positionOnScreen);
                long j4 = pointerInputChangeEventProducer$PointerInputData.uptime;
                z = pointerInputChangeEventProducer$PointerInputData.down;
                j = m489screenToLocalMKHz9U;
                j2 = j4;
            }
            ArrayList arrayList3 = pointerInputEventData.historical;
            long j5 = pointerInputEventData.scrollDelta;
            long j6 = pointerInputEventData.originalEventPosition;
            long j7 = pointerInputEventData.id;
            longSparseArray.put(j7, new PointerInputChange(j7, pointerInputEventData.uptime, pointerInputEventData.position, pointerInputEventData.down, pointerInputEventData.pressure, j2, j, z, pointerInputEventData.type, arrayList3, j5, j6));
            long j8 = pointerInputEventData.id;
            boolean z2 = pointerInputEventData.down;
            if (z2) {
                i2 = i3;
                arrayList = arrayList2;
                i = size;
                longSparseArray2.put(j8, new PointerInputChangeEventProducer$PointerInputData(pointerInputEventData.uptime, pointerInputEventData.positionOnScreen, z2));
            } else {
                arrayList = arrayList2;
                i = size;
                i2 = i3;
                longSparseArray2.remove(j8);
            }
            i3 = i2 + 1;
            arrayList2 = arrayList;
            size = i;
        }
        return new LoaderManagerImpl(longSparseArray, 7, loaderManagerImpl);
    }

    public boolean remove(Object obj, Object obj2) {
        MutableScatterMap mutableScatterMap = (MutableScatterMap) this.impl;
        Object obj3 = mutableScatterMap.get(obj);
        if (obj3 == null) {
            return false;
        }
        if (!(obj3 instanceof MutableScatterSet)) {
            if (!obj3.equals(obj2)) {
                return false;
            }
            mutableScatterMap.remove(obj);
            return true;
        }
        MutableScatterSet mutableScatterSet = (MutableScatterSet) obj3;
        boolean remove = mutableScatterSet.remove(obj2);
        if (remove && mutableScatterSet.isEmpty()) {
            mutableScatterMap.remove(obj);
        }
        return remove;
    }

    public void removeScope(Object obj) {
        boolean z;
        MutableScatterMap mutableScatterMap = (MutableScatterMap) this.impl;
        long[] jArr = mutableScatterMap.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = mutableScatterMap.keys[i4];
                        Object obj3 = mutableScatterMap.values[i4];
                        if (obj3 instanceof MutableScatterSet) {
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>");
                            MutableScatterSet mutableScatterSet = (MutableScatterSet) obj3;
                            mutableScatterSet.remove(obj);
                            z = mutableScatterSet.isEmpty();
                        } else {
                            z = obj3 == obj;
                        }
                        if (z) {
                            mutableScatterMap.removeValueAt(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public void show() {
        View view;
        View view2 = (View) this.impl;
        if (view2 == null) {
            return;
        }
        if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
            view2.requestFocus();
            view = view2;
        } else {
            view = view2.getRootView().findFocus();
        }
        if (view == null) {
            view = view2.getRootView().findViewById(R.id.content);
        }
        if (view == null || !view.hasWindowFocus()) {
            return;
        }
        view.post(new ComponentDialog$$ExternalSyntheticLambda1(7, view));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0073, code lost:
    
        if (r1 >= 26) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:
    
        if (r1 >= 34) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int supportsFormat(Format format) {
        String str = format.sampleMimeType;
        if (str == null || !MimeTypes.isImage(str)) {
            return BaseRenderer.create(0, 0, 0, 0);
        }
        int i = Util.SDK_INT;
        String str2 = format.sampleMimeType;
        str2.getClass();
        int i2 = Util.SDK_INT;
        switch (str2) {
            case "image/avif":
                break;
            case "image/heic":
            case "image/heif":
                break;
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                break;
            default:
                return BaseRenderer.create(1, 0, 0, 0);
        }
        return BaseRenderer.create(4, 0, 0, 0);
    }

    public ViewModelProvider(Context context) {
        this.impl = context.getApplicationContext();
    }

    public interface Factory {
        default ViewModel create(Class cls) {
            throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
        }

        default ViewModel create(Class cls, MutableCreationExtras mutableCreationExtras) {
            return create(cls);
        }

        default ViewModel create(ClassReference classReference, MutableCreationExtras mutableCreationExtras) {
            return create(Bitmaps.getJavaClass(classReference), mutableCreationExtras);
        }
    }

    public ViewModelProvider(int i, boolean z) {
        int i2 = 10;
        switch (i) {
            case OffsetKt.Left /* 10 */:
                this.impl = new AndroidCanvas();
                break;
            case 11:
                this.impl = new LongSparseArray(10);
                break;
            case 20:
                this.impl = new FrameworkMediaDrm$$ExternalSyntheticLambda0(23);
                break;
            case 22:
                this.impl = new Path.Companion(i2);
                break;
            default:
                long[] jArr = ScatterMapKt.EmptyGroup;
                this.impl = new MutableScatterMap();
                break;
        }
    }

    public final class AndroidViewModelFactory extends Lock {
        public static final Lock APPLICATION_KEY = new Lock(23, false);
        public static AndroidViewModelFactory _instance;
        public final Application application;

        public AndroidViewModelFactory(Application application) {
            super(24, false);
            this.application = application;
        }

        @Override // androidx.collection.internal.Lock, androidx.lifecycle.ViewModelProvider.Factory
        public final ViewModel create(Class cls, MutableCreationExtras mutableCreationExtras) {
            if (this.application != null) {
                return create(cls);
            }
            Application application = (Application) ((LinkedHashMap) mutableCreationExtras.window).get(APPLICATION_KEY);
            if (application != null) {
                return create(cls, application);
            }
            if (AndroidViewModel.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.create(cls);
        }

        @Override // androidx.collection.internal.Lock, androidx.lifecycle.ViewModelProvider.Factory
        public final ViewModel create(Class cls) {
            Application application = this.application;
            if (application != null) {
                return create(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        public final ViewModel create(Class cls, Application application) {
            if (AndroidViewModel.class.isAssignableFrom(cls)) {
                try {
                    ViewModel viewModel = (ViewModel) cls.getConstructor(Application.class).newInstance(application);
                    Intrinsics.checkNotNullExpressionValue(viewModel, "{\n                try {\n…          }\n            }");
                    return viewModel;
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e);
                } catch (InstantiationException e2) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e2);
                } catch (NoSuchMethodException e3) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e3);
                } catch (InvocationTargetException e4) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e4);
                }
            }
            return super.create(cls);
        }
    }

    @Override // androidx.compose.animation.core.Animations
    public FloatAnimationSpec get(int i) {
        return (FloatSpringSpec) this.impl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r8 != 5) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0025, code lost:
    
        if (r6 == 1) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a A[LOOP:1: B:13:0x0038->B:14:0x003a, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewModelProvider(int[] iArr, float[] fArr, float[][] fArr2) {
        int length;
        int i;
        int length2 = fArr.length - 1;
        ArcSpline$Arc[][] arcSpline$ArcArr = new ArcSpline$Arc[length2][];
        int i2 = 1;
        int i3 = 1;
        for (int i4 = 0; i4 < length2; i4++) {
            int i5 = iArr[i4];
            int i6 = 3;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            i6 = 4;
                            if (i5 != 4) {
                                i6 = 5;
                            }
                        }
                    }
                    i2 = 2;
                    i3 = i2;
                    float[] fArr3 = fArr2[i4];
                    length = (fArr3.length % 2) + (fArr3.length / 2);
                    ArcSpline$Arc[] arcSpline$ArcArr2 = new ArcSpline$Arc[length];
                    i = 0;
                    while (i < length) {
                        int i7 = i * 2;
                        float f = fArr[i4];
                        int i8 = i4 + 1;
                        float f2 = fArr[i8];
                        float[] fArr4 = fArr2[i4];
                        float f3 = fArr4[i7];
                        int i9 = i7 + 1;
                        float f4 = fArr4[i9];
                        float[] fArr5 = fArr2[i8];
                        int i10 = i;
                        arcSpline$ArcArr2[i10] = new ArcSpline$Arc(i3, f, f2, f3, f4, fArr5[i7], fArr5[i9]);
                        i = i10 + 1;
                    }
                    arcSpline$ArcArr[i4] = arcSpline$ArcArr2;
                }
                i2 = 1;
                i3 = i2;
                float[] fArr32 = fArr2[i4];
                length = (fArr32.length % 2) + (fArr32.length / 2);
                ArcSpline$Arc[] arcSpline$ArcArr22 = new ArcSpline$Arc[length];
                i = 0;
                while (i < length) {
                }
                arcSpline$ArcArr[i4] = arcSpline$ArcArr22;
            }
            i3 = i6;
            float[] fArr322 = fArr2[i4];
            length = (fArr322.length % 2) + (fArr322.length / 2);
            ArcSpline$Arc[] arcSpline$ArcArr222 = new ArcSpline$Arc[length];
            i = 0;
            while (i < length) {
            }
            arcSpline$ArcArr[i4] = arcSpline$ArcArr222;
        }
        this.impl = arcSpline$ArcArr;
    }

    public ViewModelProvider(ViewModelStore store, Factory factory) {
        Intrinsics.checkNotNullParameter(store, "store");
        CreationExtras$Empty defaultCreationExtras = CreationExtras$Empty.INSTANCE;
        Intrinsics.checkNotNullParameter(defaultCreationExtras, "defaultCreationExtras");
        this.impl = new ImageLoader$Builder(store, factory, (BasePlayer) defaultCreationExtras);
    }

    public ViewModelProvider(Notification notification) {
        notification.getClass();
        this.impl = notification;
    }

    public ViewModelProvider(int i) {
        this.impl = new Hpack.Reader(i);
    }

    public ViewModelProvider(float f, float f2, AnimationVector animationVector) {
        Object viewModelProvider;
        if (animationVector != null) {
            viewModelProvider = new Headers.Builder(f, f2, animationVector);
        } else {
            viewModelProvider = new ViewModelProvider(f, f2);
        }
        this.impl = new MetadataRepo(viewModelProvider);
    }

    public ViewModelProvider(float f, float f2) {
        this.impl = new FloatSpringSpec(f, f2, 0.01f);
    }
}
