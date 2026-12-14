package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: re1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7433re1 {
    public static final LQ1 a = new LQ1("[^\\p{L}\\p{M}\\p{N}]+");
    public static final Set b = B52.i("the", "and", "for", "was", "are", "you", "your", "with", "that", "this", "have", "has", "had", "what", "when", "where", "who", "how", "why", "did", "does", "not", "but", "his", "her", "its", "our", "their", "from", "about", "into", "over", "than", "then", "there", "here", "all", "any", "can", "will", "would", "should", "could", "been", "being", "hai", "hain", "tha", "thi", "hoon", "ho", "hu", "hun", "kya", "kaun", "kab", "kaha", "kahan", "kaise", "kyu", "kyun", "mera", "meri", "mere", "tera", "teri", "tere", "uska", "uski", "unka", "aap", "tum", "main", "hum", "yeh", "ye", "woh", "wo", "koi", "kuch", "sab", "aur", "par", "bhi", "toh", "to", "se", "ka", "ki", "ke", "ko", "me", "mein", "pe", "ne", "hi", "na", "nahi", "haan", "raha", "rahi", "rahe", "kar", "karo", "karna", "gaya", "gayi", "wala", "wali", "bata", "batao", "yaad", "bhool", "bhulo", "bhula", "bhoolo", "forget", "delete", "hatao", "hata", "remove", "nikalo", "baat", "baare", "wale", "walo", "about");

    public static List a(String str, ArrayList arrayList, int i, RF0 rf0) {
        List listC = c(str, arrayList, arrayList.size(), rf0);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listC) {
            if (((C6898pe1) obj).b >= 1.0d) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return Q50.O;
        }
        Iterator it = arrayList2.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dMax = ((C6898pe1) it.next()).b;
        while (it.hasNext()) {
            dMax = Math.max(dMax, ((C6898pe1) it.next()).b);
        }
        return Z42.n(new HE2(Z42.m(Z42.f(new C0554Fi(arrayList2, 1), new C7166qe1(dMax)), i), C9557za1.o0));
    }

    public static ArrayList b(String str, ArrayList arrayList, int i, RF0 rf0) {
        List listC = c(str, arrayList, i, rf0);
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C6898pe1) it.next()).a);
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007b  */
    public static List c(String str, ArrayList arrayList, int i, RF0 rf0) {
        Set<String> setD;
        HashSet<String> hashSetD = d(str);
        boolean zIsEmpty = hashSetD.isEmpty();
        Q50 q50 = Q50.O;
        if (zIsEmpty || arrayList.isEmpty()) {
            return q50;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C3952ee1 c3952ee1 = (C3952ee1) it.next();
            if (rf0 != 0) {
                HashMap map = (HashMap) rf0.P;
                long j = c3952ee1.a;
                C5911ly1 c5911ly1 = (C5911ly1) map.get(Long.valueOf(j));
                String str2 = c3952ee1.b + "\u0000" + c3952ee1.c;
                if (c5911ly1 == null || !AbstractC2894ag3.b(c5911ly1.O, str2)) {
                    HashSet hashSetD2 = d(str2);
                    map.put(Long.valueOf(j), new C5911ly1(str2, hashSetD2));
                    setD = hashSetD2;
                } else {
                    setD = (Set) c5911ly1.P;
                }
                if (setD == null) {
                    StringBuilder sbI = AbstractC6079mb1.i(c3952ee1.b, "\u0000");
                    sbI.append(c3952ee1.c);
                    setD = d(sbI.toString());
                }
            } else {
                StringBuilder sbI2 = AbstractC6079mb1.i(c3952ee1.b, "\u0000");
                sbI2.append(c3952ee1.c);
                setD = d(sbI2.toString());
            }
            double d = 0.0d;
            for (String str3 : hashSetD) {
                if (setD.contains(str3)) {
                    d += 1.0d;
                } else if (str3.length() >= 4) {
                    for (String str4 : setD) {
                        if (str4.length() >= 4 && (AbstractC8011tn2.u(str4, str3, false) || AbstractC8011tn2.u(str3, str4, false))) {
                            d += 0.5d;
                            break;
                        }
                    }
                }
            }
            if (d > 0.0d) {
                arrayList2.add(new C6898pe1(c3952ee1, d, (((double) c3952ee1.g) * 0.3d) + d));
            }
        }
        if (arrayList2.isEmpty()) {
            return q50;
        }
        AbstractC7891tM.t(arrayList2, new C0002Aa(new C6793pF0(21), 17));
        return arrayList2.size() > i ? new ArrayList(arrayList2.subList(0, i)) : arrayList2;
    }

    public static HashSet d(String str) {
        List listH = a.h(0, str.toLowerCase(Locale.ROOT));
        HashSet hashSet = new HashSet();
        for (Object obj : listH) {
            String str2 = (String) obj;
            if (str2.length() > 2 && !b.contains(str2)) {
                hashSet.add(obj);
            }
        }
        return hashSet;
    }
}
