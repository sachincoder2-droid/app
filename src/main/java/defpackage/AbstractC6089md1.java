package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: md1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6089md1 {
    public static final List a = AbstractC6820pM.i("/sdcard", "/storage/self/primary", "/mnt/sdcard");
    public static final List b = AbstractC6820pM.i("/data/data/com.termux", "/data/user/0/com.termux");
    public static final Set c = B52.i("jpg", "jpeg", "png", "webp", "gif", "bmp", "heic", "heif");
    public static final Set d = B52.i("txt", "md", "log", "csv", "tsv", "json", "xml", "html", "htm", "css", "js", "ts", "py", "sh", "kt", "java", "c", "h", "cpp", "go", "rs", "php", "rb", "yaml", "yml", "toml", "ini", "cfg", "conf", "properties", "gradle", "sql", "srt", "vtt", "env", "bat");

    public static String a(String str) {
        return AbstractC5868ln2.j0(AbstractC5868ln2.j0(str, '/', str), '.', "").toLowerCase(Locale.ROOT);
    }

    public static boolean b(String str) {
        String strX = AbstractC5868ln2.X("file://", AbstractC5868ln2.s0(str).toString());
        if (!strX.equals("~") && !AbstractC8011tn2.u(strX, "~/", false) && !AbstractC8011tn2.u(strX, "$HOME", false)) {
            List<String> list = b;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            for (String str2 : list) {
                if (!strX.equals(str2)) {
                    if (AbstractC8011tn2.u(strX, str2 + "/", false)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean c(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0 || AbstractC5868ln2.y(string, '\n')) {
            return false;
        }
        if (AbstractC8011tn2.u(string, "content://", false) || AbstractC8011tn2.u(string, "file://", false) || AbstractC8011tn2.u(string, "/", false) || AbstractC8011tn2.u(string, "~/", false) || string.equals("~")) {
            return true;
        }
        return AbstractC5868ln2.y(string, '/') && AbstractC5868ln2.y(AbstractC5868ln2.j0(string, '/', string), '.') && !AbstractC5868ln2.x(string, " / ", false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    public static String d(String str) {
        boolean zEquals;
        String strA = a(str);
        if (strA.equals("jpg") ? true : strA.equals("jpeg")) {
            return "image/jpeg";
        }
        switch (strA) {
            case "bmp":
            case "gif":
            case "png":
            case "heic":
            case "webp":
                zEquals = true;
                break;
            default:
                zEquals = strA.equals("heif");
                break;
        }
        if (zEquals) {
            return "image/".concat(strA);
        }
        if (strA.equals("mp4") ? true : strA.equals("mkv") ? true : strA.equals("webm")) {
            return "video/".concat(strA);
        }
        if (strA.equals("3gp")) {
            return "video/3gpp";
        }
        if (strA.equals("mov")) {
            return "video/quicktime";
        }
        if (strA.equals("mp3")) {
            return "audio/mpeg";
        }
        if (strA.equals("m4a")) {
            return "audio/mp4";
        }
        int iHashCode = strA.hashCode();
        if ((iHashCode == 109967 ? !strA.equals("ogg") : iHashCode == 117484 ? !strA.equals("wav") : !(iHashCode == 3418175 && strA.equals("opus"))) ? strA.equals("flac") : true) {
            return "audio/".concat(strA);
        }
        if (strA.equals("pdf")) {
            return "application/pdf";
        }
        if (strA.equals("zip")) {
            return "application/zip";
        }
        if (strA.equals("apk")) {
            return "application/vnd.android.package-archive";
        }
        if (strA.equals("json")) {
            return "application/json";
        }
        if (strA.equals("html") ? true : strA.equals("htm")) {
            return "text/html";
        }
        if (strA.equals("csv")) {
            return "text/csv";
        }
        return d.contains(strA) ? "text/plain" : "*/*";
    }

    public static String e(String str) {
        String strX = AbstractC5868ln2.X("file://", AbstractC5868ln2.s0(str).toString());
        if (strX.length() == 0 || AbstractC8011tn2.u(strX, "content://", false) || b(strX)) {
            return null;
        }
        for (String str2 : a) {
            if (!strX.equals(str2)) {
                if (AbstractC8011tn2.u(strX, str2 + "/", false)) {
                }
            }
            strX = "/storage/emulated/0".concat(AbstractC5868ln2.X(str2, strX));
        }
        if (!AbstractC8011tn2.u(strX, "/", false)) {
            strX = "/storage/emulated/0/".concat(strX);
        }
        List listD0 = AbstractC5868ln2.d0(strX, new char[]{'/'}, 0, 6);
        if (!listD0.isEmpty()) {
            Iterator it = listD0.iterator();
            while (it.hasNext()) {
                if (AbstractC2894ag3.b((String) it.next(), "..")) {
                    return null;
                }
            }
        }
        String strV0 = AbstractC5868ln2.v0(strX, '/');
        if (AbstractC8011tn2.u(strV0, "/storage/emulated/0/", false)) {
            return strV0;
        }
        return null;
    }
}
