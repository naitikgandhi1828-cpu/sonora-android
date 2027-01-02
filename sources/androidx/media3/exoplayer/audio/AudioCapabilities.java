package androidx.media3.exoplayer.audio;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import androidx.compose.ui.draw.DrawResult;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Util;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.RegularImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class AudioCapabilities {
    public static final ImmutableMap ALL_SURROUND_ENCODINGS_AND_MAX_CHANNELS;
    public static final AudioCapabilities DEFAULT_AUDIO_CAPABILITIES = new AudioCapabilities(ImmutableList.of((Object) AudioProfile.DEFAULT_AUDIO_PROFILE));
    public static final RegularImmutableList EXTERNAL_SURROUND_SOUND_ENCODINGS;
    public final SparseArray encodingToAudioProfile = new SparseArray();
    public final int maxChannelCount;

    static {
        Object[] objArr = {2, 5, 6};
        Maps.checkElementsNotNull(3, objArr);
        EXTERNAL_SURROUND_SOUND_ENCODINGS = ImmutableList.asImmutableList(3, objArr);
        Splitter splitter = new Splitter(4);
        splitter.put(5, 6);
        splitter.put(17, 6);
        splitter.put(7, 6);
        splitter.put(30, 10);
        splitter.put(18, 6);
        splitter.put(6, 8);
        splitter.put(8, 8);
        splitter.put(14, 8);
        ALL_SURROUND_ENCODINGS_AND_MAX_CHANNELS = splitter.buildOrThrow();
    }

    public AudioCapabilities(RegularImmutableList regularImmutableList) {
        for (int i = 0; i < regularImmutableList.size; i++) {
            AudioProfile audioProfile = (AudioProfile) regularImmutableList.get(i);
            this.encodingToAudioProfile.put(audioProfile.encoding, audioProfile);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.encodingToAudioProfile.size(); i3++) {
            i2 = Math.max(i2, ((AudioProfile) this.encodingToAudioProfile.valueAt(i3)).maxChannelCount);
        }
        this.maxChannelCount = i2;
    }

    public static RegularImmutableList getAudioProfiles(int[] iArr, int i) {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            builder.add(new AudioProfile(i2, i));
        }
        return builder.build();
    }

    public static AudioCapabilities getCapabilitiesInternal(Context context, AudioAttributes audioAttributes, DrawResult drawResult) {
        return getCapabilitiesInternal(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), audioAttributes, drawResult);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        if (r3 == null) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean contentEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioCapabilities)) {
            return false;
        }
        AudioCapabilities audioCapabilities = (AudioCapabilities) obj;
        SparseArray sparseArray = this.encodingToAudioProfile;
        SparseArray sparseArray2 = audioCapabilities.encodingToAudioProfile;
        int i = Util.SDK_INT;
        if (sparseArray != null) {
            if (sparseArray2 != null) {
                if (Util.SDK_INT >= 31) {
                    contentEquals = sparseArray.contentEquals(sparseArray2);
                } else {
                    int size = sparseArray.size();
                    if (size == sparseArray2.size()) {
                        for (int i2 = 0; i2 < size; i2++) {
                            if (Objects.equals(sparseArray.valueAt(i2), sparseArray2.get(sparseArray.keyAt(i2)))) {
                            }
                        }
                        contentEquals = true;
                    }
                }
            }
            contentEquals = false;
            break;
        }
        return contentEquals && this.maxChannelCount == audioCapabilities.maxChannelCount;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fa, code lost:
    
        if (r15 != 5) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0115 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair getEncodingAndChannelConfigForPassthrough(AudioAttributes audioAttributes, Format format) {
        int audioTrackChannelConfig;
        String str = format.sampleMimeType;
        str.getClass();
        int encoding = MimeTypes.getEncoding(str, format.codecs);
        Integer valueOf = Integer.valueOf(encoding);
        ImmutableMap immutableMap = ALL_SURROUND_ENCODINGS_AND_MAX_CHANNELS;
        if (!immutableMap.containsKey(valueOf)) {
            return null;
        }
        int i = 6;
        if (encoding == 18 && !supportsEncoding(18)) {
            encoding = 6;
        } else if ((encoding == 8 && !supportsEncoding(8)) || (encoding == 30 && !supportsEncoding(30))) {
            encoding = 7;
        }
        if (!supportsEncoding(encoding)) {
            return null;
        }
        AudioProfile audioProfile = (AudioProfile) this.encodingToAudioProfile.get(encoding);
        audioProfile.getClass();
        ?? r10 = false;
        int i2 = 10;
        int i3 = audioProfile.maxChannelCount;
        ImmutableSet immutableSet = audioProfile.channelMasks;
        int i4 = format.channelCount;
        if (i4 == -1 || encoding == 18) {
            int i5 = format.sampleRate;
            if (i5 == -1) {
                i5 = 48000;
            }
            if (immutableSet == null) {
                int i6 = Util.SDK_INT;
                int i7 = audioProfile.encoding;
                if (i6 >= 29) {
                    while (true) {
                        if (i2 <= 0) {
                            break;
                        }
                        int audioTrackChannelConfig2 = Util.getAudioTrackChannelConfig(i2);
                        if (audioTrackChannelConfig2 != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i7).setSampleRate(i5).setChannelMask(audioTrackChannelConfig2).build(), (android.media.AudioAttributes) audioAttributes.getAudioAttributesV21().flagsBuilder)) {
                            r10 = i2;
                            break;
                        }
                        i2--;
                    }
                    i3 = r10;
                } else {
                    Object obj = immutableMap.get(Integer.valueOf(i7));
                    i3 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
            i4 = i3;
        } else if (!format.sampleMimeType.equals("audio/vnd.dts.uhd;profile=p2") || Util.SDK_INT >= 33) {
            if (immutableSet != null) {
                int audioTrackChannelConfig3 = Util.getAudioTrackChannelConfig(i4);
                if (audioTrackChannelConfig3 != 0) {
                    r10 = immutableSet.contains(Integer.valueOf(audioTrackChannelConfig3));
                }
            } else if (i4 <= i3) {
                r10 = true;
            }
            if (r10 == false) {
                return null;
            }
        } else if (i4 > 10) {
            return null;
        }
        int i8 = Util.SDK_INT;
        if (i8 <= 28) {
            if (i4 == 7) {
                i = 8;
            } else if (i4 != 3) {
                if (i4 != 4) {
                }
            }
            if (i8 <= 26 && "fugu".equals(Util.DEVICE) && i == 1) {
                i = 2;
            }
            audioTrackChannelConfig = Util.getAudioTrackChannelConfig(i);
            if (audioTrackChannelConfig != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(encoding), Integer.valueOf(audioTrackChannelConfig));
        }
        i = i4;
        if (i8 <= 26) {
            i = 2;
        }
        audioTrackChannelConfig = Util.getAudioTrackChannelConfig(i);
        if (audioTrackChannelConfig != 0) {
        }
    }

    public final int hashCode() {
        int i;
        SparseArray sparseArray = this.encodingToAudioProfile;
        if (Util.SDK_INT >= 31) {
            i = sparseArray.contentHashCode();
        } else {
            int i2 = 17;
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                i2 = Objects.hashCode(sparseArray.valueAt(i3)) + ((sparseArray.keyAt(i3) + (i2 * 31)) * 31);
            }
            i = i2;
        }
        return (i * 31) + this.maxChannelCount;
    }

    public final boolean supportsEncoding(int i) {
        SparseArray sparseArray = this.encodingToAudioProfile;
        int i2 = Util.SDK_INT;
        return sparseArray.indexOfKey(i) >= 0;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.maxChannelCount + ", audioProfiles=" + this.encodingToAudioProfile + "]";
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x0267, code lost:
    
        if ("Xiaomi".equals(r4) == false) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AudioCapabilities getCapabilitiesInternal(Context context, Intent intent, AudioAttributes audioAttributes, DrawResult drawResult) {
        DrawResult drawResult2;
        List audioDevicesForAttributes;
        AudioDeviceInfo[] audioDeviceInfoArr;
        List directProfilesForAttributes;
        int encapsulationType;
        int format;
        int[] channelMasks;
        int[] channelMasks2;
        Object systemService = context.getSystemService("audio");
        systemService.getClass();
        AudioManager audioManager = (AudioManager) systemService;
        if (drawResult != null) {
            drawResult2 = drawResult;
        } else {
            drawResult2 = null;
            if (Util.SDK_INT >= 33) {
                try {
                    audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes((android.media.AudioAttributes) audioAttributes.getAudioAttributesV21().flagsBuilder);
                    if (!audioDevicesForAttributes.isEmpty()) {
                        drawResult2 = new DrawResult((AudioDeviceInfo) audioDevicesForAttributes.get(0));
                    }
                } catch (RuntimeException unused) {
                }
            }
        }
        int i = Util.SDK_INT;
        ImmutableMap immutableMap = ALL_SURROUND_ENCODINGS_AND_MAX_CHANNELS;
        if (i >= 33 && (Util.isTv(context) || (i >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
            directProfilesForAttributes = audioManager.getDirectProfilesForAttributes((android.media.AudioAttributes) audioAttributes.getAudioAttributesV21().flagsBuilder);
            HashMap hashMap = new HashMap();
            hashMap.put(2, new HashSet(DurationKt.asList(12)));
            for (int i2 = 0; i2 < directProfilesForAttributes.size(); i2++) {
                android.media.AudioProfile m = AudioCapabilities$$ExternalSyntheticApiModelOutline0.m(directProfilesForAttributes.get(i2));
                encapsulationType = m.getEncapsulationType();
                if (encapsulationType != 1) {
                    format = m.getFormat();
                    if (Util.isEncodingLinearPcm(format) || immutableMap.containsKey(Integer.valueOf(format))) {
                        if (hashMap.containsKey(Integer.valueOf(format))) {
                            Set set = (Set) hashMap.get(Integer.valueOf(format));
                            set.getClass();
                            channelMasks2 = m.getChannelMasks();
                            set.addAll(DurationKt.asList(channelMasks2));
                        } else {
                            Integer valueOf = Integer.valueOf(format);
                            channelMasks = m.getChannelMasks();
                            hashMap.put(valueOf, new HashSet(DurationKt.asList(channelMasks)));
                        }
                    }
                }
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            for (Map.Entry entry : hashMap.entrySet()) {
                builder.add(new AudioProfile(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
            }
            return new AudioCapabilities(builder.build());
        }
        if (i >= 23) {
            if (drawResult2 == null) {
                audioDeviceInfoArr = audioManager.getDevices(2);
            } else {
                audioDeviceInfoArr = new AudioDeviceInfo[]{(AudioDeviceInfo) drawResult2.block};
            }
            ImmutableSet.Builder builder2 = new ImmutableSet.Builder(4);
            Integer[] numArr = {8, 7};
            Maps.checkElementsNotNull(2, numArr);
            builder2.ensureRoomFor(2);
            System.arraycopy(numArr, 0, builder2.contents, builder2.size, 2);
            builder2.size += 2;
            if (i >= 31) {
                Integer[] numArr2 = {26, 27};
                Maps.checkElementsNotNull(2, numArr2);
                builder2.ensureRoomFor(2);
                System.arraycopy(numArr2, 0, builder2.contents, builder2.size, 2);
                builder2.size += 2;
            }
            if (i >= 33) {
                builder2.add(30);
            }
            ImmutableSet build = builder2.build();
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (build.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return DEFAULT_AUDIO_CAPABILITIES;
                }
            }
        }
        ImmutableSet.Builder builder3 = new ImmutableSet.Builder(4);
        builder3.add(2);
        int i3 = Util.SDK_INT;
        if (i3 >= 29 && (Util.isTv(context) || (i3 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
            ImmutableList.Builder builder4 = ImmutableList.builder();
            ImmutableSet immutableSet = immutableMap.keySet;
            if (immutableSet == null) {
                immutableSet = immutableMap.createKeySet();
                immutableMap.keySet = immutableSet;
            }
            UnmodifiableIterator it = immutableSet.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int intValue = num.intValue();
                if (Util.SDK_INT >= Util.getApiLevelThatAudioFormatIntroducedAudioEncoding(intValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), (android.media.AudioAttributes) audioAttributes.getAudioAttributesV21().flagsBuilder)) {
                    builder4.add(num);
                }
            }
            builder4.add(2);
            RegularImmutableList build2 = builder4.build();
            build2.getClass();
            builder3.addAll(build2);
            return new AudioCapabilities(getAudioProfiles(DurationKt.toArray(builder3.build()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Util.MANUFACTURER;
            if (!"Amazon".equals(str)) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            RegularImmutableList regularImmutableList = EXTERNAL_SURROUND_SOUND_ENCODINGS;
            regularImmutableList.getClass();
            builder3.addAll(regularImmutableList);
        }
        if (intent != null && !z && intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 1) {
            int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
            if (intArrayExtra != null) {
                List asList = DurationKt.asList(intArrayExtra);
                asList.getClass();
                builder3.addAll(asList);
            }
            return new AudioCapabilities(getAudioProfiles(DurationKt.toArray(builder3.build()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
        }
        return new AudioCapabilities(getAudioProfiles(DurationKt.toArray(builder3.build()), 10));
    }

    public final class AudioProfile {
        public static final AudioProfile DEFAULT_AUDIO_PROFILE;
        public final ImmutableSet channelMasks;
        public final int encoding;
        public final int maxChannelCount;

        static {
            AudioProfile audioProfile;
            if (Util.SDK_INT >= 33) {
                ImmutableSet.Builder builder = new ImmutableSet.Builder(4);
                for (int i = 1; i <= 10; i++) {
                    builder.add(Integer.valueOf(Util.getAudioTrackChannelConfig(i)));
                }
                audioProfile = new AudioProfile(2, builder.build());
            } else {
                audioProfile = new AudioProfile(2, 10);
            }
            DEFAULT_AUDIO_PROFILE = audioProfile;
        }

        public AudioProfile(int i, Set set) {
            this.encoding = i;
            ImmutableSet copyOf = ImmutableSet.copyOf((Collection) set);
            this.channelMasks = copyOf;
            UnmodifiableIterator it = copyOf.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                i2 = Math.max(i2, Integer.bitCount(((Integer) it.next()).intValue()));
            }
            this.maxChannelCount = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AudioProfile)) {
                return false;
            }
            AudioProfile audioProfile = (AudioProfile) obj;
            if (this.encoding == audioProfile.encoding && this.maxChannelCount == audioProfile.maxChannelCount) {
                int i = Util.SDK_INT;
                if (Objects.equals(this.channelMasks, audioProfile.channelMasks)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i = ((this.encoding * 31) + this.maxChannelCount) * 31;
            ImmutableSet immutableSet = this.channelMasks;
            return i + (immutableSet == null ? 0 : immutableSet.hashCode());
        }

        public final String toString() {
            return "AudioProfile[format=" + this.encoding + ", maxChannelCount=" + this.maxChannelCount + ", channelMasks=" + this.channelMasks + "]";
        }

        public AudioProfile(int i, int i2) {
            this.encoding = i;
            this.maxChannelCount = i2;
            this.channelMasks = null;
        }
    }
}
