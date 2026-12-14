package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class XJ {
    public static final Set a = B52.i("html", "htm", "css", "js", "mjs", "cjs", "jsx", "ts", "tsx", "json", "md", "txt", "py", "kt", "kts", "java", "sh", "bash", "yml", "yaml", "xml", "svg", "sql", "c", "h", "cpp", "hpp", "cc", "rs", "go", "php", "rb", "csv", "env", "toml", "ini", "cfg", "conf", "gradle", "properties");
    public static final Set b = B52.i("Dockerfile", "Makefile", "LICENSE", "README", "Procfile", ".gitignore");

    public static String a(String str) {
        return AbstractC5868ln2.j0(AbstractC5868ln2.j0(str, '/', str), '.', "").toLowerCase(Locale.ROOT);
    }

    public static boolean b(String str) {
        return B52.i("html", "htm").contains(a(str));
    }

    public static boolean c(String str) {
        if (!a.contains(a(str))) {
            if (!b.contains(AbstractC5868ln2.j0(str, '/', str))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x014e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0174 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x0142 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0160, code lost:
    
        if (r7.equals("cc") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:?, code lost:
    
        return "yaml";
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:?, code lost:
    
        return "xml";
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:?, code lost:
    
        return "html";
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return "bash";
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:?, code lost:
    
        return "cpp";
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        if (r7.equals("html") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        if (r7.equals("bash") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        if (r7.equals("yml") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r7.equals("xml") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007e, code lost:
    
        if (r7.equals("svg") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00bd, code lost:
    
        if (r7.equals("htm") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ca, code lost:
    
        if (r7.equals("hpp") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00dc, code lost:
    
        if (r7.equals("cpp") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001f, code lost:
    
        if (r7.equals("yaml") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0100, code lost:
    
        if (r7.equals("sh") == false) goto L113;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String d(java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.XJ.d(java.lang.String):java.lang.String");
    }

    public static String e(List list) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        String str;
        Iterator it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC8011tn2.n((String) next, "index.html"));
        String str2 = (String) next;
        if (str2 != null) {
            return str2;
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            String str3 = (String) next2;
            if (b(str3) && !AbstractC5868ln2.y(str3, '/')) {
                break;
            }
        }
        String str4 = (String) next2;
        if (str4 != null) {
            return str4;
        }
        Iterator it3 = list.iterator();
        do {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
        } while (!b((String) next3));
        String str5 = (String) next3;
        if (str5 != null) {
            return str5;
        }
        Iterator it4 = list.iterator();
        do {
            if (!it4.hasNext()) {
                next4 = null;
                break;
            }
            next4 = it4.next();
            str = (String) next4;
            if (AbstractC8011tn2.n(str, "main.py")) {
                break;
            }
        } while (!AbstractC8011tn2.n(str, "app.py"));
        String str6 = (String) next4;
        if (str6 != null) {
            return str6;
        }
        for (Object obj2 : list) {
            if (c((String) obj2)) {
                obj = obj2;
                break;
            }
        }
        return (String) obj;
    }

    public static String f(String str) {
        String strReplace = AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '\"', '\'', '`').replace('\\', '/');
        if (strReplace.length() == 0 || AbstractC8011tn2.u(strReplace, "/", false) || strReplace.length() > 200 || Pattern.compile("^[A-Za-z]:").matcher(strReplace).find()) {
            return null;
        }
        List listD0 = AbstractC5868ln2.d0(strReplace, new char[]{'/'}, 0, 6);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listD0) {
            String str2 = (String) obj;
            if (str2.length() > 0 && !str2.equals(".")) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() || arrayList.size() > 6) {
            return null;
        }
        for (String str3 : arrayList) {
            if (AbstractC2894ag3.b(str3, "..") || AbstractC8011tn2.u(str3, ".", false) || str3.length() > 64) {
                return null;
            }
            for (int i = 0; i < str3.length(); i++) {
                char cCharAt = str3.charAt(i);
                if (AbstractC5868ln2.y("<>:\"|?*", cCharAt) || cCharAt < ' ') {
                    return null;
                }
            }
        }
        return AbstractC6552oM.Q(arrayList, "/", null, null, null, 62);
    }

    public static String g(String str) {
        String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.p0(48, AbstractC5868ln2.t0(AbstractC2951au1.g("[^a-z0-9]+", AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), "-"), '-')), '-');
        return strT0.length() == 0 ? "project" : strT0;
    }
}
