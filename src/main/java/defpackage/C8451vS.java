package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: vS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8451vS {
    public static final List a = AbstractC6820pM.i("ji", "jee", "जी");
    public static final HashSet b;
    public static final FU0 c;

    static {
        Set setI = B52.i("ji", "jee", "my", "meri", "mere", "mera", "apni", "apne", "apna", "ko", "ka", "ki", "ke", "se", "wali", "wale", "wala", "call", "phone", "number", "num", "no", "mob", "mobile", "cell", "new", "old", "home", "ghar", "office", "personal", "jio", "airtel", "vi", "vodafone", "idea", "bsnl", "sim", "whatsapp", "wa", "dear", "pyari", "pyare", "sweet", "जी", "मेरी", "मेरे", "मेरा", "को", "का", "की", "के", "আমার", "میری", "کو");
        HashSet hashSet = new HashSet();
        Iterator it = setI.iterator();
        while (it.hasNext()) {
            hashSet.add(Normalizer.normalize((String) it.next(), Normalizer.Form.NFC));
        }
        b = hashSet;
        FU0 fu0 = new FU0();
        a(fu0, EnumC8183uS.O, "mummy", "mummi", "mumy", "mumma", "mummaa", "mamma", "mommy", "mom", "mommi", "mum", "mother", "maa", "ma", "mata", "maata", "maai", "maiya", "ammi", "amma", "ammu", "ammijaan", "aai", "aayi", "aama", "मम्मी", "माँ", "मां", "माता", "अम्मी", "अम्मा", "मम्मा", "आई", "आमा", "মা", "আম্মু", "امی", "ماں");
        a(fu0, EnumC8183uS.P, "papa", "pappa", "papaa", "paapa", "dad", "daddy", "dady", "father", "pita", "pitaji", "pitashri", "abbu", "abba", "abbajaan", "babuji", "bauji", "bapu", "bapuji", "buba", "buwa", "पापा", "पिता", "अब्बू", "अब्बा", "डैडी", "बुबा", "बुवा", "বাবা", "আব্বু", "ابو", "ابا");
        a(fu0, EnumC8183uS.Q, "bhai", "bhaiya", "bhaiyaa", "bhaiyya", "bhaia", "bhaiyu", "bhayya", "bhaijaan", "bhaisahab", "bhaisaab", "bro", "brother", "bhau", "veer", "dai", "daju", "dajyu", "भाई", "भैया", "भइया", "भैय्या", "भाऊ", "दाइ", "दाजु", "ভাই", "দাদা", "ভাইয়া", "بھائی");
        a(fu0, EnumC8183uS.R, "didi", "dii", "di", "sister", "sis", "behen", "bahen", "behan", "bahan", "behna", "baji", "aapi", "apa", "apu", "दीदी", "दिदी", "बहन", "बहिन", "দিদি", "বোন", "আপু", "باجی", "بہن", "آپی");
        a(fu0, EnumC8183uS.S, "wife", "wifey", "biwi", "bivi", "patni", "begum", "gharwali", "missus", "bou", "पत्नी", "बीवी", "घरवाली", "বউ", "বৌ", "স্ত্রী", "بیوی", "بیگم");
        a(fu0, EnumC8183uS.T, "husband", "hubby", "pati", "patidev", "shohar", "पति", "স্বামী", "شوہر");
        a(fu0, EnumC8183uS.U, "beta", "son", "बेटा");
        a(fu0, EnumC8183uS.V, "beti", "daughter", "बेटी");
        a(fu0, EnumC8183uS.W, "dadi", "daadi", "dadima", "thakuma", "दादी", "ঠাকুমা");
        a(fu0, EnumC8183uS.X, "nani", "naani", "nanima", "dida", "नानी", "দিদা");
        a(fu0, EnumC8183uS.Y, "grandma", "granny", "grandmother");
        a(fu0, EnumC8183uS.Z, "dadaji", "दादा");
        a(fu0, EnumC8183uS.a0, "nana", "naana", "nanaji", "नाना");
        a(fu0, EnumC8183uS.b0, "grandpa", "grandfather", "dadu", "দাদু");
        a(fu0, EnumC8183uS.c0, "chacha", "chachu", "kaka", "चाचा", "কাকা");
        a(fu0, EnumC8183uS.d0, "chachi", "kaki", "चाची", "কাকি");
        a(fu0, EnumC8183uS.e0, "mama", "mamu", "mamoo", "मामा", "মামা");
        a(fu0, EnumC8183uS.f0, "mami", "मामी", "মামি");
        a(fu0, EnumC8183uS.g0, "mausi", "masi", "maasi", "mosi", "मौसी", "मासी", "মাসি");
        a(fu0, EnumC8183uS.h0, "mausa", "masa", "मौसा");
        a(fu0, EnumC8183uS.i0, "bua", "phuphi", "fufi", "pishi", "pisi", "बुआ", "পিসি");
        a(fu0, EnumC8183uS.j0, "fufa", "phupha", "फूफा");
        a(fu0, EnumC8183uS.k0, "tau", "taya", "tayaji", "ताऊ");
        a(fu0, EnumC8183uS.l0, "tai", "ताई");
        a(fu0, EnumC8183uS.m0, "uncle");
        a(fu0, EnumC8183uS.n0, "aunty", "aunti", "auntie", "anty");
        c = fu0.b();
    }

    public static final void a(FU0 fu0, EnumC8183uS enumC8183uS, String... strArr) {
        for (String str : strArr) {
            fu0.put(Normalizer.normalize(str, Normalizer.Form.NFC), enumC8183uS);
        }
    }

    public static KS b(String str, ArrayList arrayList, boolean z) {
        List listJ = Z93.j(str, arrayList, 0.62f, WR.S);
        if (listJ.isEmpty()) {
            return JS.a;
        }
        C5911ly1 c5911ly1 = (C5911ly1) AbstractC6552oM.I(listJ);
        ArrayList<C5911ly1> arrayList2 = new ArrayList();
        for (Object obj : listJ) {
            if (((Number) ((C5911ly1) obj).P).floatValue() >= ((Number) c5911ly1.P).floatValue() - 0.08f) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add((FS) ((C5911ly1) it.next()).O);
        }
        ArrayList arrayListD = d(arrayList3);
        if (arrayListD.size() == 1) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (hashSet.add(((FS) ((C5911ly1) obj2).O).a)) {
                    arrayList4.add(obj2);
                }
            }
            return (arrayList4.size() <= 1 || ((Number) c5911ly1.P).floatValue() >= 0.92f) ? new HS((FS) arrayListD.get(0), ((Number) c5911ly1.P).floatValue()) : new GS(arrayListD);
        }
        if (z && ((Number) c5911ly1.P).floatValue() >= 0.92f) {
            String strI = Z93.i(Z93.g(str));
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : arrayListD) {
                Map map = AbstractC8538vl1.a;
                if (AbstractC8538vl1.k(AbstractC8538vl1.q(str), AbstractC8538vl1.q(((FS) obj3).a), false)) {
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.size() != 1) {
                arrayList5 = new ArrayList();
                for (Object obj4 : arrayListD) {
                    FS fs = (FS) obj4;
                    if (strI.length() <= 0 || !AbstractC2894ag3.b(Z93.i(Z93.g(fs.a)), strI)) {
                        Map map2 = AbstractC8538vl1.a;
                        if (AbstractC8538vl1.k(AbstractC8538vl1.q(str), AbstractC8538vl1.q(fs.a), false)) {
                        }
                    }
                    arrayList5.add(obj4);
                }
            }
            if (arrayList5.size() == 1) {
                FS fs2 = (FS) arrayList5.get(0);
                for (C5911ly1 c5911ly2 : arrayList2) {
                    if (c5911ly2.O == arrayList5.get(0)) {
                        return new HS(fs2, ((Number) c5911ly2.P).floatValue());
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        return new GS(AbstractC6552oM.l0(arrayListD, 5));
    }

    public static List c(String str, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return Q50.O;
        }
        List listC = AbstractC6552oM.C(AbstractC0450Ei.A(new String[]{str, AbstractC8535vk2.c(str), AbstractC8535vk2.b(str)}));
        HashMap map = new HashMap();
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            for (C5911ly1 c5911ly1 : Z93.j((String) it.next(), arrayList, 0.5f, WR.T)) {
                FS fs = (FS) c5911ly1.O;
                float fFloatValue = ((Number) c5911ly1.P).floatValue();
                Float fValueOf = (Float) map.get(fs);
                if (fValueOf == null) {
                    fValueOf = Float.valueOf(0.0f);
                }
                if (fFloatValue > fValueOf.floatValue()) {
                    map.put(fs, Float.valueOf(fFloatValue));
                }
            }
        }
        List listK0 = AbstractC6552oM.k0(map.entrySet(), new C8751wa(26));
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listK0, 10));
        Iterator it2 = listK0.iterator();
        while (it2.hasNext()) {
            arrayList2.add((FS) ((Map.Entry) it2.next()).getKey());
        }
        return AbstractC6552oM.l0(d(arrayList2), 3);
    }

    public static ArrayList d(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FS fs = (FS) it.next();
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        FS fs2 = (FS) it2.next();
                        if (AbstractC2894ag3.b(fs2.a, fs.a)) {
                            break;
                        }
                        StringBuilder sb = new StringBuilder();
                        String str = fs2.b;
                        int length = str.length();
                        for (int i = 0; i < length; i++) {
                            char cCharAt = str.charAt(i);
                            if ('0' <= cCharAt && cCharAt < ':') {
                                sb.append(cCharAt);
                            }
                        }
                        String strQ0 = AbstractC5868ln2.q0(10, sb.toString());
                        if (strQ0.length() >= 7) {
                            StringBuilder sb2 = new StringBuilder();
                            String str2 = fs.b;
                            int length2 = str2.length();
                            for (int i2 = 0; i2 < length2; i2++) {
                                char cCharAt2 = str2.charAt(i2);
                                if ('0' <= cCharAt2 && cCharAt2 < ':') {
                                    sb2.append(cCharAt2);
                                }
                            }
                            if (strQ0.equals(AbstractC5868ln2.q0(10, sb2.toString()))) {
                                break;
                            }
                        }
                    }
                }
            }
            arrayList.add(fs);
        }
        return arrayList;
    }

    public static EnumC8183uS e(String str) {
        ArrayList arrayListJ = j(k(str));
        if (arrayListJ.isEmpty()) {
            return null;
        }
        Iterator it = arrayListJ.iterator();
        EnumC8183uS enumC8183uS = null;
        while (it.hasNext()) {
            EnumC8183uS enumC8183uSF = f((String) it.next());
            if (enumC8183uSF == null) {
                return null;
            }
            if (enumC8183uS != null && enumC8183uS != enumC8183uSF) {
                return null;
            }
            enumC8183uS = enumC8183uSF;
        }
        return enumC8183uS;
    }

    public static EnumC8183uS f(String str) {
        EnumC8183uS enumC8183uS;
        FU0 fu0 = c;
        EnumC8183uS enumC8183uS2 = (EnumC8183uS) fu0.get(str);
        if (enumC8183uS2 != null) {
            return enumC8183uS2;
        }
        for (String str2 : a) {
            if (str.length() > str2.length() + 1 && AbstractC8011tn2.l(str, str2, false) && (enumC8183uS = (EnumC8183uS) fu0.get(AbstractC5868ln2.B(str2.length(), str))) != null) {
                return enumC8183uS;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r11v1, types: [Q50] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object[], java.util.List[]] */
    public static KS g(String str, ArrayList arrayList) {
        ?? arrayList2;
        KS ksB = b(str, arrayList, true);
        EnumC8183uS enumC8183uSE = e(str);
        if (enumC8183uSE == null) {
            return ksB;
        }
        ArrayList arrayListK = k(str);
        ArrayList arrayListJ = j(arrayListK);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FS fs = (FS) it.next();
            int iC = AbstractC0094Ax.C(i(fs.a, enumC8183uSE));
            if (iC == 0) {
                arrayList3.add(fs);
            } else if (iC == 1) {
                arrayList4.add(fs);
            }
        }
        if (!arrayList3.isEmpty()) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : arrayListK) {
                String str2 = (String) obj;
                int i = 0;
                while (true) {
                    if (i < str2.length()) {
                        if (!Character.isDigit(str2.charAt(i))) {
                            if (!AbstractC8535vk2.b.contains(AbstractC8535vk2.a(str2))) {
                                break;
                            }
                        } else {
                            i++;
                        }
                    }
                    arrayList5.add(obj);
                    break;
                }
            }
            boolean zIsEmpty = arrayList5.isEmpty();
            ?? arrayList6 = Q50.O;
            if (zIsEmpty) {
                arrayList2 = arrayList6;
            } else {
                arrayList2 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (k(((FS) obj2).a).equals(arrayListK)) {
                        arrayList2.add(obj2);
                    }
                }
            }
            if (!arrayList5.isEmpty()) {
                arrayList6 = new ArrayList();
                for (Object obj3 : arrayList3) {
                    ArrayList arrayListK2 = k(((FS) obj3).a);
                    if (arrayList5.isEmpty()) {
                        arrayList6.add(obj3);
                        break;
                    }
                    Iterator it2 = arrayList5.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            arrayList6.add(obj3);
                            break;
                            break;
                        }
                        String str3 = (String) it2.next();
                        if (arrayListK2.isEmpty()) {
                            break;
                        }
                        Iterator it3 = arrayListK2.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            String str4 = (String) it3.next();
                            if (AbstractC2894ag3.b(str4, str3)) {
                                break;
                            }
                            for (int i2 = 0; i2 < str4.length(); i2++) {
                                if (!Character.isDigit(str4.charAt(i2))) {
                                    for (int i3 = 0; i3 < str3.length(); i3++) {
                                        if (!Character.isDigit(str3.charAt(i3))) {
                                            String strG = AbstractC8538vl1.g(str4);
                                            if (strG.length() > 0 && strG.equals(AbstractC8538vl1.g(str3))) {
                                                break;
                                            }
                                            break;
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            ArrayList arrayList7 = new ArrayList();
            for (Object obj4 : arrayList3) {
                if (k(((FS) obj4).a).equals(arrayListJ)) {
                    arrayList7.add(obj4);
                }
            }
            ArrayList arrayList8 = new ArrayList();
            for (Object obj5 : arrayList3) {
                ArrayList arrayListJ2 = j(k(((FS) obj5).a));
                if (!arrayListJ2.isEmpty()) {
                    Iterator it4 = arrayListJ2.iterator();
                    while (it4.hasNext()) {
                        if (arrayListJ.contains((String) it4.next())) {
                            arrayList8.add(obj5);
                            break;
                        }
                    }
                }
            }
            Iterator it5 = AbstractC6820pM.i(new List[]{arrayList2, arrayList6, arrayList7, arrayList8, arrayList3}).iterator();
            while (it5.hasNext()) {
                ArrayList arrayListD = d((List) it5.next());
                if (arrayListD.size() == 1) {
                    return new HS((FS) arrayListD.get(0), 0.9f);
                }
                if (arrayListD.size() > 1) {
                    return new GS(AbstractC6552oM.l0(arrayListD, 5));
                }
            }
        }
        if (!(ksB instanceof HS)) {
            return ((ksB instanceof GS) || arrayList4.isEmpty()) ? ksB : new GS(AbstractC6552oM.l0(d(arrayList4), 5));
        }
        FS fs2 = ((HS) ksB).a;
        return i(fs2.a, enumC8183uSE) != 3 ? ksB : new GS(AbstractC6552oM.l0(d(AbstractC6552oM.c0(arrayList4, Collections.singletonList(fs2))), 5));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092 A[LOOP:3: B:33:0x008c->B:35:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f1 A[LOOP:5: B:49:0x00eb->B:51:0x00f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0121  */
    /* JADX WARN: Code duplicated, block: B:87:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00b2 A[SYNTHETIC] */
    public static String h(String str, ArrayList arrayList) {
        C3449cl0 c3449cl0;
        Object obj;
        Iterator it;
        int length;
        ArrayList arrayList2;
        Iterator it2;
        List listQ = AbstractC8538vl1.q(str);
        if (listQ.isEmpty()) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        String str2 = null;
        while (it3.hasNext()) {
            FS fs = (FS) it3.next();
            Map map = AbstractC8538vl1.a;
            String str3 = fs.a;
            List listQ2 = AbstractC8538vl1.q(str3);
            if (listQ.isEmpty() || listQ.size() > listQ2.size()) {
                c3449cl0 = null;
            } else {
                int size = listQ2.size() - listQ.size();
                int i = -1;
                if (size >= 0) {
                    int i2 = 0;
                    while (true) {
                        int size2 = listQ.size();
                        int i3 = 0;
                        boolean z = false;
                        while (true) {
                            if (i3 < size2) {
                                C8270ul1 c8270ul1 = (C8270ul1) listQ.get(i3);
                                C8270ul1 c8270ul2 = (C8270ul1) listQ2.get(i2 + i3);
                                if (AbstractC8538vl1.m(c8270ul1, c8270ul2, true)) {
                                    if (c8270ul1.d != c8270ul2.d) {
                                        z = true;
                                    }
                                    i3++;
                                }
                            } else if (!z) {
                                c3449cl0 = new C3449cl0(true, (String) null);
                            } else if (i < 0) {
                                i = i2;
                            }
                            if (i2 != size) {
                                i2++;
                            } else if (i >= 0) {
                                it = listQ.iterator();
                                length = 0;
                                while (it.hasNext()) {
                                    length += ((C8270ul1) it.next()).c.length();
                                }
                                if (length < 3) {
                                    c3449cl0 = null;
                                } else {
                                    ArrayList arrayListN = AbstractC8538vl1.n(str3);
                                    arrayList2 = new ArrayList();
                                    for (Object obj2 : arrayListN) {
                                        Map map2 = AbstractC8538vl1.a;
                                        if (AbstractC8538vl1.p(Normalizer.normalize((String) obj2, Normalizer.Form.NFKC)) != null) {
                                            arrayList2.add(obj2);
                                        }
                                    }
                                    if (arrayList2.size() != listQ2.size()) {
                                        arrayList2 = new ArrayList(AbstractC7088qM.r(listQ2, 10));
                                        it2 = listQ2.iterator();
                                        while (it2.hasNext()) {
                                            arrayList2.add(((C8270ul1) it2.next()).a);
                                        }
                                    }
                                    c3449cl0 = new C3449cl0(false, AbstractC6552oM.Q(AbstractC9316yf3.o(i, listQ.size() + i), " ", null, null, new ZW0(7, arrayList2), 30));
                                }
                            } else {
                                c3449cl0 = null;
                            }
                        }
                    }
                } else if (i >= 0) {
                    it = listQ.iterator();
                    length = 0;
                    while (it.hasNext()) {
                        length += ((C8270ul1) it.next()).c.length();
                    }
                    if (length < 3) {
                        c3449cl0 = null;
                    } else {
                        ArrayList arrayListN2 = AbstractC8538vl1.n(str3);
                        arrayList2 = new ArrayList();
                        while (r3.hasNext()) {
                            Map map3 = AbstractC8538vl1.a;
                            if (AbstractC8538vl1.p(Normalizer.normalize((String) obj2, Normalizer.Form.NFKC)) != null) {
                                arrayList2.add(obj2);
                            }
                        }
                        if (arrayList2.size() != listQ2.size()) {
                            arrayList2 = new ArrayList(AbstractC7088qM.r(listQ2, 10));
                            it2 = listQ2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(((C8270ul1) it2.next()).a);
                            }
                        }
                        c3449cl0 = new C3449cl0(false, AbstractC6552oM.Q(AbstractC9316yf3.o(i, listQ.size() + i), " ", null, null, new ZW0(7, arrayList2), 30));
                    }
                } else {
                    c3449cl0 = null;
                }
            }
            if (c3449cl0 == null) {
                obj = null;
            } else {
                if (c3449cl0.b) {
                    return null;
                }
                obj = null;
                String str4 = c3449cl0.a;
                if (str4 != null) {
                    if (str2 == null) {
                        str2 = str4;
                    } else if (!str2.equalsIgnoreCase(str4)) {
                        return null;
                    }
                    arrayList3.add(fs);
                    if (d(arrayList3).size() > 1) {
                        return null;
                    }
                } else {
                    continue;
                }
            }
        }
        return str2;
    }

    public static int i(String str, EnumC8183uS enumC8183uS) {
        ArrayList arrayListJ = j(k(str));
        if (arrayListJ.isEmpty()) {
            return 3;
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListJ, 10));
        Iterator it = arrayListJ.iterator();
        while (it.hasNext()) {
            arrayList.add(f((String) it.next()));
        }
        if (!arrayList.contains(enumC8183uS)) {
            return 3;
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((EnumC8183uS) it2.next()) != enumC8183uS) {
                    return 2;
                }
            }
        }
        return 1;
    }

    public static ArrayList j(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            if (!b.contains(str)) {
                for (int i = 0; i < str.length(); i++) {
                    if (!Character.isDigit(str.charAt(i))) {
                        arrayList2.add(obj);
                        break;
                    }
                }
            }
        }
        return arrayList2;
    }

    public static ArrayList k(String str) {
        String lowerCase = Normalizer.normalize(str, Normalizer.Form.NFC).toLowerCase(Locale.ROOT);
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            int type = Character.getType(cCharAt);
            boolean z = true;
            boolean z2 = type == 6 || type == 8 || type == 7;
            if (cCharAt != 8205 && cCharAt != 8204) {
                z = false;
            }
            if (Character.isLetterOrDigit(cCharAt) || z2 || z) {
                if (!z && (!z2 || sb.length() != 0)) {
                    sb.append(cCharAt);
                }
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
