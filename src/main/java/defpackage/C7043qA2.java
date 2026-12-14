package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: qA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7043qA2 {
    public static final LQ1 a = new LQ1("[^\\p{L}\\p{M}\\p{N}]+");
    public static final Set b = B52.i("user", "boss", "owner", "malik", "main", "mai", "mujhe", "mujhko", "mera", "meri", "mere", "maine", "mujhse", "i", "my", "mine", "myself");
    public static final Set c = B52.i("the", "and", "for", "was", "are", "you", "your", "with", "that", "this", "have", "has", "had", "what", "when", "where", "who", "how", "why", "did", "does", "not", "but", "his", "her", "its", "our", "their", "from", "about", "into", "than", "then", "there", "here", "all", "any", "can", "will", "would", "should", "could", "been", "being", "is", "a", "an", "of", "to", "in", "on", "at", "by", "it", "be", "hai", "hain", "tha", "thi", "the", "hoon", "ho", "hu", "hun", "kya", "kaun", "kab", "kaha", "kahan", "kaise", "kyu", "kyun", "tera", "teri", "tere", "uska", "uski", "uske", "unka", "unki", "unke", "apna", "apni", "apne", "aap", "tum", "hum", "yeh", "ye", "woh", "wo", "koi", "kuch", "sab", "aur", "par", "bhi", "toh", "to", "se", "ka", "ki", "ke", "ko", "me", "pe", "ne", "hi", "na", "nahi", "haan", "raha", "rahi", "rahe", "kar", "karo", "karna", "gaya", "gayi", "wala", "wali", "wale", "bata", "batao", "yaad", "rakho", "rakhna", "bahut", "bhut", "ek", "jo", "jab", "tab", "abhi", "ab", "isi", "is", "us", "liye", "lie", "tak", "mein", "hu", "h");
    public static final FU0 d;

    static {
        FU0 fu0 = new FU0();
        a(fu0, "birthday", "bday", "janamdin", "janmdin", "jnmdin", "janamdivas", "dob", "birthdate", "janmdivas");
        a(fu0, "song", "gaana", "gana", "geet", "gaane", "gaano", "songs");
        a(fu0, "salary", "tankhwah", "tankhwa", "tankha", "sallary", "pagar", "ctc", "package");
        a(fu0, "city", "shehar", "sheher", "sahar", "town");
        a(fu0, "job", "naukri", "nokri", "naukari", "employment");
        a(fu0, "phone", "mobile", "number", "nambar", "contact");
        a(fu0, "email", "mail", "gmail", "emailid");
        a(fu0, "favourite", "favorite", "fav", "favourit", "pasandida", "fevrit");
        a(fu0, "resume", "cv", "biodata");
        a(fu0, "experience", "exp", "anubhav", "tajurba");
        a(fu0, "company", "kampani", "firm", "employer");
        a(fu0, "wife", "biwi", "patni");
        a(fu0, "husband", "pati");
        a(fu0, "mother", "mom", "mummy", "maa", "ammi", "mata", "mummi");
        a(fu0, "father", "dad", "papa", "pita", "abbu", "pitaji");
        a(fu0, "brother", "bhaiya", "bhai");
        a(fu0, "sister", "behen", "bahan", "didi", "behan");
        a(fu0, "friend", "dost", "yaar", "friends");
        a(fu0, "home", "ghar");
        a(fu0, "gym", "kasrat", "workout", "exercise");
        a(fu0, "education", "padhai", "qualification", "degree");
        a(fu0, "name", "naam");
        a(fu0, "skill", "skills", "hunar");
        d = fu0.b();
    }

    public static final void a(FU0 fu0, String str, String... strArr) {
        fu0.put(str, str);
        for (String str2 : strArr) {
            fu0.put(str2, str);
        }
    }

    public static String b(String str) {
        FU0 fu0 = d;
        String str2 = (String) fu0.get(str);
        if (str2 != null) {
            return str2;
        }
        String strE = e(str);
        String str3 = (String) fu0.get(strE);
        return str3 == null ? strE : str3;
    }

    public static boolean c(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() < 4 || str2.length() < 4) {
            return false;
        }
        if (AbstractC8011tn2.u(str, str2, false) || AbstractC8011tn2.u(str2, str, false)) {
            return true;
        }
        if (Math.abs(str.length() - str2.length()) > 1) {
            return false;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < str.length() && i2 < str2.length()) {
            if (str.charAt(i) != str2.charAt(i2)) {
                i3++;
                if (i3 > 1) {
                    return false;
                }
                if (str.length() > str2.length()) {
                    i++;
                } else {
                    if (str.length() >= str2.length()) {
                    }
                    i2++;
                }
            }
            i++;
            i2++;
        }
        return ((str2.length() - i2) + (str.length() - i)) + i3 <= 1;
    }

    public static ArrayList d(String str, Set set) {
        ArrayList arrayListF = f(str, set);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListF) {
            if (!AbstractC2894ag3.b((String) obj, "user")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static String e(String str) {
        if (str.length() != 0) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (('a' <= cCharAt && cCharAt < '{') || ('0' <= cCharAt && cCharAt < ':')) {
                }
            }
            String strR = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(str, "ph", "f", false), "w", "v", false), "z", "j", false), "ee", "i", false), "oo", "u", false), "aa", "a", false);
            StringBuilder sb = new StringBuilder(strR.length());
            int length = strR.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt2 = strR.charAt(i2);
                if (sb.length() == 0 || sb.charAt(sb.length() - 1) != cCharAt2) {
                    sb.append(cCharAt2);
                }
            }
            return sb.toString();
        }
        return str;
    }

    public static ArrayList f(String str, Set set) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : h(str)) {
            if (b.contains(str2) || set.contains(str2)) {
                arrayList.add("user");
            } else if (!c.contains(str2) && str2.length() >= 2) {
                arrayList.add(b(str2));
            }
        }
        return arrayList;
    }

    public static double g(Collection collection, Collection collection2) {
        int i;
        Set setT0 = AbstractC6552oM.t0(collection);
        Set setT1 = AbstractC6552oM.t0(collection2);
        if (setT0.isEmpty() || setT1.isEmpty()) {
            return 0.0d;
        }
        Set<String> set = setT0;
        boolean z = set instanceof Collection;
        int i2 = 0;
        if (z && set.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (String str : set) {
                Set set2 = setT1;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        if (c(str, (String) it.next())) {
                            i++;
                            if (i >= 0) {
                                break;
                            }
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
            }
        }
        Set<String> set3 = setT1;
        if (!(set3 instanceof Collection) || !set3.isEmpty()) {
            for (String str2 : set3) {
                if (!z || !set.isEmpty()) {
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (c(str2, (String) it2.next())) {
                            i2++;
                            if (i2 >= 0) {
                                break;
                            }
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
            }
        }
        double d2 = ((double) (i + i2)) / 2.0d;
        double size = ((double) (setT1.size() + setT0.size())) - d2;
        if (size <= 0.0d) {
            return 0.0d;
        }
        return d2 / size;
    }

    public static ArrayList h(String str) {
        List listH = a.h(0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
