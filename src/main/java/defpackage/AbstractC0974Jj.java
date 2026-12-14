package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Jj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0974Jj {
    public static final List a = AbstractC6820pM.i("laugh", "giggl", "chuckl", "snort", "sigh", "gasp", "sniff", "cough", "exhal", "inhal", "gulp", "swallow", "yawn", "sneez", "hiccup", "wheez", "kiss", "smooch", "hesitat", "applause", "clap", "pause");
    public static final Set b = B52.i("clear", "clears", "short", "long", "start", "starts", "starting", "woo");
    public static final List c = AbstractC6820pM.i("moan", "groan", "pant", "orgasm", "arous", "lust", "climax", "breathless");
    public static final List d = AbstractC6820pM.i("kiss", "smooch", "flirt", "seduc", "sultry", "sensual", "romantic");

    public static String a(String str) {
        int i;
        int iE = 0;
        if (!AbstractC5868ln2.x(str, "...", false)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        while (iE < str.length()) {
            if (str.charAt(iE) == '.' && (i = iE + 2) < str.length() && str.charAt(iE + 1) == '.' && str.charAt(i) == '.') {
                sb.append((char) 8230);
                while (iE < str.length() && str.charAt(iE) == '.') {
                    iE++;
                }
            } else {
                iE = AbstractC3708dj.e(str, iE, sb, iE, 1);
            }
        }
        return sb.toString();
    }

    public static ArrayList b(String str) {
        int i;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < str.length()) {
            if (str.charAt(i2) == '[') {
                int i3 = i2 + 1;
                int i4 = -1;
                if (i3 < str.length() && d(str.charAt(i3))) {
                    for (int i5 = i2 + 2; i5 < str.length() && (i = i5 - i2) < 48; i5++) {
                        char cCharAt = str.charAt(i5);
                        if (cCharAt == ']') {
                            if (i + 1 < 4) {
                                break;
                            }
                            i4 = i5;
                            break;
                        }
                        if (!c(cCharAt)) {
                            break;
                        }
                    }
                }
                if (i4 > 0) {
                    arrayList.add(new ZB0(i2, i4, 1));
                    i2 = i4 + 1;
                }
            }
            i2++;
        }
        return arrayList;
    }

    public static boolean c(char c2) {
        return d(c2) || c2 == ' ' || c2 == ',' || c2 == '-' || c2 == '\'' || c2 == '_';
    }

    public static boolean d(char c2) {
        return ('a' <= c2 && c2 < '{') || ('A' <= c2 && c2 < '[');
    }

    public static String e(InterfaceC0139Bi0 interfaceC0139Bi0, String str) {
        ArrayList<ZB0> arrayListB = b(str);
        if (arrayListB.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        for (ZB0 zb0 : arrayListB) {
            sb.append((CharSequence) str, i, zb0.O);
            i = zb0.P + 1;
            String strSubstring = str.substring(zb0.O, i);
            if (((Boolean) interfaceC0139Bi0.k(strSubstring)).booleanValue()) {
                strSubstring = " ";
            }
            sb.append(strSubstring);
        }
        sb.append((CharSequence) str, i, str.length());
        return sb.toString();
    }

    public static String f(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == ' ' || cCharAt == '\t') {
                if (!z) {
                    sb.append(' ');
                }
                z = true;
            } else {
                sb.append(cCharAt);
                z = false;
            }
        }
        return sb.toString();
    }

    public static ArrayList g(String str) {
        ArrayList<ZB0> arrayListB = b(str);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListB, 10));
        for (ZB0 zb0 : arrayListB) {
            arrayList.add(str.substring(zb0.O, zb0.P + 1));
        }
        return arrayList;
    }

    public static ArrayList h(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (d(cCharAt) || cCharAt == '\'') {
                sb.append(Character.toLowerCase(cCharAt));
            } else if (sb.length() > 0) {
                AbstractC3708dj.q(sb, arrayList, 0);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }
}
