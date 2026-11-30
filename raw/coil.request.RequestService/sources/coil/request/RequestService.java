package coil.request;

/* loaded from: classes.dex */
public final class RequestService implements okhttp3.Dns, kotlinx.coroutines.flow.Flow {
    public final java.lang.Object systemCallbacks;

    public RequestService(int r3) {
            r2 = this;
            switch(r3) {
                case 5: goto L38;
                case 7: goto L26;
                case 12: goto L19;
                case 13: goto Le;
                default: goto L3;
            }
        L3:
            r2.<init>()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            r2.systemCallbacks = r3
            return
        Le:
            r2.<init>()
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r2.systemCallbacks = r3
            return
        L19:
            r2.<init>()
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r0 = 16
            r3.<init>(r0)
            r2.systemCallbacks = r3
            return
        L26:
            com.sonora.player.audio.dsp.DspEngine r3 = new com.sonora.player.audio.dsp.DspEngine
            r3.<init>()
            r2.<init>()
            r2.systemCallbacks = r3
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3.midSongAfterNanos = r0
            return
        L38:
            r2.<init>()
            java.util.concurrent.CountDownLatch r3 = new java.util.concurrent.CountDownLatch
            r0 = 1
            r3.<init>(r0)
            r2.systemCallbacks = r3
            return
    }

    public RequestService(coil.RealImageLoader r1, coil.request.RequestService r2) {
            r0 = this;
            r0.<init>()
            r0.systemCallbacks = r1
            return
    }

    public RequestService(coil.RealImageLoader r1, coil.util.SystemCallbacks r2) {
            r0 = this;
            r0.<init>()
            r0.systemCallbacks = r2
            return
    }

    public /* synthetic */ RequestService(java.lang.Object r1) {
            r0 = this;
            r0.systemCallbacks = r1
            r0.<init>()
            return
    }

    public static coil.request.ErrorResult errorResult(coil.request.ImageRequest r4, java.lang.Throwable r5) {
            coil.request.ErrorResult r0 = new coil.request.ErrorResult
            boolean r1 = r5 instanceof coil.request.NullRequestDataException
            if (r1 == 0) goto L11
            coil.request.DefaultRequestOptions r1 = r4.defaults
            android.graphics.drawable.Drawable r2 = r1.fallback
            coil.request.DefaultRequestOptions r3 = coil.util.Requests.DEFAULT_REQUEST_OPTIONS
            if (r2 != 0) goto L17
            android.graphics.drawable.Drawable r2 = r1.error
            goto L17
        L11:
            coil.request.DefaultRequestOptions r1 = r4.defaults
            android.graphics.drawable.Drawable r2 = r1.error
            coil.request.DefaultRequestOptions r1 = coil.util.Requests.DEFAULT_REQUEST_OPTIONS
        L17:
            r0.<init>(r2, r4, r5)
            return r0
    }

