package com.sonora.player.library;

import com.sonora.player.App$$ExternalSyntheticLambda3;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlinx.serialization.KSerializer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DuplicateAnswer {
    public static final /* synthetic */ DuplicateAnswer[] $VALUES;
    public static final Object $cachedSerializer$delegate;
    public static final Companion Companion;
    public static final DuplicateAnswer merge;
    public static final DuplicateAnswer separate;

    public final class Companion {
        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
        public final KSerializer serializer() {
            return (KSerializer) DuplicateAnswer.$cachedSerializer$delegate.getValue();
        }
    }

    static {
        DuplicateAnswer duplicateAnswer = new DuplicateAnswer("merge", 0);
        merge = duplicateAnswer;
        DuplicateAnswer duplicateAnswer2 = new DuplicateAnswer("separate", 1);
        separate = duplicateAnswer2;
        $VALUES = new DuplicateAnswer[]{duplicateAnswer, duplicateAnswer2};
        Companion = new Companion();
        $cachedSerializer$delegate = ResultKt.lazy(LazyThreadSafetyMode.PUBLICATION, new App$$ExternalSyntheticLambda3(11));
    }

    public static DuplicateAnswer valueOf(String str) {
        return (DuplicateAnswer) Enum.valueOf(DuplicateAnswer.class, str);
    }

    public static DuplicateAnswer[] values() {
        return (DuplicateAnswer[]) $VALUES.clone();
    }
}
