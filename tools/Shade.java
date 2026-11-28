// Moves every class defined in a jar into a private package prefix, so a
// copy of Sonora 1.9's compiled code can live inside another app without
// clashing with that app's own kotlin/androidx/coil classes. Only type names
// are remapped; no method body is changed.
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
import java.io.*;
import java.util.*;
import java.util.zip.*;

public class Shade {
    public static void main(String[] a) throws Exception {
        String in = a[0], out = a[1], prefix = a[2];
        Map<String, byte[]> classes = new LinkedHashMap<>();
        try (ZipInputStream z = new ZipInputStream(new FileInputStream(in))) {
            ZipEntry e;
            while ((e = z.getNextEntry()) != null) {
                String n = e.getName();
                if (n.endsWith(".class")) classes.put(n.substring(0, n.length() - 6), z.readAllBytes());
            }
        }
        Set<String> own = classes.keySet();
        Remapper r = new Remapper() {
            @Override public String map(String n) { return own.contains(n) ? prefix + n : n; }
        };
        int count = 0;
        try (ZipOutputStream zo = new ZipOutputStream(new FileOutputStream(out))) {
            for (Map.Entry<String, byte[]> en : classes.entrySet()) {
                ClassReader cr = new ClassReader(en.getValue());
                ClassWriter cw = new ClassWriter(0);
                ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, new ClassRemapper(cw, r)) {
                    @Override public AnnotationVisitor visitAnnotation(String d, boolean v) {
                        // Kotlin metadata would make kotlinc treat these as Kotlin classes.
                        if (d.equals("Lkotlin/Metadata;")) return null;
                        return super.visitAnnotation(d, v);
                    }
                };
                cr.accept(cv, 0);
                zo.putNextEntry(new ZipEntry(prefix + en.getKey() + ".class"));
                zo.write(cw.toByteArray());
                zo.closeEntry();
                count++;
            }
        }
        System.out.println("shaded " + count + " classes");
    }
}
