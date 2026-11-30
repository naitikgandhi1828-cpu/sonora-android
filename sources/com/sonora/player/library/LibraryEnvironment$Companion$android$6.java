package com.sonora.player.library;

import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes.dex */
public final /* synthetic */ class LibraryEnvironment$Companion$android$6 implements FunctionAdapter {
    public final boolean equals(Object obj) {
        if ((obj instanceof LibraryEnvironment$Companion$android$6) && (obj instanceof FunctionAdapter)) {
            return getFunctionDelegate().equals(((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return new FunctionReferenceImpl(4, 0, MetadataReader.class, MetadataReader.INSTANCE, "read", "read(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/sonora/player/library/MetadataReader$FileInfo;");
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
