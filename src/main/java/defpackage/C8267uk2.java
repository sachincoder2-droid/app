package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: uk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8267uk2 {
    public static final FU0 a;
    public static final FU0 b;
    public static final FU0 c;
    public static final Map d;
    public static final Set e;
    public static final Set f;
    public static final Set g;
    public static final Set h;
    public static final Set i;
    public static final Set j;

    static {
        FU0 fu0 = new FU0();
        Iterator it = AbstractC6820pM.i("knight", "knights", "night", "horse", "ghoda", "ghodaa", "ghode", "ghodey", "ghodey", "ghodo", "ghora", "ghore", "घोडा", "घोडे", "घोड", "घोडो").iterator();
        while (it.hasNext()) {
            fu0.put((String) it.next(), 2);
        }
        Iterator it2 = AbstractC6820pM.i("bishop", "bishops", "camel", "oont", "ont", "unt", "oonth", "oont", "uunt", "ऊंट", "उंट", "ऊट", "ऊँट").iterator();
        while (it2.hasNext()) {
            fu0.put((String) it2.next(), 3);
        }
        Iterator it3 = AbstractC6820pM.i("rook", "rooks", "elephant", "haathi", "hathi", "haathee", "hathy", "हाथी", "हाथि").iterator();
        while (it3.hasNext()) {
            fu0.put((String) it3.next(), 4);
        }
        Iterator it4 = AbstractC6820pM.i("queen", "wazir", "vazir", "wazeer", "vajir", "wajir", "rani", "raani", "mantri", "वजीर", "वज़ीर", "रानी", "मंत्री").iterator();
        while (it4.hasNext()) {
            fu0.put((String) it4.next(), 5);
        }
        Iterator it5 = AbstractC6820pM.i("king", "raja", "raaja", "badshah", "badshaah", "राजा", "बादशाह").iterator();
        while (it5.hasNext()) {
            fu0.put((String) it5.next(), 6);
        }
        Iterator it6 = AbstractC6820pM.i("pawn", "pawns", "pyada", "pyaada", "pyade", "pyaade", "piyada", "pyada", "sipahi", "soldier", "प्यादा", "प्यादे", "पियादा", "सिपाही").iterator();
        while (it6.hasNext()) {
            fu0.put((String) it6.next(), 1);
        }
        a = fu0.b();
        FU0 fu1 = new FU0();
        fu1.put("a", 0);
        fu1.put("ay", 0);
        fu1.put("ए", 0);
        fu1.put("b", 1);
        fu1.put("bee", 1);
        fu1.put("be", 1);
        fu1.put("bi", 1);
        fu1.put("बी", 1);
        fu1.put("c", 2);
        fu1.put("see", 2);
        fu1.put("sea", 2);
        fu1.put("si", 2);
        fu1.put("cee", 2);
        fu1.put("सी", 2);
        fu1.put("d", 3);
        fu1.put("dee", 3);
        fu1.put("di", 3);
        fu1.put("डी", 3);
        fu1.put("e", 4);
        fu1.put("ee", 4);
        fu1.put("ई", 4);
        fu1.put("इ", 4);
        fu1.put("f", 5);
        fu1.put("ef", 5);
        fu1.put("eff", 5);
        fu1.put("एफ", 5);
        fu1.put("g", 6);
        fu1.put("gee", 6);
        fu1.put("ji", 6);
        fu1.put("जी", 6);
        fu1.put("h", 7);
        fu1.put("aitch", 7);
        fu1.put("ech", 7);
        fu1.put("etch", 7);
        fu1.put("edge", 7);
        fu1.put("एच", 7);
        b = fu1.b();
        FU0 fu2 = new FU0();
        Iterator it7 = AbstractC6820pM.i("one", "won", "ek", "एक").iterator();
        while (it7.hasNext()) {
            fu2.put((String) it7.next(), 0);
        }
        Iterator it8 = AbstractC6820pM.i("two", "do", "दो").iterator();
        while (it8.hasNext()) {
            fu2.put((String) it8.next(), 1);
        }
        Iterator it9 = AbstractC6820pM.i("three", "tree", "teen", "तीन").iterator();
        while (it9.hasNext()) {
            fu2.put((String) it9.next(), 2);
        }
        Iterator it10 = AbstractC6820pM.i("four", "fore", "char", "chaar", "चार").iterator();
        while (it10.hasNext()) {
            fu2.put((String) it10.next(), 3);
        }
        Iterator it11 = AbstractC6820pM.i("five", "paanch", "panch", "पांच", "पाच").iterator();
        while (it11.hasNext()) {
            fu2.put((String) it11.next(), 4);
        }
        Iterator it12 = AbstractC6820pM.i("six", "chhe", "chhah", "chah", "che", "chhai", "छह", "छः", "छे", "छै").iterator();
        while (it12.hasNext()) {
            fu2.put((String) it12.next(), 5);
        }
        Iterator it13 = AbstractC6820pM.i("seven", "saat", "sat", "सात").iterator();
        while (it13.hasNext()) {
            fu2.put((String) it13.next(), 6);
        }
        Iterator it14 = AbstractC6820pM.i("eight", "aath", "aat", "ate", "आठ").iterator();
        while (it14.hasNext()) {
            fu2.put((String) it14.next(), 7);
        }
        c = fu2.b();
        d = PU0.g(new C5911ly1("to", 1), new C5911ly1("too", 1), new C5911ly1("tu", 1), new C5911ly1("for", 3));
        e = B52.i("x", "takes", "take", "capture", "captures", "kaat", "kaato", "kato", "kaatdo", "kaat", "kaatna", "kaate", "kat", "maar", "maaro", "maro", "maar", "khao", "kha", "khaa", "khaao", "khalo", "काट", "काटो", "काटे", "मार", "मारो", "खा", "खाओ", "mar", "maarde", "maardo", "marde", "mardo", "kaatde", "katde", "katdo", "uda", "udao", "udado", "udade", "kill", "cut", "मारदे", "मारदो", "काटदे", "काटदो", "उडा", "उडाओ", "उडादो", "उडादे");
        f = B52.i("castle", "castling", "castles", "kasal", "kaisal", "kila", "killa", "qila", "kilabandi", "killabandi", "qilabandi", "कैसल", "किला", "किलाबंदी", "किलेबंदी");
        g = B52.i("short", "small", "chhota", "chota", "chhoti", "choti", "छोटा", "छोटी");
        h = B52.i("long", "big", "lamba", "lambi", "bada", "badi", "bara", "लंबा", "लंबी", "लम्बा", "बड़ा", "बडा");
        i = B52.i("promote", "promotion", "promoted", "banao", "bana", "banado", "banaa", "banaye", "banaao", "ban", "become", "बना", "बनाओ", "बनादो", "प्रमोट");
        j = B52.i("se", "say", "sai", "with", "by", "से");
    }

    public static AbstractC7731sk2 a(OJ1 oj1, List list, ArrayList arrayList, int i2) {
        List listC = AbstractC6552oM.C(list);
        if (2 <= i2 && i2 < 6 && !listC.isEmpty()) {
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                if (((((Number) it.next()).intValue() >> 12) & 7) != 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listC) {
                        if (((((Number) obj).intValue() >> 12) & 7) == i2) {
                            arrayList2.add(obj);
                        }
                    }
                    if (!(!arrayList2.isEmpty())) {
                        break;
                    }
                    listC = arrayList2;
                    break;
                }
            }
        }
        if (listC.size() == 1) {
            return new C7463rk2(((Number) listC.get(0)).intValue(), C7191qj1.A(oj1, ((Number) listC.get(0)).intValue(), arrayList));
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(listC, 10));
        Iterator it2 = listC.iterator();
        while (it2.hasNext()) {
            arrayList3.add(C7191qj1.A(oj1, ((Number) it2.next()).intValue(), arrayList));
        }
        return new C6660ok2(arrayList3, listC);
    }

    public static boolean b(OJ1 oj1, int i2) {
        return oj1.a[(i2 >> 6) & 63] != 0 || ((i2 >> 15) & 3) == 2;
    }

    public static boolean c(String str) {
        char cCharAt;
        char cCharAt2;
        return str.length() == 2 && 'a' <= (cCharAt = str.charAt(0)) && cCharAt < 'i' && '1' <= (cCharAt2 = str.charAt(1)) && cCharAt2 < '9';
    }

    public static int d(String str) {
        Object next;
        int iIntValue;
        ArrayList<String> arrayListJ = j(e(str));
        int i2 = 0;
        for (String str2 : arrayListJ) {
            i2++;
            FU0 fu0 = a;
            Integer num = (Integer) fu0.get(str2);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                Iterator it = ((GU0) fu0.entrySet()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    String str3 = (String) ((Map.Entry) next).getKey();
                    if (str3.length() >= 4 && AbstractC8011tn2.u(str2, str3, false) && str2.length() - str3.length() <= 3) {
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                Integer num2 = entry != null ? (Integer) entry.getValue() : null;
                iIntValue = num2 != null ? num2.intValue() : 0;
            }
            if (iIntValue != 0) {
                if (AbstractC6552oM.B(j, AbstractC6552oM.L(i2, arrayListJ))) {
                    return iIntValue;
                }
                if (!fu0.containsKey(str2) && (AbstractC8011tn2.l(str2, "se", false) || AbstractC8011tn2.l(str2, "से", false))) {
                    return iIntValue;
                }
            }
        }
        return 0;
    }

    public static String e(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 8);
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (2406 <= cCharAt && cCharAt < 2416) {
                sb.append((char) (cCharAt - 2358));
            } else if (cCharAt != 2364) {
                if (cCharAt == 2305) {
                    sb.append((char) 2306);
                } else if (cCharAt == 2396) {
                    sb.append((char) 2337);
                } else if (cCharAt == 2395) {
                    sb.append((char) 2332);
                } else if (cCharAt == 2397) {
                    sb.append((char) 2338);
                } else {
                    sb.append(cCharAt);
                }
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        Iterator it = AbstractC6820pM.i("o-o-o", "0-0-0").iterator();
        while (it.hasNext()) {
            lowerCase = AbstractC8011tn2.r(lowerCase, (String) it.next(), " castle long ", false);
        }
        Iterator it2 = AbstractC6820pM.i("o-o", "0-0").iterator();
        while (it2.hasNext()) {
            lowerCase = AbstractC8011tn2.r(lowerCase, (String) it2.next(), " castle short ", false);
        }
        return AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(lowerCase, "king side", " short ", false), "kingside", " short ", false), "queen side", " long ", false), "queenside", " long ", false);
    }

    /* JADX WARN: Code duplicated, block: B:251:0x0400  */
    /* JADX WARN: Code duplicated, block: B:252:0x0409  */
    /* JADX WARN: Code duplicated, block: B:348:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:95:0x0192  */
    /* JADX WARN: Code duplicated, block: B:96:0x0198  */
    public static AbstractC7731sk2 f(OJ1 oj1, String str, boolean z) {
        Object next;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object next2;
        int i2;
        Object next3;
        List listC;
        boolean z6;
        Integer num;
        int iIntValue;
        Object next4;
        Object next5;
        C7999tk2 c7999tk2;
        ArrayList arrayList;
        ArrayList arrayListI = i(str);
        boolean zIsEmpty = arrayListI.isEmpty();
        C7196qk2 c7196qk2 = C7196qk2.a;
        if (zIsEmpty) {
            return c7196qk2;
        }
        if (z) {
            return new C6928pk2(7, 0, 14);
        }
        ArrayList arrayListG = oj1.g();
        if (arrayListG.isEmpty()) {
            return new C6928pk2(7, 0, 14);
        }
        Iterator it = arrayListI.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C7999tk2) next).a != 10);
        C7999tk2 c7999tk3 = (C7999tk2) next;
        if (c7999tk3 != null) {
            String str2 = c7999tk3.c;
            List listC2 = AbstractC6552oM.C(AbstractC6552oM.c0(str2.charAt(0) == 'b' ? C7191qj1.G(oj1, "B".concat(str2.substring(1)), arrayListG) : Q50.O, C7191qj1.G(oj1, (!AbstractC5868ln2.y("nrqk", str2.charAt(0)) || str2.length() < 3 || str2.charAt(0) == 'b') ? str2 : Character.toUpperCase(str2.charAt(0)) + str2.substring(1), arrayListG)));
            return listC2.isEmpty() ^ true ? a(oj1, listC2, arrayListG, 0) : new C6928pk2(5, 0, 14);
        }
        if (arrayListI.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it2 = arrayListI.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z2 = false;
                break;
            }
            if (((C7999tk2) it2.next()).a == 6) {
                z2 = true;
                break;
            }
        }
        if (arrayListI.isEmpty()) {
            z3 = false;
            break;
        }
        Iterator it3 = arrayListI.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z3 = false;
                break;
            }
            if (((C7999tk2) it3.next()).a == 7) {
                z3 = true;
                break;
            }
        }
        if (arrayListI.isEmpty()) {
            z4 = false;
            break;
        }
        Iterator it4 = arrayListI.iterator();
        while (true) {
            if (!it4.hasNext()) {
                z4 = false;
                break;
            }
            if (((C7999tk2) it4.next()).a == 8) {
                z4 = true;
                break;
            }
        }
        if (z2) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayListG) {
                if (((((Number) obj).intValue() >> 15) & 3) == 3) {
                    arrayList2.add(obj);
                }
            }
            if (!z3 || z4) {
                if (z4 && !z3) {
                    arrayList = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (((((Number) obj2).intValue() >> 6) & 7) == 2) {
                            arrayList.add(obj2);
                        }
                    }
                }
                return arrayList2.isEmpty() ? new C6928pk2(6, 0, 14) : a(oj1, arrayList2, arrayListG, 0);
            }
            arrayList = new ArrayList();
            for (Object obj3 : arrayList2) {
                if (((((Number) obj3).intValue() >> 6) & 7) == 6) {
                    arrayList.add(obj3);
                }
            }
            arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : arrayListI) {
            if (((C7999tk2) obj4).a == 1) {
                arrayList3.add(obj4);
            }
        }
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            arrayList4.add(Integer.valueOf(((C7999tk2) it5.next()).b));
        }
        if (arrayListI.isEmpty()) {
            z5 = false;
            break;
        }
        Iterator it6 = arrayListI.iterator();
        while (true) {
            if (!it6.hasNext()) {
                z5 = false;
                break;
            }
            if (((C7999tk2) it6.next()).a == 5) {
                z5 = true;
                break;
            }
        }
        Iterator it7 = arrayListI.iterator();
        int i3 = 0;
        while (true) {
            if (!it7.hasNext()) {
                i3 = -1;
                break;
            }
            if (((C7999tk2) it7.next()).a == 9) {
                break;
            }
            i3++;
        }
        Iterator it8 = arrayListI.iterator();
        while (true) {
            if (!it8.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it8.next();
            C7999tk2 c7999tk4 = (C7999tk2) next2;
            if (c7999tk4.a == 9 && c7999tk4.b != 0) {
                break;
            }
        }
        C7999tk2 c7999tk5 = (C7999tk2) next2;
        int i4 = c7999tk5 != null ? c7999tk5.b : 0;
        C2494Xz0 c2494Xz0V0 = AbstractC6552oM.v0(arrayListI);
        ArrayList arrayList5 = new ArrayList();
        Iterator it9 = c2494Xz0V0.iterator();
        while (true) {
            B30 b30 = (B30) it9;
            if (!b30.P.hasNext()) {
                break;
            }
            Object next6 = b30.next();
            if (((C7999tk2) ((C2390Wz0) next6).b).a == 4) {
                arrayList5.add(next6);
            }
        }
        if (i3 >= 0 && i4 == 0 && (!arrayList5.isEmpty())) {
            Iterator it10 = arrayList5.iterator();
            if (it10.hasNext()) {
                next4 = it10.next();
                if (it10.hasNext()) {
                    int iAbs = Math.abs(((C2390Wz0) next4).a - i3);
                    do {
                        Object next7 = it10.next();
                        int iAbs2 = Math.abs(((C2390Wz0) next7).a - i3);
                        if (iAbs > iAbs2) {
                            iAbs = iAbs2;
                            next4 = next7;
                        }
                    } while (it10.hasNext());
                }
            } else {
                next4 = null;
            }
            C2390Wz0 c2390Wz0 = (C2390Wz0) next4;
            int i5 = ((C7999tk2) c2390Wz0.b).b;
            Iterator it11 = arrayList5.iterator();
            do {
                if (!it11.hasNext()) {
                    next5 = null;
                    break;
                }
                next5 = it11.next();
            } while (((C2390Wz0) next5).a == c2390Wz0.a);
            C2390Wz0 c2390Wz1 = (C2390Wz0) next5;
            i2 = (c2390Wz1 == null || (c7999tk2 = (C7999tk2) c2390Wz1.b) == null) ? 1 : c7999tk2.b;
            i4 = i5;
        } else {
            i2 = arrayList5.isEmpty() ^ true ? ((C7999tk2) ((C2390Wz0) AbstractC6552oM.I(arrayList5)).b).b : 0;
        }
        Iterator it12 = arrayListI.iterator();
        do {
            if (!it12.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it12.next();
        } while (((C7999tk2) next3).a != 2);
        C7999tk2 c7999tk6 = (C7999tk2) next3;
        int i6 = c7999tk6 != null ? c7999tk6.b : -1;
        int size = arrayList4.size();
        int[] iArr = oj1.a;
        if (size >= 2) {
            int iIntValue2 = ((Number) arrayList4.get(0)).intValue();
            int iIntValue3 = ((Number) AbstractC1329Mu.d(arrayList4, 1)).intValue();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj5 : arrayListG) {
                int iIntValue4 = ((Number) obj5).intValue();
                if ((iIntValue4 & 63) == iIntValue2 && ((iIntValue4 >> 6) & 63) == iIntValue3) {
                    arrayList6.add(obj5);
                }
            }
            if (!(!arrayList6.isEmpty())) {
                int i7 = iArr[iIntValue2];
                if (i7 == 0) {
                    return new C6928pk2(1, 0, iIntValue2, iIntValue3);
                }
                if ((i7 >> 3) != oj1.b) {
                    return new C6928pk2(2, i7 & 7, iIntValue2, iIntValue3);
                }
                int[] iArr2 = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
                int iK = oj1.k(iArr2, false);
                for (int i8 = 0; i8 < iK; i8++) {
                    int iIntValue5 = Integer.valueOf(iArr2[i8]).intValue();
                    if (Boolean.valueOf((iIntValue5 & 63) == iIntValue2 && ((iIntValue5 >> 6) & 63) == iIntValue3).booleanValue()) {
                        z6 = true;
                        return z6 ? new C6928pk2(4, i7 & 7, iIntValue2, iIntValue3) : new C6928pk2(3, i7 & 7, iIntValue2, iIntValue3);
                    }
                }
                z6 = false;
                if (z6) {
                }
            }
            Integer numValueOf = Integer.valueOf(i4);
            if (2 > i4 || i4 >= 6) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                Integer numValueOf2 = Integer.valueOf(i2);
                if (2 > i2 || i2 >= 6) {
                    num = null;
                } else {
                    if (!arrayList6.isEmpty()) {
                        Iterator it13 = arrayList6.iterator();
                        while (true) {
                            if (it13.hasNext()) {
                                if (((((Number) it13.next()).intValue() >> 12) & 7) == 0) {
                                    num = null;
                                }
                            }
                        }
                    }
                    num = numValueOf2;
                }
                iIntValue = num != null ? num.intValue() : 0;
            }
            return a(oj1, arrayList6, arrayListG, iIntValue);
        }
        if (arrayList4.size() != 1) {
            if (arrayList5.size() >= 2 && i3 < 0) {
                int i9 = ((C7999tk2) ((C2390Wz0) arrayList5.get(0)).b).b;
                int i10 = ((C7999tk2) ((C2390Wz0) arrayList5.get(1)).b).b;
                ArrayList arrayListG2 = g(arrayListG, oj1, i9, i10);
                ArrayList arrayListG3 = g(arrayListG, oj1, i10, i9);
                int iD = d(str);
                if (iD == i9) {
                    boolean zIsEmpty2 = arrayListG2.isEmpty();
                    listC = arrayListG2;
                    if (zIsEmpty2) {
                        listC = arrayListG3;
                    }
                } else if (iD == i10) {
                    listC = arrayListG2;
                    if (!arrayListG3.isEmpty()) {
                        listC = arrayListG3;
                    }
                } else {
                    listC = AbstractC6552oM.C(AbstractC6552oM.c0(arrayListG3, arrayListG2));
                }
                return listC.isEmpty() ? new C6928pk2(5, i9, 12) : a(oj1, listC, arrayListG, i4);
            }
            if (!z5) {
                return c7196qk2;
            }
            ArrayList arrayList7 = new ArrayList();
            for (Object obj6 : arrayListG) {
                if (b(oj1, ((Number) obj6).intValue())) {
                    arrayList7.add(obj6);
                }
            }
            if (i2 == 0) {
                if (i6 >= 0) {
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj7 : arrayList7) {
                        if ((((Number) obj7).intValue() & 7) == i6) {
                            arrayList8.add(obj7);
                        }
                    }
                    if (!arrayList8.isEmpty()) {
                        arrayList7 = arrayList8;
                    }
                }
                return arrayList7.isEmpty() ? new C6928pk2(5, i2, 12) : a(oj1, arrayList7, arrayListG, i4);
            }
            ArrayList arrayList9 = new ArrayList();
            for (Object obj8 : arrayList7) {
                if ((iArr[((Number) obj8).intValue() & 63] & 7) == i2) {
                    arrayList9.add(obj8);
                }
            }
            ArrayList arrayList10 = new ArrayList();
            for (Object obj9 : arrayList7) {
                if (k(oj1, ((Number) obj9).intValue()) == i2) {
                    arrayList10.add(obj9);
                }
            }
            if (d(str) != i2 ? !arrayList10.isEmpty() : arrayList9.isEmpty()) {
                arrayList9 = arrayList10;
            }
            if (i6 >= 0) {
                ArrayList arrayList11 = new ArrayList();
                for (Object obj10 : arrayList9) {
                    if ((((Number) obj10).intValue() & 7) == i6) {
                        arrayList11.add(obj10);
                    }
                }
                if (!arrayList11.isEmpty()) {
                    arrayList9 = arrayList11;
                }
            }
            return arrayList9.isEmpty() ? new C6928pk2(5, i2, 12) : a(oj1, arrayList9, arrayListG, i4);
        }
        int iIntValue6 = ((Number) arrayList4.get(0)).intValue();
        ArrayList arrayList12 = new ArrayList();
        for (Object obj11 : arrayListG) {
            if (((((Number) obj11).intValue() >> 6) & 63) == iIntValue6) {
                arrayList12.add(obj11);
            }
        }
        if (z5) {
            ArrayList arrayList13 = new ArrayList();
            for (Object obj12 : arrayList12) {
                if (b(oj1, ((Number) obj12).intValue())) {
                    arrayList13.add(obj12);
                }
            }
            arrayList12 = arrayList13;
        }
        if (i6 >= 0) {
            ArrayList arrayList14 = new ArrayList();
            for (Object obj13 : arrayList12) {
                if ((((Number) obj13).intValue() & 7) == i6) {
                    arrayList14.add(obj13);
                }
            }
            ArrayList arrayList15 = new ArrayList();
            for (Object obj14 : arrayList14) {
                if ((iArr[((Number) obj14).intValue() & 63] & 7) == 1) {
                    arrayList15.add(obj14);
                }
            }
            if (i2 == 0 && (!arrayList15.isEmpty())) {
                arrayList12 = arrayList15;
            } else if (!arrayList14.isEmpty()) {
                arrayList12 = arrayList14;
            }
        }
        if (i2 != 0) {
            ArrayList arrayList16 = new ArrayList();
            for (Object obj15 : arrayList12) {
                if ((iArr[((Number) obj15).intValue() & 63] & 7) == i2) {
                    arrayList16.add(obj15);
                }
            }
            if (arrayList16.isEmpty() && i4 == 0 && 2 <= i2 && i2 < 6) {
                ArrayList arrayList17 = new ArrayList();
                for (Object obj16 : arrayList12) {
                    if (((((Number) obj16).intValue() >> 12) & 7) == i2) {
                        arrayList17.add(obj16);
                    }
                }
                if (!arrayList17.isEmpty()) {
                    return a(oj1, arrayList17, arrayListG, i2);
                }
            }
            arrayList12 = arrayList16;
        }
        if (!arrayList12.isEmpty()) {
            return a(oj1, arrayList12, arrayListG, i4);
        }
        if (i2 != 0) {
            C7161qd1 c7161qd1 = new C7161qd1(iIntValue6, oj1, i2);
            int[] iArr3 = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
            boolean z7 = false;
            int iK2 = oj1.k(iArr3, false);
            for (int i11 = 0; i11 < iK2; i11++) {
                if (((Boolean) c7161qd1.k(Integer.valueOf(iArr3[i11]))).booleanValue()) {
                    z7 = true;
                    break;
                }
            }
            if (z7) {
                return new C6928pk2(4, i2, -1, iIntValue6);
            }
        }
        if (i2 != 0) {
            return new C6928pk2(3, i2, -1, iIntValue6);
        }
        int[] iArr4 = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        int iK3 = oj1.k(iArr4, false);
        for (int i12 = 0; i12 < iK3; i12++) {
            if (((iArr4[i12] >> 6) & 63) == iIntValue6) {
                return new C6928pk2(4, 0, -1, iIntValue6);
            }
        }
        return new C6928pk2(5, 0, -1, iIntValue6);
    }

    public static final ArrayList g(ArrayList arrayList, OJ1 oj1, int i2, int i3) {
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            int iIntValue = ((Number) obj).intValue();
            if (b(oj1, iIntValue)) {
                if ((oj1.a[iIntValue & 63] & 7) == i2 && k(oj1, iIntValue) == i3) {
                    arrayList2.add(obj);
                }
            }
        }
        return arrayList2;
    }

    public static int h(String str) {
        ArrayList arrayListI = i(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListI) {
            if (((C7999tk2) obj).a == 1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((C7999tk2) it.next()).b));
        }
        List listC = AbstractC6552oM.C(arrayList2);
        if (listC.size() == 1) {
            return ((Number) listC.get(0)).intValue();
        }
        return -1;
    }

    public static ArrayList i(String str) {
        char cN;
        char cCharAt;
        ArrayList arrayListJ = j(e(str));
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                ArrayList arrayList2 = new ArrayList();
                int i2 = 0;
                while (i2 < arrayList.size()) {
                    C7999tk2 c7999tk2 = (C7999tk2) arrayList.get(i2);
                    int i3 = i2 + 1;
                    C7999tk2 c7999tk3 = (C7999tk2) AbstractC6552oM.L(i3, arrayList);
                    if (c7999tk2.a == 2) {
                        if ((c7999tk3 != null ? c7999tk3.a : 0) == 3) {
                            arrayList2.add(new C7999tk2(1, (c7999tk3.b * 8) + c7999tk2.b, 4, null));
                            i2 += 2;
                        }
                    }
                    arrayList2.add(c7999tk2);
                    i2 = i3;
                }
                return arrayList2;
            }
            String str2 = (String) it.next();
            if (f.contains(str2)) {
                arrayList.add(new C7999tk2(6, 0, 6, null));
            } else if (g.contains(str2)) {
                arrayList.add(new C7999tk2(7, 0, 6, null));
            } else if (h.contains(str2)) {
                arrayList.add(new C7999tk2(8, 0, 6, null));
            } else if (i.contains(str2)) {
                arrayList.add(new C7999tk2(9, 0, 6, null));
            } else {
                int i4 = 5;
                if (e.contains(str2)) {
                    arrayList.add(new C7999tk2(5, 0, 6, null));
                } else {
                    char c2 = 'a';
                    if (c(str2)) {
                        int i5 = -1;
                        if (str2.length() == 2) {
                            int lowerCase = Character.toLowerCase(str2.charAt(0)) - 'a';
                            int iCharAt = str2.charAt(1) - '1';
                            if (lowerCase >= 0 && lowerCase < 8 && iCharAt >= 0 && iCharAt < 8) {
                                i5 = (iCharAt * 8) + lowerCase;
                            }
                        }
                        arrayList.add(new C7999tk2(1, i5, 4, null));
                    } else if (str2.length() == 4 && c(str2.substring(0, 2)) && c(str2.substring(2))) {
                        arrayList.add(new C7999tk2(1, Y43.b(str2.substring(0, 2)), 4, null));
                        arrayList.add(new C7999tk2(1, Y43.b(str2.substring(2)), 4, null));
                    } else if (str2.length() == 5 && c(str2.substring(0, 2)) && c(str2.substring(2, 4)) && AbstractC5868ln2.y("nbrq", str2.charAt(4))) {
                        arrayList.add(new C7999tk2(1, Y43.b(str2.substring(0, 2)), 4, null));
                        arrayList.add(new C7999tk2(1, Y43.b(str2.substring(2, 4)), 4, null));
                        arrayList.add(new C7999tk2(9, AbstractC5868ln2.K(" pnbrqk", str2.charAt(4), 0, false, 6), 4, null));
                    } else {
                        if (str2.length() >= 3) {
                            List listI = AbstractC5868ln2.y("nbrqk", str2.charAt(0)) ? AbstractC6820pM.i(0, 1) : Collections.singletonList(0);
                            if (!listI.isEmpty()) {
                                Iterator it2 = listI.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        int iIntValue = ((Number) it2.next()).intValue();
                                        String strR = AbstractC8011tn2.r(str2.substring(iIntValue), "=", "", false);
                                        boolean zY = AbstractC5868ln2.y(strR, 'x');
                                        String strR2 = AbstractC8011tn2.r(strR, "x", "", false);
                                        boolean z = strR2.length() >= 3 && AbstractC5868ln2.y("nbrq", AbstractC5868ln2.N(strR2)) && Character.isDigit(strR2.charAt(strR2.length() - 2));
                                        if (z) {
                                            strR2 = AbstractC5868ln2.B(1, strR2);
                                        }
                                        int length = strR2.length();
                                        if (2 <= length && length < i4 && c(AbstractC5868ln2.q0(2, strR2))) {
                                            String strB = AbstractC5868ln2.B(2, strR2);
                                            int i6 = 0;
                                            while (true) {
                                                if (i6 < strB.length()) {
                                                    char cCharAt2 = strB.charAt(i6);
                                                    if ((c2 <= cCharAt2 && cCharAt2 < 'i') || ('1' <= cCharAt2 && cCharAt2 < '9')) {
                                                        i6++;
                                                        c2 = 'a';
                                                    }
                                                } else if (iIntValue == 1 || zY || z || AbstractC5868ln2.y(str2, '=')) {
                                                    arrayList.add(new C7999tk2(10, 0, 2, str2));
                                                }
                                            }
                                        }
                                        i4 = 5;
                                        c2 = 'a';
                                    }
                                }
                            }
                        }
                        FU0 fu0 = a;
                        if (fu0.containsKey(str2)) {
                            arrayList.add(new C7999tk2(4, ((Number) PU0.d(str2, fu0)).intValue(), 4, null));
                        } else {
                            Set setKeySet = fu0.keySet();
                            if (!setKeySet.isEmpty()) {
                                Iterator it3 = setKeySet.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        String str3 = (String) it3.next();
                                        if (str3.length() >= 4 && AbstractC8011tn2.u(str2, str3, false) && str2.length() - str3.length() <= 3) {
                                            Iterator it4 = fu0.entrySet().iterator();
                                            while (true) {
                                                if (!it4.hasNext()) {
                                                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                                }
                                                Map.Entry entry = (Map.Entry) it4.next();
                                                String str4 = (String) entry.getKey();
                                                if (str4.length() >= 4 && AbstractC8011tn2.u(str2, str4, false)) {
                                                    arrayList.add(new C7999tk2(4, ((Number) entry.getValue()).intValue(), 4, null));
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (str2.length() != 1 || '1' > (cCharAt = str2.charAt(0)) || cCharAt >= '9') {
                                FU0 fu1 = b;
                                if (fu1.containsKey(str2)) {
                                    arrayList.add(new C7999tk2(2, ((Number) PU0.d(str2, fu1)).intValue(), 4, null));
                                } else {
                                    FU0 fu2 = c;
                                    if (fu2.containsKey(str2)) {
                                        arrayList.add(new C7999tk2(3, ((Number) PU0.d(str2, fu2)).intValue(), 4, null));
                                    } else {
                                        Map map = d;
                                        if (map.containsKey(str2)) {
                                            C7999tk2 c7999tk4 = (C7999tk2) AbstractC6552oM.S(arrayList);
                                            if ((c7999tk4 != null ? c7999tk4.a : 0) == 2) {
                                                arrayList.add(new C7999tk2(3, ((Number) PU0.d(str2, map)).intValue(), 4, null));
                                            }
                                        }
                                        if (str2.length() >= 2 && '1' <= (cN = AbstractC5868ln2.N(str2)) && cN < '9' && fu1.containsKey(AbstractC5868ln2.B(1, str2))) {
                                            arrayList.add(new C7999tk2(1, ((AbstractC5868ln2.N(str2) - '1') * 8) + ((Number) PU0.d(AbstractC5868ln2.B(1, str2), fu1)).intValue(), 4, null));
                                        }
                                    }
                                }
                            } else {
                                arrayList.add(new C7999tk2(3, str2.charAt(0) - '1', 4, null));
                            }
                        }
                    }
                }
            }
        }
    }

    public static ArrayList j(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            boolean z = 2304 <= cCharAt && cCharAt < 2432 && cCharAt != 2404 && cCharAt != 2405;
            if (Character.isLetterOrDigit(cCharAt) || cCharAt == '=' || z) {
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

    public static int k(OJ1 oj1, int i2) {
        if (((i2 >> 15) & 3) == 2) {
            return 1;
        }
        return oj1.a[(i2 >> 6) & 63] & 7;
    }
}
