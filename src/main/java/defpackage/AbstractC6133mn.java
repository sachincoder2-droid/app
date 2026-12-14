package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: mn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6133mn {
    public static final ArrayList A;
    public static final ArrayList B;
    public static final ArrayList C;
    public static final ArrayList D;
    public static final ArrayList E;
    public static final Set F;
    public static final ArrayList G;
    public static final ArrayList H;
    public static final ArrayList I;
    public static final ArrayList J;
    public static final Set K;
    public static final Map L;
    public static final ArrayList M;
    public static final ArrayList N;
    public static final Set O;
    public static final Map P;
    public static final Set Q;
    public static final Set R;
    public static final Set S;
    public static final Set T;
    public static final Set U;
    public static final Set V;
    public static final Set W;
    public static final Set X;
    public static final Set Y;
    public static final Set Z;
    public static final Set a0;
    public static final Set b0;
    public static final Set c0;
    public static final Set d0;
    public static final Set e0;
    public static final Set f0;
    public static final Set g0;
    public static final Set h0;
    public static final Set i0;
    public static final Set j0;
    public static final Set k0;
    public static final LinkedHashSet l0;
    public static final Set p;
    public static final Map q;
    public static final ArrayList r;
    public static final ArrayList s;
    public static final String t;
    public static final String u;
    public static final ArrayList v;
    public static final ArrayList w;
    public static final ArrayList x;
    public static final ArrayList y;
    public static final ArrayList z;
    public static final Set a = B52.i(2366, 2375, 2368, 2367);
    public static final Set b = B52.i('.', ',', '!', '?', ';', ':', 2404, 2405, 8230, '\n', 1567);
    public static final Set c = B52.i("lol", "lmao", "lmfao", "rofl");
    public static final Set d = B52.i("wink", "winks");
    public static final Set e = B52.i("problem", "problems", "tension", "worries", "worry", "doubt", "issue", "chinta");
    public static final Set f = B52.i("ha", "haa", "he", "hi", new String(new int[]{2361, 2366}, 0, 2), new String(new int[]{2361, 2375}, 0, 2));
    public static final Set g = B52.i("pata", "pta", new String(new int[]{2346, 2340, 2366}, 0, 3));
    public static final Set h = B52.i("kya", "kyaa", "kyaaa", "what", "whaat", new String(new int[]{2325, 2381, 2351, 2366}, 0, 4));
    public static final ArrayList i = AbstractC6552oM.c0(AbstractC6820pM.i(c("flying kiss", new int[]{2347, 2381, 2354, 2366, 2311, 2306, 2327}, new int[]{2325, 2367, 2360}), c("chumma", new int[]{2330, 2369, 2350, 2381, 2350, 2366}), c("umma", new int[]{2313, 2350, 2381, 2350, 2366})), k("flying kiss", "flyingkiss", "kiss", "kisses", "kissi", "umma", "ummah", "ummmah", "chumma", "chummi", "pucchi", "puchhi"));
    public static final ArrayList j = AbstractC6552oM.c0(AbstractC6820pM.i(c("jhappi", new int[]{2333, 2346, 2381, 2346, 2368}), c("gale lagao", new int[]{2327, 2354, 2375}, new int[]{2354, 2327, 2366, 2323})), k("hug", "hugs", "jhappi", "jhappiyan", "gale lagao", "gale laga lo", "gale lag jao", "gale lagaa lo", "gale lagalo"));
    public static final ArrayList k = AbstractC6552oM.c0(AbstractC6820pM.i(c("high five", new int[]{2361, 2366, 2312}, new int[]{2347, 2366, 2311, 2357}), c("taali de", new int[]{2340, 2366, 2354, 2368}, new int[]{2342, 2375}), c("taali do", new int[]{2340, 2366, 2354, 2368}, new int[]{2342, 2379})), k("high five", "high fives", "highfive", "high 5", "hi five", "hi 5", "hi fi", "hifi", "high fi", "taali de", "taali do", "de taali", "taali maar", "taali maaro", "tali de", "tali do", "taali dena"));
    public static final ArrayList l = AbstractC6552oM.c0(AbstractC6820pM.i(c("maaf", new int[]{2350, 2366, 2347}), c("maafi", new int[]{2350, 2366, 2347, 2368}), c("kaan pakad", new int[]{2325, 2366, 2344}, new int[]{2346, 2325, 2337})), k("maaf", "maafi", "maf karna", "maaf karna", "kaan pakad", "kaan pakadti", "kaan pakadta", "kaan pakadke", "kaan pakde", "my bad"));
    public static final Set m = B52.i("hear", "sunke", "sunkar", new String(new int[]{2360, 2369, 2344, 2325, 2375}, 0, 5));
    public static final String n = new String(new int[]{2360, 2377, 2352, 2368}, 0, 4);
    public static final String o = new String(new int[]{2360, 2379, 2352, 2368}, 0, 4);

    static {
        String str = new String(new int[]{2344, 2366, 2330}, 0, 3);
        String str2 = new String(new int[]{2344, 2366, 2330, 2370, 2306, 2327, 2368}, 0, 7);
        String str3 = new String(new int[]{2337, 2366, 2306, 2360}, 0, 4);
        p = B52.i("dance", "dancing", "naach", "naacho", "naachu", "naachungi", "naachenge", "naachna", "naachne", "nachu", "nachungi", "nachenge", "nachna", "nachne", "thumka", "thumke", str, str2, str3);
        q = PU0.g(new C5911ly1(str, "naach~"), new C5911ly1(str2, "naachungi~"), new C5911ly1(str3, "dance~"));
        r = k("party time", "party karte", "party karenge", "party karo", "party toh banti", "party to banti");
        s = AbstractC6552oM.c0(AbstractC6820pM.i(c("hey bhagwan", new int[]{2361, 2375}, new int[]{2349, 2327, 2357, 2366, 2344}), c("sir pakad", new int[]{2360, 2367, 2352}, new int[]{2346, 2325, 2337})), k("hey bhagwan", "he bhagwan", "hai bhagwan", "hay bhagwan", "oh god", "sir pakad", "sar pakad", "facepalm"));
        t = new String(new int[]{2313, 2347}, 0, 2);
        u = new String(new int[]{2313, 2347, 2381, 2347}, 0, 4);
        v = k("no idea", "who knows", "god knows", "kaun jaane", "kon jaane", "kaun jane", "bhagwan jaane");
        w = AbstractC6552oM.c0(AbstractC6820pM.i(c("pata nahi", new int[]{2346, 2340, 2366}, new int[]{2344, 2361, 2368, 2306}), c("nahi pata", new int[]{2344, 2361, 2368, 2306}, new int[]{2346, 2340, 2366}), c("kya pata", new int[]{2325, 2381, 2351, 2366}, new int[]{2346, 2340, 2366})), k("pata nahi", "pata nahin", "pta nahi", "pata nai", "nahi pata", "nahin pata", "kya pata", "kya pta", "idk", "dunno"));
        x = AbstractC6552oM.c0(Collections.singletonList(c("dil", new int[]{2342, 2367, 2354})), k("dil", "heart"));
        y = AbstractC6552oM.c0(AbstractC6820pM.i(c("love you", new int[]{2354, 2357}, new int[]{2351, 2370}), c("miss you", new int[]{2350, 2367, 2360}, new int[]{2351, 2370}), c("jaanu", new int[]{2332, 2366, 2344, 2370}), c("jaanu", new int[]{2332, 2366, 2344, 2369}), c("pyaar karti", new int[]{2346, 2381, 2351, 2366, 2352}, new int[]{2325, 2352, 2340, 2368})), k("love you", "love u", "luv you", "luv u", "lub you", "miss you", "miss u", "jaanu", "jaanuu", "janu", "pyaar karti", "pyar karti", "pyaar karta", "pyar karta"));
        z = AbstractC6552oM.c0(Collections.singletonList(c("baap re", new int[]{2348, 2366, 2346}, new int[]{2352, 2375})), k("omg", "omgg", "oh my god", "oh my gosh", "whoa", "woah", "baap re", "oh teri", "hai ram"));
        A = AbstractC6552oM.c0(AbstractC6820pM.i(c("sach mein", new int[]{2360, 2330}, new int[]{2350, 2375, 2306}), c("sach me", new int[]{2360, 2330}, new int[]{2350, 2375}), c("sachchi", new int[]{2360, 2330, 2381, 2330, 2368}), c("sachi", new int[]{2360, 2330, 2368})), k("sach me", "sach mein", "sach mai", "sach main", "sachi", "sachchi", "sacchi", "sachii", "really", "seriously"));
        B = AbstractC6552oM.c0(AbstractC6820pM.i(c("sharma gayi", new int[]{2358, 2352, 2381, 2350, 2366}, new int[]{2327, 2312}), c("sharma gayi", new int[]{2358, 2352, 2381, 2350, 2366}, new int[]{2327, 2351, 2368}), c("sharma gayi", new int[]{2358, 2352, 2350, 2366}, new int[]{2327, 2312}), c("sharam aa", new int[]{2358, 2352, 2381, 2350}, new int[]{2310})), k("sharma gayi", "sharma gai", "sharma gyi", "sharma rahi", "sharmaa gayi", "sharmaa rahi", "sharmati", "sharmaati", "sharmao", "sharmaao", "sharam aa", "sharam aati", "blush", "blushing", "blushes"));
        C = AbstractC6552oM.c0(AbstractC6820pM.i(c("please", new int[]{2346, 2381, 2354, 2368, 2332}), c("maan jao", new int[]{2350, 2366, 2344}, new int[]{2332, 2366, 2323})), k("maan jao", "maan jaao", "maan jaiye", "maan bhi jao", "man jao"));
        D = AbstractC6552oM.c0(AbstractC6820pM.i(c("wah", new int[]{2357, 2366, 2361}), c("mast", new int[]{2350, 2360, 2381, 2340}), c("zabardast", new int[]{2332, 2348, 2352, 2342, 2360, 2381, 2340}), c("shabaash", new int[]{2358, 2366, 2348, 2366, 2358}), c("kamaal", new int[]{2325, 2350, 2366, 2354})), k("wohoo", "woohoo", "wooho", "woo hoo", "hurray", "hooray", "hurrah", "mast", "zabardast", "jabardast", "zabardust", "shabaash", "shabash", "kamaal", "kya baat hai"));
        E = AbstractC6552oM.c0(Collections.singletonList(c("ho gaya", new int[]{2361, 2379}, new int[]{2327, 2351, 2366})), k("ho gaya", "ho gya", "hogaya", "hogya"));
        F = B52.i("kaam", "set", "done", "bas", "lo", "le", "sab", "ready", "save", "saved", "chalo", new String(new int[]{2325, 2366, 2350}, 0, 3), new String(new int[]{2360, 2375, 2335}, 0, 3), new String(new int[]{2354, 2379}, 0, 2), new String(new int[]{2348, 2360}, 0, 2));
        G = AbstractC6552oM.c0(AbstractC6820pM.i(c("namaste", new int[]{2344, 2350, 2360, 2381, 2340, 2375}), c("namaskar", new int[]{2344, 2350, 2360, 2381, 2325, 2366, 2352}), c("pranam", new int[]{2346, 2381, 2352, 2339, 2366, 2350})), k("namaste", "namastey", "namaskar", "namaskaar", "pranam", "pranaam"));
        H = AbstractC6552oM.c0(AbstractC6820pM.i(c("bye", new int[]{2348, 2366, 2351}), c("tata", new int[]{2335, 2366, 2335, 2366}), c("alvida", new int[]{2309, 2354, 2357, 2367, 2342, 2366})), k("tata", "ta ta", "alvida", "see you", "see ya"));
        I = AbstractC6552oM.c0(AbstractC6820pM.i(c("good night", new int[]{2327, 2369, 2337}, new int[]{2344, 2366, 2311, 2335}), c("so jao", new int[]{2360, 2379}, new int[]{2332, 2366, 2323}), c("shubh ratri", new int[]{2358, 2369, 2349}, new int[]{2352, 2366, 2340, 2381, 2352, 2367})), k("good night", "goodnight", "gud night", "gn", "shubh ratri", "so jao", "so jaao", "sojao", "so jaiye", "neend aa"));
        String str4 = new String(new int[]{2344, 2361, 2368, 2306}, 0, 4);
        String str5 = new String(new int[]{2344, 2361, 2368}, 0, 3);
        String str6 = new String(new int[]{2344, 2366}, 0, 2);
        J = AbstractC6552oM.c0(AbstractC6820pM.i(new C5865ln("na baba~", AbstractC6820pM.i(str6, new String(new int[]{2348, 2366, 2348, 2366}, 0, 4))), new C5865ln("nahi nahi~", AbstractC6820pM.i(str4, str4)), new C5865ln("bilkul nahi~", AbstractC6820pM.i(new String(new int[]{2348, 2367, 2354, 2381, 2325, 2369, 2354}, 0, 7), str4)), new C5865ln("bilkul nahi~", AbstractC6820pM.i(new String(new int[]{2348, 2367, 2354, 2325, 2369, 2354}, 0, 6), str4))), k("na baba", "naa baba", "no no", "na na", "naa naa", "nahi nahi", "nahin nahin", "bilkul nahi", "bilkul nahin", "bilkul bhi nahi", "no way", "kabhi nahi"));
        K = B52.i("nahi", "nahin", "nai", "nope", "no", "na", "naa", str4, str5, str6);
        L = PU0.g(new C5911ly1(str4, "nahi~"), new C5911ly1(str5, "nahi~"), new C5911ly1(str6, "na~"));
        M = AbstractC6552oM.c0(AbstractC6820pM.i(c("haan ji", new int[]{2361, 2366, 2306}, new int[]{2332, 2368}), c("haan", new int[]{2361, 2366, 2306}), c("haanji", new int[]{2361, 2366, 2306, 2332, 2368}), c("bilkul", new int[]{2348, 2367, 2354, 2381, 2325, 2369, 2354}), c("bilkul", new int[]{2348, 2367, 2354, 2325, 2369, 2354}), c("zaroor", new int[]{2332, 2352, 2370, 2352})), k("haan ji", "ji haan", "of course", "haan", "haa", "haanji", "hanji", "haanjii", "bilkul", "zaroor", "zarur", "jaroor", "jarur", "yes", "yeah", "yep", "yup", "sure", "ofcourse"));
        N = AbstractC6552oM.c0(AbstractC6820pM.i(c("love you", new int[]{2354, 2357}, new int[]{2351, 2370}), c("miss you", new int[]{2350, 2367, 2360}, new int[]{2351, 2370})), k("love you", "love u", "luv you", "luv u", "miss you", "miss u", "you are the best", "tum best ho", "aap best ho", "tu best hai", "jaanu"));
        String str7 = new String(new int[]{2325, 2381, 2351, 2370, 2335}, 0, 5);
        String str8 = new String(new int[]{2346, 2381, 2351, 2366, 2352, 2368}, 0, 6);
        String str9 = new String(new int[]{2360, 2369, 2306, 2342, 2352}, 0, 5);
        String str10 = new String(new int[]{2360, 2369, 2344, 2381, 2342, 2352}, 0, 6);
        String str11 = new String(new int[]{2326, 2370, 2348, 2360, 2370, 2352, 2340}, 0, 7);
        O = B52.i("cute", "cutie", "pyari", "pyaari", "piyari", "sundar", "khoobsurat", "khubsurat", "khubsoorat", "khoobsoorat", "beautiful", "pretty", "hot", "gorgeous", "lovely", "adorable", "sweet", "smart", str7, str8, str9, str10, str11);
        P = PU0.g(new C5911ly1(str7, "cute~"), new C5911ly1(str8, "pyari~"), new C5911ly1(str9, "sundar~"), new C5911ly1(str10, "sundar~"), new C5911ly1(str11, "khoobsurat~"));
        Q = B52.i("tum", "tu", "tumhari", "tumhara", "tumhe", "tumko", "aap", "aapki", "aapka", "you", "your", "youre", "ur", "u", "ho", "lagti", "maya", new String(new int[]{2340, 2369, 2350}, 0, 3), new String(new int[]{2340, 2370}, 0, 2), new String(new int[]{2310, 2346}, 0, 2), new String(new int[]{2361, 2379}, 0, 2));
        R = B52.i("nahi", "nahin", "nai", "not", "never", "dont", "don", "isnt", "isn", "aren", str4, str5);
        Set setI = B52.i(128514, 129315);
        S = setI;
        Set setI2 = B52.i(128516, 128513, 128518, 128517, 129325);
        T = setI2;
        Set setI3 = B52.i(128536, 128139, 128538, 128535, 128537);
        U = setI3;
        Set setI4 = B52.i(129303, 129730);
        V = setI4;
        Set setI5 = B52.i(10084, 128149, 128150, 128151, 128147, 128158, 128152, 129782);
        W = setI5;
        Set setSingleton = Collections.singleton(128525);
        X = setSingleton;
        Set setI6 = B52.i(129392, 9786, 128584, 128522, 128563);
        Y = setI6;
        Set setI7 = B52.i(128558, 128562, 128561, 128559, 129327);
        Z = setI7;
        Set setSingleton2 = Collections.singleton(129402);
        a0 = setSingleton2;
        Set setI8 = B52.i(127881, 129395, 128079);
        b0 = setI8;
        Set setI9 = B52.i(128077, 128076);
        c0 = setI9;
        Set setSingleton3 = Collections.singleton(9996);
        d0 = setSingleton3;
        Set setI10 = B52.i(128521, 128540);
        e0 = setI10;
        Set setI11 = B52.i(128564, 129393);
        f0 = setI11;
        Set setSingleton4 = Collections.singleton(128075);
        g0 = setSingleton4;
        Set setSingleton5 = Collections.singleton(128591);
        h0 = setSingleton5;
        Set setI12 = B52.i(128131, 128378);
        i0 = setI12;
        Set setSingleton6 = Collections.singleton(129318);
        j0 = setSingleton6;
        Set setSingleton7 = Collections.singleton(129335);
        k0 = setSingleton7;
        l0 = B52.g(B52.g(B52.g(B52.g(B52.g(B52.g(B52.g(B52.g(B52.g(B52.g(B52.g(B52.g(B52.g(B52.g(B52.g(B52.g(B52.g(B52.g(setI, setI2), setI3), setI4), setI5), setSingleton), setI6), setI7), setSingleton2), setI8), setI9), setSingleton3), setI10), setI11), setSingleton4), setSingleton5), setI12), setSingleton6), setSingleton7);
    }

    public static ArrayList a(String str) {
        int i2;
        Set set;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        loop0: while (true) {
            i2 = i3;
            while (true) {
                if (i3 >= str.length()) {
                    break loop0;
                }
                Character chValueOf = Character.valueOf(str.charAt(i3));
                set = b;
                if (set.contains(chValueOf)) {
                    break;
                }
                i3++;
            }
            while (i3 < str.length() && set.contains(Character.valueOf(str.charAt(i3)))) {
                i3++;
            }
            if (!AbstractC8011tn2.o(str.substring(i2, i3))) {
                arrayList.add(AbstractC9316yf3.o(i2, i3));
            }
        }
        if (i2 < str.length() && (!AbstractC8011tn2.o(str.substring(i2)))) {
            arrayList.add(AbstractC9316yf3.o(i2, str.length()));
        }
        return arrayList;
    }

    public static ArrayList b(String str) {
        ArrayList<ZB0> arrayListA = a(str);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListA, 10));
        for (ZB0 zb0 : arrayListA) {
            arrayList.add(str.substring(zb0.O, zb0.P + 1));
        }
        return arrayList;
    }

    public static C5865ln c(String str, int[]... iArr) {
        String strConcat = str.concat("~");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int[] iArr2 : iArr) {
            arrayList.add(new String(iArr2, 0, iArr2.length));
        }
        return new C5865ln(strConcat, arrayList);
    }

    public static C5329jn d(C8819wo2 c8819wo2, Set set, EnumC4259fn enumC4259fn, String str) {
        int i2 = -1;
        for (Map.Entry entry : ((Map) c8819wo2.e).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            int iIntValue2 = ((Number) entry.getValue()).intValue();
            if (set.contains(Integer.valueOf(iIntValue)) && (i2 < 0 || iIntValue2 < i2)) {
                i2 = iIntValue2;
            }
        }
        if (i2 < 0) {
            return null;
        }
        return new C5329jn(enumC4259fn, "emoji_".concat(str), i2);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x023e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0249  */
    /* JADX WARN: Code duplicated, block: B:162:0x02af  */
    /* JADX WARN: Code duplicated, block: B:287:0x0486  */
    /* JADX WARN: Code duplicated, block: B:399:0x0660  */
    /* JADX WARN: Code duplicated, block: B:520:0x022f A[SYNTHETIC] */
    public static C5329jn e(String str) {
        C5329jn c5329jnJ;
        C5329jn c5329jnJ2;
        Iterator it;
        int i2;
        int i3;
        String str2;
        C5329jn c5329jnC;
        C5329jn c5329jnJ3;
        C5329jn c5329jnJ4;
        C5329jn c5329jnJ5;
        C8819wo2 c8819wo2U = AbstractC6086mc3.u(str);
        List list = (List) c8819wo2U.c;
        if (list.isEmpty() && ((Map) c8819wo2U.e).keySet().isEmpty()) {
            return null;
        }
        C5329jn c5329jnD = d(c8819wo2U, U, EnumC4259fn.W, "kiss");
        if (c5329jnD == null) {
            Iterator it2 = list.iterator();
            int i4 = 0;
            loop0: while (true) {
                if (!it2.hasNext()) {
                    c5329jnD = j(c8819wo2U, i, EnumC4259fn.W);
                    break;
                }
                int i5 = i4 + 1;
                String str3 = (String) it2.next();
                String strV0 = AbstractC5868ln2.v0(str3, 'h');
                if (strV0.length() >= 3 && strV0.length() != str3.length() && strV0.charAt(0) == 'm') {
                    String strSubstring = strV0.substring(1);
                    if (AbstractC8011tn2.u(strSubstring, "wa", false) || AbstractC8011tn2.u(strSubstring, "ua", false)) {
                        String strSubstring2 = strSubstring.substring(1);
                        if (strSubstring2.length() > 0) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= strSubstring2.length()) {
                                    c5329jnD = c8819wo2U.c(EnumC4259fn.W, "mwah", i4);
                                    break loop0;
                                }
                                if (strSubstring2.charAt(i6) != 'a') {
                                    break;
                                }
                                i6++;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                i4 = i5;
            }
        }
        if (c5329jnD != null) {
            return c5329jnD;
        }
        C5329jn c5329jnH = h(c8819wo2U);
        if (c5329jnH != null) {
            return c5329jnH;
        }
        EnumC4259fn enumC4259fn = EnumC4259fn.X;
        C5329jn c5329jnD2 = d(c8819wo2U, V, enumC4259fn, "hug");
        C5329jn c5329jnJ6 = c5329jnD2 != null ? c5329jnD2 : j(c8819wo2U, j, enumC4259fn);
        if (c5329jnJ6 != null) {
            return c5329jnJ6;
        }
        C5329jn c5329jnJ7 = j(c8819wo2U, k, EnumC4259fn.j0);
        if (c5329jnJ7 != null) {
            return c5329jnJ7;
        }
        EnumC4259fn enumC4259fn2 = EnumC4259fn.V;
        C5329jn c5329jnD3 = d(c8819wo2U, X, enumC4259fn2, "love");
        C5329jn c5329jnJ8 = c5329jnD3 != null ? c5329jnD3 : j(c8819wo2U, y, enumC4259fn2);
        if (c5329jnJ8 != null) {
            return c5329jnJ8;
        }
        EnumC4259fn enumC4259fn3 = EnumC4259fn.Y;
        C5329jn c5329jnD4 = d(c8819wo2U, W, enumC4259fn3, "heart");
        C5329jn c5329jnJ9 = c5329jnD4 != null ? c5329jnD4 : j(c8819wo2U, x, enumC4259fn3);
        if (c5329jnJ9 != null) {
            return c5329jnJ9;
        }
        EnumC4259fn enumC4259fn4 = EnumC4259fn.U;
        C5329jn c5329jnD5 = d(c8819wo2U, Z, enumC4259fn4, "wow");
        boolean z2 = c8819wo2U.a;
        boolean z3 = c8819wo2U.b;
        if (c5329jnD5 == null) {
            c5329jnJ = j(c8819wo2U, z, enumC4259fn4);
            if (c5329jnJ == null) {
                Iterator it3 = list.iterator();
                int i7 = 0;
                loop26: while (true) {
                    if (!it3.hasNext()) {
                        if (!(!list.isEmpty()) || list.size() > 2 || !h.contains(AbstractC6552oM.I(list)) || AbstractC6552oM.B(g, AbstractC6552oM.L(1, list)) || (!z2 && (!z3 || list.size() != 1))) {
                            if ((z3 || (z2 && list.size() <= 3)) && (c5329jnJ = j(c8819wo2U, A, EnumC4259fn.U)) != null) {
                                break;
                            }
                            c5329jnJ = null;
                            break;
                        }
                        c5329jnJ = c8819wo2U.c(EnumC4259fn.U, "kya!", 0);
                        break;
                    }
                    int i8 = i7 + 1;
                    String str4 = (String) it3.next();
                    if (str4.length() >= 3 && AbstractC8011tn2.u(str4, "wo", false)) {
                        String strA = AbstractC5868ln2.A(2, str4);
                        int i9 = 0;
                        while (true) {
                            if (i9 >= strA.length()) {
                                c5329jnJ = c8819wo2U.c(EnumC4259fn.U, "wow", i7);
                                break loop26;
                            }
                            if (strA.charAt(i9) != 'w') {
                                break;
                            }
                            i9++;
                        }
                    }
                    i7 = i8;
                }
            }
        } else {
            c5329jnJ = c5329jnD5;
        }
        if (c5329jnJ != null) {
            return c5329jnJ;
        }
        C5329jn c5329jnD6 = d(c8819wo2U, Y, EnumC4259fn.T, "blush");
        if (c5329jnD6 == null) {
            Iterator it4 = list.iterator();
            int i10 = 0;
            loop2: while (true) {
                if (!it4.hasNext()) {
                    c5329jnD6 = j(c8819wo2U, B, EnumC4259fn.T);
                    break;
                }
                int i11 = i10 + 1;
                String str5 = (String) it4.next();
                if (str5.length() >= 2 && str5.charAt(0) == 'a') {
                    String strA2 = AbstractC5868ln2.A(1, str5);
                    int i12 = 0;
                    while (true) {
                        if (i12 >= strA2.length()) {
                            c5329jnD6 = c8819wo2U.c(EnumC4259fn.T, "aww", i10);
                            break loop2;
                        }
                        if (strA2.charAt(i12) != 'w') {
                            break;
                        }
                        i12++;
                    }
                }
                i10 = i11;
            }
        }
        if (c5329jnD6 != null) {
            return c5329jnD6;
        }
        int i13 = 5;
        if (list.isEmpty()) {
            c5329jnJ2 = j(c8819wo2U, l, EnumC4259fn.m0);
            if (c5329jnJ2 == null) {
                it = list.iterator();
                i2 = 0;
                while (true) {
                    if (it.hasNext()) {
                        i3 = i2 + 1;
                        str2 = (String) it.next();
                        if (AbstractC2894ag3.b(str2, "sry") && !AbstractC2894ag3.b(str2, "sowwy") && !AbstractC2894ag3.b(str2, n) && !AbstractC2894ag3.b(str2, o)) {
                            if (str2.length() >= i13 && AbstractC8011tn2.u(str2, "sorr", false)) {
                                String strA3 = AbstractC5868ln2.A(4, str2);
                                int i14 = 0;
                                while (true) {
                                    if (i14 < strA3.length()) {
                                        if (strA3.charAt(i14) == 'y') {
                                            i14++;
                                        }
                                    } else if (AbstractC8011tn2.l(str2, "y", false)) {
                                    }
                                }
                            }
                            i2 = i3;
                            i13 = 5;
                        }
                        if (AbstractC2894ag3.b(AbstractC6552oM.L(i3, list), "to")) {
                            c5329jnJ2 = c8819wo2U.c(EnumC4259fn.m0, "sorry", i2);
                        }
                    }
                    c5329jnJ2 = null;
                }
            }
        } else {
            Iterator it5 = list.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    c5329jnJ2 = j(c8819wo2U, l, EnumC4259fn.m0);
                    if (c5329jnJ2 == null) {
                        it = list.iterator();
                        i2 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i3 = i2 + 1;
                                str2 = (String) it.next();
                                if (AbstractC2894ag3.b(str2, "sry")) {
                                }
                                if (AbstractC2894ag3.b(AbstractC6552oM.L(i3, list), "to")) {
                                    c5329jnJ2 = c8819wo2U.c(EnumC4259fn.m0, "sorry", i2);
                                }
                            }
                            i2 = i3;
                            i13 = 5;
                        }
                    }
                } else if (m.contains((String) it5.next())) {
                }
                c5329jnJ2 = null;
            }
        }
        if (c5329jnJ2 != null) {
            return c5329jnJ2;
        }
        C5329jn c5329jnD7 = d(c8819wo2U, a0, EnumC4259fn.Z, "plead");
        if (c5329jnD7 == null) {
            Iterator it6 = list.iterator();
            int i15 = 0;
            while (true) {
                if (!it6.hasNext()) {
                    c5329jnD7 = j(c8819wo2U, C, EnumC4259fn.Z);
                    break;
                }
                int i16 = i15 + 1;
                String str6 = (String) it6.next();
                if (!i(str6, 'z') && !i(str6, 's')) {
                    if (AbstractC8011tn2.u(str6, "ple", false)) {
                        int i17 = 3;
                        while (i17 < str6.length() && str6.charAt(i17) == 'e') {
                            i17++;
                        }
                        while (i17 < str6.length() && str6.charAt(i17) == 'a') {
                            i17++;
                        }
                        int i18 = i17;
                        while (i18 < str6.length() && str6.charAt(i18) == 's') {
                            i18++;
                        }
                        if (i18 == i17) {
                            continue;
                        } else {
                            while (i18 < str6.length() && str6.charAt(i18) == 'e') {
                                i18++;
                            }
                            if (i18 == str6.length()) {
                            }
                        }
                    }
                    i15 = i16;
                }
                c5329jnD7 = c8819wo2U.c(EnumC4259fn.Z, "please", i15);
                break;
            }
        }
        if (c5329jnD7 != null) {
            return c5329jnD7;
        }
        C5329jn c5329jnD8 = d(c8819wo2U, i0, EnumC4259fn.n0, "dance");
        if (c5329jnD8 == null) {
            Iterator it7 = list.iterator();
            int i19 = 0;
            while (true) {
                if (!it7.hasNext()) {
                    c5329jnD8 = j(c8819wo2U, r, EnumC4259fn.n0);
                    if (c5329jnD8 != null) {
                        break;
                    }
                    if (z2 && !z3) {
                        Iterator it8 = list.iterator();
                        int i20 = 0;
                        while (true) {
                            if (!it8.hasNext()) {
                                c5329jnD8 = null;
                                break;
                            }
                            int i21 = i20 + 1;
                            if (AbstractC2894ag3.b((String) it8.next(), "party")) {
                                c5329jnD8 = c8819wo2U.c(EnumC4259fn.n0, "party!", i20);
                                break;
                            }
                            i20 = i21;
                        }
                    } else {
                        c5329jnD8 = null;
                        break;
                    }
                } else {
                    int i22 = i19 + 1;
                    String str7 = (String) it7.next();
                    if (p.contains(str7)) {
                        EnumC4259fn enumC4259fn5 = EnumC4259fn.n0;
                        String str8 = (String) q.get(str7);
                        if (str8 != null) {
                            str7 = str8;
                        }
                        c5329jnD8 = c8819wo2U.c(enumC4259fn5, str7, i19);
                        break;
                    }
                    i19 = i22;
                }
            }
        }
        if (c5329jnD8 != null) {
            return c5329jnD8;
        }
        C5329jn c5329jnD9 = d(c8819wo2U, b0, EnumC4259fn.d0, "party");
        if (c5329jnD9 == null) {
            Iterator it9 = list.iterator();
            int i23 = 0;
            loop12: while (true) {
                if (!it9.hasNext()) {
                    c5329jnD9 = j(c8819wo2U, D, EnumC4259fn.d0);
                    break;
                }
                int i24 = i23 + 1;
                String str9 = (String) it9.next();
                if (str9.length() >= 3 && str9.charAt(0) == 'y') {
                    int i25 = 1;
                    while (i25 < str9.length() && (str9.charAt(i25) == 'a' || str9.charAt(i25) == 'e')) {
                        i25++;
                    }
                    if (i25 != 1) {
                        int i26 = i25;
                        while (i26 < str9.length() && str9.charAt(i26) == 'y') {
                            i26++;
                        }
                        if (i26 > i25 && i26 == str9.length()) {
                            c5329jnD9 = c8819wo2U.c(EnumC4259fn.d0, "yay", i23);
                            break;
                        }
                    }
                }
                if (str9.length() >= 3 && ((str9.charAt(0) == 'w' || str9.charAt(0) == 'v') && AbstractC8011tn2.l(str9, "h", false))) {
                    String strSubstring3 = str9.substring(1, str9.length() - 1);
                    if (strSubstring3.length() > 0) {
                        int i27 = 0;
                        while (true) {
                            if (i27 >= strSubstring3.length()) {
                                c5329jnD9 = c8819wo2U.c(EnumC4259fn.d0, "wah", i23);
                                break loop12;
                            }
                            if (strSubstring3.charAt(i27) != 'a') {
                                break;
                            }
                            i27++;
                        }
                    }
                }
                i23 = i24;
            }
        }
        if (c5329jnD9 != null) {
            return c5329jnD9;
        }
        EnumC4259fn enumC4259fn6 = EnumC4259fn.g0;
        C5329jn c5329jnD10 = d(c8819wo2U, e0, enumC4259fn6, "wink");
        if (c5329jnD10 == null) {
            Iterator it10 = list.iterator();
            int i28 = 0;
            while (true) {
                if (!it10.hasNext()) {
                    i28 = -1;
                    break;
                }
                if (d.contains((String) it10.next())) {
                    break;
                }
                i28++;
            }
            C5329jn c5329jnC2 = i28 < 0 ? null : c8819wo2U.c(enumC4259fn6, (String) list.get(i28), i28);
            if (c5329jnC2 != null) {
                return c5329jnC2;
            }
            C5329jn c5329jnD11 = d(c8819wo2U, d0, EnumC4259fn.f0, "peace");
            if (c5329jnD11 != null) {
                return c5329jnD11;
            }
            EnumC4259fn enumC4259fn7 = EnumC4259fn.e0;
            C5329jn c5329jnD12 = d(c8819wo2U, c0, enumC4259fn7, "thumbs");
            if (c5329jnD12 != null) {
                c5329jnC = c5329jnD12;
            } else if (z3) {
                c5329jnC = null;
            } else {
                int iIndexOf = list.indexOf("done");
                if (iIndexOf >= 0) {
                    c5329jnC = c8819wo2U.c(enumC4259fn7, "done", iIndexOf);
                } else {
                    Iterator it11 = E.iterator();
                    while (true) {
                        if (it11.hasNext()) {
                            C5865ln c5865ln = (C5865ln) it11.next();
                            int iB = c8819wo2U.b(c5865ln.b);
                            if (iB >= 0 && (iB == 0 || F.contains(list.get(iB - 1)))) {
                                c5329jnC = c8819wo2U.c(EnumC4259fn.e0, c5865ln.a, iB);
                            }
                        } else {
                            c5329jnC = null;
                        }
                    }
                }
            }
            if (c5329jnC != null) {
                return c5329jnC;
            }
            EnumC4259fn enumC4259fn8 = EnumC4259fn.c0;
            C5329jn c5329jnD13 = d(c8819wo2U, h0, enumC4259fn8, "namaste");
            C5329jn c5329jnJ10 = c5329jnD13 != null ? c5329jnD13 : j(c8819wo2U, G, enumC4259fn8);
            if (c5329jnJ10 != null) {
                return c5329jnJ10;
            }
            C5329jn c5329jnD14 = d(c8819wo2U, g0, EnumC4259fn.i0, "wave");
            if (c5329jnD14 == null) {
                Iterator it12 = list.iterator();
                int i29 = 0;
                loop17: while (true) {
                    if (!it12.hasNext()) {
                        c5329jnD14 = j(c8819wo2U, H, EnumC4259fn.i0);
                        break;
                    }
                    int i30 = i29 + 1;
                    String strX = AbstractC5868ln2.X("good", (String) it12.next());
                    if (strX.length() >= 3 && AbstractC8011tn2.u(strX, "bye", false)) {
                        String strA4 = AbstractC5868ln2.A(3, strX);
                        int i31 = 0;
                        while (true) {
                            if (i31 >= strA4.length()) {
                                c5329jnD14 = c8819wo2U.c(EnumC4259fn.i0, "bye", i29);
                                break loop17;
                            }
                            if (strA4.charAt(i31) != 'e') {
                                break;
                            }
                            i31++;
                        }
                    }
                    i29 = i30;
                }
            }
            if (c5329jnD14 != null) {
                return c5329jnD14;
            }
            EnumC4259fn enumC4259fn9 = EnumC4259fn.h0;
            C5329jn c5329jnD15 = d(c8819wo2U, f0, enumC4259fn9, "sleep");
            C5329jn c5329jnJ11 = c5329jnD15 != null ? c5329jnD15 : j(c8819wo2U, I, enumC4259fn9);
            if (c5329jnJ11 != null) {
                return c5329jnJ11;
            }
            EnumC4259fn enumC4259fn10 = EnumC4259fn.l0;
            C5329jn c5329jnD16 = d(c8819wo2U, j0, enumC4259fn10, "facepalm");
            if (c5329jnD16 != null) {
                c5329jnJ3 = c5329jnD16;
            } else {
                c5329jnJ3 = j(c8819wo2U, s, enumC4259fn10);
                if (c5329jnJ3 == null) {
                    if (list.size() <= 3) {
                        Iterator it13 = list.iterator();
                        int i32 = 0;
                        while (true) {
                            if (it13.hasNext()) {
                                int i33 = i32 + 1;
                                String str10 = (String) it13.next();
                                if (!AbstractC2894ag3.b(str10, t) && !AbstractC2894ag3.b(str10, u)) {
                                    String strZ = AbstractC5868ln2.Z(str10, "o");
                                    if (strZ.length() >= 3 && strZ.charAt(0) == 'u') {
                                        String strA5 = AbstractC5868ln2.A(1, strZ);
                                        int i34 = 0;
                                        while (true) {
                                            if (i34 < strA5.length()) {
                                                if (strA5.charAt(i34) == 'f') {
                                                    i34++;
                                                }
                                            }
                                        }
                                    }
                                    i32 = i33;
                                }
                                c5329jnJ3 = c8819wo2U.c(EnumC4259fn.l0, "uff", i32);
                            } else {
                                c5329jnJ3 = null;
                            }
                        }
                    } else {
                        c5329jnJ3 = null;
                    }
                }
            }
            if (c5329jnJ3 != null) {
                return c5329jnJ3;
            }
            EnumC4259fn enumC4259fn11 = EnumC4259fn.k0;
            C5329jn c5329jnD17 = d(c8819wo2U, k0, enumC4259fn11, "shrug");
            if (c5329jnD17 == null && (c5329jnD17 = j(c8819wo2U, v, enumC4259fn11)) == null) {
                c5329jnJ4 = (list.size() > 5 || z3) ? null : j(c8819wo2U, w, enumC4259fn11);
            } else {
                c5329jnJ4 = c5329jnD17;
            }
            if (c5329jnJ4 != null) {
                return c5329jnJ4;
            }
            if (z3) {
                c5329jnJ5 = null;
            } else {
                ArrayList arrayList = J;
                EnumC4259fn enumC4259fn12 = EnumC4259fn.b0;
                c5329jnJ5 = j(c8819wo2U, arrayList, enumC4259fn12);
                if (c5329jnJ5 == null) {
                    String str11 = (String) AbstractC6552oM.K(list);
                    if (str11 != null && K.contains(str11) && list.size() <= 3 && !AbstractC6552oM.B(e, AbstractC6552oM.L(1, list))) {
                        String str12 = (String) L.get(str11);
                        if (str12 != null) {
                            str11 = str12;
                        }
                        c5329jnJ5 = c8819wo2U.c(enumC4259fn12, str11, 0);
                    } else {
                        c5329jnJ5 = null;
                    }
                }
            }
            if (c5329jnJ5 != null) {
                return c5329jnJ5;
            }
            if (z3 || list.isEmpty()) {
                c5329jnD10 = null;
            } else {
                Iterator it14 = M.iterator();
                while (true) {
                    if (it14.hasNext()) {
                        C5865ln c5865ln2 = (C5865ln) it14.next();
                        List list2 = c5865ln2.b;
                        if (list2.size() <= list.size()) {
                            Iterable iterableE = AbstractC6820pM.e(list2);
                            if (!(iterableE instanceof Collection) || !((Collection) iterableE).isEmpty()) {
                                YB0 it15 = iterableE.iterator();
                                while (true) {
                                    if (it15.Q) {
                                        int iA = it15.a();
                                        if (!AbstractC2894ag3.b(list.get(iA), list2.get(iA))) {
                                        }
                                    }
                                }
                            }
                            c5329jnD10 = c8819wo2U.c(EnumC4259fn.a0, c5865ln2.a, 0);
                        }
                    } else {
                        c5329jnD10 = null;
                    }
                }
            }
        }
        return c5329jnD10;
    }

    public static ArrayList f(String str) {
        List<ZB0> listSingletonList;
        ArrayList arrayList = new ArrayList();
        for (ZB0 zb0 : a(str)) {
            int i2 = zb0.O;
            int i3 = zb0.P + 1;
            if (((List) l(str.substring(i2, i3)).O).size() <= 12) {
                listSingletonList = Collections.singletonList(AbstractC9316yf3.o(i2, i3));
            } else {
                ArrayList arrayList2 = new ArrayList();
                boolean z2 = false;
                int i4 = 0;
                int i5 = i2;
                while (i2 < i3) {
                    boolean zJ = Qg3.j(str.charAt(i2));
                    if (!zJ && !z2 && (i4 = i4 + 1) > 12) {
                        arrayList2.add(AbstractC9316yf3.o(i5, i2));
                        i5 = i2;
                        i4 = 1;
                    }
                    z2 = !zJ;
                    i2++;
                }
                if (i5 < i3) {
                    arrayList2.add(AbstractC9316yf3.o(i5, i3));
                }
                listSingletonList = arrayList2;
            }
            for (ZB0 zb1 : listSingletonList) {
                C5329jn c5329jnE = e(str.substring(zb1.O, zb1.P + 1));
                if (c5329jnE != null) {
                    arrayList.add(new C5329jn(c5329jnE.a, c5329jnE.b, zb1.O + c5329jnE.c));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:58:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[LOOP:3: B:37:0x008b->B:63:?, LOOP_END, SYNTHETIC] */
    public static C5329jn g(String str) {
        C5329jn c5329jn;
        C5329jn c5329jnJ;
        Iterator it;
        Object next;
        String str2;
        Iterator it2;
        String str3;
        Iterator it3 = b(str).iterator();
        while (true) {
            c5329jn = null;
            if (!it3.hasNext()) {
                break;
            }
            C8819wo2 c8819wo2U = AbstractC6086mc3.u((String) it3.next());
            List list = (List) c8819wo2U.c;
            if (!list.isEmpty()) {
                C5329jn c5329jnH = h(c8819wo2U);
                if (c5329jnH != null) {
                    return new C5329jn(EnumC4259fn.S, c5329jnH.b, 0);
                }
                if (list.isEmpty()) {
                    c5329jnJ = j(c8819wo2U, N, EnumC4259fn.T);
                    if (c5329jnJ != null) {
                        c5329jn = c5329jnJ;
                    } else {
                        it = list.iterator();
                        do {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!O.contains((String) next));
                        str2 = (String) next;
                        if (str2 != null && !list.isEmpty()) {
                            it2 = list.iterator();
                            while (it2.hasNext()) {
                                if (Q.contains((String) it2.next())) {
                                    EnumC4259fn enumC4259fn = EnumC4259fn.T;
                                    str3 = (String) P.get(str2);
                                    if (str3 != null) {
                                        str2 = str3;
                                    }
                                    c5329jn = new C5329jn(enumC4259fn, str2, 0);
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    Iterator it4 = list.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (R.contains((String) it4.next())) {
                            }
                        } else {
                            c5329jnJ = j(c8819wo2U, N, EnumC4259fn.T);
                            if (c5329jnJ != null) {
                                c5329jn = c5329jnJ;
                            } else {
                                it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                } while (!O.contains((String) next));
                                str2 = (String) next;
                                if (str2 != null) {
                                    it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        if (Q.contains((String) it2.next())) {
                                            EnumC4259fn enumC4259fn2 = EnumC4259fn.T;
                                            str3 = (String) P.get(str2);
                                            if (str3 != null) {
                                                str2 = str3;
                                            }
                                            c5329jn = new C5329jn(enumC4259fn2, str2, 0);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (c5329jn != null) {
                    break;
                }
            }
        }
        return c5329jn;
    }

    public static C5329jn h(C8819wo2 c8819wo2) {
        C5597kn c5597kn;
        EnumC4259fn enumC4259fn;
        String str;
        C5329jn c5329jnD = d(c8819wo2, S, EnumC4259fn.R, "laugh");
        if (c5329jnD != null) {
            return c5329jnD;
        }
        C5329jn c5329jnD2 = d(c8819wo2, T, EnumC4259fn.S, "giggle");
        if (c5329jnD2 != null) {
            return c5329jnD2;
        }
        List<String> list = (List) c8819wo2.c;
        int i2 = 0;
        for (String strB : list) {
            int i3 = i2 + 1;
            if (c.contains(strB)) {
                return c8819wo2.c(EnumC4259fn.R, strB, i2);
            }
            char c2 = 'h';
            String strV0 = AbstractC5868ln2.v0(strB, 'h');
            if (strV0.length() >= 4) {
                int i4 = 0;
                int i5 = 0;
                boolean z2 = true;
                while (true) {
                    if (i4 >= strV0.length()) {
                        if (i5 >= 2) {
                            c5597kn = new C5597kn(z2 && i5 >= 3, false);
                            break;
                        }
                        break;
                    }
                    if (strV0.charAt(i4) == c2) {
                        int i6 = i4 + 1;
                        int i7 = i6;
                        while (i7 < strV0.length() && AbstractC5868ln2.y("aei", strV0.charAt(i7))) {
                            if (strV0.charAt(i7) != 'a') {
                                z2 = false;
                            }
                            i7++;
                        }
                        if (i7 != i6) {
                            i5++;
                            i4 = i7;
                            c2 = 'h';
                        }
                    }
                    c5597kn = null;
                    break;
                }
            }
            c5597kn = null;
            break;
            if (c5597kn == null) {
                if (AbstractC5868ln2.C(strB, (char) 2361)) {
                    strB = AbstractC5868ln2.B(1, strB);
                }
                if (strB.length() >= 4 && strB.length() % 2 == 0) {
                    int i8 = 0;
                    boolean z3 = true;
                    while (true) {
                        if (i8 >= strB.length()) {
                            c5597kn = new C5597kn(z3 && strB.length() / 2 >= 3, false);
                            break;
                        }
                        if (strB.charAt(i8) == 2361) {
                            char cCharAt = strB.charAt(i8 + 1);
                            if (a.contains(Character.valueOf(cCharAt))) {
                                if (cCharAt != 2366) {
                                    z3 = false;
                                }
                                i8 += 2;
                            }
                        }
                        c5597kn = null;
                        break;
                    }
                }
                c5597kn = null;
                break;
            }
            if (c5597kn != null) {
                if (c5597kn.a) {
                    enumC4259fn = EnumC4259fn.R;
                    str = "hahaha";
                } else {
                    enumC4259fn = EnumC4259fn.S;
                    str = "haha";
                }
                return c8819wo2.c(enumC4259fn, str, i2);
            }
            i2 = i3;
        }
        Iterator it = list.iterator();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (it.hasNext()) {
            int i13 = i10 + 1;
            i12 = f.contains((String) it.next()) ? i12 + 1 : 0;
            if (i12 > i9) {
                i11 = (i10 - i12) + 1;
                i9 = i12;
            }
            i10 = i13;
        }
        if (i9 >= 3) {
            return c8819wo2.c(EnumC4259fn.R, "ha ha ha", i11);
        }
        if (i9 == 2) {
            return c8819wo2.c(EnumC4259fn.S, "ha ha", i11);
        }
        return null;
    }

    public static boolean i(String str, char c2) {
        if (str.length() <= 2 || !AbstractC8011tn2.u(str, "pl", false)) {
            return false;
        }
        String strA = AbstractC5868ln2.A(2, str);
        for (int i2 = 0; i2 < strA.length(); i2++) {
            if (strA.charAt(i2) != c2) {
                return false;
            }
        }
        return true;
    }

    public static C5329jn j(C8819wo2 c8819wo2, List list, EnumC4259fn enumC4259fn) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C5865ln c5865ln = (C5865ln) it.next();
            int iB = c8819wo2.b(c5865ln.b);
            if (iB >= 0) {
                return c8819wo2.c(enumC4259fn, c5865ln.a, iB);
            }
        }
        return null;
    }

    public static ArrayList k(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(new C5865ln(str, AbstractC5868ln2.d0(str, new char[]{' '}, 0, 6)));
        }
        return arrayList;
    }

    public static C5911ly1 l(String str) {
        int type;
        String strNormalize = Normalizer.normalize(str.toLowerCase(Locale.ROOT), Normalizer.Form.NFD);
        StringBuilder sb = new StringBuilder(strNormalize.length());
        int length = strNormalize.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strNormalize.charAt(i2);
            if (cCharAt != 2364 && cCharAt != 8205 && cCharAt != 8204) {
                if (cCharAt == 2305) {
                    sb.append((char) 2306);
                } else {
                    sb.append(cCharAt);
                }
            }
        }
        String string = sb.toString();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        int iCharCount = 0;
        int i3 = 0;
        while (iCharCount < string.length()) {
            int iCodePointAt = string.codePointAt(iCharCount);
            if (Character.isLetterOrDigit(iCodePointAt) || (type = Character.getType(iCodePointAt)) == 6 || type == 7 || type == 8) {
                if (sb2.length() == 0) {
                    i3 = iCharCount;
                }
                sb2.appendCodePoint(iCodePointAt);
            } else if (sb2.length() > 0) {
                arrayList.add(sb2.toString());
                arrayList2.add(Integer.valueOf(i3));
                sb2.setLength(0);
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        if (sb2.length() > 0) {
            arrayList.add(sb2.toString());
            arrayList2.add(Integer.valueOf(i3));
        }
        boolean z2 = string.length() == str.length();
        int size = arrayList2.size();
        int[] iArr = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            int iIntValue = ((Number) arrayList2.get(i4)).intValue();
            if (!z2 && string.length() != 0) {
                iIntValue = AbstractC9316yf3.i((int) ((((long) iIntValue) * ((long) str.length())) / ((long) string.length())), 0, str.length());
            }
            iArr[i4] = iIntValue;
        }
        return new C5911ly1(arrayList, iArr);
    }
}