    public static coil.request.SuccessResult newResult(coil.intercept.RealInterceptorChain r9, coil.request.ImageRequest r10, coil.memory.MemoryCache$Key r11, coil.memory.MemoryCache$Value r12) {
            coil.request.SuccessResult r8 = new coil.request.SuccessResult
            android.graphics.Bitmap r0 = r12.bitmap
            android.content.Context r1 = r10.context
            android.content.res.Resources r1 = r1.getResources()
            android.graphics.drawable.BitmapDrawable r2 = new android.graphics.drawable.BitmapDrawable
            r2.<init>(r1, r0)
            coil.decode.DataSource r3 = coil.decode.DataSource.MEMORY_CACHE
            java.lang.String r0 = "coil#disk_cache_key"
            java.util.Map r12 = r12.extras
            java.lang.Object r0 = r12.get(r0)
            boolean r1 = r0 instanceof java.lang.String
            r4 = 0
            if (r1 == 0) goto L22
            java.lang.String r0 = (java.lang.String) r0
            r5 = r0
            goto L23
        L22:
            r5 = r4
        L23:
            java.lang.String r0 = "coil#is_sampled"
            java.lang.Object r12 = r12.get(r0)
            boolean r0 = r12 instanceof java.lang.Boolean
            if (r0 == 0) goto L30
            r4 = r12
            java.lang.Boolean r4 = (java.lang.Boolean) r4
        L30:
            r12 = 0
            if (r4 == 0) goto L39
            boolean r0 = r4.booleanValue()
            r6 = r0
            goto L3a
        L39:
            r6 = r12
        L3a:
            android.graphics.Bitmap$Config r0 = coil.util.Utils.DEFAULT_BITMAP_CONFIG
            if (r9 == 0) goto L45
            boolean r9 = r9.isPlaceholderCached
            if (r9 == 0) goto L45
            r9 = 1
            r7 = r9
            goto L46
        L45:
            r7 = r12
        L46:
            r0 = r8
            r1 = r2
            r2 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public static int stars(androidx.media3.common.Rating r3) {
            boolean r0 = r3 instanceof androidx.media3.common.StarRating
            r1 = 0
            if (r0 == 0) goto L8
            androidx.media3.common.StarRating r3 = (androidx.media3.common.StarRating) r3
            goto L9
        L8:
            r3 = r1
        L9:
            r0 = 0
            if (r3 == 0) goto L20
            boolean r2 = r3.isRated()
            if (r2 == 0) goto L13
            r1 = r3
        L13:
            if (r1 == 0) goto L20
            float r3 = r1.starRating
            int r3 = kotlin.math.MathKt.roundToInt(r3)
            r1 = 5
            int r0 = coil.util.Collections.coerceIn(r3, r0, r1)
        L20:
            return r0
    }

    @Override // kotlinx.coroutines.flow.Flow
    public java.lang.Object collect(kotlinx.coroutines.flow.FlowCollector r7, kotlin.coroutines.Continuation r8) {
            r6 = this;
            boolean r0 = r8 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1
            if (r0 == 0) goto L13
            r0 = r8
            kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r6 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L29
            goto L5f
        L29:
            r7 = move-exception
            goto L5b
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = new java.lang.Object
            r8.<init>()
            kotlin.jvm.internal.Ref$IntRef r2 = new kotlin.jvm.internal.Ref$IntRef
            r2.<init>()
            java.lang.Object r6 = r6.systemCallbacks     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L58
            okhttp3.ConnectionPool r6 = (okhttp3.ConnectionPool) r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L58
            kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1 r4 = new kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L55
            r5 = 0
            r4.<init>(r2, r7, r8, r5)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L55
            r0.L$0 = r8     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L55
            r0.label = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L55
            java.lang.Object r6 = r6.collect(r4, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L55
            if (r6 != r1) goto L5f
            return r1
        L55:
            r7 = move-exception
        L56:
            r6 = r8
            goto L5b
        L58:
            r6 = move-exception
            r7 = r6
            goto L56
        L5b:
            java.lang.Object r8 = r7.owner
            if (r8 != r6) goto L62
        L5f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L62:
            throw r7
    }

    public coil.disk.RealDiskCache.RealSnapshot commitAndOpenSnapshot$1() {
            r2 = this;
            java.lang.Object r2 = r2.systemCallbacks
            coil.disk.DiskLruCache$Editor r2 = (coil.disk.DiskLruCache.Editor) r2
            java.lang.Object r0 = r2.this$0
            coil.disk.DiskLruCache r0 = (coil.disk.DiskLruCache) r0
            monitor-enter(r0)
            r1 = 1
            r2.complete(r1)     // Catch: java.lang.Throwable -> L22
            java.lang.Object r2 = r2.entry     // Catch: java.lang.Throwable -> L22
            coil.disk.DiskLruCache$Entry r2 = (coil.disk.DiskLruCache.Entry) r2     // Catch: java.lang.Throwable -> L22
            java.lang.String r2 = r2.key     // Catch: java.lang.Throwable -> L22
            coil.disk.DiskLruCache$Snapshot r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L22
            monitor-exit(r0)
            if (r2 == 0) goto L20
            coil.disk.RealDiskCache$RealSnapshot r0 = new coil.disk.RealDiskCache$RealSnapshot
            r0.<init>(r2)
            goto L21
        L20:
            r0 = 0
        L21:
            return r0
        L22:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    public java.lang.Object get(kotlinx.serialization.descriptors.SerialDescriptor r2, kotlinx.serialization.json.internal.JsonPath$Tombstone r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.Object r1 = r1.systemCallbacks
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r1 = r1.get(r2)
            java.util.Map r1 = (java.util.Map) r1
            r2 = 0
            if (r1 == 0) goto L17
            java.lang.Object r1 = r1.get(r3)
            goto L18
        L17:
            r1 = r2
        L18:
            if (r1 != 0) goto L1b
            goto L1c
        L1b:
            r2 = r1
        L1c:
            return r2
    }

    public coil.memory.MemoryCache$Value getCacheValue(coil.request.ImageRequest r17, coil.memory.MemoryCache$Key r18, coil.size.Size r19, coil.size.Scale r20) {
            r16 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            coil.request.CachePolicy r3 = r0.memoryCachePolicy
            boolean r3 = r3.readEnabled
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            r3 = r16
            java.lang.Object r3 = r3.systemCallbacks
            coil.RealImageLoader r3 = (coil.RealImageLoader) r3
            kotlin.SynchronizedLazyImpl r3 = r3.memoryCacheLazy
            java.lang.Object r3 = r3.getValue()
            coil.memory.RealMemoryCache r3 = (coil.memory.RealMemoryCache) r3
            if (r3 == 0) goto L73
            coil.memory.StrongMemoryCache r5 = r3.strongMemoryCache
            coil.memory.MemoryCache$Value r5 = r5.get(r1)
            if (r5 != 0) goto L74
            coil.memory.RealWeakMemoryCache r3 = r3.weakMemoryCache
            monitor-enter(r3)
            java.lang.Object r5 = r3.cache     // Catch: java.lang.Throwable -> L58
            java.util.LinkedHashMap r5 = (java.util.LinkedHashMap) r5     // Catch: java.lang.Throwable -> L58
            java.lang.Object r5 = r5.get(r1)     // Catch: java.lang.Throwable -> L58
            java.util.ArrayList r5 = (java.util.ArrayList) r5     // Catch: java.lang.Throwable -> L58
            r6 = 0
            if (r5 != 0) goto L39
            monitor-exit(r3)
        L37:
            r5 = r6
            goto L74
        L39:
            int r7 = r5.size()     // Catch: java.lang.Throwable -> L58
            r8 = 0
        L3e:
            if (r8 >= r7) goto L62
            java.lang.Object r9 = r5.get(r8)     // Catch: java.lang.Throwable -> L58
            coil.memory.RealWeakMemoryCache$InternalValue r9 = (coil.memory.RealWeakMemoryCache.InternalValue) r9     // Catch: java.lang.Throwable -> L58
            java.lang.ref.WeakReference r10 = r9.bitmap     // Catch: java.lang.Throwable -> L58
            java.lang.Object r10 = r10.get()     // Catch: java.lang.Throwable -> L58
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10     // Catch: java.lang.Throwable -> L58
            if (r10 == 0) goto L5a
            coil.memory.MemoryCache$Value r11 = new coil.memory.MemoryCache$Value     // Catch: java.lang.Throwable -> L58
            java.util.Map r9 = r9.extras     // Catch: java.lang.Throwable -> L58
            r11.<init>(r10, r9)     // Catch: java.lang.Throwable -> L58
            goto L5b
        L58:
            r0 = move-exception
            goto L71
        L5a:
            r11 = r6
        L5b:
            if (r11 == 0) goto L5f
            r6 = r11
            goto L62
        L5f:
            int r8 = r8 + 1
            goto L3e
        L62:
            int r5 = r3.operationsSinceCleanUp     // Catch: java.lang.Throwable -> L58
            int r7 = r5 + 1
            r3.operationsSinceCleanUp = r7     // Catch: java.lang.Throwable -> L58
            r7 = 10
            if (r5 < r7) goto L6f
            r3.cleanUp$coil_base_release()     // Catch: java.lang.Throwable -> L58
        L6f:
            monitor-exit(r3)
            goto L37
        L71:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L58
            throw r0
        L73:
            r5 = r4
        L74:
            if (r5 == 0) goto L163
            android.graphics.Bitmap r3 = r5.bitmap
            android.graphics.Bitmap$Config r6 = r3.getConfig()
            if (r6 != 0) goto L80
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888
        L80:
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.HARDWARE
            if (r6 != r7) goto L8a
            boolean r6 = r0.allowHardware
            if (r6 != 0) goto L8a
            r6 = 0
            goto L8b
        L8a:
            r6 = 1
        L8b:
            if (r6 != 0) goto L92
            r16 = r5
            r9 = 0
            goto L15e
        L92:
            java.lang.String r6 = "coil#is_sampled"
            java.util.Map r7 = r5.extras
            java.lang.Object r6 = r7.get(r6)
            boolean r7 = r6 instanceof java.lang.Boolean
            if (r7 == 0) goto La1
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            goto La2
        La1:
            r6 = r4
        La2:
            if (r6 == 0) goto La9
            boolean r6 = r6.booleanValue()
            goto Laa
        La9:
            r6 = 0
        Laa:
            coil.size.Size r7 = coil.size.Size.ORIGINAL
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r7)
            if (r7 == 0) goto Lbe
            if (r6 == 0) goto Lb9
            r16 = r5
        Lb6:
            r8 = 0
            goto L15d
        Lb9:
            r16 = r5
        Lbb:
            r8 = 1
            goto L15d
        Lbe:
            java.lang.String r7 = "coil#transformation_size"
            java.util.Map r1 = r1.extras
            java.lang.Object r1 = r1.get(r7)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto Ld6
            java.lang.String r0 = r19.toString()
            boolean r8 = r1.equals(r0)
            r16 = r5
            goto L15d
        Ld6:
            int r1 = r3.getWidth()
            int r3 = r3.getHeight()
            coil.size.Dimension r7 = r2.width
            boolean r10 = r7 instanceof coil.size.Dimension.Pixels
            r11 = 2147483647(0x7fffffff, float:NaN)
            if (r10 == 0) goto Lec
            coil.size.Dimension$Pixels r7 = (coil.size.Dimension.Pixels) r7
            int r7 = r7.px
            goto Led
        Lec:
            r7 = r11
        Led:
            coil.size.Dimension r2 = r2.height
            boolean r10 = r2 instanceof coil.size.Dimension.Pixels
            if (r10 == 0) goto Lfa
            coil.size.Dimension$Pixels r2 = (coil.size.Dimension.Pixels) r2
            int r2 = r2.px
            r10 = r20
            goto Lfd
        Lfa:
            r10 = r20
            r2 = r11
        Lfd:
            double r12 = com.google.android.gms.signin.zaa.computeSizeMultiplier(r1, r3, r7, r2, r10)
            boolean r0 = coil.util.Requests.getAllowInexactSize(r17)
            r14 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r0 == 0) goto L12d
            int r10 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            r16 = r5
            if (r10 <= 0) goto L111
            r10 = r14
            goto L112
        L111:
            r10 = r12
        L112:
            double r4 = (double) r7
            double r8 = (double) r1
            double r8 = r8 * r10
            double r4 = r4 - r8
            double r4 = java.lang.Math.abs(r4)
            int r1 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r1 <= 0) goto Lbb
            double r1 = (double) r2
            double r3 = (double) r3
            double r10 = r10 * r3
            double r1 = r1 - r10
            double r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            if (r1 > 0) goto L12b
            goto Lbb
        L12b:
            r5 = 1
            goto L14c
        L12d:
            r16 = r5
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r7 == r4) goto L135
            if (r7 != r11) goto L137
        L135:
            r5 = 1
            goto L13f
        L137:
            int r7 = r7 - r1
            int r1 = java.lang.Math.abs(r7)
            r5 = 1
            if (r1 > r5) goto L14c
        L13f:
            if (r2 == r4) goto L15c
            if (r2 != r11) goto L144
            goto L15c
        L144:
            int r2 = r2 - r3
            int r1 = java.lang.Math.abs(r2)
            if (r1 > r5) goto L14c
            goto L15c
        L14c:
            int r1 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r1 != 0) goto L151
            goto L155
        L151:
            if (r0 != 0) goto L155
        L153:
            goto Lb6
        L155:
            int r0 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r0 <= 0) goto L15c
            if (r6 == 0) goto L15c
            goto L153
        L15c:
            r8 = r5
        L15d:
            r9 = r8
        L15e:
            if (r9 == 0) goto L163
            r4 = r16
            goto L164
        L163:
            r4 = 0
        L164:
            return r4
    }

    @Override // okhttp3.Dns
    public java.util.List lookup(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "hostname"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.Object r1 = r1.systemCallbacks     // Catch: java.lang.Exception -> L17 java.net.UnknownHostException -> L19
            android.net.Network r1 = (android.net.Network) r1     // Catch: java.lang.Exception -> L17 java.net.UnknownHostException -> L19
            java.net.InetAddress[] r1 = r1.getAllByName(r2)     // Catch: java.lang.Exception -> L17 java.net.UnknownHostException -> L19
            java.lang.String r0 = "getAllByName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L17 java.net.UnknownHostException -> L19
            java.util.List r1 = kotlin.collections.ArraysKt.toList(r1)     // Catch: java.lang.Exception -> L17 java.net.UnknownHostException -> L19
            return r1
        L17:
            r1 = move-exception
            goto L1b
        L19:
            r1 = move-exception
            goto L24
        L1b:
            java.net.UnknownHostException r0 = new java.net.UnknownHostException
            r0.<init>(r2)
            r0.initCause(r1)
            throw r0
        L24:
            throw r1
    }

    public coil.memory.MemoryCache$Key newCacheKey(coil.request.ImageRequest r6, java.lang.Object r7, coil.request.Options r8, coil.EventListener$Companion$NONE$1 r9) {
            r5 = this;
            r6.getClass()
            java.lang.Object r5 = r5.systemCallbacks
            coil.RealImageLoader r5 = (coil.RealImageLoader) r5
            coil.ComponentRegistry r5 = r5.components
            java.util.List r5 = r5.keyers
            int r9 = r5.size()
            r0 = 0
        L10:
            r1 = 0
            if (r0 >= r9) goto L3a
            java.lang.Object r2 = r5.get(r0)
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r3 = r2.first
            coil.key.Keyer r3 = (coil.key.Keyer) r3
            java.lang.Object r2 = r2.second
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.Class r4 = r7.getClass()
            boolean r2 = r2.isAssignableFrom(r4)
            if (r2 == 0) goto L37
            java.lang.String r2 = "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r2)
            java.lang.String r2 = r3.key(r7, r8)
            if (r2 == 0) goto L37
            goto L3b
        L37:
            int r0 = r0 + 1
            goto L10
        L3a:
            r2 = r1
        L3b:
            if (r2 != 0) goto L3e
            return r1
        L3e:
            coil.request.Parameters r5 = r6.parameters
            java.util.Map r5 = r5.entries
            boolean r7 = r5.isEmpty()
            kotlin.collections.EmptyMap r8 = kotlin.collections.EmptyMap.INSTANCE
            if (r7 == 0) goto L4c
            r7 = r8
            goto L5f
        L4c:
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
            boolean r9 = r5.hasNext()
            if (r9 != 0) goto L7a
        L5f:
            kotlin.collections.EmptyList r5 = r6.transformations
            r5.getClass()
            boolean r5 = r7.isEmpty()
            if (r5 == 0) goto L70
            coil.memory.MemoryCache$Key r5 = new coil.memory.MemoryCache$Key
            r5.<init>(r2, r8)
            return r5
        L70:
            java.util.LinkedHashMap r5 = kotlin.collections.MapsKt__MapsKt.toMutableMap(r7)
            coil.memory.MemoryCache$Key r6 = new coil.memory.MemoryCache$Key
            r6.<init>(r2, r5)
            return r6
        L7a:
            java.lang.Object r5 = r5.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r5 = r5.getValue()
            r5.getClass()
            java.lang.ClassCastException r5 = new java.lang.ClassCastException
            r5.<init>()
            throw r5
    }

    public com.google.common.util.concurrent.ImmediateFuture onGetItem(androidx.media3.session.MediaLibraryService$MediaLibrarySession r9, androidx.media3.session.MediaSession$ControllerInfo r10, java.lang.String r11) {
            r8 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r9 = "browser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r9)
            java.lang.String r9 = "mediaId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r9)
            java.lang.Object r8 = r8.systemCallbacks
            com.sonora.player.audio.PlaybackService r8 = (com.sonora.player.audio.PlaybackService) r8
            com.sonora.player.auto.AutoLibrary r8 = r8.auto
            if (r8 == 0) goto Ld1
            java.lang.String r9 = "sonora.root"
            boolean r10 = r11.equals(r9)
            r4 = 0
            if (r10 == 0) goto L2c
            r8 = 0
            r10 = 20
            java.lang.String r11 = "Sonora"
            androidx.media3.common.MediaItem r8 = com.sonora.player.auto.AutoLibrary.folder(r9, r11, r8, r8, r10)
        L29:
            r6 = r8
            goto Lb8
        L2c:
            java.util.List r9 = r8.children(r9)
            if (r9 == 0) goto L54
            java.util.Iterator r9 = r9.iterator()
        L36:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L4c
            java.lang.Object r10 = r9.next()
            r0 = r10
            androidx.media3.common.MediaItem r0 = (androidx.media3.common.MediaItem) r0
            java.lang.String r0 = r0.mediaId
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
            if (r0 == 0) goto L36
            goto L4d
        L4c:
            r10 = r4
        L4d:
            androidx.media3.common.MediaItem r10 = (androidx.media3.common.MediaItem) r10
            if (r10 == 0) goto L54
        L51:
            r6 = r10
            goto Lb8
        L54:
            java.lang.String r9 = "sonora.album/"
            r10 = 0
            boolean r9 = kotlin.text.StringsKt__StringsJVMKt.startsWith(r11, r9, r10)
            if (r9 == 0) goto L64
            java.lang.String r9 = "sonora.albums"
            java.util.List r9 = r8.children(r9)
            goto L83
        L64:
            java.lang.String r9 = "sonora.playlist/"
            boolean r9 = kotlin.text.StringsKt__StringsJVMKt.startsWith(r11, r9, r10)
            if (r9 == 0) goto L73
            java.lang.String r9 = "sonora.playlists"
            java.util.List r9 = r8.children(r9)
            goto L83
        L73:
            java.lang.String r9 = "sonora.folder/"
            boolean r9 = kotlin.text.StringsKt__StringsJVMKt.startsWith(r11, r9, r10)
            if (r9 == 0) goto L82
            java.lang.String r9 = "sonora.folders"
            java.util.List r9 = r8.children(r9)
            goto L83
        L82:
            r9 = r4
        L83:
            if (r9 == 0) goto La5
            java.util.Iterator r9 = r9.iterator()
        L89:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L9f
            java.lang.Object r10 = r9.next()
            r0 = r10
            androidx.media3.common.MediaItem r0 = (androidx.media3.common.MediaItem) r0
            java.lang.String r0 = r0.mediaId
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
            if (r0 == 0) goto L89
            goto La0
        L9f:
            r10 = r4
        La0:
            androidx.media3.common.MediaItem r10 = (androidx.media3.common.MediaItem) r10
            if (r10 == 0) goto La5
            goto L51
        La5:
            com.sonora.player.library.MediaLibrary r9 = r8.library
            com.sonora.player.library.Track r9 = r9.track(r11)
            if (r9 == 0) goto Lb5
            com.sonora.player.audio.MediaItemFactory r8 = r8.items
            androidx.media3.common.MediaItem r8 = r8.item(r11)
            goto L29
        Lb5:
            r8 = r4
            goto L29
        Lb8:
            if (r6 != 0) goto Lbb
            goto Ld1
        Lbb:
            androidx.media3.session.LibraryResult.verifyMediaItem(r6)
            androidx.media3.session.LibraryResult r8 = new androidx.media3.session.LibraryResult
            long r2 = android.os.SystemClock.elapsedRealtime()
            r1 = 0
            r5 = 0
            r7 = 2
            r0 = r8
            r0.<init>(r1, r2, r4, r5, r6, r7)
            com.google.common.util.concurrent.ImmediateFuture r9 = new com.google.common.util.concurrent.ImmediateFuture
            r9.<init>(r8)
            return r9
        Ld1:
            r8 = -3
            androidx.media3.session.LibraryResult r8 = androidx.media3.session.LibraryResult.ofError(r8)
            com.google.common.util.concurrent.ImmediateFuture r9 = new com.google.common.util.concurrent.ImmediateFuture
            r9.<init>(r8)
            return r9
    }

    public com.google.common.util.concurrent.ListenableFuture onPlaybackResumption(androidx.media3.session.MediaLibraryService$MediaLibrarySession r6, androidx.media3.session.MediaSession$ControllerInfo r7) {
            r5 = this;
            java.lang.String r5 = "session"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r5)
            java.lang.String r5 = "controller"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r5)
            com.sonora.player.audio.PlayerController r5 = com.sonora.player.App.getPlayer()
            java.util.List r6 = r5.getQueue()
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L28
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            java.lang.String r6 = "Nothing to resume"
            r5.<init>(r6)
            com.google.common.util.concurrent.ImmediateFuture$ImmediateFailedFuture r6 = new com.google.common.util.concurrent.ImmediateFuture$ImmediateFailedFuture
            r6.<init>()
            r6.setException(r5)
            return r6
        L28:
            androidx.compose.runtime.ParcelableSnapshotMutableState r7 = r5.queueSourceName$delegate
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            r5.pendingQueueSourceName = r7
            long r0 = android.os.SystemClock.elapsedRealtime()
            r5.resumeRequestedAt = r0
            androidx.compose.runtime.ParcelableSnapshotMutableIntState r7 = r5.currentIndex$delegate
            int r7 = r7.getIntValue()
            int r0 = r6.size()
            int r0 = r0 + (-1)
            r1 = 0
            int r7 = coil.util.Collections.coerceIn(r7, r1, r0)
            androidx.media3.session.MediaSession$MediaItemsWithStartPosition r0 = new androidx.media3.session.MediaSession$MediaItemsWithStartPosition
            com.sonora.player.audio.MediaItemFactory r1 = r5.items
            java.util.ArrayList r6 = r1.items(r6)
            double r1 = r5.position
            double r1 = r5.elapsed(r1)
            r5 = 1000(0x3e8, float:1.401E-42)
            double r3 = (double) r5
            double r1 = r1 * r3
            long r1 = (long) r1
            r0.<init>(r6, r7, r1)
            com.google.common.util.concurrent.ImmediateFuture r5 = new com.google.common.util.concurrent.ImmediateFuture
            r5.<init>(r0)
            return r5
    }

    public coil.request.Options options(coil.request.ImageRequest r18, coil.size.Size r19) {
            r17 = this;
            r0 = r18
            r4 = r19
            kotlin.collections.EmptyList r1 = r0.transformations
            r1.getClass()
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.HARDWARE
            android.graphics.Bitmap$Config r2 = r0.bitmapConfig
            if (r2 != r1) goto L18
            if (r2 != r1) goto L18
            boolean r1 = r0.allowHardware
            if (r1 != 0) goto L18
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            r2 = r1
        L18:
            coil.size.Dimension r1 = r4.width
            coil.size.Dimension$Undefined r3 = coil.size.Dimension.Undefined.INSTANCE
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L2f
            coil.size.Dimension r1 = r4.height
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L2b
            goto L2f
        L2b:
            coil.size.Scale r1 = r0.scale
        L2d:
            r5 = r1
            goto L32
        L2f:
            coil.size.Scale r1 = coil.size.Scale.FIT
            goto L2d
        L32:
            boolean r1 = r0.allowRgb565
            if (r1 == 0) goto L42
            kotlin.collections.EmptyList r1 = r0.transformations
            r1.getClass()
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ALPHA_8
            if (r2 == r1) goto L42
            r1 = 1
        L40:
            r7 = r1
            goto L44
        L42:
            r1 = 0
            goto L40
        L44:
            coil.request.Options r16 = new coil.request.Options
            boolean r6 = coil.util.Requests.getAllowInexactSize(r18)
            coil.request.Tags r11 = r0.tags
            coil.request.Parameters r12 = r0.parameters
            coil.request.CachePolicy r14 = r0.diskCachePolicy
            coil.request.CachePolicy r15 = r0.networkCachePolicy
            android.content.Context r1 = r0.context
            r3 = 0
            boolean r8 = r0.premultipliedAlpha
            r9 = 0
            okhttp3.Headers r10 = r0.headers
            coil.request.CachePolicy r13 = r0.memoryCachePolicy
            r0 = r16
            r4 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r16
    }

    public void process(float[] r67, int r68) {
            r66 = this;
            r0 = r67
            java.lang.String r1 = "samples"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r1 = r66
            java.lang.Object r1 = r1.systemCallbacks
            com.sonora.player.audio.dsp.DspEngine r1 = (com.sonora.player.audio.dsp.DspEngine) r1
            r1.getClass()
            boolean r2 = r1.configured
            r8 = 2
            if (r2 != 0) goto L1b
            r2 = 48000(0xbb80, float:6.7262E-41)
            r1.configure(r2, r8)
        L1b:
            boolean r2 = r1.resetPending
            r9 = 0
            if (r2 == 0) goto L25
            r1.resetPending = r9
            r1.hardReset()
        L25:
            java.util.concurrent.atomic.AtomicReference r2 = r1.staged
            java.lang.Object r2 = r2.get()
            r10 = r2
            com.sonora.player.audio.dsp.DspEngine$Staged r10 = (com.sonora.player.audio.dsp.DspEngine.Staged) r10
            int r2 = r0.length
            int r3 = r1.channels
            int r2 = r2 / r3
            r3 = r68
            int r11 = java.lang.Math.min(r3, r2)
            boolean r2 = r1.engineOn
            r12 = 1
            r13 = 0
            r14 = 1065353216(0x3f800000, float:1.0)
            if (r2 != 0) goto L9c
            com.sonora.player.audio.dsp.DspParams r2 = r10.params
            boolean r2 = r2.needsProcessing
            if (r2 == 0) goto L96
            if (r11 > 0) goto L49
            goto L96
        L49:
            com.sonora.player.audio.dsp.BiquadBank r2 = r1.eq
            r2.clear()
            com.sonora.player.audio.dsp.BiquadBank r2 = r1.tone
            r2.clear()
            com.sonora.player.audio.dsp.SonoraDspUnit r2 = r1.dsp
            r2.clear()
            boolean r2 = r1.flowing
            if (r2 != 0) goto L6e
            long r2 = java.lang.System.nanoTime()
            long r4 = r1.resetNanos
            long r2 = r2 - r4
            long r4 = r1.midSongAfterNanos
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L6a
            goto L6e
        L6a:
            r1.apply(r10, r12)
            goto L93
        L6e:
            r1.inGain = r14
            r1.inGainTarget = r14
            r1.inGainInc = r13
            r1.inGainLeft = r9
            r2 = r9
        L77:
            r3 = 10
            if (r2 >= r3) goto L83
            com.sonora.player.audio.dsp.BiquadBank r3 = r1.eq
            r3.setIdentity(r2, r12)
            int r2 = r2 + 1
            goto L77
        L83:
            com.sonora.player.audio.dsp.BiquadBank r2 = r1.tone
            r2.setIdentity(r9, r12)
            r2.setIdentity(r12, r12)
            com.sonora.player.audio.dsp.SonoraDspUnit r2 = r1.dsp
            r2.setNeutral()
            r1.apply(r10, r9)
        L93:
            r1.engineOn = r12
            goto La6
        L96:
            if (r11 <= 0) goto L572
            r1.flowing = r12
            goto L572
        L9c:
            com.sonora.player.audio.dsp.DspEngine$Staged r2 = r1.applied
            if (r10 == r2) goto La6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            r1.apply(r10, r9)
        La6:
            if (r11 > 0) goto Laa
            goto L572
        Laa:
            r15 = r9
        Lab:
            if (r15 >= r11) goto L513
            r2 = 512(0x200, float:7.17E-43)
            int r3 = r11 - r15
            int r7 = java.lang.Math.min(r2, r3)
            int r6 = r1.channels
            float[][] r5 = r1.ch
            r4 = r5[r9]
            r3 = r5[r12]
            int r16 = r15 * r6
            if (r6 == r12) goto Lfb
            if (r6 == r8) goto Le0
            r2 = r9
            r17 = r16
        Lc6:
            if (r2 >= r7) goto L10f
            r13 = r9
        Lc9:
            if (r13 >= r6) goto Ldc
            r18 = r5[r13]
            int r19 = r17 + 1
            r17 = r0[r17]
            float r17 = com.sonora.player.audio.dsp.DspEngine.clean(r17)
            r18[r2] = r17
            int r13 = r13 + 1
            r17 = r19
            goto Lc9
        Ldc:
            int r2 = r2 + 1
            r13 = 0
            goto Lc6
        Le0:
            r2 = r9
            r13 = r16
        Le3:
            if (r2 >= r7) goto L10f
            r17 = r0[r13]
            float r17 = com.sonora.player.audio.dsp.DspEngine.clean(r17)
            r4[r2] = r17
            int r17 = r13 + 1
            r17 = r0[r17]
            float r17 = com.sonora.player.audio.dsp.DspEngine.clean(r17)
            r3[r2] = r17
            int r13 = r13 + r8
            int r2 = r2 + 1
            goto Le3
        Lfb:
            r2 = r9
            r13 = r16
        Lfe:
            if (r2 >= r7) goto L10f
            int r17 = r13 + 1
            r13 = r0[r13]
            float r13 = com.sonora.player.audio.dsp.DspEngine.clean(r13)
            r4[r2] = r13
            int r2 = r2 + 1
            r13 = r17
            goto Lfe
        L10f:
            int r2 = r1.inGainLeft
            if (r2 > 0) goto L11a
            float r13 = r1.inGain
            int r13 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            if (r13 != 0) goto L11a
            goto L14b
        L11a:
            float r13 = r1.inGain
            float r14 = r1.inGainInc
            float r8 = r1.inGainTarget
        L120:
            if (r9 >= r6) goto L147
            r2 = r5[r9]
            float r13 = r1.inGain
            int r12 = r1.inGainLeft
            r20 = r8
            r8 = 0
        L12b:
            if (r8 >= r7) goto L140
            if (r12 <= 0) goto L137
            int r12 = r12 + (-1)
            if (r12 != 0) goto L136
            r13 = r20
            goto L137
        L136:
            float r13 = r13 + r14
        L137:
            r21 = r2[r8]
            float r21 = r21 * r13
            r2[r8] = r21
            int r8 = r8 + 1
            goto L12b
        L140:
            int r9 = r9 + 1
            r2 = r12
            r8 = r20
            r12 = 1
            goto L120
        L147:
            r1.inGain = r13
            r1.inGainLeft = r2
        L14b:
            com.sonora.player.audio.dsp.BiquadBank r8 = r1.eq
            r8.process(r5, r6, r7)
            com.sonora.player.audio.dsp.BiquadBank r9 = r1.tone
            r9.process(r5, r6, r7)
            r2 = 1
            if (r6 != r2) goto L15c
            r2 = 0
            java.lang.System.arraycopy(r4, r2, r3, r2, r7)
        L15c:
            com.sonora.player.audio.dsp.Gate r12 = r1.hallGate
            com.sonora.player.audio.dsp.HallReverbUnit r13 = r1.hall
            r2 = r1
            r14 = r3
            r3 = r12
            r12 = r4
            r4 = r13
            r13 = r5
            r5 = r12
            r20 = r11
            r11 = r6
            r6 = r14
            r21 = r7
            r2.run(r3, r4, r5, r6, r7)
            com.sonora.player.audio.dsp.Gate r3 = r1.freeverbGate
            com.sonora.player.audio.dsp.FreeverbUnit r4 = r1.freeverb
            r2.run(r3, r4, r5, r6, r7)
            com.sonora.player.audio.dsp.Gate r3 = r1.reverbGate
            com.sonora.player.audio.dsp.ReverbUnit r4 = r1.reverb
            r2.run(r3, r4, r5, r6, r7)
            com.sonora.player.audio.dsp.Gate r3 = r1.spatialGate
            com.sonora.player.audio.dsp.SpatialUnit r4 = r1.spatial
            r2.run(r3, r4, r5, r6, r7)
            r2 = 2
            int r3 = java.lang.Math.max(r2, r11)
            com.sonora.player.audio.dsp.SonoraDspUnit r2 = r1.dsp
            r2.getClass()
            boolean r4 = r2.isNeutral()
            if (r4 == 0) goto L1a9
            r45 = r1
            r48 = r8
            r46 = r9
            r26 = r10
            r1 = r11
            r27 = r12
            r37 = r15
            r55 = r21
            r0 = 1
            r21 = r14
            goto L463
        L1a9:
            r4 = 0
            r6 = r13[r4]
            r7 = 1
            r22 = r13[r7]
            float[][] r5 = r2.look
            r24 = r5[r4]
            r25 = r5[r7]
            int r7 = r2.lookMask
            int r4 = r2.lookSize
            r26 = r10
            int r10 = r2.lookWrite
            r27 = r10
            int r10 = r5.length
            if (r3 <= r10) goto L1c3
            int r3 = r5.length
        L1c3:
            float[] r5 = r2.cur
            r10 = 0
            r28 = r5[r10]
            r10 = 1
            r29 = r5[r10]
            r17 = 2
            r30 = r5[r17]
            r31 = 3
            r32 = r5[r31]
            r33 = 4
            r34 = r5[r33]
            r35 = 5
            r36 = r5[r35]
            r37 = r15
            float[] r15 = r2.inc
            r18 = 0
            r38 = r15[r18]
            r39 = r15[r10]
            r40 = r15[r17]
            r41 = r15[r31]
            r42 = r15[r33]
            r43 = r15[r35]
            int r10 = r2.rampLeft
            r44 = r10
            boolean r10 = r2.limiterOn
            r45 = r1
            float r1 = r2.releaseCoef
            r46 = r9
            float r9 = r2.attackCoef
            r48 = r8
            r47 = r9
            r9 = 1
            float r8 = (float) r9
            float r8 = r8 - r1
            float r9 = r2.offStep
            r49 = r8
            float r8 = r2.envelope
            r50 = r8
            float r8 = r2.gain
            r51 = r8
            float r8 = r2.ease
            r52 = r8
            float r8 = r2.easeStep
            r0 = r44
            r44 = r34
            r34 = r30
            r30 = r28
            r28 = r27
            r27 = r12
            r12 = r51
            r51 = r36
            r36 = r32
            r32 = r29
            r29 = r11
            r11 = 0
            r65 = r21
            r21 = r14
            r14 = r52
            r52 = r15
            r15 = r65
        L235:
            if (r11 >= r15) goto L428
            if (r0 <= 0) goto L267
            int r0 = r0 + (-1)
            if (r0 != 0) goto L256
            r53 = r0
            float[] r0 = r2.tgt
            r18 = 0
            r30 = r0[r18]
            r19 = 1
            r32 = r0[r19]
            r17 = 2
            r34 = r0[r17]
            r36 = r0[r31]
            r44 = r0[r33]
            r0 = r0[r35]
        L253:
            r51 = r53
            goto L26d
        L256:
            r53 = r0
            float r30 = r30 + r38
            float r32 = r32 + r39
            float r34 = r34 + r40
            float r36 = r36 + r41
            float r44 = r44 + r42
            float r51 = r51 + r43
            r0 = r51
            goto L253
        L267:
            r65 = r51
            r51 = r0
            r0 = r65
        L26d:
            r53 = r6[r11]
            float r53 = r53 * r30
            r54 = r22[r11]
            float r54 = r54 * r30
            r55 = 1065353216(0x3f800000, float:1.0)
            int r56 = (r32 > r55 ? 1 : (r32 == r55 ? 0 : -1))
            if (r56 != 0) goto L27e
            r55 = r15
            goto L296
        L27e:
            float r55 = r53 + r54
            r23 = 1056964608(0x3f000000, float:0.5)
            float r55 = r55 * r23
            float r53 = r53 - r54
            float r53 = r53 * r23
            float r53 = r53 * r32
            float r54 = r55 + r53
            float r53 = r55 - r53
            r55 = r15
            r65 = r54
            r54 = r53
            r53 = r65
        L296:
            float r15 = r53 * r34
            r53 = r5
            float r5 = r54 * r36
            r54 = r28 & r7
            int r56 = r28 - r4
            r56 = r56 & r7
            r57 = 1065353216(0x3f800000, float:1.0)
            int r58 = (r0 > r57 ? 1 : (r0 == r57 ? 0 : -1))
            if (r58 != 0) goto L2b5
            r57 = r24[r56]
            r59 = r25[r56]
            r60 = r59
            r59 = r4
            r4 = r57
            r57 = 0
            goto L2d5
        L2b5:
            r57 = 0
            int r59 = (r0 > r57 ? 1 : (r0 == r57 ? 0 : -1))
            if (r59 != 0) goto L2c1
            r59 = r4
            r60 = r5
            r4 = r15
            goto L2d5
        L2c1:
            r59 = r4
            r4 = r24[r56]
            float r4 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r4, r15, r0, r15)
            r66 = r4
            r4 = r25[r56]
            float r4 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r4, r5, r0, r5)
            r60 = r4
            r4 = r66
        L2d5:
            r24[r54] = r15
            r25[r54] = r5
            int r61 = (r15 > r57 ? 1 : (r15 == r57 ? 0 : -1))
            if (r61 >= 0) goto L2de
            float r15 = -r15
        L2de:
            int r61 = (r5 > r57 ? 1 : (r5 == r57 ? 0 : -1))
            if (r61 >= 0) goto L2e3
            float r5 = -r5
        L2e3:
            int r57 = (r5 > r15 ? 1 : (r5 == r15 ? 0 : -1))
            if (r57 <= 0) goto L2e8
            r15 = r5
        L2e8:
            r5 = 2
        L2e9:
            if (r5 >= r3) goto L322
            r57 = r13[r5]
            r61 = r7
            float[][] r7 = r2.look
            r7 = r7[r5]
            r62 = r57[r11]
            r63 = r6
            float r6 = r62 * r30
            r62 = r9
            r9 = r7[r56]
            r7[r54] = r6
            r7 = 0
            if (r58 != 0) goto L303
            goto L30d
        L303:
            int r64 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r64 != 0) goto L309
            r9 = r6
            goto L30d
        L309:
            float r9 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r9, r6, r0, r6)
        L30d:
            r57[r11] = r9
            int r9 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r9 >= 0) goto L314
            float r6 = -r6
        L314:
            int r7 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            if (r7 <= 0) goto L319
            r15 = r6
        L319:
            int r5 = r5 + 1
            r7 = r61
            r9 = r62
            r6 = r63
            goto L2e9
        L322:
            r63 = r6
            r61 = r7
            r62 = r9
            if (r10 == 0) goto L3ed
            r5 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r6 != 0) goto L335
            r54 = r0
            r5 = r44
            goto L385
        L335:
            r5 = 0
            int r6 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r6 != 0) goto L376
            float[][] r6 = r2.look
            int r7 = r6.length
            r9 = r5
            r14 = 0
        L33f:
            if (r14 >= r7) goto L368
            r5 = r6[r14]
            r54 = r0
            int r0 = r5.length
            r56 = r6
            r6 = 0
        L349:
            if (r6 >= r0) goto L360
            r57 = r0
            r0 = r5[r6]
            r58 = 0
            int r64 = (r0 > r58 ? 1 : (r0 == r58 ? 0 : -1))
            if (r64 >= 0) goto L356
            float r0 = -r0
        L356:
            int r58 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r58 <= 0) goto L35b
            r9 = r0
        L35b:
            int r6 = r6 + 1
            r0 = r57
            goto L349
        L360:
            int r14 = r14 + 1
            r0 = r54
            r6 = r56
            r5 = 0
            goto L33f
        L368:
            r54 = r0
            int r0 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r0 <= 0) goto L36f
            r9 = r15
        L36f:
            int r0 = (r9 > r44 ? 1 : (r9 == r44 ? 0 : -1))
            if (r0 <= 0) goto L380
            float r0 = r9 / r44
            goto L382
        L376:
            r54 = r0
            float r0 = r14 * r8
            r5 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r6 >= 0) goto L382
        L380:
            r0 = 1065353216(0x3f800000, float:1.0)
        L382:
            float r5 = r44 * r0
            r14 = r0
        L385:
            int r0 = (r15 > r50 ? 1 : (r15 == r50 ? 0 : -1))
            if (r0 <= 0) goto L38c
            r50 = r15
            goto L38e
        L38c:
            float r50 = r50 * r1
        L38e:
            int r0 = (r50 > r5 ? 1 : (r50 == r5 ? 0 : -1))
            if (r0 <= 0) goto L395
            float r0 = r5 / r50
            goto L397
        L395:
            r0 = 1065353216(0x3f800000, float:1.0)
        L397:
            float r6 = r0 - r12
            int r0 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r0 >= 0) goto L3a0
            r0 = r47
            goto L3a2
        L3a0:
            r0 = r49
        L3a2:
            float r6 = r6 * r0
            float r0 = r6 + r12
            r6 = 1065353216(0x3f800000, float:1.0)
            int r7 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r7 <= 0) goto L3ad
            r0 = 1065353216(0x3f800000, float:1.0)
        L3ad:
            r6 = 953267991(0x38d1b717, float:1.0E-4)
            int r7 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r7 >= 0) goto L3b5
            r0 = r6
        L3b5:
            float r4 = r4 * r0
            float r60 = r60 * r0
            int r6 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r6 <= 0) goto L3be
            r4 = r5
            goto L3c4
        L3be:
            float r6 = -r5
            int r7 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r7 >= 0) goto L3c4
            r4 = r6
        L3c4:
            int r6 = (r60 > r5 ? 1 : (r60 == r5 ? 0 : -1))
            if (r6 <= 0) goto L3cb
            r60 = r5
            goto L3d2
        L3cb:
            float r6 = -r5
            int r7 = (r60 > r6 ? 1 : (r60 == r6 ? 0 : -1))
            if (r7 >= 0) goto L3d2
            r60 = r6
        L3d2:
            r6 = 2
        L3d3:
            if (r6 >= r3) goto L3eb
            r7 = r13[r6]
            r9 = r7[r11]
            float r9 = r9 * r0
            int r12 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r12 <= 0) goto L3e0
            r9 = r5
            goto L3e6
        L3e0:
            float r12 = -r5
            int r15 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r15 >= 0) goto L3e6
            r9 = r12
        L3e6:
            r7[r11] = r9
            int r6 = r6 + 1
            goto L3d3
        L3eb:
            r12 = r0
            goto L40e
        L3ed:
            r54 = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 >= 0) goto L40e
            float r5 = r12 + r62
            int r6 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r6 <= 0) goto L3fd
            r5 = 1065353216(0x3f800000, float:1.0)
        L3fd:
            float r4 = r4 * r5
            float r60 = r60 * r5
            r0 = 2
        L401:
            if (r0 >= r3) goto L40d
            r6 = r13[r0]
            r7 = r6[r11]
            float r7 = r7 * r5
            r6[r11] = r7
            int r0 = r0 + 1
            goto L401
        L40d:
            r12 = r5
        L40e:
            r63[r11] = r4
            r22[r11] = r60
            int r28 = r28 + 1
            int r11 = r11 + 1
            r0 = r51
            r5 = r53
            r51 = r54
            r15 = r55
            r4 = r59
            r7 = r61
            r9 = r62
            r6 = r63
            goto L235
        L428:
            r53 = r5
            r61 = r7
            r55 = r15
            r4 = 0
            r53[r4] = r30
            r1 = 1
            r53[r1] = r32
            r1 = 2
            r53[r1] = r34
            r53[r31] = r36
            r53[r33] = r44
            r53[r35] = r51
            r2.rampLeft = r0
            if (r0 != 0) goto L44b
            r0 = 0
        L442:
            r1 = 6
            if (r0 >= r1) goto L44b
            r1 = 0
            r52[r0] = r1
            int r0 = r0 + 1
            goto L442
        L44b:
            r0 = 507307272(0x1e3ce508, float:1.0E-20)
            int r0 = (r50 > r0 ? 1 : (r50 == r0 ? 0 : -1))
            if (r0 >= 0) goto L454
            r0 = 0
            goto L456
        L454:
            r0 = r50
        L456:
            r2.envelope = r0
            r2.gain = r12
            r2.ease = r14
            r0 = r28 & r61
            r2.lookWrite = r0
            r1 = r29
            r0 = 1
        L463:
            if (r1 == r0) goto L4bb
            r0 = 2
            if (r1 == r0) goto L491
            r4 = r55
            r0 = 0
            r3 = 0
        L46c:
            if (r0 >= r4) goto L48d
            r5 = r3
            r3 = 0
        L470:
            if (r3 >= r1) goto L489
            r6 = r13[r3]
            r6 = r6[r0]
            float r7 = r6 - r6
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 != 0) goto L47e
            goto L480
        L47e:
            r5 = 1
            r6 = 0
        L480:
            int r7 = r16 + 1
            r67[r16] = r6
            int r3 = r3 + 1
            r16 = r7
            goto L470
        L489:
            int r0 = r0 + 1
            r3 = r5
            goto L46c
        L48d:
            r1 = r3
        L48e:
            r3 = 2
        L48f:
            r7 = 0
            goto L4df
        L491:
            r4 = r55
            r0 = 0
            r1 = 0
        L495:
            if (r0 >= r4) goto L48e
            r3 = r27[r0]
            r57 = r21[r0]
            float r5 = r3 - r3
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L4a3
            goto L4a5
        L4a3:
            r3 = r6
            r1 = 1
        L4a5:
            float r5 = r57 - r57
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L4ac
            goto L4af
        L4ac:
            r1 = 1
            r57 = 0
        L4af:
            r67[r16] = r3
            int r3 = r16 + 1
            r67[r3] = r57
            r3 = 2
            int r16 = r16 + 2
            int r0 = r0 + 1
            goto L495
        L4bb:
            r4 = r55
            r3 = 2
            r0 = 0
            r1 = 0
        L4c0:
            if (r0 >= r4) goto L48f
            r5 = r27[r0]
            r6 = r21[r0]
            float r5 = r5 + r6
            r6 = 1056964608(0x3f000000, float:0.5)
            float r57 = r5 * r6
            float r5 = r57 - r57
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L4d3
            goto L4d6
        L4d3:
            r57 = r7
            r1 = 1
        L4d6:
            int r5 = r16 + 1
            r67[r16] = r57
            int r0 = r0 + 1
            r16 = r5
            goto L4c0
        L4df:
            if (r1 == 0) goto L501
            r48.clear()
            r46.clear()
            r1 = r45
            com.sonora.player.audio.dsp.HallReverbUnit r0 = r1.hall
            r0.clear()
            com.sonora.player.audio.dsp.FreeverbUnit r0 = r1.freeverb
            r0.clear()
            com.sonora.player.audio.dsp.ReverbUnit r0 = r1.reverb
            r0.clear()
            com.sonora.player.audio.dsp.SpatialUnit r0 = r1.spatial
            r0.clear()
            r2.clear()
            goto L503
        L501:
            r1 = r45
        L503:
            int r15 = r37 + r4
            r0 = r67
            r8 = r3
            r13 = r7
            r11 = r20
            r10 = r26
            r9 = 0
            r12 = 1
            r14 = 1065353216(0x3f800000, float:1.0)
            goto Lab
        L513:
            r26 = r10
            r2 = r12
            r1.flowing = r2
            r0 = r26
            com.sonora.player.audio.dsp.DspParams r0 = r0.params
            boolean r0 = r0.needsProcessing
            if (r0 != 0) goto L572
            int r0 = r1.inGainLeft
            if (r0 != 0) goto L56c
            float r0 = r1.inGain
            r3 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L56c
            com.sonora.player.audio.dsp.BiquadBank r0 = r1.eq
            int r0 = r0.liveCount
            if (r0 != 0) goto L534
            r0 = r2
            goto L535
        L534:
            r0 = 0
        L535:
            if (r0 == 0) goto L56c
            com.sonora.player.audio.dsp.BiquadBank r0 = r1.tone
            int r0 = r0.liveCount
            if (r0 != 0) goto L53f
            r0 = r2
            goto L540
        L53f:
            r0 = 0
        L540:
            if (r0 == 0) goto L56c
            com.sonora.player.audio.dsp.Gate r0 = r1.hallGate
            boolean r0 = r0.getClosed()
            if (r0 == 0) goto L56c
            com.sonora.player.audio.dsp.Gate r0 = r1.freeverbGate
            boolean r0 = r0.getClosed()
            if (r0 == 0) goto L56c
            com.sonora.player.audio.dsp.Gate r0 = r1.reverbGate
            boolean r0 = r0.getClosed()
            if (r0 == 0) goto L56c
            com.sonora.player.audio.dsp.Gate r0 = r1.spatialGate
            boolean r0 = r0.getClosed()
            if (r0 == 0) goto L56c
            com.sonora.player.audio.dsp.SonoraDspUnit r0 = r1.dsp
            boolean r0 = r0.isNeutral()
            if (r0 == 0) goto L56c
            r12 = r2
            goto L56d
        L56c:
            r12 = 0
        L56d:
            if (r12 == 0) goto L572
            r0 = 0
            r1.engineOn = r0
        L572:
            return
    }

    public void putBitmap(android.graphics.Bitmap r3, java.lang.String r4) {
            r2 = this;
            androidx.collection.ArrayMap r0 = androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEYS_TYPE
            java.lang.Object r0 = r0.get(r4)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L20
            int r0 = r0.intValue()
            r1 = 2
            if (r0 != r1) goto L12
            goto L20
        L12:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The "
            java.lang.String r0 = " key cannot be used to put a Bitmap"
            java.lang.String r3 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r3, r4, r0)
            r2.<init>(r3)
            throw r2
        L20:
            java.lang.Object r2 = r2.systemCallbacks
            android.os.Bundle r2 = (android.os.Bundle) r2
            r2.putParcelable(r4, r3)
            return
    }

    public void putLong(long r2, java.lang.String r4) {
            r1 = this;
            androidx.collection.ArrayMap r0 = androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEYS_TYPE
            java.lang.Object r0 = r0.get(r4)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L1f
            int r0 = r0.intValue()
            if (r0 != 0) goto L11
            goto L1f
        L11:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The "
            java.lang.String r3 = " key cannot be used to put a long"
            java.lang.String r2 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r2, r4, r3)
            r1.<init>(r2)
            throw r1
        L1f:
            java.lang.Object r1 = r1.systemCallbacks
            android.os.Bundle r1 = (android.os.Bundle) r1
            r1.putLong(r4, r2)
            return
    }

    public void putRating(java.lang.String r7, androidx.media3.session.legacy.RatingCompat r8) {
            r6 = this;
            androidx.collection.ArrayMap r0 = androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEYS_TYPE
            java.lang.Object r0 = r0.get(r7)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L20
            int r0 = r0.intValue()
            r1 = 3
            if (r0 != r1) goto L12
            goto L20
        L12:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "The "
            java.lang.String r0 = " key cannot be used to put a Rating"
            java.lang.String r7 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r8, r7, r0)
            r6.<init>(r7)
            throw r6
        L20:
            java.lang.Object r0 = r8.mRatingObj
            if (r0 != 0) goto L7d
            boolean r0 = r8.isRated()
            int r1 = r8.mRatingStyle
            if (r0 == 0) goto L77
            r0 = 1
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            float r4 = r8.mRatingValue
            switch(r1) {
                case 1: goto L66;
                case 2: goto L54;
                case 3: goto L49;
                case 4: goto L49;
                case 5: goto L49;
                case 6: goto L37;
                default: goto L35;
            }
        L35:
            r8 = 0
            goto L7f
        L37:
            r0 = 6
            if (r1 != r0) goto L40
            boolean r0 = r8.isRated()
            if (r0 != 0) goto L42
        L40:
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
        L42:
            android.media.Rating r0 = android.media.Rating.newPercentageRating(r4)
            r8.mRatingObj = r0
            goto L7d
        L49:
            float r0 = r8.getStarRating()
            android.media.Rating r0 = android.media.Rating.newStarRating(r1, r0)
            r8.mRatingObj = r0
            goto L7d
        L54:
            r5 = 2
            if (r1 == r5) goto L58
            goto L5f
        L58:
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L5d
            goto L5e
        L5d:
            r0 = r3
        L5e:
            r3 = r0
        L5f:
            android.media.Rating r0 = android.media.Rating.newThumbRating(r3)
            r8.mRatingObj = r0
            goto L7d
        L66:
            if (r1 == r0) goto L69
            goto L70
        L69:
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L6e
            goto L6f
        L6e:
            r0 = r3
        L6f:
            r3 = r0
        L70:
            android.media.Rating r0 = android.media.Rating.newHeartRating(r3)
            r8.mRatingObj = r0
            goto L7d
        L77:
            android.media.Rating r0 = android.media.Rating.newUnratedRating(r1)
            r8.mRatingObj = r0
        L7d:
            java.lang.Object r8 = r8.mRatingObj
        L7f:
            android.os.Parcelable r8 = (android.os.Parcelable) r8
            java.lang.Object r6 = r6.systemCallbacks
            android.os.Bundle r6 = (android.os.Bundle) r6
            r6.putParcelable(r7, r8)
            return
    }

    public void putString(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            androidx.collection.ArrayMap r0 = androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEYS_TYPE
            java.lang.Object r0 = r0.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L20
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L12
            goto L20
        L12:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "The "
            java.lang.String r0 = " key cannot be used to put a String"
            java.lang.String r3 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r4, r3, r0)
            r2.<init>(r3)
            throw r2
        L20:
            java.lang.Object r2 = r2.systemCallbacks
            android.os.Bundle r2 = (android.os.Bundle) r2
            r2.putCharSequence(r3, r4)
            return
    }

    public void putText(java.lang.String r3, java.lang.CharSequence r4) {
            r2 = this;
            androidx.collection.ArrayMap r0 = androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEYS_TYPE
            java.lang.Object r0 = r0.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L20
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L12
            goto L20
        L12:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "The "
            java.lang.String r0 = " key cannot be used to put a CharSequence"
            java.lang.String r3 = androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m(r4, r3, r0)
            r2.<init>(r3)
            throw r2
        L20:
            java.lang.Object r2 = r2.systemCallbacks
            android.os.Bundle r2 = (android.os.Bundle) r2
            r2.putCharSequence(r3, r4)
            return
    }

    public void update(java.lang.Object r6) {
            r5 = this;
            com.sonora.player.audio.dsp.DspParams r6 = (com.sonora.player.audio.dsp.DspParams) r6
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r5 = r5.systemCallbacks
            com.sonora.player.audio.dsp.DspEngine r5 = (com.sonora.player.audio.dsp.DspEngine) r5
            r5.getClass()
        Le:
            int r0 = r5.updateRate
            java.util.concurrent.atomic.AtomicReference r1 = r5.staged
            com.sonora.player.audio.dsp.DspEngine$Staged r2 = new com.sonora.player.audio.dsp.DspEngine$Staged
            double r3 = (double) r0
            double r3 = r6.eqGlobalGainDB(r3)
            r2.<init>(r6, r0, r3)
            r1.set(r2)
            int r1 = r5.updateRate
            if (r1 != r0) goto Le
            return
    }

    public coil.request.Options updateOptionsOnWorkerThread(coil.request.Options r18) {
            r17 = this;
            r0 = r18
            android.graphics.Bitmap$Config r2 = r0.config
            coil.request.CachePolicy r1 = r0.networkCachePolicy
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.HARDWARE
            boolean r3 = r1.readEnabled
            if (r3 == 0) goto L23
            r3 = r17
            java.lang.Object r3 = r3.systemCallbacks
            coil.util.SystemCallbacks r3 = (coil.util.SystemCallbacks) r3
            monitor-enter(r3)
            r3.registerNetworkObserver()     // Catch: java.lang.Throwable -> L20
            boolean r4 = r3._isOnline     // Catch: java.lang.Throwable -> L20
            monitor-exit(r3)
            if (r4 != 0) goto L23
            coil.request.CachePolicy r1 = coil.request.CachePolicy.DISABLED
            r3 = 1
        L1e:
            r15 = r1
            goto L25
        L20:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
            throw r0
        L23:
            r3 = 0
            goto L1e
        L25:
            if (r3 == 0) goto L49
            android.content.Context r1 = r0.context
            android.graphics.ColorSpace r3 = r0.colorSpace
            coil.size.Size r4 = r0.size
            coil.size.Scale r5 = r0.scale
            boolean r6 = r0.allowInexactSize
            boolean r7 = r0.allowRgb565
            boolean r8 = r0.premultipliedAlpha
            java.lang.String r9 = r0.diskCacheKey
            okhttp3.Headers r10 = r0.headers
            coil.request.Tags r11 = r0.tags
            coil.request.Parameters r12 = r0.parameters
            coil.request.CachePolicy r13 = r0.memoryCachePolicy
            coil.request.CachePolicy r14 = r0.diskCachePolicy
            coil.request.Options r16 = new coil.request.Options
            r0 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r16
        L49:
            return r0
    }
}
