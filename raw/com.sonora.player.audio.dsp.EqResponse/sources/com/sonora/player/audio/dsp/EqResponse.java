package com.sonora.player.audio.dsp;

/* loaded from: classes.dex */
public final class EqResponse {

    public final class Biquad {
        public final double a1;
        public final double a2;
        public final double b0;
        public final double b1;
        public final double b2;

        public Biquad(double r1, double r3, double r5, double r7, double r9) {
                r0 = this;
                r0.<init>()
                r0.b0 = r1
                r0.b1 = r3
                r0.b2 = r5
                r0.a1 = r7
                r0.a2 = r9
                return
        }

        public final boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof com.sonora.player.audio.dsp.EqResponse.Biquad
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.sonora.player.audio.dsp.EqResponse$Biquad r8 = (com.sonora.player.audio.dsp.EqResponse.Biquad) r8
                double r3 = r8.b0
                double r5 = r7.b0
                int r1 = java.lang.Double.compare(r5, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                double r3 = r7.b1
                double r5 = r8.b1
                int r1 = java.lang.Double.compare(r3, r5)
                if (r1 == 0) goto L22
                return r2
            L22:
                double r3 = r7.b2
                double r5 = r8.b2
                int r1 = java.lang.Double.compare(r3, r5)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                double r3 = r7.a1
                double r5 = r8.a1
                int r1 = java.lang.Double.compare(r3, r5)
                if (r1 == 0) goto L38
                return r2
            L38:
                double r3 = r7.a2
                double r7 = r8.a2
                int r7 = java.lang.Double.compare(r3, r7)
                if (r7 == 0) goto L43
                return r2
            L43:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                double r0 = r4.b0
                int r0 = java.lang.Double.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                double r2 = r4.b1
                int r0 = okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility.m(r2, r0, r1)
                double r2 = r4.b2
                int r0 = okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility.m(r2, r0, r1)
                double r2 = r4.a1
                int r0 = okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility.m(r2, r0, r1)
                double r1 = r4.a2
                int r4 = java.lang.Double.hashCode(r1)
                int r4 = r4 + r0
                return r4
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Biquad(b0="
                r0.<init>(r1)
                double r1 = r3.b0
                r0.append(r1)
                java.lang.String r1 = ", b1="
                r0.append(r1)
                double r1 = r3.b1
                r0.append(r1)
                java.lang.String r1 = ", b2="
                r0.append(r1)
                double r1 = r3.b2
                r0.append(r1)
                java.lang.String r1 = ", a1="
                r0.append(r1)
                double r1 = r3.a1
                r0.append(r1)
                java.lang.String r1 = ", a2="
                r0.append(r1)
                double r1 = r3.a2
                r0.append(r1)
                java.lang.String r3 = ")"
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    static {
            return
    }

    public static final double access$limit(double r1, double r3, double r5, double r7) {
            kotlin.SynchronizedLazyImpl r0 = com.sonora.player.audio.dsp.DspParams.flatBands$delegate
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 < 0) goto Ld
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r3 > 0) goto Lb
            goto L14
        Lb:
            r1 = r5
            goto L14
        Ld:
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L13
            r1 = r3
            goto L14
        L13:
            r1 = r7
        L14:
            return r1
    }

