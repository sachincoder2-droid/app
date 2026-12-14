package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: Tk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2018Tk0 {
    public static final Map a = PU0.g(new C5911ly1("flying_kiss", "kiss"), new C5911ly1("kisses", "kiss"), new C5911ly1("blow_kiss", "kiss"), new C5911ly1("mwah", "kiss"), new C5911ly1("hugs", "hug"), new C5911ly1("jhappi", "hug"), new C5911ly1("highfive", "high_five"), new C5911ly1("hi_five", "high_five"), new C5911ly1("hi_fi", "high_five"), new C5911ly1("hifi", "high_five"), new C5911ly1("high_fi", "high_five"), new C5911ly1("taali", "high_five"), new C5911ly1("kaan_pakad", "sorry"), new C5911ly1("ear_hold", "sorry"), new C5911ly1("apology", "sorry"), new C5911ly1("maafi", "sorry"), new C5911ly1("laughing", "laugh"), new C5911ly1("haha", "laugh"), new C5911ly1("giggling", "giggle"), new C5911ly1("blushing", "blush"), new C5911ly1("shy", "blush"), new C5911ly1("sharmana", "blush"), new C5911ly1("nod", "yes"), new C5911ly1("haan", "yes"), new C5911ly1("shake_head", "no"), new C5911ly1("nahi", "no"), new C5911ly1("wave", "bye"), new C5911ly1("hello", "bye"), new C5911ly1("hi", "bye"), new C5911ly1("thumbsup", "thumbs_up"), new C5911ly1("thumb_up", "thumbs_up"), new C5911ly1("clap", "cheer"), new C5911ly1("yay", "cheer"), new C5911ly1("party", "dance"), new C5911ly1("naach", "dance"), new C5911ly1("yawn", "sleepy"), new C5911ly1("sleep", "sleepy"), new C5911ly1("wow", "surprised"), new C5911ly1("surprise", "surprised"), new C5911ly1("please", "pleading"), new C5911ly1("heart_hands", "heart"), new C5911ly1("finger_heart", "heart"), new C5911ly1("peace_sign", "peace"), new C5911ly1("face_palm", "facepalm"), new C5911ly1("uff", "facepalm"));

    public static int a(String str, int i, StringBuilder sb, Character ch) {
        if (sb.length() > 0) {
            ch = Character.valueOf(AbstractC5868ln2.N(sb));
        }
        if (ch == null || Qg3.j(ch.charValue())) {
            while (i < str.length() && (str.charAt(i) == ' ' || str.charAt(i) == '\t')) {
                i++;
            }
        } else if (i < str.length() && Character.isLetterOrDigit(str.charAt(i))) {
            sb.append(' ');
        }
        return i;
    }

    public static String b(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (cCharAt == ' ' || cCharAt == '-') {
                cCharAt = '_';
            }
            if (cCharAt != '_' || (sb.length() != 0 && AbstractC5868ln2.N(sb) != '_')) {
                sb.append(cCharAt);
            }
        }
        while (sb.length() > 0 && AbstractC5868ln2.N(sb) == '_') {
            sb.setLength(sb.length() - 1);
        }
        String string = sb.toString();
        String str2 = (String) a.get(string);
        return str2 == null ? string : str2;
    }

    public static boolean c(char c) {
        return ('a' <= c && c < '{') || ('A' <= c && c < '[') || (('0' <= c && c < ':') || c == '_' || c == '-' || c == ' ');
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0081  */
    public static AW2 d(String str) {
        int iA;
        int iK = AbstractC5868ln2.K(str, '[', 0, false, 6);
        Q50 q50 = Q50.O;
        if (iK < 0 && AbstractC5868ln2.K(str, ']', 0, false, 6) < 0) {
            return new AW2(str, q50, false, 8);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        while (i < str.length() && str.charAt(i) == ' ') {
            i++;
        }
        int i2 = i;
        while (i2 < str.length() && c(str.charAt(i2)) && i2 - i <= 24) {
            i2++;
        }
        if (i2 == i || !g(AbstractC5868ln2.s0(str.substring(i, i2)).toString())) {
            iA = 0;
        } else {
            iA = i2;
            while (iA < str.length() && str.charAt(iA) == ']') {
                iA++;
            }
            if (iA - i2 < 2) {
                iA = 0;
            } else {
                while (iA < str.length() && str.charAt(iA) == ' ') {
                    iA++;
                }
            }
        }
        boolean z = true;
        boolean z2 = iA > 0;
        while (true) {
            if (iA >= str.length()) {
                z = z2;
                break;
            }
            char cCharAt = str.charAt(iA);
            if (cCharAt == '[') {
                Ea3 ea3E = e(str, iA, true);
                if (!(ea3E instanceof C1706Qk0)) {
                    if (ea3E instanceof C1602Pk0) {
                        break;
                    }
                } else {
                    C1706Qk0 c1706Qk0 = (C1706Qk0) ea3E;
                    iA = a(str, c1706Qk0.a, sb, null);
                    arrayList.add(new C1914Sk0(c1706Qk0.b, sb.length()));
                }
            }
            sb.append(cCharAt);
            iA++;
        }
        return (!arrayList.isEmpty() || z) ? new AW2(sb.toString(), arrayList, false, 8) : new AW2(str, q50, false, 8);
    }

    public static Ea3 e(String str, int i, boolean z) {
        int length = str.length();
        int i2 = i;
        while (i2 < length && str.charAt(i2) == '[') {
            i2++;
        }
        int i3 = i2 - i;
        C1810Rk0 c1810Rk0 = C1810Rk0.b;
        C1810Rk0 c1810Rk1 = C1810Rk0.a;
        if (i3 < 2) {
            return (i2 != length || z) ? c1810Rk1 : c1810Rk0;
        }
        if (i3 > 3) {
            return c1810Rk1;
        }
        int i4 = i2;
        while (i4 < length && c(str.charAt(i4)) && i4 - i2 <= 26) {
            i4++;
        }
        String string = AbstractC5868ln2.s0(str.substring(i2, i4)).toString();
        if (i4 == length) {
            if (z) {
                return (g(string) || string.length() == 0) ? new C1602Pk0(b(string)) : c1810Rk1;
            }
            return i4 - i2 <= 26 ? c1810Rk0 : c1810Rk1;
        }
        if (!g(string)) {
            return c1810Rk1;
        }
        int i5 = i4;
        while (i5 < length && str.charAt(i5) == ']') {
            i5++;
        }
        int i6 = i5 - i4;
        if (i6 == 0) {
            return c1810Rk1;
        }
        if (i6 >= 2) {
            return i6 > 3 ? c1810Rk1 : new C1706Qk0(i5, b(string));
        }
        if (i5 == length) {
            return z ? new C1602Pk0(b(string)) : c1810Rk0;
        }
        return c1810Rk1;
    }

    public static String f(String str) {
        return (AbstractC5868ln2.K(str, '[', 0, false, 6) >= 0 || AbstractC5868ln2.K(str, ']', 0, false, 6) >= 0) ? (String) d(str).P : str;
    }

    public static boolean g(String str) {
        if (str.length() <= 0 || str.length() > 24) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (('a' <= cCharAt && cCharAt < '{') || ('A' <= cCharAt && cCharAt < '[')) {
                return true;
            }
        }
        return false;
    }
}
