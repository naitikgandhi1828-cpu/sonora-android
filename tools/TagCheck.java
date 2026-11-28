import java.io.File;
import java.lang.reflect.*;

/** Writes tags + a cover into each file with Sonora 1.9's writer (BytesKt.write$3), as Sonora Wave does, and reads them back. */
public class TagCheck {
    static Class<?> c(String n) throws Exception { return Class.forName(n); }
    public static void main(String[] a) throws Exception {
        Class<?> ts = c("com.sonora.player.tags.TagSet");
        Constructor<?> tc = ts.getConstructor(String.class, String.class, String.class, String.class, String.class, String.class,
            Integer.class, Integer.class, Integer.class, Integer.class, String.class, String.class);
        Class<?> ch = c("com.sonora.player.tags.ArtworkChange");
        Object remove = c("com.sonora.player.tags.ArtworkChange$Remove").getField("INSTANCE").get(null);
        Constructor<?> rep = c("com.sonora.player.tags.ArtworkChange$Replace").getConstructor(byte[].class);
        Method parse = c("com.sonora.player.tags.TagReader").getMethod("parse", File.class, boolean.class);
        Method write = c("com.sonora.player.tags.BytesKt").getMethod("write$3", ts, ch, File.class);
        byte[] jpeg = java.nio.file.Files.readAllBytes(new File(a[0]).toPath());
        for (int i = 1; i < a.length; i++) {
            File f = new File(a[i]);
            try {
                long before = f.length();
                Object tags = tc.newInstance("Wave Title", "Wave Artist", "Album Artist", "Wave Album", "Ambient", "Composer X",
                    2024, 3, 12, 1, "comment", "la la la");
                write.invoke(null, tags, rep.newInstance((Object) jpeg), f);
                Object r = parse.invoke(null, f, true);
                Class<?> rc = r.getClass();
                byte[] art = (byte[]) rc.getField("artwork").get(r);
                System.out.println(f.getName() + ": " + before + " -> " + f.length() + " bytes; title=" + rc.getField("title").get(r)
                    + " artist=" + rc.getField("artist").get(r) + " album=" + rc.getField("album").get(r)
                    + " albumArtist=" + rc.getField("albumArtist").get(r) + " composer=" + rc.getField("composer").get(r)
                    + " genre=" + rc.getField("genre").get(r) + " year=" + rc.getField("year").get(r)
                    + " track=" + rc.getField("trackNumber").get(r) + "/" + rc.getField("trackTotal").get(r)
                    + " disc=" + rc.getField("discNumber").get(r) + " lyrics=" + rc.getField("lyrics").get(r)
                    + " cover=" + (art == null ? "none" : art.length + " bytes, same=" + java.util.Arrays.equals(art, jpeg)));
                write.invoke(null, tags, remove, f);
                Object r2 = parse.invoke(null, f, true);
                System.out.println("  after Remove Cover: cover=" + (r2.getClass().getField("artwork").get(r2) == null ? "none" : "still there"));
            } catch (InvocationTargetException e) {
                System.out.println(f.getName() + ": FAILED " + e.getTargetException());
            }
        }
    }
}
