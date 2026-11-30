package com.sonora.player.drive;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class GoogleDriveManager$bringMissingNow$onDisk$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ArrayList $candidates;
    public final /* synthetic */ File $root;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveManager$bringMissingNow$onDisk$1(ArrayList arrayList, File file, Continuation continuation) {
        super(2, continuation);
        this.$candidates = arrayList;
        this.$root = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GoogleDriveManager$bringMissingNow$onDisk$1(this.$candidates, this.$root, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GoogleDriveManager$bringMissingNow$onDisk$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        Iterator it = this.$candidates.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (new File(this.$root, (String) next).isFile()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
