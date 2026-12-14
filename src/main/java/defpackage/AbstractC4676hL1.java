package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: hL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4676hL1 {
    public static final Set a = B52.i("ko", "ka", "ki", "ke", "me", "mein", "pe", "par", "se", "aur", "ya", "to", "do", "de", "dedo", "kar", "karo", "karna", "kardo", "hai", "hain", "ho", "jao", "lo", "le", "na", "ab", "phir", "fir", "zara", "please", "plz", "mera", "meri", "mere", "tera", "teri", "apna", "apni", "ek", "sa", "si", "the", "a", "an", "to", "for", "and", "or", "my", "me", "please", "can", "you", "just", "now", "then", "it", "that", "this", "with", "of", "in", "on");
    public static final Set b = B52.i("call", "dial", "ring", "message", "msg", "text", "whatsapp", "wa", "sms", "email", "mail", "send", "bhejo", "bhej", "bhejna", "bhejdo", "likho", "likh", "search", "dhoondo", "dhundo", "play", "chalao", "bajao", "kholo", "open", "post", "share", "remind", "record", "delete", "hatao");

    public static C4408gL1 a(String str, List list) {
        String strD = d(str);
        if (AbstractC8011tn2.o(strD)) {
            return null;
        }
        HE2 he2 = new HE2(Z42.f(Z42.f(new C0554Fi(list, 1), FI1.T), new BY0(strD, 23)), new BY0(strD, 24));
        C0002Aa c0002Aa = new C0002Aa(new C9086xo1(14), 21);
        List listO = Z42.o(he2);
        AbstractC7891tM.t(listO, c0002Aa);
        Iterator it = ((ArrayList) listO).iterator();
        C5911ly1 c5911ly1 = (C5911ly1) (!it.hasNext() ? null : it.next());
        if (c5911ly1 != null) {
            return (C4408gL1) c5911ly1.O;
        }
        return null;
    }

    public static C4408gL1 b(C4408gL1 c4408gL1, String str, List list, boolean z, long j) {
        String strD = d(str);
        if (c4408gL1 == null) {
            long jHashCode = ((long) strD.hashCode()) & 4294967295L;
            Qg3.g(16);
            c4408gL1 = new C4408gL1("p_".concat(Long.toString(jHashCode, 16)), AbstractC0094Ax.g(str, 120), strD, Q50.O, 0, 0, 0, 0L);
        }
        if (!z || !(!list.isEmpty())) {
            list = c4408gL1.d;
        }
        return new C4408gL1(c4408gL1.a, c4408gL1.b, c4408gL1.c, list, c4408gL1.e + (z ? 1 : 0), c4408gL1.f + (!z ? 1 : 0), z ? 0 : c4408gL1.g + 1, j);
    }

    public static boolean c(String str, String str2) {
        Set setF = f(str);
        Set setF2 = f(str2);
        if (!setF.isEmpty() && !setF2.isEmpty()) {
            if (e(str, str2) >= 0.6d) {
                return true;
            }
            if (setF.size() >= 2 && setF2.size() >= 2) {
                Set setE = B52.e(setF, setF2);
                Set setE2 = B52.e(setF2, setF);
                if (setE.size() <= 1 && setE2.size() <= 1) {
                    LinkedHashSet linkedHashSetG = B52.g(setE, setE2);
                    if (!linkedHashSetG.isEmpty()) {
                        Iterator it = linkedHashSetG.iterator();
                        while (it.hasNext()) {
                            if (b.contains((String) it.next())) {
                                return false;
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static String d(String str) {
        List listD0 = AbstractC5868ln2.d0(AbstractC2951au1.g("[^\\p{L}\\p{M}\\p{Nd} ]", str.toLowerCase(Locale.ROOT), " "), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str2 = (String) obj;
            if (str2.length() > 1 && !a.contains(str2)) {
                arrayList2.add(obj);
            }
        }
        return AbstractC6552oM.Q(AbstractC6552oM.j0(AbstractC6552oM.C(arrayList2)), " ", null, null, null, 62);
    }

    public static double e(String str, String str2) {
        Set setF = f(str);
        Set setF2 = f(str2);
        if (setF.isEmpty() || setF2.isEmpty()) {
            return 0.0d;
        }
        Set set = setF;
        int i = 0;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (setF2.contains((String) it.next()) && (i = i + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        double d = i;
        return d / (((double) (setF2.size() + setF.size())) - d);
    }

    public static Set f(String str) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.t0(arrayList);
    }
}
