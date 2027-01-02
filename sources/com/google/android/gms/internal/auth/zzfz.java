package com.google.android.gms.internal.auth;

import coil.ImageLoaders;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public abstract class zzfz {
    public static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void zzb(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzb(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                zzb(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        zzc(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (Character.isUpperCase(charAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(charAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(ImageLoaders.zza(new zzec(((String) obj).getBytes(zzfa.zzb))));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzec) {
            sb.append(": \"");
            sb.append(ImageLoaders.zza((zzec) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzev) {
            sb.append(" {");
            zzd((zzev) obj, sb, i + 2);
            sb.append("\n");
            zzc(i, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i3 = i + 2;
        zzb(sb, i3, "key", entry.getKey());
        zzb(sb, i3, "value", entry.getValue());
        sb.append("\n");
        zzc(i, sb);
        sb.append("}");
    }

    public static void zzc(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(zza, 0, i2);
            i -= i2;
        }
    }

    public static void zzd(zzev zzevVar, StringBuilder sb, int i) {
        int i2;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzevVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i3 = 0;
        while (true) {
            i2 = 3;
            if (i3 >= length) {
                break;
            }
            Method method3 = declaredMethods[i3];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i3++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring = ((String) entry.getKey()).substring(i2);
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                zzb(sb, i, substring.substring(0, substring.length() - 4), zzev.zzg(method2, zzevVar, new Object[0]));
            } else if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                zzb(sb, i, substring.substring(0, substring.length() - 3), zzev.zzg(method, zzevVar, new Object[0]));
            } else if (hashSet.contains("set".concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring.substring(0, substring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object zzg = zzev.zzg(method4, zzevVar, new Object[0]);
                    if (method5 != null) {
                        if (!((Boolean) zzev.zzg(method5, zzevVar, new Object[0])).booleanValue()) {
                        }
                        zzb(sb, i, substring, zzg);
                    } else if (zzg instanceof Boolean) {
                        if (!((Boolean) zzg).booleanValue()) {
                        }
                        zzb(sb, i, substring, zzg);
                    } else if (zzg instanceof Integer) {
                        if (((Integer) zzg).intValue() == 0) {
                        }
                        zzb(sb, i, substring, zzg);
                    } else if (zzg instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) zzg).floatValue()) == 0) {
                        }
                        zzb(sb, i, substring, zzg);
                    } else if (zzg instanceof Double) {
                        if (Double.doubleToRawLongBits(((Double) zzg).doubleValue()) == 0) {
                        }
                        zzb(sb, i, substring, zzg);
                    } else {
                        if (zzg instanceof String) {
                            equals = zzg.equals("");
                        } else if (zzg instanceof zzec) {
                            equals = zzg.equals(zzec.zzb);
                        } else if (zzg instanceof zzdq) {
                            if (zzg == ((zzev) ((zzev) ((zzdq) zzg)).zzn(6))) {
                            }
                            zzb(sb, i, substring, zzg);
                        } else {
                            if ((zzg instanceof Enum) && ((Enum) zzg).ordinal() == 0) {
                            }
                            zzb(sb, i, substring, zzg);
                        }
                        if (equals) {
                        }
                        zzb(sb, i, substring, zzg);
                    }
                }
            }
            i2 = 3;
        }
        zzha zzhaVar = zzevVar.zzc;
        if (zzhaVar != null) {
            for (int i4 = 0; i4 < zzhaVar.zzb; i4++) {
                zzb(sb, i, String.valueOf(zzhaVar.zzc[i4] >>> 3), zzhaVar.zzd[i4]);
            }
        }
    }
}
