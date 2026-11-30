package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import okio.Path;

/* loaded from: classes.dex */
public abstract class Encoding {
    public static final Path.Companion EMPTY_DIAGNOSTICS = new Path.Companion(13);
    public static final byte[] MAGIC_PROF = {112, 114, 111, 0};
    public static final byte[] MAGIC_PROFM = {112, 114, 109, 0};
    public static final byte[] V015_S = {48, 49, 53, 0};
    public static final byte[] V010_P = {48, 49, 48, 0};
    public static final byte[] V009_O_MR1 = {48, 48, 57, 0};
    public static final byte[] V005_O = {48, 48, 53, 0};
    public static final byte[] V001_N = {48, 48, 49, 0};
    public static final byte[] METADATA_V001_N = {48, 48, 49, 0};
    public static final byte[] METADATA_V002 = {48, 48, 50, 0};

    public static byte[] compress(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static byte[] createCompressibleBody(DexProfileData[] dexProfileDataArr, byte[] bArr) {
        int i = 0;
        for (DexProfileData dexProfileData : dexProfileDataArr) {
            i += ((((dexProfileData.numMethodIds * 2) + 7) & (-8)) / 8) + (dexProfileData.classSetSize * 2) + generateDexKey(dexProfileData.apkName, dexProfileData.dexName, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + dexProfileData.hotMethodRegionSize;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        if (Arrays.equals(bArr, V009_O_MR1)) {
            for (DexProfileData dexProfileData2 : dexProfileDataArr) {
                writeLineHeader(byteArrayOutputStream, dexProfileData2, generateDexKey(dexProfileData2.apkName, dexProfileData2.dexName, bArr));
                writeMethodsWithInlineCaches(byteArrayOutputStream, dexProfileData2);
                int[] iArr = dexProfileData2.classes;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = iArr[i2];
                    writeUInt16(byteArrayOutputStream, i4 - i3);
                    i2++;
                    i3 = i4;
                }
                writeMethodBitmap(byteArrayOutputStream, dexProfileData2);
            }
        } else {
            for (DexProfileData dexProfileData3 : dexProfileDataArr) {
                writeLineHeader(byteArrayOutputStream, dexProfileData3, generateDexKey(dexProfileData3.apkName, dexProfileData3.dexName, bArr));
            }
            for (DexProfileData dexProfileData4 : dexProfileDataArr) {
                writeMethodsWithInlineCaches(byteArrayOutputStream, dexProfileData4);
                int[] iArr2 = dexProfileData4.classes;
                int length2 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2) {
                    int i7 = iArr2[i5];
                    writeUInt16(byteArrayOutputStream, i7 - i6);
                    i5++;
                    i6 = i7;
                }
                writeMethodBitmap(byteArrayOutputStream, dexProfileData4);
            }
        }
        if (byteArrayOutputStream.size() == i) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i);
    }

