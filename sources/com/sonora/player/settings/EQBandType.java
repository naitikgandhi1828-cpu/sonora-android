package com.sonora.player.settings;

import com.sonora.player.App$$ExternalSyntheticLambda3;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.enums.EnumEntriesList;
import kotlinx.serialization.KSerializer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class EQBandType {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ EQBandType[] $VALUES;
    public static final Object $cachedSerializer$delegate;
    public static final Companion Companion;
    public static final EQBandType highPass;
    public static final EQBandType highShelf;
    public static final EQBandType lowPass;
    public static final EQBandType lowShelf;
    public static final EQBandType parametric;
    public final String label;

    public final class Companion {
        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
        public final KSerializer serializer() {
            return (KSerializer) EQBandType.$cachedSerializer$delegate.getValue();
        }
    }

    static {
        EQBandType eQBandType = new EQBandType(0, "parametric", "Peak");
        parametric = eQBandType;
        EQBandType eQBandType2 = new EQBandType(1, "lowPass", "Low Pass");
        lowPass = eQBandType2;
        EQBandType eQBandType3 = new EQBandType(2, "highPass", "High Pass");
        highPass = eQBandType3;
        EQBandType eQBandType4 = new EQBandType(3, "lowShelf", "Low Shelf");
        lowShelf = eQBandType4;
        EQBandType eQBandType5 = new EQBandType(4, "highShelf", "High Shelf");
        highShelf = eQBandType5;
        EQBandType[] eQBandTypeArr = {eQBandType, eQBandType2, eQBandType3, eQBandType4, eQBandType5, new EQBandType(5, "resonantLowPass", "Res Low Pass"), new EQBandType(6, "resonantHighPass", "Res High Pass"), new EQBandType(7, "bandPass", "Band Pass"), new EQBandType(8, "bandStop", "Notch"), new EQBandType(9, "resonantLowShelf", "Res Low Shelf"), new EQBandType(10, "resonantHighShelf", "Res High Shelf")};
        $VALUES = eQBandTypeArr;
        $ENTRIES = new EnumEntriesList(eQBandTypeArr);
        Companion = new Companion();
        $cachedSerializer$delegate = ResultKt.lazy(LazyThreadSafetyMode.PUBLICATION, new App$$ExternalSyntheticLambda3(17));
    }

    public EQBandType(int i, String str, String str2) {
        this.label = str2;
    }

    public static EQBandType valueOf(String str) {
        return (EQBandType) Enum.valueOf(EQBandType.class, str);
    }

    public static EQBandType[] values() {
        return (EQBandType[]) $VALUES.clone();
    }

    public final boolean getUsesGain() {
        int ordinal = ordinal();
        return (ordinal == 1 || ordinal == 2 || ordinal == 5 || ordinal == 6 || ordinal == 7 || ordinal == 8) ? false : true;
    }
}
