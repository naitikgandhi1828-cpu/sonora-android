package com.sonora.player.drive;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FileTreeWalk;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class DriveLocalFolder$audit$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Map $index;
    public final /* synthetic */ File $root;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DriveLocalFolder$audit$2(Map map, File file, Continuation continuation) {
        super(2, continuation);
        this.$index = map;
        this.$root = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DriveLocalFolder$audit$2(this.$index, this.$root, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DriveLocalFolder$audit$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        Map index = this.$index;
        Intrinsics.checkNotNullParameter(index, "index");
        File file = this.$root;
        long j = 0;
        if (file.isDirectory()) {
            FileTreeWalk.FileTreeWalkIterator fileTreeWalkIterator = new FileTreeWalk.FileTreeWalkIterator(new FileTreeWalk(file, FileWalkDirection.TOP_DOWN, new CoroutineContextKt$$ExternalSyntheticLambda0(1), Integer.MAX_VALUE));
            while (fileTreeWalkIterator.hasNext()) {
                File file2 = (File) fileTreeWalkIterator.next();
                if (file2.isFile()) {
                    j += file2.length();
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : index.entrySet()) {
            if (!new File(file, ((DriveIndexEntry) entry.getValue()).relativePath).exists()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return new DriveAudit(j, CollectionsKt.toList(linkedHashMap.keySet()));
    }
}