    public static boolean design$app_release(com.sonora.player.settings.EQBandType r27, float r28, float r29, float r30, double r31, double[] r33, int r34) {
            r0 = r27
            r1 = r33
            java.lang.String r2 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            java.lang.String r2 = "out"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            r2 = 1184645120(0x469c4000, float:20000.0)
            r3 = r28
            float r2 = java.lang.Math.min(r2, r3)
            r3 = 1101004800(0x41a00000, float:20.0)
            float r2 = java.lang.Math.max(r3, r2)
            double r2 = (double) r2
            r4 = 4602498675187552092(0x3fdf5c28f5c28f5c, double:0.49)
            double r4 = r4 * r31
            double r2 = java.lang.Math.min(r2, r4)
            r4 = 1084227584(0x40a00000, float:5.0)
            r5 = r29
            float r4 = java.lang.Math.min(r4, r5)
            r5 = 1028443341(0x3d4ccccd, float:0.05)
            float r4 = java.lang.Math.max(r5, r4)
            double r4 = (double) r4
            r6 = 1103101952(0x41c00000, float:24.0)
            r7 = r30
            float r6 = java.lang.Math.min(r6, r7)
            r7 = -1044381696(0xffffffffc1c00000, float:-24.0)
            float r6 = java.lang.Math.max(r7, r6)
            double r6 = (double) r6
            r8 = 4618760256179416344(0x401921fb54442d18, double:6.283185307179586)
            double r2 = r2 * r8
            double r2 = r2 / r31
            double r8 = java.lang.Math.cos(r2)
            double r10 = java.lang.Math.sin(r2)
            r12 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r14 = java.lang.Math.log(r12)
            r12 = 2
            double r12 = (double) r12
            double r14 = r14 / r12
            double r14 = r14 * r4
            double r14 = r14 * r2
            double r14 = r14 / r10
            double r2 = java.lang.Math.sinh(r14)
            double r2 = r2 * r10
            r4 = 40
            double r4 = (double) r4
            double r6 = r6 / r4
            r4 = 4621819117588971520(0x4024000000000000, double:10.0)
            double r4 = java.lang.Math.pow(r4, r6)
            int r6 = r27.ordinal()
            r7 = -2
            r14 = 1
            switch(r6) {
                case 0: goto L13b;
                case 1: goto L129;
                case 2: goto L10d;
                case 3: goto Ld8;
                case 4: goto L9e;
                case 5: goto L129;
                case 6: goto L10d;
                case 7: goto L91;
                case 8: goto L82;
                case 9: goto Ld8;
                case 10: goto L9e;
                default: goto L7c;
            }
        L7c:
            coil.network.HttpException r0 = new coil.network.HttpException
            r0.<init>()
            throw r0
        L82:
            double r4 = (double) r7
            double r4 = r4 * r8
            double r6 = (double) r14
            double r8 = r6 + r2
            double r6 = r6 - r2
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r10 = r4
            r15 = r8
            r4 = r2
            r8 = r6
            r6 = r10
            goto L151
        L91:
            double r4 = -r2
            double r10 = (double) r14
            double r12 = r10 + r2
            double r6 = (double) r7
            double r6 = r6 * r8
            double r8 = r10 - r2
            r15 = r12
            r10 = 0
            goto L151
        L9e:
            com.sonora.player.settings.EQBandType r6 = com.sonora.player.settings.EQBandType.highShelf
            if (r0 != r6) goto Laa
            double r10 = r10 / r12
            r2 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = java.lang.Math.sqrt(r2)
            double r2 = r2 * r10
        Laa:
            double r10 = java.lang.Math.sqrt(r4)
            double r10 = r10 * r12
            double r10 = r10 * r2
            double r2 = (double) r14
            double r15 = r4 + r2
            double r2 = r4 - r2
            double r17 = r2 * r8
            double r19 = r15 + r17
            double r21 = r19 + r10
            double r21 = r21 * r4
            double r6 = (double) r7
            double r6 = r6 * r4
            double r8 = r8 * r15
            double r23 = r2 + r8
            double r6 = r6 * r23
            double r19 = r19 - r10
            double r4 = r4 * r19
            double r15 = r15 - r17
            double r17 = r15 + r10
            double r2 = r2 - r8
            double r2 = r2 * r12
            double r8 = r15 - r10
            r10 = r6
        Ld1:
            r15 = r17
            r6 = r2
            r2 = r21
            goto L151
        Ld8:
            com.sonora.player.settings.EQBandType r6 = com.sonora.player.settings.EQBandType.lowShelf
            if (r0 != r6) goto Le4
            double r10 = r10 / r12
            r2 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = java.lang.Math.sqrt(r2)
            double r2 = r2 * r10
        Le4:
            double r10 = java.lang.Math.sqrt(r4)
            double r10 = r10 * r12
            double r10 = r10 * r2
            double r2 = (double) r14
            double r15 = r4 + r2
            double r2 = r4 - r2
            double r17 = r2 * r8
            double r19 = r15 - r17
            double r21 = r19 + r10
            double r21 = r21 * r4
            double r12 = r12 * r4
            double r8 = r8 * r15
            double r23 = r2 - r8
            double r12 = r12 * r23
            double r19 = r19 - r10
            double r4 = r4 * r19
            double r15 = r15 + r17
            double r17 = r15 + r10
            double r6 = (double) r7
            double r2 = r2 + r8
            double r2 = r2 * r6
            double r6 = r15 - r10
            r8 = r6
            r10 = r12
            goto Ld1
        L10d:
            com.sonora.player.settings.EQBandType r4 = com.sonora.player.settings.EQBandType.highPass
            if (r0 != r4) goto L119
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = java.lang.Math.sqrt(r4)
            double r2 = r10 / r2
        L119:
            double r4 = (double) r14
            double r10 = r4 + r8
            double r12 = r10 / r12
            double r10 = -r10
        L11f:
            double r15 = r4 + r2
            double r6 = (double) r7
            double r6 = r6 * r8
            double r2 = r4 - r2
            r8 = r2
            r2 = r12
            r4 = r2
            goto L151
        L129:
            com.sonora.player.settings.EQBandType r4 = com.sonora.player.settings.EQBandType.lowPass
            if (r0 != r4) goto L135
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = java.lang.Math.sqrt(r4)
            double r2 = r10 / r2
        L135:
            double r4 = (double) r14
            double r10 = r4 - r8
            double r12 = r10 / r12
            goto L11f
        L13b:
            double r10 = (double) r14
            double r12 = r2 * r4
            double r15 = r10 + r12
            double r6 = (double) r7
            double r6 = r6 * r8
            double r8 = r10 - r12
            double r2 = r2 / r4
            double r4 = r10 + r2
            double r2 = r10 - r2
            r10 = r6
            r25 = r2
            r2 = r15
            r15 = r4
            r4 = r8
            r8 = r25
        L151:
            boolean r0 = java.lang.Double.isNaN(r15)
            r12 = 0
            if (r0 != 0) goto L191
            boolean r0 = java.lang.Double.isInfinite(r15)
            if (r0 != 0) goto L191
            r17 = 0
            int r0 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r0 != 0) goto L165
            goto L191
        L165:
            double r2 = r2 / r15
            double r10 = r10 / r15
            double r4 = r4 / r15
            double r6 = r6 / r15
            double r8 = r8 / r15
            int r0 = (r2 > r2 ? 1 : (r2 == r2 ? 0 : -1))
            if (r0 != 0) goto L191
            int r0 = (r10 > r10 ? 1 : (r10 == r10 ? 0 : -1))
            if (r0 != 0) goto L191
            int r0 = (r4 > r4 ? 1 : (r4 == r4 ? 0 : -1))
            if (r0 != 0) goto L191
            int r0 = (r6 > r6 ? 1 : (r6 == r6 ? 0 : -1))
            if (r0 != 0) goto L191
            int r0 = (r8 > r8 ? 1 : (r8 == r8 ? 0 : -1))
            if (r0 != 0) goto L191
            r1[r34] = r2
            int r0 = r34 + 1
            r1[r0] = r10
            int r0 = r34 + 2
            r1[r0] = r4
            int r0 = r34 + 3
            r1[r0] = r6
            int r0 = r34 + 4
            r1[r0] = r8
            return r14
        L191:
            return r12
    }

