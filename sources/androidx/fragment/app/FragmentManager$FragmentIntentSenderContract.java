package androidx.fragment.app;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.media.MediaCodecInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.UserManager;
import androidx.activity.result.ActivityResult;
import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.foundation.gestures.DefaultFlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.LazyListStateKt$rememberLazyListState$1$1;
import androidx.compose.foundation.lazy.grid.GridCells$Adaptive;
import androidx.compose.foundation.lazy.grid.GridSlotCache;
import androidx.compose.foundation.lazy.grid.LazyGridMeasureResult;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.material3.MenuKt$DropdownMenuContent$2;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.InvertMatrixKt;
import androidx.compose.ui.scrollcapture.ScrollCapture$onScrollCaptureSearch$1;
import androidx.compose.ui.scrollcapture.ScrollCaptureCandidate;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.font.AndroidFontResolveInterceptor;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.FontWeightAdjustmentHelperApi31;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.core.view.WindowCompat;
import androidx.emoji2.text.flatbuffer.MetadataList;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.mediacodec.LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.extractor.ts.TsUtil;
import com.google.common.collect.RegularImmutableList;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class FragmentManager$FragmentIntentSenderContract {
    public static ImageVector _add = null;
    public static ImageVector _batteryChargingFull = null;
    public static ImageVector _collections = null;
    public static ImageVector _createNewFolder = null;
    public static ImageVector _download = null;
    public static ImageVector _folderOff = null;
    public static ImageVector _home = null;
    public static ImageVector _keyboardArrowLeft = null;
    public static ImageVector _localFireDepartment = null;
    public static ImageVector _palette = null;
    public static ImageVector _playCircle = null;
    public static ImageVector _removeCircleOutline = null;
    public static ImageVector _sdCard = null;
    public static ImageVector _speed = null;
    public static ImageVector _timer = null;
    public static ImageVector _undo = null;
    public static ImageVector _wifiOff = null;
    public static UserManager zza = null;
    public static volatile boolean zzb = false;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ FragmentManager$FragmentIntentSenderContract(int i) {
        this.$r8$classId = i;
    }

    public static final void LazyVerticalGrid(final GridCells$Adaptive gridCells$Adaptive, final Modifier modifier, LazyGridState lazyGridState, final PaddingValues paddingValues, boolean z, final Arrangement.Vertical vertical, final Arrangement.Horizontal horizontal, DefaultFlingBehavior defaultFlingBehavior, boolean z2, final Function1 function1, ComposerImpl composerImpl, final int i) {
        int i2;
        int i3;
        Object obj;
        LazyGridState lazyGridState2;
        DefaultFlingBehavior defaultFlingBehavior2;
        int i4;
        boolean z3;
        boolean z4;
        final LazyGridState lazyGridState3;
        final boolean z5;
        final DefaultFlingBehavior defaultFlingBehavior3;
        final boolean z6;
        int i5 = 3;
        int i6 = 1;
        composerImpl.startRestartGroup(1485410512);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(gridCells$Adaptive) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(paddingValues) ? 2048 : 1024;
        }
        int i7 = i2 | 24576;
        if ((i & 196608) == 0) {
            i7 |= composerImpl.changed(vertical) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i7 |= composerImpl.changed(horizontal) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i7 |= 4194304;
        }
        int i8 = i7 | 100663296;
        if ((805306368 & i) == 0) {
            i8 |= composerImpl.changedInstance(function1) ? 536870912 : 268435456;
        }
        int i9 = i8;
        if ((i9 & 306783379) == 306783378 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            lazyGridState3 = lazyGridState;
            z5 = z;
            defaultFlingBehavior3 = defaultFlingBehavior;
            z6 = z2;
        } else {
            composerImpl.startDefaults();
            int i10 = i & 1;
            Object obj2 = Composer$Companion.Empty;
            int i11 = 0;
            if (i10 == 0 || composerImpl.getDefaultsInvalid()) {
                LazyGridMeasureResult lazyGridMeasureResult = LazyGridStateKt.EmptyLazyGridLayoutInfo;
                Object[] objArr = new Object[0];
                LoaderManagerImpl loaderManagerImpl = LazyGridState.Saver;
                boolean changed = composerImpl.changed(0) | composerImpl.changed(0);
                Object rememberedValue = composerImpl.rememberedValue();
                if (changed || rememberedValue == obj2) {
                    rememberedValue = new LazyListStateKt$rememberLazyListState$1$1(i11, i11, i6);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                Function0 function0 = (Function0) rememberedValue;
                i3 = 0;
                obj = obj2;
                LazyGridState lazyGridState4 = (LazyGridState) MathHelpersKt.rememberSaveable(objArr, loaderManagerImpl, function0, composerImpl, 0, 4);
                DecayAnimationSpecImpl rememberSplineBasedDecay = SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(composerImpl);
                boolean changed2 = composerImpl.changed(rememberSplineBasedDecay);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (changed2 || rememberedValue2 == obj) {
                    rememberedValue2 = new DefaultFlingBehavior(rememberSplineBasedDecay);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                int i12 = i9 & (-29361025);
                lazyGridState2 = lazyGridState4;
                defaultFlingBehavior2 = (DefaultFlingBehavior) rememberedValue2;
                i4 = i12;
                z3 = true;
                z4 = false;
            } else {
                composerImpl.skipToGroupEnd();
                i4 = i9 & (-29361025);
                lazyGridState2 = lazyGridState;
                z4 = z;
                defaultFlingBehavior2 = defaultFlingBehavior;
                z3 = z2;
                i3 = 0;
                obj = obj2;
            }
            composerImpl.endDefaults();
            int i13 = i4 >> 3;
            int i14 = (i4 & 14) | ((i4 >> 15) & 112) | (i13 & 896);
            int i15 = (((((i14 & 14) ^ 6) <= 4 || !composerImpl.changed(gridCells$Adaptive)) && (i14 & 6) != 4) ? i3 : 1) | (((((i14 & 112) ^ 48) <= 32 || !composerImpl.changed(horizontal)) && (i14 & 48) != 32) ? i3 : 1);
            if ((((i14 & 896) ^ 384) <= 256 || !composerImpl.changed(paddingValues)) && (i14 & 384) != 256) {
                i6 = i3;
            }
            int i16 = i15 | i6;
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (i16 != 0 || rememberedValue3 == obj) {
                rememberedValue3 = new GridSlotCache(new MenuKt$DropdownMenuContent$2(paddingValues, gridCells$Adaptive, horizontal, i5));
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            int i17 = (i13 & 14) | 196608 | (i4 & 7168) | (57344 & i4) | (i13 & 29360128);
            int i18 = i4 << 9;
            WindowCompat.LazyGrid(modifier, lazyGridState2, (GridSlotCache) rememberedValue3, paddingValues, z4, defaultFlingBehavior2, z3, vertical, horizontal, function1, composerImpl, i17 | (234881024 & i18) | (i18 & 1879048192), (i4 >> 27) & 14);
            lazyGridState3 = lazyGridState2;
            z5 = z4;
            defaultFlingBehavior3 = defaultFlingBehavior2;
            z6 = z3;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Number) obj4).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    GridCells$Adaptive gridCells$Adaptive2 = GridCells$Adaptive.this;
                    Arrangement.Horizontal horizontal2 = horizontal;
                    DefaultFlingBehavior defaultFlingBehavior4 = defaultFlingBehavior3;
                    FragmentManager$FragmentIntentSenderContract.LazyVerticalGrid(gridCells$Adaptive2, modifier, lazyGridState3, paddingValues, z5, vertical, horizontal2, defaultFlingBehavior4, z6, function1, (ComposerImpl) obj3, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final long Size(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final long Velocity(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static Object access$000(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static final void checkElementIndex$runtime_release(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(Scale$$ExternalSyntheticOutline0.m(i, i2, "index: ", ", size: "));
        }
    }

    public static void checkNotNull(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final void checkPositionIndex$runtime_release(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(Scale$$ExternalSyntheticOutline0.m(i, i2, "index: ", ", size: "));
        }
    }

    public static final void checkRangeIndexes$runtime_release(int i, int i2, int i3) {
        if (i >= 0 && i2 <= i3) {
            if (i > i2) {
                throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(i, i2, "fromIndex: ", " > toIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
    }

    public static final FontFamilyResolverImpl createFontFamilyResolver(Context context) {
        Lock lock = new Lock(8, false);
        context.getApplicationContext();
        return new FontFamilyResolverImpl(lock, new AndroidFontResolveInterceptor(Build.VERSION.SDK_INT >= 31 ? FontWeightAdjustmentHelperApi31.INSTANCE.fontWeightAdjustment(context) : 0));
    }

    public static int evaluateH264RequiredSupport(boolean z) {
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
        try {
            Format.Builder builder = new Format.Builder();
            builder.sampleMimeType = MimeTypes.normalizeMimeType("video/avc");
            Format format = new Format(builder);
            if (format.sampleMimeType != null) {
                RegularImmutableList decoderInfosSoftMatch = MediaCodecUtil.getDecoderInfosSoftMatch(LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0.DEFAULT$1, format, z, false);
                for (int i = 0; i < decoderInfosSoftMatch.size; i++) {
                    if (((androidx.media3.exoplayer.mediacodec.MediaCodecInfo) decoderInfosSoftMatch.get(i)).capabilities != null && ((androidx.media3.exoplayer.mediacodec.MediaCodecInfo) decoderInfosSoftMatch.get(i)).capabilities.getVideoCapabilities() != null && (supportedPerformancePoints = ((androidx.media3.exoplayer.mediacodec.MediaCodecInfo) decoderInfosSoftMatch.get(i)).capabilities.getVideoCapabilities().getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
                        for (int i2 = 0; i2 < supportedPerformancePoints.size(); i2++) {
                            if (supportedPerformancePoints.get(i2).covers(performancePoint)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (MediaCodecUtil.DecoderQueryException unused) {
        }
        return 0;
    }

    /* renamed from: getCenter-uvyYCjk, reason: not valid java name */
    public static final long m614getCenteruvyYCjk(long j) {
        if (j != 9205357640488583168L) {
            return TsUtil.Offset(Float.intBitsToFloat((int) (j >> 32)) / 2.0f, Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f);
        }
        throw new IllegalStateException("Size is unspecified");
    }

    /* renamed from: modulate-DxMtmZc, reason: not valid java name */
    public static final long m615modulateDxMtmZc(float f, long j) {
        return (Float.isNaN(f) || f >= 1.0f) ? j : Scale$$ExternalSyntheticOutline0.m(f, j, j);
    }

    public static MetadataList read(MappedByteBuffer mappedByteBuffer) {
        long j;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i = duplicate.getShort() & 65535;
        if (i > 100) {
            throw new IOException("Cannot read metadata.");
        }
        duplicate.position(duplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = duplicate.getInt();
            duplicate.position(duplicate.position() + 4);
            j = duplicate.getInt() & 4294967295L;
            duplicate.position(duplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            duplicate.position(duplicate.position() + ((int) (j - duplicate.position())));
            duplicate.position(duplicate.position() + 12);
            long j2 = duplicate.getInt() & 4294967295L;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = duplicate.getInt();
                long j3 = duplicate.getInt() & 4294967295L;
                duplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    duplicate.position((int) (j3 + j));
                    MetadataList metadataList = new MetadataList();
                    duplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int position = duplicate.position() + duplicate.getInt(duplicate.position());
                    metadataList.bb = duplicate;
                    metadataList.bb_pos = position;
                    int i6 = position - duplicate.getInt(position);
                    metadataList.vtable_start = i6;
                    metadataList.vtable_size = ((ByteBuffer) metadataList.bb).getShort(i6);
                    return metadataList;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static final void visitScrollCaptureCandidates(SemanticsNode semanticsNode, int i, ScrollCapture$onScrollCaptureSearch$1 scrollCapture$onScrollCaptureSearch$1) {
        MutableVector mutableVector = new MutableVector(new SemanticsNode[16]);
        List children$ui_release = semanticsNode.getChildren$ui_release(false, false, false);
        while (true) {
            mutableVector.addAll(mutableVector.size, children$ui_release);
            while (mutableVector.isNotEmpty()) {
                SemanticsNode semanticsNode2 = (SemanticsNode) mutableVector.removeAt(mutableVector.size - 1);
                if (InvertMatrixKt.isVisible(semanticsNode2)) {
                    SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.Disabled;
                    SemanticsConfiguration semanticsConfiguration = semanticsNode2.unmergedConfig;
                    LinkedHashMap linkedHashMap = semanticsConfiguration.props;
                    if (linkedHashMap.containsKey(semanticsPropertyKey)) {
                        continue;
                    } else {
                        NodeCoordinator findCoordinatorToGetBounds$ui_release = semanticsNode2.findCoordinatorToGetBounds$ui_release();
                        if (findCoordinatorToGetBounds$ui_release == null) {
                            TsUtil.throwIllegalStateExceptionForNullCheck("Expected semantics node to have a coordinator.");
                            throw null;
                        }
                        Rect boundsInWindow = LayoutIdKt.boundsInWindow(findCoordinatorToGetBounds$ui_release);
                        int round = Math.round(boundsInWindow.left);
                        int round2 = Math.round(boundsInWindow.top);
                        int round3 = Math.round(boundsInWindow.right);
                        int round4 = Math.round(boundsInWindow.bottom);
                        IntRect intRect = new IntRect(round, round2, round3, round4);
                        if (round < round3 && round2 < round4) {
                            Object obj = semanticsConfiguration.props.get(SemanticsActions.ScrollByOffset);
                            if (obj == null) {
                                obj = null;
                            }
                            Function2 function2 = (Function2) obj;
                            Object obj2 = linkedHashMap.get(SemanticsProperties.VerticalScrollAxisRange);
                            ScrollAxisRange scrollAxisRange = (ScrollAxisRange) (obj2 != null ? obj2 : null);
                            if (function2 == null || scrollAxisRange == null || ((Number) scrollAxisRange.maxValue.invoke()).floatValue() <= 0.0f) {
                                children$ui_release = semanticsNode2.getChildren$ui_release(false, false, false);
                            } else {
                                int i2 = i + 1;
                                scrollCapture$onScrollCaptureSearch$1.invoke(new ScrollCaptureCandidate(semanticsNode2, i2, intRect, findCoordinatorToGetBounds$ui_release));
                                visitScrollCaptureCandidates(semanticsNode2, i2, scrollCapture$onScrollCaptureSearch$1);
                            }
                        }
                    }
                }
            }
            return;
        }
    }

    public static void writeTypedObject(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public final Object parseResult(Intent intent, int i) {
        List arrayList;
        switch (this.$r8$classId) {
            case 1:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    break;
                }
                break;
            case 2:
                if (i != -1) {
                    intent = null;
                }
                EmptyList emptyList = EmptyList.INSTANCE;
                if (intent != null) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Uri data = intent.getData();
                    if (data != null) {
                        linkedHashSet.add(data);
                    }
                    ClipData clipData = intent.getClipData();
                    if (clipData != null || !linkedHashSet.isEmpty()) {
                        if (clipData != null) {
                            int itemCount = clipData.getItemCount();
                            for (int i2 = 0; i2 < itemCount; i2++) {
                                Uri uri = clipData.getItemAt(i2).getUri();
                                if (uri != null) {
                                    linkedHashSet.add(uri);
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 3:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    Uri data2 = intent.getData();
                    if (data2 == null) {
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        Uri data3 = intent.getData();
                        if (data3 != null) {
                            linkedHashSet2.add(data3);
                        }
                        ClipData clipData2 = intent.getClipData();
                        if (clipData2 == null && linkedHashSet2.isEmpty()) {
                            arrayList = EmptyList.INSTANCE;
                        } else {
                            if (clipData2 != null) {
                                int itemCount2 = clipData2.getItemCount();
                                for (int i3 = 0; i3 < itemCount2; i3++) {
                                    Uri uri2 = clipData2.getItemAt(i3).getUri();
                                    if (uri2 != null) {
                                        linkedHashSet2.add(uri2);
                                    }
                                }
                            }
                            arrayList = new ArrayList(linkedHashSet2);
                        }
                        data2 = (Uri) CollectionsKt.firstOrNull(arrayList);
                    }
                    break;
                }
                break;
            case 4:
                EmptyMap emptyMap = EmptyMap.INSTANCE;
                if (i == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList2 = new ArrayList(intArrayExtra.length);
                        for (int i4 : intArrayExtra) {
                            arrayList2.add(Boolean.valueOf(i4 == 0));
                        }
                        ArrayList filterNotNull = ArraysKt.filterNotNull(stringArrayExtra);
                        Iterator it = filterNotNull.iterator();
                        Iterator it2 = arrayList2.iterator();
                        ArrayList arrayList3 = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(filterNotNull, 10), CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10)));
                        while (it.hasNext() && it2.hasNext()) {
                            arrayList3.add(new Pair(it.next(), it2.next()));
                        }
                        break;
                    }
                }
                break;
            case OffsetKt.Right /* 5 */:
                if (intent == null || i != -1) {
                    break;
                } else {
                    int[] intArrayExtra2 = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    boolean z = false;
                    if (intArrayExtra2 != null) {
                        int length = intArrayExtra2.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 < length) {
                                if (intArrayExtra2[i5] == 0) {
                                    z = true;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                    break;
                }
                break;
        }
        return new ActivityResult(intent, i);
    }
}
