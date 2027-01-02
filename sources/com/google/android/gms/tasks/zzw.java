package com.google.android.gms.tasks;

import androidx.collection.LongSparseArray;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.interaction.DragInteraction$Cancel;
import androidx.compose.foundation.interaction.DragInteraction$Start;
import androidx.compose.foundation.interaction.DragInteraction$Stop;
import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.FocusInteraction$Unfocus;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.HoverInteraction$Exit;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.material.ripple.RippleAlpha;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.material.ripple.StateLayer$handleInteraction$1;
import androidx.compose.material.ripple.StateLayer$handleInteraction$2;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.input.pointer.Node;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.node.HitTestResult;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.IllegalSeekPositionException;
import coil.ImageLoader$Builder;
import coil.network.HttpException;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.tasks.zzw;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import okhttp3.Response;
import okhttp3.internal.connection.ExchangeFinder;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealResponseBody;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;
import okio.Buffer;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* loaded from: classes.dex */
public final class zzw {
    public Object zza;
    public boolean zzc;
    public Object zzf;
    public Object zze = AnimatableKt.Animatable$default(0.0f);
    public Object zzb = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public zzw(Function0 function0, boolean z) {
        this.zzc = z;
        this.zza = (Lambda) function0;
    }

    public IOException bodyComplete(boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            trackFailure(iOException);
        }
        RealCall call = (RealCall) this.zza;
        if (z2) {
            if (iOException != null) {
                Intrinsics.checkNotNullParameter(call, "call");
            } else {
                Intrinsics.checkNotNullParameter(call, "call");
            }
        }
        if (z) {
            if (iOException != null) {
                Intrinsics.checkNotNullParameter(call, "call");
            } else {
                Intrinsics.checkNotNullParameter(call, "call");
            }
        }
        return call.messageDone$okhttp(this, z2, z, iOException);
    }

    /* renamed from: drawStateLayer-mxwnekA, reason: not valid java name */
    public void m673drawStateLayermxwnekA(LayoutNodeDrawScope layoutNodeDrawScope, float f, long j) {
        long Color;
        float floatValue = ((Number) ((Animatable) this.zze).getValue()).floatValue();
        if (floatValue > 0.0f) {
            Color = ColorKt.Color(Color.m319getRedimpl(j), Color.m318getGreenimpl(j), Color.m316getBlueimpl(j), floatValue, Color.m317getColorSpaceimpl(j));
            if (!this.zzc) {
                layoutNodeDrawScope.mo368drawCircleVaOC9Bg(Color, f, (r20 & 4) != 0 ? layoutNodeDrawScope.mo390getCenterF1C5BW0() : 0L, (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
                return;
            }
            CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
            float m294getWidthimpl = Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc());
            float m292getHeightimpl = Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc());
            ImageLoader$Builder imageLoader$Builder = canvasDrawScope.drawContext;
            long m649getSizeNHjbRc = imageLoader$Builder.m649getSizeNHjbRc();
            imageLoader$Builder.getCanvas().save();
            try {
                ((DrawResult) imageLoader$Builder.applicationContext).m246clipRectN_I0leg(0.0f, 0.0f, m294getWidthimpl, m292getHeightimpl, 1);
                layoutNodeDrawScope.mo368drawCircleVaOC9Bg(Color, f, (r20 & 4) != 0 ? layoutNodeDrawScope.mo390getCenterF1C5BW0() : 0L, (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
            } finally {
                Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder, m649getSizeNHjbRc);
            }
        }
    }

    public Exception getException() {
        Exception exc;
        synchronized (this.zza) {
            exc = (Exception) this.zzf;
        }
        return exc;
    }

    public Object getResult() {
        Object obj;
        synchronized (this.zza) {
            try {
                zzah.checkState("Task is not yet complete", this.zzc);
                Exception exc = (Exception) this.zzf;
                if (exc != null) {
                    throw new HttpException(exc);
                }
                obj = this.zze;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public void handleInteraction$material_ripple_release(Interaction interaction, CoroutineScope coroutineScope) {
        boolean z = interaction instanceof HoverInteraction$Enter;
        ArrayList arrayList = (ArrayList) this.zzb;
        if (z) {
            arrayList.add(interaction);
        } else if (interaction instanceof HoverInteraction$Exit) {
            arrayList.remove(((HoverInteraction$Exit) interaction).enter);
        } else if (interaction instanceof FocusInteraction$Focus) {
            arrayList.add(interaction);
        } else if (interaction instanceof FocusInteraction$Unfocus) {
            arrayList.remove(((FocusInteraction$Unfocus) interaction).focus);
        } else if (interaction instanceof DragInteraction$Start) {
            arrayList.add(interaction);
        } else if (interaction instanceof DragInteraction$Stop) {
            arrayList.remove(((DragInteraction$Stop) interaction).start);
        } else if (!(interaction instanceof DragInteraction$Cancel)) {
            return;
        } else {
            arrayList.remove(((DragInteraction$Cancel) interaction).start);
        }
        Interaction interaction2 = (Interaction) CollectionsKt.lastOrNull(arrayList);
        if (Intrinsics.areEqual((Interaction) this.zzf, interaction2)) {
            return;
        }
        if (interaction2 != null) {
            RippleAlpha rippleAlpha = (RippleAlpha) ((Lambda) this.zza).invoke();
            float f = z ? rippleAlpha.hoveredAlpha : interaction instanceof FocusInteraction$Focus ? rippleAlpha.focusedAlpha : interaction instanceof DragInteraction$Start ? rippleAlpha.draggedAlpha : 0.0f;
            TweenSpec tweenSpec = RippleKt.DefaultTweenSpec;
            boolean z2 = interaction2 instanceof HoverInteraction$Enter;
            TweenSpec tweenSpec2 = RippleKt.DefaultTweenSpec;
            if (!z2) {
                if (interaction2 instanceof FocusInteraction$Focus) {
                    tweenSpec2 = new TweenSpec(45, EasingKt.LinearEasing, 2);
                } else if (interaction2 instanceof DragInteraction$Start) {
                    tweenSpec2 = new TweenSpec(45, EasingKt.LinearEasing, 2);
                }
            }
            JobKt.launch$default(coroutineScope, null, null, new StateLayer$handleInteraction$1(this, f, tweenSpec2, null), 3);
        } else {
            Interaction interaction3 = (Interaction) this.zzf;
            TweenSpec tweenSpec3 = RippleKt.DefaultTweenSpec;
            boolean z3 = interaction3 instanceof HoverInteraction$Enter;
            TweenSpec tweenSpec4 = RippleKt.DefaultTweenSpec;
            if (!z3 && !(interaction3 instanceof FocusInteraction$Focus) && (interaction3 instanceof DragInteraction$Start)) {
                tweenSpec4 = new TweenSpec(150, EasingKt.LinearEasing, 2);
            }
            JobKt.launch$default(coroutineScope, null, null, new StateLayer$handleInteraction$2(this, tweenSpec4, null), 3);
        }
        this.zzf = interaction2;
    }

    public boolean isSuccessful() {
        boolean z;
        synchronized (this.zza) {
            z = false;
            if (this.zzc && ((Exception) this.zzf) == null) {
                z = true;
            }
        }
        return z;
    }

    public RealResponseBody openResponseBody(Response response) {
        ExchangeCodec exchangeCodec = (ExchangeCodec) this.zzb;
        try {
            String header$default = Response.header$default("Content-Type", response);
            final long reportedContentLength = exchangeCodec.reportedContentLength(response);
            final Source openResponseBodySource = exchangeCodec.openResponseBodySource(response);
            return new RealResponseBody(header$default, reportedContentLength, Okio.buffer(new ForwardingSource(this, openResponseBodySource, reportedContentLength) { // from class: okhttp3.internal.connection.Exchange$ResponseBodySource
                public long bytesReceived;
                public boolean closed;
                public boolean completed;
                public final long contentLength;
                public boolean invokeStartEvent;
                public final /* synthetic */ zzw this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(openResponseBodySource);
                    Intrinsics.checkNotNullParameter(openResponseBodySource, "delegate");
                    this.this$0 = this;
                    this.contentLength = reportedContentLength;
                    this.invokeStartEvent = true;
                    if (reportedContentLength == 0) {
                        complete(null);
                    }
                }

                @Override // okio.ForwardingSource, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    if (this.closed) {
                        return;
                    }
                    this.closed = true;
                    try {
                        super.close();
                        complete(null);
                    } catch (IOException e) {
                        throw complete(e);
                    }
                }

                public final IOException complete(IOException iOException) {
                    if (this.completed) {
                        return iOException;
                    }
                    this.completed = true;
                    zzw zzwVar = this.this$0;
                    if (iOException == null && this.invokeStartEvent) {
                        this.invokeStartEvent = false;
                        zzwVar.getClass();
                        RealCall call = (RealCall) zzwVar.zza;
                        Intrinsics.checkNotNullParameter(call, "call");
                    }
                    return zzwVar.bodyComplete(true, false, iOException);
                }

                @Override // okio.ForwardingSource, okio.Source
                public final long read(Buffer sink, long j) {
                    Intrinsics.checkNotNullParameter(sink, "sink");
                    if (this.closed) {
                        throw new IllegalStateException("closed");
                    }
                    try {
                        long read = this.delegate.read(sink, j);
                        if (this.invokeStartEvent) {
                            this.invokeStartEvent = false;
                            zzw zzwVar = this.this$0;
                            zzwVar.getClass();
                            RealCall call = (RealCall) zzwVar.zza;
                            Intrinsics.checkNotNullParameter(call, "call");
                        }
                        if (read == -1) {
                            complete(null);
                            return -1L;
                        }
                        long j2 = this.bytesReceived + read;
                        long j3 = this.contentLength;
                        if (j3 == -1 || j2 <= j3) {
                            this.bytesReceived = j2;
                            if (j2 == j3) {
                                complete(null);
                            }
                            return read;
                        }
                        throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
                    } catch (IOException e) {
                        throw complete(e);
                    }
                }
            }), 0);
        } catch (IOException e) {
            RealCall call = (RealCall) this.zza;
            Intrinsics.checkNotNullParameter(call, "call");
            trackFailure(e);
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: process-BIzXfog, reason: not valid java name */
    public int m674processBIzXfog(LoaderManagerImpl loaderManagerImpl, AndroidComposeView androidComposeView, boolean z) {
        Object[] objArr;
        ImageLoader$Builder imageLoader$Builder;
        int i;
        HitTestResult hitTestResult = (HitTestResult) this.zzf;
        if (this.zzc) {
            return 0;
        }
        try {
            this.zzc = true;
            LoaderManagerImpl produce = ((ViewModelProvider) this.zzb).produce(loaderManagerImpl, androidComposeView);
            LongSparseArray longSparseArray = (LongSparseArray) produce.mLifecycleOwner;
            int size = longSparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                PointerInputChange pointerInputChange = (PointerInputChange) longSparseArray.valueAt(i2);
                if (!pointerInputChange.pressed && !pointerInputChange.previousPressed) {
                }
                objArr = false;
                break;
            }
            objArr = true;
            int size2 = longSparseArray.size();
            int i3 = 0;
            while (true) {
                imageLoader$Builder = (ImageLoader$Builder) this.zze;
                if (i3 >= size2) {
                    break;
                }
                PointerInputChange pointerInputChange2 = (PointerInputChange) longSparseArray.valueAt(i3);
                if (objArr != false || PointerType.changedToDownIgnoreConsumed(pointerInputChange2)) {
                    ((LayoutNode) this.zza).m441hitTestM_7yMNQ$ui_release(pointerInputChange2.position, (HitTestResult) this.zzf, PointerType.m408equalsimpl0$1(pointerInputChange2.type, 1), true);
                    if (!hitTestResult.isEmpty()) {
                        imageLoader$Builder.m646addHitPathQJqDSyo(pointerInputChange2.id, hitTestResult, PointerType.changedToDownIgnoreConsumed(pointerInputChange2));
                        hitTestResult.clear();
                    }
                }
                i3++;
            }
            ((DrawResult) imageLoader$Builder.defaults).removeDetachedPointerInputModifierNodes();
            boolean dispatchChanges = imageLoader$Builder.dispatchChanges(produce, z);
            int size3 = longSparseArray.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size3) {
                    i = 0;
                    break;
                }
                PointerInputChange pointerInputChange3 = (PointerInputChange) longSparseArray.valueAt(i4);
                if (!Offset.m279equalsimpl0(PointerType.positionChangeInternal(pointerInputChange3, true), 0L) && pointerInputChange3.isConsumed()) {
                    i = 2;
                    break;
                }
                i4++;
            }
            int i5 = (dispatchChanges ? 1 : 0) | i;
            this.zzc = false;
            return i5;
        } catch (Throwable th) {
            this.zzc = false;
            throw th;
        }
    }

    public void processCancel() {
        if (this.zzc) {
            return;
        }
        LongSparseArray longSparseArray = (LongSparseArray) ((ViewModelProvider) this.zzb).impl;
        int i = longSparseArray.size;
        Object[] objArr = longSparseArray.values;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            objArr[i3] = null;
        }
        longSparseArray.size = 0;
        longSparseArray.garbage = false;
        ImageLoader$Builder imageLoader$Builder = (ImageLoader$Builder) this.zze;
        MutableVector mutableVector = (MutableVector) ((DrawResult) imageLoader$Builder.defaults).block;
        int i4 = mutableVector.size;
        if (i4 > 0) {
            Object[] objArr2 = mutableVector.content;
            do {
                ((Node) objArr2[i2]).dispatchCancel();
                i2++;
            } while (i2 < i4);
        }
        ((MutableVector) ((DrawResult) imageLoader$Builder.defaults).block).clear();
    }

    public Response.Builder readResponseHeaders(boolean z) {
        try {
            Response.Builder readResponseHeaders = ((ExchangeCodec) this.zzb).readResponseHeaders(z);
            if (readResponseHeaders != null) {
                readResponseHeaders.exchange = this;
            }
            return readResponseHeaders;
        } catch (IOException e) {
            RealCall call = (RealCall) this.zza;
            Intrinsics.checkNotNullParameter(call, "call");
            trackFailure(e);
            throw e;
        }
    }

    public void trackFailure(IOException iOException) {
        this.zzc = true;
        ((ExchangeFinder) this.zze).trackFailure(iOException);
        RealConnection connection = ((ExchangeCodec) this.zzb).getConnection();
        RealCall call = (RealCall) this.zza;
        synchronized (connection) {
            try {
                Intrinsics.checkNotNullParameter(call, "call");
                if (!(iOException instanceof StreamResetException)) {
                    if (!(connection.http2Connection != null) || (iOException instanceof ConnectionShutdownException)) {
                        connection.noNewExchanges = true;
                        if (connection.successCount == 0) {
                            RealConnection.connectFailed$okhttp(call.client, connection.route, iOException);
                            connection.routeFailureCount++;
                        }
                    }
                } else if (((StreamResetException) iOException).errorCode == 8) {
                    int i = connection.refusedStreamCount + 1;
                    connection.refusedStreamCount = i;
                    if (i > 1) {
                        connection.noNewExchanges = true;
                        connection.routeFailureCount++;
                    }
                } else if (((StreamResetException) iOException).errorCode != 9 || !call.canceled) {
                    connection.noNewExchanges = true;
                    connection.routeFailureCount++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void zzh() {
        boolean z;
        if (this.zzc) {
            int i = IllegalSeekPositionException.$r8$clinit;
            synchronized (this.zza) {
                z = this.zzc;
            }
            if (!z) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception exception = getException();
        }
    }

    public void zzi() {
        synchronized (this.zza) {
            try {
                if (this.zzc) {
                    ((zzr) this.zzb).zzb(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
