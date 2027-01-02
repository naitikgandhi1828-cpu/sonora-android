package coil.disk;

import android.media.AudioFormat;
import android.media.Spatializer;
import android.net.Uri;
import android.text.TextUtils;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.C;
import androidx.media3.common.Format;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.drm.ExoMediaDrm;
import androidx.media3.exoplayer.drm.MediaDrmCallbackException;
import coil.util.Lifecycles;
import coil.util.Utils;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.logging.Logger;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import okhttp3.internal.http2.Huffman;
import okio.JvmSystemFileSystem;
import okio.Okio;
import okio.Okio__JvmOkioKt;
import okio.OutputStreamSink;
import okio.Path;
import okio.RealBufferedSink;
import okio.RealBufferedSource;
import okio.Timeout;

/* loaded from: classes.dex */
public final class DiskLruCache implements Closeable, Flushable {
    public static final Regex LEGAL_KEY_PATTERN = new Regex("[a-z0-9_-]{1,120}");
    public final ContextScope cleanupScope;
    public boolean closed;
    public final Path directory;
    public final DiskLruCache$fileSystem$1 fileSystem;
    public boolean hasJournalErrors;
    public boolean initialized;
    public final Path journalFile;
    public final Path journalFileBackup;
    public final Path journalFileTmp;
    public RealBufferedSink journalWriter;
    public final LinkedHashMap lruEntries;
    public final long maxSize;
    public boolean mostRecentRebuildFailed;
    public boolean mostRecentTrimFailed;
    public int operationsSinceRewrite;
    public long size;

    public final class Entry {
        public final ArrayList cleanFiles;
        public Editor currentEditor;
        public final ArrayList dirtyFiles;
        public final String key;
        public final long[] lengths;
        public int lockingSnapshotCount;
        public boolean readable;
        public boolean zombie;

        public Entry(String str) {
            this.key = str;
            DiskLruCache.this.getClass();
            this.lengths = new long[2];
            DiskLruCache.this.getClass();
            this.cleanFiles = new ArrayList(2);
            DiskLruCache.this.getClass();
            this.dirtyFiles = new ArrayList(2);
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            DiskLruCache.this.getClass();
            for (int i = 0; i < 2; i++) {
                sb.append(i);
                this.cleanFiles.add(DiskLruCache.this.directory.resolve(sb.toString()));
                sb.append(".tmp");
                this.dirtyFiles.add(DiskLruCache.this.directory.resolve(sb.toString()));
                sb.setLength(length);
            }
        }

        public final Snapshot snapshot() {
            if (!this.readable || this.currentEditor != null || this.zombie) {
                return null;
            }
            ArrayList arrayList = this.cleanFiles;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                DiskLruCache diskLruCache = DiskLruCache.this;
                if (i >= size) {
                    this.lockingSnapshotCount++;
                    return diskLruCache.new Snapshot(this);
                }
                if (!diskLruCache.fileSystem.exists((Path) arrayList.get(i))) {
                    try {
                        diskLruCache.removeEntry(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
                i++;
            }
        }
    }

    public final class Snapshot implements Closeable {
        public boolean closed;
        public final Entry entry;

        public Snapshot(Entry entry) {
            this.entry = entry;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                Entry entry = this.entry;
                int i = entry.lockingSnapshotCount - 1;
                entry.lockingSnapshotCount = i;
                if (i == 0 && entry.zombie) {
                    Regex regex = DiskLruCache.LEGAL_KEY_PATTERN;
                    diskLruCache.removeEntry(entry);
                }
            }
        }
    }