    public static java.util.ArrayList filters(java.util.List r25, double r26) {
            java.lang.String r0 = "bands"
            r1 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2 = 0
            int r0 = (r26 > r2 ? 1 : (r26 == r2 ? 0 : -1))
            if (r0 <= 0) goto L10
            r2 = r26
            goto L15
        L10:
            r2 = 4676829883349860352(0x40e7700000000000, double:48000.0)
        L15:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r25.iterator()
        L1e:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L68
            java.lang.Object r4 = r1.next()
            com.sonora.player.settings.EQBand r4 = (com.sonora.player.settings.EQBand) r4
            java.lang.String r5 = "band"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
            boolean r5 = r4.bypass
            r12 = 0
            if (r5 == 0) goto L35
            goto L62
        L35:
            r5 = 5
            double[] r13 = new double[r5]
            float r5 = r4.frequency
            r11 = 0
            com.sonora.player.settings.EQBandType r6 = r4.type
            float r7 = r4.bandwidth
            float r8 = r4.gain
            r4 = r6
            r6 = r7
            r7 = r8
            r8 = r2
            r10 = r13
            boolean r4 = design$app_release(r4, r5, r6, r7, r8, r10, r11)
            if (r4 != 0) goto L4d
            goto L62
        L4d:
            com.sonora.player.audio.dsp.EqResponse$Biquad r12 = new com.sonora.player.audio.dsp.EqResponse$Biquad
            r4 = 0
            r15 = r13[r4]
            r4 = 1
            r17 = r13[r4]
            r4 = 2
            r19 = r13[r4]
            r4 = 3
            r21 = r13[r4]
            r4 = 4
            r23 = r13[r4]
            r14 = r12
            r14.<init>(r15, r17, r19, r21, r23)
        L62:
            if (r12 == 0) goto L1e
            r0.add(r12)
            goto L1e
        L68:
            return r0
    }