    public static boolean deleteFilesRecursively(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : listFiles) {
            z = deleteFilesRecursively(file2) && z;
        }
        return z;
    }

    public static String generateDexKey(String str, String str2, byte[] bArr) {
        byte[] bArr2 = V001_N;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = V005_O;
        String str3 = (equals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            return "!".equals(str3) ? str2.replace(":", "!") : ":".equals(str3) ? str2.replace("!", ":") : str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return "!".equals(str3) ? str2.replace(":", "!") : ":".equals(str3) ? str2.replace("!", ":") : str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return Scale$$ExternalSyntheticOutline0.m(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
    }

    public static void noteProfileWrittenFor(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public static byte[] read(InputStream inputStream, int i) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i - i2);
            if (read < 0) {
                throw new IllegalStateException(Scale$$ExternalSyntheticOutline0.m("Not enough bytes to read: ", i));
            }
            i2 += read;
        }
        return bArr;
    }

    public static int[] readClasses(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) readUInt(byteArrayInputStream, 2);
            iArr[i3] = i2;
        }
        return iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r0.finished() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] readCompressed(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int i4 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int read = fileInputStream.read(bArr2);
                if (read < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, read);
                try {
                    i4 += inflater.inflate(bArr, i4, i2 - i4);
                    i3 += read;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } finally {
            inflater.end();
        }
    }

    public static DexProfileData[] readMeta(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, DexProfileData[] dexProfileDataArr) {
        byte[] bArr3 = METADATA_V001_N;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, METADATA_V002)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int readUInt = (int) readUInt(fileInputStream, 2);
            byte[] readCompressed = readCompressed(fileInputStream, (int) readUInt(fileInputStream, 4), (int) readUInt(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(readCompressed);
            try {
                DexProfileData[] readMetadataV002Body = readMetadataV002Body(byteArrayInputStream, bArr2, readUInt, dexProfileDataArr);
                byteArrayInputStream.close();
                return readMetadataV002Body;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(V015_S, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int readUInt2 = (int) readUInt(fileInputStream, 1);
        byte[] readCompressed2 = readCompressed(fileInputStream, (int) readUInt(fileInputStream, 4), (int) readUInt(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(readCompressed2);
        try {
            DexProfileData[] readMetadataForNBody = readMetadataForNBody(byteArrayInputStream2, readUInt2, dexProfileDataArr);
            byteArrayInputStream2.close();
            return readMetadataForNBody;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static DexProfileData[] readMetadataForNBody(ByteArrayInputStream byteArrayInputStream, int i, DexProfileData[] dexProfileDataArr) {
        if (byteArrayInputStream.available() == 0) {
            return new DexProfileData[0];
        }
        if (i != dexProfileDataArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int readUInt = (int) readUInt(byteArrayInputStream, 2);
            iArr[i2] = (int) readUInt(byteArrayInputStream, 2);
            strArr[i2] = new String(read(byteArrayInputStream, readUInt), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            DexProfileData dexProfileData = dexProfileDataArr[i3];
            if (!dexProfileData.dexName.equals(strArr[i3])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            dexProfileData.classSetSize = i4;
            dexProfileData.classes = readClasses(byteArrayInputStream, i4);
        }
        return dexProfileDataArr;
    }

    public static DexProfileData[] readMetadataV002Body(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, DexProfileData[] dexProfileDataArr) {
        if (byteArrayInputStream.available() == 0) {
            return new DexProfileData[0];
        }
        if (i != dexProfileDataArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            readUInt(byteArrayInputStream, 2);
            String str = new String(read(byteArrayInputStream, (int) readUInt(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long readUInt = readUInt(byteArrayInputStream, 4);
            int readUInt2 = (int) readUInt(byteArrayInputStream, 2);
            DexProfileData dexProfileData = null;
            if (dexProfileDataArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                int i3 = 0;
                while (true) {
                    if (i3 >= dexProfileDataArr.length) {
                        break;
                    }
                    if (dexProfileDataArr[i3].dexName.equals(substring)) {
                        dexProfileData = dexProfileDataArr[i3];
                        break;
                    }
                    i3++;
                }
            }
            if (dexProfileData == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            dexProfileData.mTypeIdCount = readUInt;
            int[] readClasses = readClasses(byteArrayInputStream, readUInt2);
            if (Arrays.equals(bArr, V001_N)) {
                dexProfileData.classSetSize = readUInt2;
                dexProfileData.classes = readClasses;
            }
        }
        return dexProfileDataArr;
    }

    public static DexProfileData[] readProfile(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, V010_P)) {
            throw new IllegalStateException("Unsupported version");
        }
        int readUInt = (int) readUInt(fileInputStream, 1);
        byte[] readCompressed = readCompressed(fileInputStream, (int) readUInt(fileInputStream, 4), (int) readUInt(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(readCompressed);
        try {
            DexProfileData[] readUncompressedBody = readUncompressedBody(byteArrayInputStream, str, readUInt);
            byteArrayInputStream.close();
            return readUncompressedBody;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static long readUInt(InputStream inputStream, int i) {
        byte[] read = read(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += (read[i2] & 255) << (i2 * 8);
        }
        return j;
    }

    public static DexProfileData[] readUncompressedBody(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new DexProfileData[0];
        }
        DexProfileData[] dexProfileDataArr = new DexProfileData[i];
        for (int i2 = 0; i2 < i; i2++) {
            int readUInt = (int) readUInt(byteArrayInputStream, 2);
            int readUInt2 = (int) readUInt(byteArrayInputStream, 2);
            dexProfileDataArr[i2] = new DexProfileData(str, new String(read(byteArrayInputStream, readUInt), StandardCharsets.UTF_8), readUInt(byteArrayInputStream, 4), readUInt2, (int) readUInt(byteArrayInputStream, 4), (int) readUInt(byteArrayInputStream, 4), new int[readUInt2], new TreeMap());
        }
        for (int i3 = 0; i3 < i; i3++) {
            DexProfileData dexProfileData = dexProfileDataArr[i3];
            int available = byteArrayInputStream.available() - dexProfileData.hotMethodRegionSize;
            int i4 = 0;
            while (true) {
                int available2 = byteArrayInputStream.available();
                treeMap = dexProfileData.methods;
                if (available2 <= available) {
                    break;
                }
                i4 += (int) readUInt(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i4), 1);
                for (int readUInt3 = (int) readUInt(byteArrayInputStream, 2); readUInt3 > 0; readUInt3--) {
                    readUInt(byteArrayInputStream, 2);
                    int readUInt4 = (int) readUInt(byteArrayInputStream, 1);
                    if (readUInt4 != 6 && readUInt4 != 7) {
                        while (readUInt4 > 0) {
                            readUInt(byteArrayInputStream, 1);
                            for (int readUInt5 = (int) readUInt(byteArrayInputStream, 1); readUInt5 > 0; readUInt5--) {
                                readUInt(byteArrayInputStream, 2);
                            }
                            readUInt4--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != available) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            dexProfileData.classes = readClasses(byteArrayInputStream, dexProfileData.classSetSize);
            int i5 = dexProfileData.numMethodIds;
            BitSet valueOf = BitSet.valueOf(read(byteArrayInputStream, (((i5 * 2) + 7) & (-8)) / 8));
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = valueOf.get(i6) ? 2 : 0;
                if (valueOf.get(i6 + i5)) {
                    i7 |= 4;
                }
                if (i7 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i6));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i6), Integer.valueOf(i7 | num.intValue()));
                }
            }
        }
        return dexProfileDataArr;
    }

    /* JADX WARN: Finally extract failed */
    public static boolean transcodeAndWriteBody(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, DexProfileData[] dexProfileDataArr) {
        long j;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = V015_S;
        int i = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = V010_P;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] createCompressibleBody = createCompressibleBody(dexProfileDataArr, bArr3);
                writeUInt(byteArrayOutputStream, dexProfileDataArr.length, 1);
                writeUInt(byteArrayOutputStream, createCompressibleBody.length, 4);
                byte[] compress = compress(createCompressibleBody);
                writeUInt(byteArrayOutputStream, compress.length, 4);
                byteArrayOutputStream.write(compress);
                return true;
            }
            byte[] bArr4 = V005_O;
            if (Arrays.equals(bArr, bArr4)) {
                writeUInt(byteArrayOutputStream, dexProfileDataArr.length, 1);
                for (DexProfileData dexProfileData : dexProfileDataArr) {
                    int size = dexProfileData.methods.size() * 4;
                    String generateDexKey = generateDexKey(dexProfileData.apkName, dexProfileData.dexName, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    writeUInt16(byteArrayOutputStream, generateDexKey.getBytes(charset).length);
                    writeUInt16(byteArrayOutputStream, dexProfileData.classes.length);
                    writeUInt(byteArrayOutputStream, size, 4);
                    writeUInt(byteArrayOutputStream, dexProfileData.dexChecksum, 4);
                    byteArrayOutputStream.write(generateDexKey.getBytes(charset));
                    Iterator it = dexProfileData.methods.keySet().iterator();
                    while (it.hasNext()) {
                        writeUInt16(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        writeUInt16(byteArrayOutputStream, 0);
                    }
                    for (int i2 : dexProfileData.classes) {
                        writeUInt16(byteArrayOutputStream, i2);
                    }
                }
                return true;
            }
            byte[] bArr5 = V009_O_MR1;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] createCompressibleBody2 = createCompressibleBody(dexProfileDataArr, bArr5);
                writeUInt(byteArrayOutputStream, dexProfileDataArr.length, 1);
                writeUInt(byteArrayOutputStream, createCompressibleBody2.length, 4);
                byte[] compress2 = compress(createCompressibleBody2);
                writeUInt(byteArrayOutputStream, compress2.length, 4);
                byteArrayOutputStream.write(compress2);
                return true;
            }
            byte[] bArr6 = V001_N;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            writeUInt16(byteArrayOutputStream, dexProfileDataArr.length);
            for (DexProfileData dexProfileData2 : dexProfileDataArr) {
                String generateDexKey2 = generateDexKey(dexProfileData2.apkName, dexProfileData2.dexName, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                writeUInt16(byteArrayOutputStream, generateDexKey2.getBytes(charset2).length);
                TreeMap treeMap = dexProfileData2.methods;
                writeUInt16(byteArrayOutputStream, treeMap.size());
                writeUInt16(byteArrayOutputStream, dexProfileData2.classes.length);
                writeUInt(byteArrayOutputStream, dexProfileData2.dexChecksum, 4);
                byteArrayOutputStream.write(generateDexKey2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    writeUInt16(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i3 : dexProfileData2.classes) {
                    writeUInt16(byteArrayOutputStream, i3);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            writeUInt16(byteArrayOutputStream2, dexProfileDataArr.length);
            int i4 = 2;
            int i5 = 2;
            for (DexProfileData dexProfileData3 : dexProfileDataArr) {
                writeUInt(byteArrayOutputStream2, dexProfileData3.dexChecksum, 4);
                writeUInt(byteArrayOutputStream2, dexProfileData3.mTypeIdCount, 4);
                writeUInt(byteArrayOutputStream2, dexProfileData3.numMethodIds, 4);
                String generateDexKey3 = generateDexKey(dexProfileData3.apkName, dexProfileData3.dexName, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = generateDexKey3.getBytes(charset3).length;
                writeUInt16(byteArrayOutputStream2, length2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(generateDexKey3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            WritableFileSection writableFileSection = new WritableFileSection(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(writableFileSection);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            int i7 = 0;
            while (i6 < dexProfileDataArr.length) {
                try {
                    DexProfileData dexProfileData4 = dexProfileDataArr[i6];
                    writeUInt16(byteArrayOutputStream3, i6);
                    writeUInt16(byteArrayOutputStream3, dexProfileData4.classSetSize);
                    i7 = i7 + 4 + (dexProfileData4.classSetSize * 2);
                    int[] iArr = dexProfileData4.classes;
                    int length3 = iArr.length;
                    int i8 = i;
                    while (i < length3) {
                        int i9 = iArr[i];
                        writeUInt16(byteArrayOutputStream3, i9 - i8);
                        i++;
                        i8 = i9;
                    }
                    i6++;
                    i = 0;
                } catch (Throwable th) {
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            WritableFileSection writableFileSection2 = new WritableFileSection(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(writableFileSection2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i10 = 0;
            int i11 = 0;
            while (i10 < dexProfileDataArr.length) {
                try {
                    DexProfileData dexProfileData5 = dexProfileDataArr[i10];
                    Iterator it3 = dexProfileData5.methods.entrySet().iterator();
                    int i12 = 0;
                    while (it3.hasNext()) {
                        i12 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        writeMethodBitmap(byteArrayOutputStream4, dexProfileData5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            writeMethodsWithInlineCaches(byteArrayOutputStream4, dexProfileData5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            writeUInt16(byteArrayOutputStream3, i10);
                            int length4 = byteArray3.length + i4 + byteArray4.length;
                            int i13 = i11 + 6;
                            ArrayList arrayList4 = arrayList3;
                            writeUInt(byteArrayOutputStream3, length4, 4);
                            writeUInt16(byteArrayOutputStream3, i12);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i11 = i13 + length4;
                            i10++;
                            arrayList3 = arrayList4;
                            i4 = 2;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i11 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i11 + ", does not match actual size " + byteArray5.length);
            }
            WritableFileSection writableFileSection3 = new WritableFileSection(4, true, byteArray5);
            byteArrayOutputStream3.close();
            arrayList2.add(writableFileSection3);
            long j2 = 4;
            long size2 = j2 + j2 + 4 + (arrayList2.size() * 16);
            writeUInt(byteArrayOutputStream, arrayList2.size(), 4);
            int i14 = 0;
            while (i14 < arrayList2.size()) {
                WritableFileSection writableFileSection4 = (WritableFileSection) arrayList2.get(i14);
                int i15 = writableFileSection4.mType;
                if (i15 == 1) {
                    j = 0;
                } else if (i15 == 2) {
                    j = 1;
                } else if (i15 == 3) {
                    j = 2;
                } else if (i15 == 4) {
                    j = 3;
                } else {
                    if (i15 != 5) {
                        throw null;
                    }
                    j = 4;
                }
                writeUInt(byteArrayOutputStream, j, 4);
                writeUInt(byteArrayOutputStream, size2, 4);
                byte[] bArr7 = writableFileSection4.mContents;
                if (writableFileSection4.mNeedsCompression) {
                    long length5 = bArr7.length;
                    byte[] compress3 = compress(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(compress3);
                    writeUInt(byteArrayOutputStream, compress3.length, 4);
                    writeUInt(byteArrayOutputStream, length5, 4);
                    length = compress3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    writeUInt(byteArrayOutputStream, bArr7.length, 4);
                    writeUInt(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i14++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i16 = 0; i16 < arrayList6.size(); i16++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i16));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    public static void writeLineHeader(ByteArrayOutputStream byteArrayOutputStream, DexProfileData dexProfileData, String str) {
        Charset charset = StandardCharsets.UTF_8;
        writeUInt16(byteArrayOutputStream, str.getBytes(charset).length);
        writeUInt16(byteArrayOutputStream, dexProfileData.classSetSize);
        writeUInt(byteArrayOutputStream, dexProfileData.hotMethodRegionSize, 4);
        writeUInt(byteArrayOutputStream, dexProfileData.dexChecksum, 4);
        writeUInt(byteArrayOutputStream, dexProfileData.numMethodIds, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void writeMethodBitmap(ByteArrayOutputStream byteArrayOutputStream, DexProfileData dexProfileData) {
        byte[] bArr = new byte[(((dexProfileData.numMethodIds * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : dexProfileData.methods.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i = intValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i2 = intValue + dexProfileData.numMethodIds;
                int i3 = i2 / 8;
                bArr[i3] = (byte) ((1 << (i2 % 8)) | bArr[i3]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void writeMethodsWithInlineCaches(ByteArrayOutputStream byteArrayOutputStream, DexProfileData dexProfileData) {
        int i = 0;
        for (Map.Entry entry : dexProfileData.methods.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                writeUInt16(byteArrayOutputStream, intValue - i);
                writeUInt16(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x01bd, code lost:
    
        if (r5 == null) goto L125;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c9  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void writeProfile(Context context, Executor executor, ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback, boolean z) {
        boolean z2;
        ?? r6;
        IOException iOException;
        int i;
        DexProfileData[] dexProfileDataArr;
        DexProfileData[] dexProfileDataArr2;
        DeviceProfileWriter deviceProfileWriter;
        DexProfileData[] dexProfileDataArr3;
        byte[] bArr;
        boolean z3;
        boolean z4;
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream openStreamFromAssets;
        boolean z5;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long readLong = dataInputStream.readLong();
                            dataInputStream.close();
                            z5 = readLong == packageInfo.lastUpdateTime;
                            if (z5) {
                                profileInstaller$DiagnosticsCallback.onResultReceived(2, null);
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                    }
                    if (z5) {
                        Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                        ProfileVerifier.writeProfileVerification(context, false);
                        return;
                    }
                }
                z5 = false;
                if (z5) {
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            int i2 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            DeviceProfileWriter deviceProfileWriter2 = new DeviceProfileWriter(assets, executor, profileInstaller$DiagnosticsCallback, name, file2);
            byte[] bArr2 = deviceProfileWriter2.mDesiredVersion;
            if (bArr2 == null) {
                deviceProfileWriter2.result(3, Integer.valueOf(i2));
            } else {
                if (!file2.exists()) {
                    try {
                        file2.createNewFile();
                    } catch (IOException unused2) {
                        z2 = true;
                        deviceProfileWriter2.result(4, null);
                    }
                } else if (!file2.canWrite()) {
                    deviceProfileWriter2.result(4, null);
                }
                deviceProfileWriter2.mDeviceSupportsAotProfile = true;
                byte[] bArr3 = MAGIC_PROF;
                try {
                    try {
                        r6 = deviceProfileWriter2.openStreamFromAssets(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e) {
                        profileInstaller$DiagnosticsCallback.onResultReceived(6, e);
                        r6 = 0;
                        if (r6 != 0) {
                        }
                        dexProfileDataArr2 = deviceProfileWriter2.mProfile;
                        if (dexProfileDataArr2 != null) {
                        }
                        deviceProfileWriter = deviceProfileWriter2;
                        ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback2 = deviceProfileWriter.mDiagnostics;
                        dexProfileDataArr3 = deviceProfileWriter.mProfile;
                        ?? r62 = r6;
                        if (dexProfileDataArr3 != null) {
                        }
                        bArr = deviceProfileWriter.mTranscodedProfile;
                        if (bArr != null) {
                        }
                        if (z4) {
                        }
                        ProfileVerifier.writeProfileVerification(context, (z4 || !z) ? false : z2);
                    } catch (IOException e2) {
                        profileInstaller$DiagnosticsCallback.onResultReceived(7, e2);
                        r6 = 0;
                        if (r6 != 0) {
                        }
                        dexProfileDataArr2 = deviceProfileWriter2.mProfile;
                        if (dexProfileDataArr2 != null) {
                        }
                        deviceProfileWriter = deviceProfileWriter2;
                        ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback22 = deviceProfileWriter.mDiagnostics;
                        dexProfileDataArr3 = deviceProfileWriter.mProfile;
                        ?? r622 = r6;
                        if (dexProfileDataArr3 != null) {
                        }
                        bArr = deviceProfileWriter.mTranscodedProfile;
                        if (bArr != null) {
                        }
                        if (z4) {
                        }
                        ProfileVerifier.writeProfileVerification(context, (z4 || !z) ? false : z2);
                    }
                    if (r6 != 0) {
                        try {
                        } catch (IOException e3) {
                            i = 7;
                            profileInstaller$DiagnosticsCallback.onResultReceived(7, e3);
                            try {
                                r6.close();
                            } catch (IOException e4) {
                                iOException = e4;
                                profileInstaller$DiagnosticsCallback.onResultReceived(i, iOException);
                                dexProfileDataArr = null;
                                r6 = r6;
                                deviceProfileWriter2.mProfile = dexProfileDataArr;
                                dexProfileDataArr2 = deviceProfileWriter2.mProfile;
                                if (dexProfileDataArr2 != null) {
                                }
                                deviceProfileWriter = deviceProfileWriter2;
                                ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback222 = deviceProfileWriter.mDiagnostics;
                                dexProfileDataArr3 = deviceProfileWriter.mProfile;
                                ?? r6222 = r6;
                                if (dexProfileDataArr3 != null) {
                                }
                                bArr = deviceProfileWriter.mTranscodedProfile;
                                if (bArr != null) {
                                }
                                if (z4) {
                                }
                                ProfileVerifier.writeProfileVerification(context, (z4 || !z) ? false : z2);
                            }
                            dexProfileDataArr = null;
                            r6 = r6;
                            deviceProfileWriter2.mProfile = dexProfileDataArr;
                            dexProfileDataArr2 = deviceProfileWriter2.mProfile;
                            if (dexProfileDataArr2 != null) {
                            }
                            deviceProfileWriter = deviceProfileWriter2;
                            ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback2222 = deviceProfileWriter.mDiagnostics;
                            dexProfileDataArr3 = deviceProfileWriter.mProfile;
                            ?? r62222 = r6;
                            if (dexProfileDataArr3 != null) {
                            }
                            bArr = deviceProfileWriter.mTranscodedProfile;
                            if (bArr != null) {
                            }
                            if (z4) {
                            }
                            ProfileVerifier.writeProfileVerification(context, (z4 || !z) ? false : z2);
                        } catch (IllegalStateException e5) {
                            try {
                                profileInstaller$DiagnosticsCallback.onResultReceived(8, e5);
                                try {
                                    r6.close();
                                } catch (IOException e6) {
                                    iOException = e6;
                                    i = 7;
                                    profileInstaller$DiagnosticsCallback.onResultReceived(i, iOException);
                                    dexProfileDataArr = null;
                                    r6 = r6;
                                    deviceProfileWriter2.mProfile = dexProfileDataArr;
                                    dexProfileDataArr2 = deviceProfileWriter2.mProfile;
                                    if (dexProfileDataArr2 != null) {
                                    }
                                    deviceProfileWriter = deviceProfileWriter2;
                                    ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback22222 = deviceProfileWriter.mDiagnostics;
                                    dexProfileDataArr3 = deviceProfileWriter.mProfile;
                                    ?? r622222 = r6;
                                    if (dexProfileDataArr3 != null) {
                                    }
                                    bArr = deviceProfileWriter.mTranscodedProfile;
                                    if (bArr != null) {
                                    }
                                    if (z4) {
                                    }
                                    ProfileVerifier.writeProfileVerification(context, (z4 || !z) ? false : z2);
                                }
                                dexProfileDataArr = null;
                                r6 = r6;
                                deviceProfileWriter2.mProfile = dexProfileDataArr;
                                dexProfileDataArr2 = deviceProfileWriter2.mProfile;
                                if (dexProfileDataArr2 != null) {
                                }
                                deviceProfileWriter = deviceProfileWriter2;
                                ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback222222 = deviceProfileWriter.mDiagnostics;
                                dexProfileDataArr3 = deviceProfileWriter.mProfile;
                                ?? r6222222 = r6;
                                if (dexProfileDataArr3 != null) {
                                }
                                bArr = deviceProfileWriter.mTranscodedProfile;
                                if (bArr != null) {
                                }
                                if (z4) {
                                }
                                ProfileVerifier.writeProfileVerification(context, (z4 || !z) ? false : z2);
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                try {
                                    r6.close();
                                    throw th2;
                                } catch (IOException e7) {
                                    profileInstaller$DiagnosticsCallback.onResultReceived(7, e7);
                                    throw th2;
                                }
                            }
                        }
                        if (!Arrays.equals(bArr3, read(r6, 4))) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        dexProfileDataArr = readProfile(r6, read(r6, 4), deviceProfileWriter2.mApkName);
                        try {
                            r6.close();
                            r6 = r6;
                        } catch (IOException e8) {
                            IOException iOException2 = e8;
                            profileInstaller$DiagnosticsCallback.onResultReceived(7, iOException2);
                            r6 = iOException2;
                        }
                        deviceProfileWriter2.mProfile = dexProfileDataArr;
                    }
                    dexProfileDataArr2 = deviceProfileWriter2.mProfile;
                    if (dexProfileDataArr2 != null) {
                        int i3 = Build.VERSION.SDK_INT;
                        r6 = 34;
                        r6 = 34;
                        r6 = 34;
                        if (i3 <= 34) {
                            switch (i3) {
                                case 31:
                                case 32:
                                case 33:
                                case 34:
                                    try {
                                        openStreamFromAssets = deviceProfileWriter2.openStreamFromAssets(assets, "dexopt/baseline.profm");
                                    } catch (FileNotFoundException e9) {
                                        profileInstaller$DiagnosticsCallback.onResultReceived(9, e9);
                                    } catch (IOException e10) {
                                        profileInstaller$DiagnosticsCallback.onResultReceived(7, e10);
                                    } catch (IllegalStateException e11) {
                                        deviceProfileWriter2.mProfile = null;
                                        profileInstaller$DiagnosticsCallback.onResultReceived(8, e11);
                                    }
                                    if (openStreamFromAssets == null) {
                                        if (openStreamFromAssets != null) {
                                            openStreamFromAssets.close();
                                        }
                                        deviceProfileWriter = null;
                                        break;
                                    } else {
                                        try {
                                            boolean equals = Arrays.equals(MAGIC_PROFM, read(openStreamFromAssets, 4));
                                            if (!equals) {
                                                throw new IllegalStateException("Invalid magic");
                                            }
                                            deviceProfileWriter2.mProfile = readMeta(openStreamFromAssets, read(openStreamFromAssets, 4), bArr2, dexProfileDataArr2);
                                            openStreamFromAssets.close();
                                            deviceProfileWriter = deviceProfileWriter2;
                                            r6 = equals;
                                            break;
                                        } finally {
                                        }
                                    }
                                default:
                                    deviceProfileWriter = deviceProfileWriter2;
                                    ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback2222222 = deviceProfileWriter.mDiagnostics;
                                    dexProfileDataArr3 = deviceProfileWriter.mProfile;
                                    ?? r62222222 = r6;
                                    if (dexProfileDataArr3 != null) {
                                        byte[] bArr4 = deviceProfileWriter.mDesiredVersion;
                                        r62222222 = bArr4;
                                        if (bArr4 != null) {
                                            if (!deviceProfileWriter.mDeviceSupportsAotProfile) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            try {
                                                byteArrayOutputStream = new ByteArrayOutputStream();
                                                try {
                                                    byteArrayOutputStream.write(bArr3);
                                                    byteArrayOutputStream.write(bArr4);
                                                } finally {
                                                }
                                            } catch (IOException e12) {
                                                profileInstaller$DiagnosticsCallback2222222.onResultReceived(7, e12);
                                            } catch (IllegalStateException e13) {
                                                profileInstaller$DiagnosticsCallback2222222.onResultReceived(8, e13);
                                            }
                                            if (transcodeAndWriteBody(byteArrayOutputStream, bArr4, dexProfileDataArr3)) {
                                                deviceProfileWriter.mTranscodedProfile = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                deviceProfileWriter.mProfile = null;
                                                r62222222 = bArr4;
                                            } else {
                                                profileInstaller$DiagnosticsCallback2222222.onResultReceived(5, null);
                                                deviceProfileWriter.mProfile = null;
                                                byteArrayOutputStream.close();
                                                r62222222 = bArr4;
                                            }
                                        }
                                    }
                                    bArr = deviceProfileWriter.mTranscodedProfile;
                                    if (bArr != null) {
                                        z4 = false;
                                        z2 = true;
                                    } else {
                                        try {
                                            if (!deviceProfileWriter.mDeviceSupportsAotProfile) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            try {
                                                try {
                                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                                                    try {
                                                        FileOutputStream fileOutputStream = new FileOutputStream(deviceProfileWriter.mCurProfile);
                                                        try {
                                                            try {
                                                                byte[] bArr5 = new byte[512];
                                                                while (true) {
                                                                    int read = byteArrayInputStream.read(bArr5);
                                                                    if (read > 0) {
                                                                        fileOutputStream.write(bArr5, 0, read);
                                                                    } else {
                                                                        z2 = true;
                                                                        try {
                                                                            deviceProfileWriter.result(1, null);
                                                                            fileOutputStream.close();
                                                                            byteArrayInputStream.close();
                                                                            deviceProfileWriter.mTranscodedProfile = null;
                                                                            deviceProfileWriter.mProfile = null;
                                                                            z4 = true;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            Throwable th4 = th;
                                                                            try {
                                                                                fileOutputStream.close();
                                                                                throw th4;
                                                                            } catch (Throwable th5) {
                                                                                th4.addSuppressed(th5);
                                                                                throw th4;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                Throwable th7 = th;
                                                                try {
                                                                    byteArrayInputStream.close();
                                                                    throw th7;
                                                                } catch (Throwable th8) {
                                                                    th7.addSuppressed(th8);
                                                                    throw th7;
                                                                }
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                        }
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                    }
                                                } catch (FileNotFoundException e14) {
                                                    e = e14;
                                                    r62222222 = 1;
                                                    deviceProfileWriter.result(6, e);
                                                    z3 = r62222222;
                                                    z4 = false;
                                                    z2 = z3;
                                                    if (z4) {
                                                    }
                                                    ProfileVerifier.writeProfileVerification(context, (z4 || !z) ? false : z2);
                                                } catch (IOException e15) {
                                                    e = e15;
                                                    r62222222 = 1;
                                                    deviceProfileWriter.result(7, e);
                                                    z3 = r62222222;
                                                    z4 = false;
                                                    z2 = z3;
                                                    if (z4) {
                                                    }
                                                    ProfileVerifier.writeProfileVerification(context, (z4 || !z) ? false : z2);
                                                }
                                            } catch (FileNotFoundException e16) {
                                                e = e16;
                                                deviceProfileWriter.result(6, e);
                                                z3 = r62222222;
                                                z4 = false;
                                                z2 = z3;
                                                if (z4) {
                                                }
                                                ProfileVerifier.writeProfileVerification(context, (z4 || !z) ? false : z2);
                                            } catch (IOException e17) {
                                                e = e17;
                                                deviceProfileWriter.result(7, e);
                                                z3 = r62222222;
                                                z4 = false;
                                                z2 = z3;
                                                if (z4) {
                                                }
                                                ProfileVerifier.writeProfileVerification(context, (z4 || !z) ? false : z2);
                                            }
                                        } finally {
                                            deviceProfileWriter.mTranscodedProfile = null;
                                            deviceProfileWriter.mProfile = null;
                                        }
                                    }
                                    if (z4) {
                                        noteProfileWrittenFor(packageInfo, filesDir);
                                    }
                                    ProfileVerifier.writeProfileVerification(context, (z4 || !z) ? false : z2);
                            }
                        }
                    }
                    deviceProfileWriter = deviceProfileWriter2;
                    ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback22222222 = deviceProfileWriter.mDiagnostics;
                    dexProfileDataArr3 = deviceProfileWriter.mProfile;
                    ?? r622222222 = r6;
                    if (dexProfileDataArr3 != null) {
                    }
                    bArr = deviceProfileWriter.mTranscodedProfile;
                    if (bArr != null) {
                    }
                    if (z4) {
                    }
                    ProfileVerifier.writeProfileVerification(context, (z4 || !z) ? false : z2);
                } catch (Throwable th11) {
                    th = th11;
                }
            }
            z2 = true;
            z4 = false;
            ProfileVerifier.writeProfileVerification(context, (z4 || !z) ? false : z2);
        } catch (PackageManager.NameNotFoundException e18) {
            profileInstaller$DiagnosticsCallback.onResultReceived(7, e18);
            ProfileVerifier.writeProfileVerification(context, false);
        }
    }

    public static void writeUInt(ByteArrayOutputStream byteArrayOutputStream, long j, int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void writeUInt16(ByteArrayOutputStream byteArrayOutputStream, int i) {
        writeUInt(byteArrayOutputStream, i, 2);
    }
}
