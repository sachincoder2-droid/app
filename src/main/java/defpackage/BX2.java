package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class BX2 {
    public static final Set a = B52.i("haan", "han", "haaan", "haanji", "hanji", "hanjee", "haanjee", "hanjii", "haanjii", "bilkul", "zaroor", "zarur", "jaroor", "jarur", "pakka", "chalega", "chalu", "chaalu", "chaloo", "thikhai", "theekhai", "hyan", "hyaan", "hajur", "hajoor", "huncha", "hunchh", "hunchha", "hoy", "hoye", "aama", "aamaa", "aamam", "avunu", "aunu", "haudu", "haudhu", "yes", "yeah", "yep", "yup", "ok", "okay", "okey", "okk", "sure", "done", "confirm", "kanfarm", "confirmed");
    public static final ArrayList b;
    public static final Set c;
    public static final Set d;
    public static final Set e;
    public static final Set f;
    public static final Set g;
    public static final Set h;

    static {
        List listI = AbstractC6820pM.i("kar do", "kardo", "kar de", "karde", "kar dena", "kar dijiye", "kar lena", "kar lo", "karo", "kariye", "bhej do", "bhejdo", "bhej de", "bhejde", "bhej dena", "bhej dijiye", "bhejo", "bhejiye", "send", "send it", "send karo", "theek hai", "thik hai", "theek he", "thik he", "theek h", "thik h", "sahi hai", "sahi he", "khol do", "khol dena", "khol lena", "unlock", "allow", "please do", "go ahead", "do it", "of course", "pathao", "pathiye");
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC5868ln2.d0((String) it.next(), new char[]{' '}, 0, 6));
        }
        b = arrayList;
        c = B52.i("ha", "haa", "ho", "ji", "jee", "jii", "hn");
        d = B52.i("ہاں", "هاں", "ہان", "هان");
        e = B52.i("جی", "جي");
        f = B52.i("mat", "matt", "na", "nahi", "nahin", "nahee", "naheen", "nhi", "nai", "no", "not", "dont", "never");
        g = B52.i("mat", "matt");
        h = B52.i("raha", "rahi", "rahe", "rha", "rhi", "gaya", "gayi", "gaye", "gya", "gyi", "gai", "jayega", "jaega", "jayegi", "jaegi", "jaye", "jaaye", "jaata", "jata", "jaati", "jati", "sakta", "sakti", "sakte", "chuka", "chuki", "chuke", "ga", "gi", "ge", "kya", "kaise", "kab", "tum", "tu", "aap");
    }

    public static boolean a(String str) {
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return false;
        }
        List listD0 = AbstractC5868ln2.d0(AbstractC6392nk2.m(AbstractC6392nk2.i(string)), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return b(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0117  */
    /* JADX WARN: Code duplicated, block: B:71:0x011e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0128  */
    public static boolean b(ArrayList arrayList) {
        Iterator it;
        String str;
        String str2;
        if (arrayList.isEmpty()) {
            return false;
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str3 = (String) it2.next();
                if (a.contains(str3) || d.contains(str3)) {
                    return true;
                }
            }
        }
        Iterator it3 = b.iterator();
        while (true) {
            boolean zHasNext = it3.hasNext();
            Set set = f;
            if (!zHasNext) {
                String str4 = (String) arrayList.get(0);
                Set set2 = c;
                boolean zContains = set2.contains(str4);
                Set set3 = e;
                if (!zContains && !set3.contains(str4)) {
                    return false;
                }
                if (!arrayList.isEmpty()) {
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        String str5 = (String) it4.next();
                        if (!set2.contains(str5) && !set3.contains(str5)) {
                            String str6 = (String) arrayList.get(1);
                            if (set.contains(str6) || h.contains(str6)) {
                                return false;
                            }
                        }
                    }
                    if (arrayList.size() >= 3) {
                        if (arrayList.isEmpty()) {
                            return false;
                        }
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            str = (String) it.next();
                            if (!AbstractC2894ag3.b(str, "ha")) {
                            }
                        }
                        return false;
                    }
                } else if (arrayList.size() >= 3) {
                    if (arrayList.isEmpty()) {
                        return false;
                    }
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        str = (String) it.next();
                        if (!AbstractC2894ag3.b(str, "ha") || AbstractC2894ag3.b(str, "haa")) {
                        }
                    }
                    return false;
                }
                return true;
            }
            List list = (List) it3.next();
            int size = list.size();
            int i = 0;
            while (true) {
                int i2 = i + size;
                if (i2 <= arrayList.size()) {
                    Iterable iterableO = AbstractC9316yf3.o(0, size);
                    if ((iterableO instanceof Collection) && ((Collection) iterableO).isEmpty()) {
                        str2 = (String) AbstractC6552oM.L(i - 1, arrayList);
                        String str7 = (String) AbstractC6552oM.L(i - 2, arrayList);
                        if (!AbstractC6552oM.B(set, str2)) {
                            continue;
                        }
                    } else {
                        YB0 it5 = iterableO.iterator();
                        while (true) {
                            if (it5.Q) {
                                int iA = it5.a();
                                if (!AbstractC2894ag3.b(arrayList.get(i + iA), list.get(iA))) {
                                }
                            } else {
                                str2 = (String) AbstractC6552oM.L(i - 1, arrayList);
                                String str8 = (String) AbstractC6552oM.L(i - 2, arrayList);
                                if (!AbstractC6552oM.B(set, str2) && ((!AbstractC2894ag3.b(str2, "t") || !AbstractC2894ag3.b(str8, "don")) && !AbstractC6552oM.B(g, AbstractC6552oM.L(i2, arrayList)))) {
                                    return true;
                                }
                            }
                        }
                    }
                    i++;
                }
            }
        }
    }
}
