package defpackage;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: vk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8535vk2 {
    public static final Set a = B52.i("mr", "mrs", "dr", "sir", "madam", "mam", "maam", "ji", "jee", "bhai", "bhaiya", "bhaiyya", "bhaia", "bhayya", "bhaisahab", "bhaisaab", "di", "didi", "dada", "uncle", "ankal", "aunty", "aunti", "anti", "auntie", "sahab", "saab", "bhaee", "deedee", "sar", "maidam", "aantee");
    public static final Set b = B52.i("new", "old", "office", "home", "ghar", "work", "personal", "business", "jio", "airtel", "vi", "vodafone", "idea", "bsnl", "mtnl", "jiyo", "eyaratel", "vodafon");
    public static final Set c = B52.i("ko", "se", "ke", "saath", "sath");
    public static final Map d = PU0.g(new C5911ly1("one", 1), new C5911ly1("two", 2), new C5911ly1("three", 3), new C5911ly1("four", 4), new C5911ly1("five", 5), new C5911ly1("six", 6), new C5911ly1("seven", 7), new C5911ly1("eight", 8), new C5911ly1("nine", 9), new C5911ly1("ten", 10), new C5911ly1("eleven", 11), new C5911ly1("twelve", 12), new C5911ly1("ek", 1), new C5911ly1("do", 2), new C5911ly1("teen", 3), new C5911ly1("tin", 3), new C5911ly1("char", 4), new C5911ly1("chaar", 4), new C5911ly1("paanch", 5), new C5911ly1("panch", 5), new C5911ly1("chhe", 6), new C5911ly1("chhah", 6), new C5911ly1("chheh", 6), new C5911ly1("chh", 6), new C5911ly1("saat", 7), new C5911ly1("sat", 7), new C5911ly1("aath", 8), new C5911ly1("aat", 8), new C5911ly1("nau", 9), new C5911ly1("das", 10), new C5911ly1("dus", 10), new C5911ly1("gyarah", 11), new C5911ly1("gyara", 11), new C5911ly1("barah", 12), new C5911ly1("bara", 12));

    public static String a(String str) {
        return AbstractC8011tn2.r(AbstractC6392nk2.m(AbstractC6392nk2.i(str)), " ", "", false);
    }

    public static String b(String str) {
        ArrayList arrayListD = d(str);
        if (arrayListD.size() < 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListD, 10));
        boolean z = false;
        int i = 0;
        for (Object obj : arrayListD) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            String string = (String) obj;
            Integer num = i == 0 ? null : (Integer) d.get(a(string));
            if (num != null) {
                string = num.toString();
                z = true;
            }
            arrayList.add(string);
            i = i2;
        }
        if (z) {
            return AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
        }
        return null;
    }

    public static String c(String str) {
        ArrayList arrayListD = d(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListD) {
            if (!a.contains(a((String) obj))) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() || arrayList.size() == arrayListD.size()) {
            return null;
        }
        return AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            int type = Character.getType(cCharAt);
            boolean z = type == 6 || type == 8;
            if (Character.isLetterOrDigit(cCharAt) || ((z && sb.length() > 0) || cCharAt == 8205 || cCharAt == 8204)) {
                sb.append(cCharAt);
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