    public DiskLruCache(long j, DefaultIoScheduler defaultIoScheduler, JvmSystemFileSystem jvmSystemFileSystem, Path path) {
        this.directory = path;
        this.maxSize = j;
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.journalFile = path.resolve("journal");
        this.journalFileTmp = path.resolve("journal.tmp");
        this.journalFileBackup = path.resolve("journal.bkp");
        this.lruEntries = new LinkedHashMap(0, 0.75f, true);
        this.cleanupScope = JobKt.CoroutineScope(Lifecycles.plus(JobKt.SupervisorJob$default(), defaultIoScheduler.limitedParallelism(null, 1)));
        this.fileSystem = new DiskLruCache$fileSystem$1(jvmSystemFileSystem);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0118, code lost:
    
        if ((r9.operationsSinceRewrite >= 2000) != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0111 A[Catch: all -> 0x0036, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0011, B:11:0x0018, B:13:0x0020, B:16:0x0030, B:26:0x003f, B:28:0x0057, B:29:0x0074, B:31:0x0082, B:33:0x0089, B:36:0x005d, B:38:0x006d, B:40:0x00a9, B:42:0x00b0, B:45:0x00b5, B:47:0x00c6, B:50:0x00cb, B:51:0x0106, B:53:0x0111, B:59:0x011a, B:60:0x00e3, B:62:0x00f8, B:64:0x0103, B:67:0x0099, B:69:0x011f, B:70:0x0126), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void access$completeEdit(DiskLruCache diskLruCache, Editor editor, boolean z) {
        synchronized (diskLruCache) {
            Entry entry = (Entry) editor.entry;
            if (!Intrinsics.areEqual(entry.currentEditor, editor)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z || entry.zombie) {
                for (int i = 0; i < 2; i++) {
                    diskLruCache.fileSystem.delete$1((Path) entry.dirtyFiles.get(i));
                }
            } else {
                for (int i2 = 0; i2 < 2; i2++) {
                    if (((boolean[]) editor.written)[i2] && !diskLruCache.fileSystem.exists((Path) entry.dirtyFiles.get(i2))) {
                        editor.complete(false);
                        return;
                    }
                }
                for (int i3 = 0; i3 < 2; i3++) {
                    Path path = (Path) entry.dirtyFiles.get(i3);
                    Path path2 = (Path) entry.cleanFiles.get(i3);
                    if (diskLruCache.fileSystem.exists(path)) {
                        diskLruCache.fileSystem.atomicMove(path, path2);
                    } else {
                        DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1 = diskLruCache.fileSystem;
                        Path path3 = (Path) entry.cleanFiles.get(i3);
                        if (!diskLruCache$fileSystem$1.exists(path3)) {
                            Utils.closeQuietly(diskLruCache$fileSystem$1.sink(path3));
                        }
                    }
                    long j = entry.lengths[i3];
                    Long l = diskLruCache.fileSystem.metadata(path2).size;
                    long longValue = l != null ? l.longValue() : 0L;
                    entry.lengths[i3] = longValue;
                    diskLruCache.size = (diskLruCache.size - j) + longValue;
                }
            }
            entry.currentEditor = null;
            if (entry.zombie) {
                diskLruCache.removeEntry(entry);
                return;
            }
            diskLruCache.operationsSinceRewrite++;
            RealBufferedSink realBufferedSink = diskLruCache.journalWriter;
            Intrinsics.checkNotNull(realBufferedSink);
            if (!z && !entry.readable) {
                diskLruCache.lruEntries.remove(entry.key);
                realBufferedSink.writeUtf8("REMOVE");
                realBufferedSink.writeByte(32);
                realBufferedSink.writeUtf8(entry.key);
                realBufferedSink.writeByte(10);
                realBufferedSink.flush();
                if (diskLruCache.size <= diskLruCache.maxSize) {
                }
                diskLruCache.launchCleanup();
            }
            entry.readable = true;
            realBufferedSink.writeUtf8("CLEAN");
            realBufferedSink.writeByte(32);
            realBufferedSink.writeUtf8(entry.key);
            for (long j2 : entry.lengths) {
                realBufferedSink.writeByte(32);
                realBufferedSink.writeDecimalLong(j2);
            }
            realBufferedSink.writeByte(10);
            realBufferedSink.flush();
            if (diskLruCache.size <= diskLruCache.maxSize) {
            }
            diskLruCache.launchCleanup();
        }
    }

    public static void validateKey(String str) {
        if (LEGAL_KEY_PATTERN.matches(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.initialized && !this.closed) {
                for (Entry entry : (Entry[]) this.lruEntries.values().toArray(new Entry[0])) {
                    Editor editor = entry.currentEditor;
                    if (editor != null) {
                        Entry entry2 = (Entry) editor.entry;
                        if (Intrinsics.areEqual(entry2.currentEditor, editor)) {
                            entry2.zombie = true;
                        }
                    }
                }
                trimToSize();
                JobKt.cancel(this.cleanupScope, null);
                RealBufferedSink realBufferedSink = this.journalWriter;
                Intrinsics.checkNotNull(realBufferedSink);
                realBufferedSink.close();
                this.journalWriter = null;
                this.closed = true;
                return;
            }
            this.closed = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized Editor edit(String str) {
        try {
            if (this.closed) {
                throw new IllegalStateException("cache is closed");
            }
            validateKey(str);
            initialize();
            Entry entry = (Entry) this.lruEntries.get(str);
            if ((entry != null ? entry.currentEditor : null) != null) {
                return null;
            }
            if (entry != null && entry.lockingSnapshotCount != 0) {
                return null;
            }
            if (!this.mostRecentTrimFailed && !this.mostRecentRebuildFailed) {
                RealBufferedSink realBufferedSink = this.journalWriter;
                Intrinsics.checkNotNull(realBufferedSink);
                realBufferedSink.writeUtf8("DIRTY");
                realBufferedSink.writeByte(32);
                realBufferedSink.writeUtf8(str);
                realBufferedSink.writeByte(10);
                realBufferedSink.flush();
                if (this.hasJournalErrors) {
                    return null;
                }
                if (entry == null) {
                    entry = new Entry(str);
                    this.lruEntries.put(str, entry);
                }
                Editor editor = new Editor(this, entry);
                entry.currentEditor = editor;
                return editor;
            }
            launchCleanup();
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.initialized) {
            if (this.closed) {
                throw new IllegalStateException("cache is closed");
            }
            trimToSize();
            RealBufferedSink realBufferedSink = this.journalWriter;
            Intrinsics.checkNotNull(realBufferedSink);
            realBufferedSink.flush();
        }
    }

    public final synchronized Snapshot get(String str) {
        Snapshot snapshot;
        if (this.closed) {
            throw new IllegalStateException("cache is closed");
        }
        validateKey(str);
        initialize();
        Entry entry = (Entry) this.lruEntries.get(str);
        if (entry != null && (snapshot = entry.snapshot()) != null) {
            boolean z = true;
            this.operationsSinceRewrite++;
            RealBufferedSink realBufferedSink = this.journalWriter;
            Intrinsics.checkNotNull(realBufferedSink);
            realBufferedSink.writeUtf8("READ");
            realBufferedSink.writeByte(32);
            realBufferedSink.writeUtf8(str);
            realBufferedSink.writeByte(10);
            if (this.operationsSinceRewrite < 2000) {
                z = false;
            }
            if (z) {
                launchCleanup();
            }
            return snapshot;
        }
        return null;
    }

    public final synchronized void initialize() {
        try {
            if (this.initialized) {
                return;
            }
            this.fileSystem.delete$1(this.journalFileTmp);
            if (this.fileSystem.exists(this.journalFileBackup)) {
                if (this.fileSystem.exists(this.journalFile)) {
                    this.fileSystem.delete$1(this.journalFileBackup);
                } else {
                    this.fileSystem.atomicMove(this.journalFileBackup, this.journalFile);
                }
            }
            if (this.fileSystem.exists(this.journalFile)) {
                try {
                    readJournal();
                    processJournal();
                    this.initialized = true;
                    return;
                } catch (IOException unused) {
                    try {
                        close();
                        Okio.deleteContents(this.fileSystem, this.directory);
                        this.closed = false;
                    } catch (Throwable th) {
                        this.closed = false;
                        throw th;
                    }
                }
            }
            writeJournal();
            this.initialized = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void launchCleanup() {
        JobKt.launch$default(this.cleanupScope, null, null, new DiskLruCache$launchCleanup$1(this, null), 3);
    }

    public final RealBufferedSink newJournalWriter() {
        int i = 0;
        DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1 = this.fileSystem;
        diskLruCache$fileSystem$1.getClass();
        Path file = this.journalFile;
        Intrinsics.checkNotNullParameter(file, "file");
        diskLruCache$fileSystem$1.getClass();
        Intrinsics.checkNotNullParameter(file, "file");
        diskLruCache$fileSystem$1.delegate.getClass();
        File file2 = file.toFile();
        Logger logger = Okio__JvmOkioKt.logger;
        return Okio.buffer(new FaultHidingSink(new OutputStreamSink(new FileOutputStream(file2, true), i, new Timeout()), new DiskLruCache$$ExternalSyntheticLambda0(i, this)));
    }

    public final void processJournal() {
        Iterator it = this.lruEntries.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            Entry entry = (Entry) it.next();
            int i = 0;
            if (entry.currentEditor == null) {
                while (i < 2) {
                    j += entry.lengths[i];
                    i++;
                }
            } else {
                entry.currentEditor = null;
                while (i < 2) {
                    Path path = (Path) entry.cleanFiles.get(i);
                    DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1 = this.fileSystem;
                    diskLruCache$fileSystem$1.delete$1(path);
                    diskLruCache$fileSystem$1.delete$1((Path) entry.dirtyFiles.get(i));
                    i++;
                }
                it.remove();
            }
        }
        this.size = j;
    }

    public final void readJournal() {
        RealBufferedSource buffer = Okio.buffer(this.fileSystem.source(this.journalFile));
        try {
            String readUtf8LineStrict = buffer.readUtf8LineStrict(Long.MAX_VALUE);
            String readUtf8LineStrict2 = buffer.readUtf8LineStrict(Long.MAX_VALUE);
            String readUtf8LineStrict3 = buffer.readUtf8LineStrict(Long.MAX_VALUE);
            String readUtf8LineStrict4 = buffer.readUtf8LineStrict(Long.MAX_VALUE);
            String readUtf8LineStrict5 = buffer.readUtf8LineStrict(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(readUtf8LineStrict) || !"1".equals(readUtf8LineStrict2) || !Intrinsics.areEqual(String.valueOf(1), readUtf8LineStrict3) || !Intrinsics.areEqual(String.valueOf(2), readUtf8LineStrict4) || readUtf8LineStrict5.length() > 0) {
                throw new IOException("unexpected journal header: [" + readUtf8LineStrict + ", " + readUtf8LineStrict2 + ", " + readUtf8LineStrict3 + ", " + readUtf8LineStrict4 + ", " + readUtf8LineStrict5 + ']');
            }
            int i = 0;
            while (true) {
                try {
                    readJournalLine(buffer.readUtf8LineStrict(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.operationsSinceRewrite = i - this.lruEntries.size();
                    if (buffer.exhausted()) {
                        this.journalWriter = newJournalWriter();
                    } else {
                        writeJournal();
                    }
                    try {
                        buffer.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    if (th != null) {
                        throw th;
                    }
                    return;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                buffer.close();
            } catch (Throwable th3) {
                ResultKt.addSuppressed(th, th3);
            }
        }
    }

    public final void readJournalLine(String str) {
        String substring;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) str, ' ', 0, false, 6);
        if (indexOf$default == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = indexOf$default + 1;
        int indexOf$default2 = StringsKt.indexOf$default((CharSequence) str, ' ', i, false, 4);
        LinkedHashMap linkedHashMap = this.lruEntries;
        if (indexOf$default2 == -1) {
            substring = str.substring(i);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            if (indexOf$default == 6 && StringsKt__StringsJVMKt.startsWith(str, "REMOVE", false)) {
                linkedHashMap.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i, indexOf$default2);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        }
        Object obj = linkedHashMap.get(substring);
        if (obj == null) {
            obj = new Entry(substring);
            linkedHashMap.put(substring, obj);
        }
        Entry entry = (Entry) obj;
        if (indexOf$default2 == -1 || indexOf$default != 5 || !StringsKt__StringsJVMKt.startsWith(str, "CLEAN", false)) {
            if (indexOf$default2 == -1 && indexOf$default == 5 && StringsKt__StringsJVMKt.startsWith(str, "DIRTY", false)) {
                entry.currentEditor = new Editor(this, entry);
                return;
            } else {
                if (indexOf$default2 != -1 || indexOf$default != 4 || !StringsKt__StringsJVMKt.startsWith(str, "READ", false)) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String substring2 = str.substring(indexOf$default2 + 1);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        List split$default = StringsKt.split$default(substring2, new char[]{' '});
        entry.readable = true;
        entry.currentEditor = null;
        int size = split$default.size();
        DiskLruCache.this.getClass();
        if (size != 2) {
            throw new IOException("unexpected journal line: " + split$default);
        }
        try {
            int size2 = split$default.size();
            for (int i2 = 0; i2 < size2; i2++) {
                entry.lengths[i2] = Long.parseLong((String) split$default.get(i2));
            }
        } catch (NumberFormatException unused) {
            throw new IOException("unexpected journal line: " + split$default);
        }
    }

    public final void removeEntry(Entry entry) {
        RealBufferedSink realBufferedSink;
        int i = entry.lockingSnapshotCount;
        String str = entry.key;
        if (i > 0 && (realBufferedSink = this.journalWriter) != null) {
            realBufferedSink.writeUtf8("DIRTY");
            realBufferedSink.writeByte(32);
            realBufferedSink.writeUtf8(str);
            realBufferedSink.writeByte(10);
            realBufferedSink.flush();
        }
        if (entry.lockingSnapshotCount > 0 || entry.currentEditor != null) {
            entry.zombie = true;
            return;
        }
        for (int i2 = 0; i2 < 2; i2++) {
            this.fileSystem.delete$1((Path) entry.cleanFiles.get(i2));
            long j = this.size;
            long[] jArr = entry.lengths;
            this.size = j - jArr[i2];
            jArr[i2] = 0;
        }
        this.operationsSinceRewrite++;
        RealBufferedSink realBufferedSink2 = this.journalWriter;
        if (realBufferedSink2 != null) {
            realBufferedSink2.writeUtf8("REMOVE");
            realBufferedSink2.writeByte(32);
            realBufferedSink2.writeUtf8(str);
            realBufferedSink2.writeByte(10);
        }
        this.lruEntries.remove(str);
        if (this.operationsSinceRewrite >= 2000) {
            launchCleanup();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        removeEntry(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void trimToSize() {
        while (this.size > this.maxSize) {
            for (Entry entry : this.lruEntries.values()) {
                if (!entry.zombie) {
                    break;
                }
            }
            return;
        }
        this.mostRecentTrimFailed = false;
    }

    public final synchronized void writeJournal() {
        Throwable th;
        try {
            RealBufferedSink realBufferedSink = this.journalWriter;
            if (realBufferedSink != null) {
                realBufferedSink.close();
            }
            RealBufferedSink buffer = Okio.buffer(this.fileSystem.sink(this.journalFileTmp));
            try {
                buffer.writeUtf8("libcore.io.DiskLruCache");
                buffer.writeByte(10);
                buffer.writeUtf8("1");
                buffer.writeByte(10);
                buffer.writeDecimalLong(1);
                buffer.writeByte(10);
                buffer.writeDecimalLong(2);
                buffer.writeByte(10);
                buffer.writeByte(10);
                for (Entry entry : this.lruEntries.values()) {
                    if (entry.currentEditor != null) {
                        buffer.writeUtf8("DIRTY");
                        buffer.writeByte(32);
                        buffer.writeUtf8(entry.key);
                        buffer.writeByte(10);
                    } else {
                        buffer.writeUtf8("CLEAN");
                        buffer.writeByte(32);
                        buffer.writeUtf8(entry.key);
                        for (long j : entry.lengths) {
                            buffer.writeByte(32);
                            buffer.writeDecimalLong(j);
                        }
                        buffer.writeByte(10);
                    }
                }
                try {
                    buffer.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    buffer.close();
                } catch (Throwable th4) {
                    ResultKt.addSuppressed(th3, th4);
                }
                th = th3;
            }
            if (th != null) {
                throw th;
            }
            if (this.fileSystem.exists(this.journalFile)) {
                this.fileSystem.atomicMove(this.journalFile, this.journalFileBackup);
                this.fileSystem.atomicMove(this.journalFileTmp, this.journalFile);
                this.fileSystem.delete$1(this.journalFileBackup);
            } else {
                this.fileSystem.atomicMove(this.journalFileTmp, this.journalFile);
            }
            this.journalWriter = newJournalWriter();
            this.operationsSinceRewrite = 0;
            this.hasJournalErrors = false;
            this.mostRecentRebuildFailed = false;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public final class Editor {
        public boolean closed;
        public final Object entry;
        public Object this$0;
        public Object written;

        public Editor() {
            this.entry = new Object();
            this.written = new ArrayList();
            this.this$0 = new ArrayList();
            this.closed = true;
        }

        public boolean canBeSpatialized(AudioAttributes audioAttributes, Format format) {
            boolean canBeSpatialized;
            boolean equals = Objects.equals(format.sampleMimeType, "audio/eac3-joc");
            int i = format.channelCount;
            if (!equals) {
                String str = format.sampleMimeType;
                if (Objects.equals(str, "audio/iamf")) {
                    if (i == -1) {
                        i = 6;
                    }
                } else if (Objects.equals(str, "audio/ac4") && (i == 18 || i == 21)) {
                    i = 24;
                }
            } else if (i == 16) {
                i = 12;
            }
            int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(i);
            if (audioTrackChannelConfig == 0) {
                return false;
            }
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(audioTrackChannelConfig);
            int i2 = format.sampleRate;
            if (i2 != -1) {
                channelMask.setSampleRate(i2);
            }
            canBeSpatialized = ((Spatializer) this.entry).canBeSpatialized((android.media.AudioAttributes) audioAttributes.getAudioAttributesV21().flagsBuilder, channelMask.build());
            return canBeSpatialized;
        }

        public void complete(boolean z) {
            DiskLruCache diskLruCache = (DiskLruCache) this.this$0;
            synchronized (diskLruCache) {
                try {
                    if (this.closed) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (Intrinsics.areEqual(((Entry) this.entry).currentEditor, this)) {
                        DiskLruCache.access$completeEdit(diskLruCache, this, z);
                    }
                    this.closed = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public byte[] executeKeyRequest(UUID uuid, ExoMediaDrm.KeyRequest keyRequest) {
            String str = keyRequest.licenseServerUrl;
            if (this.closed || TextUtils.isEmpty(str)) {
                str = (String) this.written;
            }
            if (TextUtils.isEmpty(str)) {
                Map emptyMap = Collections.emptyMap();
                Uri uri = Uri.EMPTY;
                Log.checkStateNotNull(uri, "The uri must be set.");
                new DataSpec(uri, 1, null, emptyMap, 0L, -1L, null, 0);
                throw new MediaDrmCallbackException(new IllegalStateException("No license URL"));
            }
            HashMap hashMap = new HashMap();
            UUID uuid2 = C.PLAYREADY_UUID;
            hashMap.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : C.CLEARKEY_UUID.equals(uuid) ? "application/json" : "application/octet-stream");
            if (uuid2.equals(uuid)) {
                hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
            }
            synchronized (((HashMap) this.this$0)) {
                hashMap.putAll((HashMap) this.this$0);
            }
            return TextUnitKt.executePost(((Huffman.Node) this.entry).createDataSource(), str, keyRequest.data, hashMap);
        }

        public byte[] executeProvisionRequest(ExoMediaDrm.ProvisionRequest provisionRequest) {
            return TextUnitKt.executePost(((Huffman.Node) this.entry).createDataSource(), provisionRequest.defaultUrl + "&signedRequest=" + Util.fromUtf8Bytes(provisionRequest.data), null, Collections.emptyMap());
        }

        public Path file(int i) {
            Path path;
            DiskLruCache diskLruCache = (DiskLruCache) this.this$0;
            synchronized (diskLruCache) {
                if (this.closed) {
                    throw new IllegalStateException("editor is closed");
                }
                ((boolean[]) this.written)[i] = true;
                Object obj = ((Entry) this.entry).dirtyFiles.get(i);
                DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1 = diskLruCache.fileSystem;
                Path path2 = (Path) obj;
                if (!diskLruCache$fileSystem$1.exists(path2)) {
                    Utils.closeQuietly(diskLruCache$fileSystem$1.sink(path2));
                }
                path = (Path) obj;
            }
            return path;
        }

        public Editor(String str, boolean z, Huffman.Node node) {
            Log.checkArgument((z && TextUtils.isEmpty(str)) ? false : true);
            this.entry = node;
            this.written = str;
            this.closed = z;
            this.this$0 = new HashMap();
        }

        public Editor(DiskLruCache diskLruCache, Entry entry) {
            this.this$0 = diskLruCache;
            this.entry = entry;
            diskLruCache.getClass();
            this.written = new boolean[2];
        }

        public Editor(Spatializer spatializer) {
            int immersiveAudioLevel;
            this.entry = spatializer;
            immersiveAudioLevel = spatializer.getImmersiveAudioLevel();
            this.closed = immersiveAudioLevel != 0;
        }
    }
}
