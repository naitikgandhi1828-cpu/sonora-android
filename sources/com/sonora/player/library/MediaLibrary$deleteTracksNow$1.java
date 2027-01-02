package com.sonora.player.library;

import com.sonora.player.drive.GoogleDriveManager;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$LongRef;

/* loaded from: classes.dex */
public final class MediaLibrary$deleteTracksNow$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public String L$10;
    public GoogleDriveManager L$11;
    public File L$12;
    public Serializable L$2;
    public Serializable L$3;
    public Ref$LongRef L$4;
    public ArrayList L$5;
    public List L$6;
    public ArrayList L$7;
    public Iterator L$8;
    public Track L$9;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$deleteTracksNow$1(MediaLibrary mediaLibrary, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = mediaLibrary;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteTracksNow(null, false, null, this);
    }
}