    public static com.sonora.player.audio.dsp.ReverbRoom forSize(double r3) {
            r0 = 0
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 < 0) goto Ld
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 > 0) goto Ld
            goto Le
        Ld:
            r3 = r0
        Le:
            r0 = 4593311331947716280(0x3fbeb851eb851eb8, double:0.12)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L1a
            com.sonora.player.audio.dsp.ReverbRoom r3 = com.sonora.player.audio.dsp.ReverbRoom.smallRoom
            goto L5e
        L1a:
            r0 = 4598175219545276416(0x3fd0000000000000, double:0.25)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L23
            com.sonora.player.audio.dsp.ReverbRoom r3 = com.sonora.player.audio.dsp.ReverbRoom.mediumRoom
            goto L5e
        L23:
            r0 = 4600517091351509074(0x3fd851eb851eb852, double:0.38)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L2f
            com.sonora.player.audio.dsp.ReverbRoom r3 = com.sonora.player.audio.dsp.ReverbRoom.largeRoom
            goto L5e
        L2f:
            r0 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L38
            com.sonora.player.audio.dsp.ReverbRoom r3 = com.sonora.player.audio.dsp.ReverbRoom.mediumChamber
            goto L5e
        L38:
            r0 = 4603759683083215831(0x3fe3d70a3d70a3d7, double:0.62)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L44
            com.sonora.player.audio.dsp.ReverbRoom r3 = com.sonora.player.audio.dsp.ReverbRoom.largeChamber
            goto L5e
        L44:
            r0 = 4604840546993784750(0x3fe7ae147ae147ae, double:0.74)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L50
            com.sonora.player.audio.dsp.ReverbRoom r3 = com.sonora.player.audio.dsp.ReverbRoom.mediumHall
            goto L5e
        L50:
            r0 = 4605921410904353669(0x3feb851eb851eb85, double:0.86)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 >= 0) goto L5c
            com.sonora.player.audio.dsp.ReverbRoom r3 = com.sonora.player.audio.dsp.ReverbRoom.largeHall
            goto L5e
        L5c:
            com.sonora.player.audio.dsp.ReverbRoom r3 = com.sonora.player.audio.dsp.ReverbRoom.cathedral
        L5e:
            return r3
    }

    public static com.sonora.player.audio.dsp.DspParams from(com.sonora.player.settings.AppSettings r89, double r90) {
            r0 = r89
            java.lang.String r1 = "settings"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            com.sonora.player.audio.dsp.DspParams r1 = new com.sonora.player.audio.dsp.DspParams
            boolean r5 = r89.getEqEnabled()
            java.util.List r6 = r89.getEqBands()
            double r7 = r89.getEqPreampDB()
            boolean r9 = r89.getEqAutoPreamp()
            boolean r10 = r89.getToneEnabled()
            kotlin.reflect.KProperty[] r2 = com.sonora.player.settings.AppSettings.$$delegatedProperties
            r3 = 30
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.bassDB$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r11 = r3.doubleValue()
            r3 = 31
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.trebleDB$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r13 = r3.doubleValue()
            r3 = 32
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.bassFrequency$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r15 = r3.doubleValue()
            r3 = 33
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.trebleFrequency$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r17 = r3.doubleValue()
            boolean r19 = r89.getReverbEnabled()
            com.sonora.player.settings.ReverbEngine r20 = r89.getReverbEngine()
            r3 = 42
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.reverbMix$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r21 = r3.doubleValue()
            r3 = 36
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.reverbDamp$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r23 = r3.doubleValue()
            r3 = 37
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.reverbFilter$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r25 = r3.doubleValue()
            r3 = 38
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.reverbFade$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r27 = r3.doubleValue()
            r3 = 39
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.reverbPreDelay$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r29 = r3.doubleValue()
            r3 = 40
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.reverbPreDelayMix$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r31 = r3.doubleValue()
            r3 = 41
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.reverbSize$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r33 = r3.doubleValue()
            double r35 = r89.getReverbClarity()
            double r37 = r89.getReverbBassDistance()
            r3 = 47
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.studioMix$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r39 = r3.doubleValue()
            double r41 = r89.getStudioDecay()
            r3 = 49
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.studioSize$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r43 = r3.doubleValue()
            double r45 = r89.getStudioPreDelayMS()
            double r47 = r89.getStudioBassDecay()
            double r49 = r89.getStudioTrebleDecay()
            r3 = 53
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.studioLowCut$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r51 = r3.doubleValue()
            r3 = 54
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.studioHighCut$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r53 = r3.doubleValue()
            r3 = 55
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.studioDiffusion$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r55 = r3.doubleValue()
            r3 = 56
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.studioModulation$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r57 = r3.doubleValue()
            double r59 = r89.getStudioEarly()
            r3 = 58
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.studioWidth$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r61 = r3.doubleValue()
            r3 = 61
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.studioPresence$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r63 = r3.doubleValue()
            androidx.compose.runtime.ParcelableSnapshotMutableState r3 = r0.studioFreeze$delegate
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r65 = r3.booleanValue()
            boolean r66 = r89.getSpatialEnabled()
            r3 = 63
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.spatialAmount$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r67 = r3.doubleValue()
            r3 = 64
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.spatialWidth$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r69 = r3.doubleValue()
            r3 = 65
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.spatialCrossfeed$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r71 = r3.doubleValue()
            r3 = 66
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.spatialDepth$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r73 = r3.doubleValue()
            r3 = 67
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.spatialElevation$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r75 = r3.doubleValue()
            double r77 = r89.getStereoWidth()
            double r79 = r89.getBalance()
            boolean r81 = r89.getMonoDownmix()
            r3 = 71
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.limiterEnabled$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r82 = r3.booleanValue()
            r3 = 72
            r3 = r2[r3]
            coil.memory.RealStrongMemoryCache r4 = r0.limiterThresholdDB$delegate
            java.lang.Object r3 = r4.getValue(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r83 = r3.doubleValue()
            r3 = 73
            r2 = r2[r3]
            coil.memory.RealStrongMemoryCache r3 = r0.limiterReleaseMS$delegate
            java.lang.Object r2 = r3.getValue(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            double r85 = r2.doubleValue()
            double r87 = r89.getMasterPreampDB()
            r2 = r1
            r3 = r90
            r2.<init>(r3, r5, r6, r7, r9, r10, r11, r13, r15, r17, r19, r20, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39, r41, r43, r45, r47, r49, r51, r53, r55, r57, r59, r61, r63, r65, r66, r67, r69, r71, r73, r75, r77, r79, r81, r82, r83, r85, r87)
            return r1
    }

    public static double maxBoostDB(java.util.List r16, double r17) {
            r0 = r16
            java.lang.String r1 = "bands"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r1 = 0
            int r3 = (r17 > r1 ? 1 : (r17 == r1 ? 0 : -1))
            if (r3 <= 0) goto L10
            r3 = r17
            goto L15
        L10:
            r3 = 4676829883349860352(0x40e7700000000000, double:48000.0)
        L15:
            java.util.ArrayList r5 = filters(r0, r3)
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L20
            return r1
        L20:
            r6 = 4626322717216342016(0x4034000000000000, double:20.0)
            double r6 = java.lang.Math.log10(r6)
            r8 = 4671226772094713856(0x40d3880000000000, double:20000.0)
            double r8 = java.lang.Math.log10(r8)
            r10 = 0
            r11 = r1
        L31:
            r13 = 200(0xc8, float:2.8E-43)
            if (r10 >= r13) goto L51
            double r13 = (double) r10
            r15 = 199(0xc7, float:2.79E-43)
            double r1 = (double) r15
            double r13 = r13 / r1
            double r1 = r8 - r6
            double r1 = r1 * r13
            double r1 = r1 + r6
            r13 = 4621819117588971520(0x4024000000000000, double:10.0)
            double r1 = java.lang.Math.pow(r13, r1)
            double r1 = responseDB(r1, r5, r3)
            double r11 = java.lang.Math.max(r11, r1)
            int r10 = r10 + 1
            r1 = 0
            goto L31
        L51:
            java.util.Iterator r0 = r16.iterator()
        L55:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L7e
            java.lang.Object r1 = r0.next()
            com.sonora.player.settings.EQBand r1 = (com.sonora.player.settings.EQBand) r1
            boolean r2 = r1.bypass
            if (r2 != 0) goto L55
            r2 = 1184645120(0x469c4000, float:20000.0)
            float r1 = r1.frequency
            float r1 = java.lang.Math.min(r2, r1)
            r2 = 1101004800(0x41a00000, float:20.0)
            float r1 = java.lang.Math.max(r2, r1)
            double r1 = (double) r1
            double r1 = responseDB(r1, r5, r3)
            double r11 = java.lang.Math.max(r11, r1)
            goto L55
        L7e:
            r1 = 0
            double r0 = java.lang.Math.max(r1, r11)
            return r0
    }

    public static double responseDB(double r27, java.util.ArrayList r29, double r30) {
            boolean r0 = r29.isEmpty()
            r1 = 0
            if (r0 == 0) goto L9
            return r1
        L9:
            int r0 = (r30 > r1 ? 1 : (r30 == r1 ? 0 : -1))
            if (r0 <= 0) goto L10
            r3 = r30
            goto L15
        L10:
            r3 = 4676829883349860352(0x40e7700000000000, double:48000.0)
        L15:
            r0 = 2
            double r5 = (double) r0
            double r7 = r3 / r5
            r9 = 4607173411600762667(0x3feff7ced916872b, double:0.999)
            double r7 = r7 * r9
            r9 = r27
            double r7 = java.lang.Math.min(r9, r7)
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = java.lang.Math.max(r9, r7)
            r11 = 4618760256179416344(0x401921fb54442d18, double:6.283185307179586)
            double r7 = r7 * r11
            double r7 = r7 / r3
            double r3 = java.lang.Math.cos(r7)
            double r11 = java.lang.Math.sin(r7)
            double r5 = r5 * r7
            double r7 = java.lang.Math.cos(r5)
            double r5 = java.lang.Math.sin(r5)
            int r0 = r29.size()
            r13 = 0
        L48:
            if (r13 >= r0) goto Lb1
            r9 = r29
            java.lang.Object r10 = r9.get(r13)
            com.sonora.player.audio.dsp.EqResponse$Biquad r10 = (com.sonora.player.audio.dsp.EqResponse.Biquad) r10
            double r14 = r10.b0
            r16 = r0
            r17 = r1
            double r0 = r10.b1
            double r19 = r0 * r3
            double r19 = r19 + r14
            double r14 = r10.b2
            double r21 = r14 * r7
            double r21 = r21 + r19
            double r0 = r0 * r11
            double r14 = r14 * r5
            double r14 = r14 + r0
            double r0 = -r14
            r2 = 1
            double r14 = (double) r2
            r19 = r0
            double r0 = r10.a1
            double r23 = r0 * r3
            double r23 = r23 + r14
            double r14 = r10.a2
            double r25 = r14 * r7
            double r25 = r25 + r23
            double r0 = r0 * r11
            double r14 = r14 * r5
            double r14 = r14 + r0
            double r0 = -r14
            double r25 = r25 * r25
            double r0 = r0 * r0
            double r0 = r0 + r25
            r14 = 4158027847206421152(0x39b4484bfeebc2a0, double:1.0E-30)
            int r2 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r2 > 0) goto L8d
            r14 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            goto L94
        L8d:
            double r21 = r21 * r21
            double r14 = r19 * r19
            double r14 = r14 + r21
            double r14 = r14 / r0
        L94:
            r0 = 4427486594234968593(0x3d719799812dea11, double:1.0E-12)
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 <= 0) goto La6
            r0 = 10
            double r0 = (double) r0
            double r14 = java.lang.Math.log10(r14)
            double r14 = r14 * r0
            goto La8
        La6:
            r14 = -4585227370616586240(0xc05e000000000000, double:-120.0)
        La8:
            double r1 = r17 + r14
            int r13 = r13 + 1
            r0 = r16
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            goto L48
        Lb1:
            r13 = -4585227370616586240(0xc05e000000000000, double:-120.0)
            double r0 = java.lang.Math.max(r13, r1)
            return r0
    }
}
