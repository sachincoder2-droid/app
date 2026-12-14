package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: wC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8658wC2 {
    public static final Set a = B52.i("find_tool", "run_tool", "go_to_sleep");
    public static final Set b = B52.i("call", "calls", "result", "results", "response");
    public static final Set c = B52.i("tool", "tools", "function", "functions", "brief", "api", "nudge", "toolcall", "json", "schema", "parameter", "parameters", "argument", "arguments");
    public static final Set d = B52.i("is", "wants", "wanted", "said", "says", "asked", "asks", "has", "seems", "just", "needs", "isn't", "doesn't");
    public static final Set e = B52.i("leaving", "going", "asking", "saying", "done", "gone", "trying", "looking");
    public static final List f = AbstractC6820pM.i(AbstractC6820pM.i("i", "am", "going", "to"), AbstractC6820pM.i("i'm", "going", "to"), AbstractC6820pM.i("i", "need", "to"), AbstractC6820pM.i("i", "have", "to"), AbstractC6820pM.i("i'd", "better"), AbstractC6820pM.i("i'm", "gonna"), AbstractC6820pM.i("i", "will"), AbstractC6820pM.i("i", "should"), AbstractC6820pM.i("i", "must"), AbstractC6820pM.i("let", "me"), Collections.singletonList("i'll"));
    public static final Set g = B52.i("check", "verify", "use", "run", "invoke", "trigger", "fetch", "query", "search", "look", "grab", "pull", "read", "open", "execute", "find");
    public static final Set h = B52.i("you", "u", "on", "in", "up");
    public static final Set i = B52.i("the", "a", "an", "is", "are", "was", "were", "be", "been", "am", "i", "i'm", "i'll", "i've", "i'd", "you", "your", "you're", "it", "it's", "this", "that", "to", "of", "for", "with", "and", "or", "but", "let", "me", "my", "will", "would", "should", "can", "could", "need", "have", "has", "does", "did", "not", "don't", "can't", "now", "first", "then", "he", "she", "he's", "she's", "they", "we", "what", "how", "why", "when", "where", "on", "in", "at", "from", "just", "going", "gonna", "want", "wants", "get", "user", "so");
    public static final Set j = B52.i("hai", "hain", "hu", "hoon", "hun", "ho", "hoga", "hogi", "hoge", "tha", "thi", "raha", "rahi", "rahe", "rha", "rhi", "gaya", "gayi", "gaye", "diya", "liya", "kiya", "kiye", "kar", "karo", "karti", "karta", "karte", "karna", "karni", "karungi", "karunga", "karenge", "kardo", "kardi", "kya", "kyu", "kyun", "kyon", "nahi", "nahin", "nhi", "mat", "ka", "ki", "ke", "ko", "se", "mein", "mujhe", "mujhse", "mera", "meri", "mere", "tum", "tu", "tumhe", "tumhara", "tumhari", "tumse", "tujhe", "tera", "teri", "aap", "aapka", "aapki", "aapko", "hame", "humko", "humein", "abhi", "bas", "chalo", "chal", "accha", "acha", "achha", "achcha", "theek", "thik", "jaan", "yaar", "ek", "bhi", "toh", "phir", "kal", "aaj", "baat", "bolo", "bol", "bola", "boli", "bata", "batao", "bataya", "dekho", "dekh", "dekha", "dekhti", "dekhta", "suno", "jao", "ja", "jaa", "jaana", "wala", "wali", "wale", "kuch", "kaise", "kaisa", "kaisi", "kab", "kahan", "kaha", "kidhar", "idhar", "udhar", "yahan", "wahan", "haan", "arre", "arey", "arrey", "bilkul", "zaroor", "pakka", "sach", "sahi", "galat", "matlab", "lekin", "aur", "jab", "agar", "kyunki", "isliye", "waise", "vaise", "sab", "koi", "kisi", "kaun", "kitna", "kitni", "hota", "hoti", "hote", "apna", "apni", "apne", "bahut", "bohot", "thoda", "thodi", "jaldi", "pehle", "baad", "khol", "kholti", "kholta", "khul", "chahiye", "chahte", "chahti", "milte", "milenge", "pyaar", "pyar", "dil", "neend", "zara", "ruko", "ruk", "na", "ji", "ab", "par", "wo", "woh", "ye", "yeh", "isko", "usko", "iska", "uska", "kaam", "dhyan", "rakhna", "khana", "sona", "aana", "aaja", "aao", "beta", "babu", "jaanu", "samjha", "samjhi", "pe", "laga", "lagao", "lagado", "lagati", "lagaun", "baje", "wahi", "yahi", "kitne", "uthna", "chhe", "uth");

    public static final boolean a(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (2304 <= cCharAt && cCharAt < 3584) {
                return true;
            }
        }
        ArrayList arrayListD = d(str);
        if (arrayListD.isEmpty()) {
            return false;
        }
        Iterator it = arrayListD.iterator();
        while (it.hasNext()) {
            if (j.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(String str, ArrayList arrayList) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (2304 <= cCharAt && cCharAt < 3584) {
                return false;
            }
        }
        if (arrayList.size() < 3) {
            return false;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (j.contains((String) it.next())) {
                    return false;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (i.contains((String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static int c(int i2, CharSequence charSequence) {
        while (i2 < charSequence.length() && Qg3.j(charSequence.charAt(i2))) {
            i2++;
        }
        return i2;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            char lowerCase = (cCharAt == 8217 || cCharAt == 8216) ? '\'' : Character.toLowerCase(cCharAt);
            if (('a' > lowerCase || lowerCase >= '{') && (('0' > lowerCase || lowerCase >= ':') && lowerCase != '_' && (lowerCase != '\'' || sb.length() <= 0))) {
                e(sb, arrayList);
            } else {
                sb.append(lowerCase);
            }
        }
        e(sb, arrayList);
        return arrayList;
    }

    public static final void e(StringBuilder sb, ArrayList arrayList) {
        if (sb.length() > 0) {
            String strT0 = AbstractC5868ln2.t0(sb.toString(), '\'');
            if (strT0.length() > 0) {
                arrayList.add(strT0);
            }
            sb.setLength(0);
        }
    }
}
