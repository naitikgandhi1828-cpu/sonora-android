package com.sonora.player.auto;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.sonora.player.App;
import com.sonora.player.library.ArtworkStore;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class ArtworkProvider extends ContentProvider {
    public static final HashMap known = new HashMap();
    public static int knownRevision = -1;

    /* JADX WARN: Code restructure failed: missing block: B:35:0x004a, code lost:
    
        if (r0 != false) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File fileFor(Uri uri) {
        String lastPathSegment;
        Result.Failure failure;
        if (!App.isReady() || (lastPathSegment = uri.getLastPathSegment()) == null || lastPathSegment.length() == 0 || lastPathSegment.equals(".") || lastPathSegment.equals("..") || StringsKt.contains$default(lastPathSegment, '/') || StringsKt.contains$default(lastPathSegment, '\\')) {
            return null;
        }
        try {
            ArtworkStore artwork = App.getArtwork();
            if (lastPathSegment.length() != 0) {
                File fullFile = artwork.fullFile(lastPathSegment);
                boolean isFile = fullFile.isFile();
                failure = fullFile;
            }
            failure = null;
        } catch (Throwable th) {
            failure = ResultKt.createFailure(th);
        }
        boolean z = failure instanceof Result.Failure;
        Object obj = failure;
        if (z) {
            obj = null;
        }
        File file = (File) obj;
        if (file == null || !file.isFile()) {
            return null;
        }
        return file;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return "image/jpeg";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String mode) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (!mode.equals("r")) {
            throw new FileNotFoundException("Covers are read-only");
        }
        File fileFor = fileFor(uri);
        if (fileFor != null) {
            return ParcelFileDescriptor.open(fileFor, 268435456);
        }
        throw new FileNotFoundException(uri.toString());
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        File fileFor = fileFor(uri);
        if (fileFor == null) {
            return null;
        }
        if (strArr == null) {
            strArr = new String[]{"_display_name", "_size"};
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr, 1);
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str3 : strArr) {
            arrayList.add(Intrinsics.areEqual(str3, "_display_name") ? fileFor.getName() : Intrinsics.areEqual(str3, "_size") ? Long.valueOf(fileFor.length()) : null);
        }
        matrixCursor.addRow(arrayList);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }
}
