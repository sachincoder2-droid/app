package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: Iq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0900Iq1 {
    public static final List a;
    public static final Set b;
    public static final Map c;
    public static final Set d;
    public static final Set e;
    public static final Map f;
    public static final Set g;
    public static final Set h;
    public static final Set i;
    public static final Set j;
    public static final Set k;
    public static final Set l;
    public static final Set m;
    public static final Set n;
    public static final Set o;
    public static final Set p;
    public static final Set q;

    static {
        Boolean bool = Boolean.FALSE;
        C5911ly1 c5911ly1 = new C5911ly1("oongaa", bool);
        C5911ly1 c5911ly2 = new C5911ly1("ungaa", bool);
        C5911ly1 c5911ly3 = new C5911ly1("oonga", bool);
        C5911ly1 c5911ly4 = new C5911ly1("unga", bool);
        Boolean bool2 = Boolean.TRUE;
        a = AbstractC6820pM.i(c5911ly1, c5911ly2, c5911ly3, c5911ly4, new C5911ly1("oongi", bool2), new C5911ly1("ungi", bool2));
        b = B52.i("hun", "hoon", "hu", "hoo", "huun");
        c = PU0.g(new C5911ly1("maine", new C5911ly1("{N} ne", "unhone")), new C5911ly1("mujhe", new C5911ly1("{N} ko", "unhe")), new C5911ly1("mujhko", new C5911ly1("{N} ko", "unhe")), new C5911ly1("mujko", new C5911ly1("{N} ko", "unhe")), new C5911ly1("meko", new C5911ly1("{N} ko", "unhe")), new C5911ly1("mereko", new C5911ly1("{N} ko", "unhe")), new C5911ly1("merko", new C5911ly1("{N} ko", "unhe")), new C5911ly1("mujhse", new C5911ly1("{N} se", "unse")), new C5911ly1("mujhpe", new C5911ly1("{N} pe", "un pe")), new C5911ly1("mujhpar", new C5911ly1("{N} par", "un par")), new C5911ly1("mujh", new C5911ly1("{N}", "un")), new C5911ly1("mera", new C5911ly1("{N} ka", "unka")), new C5911ly1("meri", new C5911ly1("{N} ki", "unki")), new C5911ly1("mere", new C5911ly1("{N} ke", "unke")));
        d = B52.i("i", "i'm", "i'll", "i've", "i'd", "my", "mine", "myself");
        e = B52.i("can", "can't", "cannot", "could", "couldn't", "will", "won't", "would", "wouldn't", "should", "shouldn't", "may", "might", "must", "shall", "was", "wasn't", "did", "didn't", "had", "hadn't");
        f = PU0.g(new C5911ly1("raha", "rahe"), new C5911ly1("rha", "rhe"), new C5911ly1("rahaa", "rahe"), new C5911ly1("gaya", "gaye"), new C5911ly1("gya", "gye"), new C5911ly1("gayaa", "gaye"), new C5911ly1("chuka", "chuke"), new C5911ly1("sakta", "sakte"), new C5911ly1("skta", "skte"), new C5911ly1("paya", "paye"), new C5911ly1("paaya", "paaye"), new C5911ly1("tha", "the"), new C5911ly1("thaa", "the"), new C5911ly1("hua", "hue"));
        g = B52.i("rahi", "rhi", "gayi", "gai", "gyi", "chuki", "sakti", "skti", "thi", "hui", "payi", "paayi");
        h = B52.i("zinda", "jinda", "jyada", "zyada", "ziyada", "kya", "na", "ka", "ya", "sa", "bhi", "hi", "ki", "nahi", "nhi", "abhi", "yahi", "wahi", "ji", "sahi", "pakka", "bhai", "pati", "saathi", "sathi", "padosi", "aadmi", "admi", "papa", "beta", "chacha", "mama", "nana", "dada", "raja", "neta", "pita", "bhaiya", "bhaiyya", "bachcha", "baccha");
        i = B52.i("ki", "aur", "or", "to", "toh", "ab", "abhi", "bas", "haan", "han", "ha", "kal", "aaj", "parso", "phir", "fir", "par", "lekin", "magar", "shayad", "sorry", "bhai", "yaar", "yar", "ok", "okay", "acha", "accha", "achha", "sun", "suno", "dekho", "jab", "agar", "kyunki", "kyonki", "isliye", "tab", "sach", "ji", "haanji", "waise", "vaise", "baad", "pehle", "hello", "hi", "hey", "dear");
        j = B52.i("ghar", "office", "ofis", "minute", "minutes", "min", "mins", "ghante", "ghanta", "ghanton", "din", "dino", "raste", "raaste", "rastey", "gaadi", "gadi", "car", "bus", "train", "metro", "market", "bazaar", "bazar", "college", "school", "shop", "dukaan", "dukan", "kamre", "kamra", "room", "meeting", "traffic", "hospital", "city", "sheher", "shehar", "gaon", "gaanv", "mahine", "saal", "hafte", "week", "time", "der", "jaldi", "kaam", "call", "line", "beech", "andar", "bahar");
        k = B52.i("hi", "hello", "hey", "namaste", "namaskar", "dear", "salaam", "salam", "bhai", "ji");
        l = B52.i("assistant", "asistant", "behalf");
        m = Collections.singleton("friday");
        List<UB1> list = AbstractC4640hC1.a;
        ArrayList arrayList = new ArrayList();
        for (UB1 ub1 : list) {
            AbstractC8159uM.u(AbstractC6820pM.i(ub1.b.toLowerCase(Locale.ROOT), ub1.a.O), arrayList);
        }
        n = AbstractC6552oM.t0(arrayList);
        o = B52.i("raha", "rahi", "rha", "rhi", "rahaa", "rahee");
        p = B52.i("main", "mai");
        q = B52.i("bolchi", "bolchhi", "bolchii", "bolchhii", "bolsi");
    }

    public static String a(int i2, String str, int i3) {
        if (i2 < 0 || i2 >= str.length()) {
            return "";
        }
        int iMax = Math.max(0, i2 - (i3 / 2));
        String strSubstring = str.substring(iMax, Math.min(str.length(), i3 + iMax));
        ArrayList arrayList = new ArrayList(strSubstring.length());
        for (int i4 = 0; i4 < strSubstring.length(); i4++) {
            char cCharAt = strSubstring.charAt(i4);
            if (Character.isISOControl(cCharAt) || cCharAt == '\"') {
                cCharAt = ' ';
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        return AbstractC6552oM.Q(arrayList, "", null, null, null, 62);
    }

    public static String b(String str) {
        if (str.length() <= 0) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public static C5911ly1 c(String str) {
        for (C5911ly1 c5911ly1 : a) {
            String str2 = (String) c5911ly1.O;
            Boolean bool = (Boolean) c5911ly1.P;
            bool.getClass();
            if (str.length() > str2.length() && AbstractC8011tn2.l(str, str2, false)) {
                return new C5911ly1(AbstractC5868ln2.B(str2.length(), str), bool);
            }
        }
        return null;
    }

    public static String d(C0380Dq1 c0380Dq1) {
        return c0380Dq1.e ? AbstractC8011tn2.r(c0380Dq1.a.toLowerCase(Locale.ROOT), ".", "", false) : c0380Dq1.a.toLowerCase(Locale.ROOT);
    }

    public static String e(String str, String str2) {
        Character chF = AbstractC5868ln2.F(str);
        return (chF == null || !Character.isUpperCase(chF.charValue())) ? str2 : b(str2);
    }

    public static C0588Fq1 f(int i2, String str, ArrayList arrayList, C0276Cq1 c0276Cq1, int i3, int i4) {
        List list = c0276Cq1.a;
        C0380Dq1 c0380Dq1 = (C0380Dq1) arrayList.get(((Number) list.get(i3)).intValue());
        return new C0588Fq1(i2, c0380Dq1.c, str, str.substring(c0380Dq1.c, ((C0380Dq1) arrayList.get(((Number) list.get(Math.max(i3, i4))).intValue())).d));
    }

    public static final String g(C0686Gp c0686Gp, boolean z) {
        String str;
        if (c0686Gp.b) {
            str = c0686Gp.a ? "she" : "he";
        } else {
            c0686Gp.b = true;
            str = (String) c0686Gp.c;
        }
        return z ? b(str) : str;
    }

    public static ArrayList h(String str) {
        int i2;
        int i3;
        char cCharAt;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        while (i4 < str.length()) {
            char cCharAt2 = str.charAt(i4);
            if (!z) {
                if (i4 <= 0 || !Character.isLetterOrDigit(str.charAt(i4 - 1))) {
                    int i6 = 0;
                    int i7 = i4;
                    int i8 = -1;
                    while (i7 < str.length() && Character.isLetter(str.charAt(i7))) {
                        int i9 = i7 + 1;
                        Character chH = AbstractC5868ln2.H(i9, str);
                        if (chH == null || chH.charValue() != '.') {
                            if ((chH != null && Character.isLetterOrDigit(chH.charValue())) || i6 < 1) {
                                break;
                                break;
                            }
                            i6++;
                            i8 = i9;
                            break;
                        }
                        i6++;
                        i8 = i7 + 2;
                        i7 = i8;
                    }
                    i3 = i6 >= 2 ? i8 : -1;
                } else {
                    i3 = -1;
                }
                if (i3 > 0) {
                    if (sb.length() > 0) {
                        arrayList.add(new C0380Dq1(i5, i4, sb.toString(), false, false));
                        sb.setLength(0);
                    }
                    if (str.charAt(i3 - 1) == '.') {
                        int i10 = i3;
                        while (i10 < str.length() && (str.charAt(i10) == ' ' || str.charAt(i10) == '\t')) {
                            i10++;
                        }
                        if (i10 >= str.length() || (cCharAt = str.charAt(i10)) == '\n' || cCharAt == '\r' || Character.isUpperCase(cCharAt)) {
                            i3--;
                        }
                    }
                    i5 = i3;
                    arrayList.add(new C0380Dq1(i4, i5, str.substring(i4, i5), true, true));
                    i4 = i5;
                }
            }
            z = Character.isLetterOrDigit(cCharAt2) || ((cCharAt2 == '\'' || cCharAt2 == 8217) && z && (i2 = i4 + 1) < str.length() && Character.isLetter(str.charAt(i2)));
            if (z != z && sb.length() > 0) {
                arrayList.add(new C0380Dq1(i5, i4, sb.toString(), z, false));
                sb.setLength(0);
            }
            if (sb.length() == 0) {
                i5 = i4;
            }
            if (cCharAt2 == 8217) {
                cCharAt2 = '\'';
            }
            sb.append(cCharAt2);
            i4++;
        }
        if (sb.length() > 0) {
            arrayList.add(new C0380Dq1(i5, str.length(), sb.toString(), z, false));
        }
        return arrayList;
    }

    public static Set i(String str) {
        ArrayList arrayListH = h(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListH) {
            if (((C0380Dq1) obj).b) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(d((C0380Dq1) it.next()));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((String) obj2).length() >= 2) {
                arrayList3.add(obj2);
            }
        }
        return AbstractC6552oM.t0(arrayList3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:125:0x0335  */
    /* JADX WARN: Code duplicated, block: B:127:0x0339  */
    /* JADX WARN: Code duplicated, block: B:130:0x0340  */
    /* JADX WARN: Code duplicated, block: B:133:0x034a  */
    /* JADX WARN: Code duplicated, block: B:138:0x035f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0367  */
    /* JADX WARN: Code duplicated, block: B:143:0x0371  */
    /* JADX WARN: Code duplicated, block: B:146:0x0379  */
    /* JADX WARN: Code duplicated, block: B:152:0x039b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0490 A[PHI: r44
  0x0490: PHI (r44v23 java.util.Set) = 
  (r44v14 java.util.Set)
  (r44v15 java.util.Set)
  (r44v16 java.util.Set)
  (r44v16 java.util.Set)
  (r44v16 java.util.Set)
  (r44v16 java.util.Set)
  (r44v17 java.util.Set)
  (r44v20 java.util.Set)
  (r44v20 java.util.Set)
  (r44v24 java.util.Set)
 binds: [B:198:0x049d, B:189:0x047a, B:205:0x04b4, B:206:0x04b6, B:687:0x0490, B:213:0x04cf, B:186:0x046f, B:191:0x047d, B:194:0x0488, B:180:0x0458] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:200:0x04a0 A[PHI: r44
  0x04a0: PHI (r44v16 java.util.Set) = (r44v14 java.util.Set), (r44v17 java.util.Set) binds: [B:198:0x049d, B:186:0x046f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:472:0x0b57  */
    /* JADX WARN: Code duplicated, block: B:489:0x0bd7  */
    /* JADX WARN: Code duplicated, block: B:512:0x0c54  */
    /* JADX WARN: Code duplicated, block: B:515:0x0c5c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:516:0x0c5e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:517:0x0c60  */
    /* JADX WARN: Code duplicated, block: B:518:0x0c63  */
    /* JADX WARN: Code duplicated, block: B:520:0x0c78  */
    /* JADX WARN: Code duplicated, block: B:528:0x0ca6 A[LOOP:21: B:526:0x0ca0->B:528:0x0ca6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:531:0x0cc6  */
    /* JADX WARN: Code duplicated, block: B:564:0x0da7  */
    /* JADX WARN: Code duplicated, block: B:615:0x0328 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x035f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:689:0x0399 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:690:0x038a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:693:0x0375 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:696:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:697:? A[LOOP:20: B:72:0x0207->B:697:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0201  */
    /* JADX WARN: Code duplicated, block: B:71:0x0203  */
    /* JADX WARN: Code duplicated, block: B:74:0x020d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0229  */
    /* JADX WARN: Code duplicated, block: B:84:0x0243  */
    /* JADX WARN: Failed to find 'out' block for switch in B:179:0x0455. Please report as an issue. */
    /* JADX WARN: Instruction removed from duplicated block: B:564:0x0da7, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static W73 j(String str, C0796Hq1 c0796Hq1, String str2) {
        int i2;
        String strF;
        C0276Cq1 c0276Cq1;
        List list;
        ArrayList arrayList;
        Iterator it;
        String str3;
        Iterator it2;
        boolean z;
        int size;
        int i3;
        List list2;
        Set set;
        Set set2;
        C0276Cq1 c0276Cq2;
        ArrayList arrayList2;
        int i4;
        ArrayList arrayList3;
        boolean z2;
        boolean z3;
        String str4;
        String str5;
        String str6;
        Set set3;
        Set set4;
        C0686Gp c0686Gp;
        HashMap map;
        String str7;
        Set set5;
        List list3;
        Object obj;
        String str8;
        C0276Cq1 c0276Cq3;
        Set set6;
        int i5;
        Map map2;
        String str9;
        ArrayList arrayList4;
        String str10;
        Integer num;
        String str11;
        Set set7;
        String str12;
        int i6;
        Set set8;
        String str13;
        boolean z4;
        String str14;
        String strB;
        Set set9;
        Iterable iterableE;
        YB0 it3;
        int iA;
        Iterator it4;
        String str15;
        String str16;
        c0796Hq1 = c0796Hq1;
        String str17 = "is";
        String str18 = "am";
        String str19 = "i'm";
        String str20 = "i";
        boolean z5 = true;
        ArrayList<C0380Dq1> arrayListH = h(str);
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        boolean z6 = true;
        int i7 = 0;
        for (C0380Dq1 c0380Dq1 : arrayListH) {
            i7++;
            if (c0380Dq1.b) {
                arrayList6.add(Integer.valueOf(i7));
            } else {
                String str21 = c0380Dq1.a;
                int i8 = 0;
                while (true) {
                    if (i8 < str21.length()) {
                        if (AbstractC5868ln2.y(".!?,;:\n—–()\"…|", str21.charAt(i8))) {
                            if (!arrayList6.isEmpty()) {
                                arrayList5.add(new C0276Cq1(arrayList6, z6, AbstractC5868ln2.y(c0380Dq1.a, ',')));
                                arrayList6 = new ArrayList();
                                z6 = false;
                            }
                            String str22 = c0380Dq1.a;
                            int i9 = 0;
                            while (true) {
                                if (i9 >= str22.length()) {
                                    z5 = true;
                                    break;
                                }
                                if (AbstractC5868ln2.y(".!?\n…", str22.charAt(i9))) {
                                    z5 = true;
                                    z6 = true;
                                    break;
                                }
                                i9++;
                            }
                        } else {
                            z5 = true;
                            i8++;
                        }
                    }
                }
            }
        }
        if (arrayList6.isEmpty() ^ z5) {
            arrayList5.add(new C0276Cq1(arrayList6, z6, false));
        }
        String str23 = c0796Hq1.a;
        Set setI = i(str23);
        Set setI2 = i(str2);
        String str24 = c0796Hq1.c;
        Set setI3 = i(str24);
        String string = AbstractC5868ln2.s0(str23).toString();
        if (string.length() > 0) {
            string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
        }
        HashMap map3 = new HashMap();
        boolean z7 = c0796Hq1.b;
        C0686Gp c0686Gp2 = new C0686Gp(string, z7);
        ArrayList arrayList7 = new ArrayList(AbstractC7088qM.r(arrayList5, 10));
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            C0276Cq1 c0276Cq4 = (C0276Cq1) it5.next();
            Iterator it6 = it5;
            HashMap map4 = map3;
            arrayList7.add(Boolean.valueOf(c0276Cq4.a.size() == 1 && d((C0380Dq1) arrayListH.get(((Number) c0276Cq4.a.get(0)).intValue())).length() == 1));
            it5 = it6;
            map3 = map4;
        }
        HashMap map5 = map3;
        Iterator it7 = arrayList5.iterator();
        List list4 = null;
        C0588Fq1 c0588Fq1F = null;
        int i10 = 0;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            boolean zHasNext = it7.hasNext();
            arrayList5 = arrayList5;
            boolean z12 = c0796Hq1.d;
            int i11 = -1;
            if (!zHasNext) {
                String str25 = string;
                Set set10 = setI2;
                boolean z13 = z8;
                Set set11 = setI3;
                HashMap map6 = map5;
                if (c0588Fq1F != null) {
                    return c0588Fq1F;
                }
                if (!z9 && !z10) {
                    return new C0484Eq1(str);
                }
                String string2 = AbstractC5868ln2.s0(str24).toString();
                if (string2.length() > 0) {
                    string2 = Character.toUpperCase(string2.charAt(0)) + string2.substring(1);
                }
                if (string2.length() > 0) {
                    Set setI4 = i(str);
                    if (!(setI4 instanceof Collection) || !setI4.isEmpty()) {
                        Iterator it8 = setI4.iterator();
                        while (true) {
                            if (it8.hasNext()) {
                                Set set12 = set11;
                                if (!set12.contains((String) it8.next())) {
                                    set11 = set12;
                                }
                            } else if (z13) {
                                if (z9) {
                                    if (z12) {
                                        str3 = "rahi";
                                    } else {
                                        str3 = "raha";
                                    }
                                    strF = NK.h(AbstractC0094Ax.n("main ", string2, " bol ", str3, " hoon, "), str25, " ki taraf se.");
                                } else {
                                    strF = AbstractC6079mb1.f("this is ", string2, ", speaking for ", str25, ".");
                                }
                                c0276Cq1 = (C0276Cq1) AbstractC6552oM.K(arrayList5);
                                if (c0276Cq1 != null && (list = c0276Cq1.a) != null) {
                                    arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((C0380Dq1) arrayListH.get(((Number) it.next()).intValue())).a.toLowerCase(Locale.ROOT));
                                    }
                                    list4 = arrayList;
                                }
                                if (list4 == null) {
                                    list4 = Q50.O;
                                }
                                if (arrayList5.size() > 1 || z11 || list4.size() > 3 || !((C0276Cq1) arrayList5.get(0)).c || list4.isEmpty()) {
                                    i2 = 0;
                                    map6.put(-1, b(strF) + " ");
                                } else {
                                    Iterator it9 = list4.iterator();
                                    while (true) {
                                        if (it9.hasNext()) {
                                            String str26 = (String) it9.next();
                                            Set set13 = set10;
                                            if (set13.contains(str26) || k.contains(str26)) {
                                                int iIntValue = ((Number) ((C0276Cq1) arrayList5.get(1)).a.get(0)).intValue();
                                                C0380Dq1 c0380Dq2 = (C0380Dq1) arrayListH.get(iIntValue);
                                                if (map6.get(Integer.valueOf(iIntValue)) == null) {
                                                    String str27 = c0380Dq2.a;
                                                    if (str27.length() > 0) {
                                                        str27 = Character.toUpperCase(str27.charAt(0)) + str27.substring(1);
                                                    }
                                                    c0380Dq2.a = str27;
                                                }
                                                Integer numValueOf = Integer.valueOf(iIntValue);
                                                String str28 = (String) map6.get(Integer.valueOf(iIntValue));
                                                if (str28 == null) {
                                                    str28 = "";
                                                }
                                                i2 = 0;
                                                if (str28.length() > 0) {
                                                    str28 = Character.toUpperCase(str28.charAt(0)) + str28.substring(1);
                                                }
                                                map6.put(numValueOf, strF + " " + str28);
                                            } else {
                                                set10 = set13;
                                            }
                                        } else {
                                            i2 = 0;
                                            map6.put(-1, b(strF) + " ");
                                        }
                                    }
                                }
                            }
                            i2 = 0;
                        }
                    } else if (z13) {
                        i2 = 0;
                    } else {
                        if (z9) {
                            if (z12) {
                                str3 = "rahi";
                            } else {
                                str3 = "raha";
                            }
                            strF = NK.h(AbstractC0094Ax.n("main ", string2, " bol ", str3, " hoon, "), str25, " ki taraf se.");
                        } else {
                            strF = AbstractC6079mb1.f("this is ", string2, ", speaking for ", str25, ".");
                        }
                        c0276Cq1 = (C0276Cq1) AbstractC6552oM.K(arrayList5);
                        if (c0276Cq1 != null) {
                            arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                            it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((C0380Dq1) arrayListH.get(((Number) it.next()).intValue())).a.toLowerCase(Locale.ROOT));
                            }
                            list4 = arrayList;
                        }
                        if (list4 == null) {
                            list4 = Q50.O;
                        }
                        if (arrayList5.size() > 1) {
                            i2 = 0;
                            map6.put(-1, b(strF) + " ");
                        } else {
                            i2 = 0;
                            map6.put(-1, b(strF) + " ");
                        }
                    }
                } else {
                    i2 = 0;
                }
                String str29 = (String) map6.get(-1);
                if (str29 == null) {
                    str29 = "";
                }
                StringBuilder sb = new StringBuilder(str29);
                int i12 = i2;
                for (C0380Dq1 c0380Dq3 : arrayListH) {
                    int i13 = i12 + 1;
                    String str30 = (String) map6.get(Integer.valueOf(i12));
                    if (str30 == null) {
                        str30 = "";
                    }
                    sb.append(str30);
                    sb.append(c0380Dq3.a);
                    i12 = i13;
                }
                String string3 = sb.toString();
                StringBuilder sb2 = new StringBuilder(string3.length());
                int length = string3.length();
                while (i2 < length) {
                    char cCharAt = string3.charAt(i2);
                    if (cCharAt != ' ' || !AbstractC5868ln2.C(sb2, ' ')) {
                        sb2.append(cCharAt);
                    }
                    i2++;
                }
                return new C0692Gq1(AbstractC5868ln2.s0(sb2.toString()).toString());
            }
            int i14 = i10 + 1;
            it7 = it7;
            C0276Cq1 c0276Cq5 = (C0276Cq1) it7.next();
            boolean z14 = z8;
            List list5 = c0276Cq5.a;
            string = string;
            z7 = z7;
            ArrayList arrayList8 = new ArrayList(AbstractC7088qM.r(list5, 10));
            Iterator it10 = list5.iterator();
            while (it10.hasNext()) {
                arrayList8.add(d((C0380Dq1) arrayListH.get(((Number) it10.next()).intValue())));
            }
            if (((Boolean) arrayList7.get(i10)).booleanValue()) {
                int i15 = i10 - 1;
                if (!((Boolean) ((i15 < 0 || i15 > AbstractC6820pM.f(arrayList7)) ? Boolean.FALSE : arrayList7.get(i15))).booleanValue()) {
                    if (!((Boolean) ((i14 < 0 || i14 > AbstractC6820pM.f(arrayList7)) ? Boolean.FALSE : arrayList7.get(i14))).booleanValue()) {
                        if (arrayList8.isEmpty()) {
                            z = false;
                        } else {
                            it2 = arrayList8.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    z = false;
                                } else if (setI.contains((String) it2.next())) {
                                    z = true;
                                }
                            }
                        }
                        size = arrayList8.size();
                        i3 = 0;
                        while (true) {
                            list2 = c0276Cq5.a;
                            set = setI;
                            set2 = b;
                            if (i3 < size) {
                                arrayList2 = arrayList7;
                                str16 = (String) arrayList8.get(i3);
                                int i16 = size;
                                if (n.contains(str16)) {
                                    c0276Cq2 = c0276Cq5;
                                    i4 = i10;
                                    arrayList3 = arrayListH;
                                } else {
                                    c0276Cq2 = c0276Cq5;
                                    i4 = i10;
                                    arrayList3 = arrayListH;
                                }
                                i3++;
                                setI = set;
                                size = i16;
                                arrayList7 = arrayList2;
                                i10 = i4;
                                c0276Cq5 = c0276Cq2;
                                arrayListH = arrayList3;
                            } else {
                                c0276Cq2 = c0276Cq5;
                                arrayList2 = arrayList7;
                                i4 = i10;
                                arrayList3 = arrayListH;
                            }
                        }
                        if (z2) {
                            z14 = true;
                        }
                        if (z2) {
                            z3 = true;
                        } else if (arrayList8.isEmpty()) {
                            iterableE = AbstractC6820pM.e(arrayList8);
                            if (iterableE instanceof Collection) {
                                it3 = iterableE.iterator();
                                while (true) {
                                    if (it3.Q) {
                                        iA = it3.a();
                                        if (!AbstractC2894ag3.b(arrayList8.get(iA), "taraf")) {
                                        }
                                    }
                                }
                            } else {
                                it3 = iterableE.iterator();
                                while (true) {
                                    if (it3.Q) {
                                        iA = it3.a();
                                        if (!AbstractC2894ag3.b(arrayList8.get(iA), "taraf")) {
                                        }
                                    }
                                }
                            }
                            z3 = false;
                        } else {
                            it4 = arrayList8.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    str15 = (String) it4.next();
                                    if (!setI3.contains(str15)) {
                                    }
                                } else {
                                    iterableE = AbstractC6820pM.e(arrayList8);
                                    if (iterableE instanceof Collection) {
                                        it3 = iterableE.iterator();
                                        while (true) {
                                            if (it3.Q) {
                                                iA = it3.a();
                                                if (!AbstractC2894ag3.b(arrayList8.get(iA), "taraf")) {
                                                }
                                            }
                                        }
                                    } else {
                                        it3 = iterableE.iterator();
                                        while (true) {
                                            if (it3.Q) {
                                                iA = it3.a();
                                                if (!AbstractC2894ag3.b(arrayList8.get(iA), "taraf")) {
                                                }
                                            }
                                        }
                                    }
                                    z3 = false;
                                }
                                z3 = true;
                            }
                        }
                        if (z) {
                        }
                        str4 = str18;
                        str5 = str19;
                        str6 = str20;
                        set3 = setI2;
                        set4 = setI3;
                        c0686Gp = c0686Gp2;
                        map = map5;
                        arrayListH = arrayList3;
                        str7 = str17;
                        if (z) {
                            c0686Gp.b = true;
                        }
                        str19 = str5;
                        c0686Gp2 = c0686Gp;
                        map5 = map;
                        str20 = str6;
                        arrayList5 = arrayList5;
                        z8 = z14;
                        it7 = it7;
                        string = string;
                        z7 = z7;
                        i10 = i14;
                        setI = set;
                        setI2 = set3;
                        arrayList7 = arrayList2;
                        str17 = str7;
                        setI3 = set4;
                        str18 = str4;
                    }
                }
                i10 = i14;
                z8 = z14;
                c0796Hq1 = c0796Hq1;
            } else {
                if (arrayList8.isEmpty()) {
                    z = false;
                } else {
                    it2 = arrayList8.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            z = false;
                        } else if (setI.contains((String) it2.next())) {
                            z = true;
                        }
                    }
                }
                size = arrayList8.size();
                i3 = 0;
                while (true) {
                    list2 = c0276Cq5.a;
                    set = setI;
                    set2 = b;
                    if (i3 < size) {
                        arrayList2 = arrayList7;
                        str16 = (String) arrayList8.get(i3);
                        int i17 = size;
                        if (n.contains(str16) || setI2.contains(str16) || (m.contains(str16) && !((C0380Dq1) arrayListH.get(((Number) list2.get(i3)).intValue())).e)) {
                            c0276Cq2 = c0276Cq5;
                            i4 = i10;
                            arrayList3 = arrayListH;
                        } else {
                            String str31 = (String) AbstractC6552oM.L(i3 + 1, arrayList8);
                            String str32 = (String) AbstractC6552oM.L(i3 + 2, arrayList8);
                            i4 = i10;
                            String str33 = (String) AbstractC6552oM.L(i3 + 3, arrayList8);
                            c0276Cq2 = c0276Cq5;
                            String str34 = (String) AbstractC6552oM.L(i3 - 1, arrayList8);
                            arrayList3 = arrayListH;
                            String str35 = (String) AbstractC6552oM.L(i3 - 2, arrayList8);
                            z2 = (AbstractC2894ag3.b(str31, "bol") && AbstractC6552oM.B(o, str32) && (str33 == null || set2.contains(str33))) || AbstractC6552oM.B(q, str31) || (AbstractC6552oM.B(p, str34) && AbstractC6552oM.B(set2, str31)) || AbstractC2894ag3.b(str34, str19) || AbstractC2894ag3.b(str34, "im") || AbstractC2894ag3.b(str34, "it's") || ((AbstractC2894ag3.b(str35, str20) && AbstractC2894ag3.b(str34, str18)) || ((AbstractC2894ag3.b(str35, "this") && AbstractC2894ag3.b(str34, str17)) || AbstractC2894ag3.b(str31, "here") || AbstractC2894ag3.b(str31, "speaking")));
                        }
                        i3++;
                        setI = set;
                        size = i17;
                        arrayList7 = arrayList2;
                        i10 = i4;
                        c0276Cq5 = c0276Cq2;
                        arrayListH = arrayList3;
                    } else {
                        c0276Cq2 = c0276Cq5;
                        arrayList2 = arrayList7;
                        i4 = i10;
                        arrayList3 = arrayListH;
                    }
                }
                if (z2) {
                    z14 = true;
                }
                if (z2) {
                    z3 = true;
                } else if (arrayList8.isEmpty()) {
                    iterableE = AbstractC6820pM.e(arrayList8);
                    if ((iterableE instanceof Collection) || !((Collection) iterableE).isEmpty()) {
                        it3 = iterableE.iterator();
                        while (true) {
                            if (it3.Q) {
                                iA = it3.a();
                                if (!AbstractC2894ag3.b(arrayList8.get(iA), "taraf") && AbstractC2894ag3.b(AbstractC6552oM.L(iA + 1, arrayList8), "se")) {
                                    z3 = true;
                                }
                            }
                        }
                    }
                    z3 = false;
                } else {
                    it4 = arrayList8.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            str15 = (String) it4.next();
                            if (!setI3.contains(str15) || l.contains(str15)) {
                            }
                        } else {
                            iterableE = AbstractC6820pM.e(arrayList8);
                            if (iterableE instanceof Collection) {
                                it3 = iterableE.iterator();
                                while (true) {
                                    if (it3.Q) {
                                        iA = it3.a();
                                        if (!AbstractC2894ag3.b(arrayList8.get(iA), "taraf")) {
                                        }
                                    }
                                }
                            } else {
                                it3 = iterableE.iterator();
                                while (true) {
                                    if (it3.Q) {
                                        iA = it3.a();
                                        if (!AbstractC2894ag3.b(arrayList8.get(iA), "taraf")) {
                                        }
                                    }
                                }
                            }
                            z3 = false;
                        }
                        z3 = true;
                    }
                }
                if (!z || z3) {
                    str4 = str18;
                    str5 = str19;
                    str6 = str20;
                    set3 = setI2;
                    set4 = setI3;
                    c0686Gp = c0686Gp2;
                    map = map5;
                    arrayListH = arrayList3;
                    str7 = str17;
                    if (z) {
                        c0686Gp.b = true;
                    }
                } else {
                    ZB0 zb0E = AbstractC6820pM.e(arrayList8);
                    ArrayList arrayList9 = new ArrayList();
                    YB0 it11 = zb0E.iterator();
                    while (it11.Q) {
                        Object next = it11.next();
                        if (c((String) arrayList8.get(((Number) next).intValue())) != null) {
                            arrayList9.add(next);
                        }
                    }
                    ZB0 zb0E2 = AbstractC6820pM.e(arrayList8);
                    ArrayList arrayList10 = new ArrayList();
                    YB0 it12 = zb0E2.iterator();
                    while (it12.Q) {
                        Object next2 = it12.next();
                        if (set2.contains(arrayList8.get(((Number) next2).intValue()))) {
                            arrayList10.add(next2);
                        }
                    }
                    boolean z15 = (arrayList9.isEmpty() ^ true) || (arrayList10.isEmpty() ^ true);
                    YB0 it13 = AbstractC6820pM.e(arrayList8).iterator();
                    while (true) {
                        boolean z16 = it13.Q;
                        Set set14 = j;
                        Set set15 = i;
                        if (z16) {
                            Object next3 = it13.next();
                            int iIntValue2 = ((Number) next3).intValue();
                            YB0 yb0 = it13;
                            String str36 = (String) arrayList8.get(iIntValue2);
                            int i18 = iIntValue2 - 1;
                            set4 = setI3;
                            String str37 = (String) AbstractC6552oM.L(i18, arrayList8);
                            switch (str36.hashCode()) {
                                case 107861:
                                    set5 = set2;
                                    if (str36.equals("mai")) {
                                        if (iIntValue2 != 0 || AbstractC6552oM.B(set15, str37) || AbstractC6552oM.B(setI2, str37)) {
                                            arrayListH = arrayList3;
                                            list3 = list2;
                                        } else if (!z15 || str37 == null) {
                                            arrayListH = arrayList3;
                                            list3 = list2;
                                        } else {
                                            int i19 = 0;
                                            while (true) {
                                                if (i19 < str37.length()) {
                                                    if (!(!Character.isDigit(str37.charAt(i19)))) {
                                                        i19++;
                                                    } else if (!set14.contains(str37)) {
                                                        list3 = list2;
                                                        arrayListH = arrayList3;
                                                        if (!Character.isUpperCase(AbstractC5868ln2.E(((C0380Dq1) arrayListH.get(((Number) list3.get(i18)).intValue())).a))) {
                                                        }
                                                    }
                                                }
                                                arrayListH = arrayList3;
                                                list3 = list2;
                                            }
                                        }
                                        obj = next3;
                                    } else {
                                        arrayListH = arrayList3;
                                        list3 = list2;
                                    }
                                    list2 = list3;
                                    arrayList3 = arrayListH;
                                    it13 = yb0;
                                    set2 = set5;
                                    setI3 = set4;
                                    break;
                                case 107985:
                                    set5 = set2;
                                    if (str36.equals("mei")) {
                                        if (z15 && (iIntValue2 == 0 || AbstractC6552oM.B(set15, str37))) {
                                            arrayListH = arrayList3;
                                            list3 = list2;
                                            obj = next3;
                                        }
                                    }
                                    arrayListH = arrayList3;
                                    list3 = list2;
                                    list2 = list3;
                                    arrayList3 = arrayListH;
                                    it13 = yb0;
                                    set2 = set5;
                                    setI3 = set4;
                                    break;
                                case 3343801:
                                    set5 = set2;
                                    if (str36.equals("main")) {
                                        if (iIntValue2 != 0) {
                                        }
                                        arrayListH = arrayList3;
                                        list3 = list2;
                                        obj = next3;
                                    } else {
                                        arrayListH = arrayList3;
                                        list3 = list2;
                                    }
                                    list2 = list3;
                                    arrayList3 = arrayListH;
                                    it13 = yb0;
                                    set2 = set5;
                                    setI3 = set4;
                                    break;
                                case 3347645:
                                    if (str36.equals("mein")) {
                                        set5 = set2;
                                        if (z15) {
                                            arrayListH = arrayList3;
                                            list3 = list2;
                                            obj = next3;
                                        }
                                        break;
                                    }
                                    arrayListH = arrayList3;
                                    list3 = list2;
                                    list2 = list3;
                                    arrayList3 = arrayListH;
                                    it13 = yb0;
                                    set2 = set5;
                                    setI3 = set4;
                                default:
                                    set5 = set2;
                                    arrayListH = arrayList3;
                                    list3 = list2;
                                    list2 = list3;
                                    arrayList3 = arrayListH;
                                    it13 = yb0;
                                    set2 = set5;
                                    setI3 = set4;
                                    break;
                            }
                        } else {
                            set5 = set2;
                            set4 = setI3;
                            arrayListH = arrayList3;
                            list3 = list2;
                            obj = null;
                        }
                        Integer num2 = (Integer) obj;
                        ZB0 zb0E3 = AbstractC6820pM.e(arrayList8);
                        ArrayList arrayList11 = new ArrayList();
                        YB0 it14 = zb0E3.iterator();
                        set3 = setI2;
                        while (true) {
                            boolean z17 = it14.Q;
                            str7 = str17;
                            Map map7 = c;
                            if (z17) {
                                Object next4 = it14.next();
                                YB0 yb1 = it14;
                                if (map7.containsKey(arrayList8.get(((Number) next4).intValue()))) {
                                    arrayList11.add(next4);
                                }
                                str17 = str7;
                                it14 = yb1;
                            } else {
                                ZB0 zb0E4 = AbstractC6820pM.e(arrayList8);
                                ArrayList arrayList12 = new ArrayList();
                                YB0 it15 = zb0E4.iterator();
                                String str38 = str18;
                                while (true) {
                                    boolean z18 = it15.Q;
                                    String str39 = str19;
                                    Set set16 = d;
                                    if (z18) {
                                        Object next5 = it15.next();
                                        YB0 yb2 = it15;
                                        if (set16.contains(arrayList8.get(((Number) next5).intValue()))) {
                                            arrayList12.add(next5);
                                        }
                                        str19 = str39;
                                        it15 = yb2;
                                    } else {
                                        if (num2 != null || !arrayList11.isEmpty() || z15 || !arrayList12.isEmpty()) {
                                            Iterator it16 = arrayList9.iterator();
                                            boolean z19 = false;
                                            boolean z20 = false;
                                            while (it16.hasNext()) {
                                                it16 = it16;
                                                if (((Boolean) c((String) arrayList8.get(((Number) it16.next()).intValue())).P).booleanValue()) {
                                                    z20 = true;
                                                } else {
                                                    z19 = true;
                                                }
                                            }
                                            Iterator it17 = arrayList10.iterator();
                                            while (true) {
                                                boolean zHasNext2 = it17.hasNext();
                                                boolean z21 = z19;
                                                String str40 = "a";
                                                boolean z22 = z20;
                                                Set set17 = h;
                                                if (zHasNext2) {
                                                    it17 = it17;
                                                    String str41 = (String) AbstractC6552oM.L(((Number) it17.next()).intValue() - 1, arrayList8);
                                                    if (str41 == null || set17.contains(str41)) {
                                                        set9 = set16;
                                                        set16 = set9;
                                                        z19 = z21;
                                                    } else {
                                                        set9 = set16;
                                                        if (str41.length() < 2) {
                                                            set16 = set9;
                                                            z19 = z21;
                                                        } else {
                                                            z19 = AbstractC8011tn2.l(str41, "a", false) ? true : z21;
                                                            set16 = set9;
                                                            z20 = AbstractC8011tn2.l(str41, str20, false) ? true : z22;
                                                        }
                                                    }
                                                } else {
                                                    Set set18 = set16;
                                                    Iterator it18 = arrayList8.iterator();
                                                    boolean z23 = z21;
                                                    Set set19 = set17;
                                                    boolean z24 = z22;
                                                    while (true) {
                                                        boolean zHasNext3 = it18.hasNext();
                                                        String str42 = str40;
                                                        Map map8 = f;
                                                        if (zHasNext3) {
                                                            it18 = it18;
                                                            String str43 = (String) it18.next();
                                                            if (map8.containsKey(str43)) {
                                                                z23 = true;
                                                            }
                                                            str40 = str42;
                                                            if (g.contains(str43)) {
                                                                z24 = true;
                                                            }
                                                        } else {
                                                            Boolean boolValueOf = z23 == z24 ? null : Boolean.valueOf(z24);
                                                            if (boolValueOf == null || !boolValueOf.equals(Boolean.valueOf(z12)) || boolValueOf.equals(Boolean.valueOf(z7))) {
                                                                if (string.length() == 0) {
                                                                    if (c0588Fq1F == null) {
                                                                        Iterator it19 = AbstractC0450Ei.A(new Integer[]{num2, AbstractC6552oM.K(arrayList11), AbstractC6552oM.K(arrayList12), AbstractC6552oM.K(arrayList9), AbstractC6552oM.K(arrayList10)}).iterator();
                                                                        if (!it19.hasNext()) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                        Comparable comparable = (Comparable) it19.next();
                                                                        while (it19.hasNext()) {
                                                                            Comparable comparable2 = (Comparable) it19.next();
                                                                            if (comparable.compareTo(comparable2) > 0) {
                                                                                comparable = comparable2;
                                                                            }
                                                                        }
                                                                        int iIntValue3 = ((Number) comparable).intValue();
                                                                        c0588Fq1F = f(1, str, arrayListH, c0276Cq2, iIntValue3, iIntValue3);
                                                                    }
                                                                    arrayList7 = arrayList2;
                                                                    setI3 = set4;
                                                                    c0686Gp2 = c0686Gp2;
                                                                    map5 = map5;
                                                                    z8 = z14;
                                                                    i10 = i14;
                                                                    setI = set;
                                                                    setI2 = set3;
                                                                    str17 = str7;
                                                                    str18 = str38;
                                                                    str19 = str39;
                                                                    c0796Hq1 = c0796Hq1;
                                                                } else {
                                                                    c0686Gp = c0686Gp2;
                                                                    map = map5;
                                                                    set4 = set4;
                                                                    HashSet hashSet = new HashSet();
                                                                    String str44 = (String) c0686Gp.c;
                                                                    if (num2 == null && arrayList11.isEmpty() && arrayList12.isEmpty()) {
                                                                        int iIntValue4 = ((Number) list3.get(0)).intValue();
                                                                        if (c0686Gp.b) {
                                                                            str8 = str44;
                                                                            strB = "wo";
                                                                        } else {
                                                                            c0686Gp.b = true;
                                                                            strB = str44;
                                                                            str8 = strB;
                                                                        }
                                                                        Integer numValueOf2 = Integer.valueOf(iIntValue4);
                                                                        String str45 = (String) map.get(Integer.valueOf(iIntValue4));
                                                                        if (str45 == null) {
                                                                            str45 = "";
                                                                        }
                                                                        c0276Cq3 = c0276Cq2;
                                                                        if (c0276Cq3.b) {
                                                                            strB = b(strB);
                                                                        }
                                                                        map.put(numValueOf2, str45 + strB + " ");
                                                                        C0380Dq1 c0380Dq4 = (C0380Dq1) arrayListH.get(iIntValue4);
                                                                        String str46 = c0380Dq4.a;
                                                                        Locale locale = Locale.ROOT;
                                                                        if (set15.contains(str46.toLowerCase(locale)) || set14.contains(c0380Dq4.a.toLowerCase(locale))) {
                                                                            String str47 = c0380Dq4.a;
                                                                            if (str47.length() > 0) {
                                                                                str47 = Character.toLowerCase(str47.charAt(0)) + str47.substring(1);
                                                                            }
                                                                            c0380Dq4.a = str47;
                                                                        }
                                                                        z9 = true;
                                                                        i11 = 0;
                                                                    } else {
                                                                        str8 = str44;
                                                                        c0276Cq3 = c0276Cq2;
                                                                    }
                                                                    int size2 = arrayList8.size();
                                                                    int i20 = i11;
                                                                    int i21 = 0;
                                                                    while (i21 < size2) {
                                                                        C0380Dq1 c0380Dq5 = (C0380Dq1) arrayListH.get(((Number) list3.get(i21)).intValue());
                                                                        String strG = (String) arrayList8.get(i21);
                                                                        if (num2 != null && i21 == num2.intValue()) {
                                                                            String str48 = c0380Dq5.a;
                                                                            if (c0686Gp.b) {
                                                                                str14 = "wo";
                                                                            } else {
                                                                                c0686Gp.b = true;
                                                                                str14 = str8;
                                                                            }
                                                                            c0380Dq5.a = e(str48, str14);
                                                                            hashSet.add(Integer.valueOf(i21));
                                                                            i20 = i21 + 1;
                                                                        } else {
                                                                            if (map7.containsKey(strG)) {
                                                                                c0380Dq5.a = e(c0380Dq5.a, c0686Gp.d(strG));
                                                                                hashSet.add(Integer.valueOf(i21));
                                                                            } else {
                                                                                set6 = set18;
                                                                                if (set6.contains(strG)) {
                                                                                    List list6 = c0276Cq3.a;
                                                                                    C0380Dq1 c0380Dq6 = (C0380Dq1) arrayListH.get(((Number) list6.get(i21)).intValue());
                                                                                    boolean z25 = i21 == 0 && c0276Cq3.b;
                                                                                    i5 = size2;
                                                                                    String str49 = (String) arrayList8.get(i21);
                                                                                    int iHashCode = str49.hashCode();
                                                                                    map2 = map7;
                                                                                    boolean z26 = c0686Gp.a;
                                                                                    switch (iHashCode) {
                                                                                        case -1059117320:
                                                                                            str38 = str38;
                                                                                            arrayList4 = arrayList8;
                                                                                            str10 = str39;
                                                                                            num = num2;
                                                                                            str11 = str20;
                                                                                            if (str49.equals("myself")) {
                                                                                                c0686Gp.b = true;
                                                                                                c0380Dq6.a = z26 ? "herself" : "himself";
                                                                                            }
                                                                                            z4 = false;
                                                                                            break;
                                                                                        case 105:
                                                                                            str13 = str39;
                                                                                            num = num2;
                                                                                            str11 = str20;
                                                                                            if (str49.equals(str11)) {
                                                                                                int i22 = i21 + 1;
                                                                                                String str50 = (String) AbstractC6552oM.L(i22, arrayList8);
                                                                                                if (str50 == null) {
                                                                                                    str38 = str38;
                                                                                                    z4 = true;
                                                                                                    arrayList4 = arrayList8;
                                                                                                    str10 = str13;
                                                                                                } else {
                                                                                                    C0380Dq1 c0380Dq7 = (C0380Dq1) arrayListH.get(((Number) list6.get(i22)).intValue());
                                                                                                    str38 = str38;
                                                                                                    if (!str50.equals(str38)) {
                                                                                                        arrayList4 = arrayList8;
                                                                                                        if (str50.equals("have")) {
                                                                                                            c0380Dq6.a = g(c0686Gp, z25);
                                                                                                            c0380Dq7.a = "has";
                                                                                                        } else if (str50.equals("haven't")) {
                                                                                                            c0380Dq6.a = g(c0686Gp, z25);
                                                                                                            c0380Dq7.a = "hasn't";
                                                                                                        } else if (str50.equals("do")) {
                                                                                                            c0380Dq6.a = g(c0686Gp, z25);
                                                                                                            c0380Dq7.a = "does";
                                                                                                        } else if (str50.equals("don't") ? true : str50.equals("dont")) {
                                                                                                            c0380Dq6.a = g(c0686Gp, z25);
                                                                                                            c0380Dq7.a = "doesn't";
                                                                                                        } else if (!e.contains(str50)) {
                                                                                                            str10 = str13;
                                                                                                            z4 = true;
                                                                                                        } else {
                                                                                                            c0380Dq6.a = g(c0686Gp, z25);
                                                                                                        }
                                                                                                    } else {
                                                                                                        c0380Dq6.a = g(c0686Gp, z25);
                                                                                                        String str51 = str7;
                                                                                                        c0380Dq7.a = str51;
                                                                                                        str7 = str51;
                                                                                                        arrayList4 = arrayList8;
                                                                                                    }
                                                                                                    str10 = str13;
                                                                                                    z4 = false;
                                                                                                }
                                                                                            } else {
                                                                                                arrayList4 = arrayList8;
                                                                                                str10 = str13;
                                                                                                z4 = false;
                                                                                            }
                                                                                            break;
                                                                                        case 3500:
                                                                                            str13 = str39;
                                                                                            if (str49.equals("my")) {
                                                                                                String strA = c0686Gp.a();
                                                                                                if (z25) {
                                                                                                    strA = b(strA);
                                                                                                }
                                                                                                c0380Dq6.a = strA;
                                                                                            }
                                                                                            num = num2;
                                                                                            str11 = str20;
                                                                                            arrayList4 = arrayList8;
                                                                                            str10 = str13;
                                                                                            z4 = false;
                                                                                            break;
                                                                                        case 102214:
                                                                                            str13 = str39;
                                                                                            if (str49.equals("i'd")) {
                                                                                                c0380Dq6.a = AbstractC3708dj.j(g(c0686Gp, z25), " would");
                                                                                            }
                                                                                            num = num2;
                                                                                            str11 = str20;
                                                                                            arrayList4 = arrayList8;
                                                                                            str10 = str13;
                                                                                            z4 = false;
                                                                                            break;
                                                                                        case 102223:
                                                                                            str13 = str39;
                                                                                            if (str49.equals(str13)) {
                                                                                                c0380Dq6.a = AbstractC3708dj.j(g(c0686Gp, z25), " is");
                                                                                            }
                                                                                            num = num2;
                                                                                            str11 = str20;
                                                                                            arrayList4 = arrayList8;
                                                                                            str10 = str13;
                                                                                            z4 = false;
                                                                                            break;
                                                                                        case 3168990:
                                                                                            if (str49.equals("i'll")) {
                                                                                                c0380Dq6.a = AbstractC3708dj.j(g(c0686Gp, z25), " will");
                                                                                            }
                                                                                            str38 = str38;
                                                                                            arrayList4 = arrayList8;
                                                                                            str10 = str39;
                                                                                            num = num2;
                                                                                            str11 = str20;
                                                                                            z4 = false;
                                                                                            break;
                                                                                        case 3169293:
                                                                                            if (str49.equals("i've")) {
                                                                                                c0380Dq6.a = AbstractC3708dj.j(g(c0686Gp, z25), " has");
                                                                                            }
                                                                                            str38 = str38;
                                                                                            arrayList4 = arrayList8;
                                                                                            str10 = str39;
                                                                                            num = num2;
                                                                                            str11 = str20;
                                                                                            z4 = false;
                                                                                            break;
                                                                                        case 3351635:
                                                                                            if (str49.equals("mine")) {
                                                                                                String strA2 = c0686Gp.a();
                                                                                                if (!AbstractC8011tn2.l(strA2, "'s", false)) {
                                                                                                    strA2 = z26 ? "hers" : "his";
                                                                                                }
                                                                                                c0380Dq6.a = strA2;
                                                                                            }
                                                                                            str38 = str38;
                                                                                            arrayList4 = arrayList8;
                                                                                            str10 = str39;
                                                                                            num = num2;
                                                                                            str11 = str20;
                                                                                            z4 = false;
                                                                                            break;
                                                                                        default:
                                                                                            str38 = str38;
                                                                                            arrayList4 = arrayList8;
                                                                                            str10 = str39;
                                                                                            num = num2;
                                                                                            str11 = str20;
                                                                                            z4 = false;
                                                                                            break;
                                                                                    }
                                                                                    if (z4) {
                                                                                        return f(2, str, arrayListH, c0276Cq3, i21, Math.min(i21 + 1, list3.size() - 1));
                                                                                    }
                                                                                    hashSet.add(Integer.valueOf(i21));
                                                                                    c0276Cq3 = c0276Cq3;
                                                                                    str9 = str38;
                                                                                    map8 = map8;
                                                                                    set7 = set19;
                                                                                    str12 = str42;
                                                                                    i6 = 1;
                                                                                    z10 = true;
                                                                                } else {
                                                                                    i5 = size2;
                                                                                    map2 = map7;
                                                                                    str9 = str38;
                                                                                    arrayList4 = arrayList8;
                                                                                    str10 = str39;
                                                                                    num = num2;
                                                                                    str11 = str20;
                                                                                    if (c(strG) != null) {
                                                                                        String str52 = c0380Dq5.a;
                                                                                        C5911ly1 c5911ly1C = c(strG.toLowerCase(Locale.ROOT));
                                                                                        if (c5911ly1C != null) {
                                                                                            String str53 = (String) c5911ly1C.O;
                                                                                            boolean zBooleanValue = ((Boolean) c5911ly1C.P).booleanValue();
                                                                                            if (AbstractC2894ag3.b(str53, "h")) {
                                                                                                str53 = "ho";
                                                                                            }
                                                                                            String str54 = zBooleanValue ? "engi" : "enge";
                                                                                            strG = AbstractC2894ag3.b(str53, "ho") ? zBooleanValue ? "hongi" : "honge" : AbstractC5868ln2.y("aeiou", AbstractC5868ln2.N(str53)) ? NK.g(str53, "y", str54) : str53.concat(str54);
                                                                                        }
                                                                                        c0380Dq5.a = e(str52, strG);
                                                                                        set7 = set19;
                                                                                        str12 = str42;
                                                                                    } else {
                                                                                        str9 = str9;
                                                                                        c0276Cq3 = c0276Cq3;
                                                                                        set5 = set5;
                                                                                        if (set5.contains(strG)) {
                                                                                            c0380Dq5.a = e(c0380Dq5.a, "hain");
                                                                                            int i23 = i21 - 1;
                                                                                            if (i23 < 0 || hashSet.contains(Integer.valueOf(i23))) {
                                                                                                set8 = set19;
                                                                                                str12 = str42;
                                                                                            } else {
                                                                                                C0380Dq1 c0380Dq8 = (C0380Dq1) arrayListH.get(((Number) list3.get(i23)).intValue());
                                                                                                String lowerCase = c0380Dq8.a.toLowerCase(Locale.ROOT);
                                                                                                if (lowerCase.length() > 1) {
                                                                                                    str12 = str42;
                                                                                                    if (AbstractC8011tn2.l(lowerCase, str12, false)) {
                                                                                                        set8 = set19;
                                                                                                        if (!set8.contains(lowerCase)) {
                                                                                                            set5 = set5;
                                                                                                            c0380Dq8.a = AbstractC3708dj.j(AbstractC5868ln2.v0(c0380Dq8.a, 'a', 'A'), "e");
                                                                                                        }
                                                                                                    } else {
                                                                                                        set8 = set19;
                                                                                                    }
                                                                                                } else {
                                                                                                    set8 = set19;
                                                                                                    str12 = str42;
                                                                                                }
                                                                                            }
                                                                                            set7 = set8;
                                                                                        } else {
                                                                                            set5 = set5;
                                                                                            set7 = set19;
                                                                                            str12 = str42;
                                                                                            if (i20 < 0 || i20 > i21) {
                                                                                                map8 = map8;
                                                                                            } else {
                                                                                                map8 = map8;
                                                                                                if (map8.containsKey(strG)) {
                                                                                                    c0380Dq5.a = e(c0380Dq5.a, (String) PU0.d(strG, map8));
                                                                                                }
                                                                                            }
                                                                                            i6 = 1;
                                                                                        }
                                                                                    }
                                                                                    i6 = 1;
                                                                                    z9 = true;
                                                                                }
                                                                            }
                                                                            i21 += i6;
                                                                            set19 = set7;
                                                                            map8 = map8;
                                                                            str42 = str12;
                                                                            size2 = i5;
                                                                            c0276Cq3 = c0276Cq3;
                                                                            map7 = map2;
                                                                            set18 = set6;
                                                                            Integer num3 = num;
                                                                            str39 = str10;
                                                                            arrayList8 = arrayList4;
                                                                            str38 = str9;
                                                                            str20 = str11;
                                                                            num2 = num3;
                                                                        }
                                                                        i5 = size2;
                                                                        c0276Cq3 = c0276Cq3;
                                                                        map8 = map8;
                                                                        set6 = set18;
                                                                        set7 = set19;
                                                                        str12 = str42;
                                                                        z9 = true;
                                                                        map2 = map7;
                                                                        i6 = 1;
                                                                        String str55 = str38;
                                                                        arrayList4 = arrayList8;
                                                                        str10 = str39;
                                                                        num = num2;
                                                                        str11 = str20;
                                                                        str9 = str55;
                                                                        i21 += i6;
                                                                        set19 = set7;
                                                                        map8 = map8;
                                                                        str42 = str12;
                                                                        size2 = i5;
                                                                        c0276Cq3 = c0276Cq3;
                                                                        map7 = map2;
                                                                        set18 = set6;
                                                                        Integer num4 = num;
                                                                        str39 = str10;
                                                                        arrayList8 = arrayList4;
                                                                        str38 = str9;
                                                                        str20 = str11;
                                                                        num2 = num4;
                                                                    }
                                                                    str5 = str39;
                                                                    str6 = str20;
                                                                    str4 = str38;
                                                                    if (i4 == 0) {
                                                                        z11 = true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        str6 = str20;
                                        c0686Gp = c0686Gp2;
                                        map = map5;
                                        str4 = str38;
                                        str5 = str39;
                                    }
                                }
                            }
                        }
                    }
                }
                str19 = str5;
                c0686Gp2 = c0686Gp;
                map5 = map;
                str20 = str6;
                arrayList5 = arrayList5;
                z8 = z14;
                it7 = it7;
                string = string;
                z7 = z7;
                i10 = i14;
                setI = set;
                setI2 = set3;
                arrayList7 = arrayList2;
                str17 = str7;
                setI3 = set4;
                str18 = str4;
            }
        }
    }
}
