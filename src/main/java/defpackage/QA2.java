package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class QA2 {
    public static final Map a = PU0.g(new C5911ly1((char) 2325, "k"), new C5911ly1((char) 2326, "kh"), new C5911ly1((char) 2327, "g"), new C5911ly1((char) 2328, "gh"), new C5911ly1((char) 2329, "n"), new C5911ly1((char) 2330, "ch"), new C5911ly1((char) 2331, "chh"), new C5911ly1((char) 2332, "j"), new C5911ly1((char) 2333, "jh"), new C5911ly1((char) 2334, "n"), new C5911ly1((char) 2335, "t"), new C5911ly1((char) 2336, "th"), new C5911ly1((char) 2337, "d"), new C5911ly1((char) 2338, "dh"), new C5911ly1((char) 2339, "n"), new C5911ly1((char) 2340, "t"), new C5911ly1((char) 2341, "th"), new C5911ly1((char) 2342, "d"), new C5911ly1((char) 2343, "dh"), new C5911ly1((char) 2344, "n"), new C5911ly1((char) 2346, "p"), new C5911ly1((char) 2347, "ph"), new C5911ly1((char) 2348, "b"), new C5911ly1((char) 2349, "bh"), new C5911ly1((char) 2350, "m"), new C5911ly1((char) 2351, "y"), new C5911ly1((char) 2352, "r"), new C5911ly1((char) 2354, "l"), new C5911ly1((char) 2355, "l"), new C5911ly1((char) 2357, "v"), new C5911ly1((char) 2358, "sh"), new C5911ly1((char) 2359, "sh"), new C5911ly1((char) 2360, "s"), new C5911ly1((char) 2361, "h"), new C5911ly1((char) 2353, "r"), new C5911ly1((char) 2345, "n"));
    public static final Map b = PU0.g(new C5911ly1((char) 2325, "k"), new C5911ly1((char) 2326, "kh"), new C5911ly1((char) 2327, "g"), new C5911ly1((char) 2332, "z"), new C5911ly1((char) 2337, "d"), new C5911ly1((char) 2338, "dh"), new C5911ly1((char) 2347, "f"), new C5911ly1((char) 2351, "y"));
    public static final Map c = PU0.g(new C5911ly1((char) 2309, "a"), new C5911ly1((char) 2310, "aa"), new C5911ly1((char) 2311, "i"), new C5911ly1((char) 2312, "ee"), new C5911ly1((char) 2313, "u"), new C5911ly1((char) 2314, "oo"), new C5911ly1((char) 2315, "ri"), new C5911ly1((char) 2319, "e"), new C5911ly1((char) 2320, "ai"), new C5911ly1((char) 2323, "o"), new C5911ly1((char) 2324, "au"), new C5911ly1((char) 2321, "o"), new C5911ly1((char) 2317, "e"), new C5911ly1((char) 2318, "e"), new C5911ly1((char) 2322, "o"));
    public static final Map d = PU0.g(new C5911ly1((char) 2366, "aa"), new C5911ly1((char) 2367, "i"), new C5911ly1((char) 2368, "ee"), new C5911ly1((char) 2369, "u"), new C5911ly1((char) 2370, "oo"), new C5911ly1((char) 2371, "ri"), new C5911ly1((char) 2375, "e"), new C5911ly1((char) 2376, "ai"), new C5911ly1((char) 2379, "o"), new C5911ly1((char) 2380, "au"), new C5911ly1((char) 2377, "o"), new C5911ly1((char) 2373, "e"), new C5911ly1((char) 2374, "e"), new C5911ly1((char) 2378, "o"));
    public static final Map e = PU0.g(new C5911ly1("bday", "birthday"), new C5911ly1("bdy", "birthday"), new C5911ly1("hbd", "birthday"), new C5911ly1("brthday", "birthday"), new C5911ly1("bithday", "birthday"), new C5911ly1("nmbr", "number"), new C5911ly1("numbr", "number"), new C5911ly1("nbr", "number"), new C5911ly1("num", "number"), new C5911ly1("no.", "number"), new C5911ly1("pls", "please"), new C5911ly1("plz", "please"), new C5911ly1("msg", "message"), new C5911ly1("addr", "address"), new C5911ly1("tym", "time"), new C5911ly1("kl", "kal"), new C5911ly1("kb", "kab"), new C5911ly1("nhi", "nahi"), new C5911ly1("nahin", "nahi"), new C5911ly1("nai", "nahi"), new C5911ly1("h", "hai"), new C5911ly1("he", "hai"), new C5911ly1("hain", "hai"), new C5911ly1("hy", "hai"), new C5911ly1("kya", "kya"), new C5911ly1("kia", "kya"), new C5911ly1("ky", "kya"), new C5911ly1("frnd", "friend"), new C5911ly1("dost", "dost"), new C5911ly1("bro", "bro"), new C5911ly1("sis", "sister"), new C5911ly1("bhaiya", "bhai"), new C5911ly1("bhaiyya", "bhai"), new C5911ly1("bhayia", "bhai"), new C5911ly1("mein", "me"), new C5911ly1("main", "mai"), new C5911ly1("mujhe", "mujhe"), new C5911ly1("muje", "mujhe"), new C5911ly1("mko", "mujhe"), new C5911ly1("tmhe", "tumhe"), new C5911ly1("abi", "abhi"), new C5911ly1("bht", "bahut"), new C5911ly1("bohot", "bahut"), new C5911ly1("bhot", "bahut"), new C5911ly1("bahot", "bahut"), new C5911ly1("kese", "kaise"), new C5911ly1("kaise", "kaise"), new C5911ly1("kitna", "kitna"), new C5911ly1("ktna", "kitna"), new C5911ly1("kidhar", "kahan"), new C5911ly1("kaha", "kahan"), new C5911ly1("thik", "theek"), new C5911ly1("thk", "theek"), new C5911ly1("tik", "theek"), new C5911ly1("ok", "ok"), new C5911ly1("okk", "ok"));
    public static final HashSet f;

    static {
        ArrayList arrayListC0 = AbstractC6552oM.c0(AbstractC5868ln2.d0("आप इस उनका उस उसका उसकी एक और कब कर करना करो कहाँ कहां का कि की कुछ के कैसे को कोई कौन क्या गई गए गया जो तुम तो था थी थे नहीं ने पर बता बताओ भी मुझे मे में मेरा मेरी मेरे मैं यह याद ये रहा रही रहे लिए वह वाला वाली वाले वो सब से हम हाँ हां ही है हैं", new char[]{' '}, 0, 6), AbstractC5868ln2.d0("aap about all and any are aur baare baat bata batao been being bhi bhool bhoolo bhula bhulo but can could delete did does for forget from gaya gayi haan had hai hain has hata hatao have her here hi his ho hoon how hu hum hun into its ka kab kaha kahan kaise kar karna karo kaun ke ki ko koi kuch kya kyu kyun main me mein mera mere meri na nahi ne nikalo not our over par pe raha rahe rahi remove sab se should tera tere teri tha than that the their then there thi this to toh tum unka uska uski wala wale wali walo was what when where who why will with wo woh would yaad ye yeh you your", new char[]{' '}, 0, 6));
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListC0, 10));
        Iterator it = arrayListC0.iterator();
        while (it.hasNext()) {
            arrayList.add(b(e((String) it.next())));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        f = AbstractC6552oM.o0(arrayList2);
    }

    public static String a(String str) {
        if (str.length() < 2) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (sb.length() == 0 || sb.charAt(sb.length() - 1) != cCharAt) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static String b(String str) {
        int i;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        String str2 = (String) e.get(lowerCase);
        if (str2 != null) {
            lowerCase = str2;
        }
        StringBuilder sb = new StringBuilder(lowerCase.length());
        int length = lowerCase.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = lowerCase.charAt(i2);
            if (('a' <= cCharAt && cCharAt < '{') || ('0' <= cCharAt && cCharAt < ':')) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (string.length() == 0) {
            return "";
        }
        if (c(string)) {
            return string;
        }
        String strR = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(string, "cch", "ch", false), "iye", "ie", false), "ph", "f", false), "w", "v", false), "z", "j", false), "q", "k", false), "ck", "k", false), "x", "ks", false), "chh", "C", false), "ch", "C", false);
        StringBuilder sb2 = new StringBuilder(strR.length());
        int length2 = strR.length();
        for (int i3 = 0; i3 < length2; i3++) {
            char cCharAt2 = strR.charAt(i3);
            if (cCharAt2 == 'c' && (i = i3 + 1) < strR.length() && (strR.charAt(i) == 'e' || strR.charAt(i) == 'i' || strR.charAt(i) == 'y')) {
                sb2.append('s');
            } else {
                sb2.append(cCharAt2);
            }
        }
        String strR2 = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(sb2.toString(), "c", "k", false), "sh", "s", false), "ee", "i", false), "ii", "i", false), "oo", "u", false), "uu", "u", false), "aa", "a", false);
        if (strR2.length() >= 2 && strR2.charAt(strR2.length() - 1) == 'y') {
            char cCharAt3 = strR2.charAt(strR2.length() - 2);
            if (!d(cCharAt3) && cCharAt3 != 'C') {
                strR2 = strR2.substring(0, strR2.length() - 1).concat("i");
            }
        }
        return AbstractC8011tn2.r(a(strR2), "C", "ch", false);
    }

    public static boolean c(String str) {
        if (str.length() <= 0) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ('0' > cCharAt || cCharAt >= ':') {
                return false;
            }
        }
        return true;
    }

    public static boolean d(char c2) {
        return c2 == 'a' || c2 == 'e' || c2 == 'i' || c2 == 'o' || c2 == 'u';
    }

    /* JADX WARN: Code duplicated, block: B:155:0x004b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00db  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x0101  */
    /* JADX WARN: Code duplicated, block: B:62:0x0106  */
    /* JADX WARN: Code duplicated, block: B:66:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x011b -> B:31:0x0094). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0129 -> B:31:0x0094). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0130 -> B:31:0x0094). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0132 -> B:31:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.String e(java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.QA2.e(java.lang.String):java.lang.String");
    }

    public static String f(String str) {
        if (str.length() == 0 || c(str)) {
            return "";
        }
        String strSubstring = str.substring(1);
        if (AbstractC5868ln2.C(strSubstring, 'y')) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        StringBuilder sb = new StringBuilder(str.length());
        sb.append(str.charAt(0));
        int length = strSubstring.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strSubstring.charAt(i);
            if (!d(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return a(sb.toString());
    }

    public static ArrayList g(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int iCharCount = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = str.codePointAt(iCharCount);
            switch (Character.getType(iCodePointAt)) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    sb.appendCodePoint(iCodePointAt);
                    break;
                default:
                    if (sb.length() > 0) {
                        AbstractC3708dj.q(sb, arrayList, 0);
                    }
                    break;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static ArrayList h(String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = g(e(str).toLowerCase(Locale.ROOT)).iterator();
        while (it.hasNext()) {
            String strB = b((String) it.next());
            if (strB.length() != 0 && !f.contains(strB)) {
                if (strB.length() >= 2 || c(strB)) {
                    arrayList.add(strB);
                }
                String strF = f(strB);
                if (strF.length() >= 2) {
                    arrayList.add("#".concat(strF));
                }
            }
        }
        return arrayList;
    }
}
