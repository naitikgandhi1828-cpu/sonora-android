package com.sonora.player.library;

import com.sonora.player.tags.ArtworkChange;
import com.sonora.player.tags.BytesKt;
import com.sonora.player.tags.TagSet;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class LibraryEnvironment$Companion$$ExternalSyntheticLambda6 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        TagSet tags = (TagSet) obj;
        ArtworkChange artwork = (ArtworkChange) obj2;
        File file = (File) obj3;
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(artwork, "artwork");
        Intrinsics.checkNotNullParameter(file, "file");
        BytesKt.write$3(tags, artwork, file);
        return Unit.INSTANCE;
    }
}
