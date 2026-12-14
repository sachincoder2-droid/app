package defpackage;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;

/* JADX INFO: renamed from: fT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4170fT {
    public static final C4170fT a = new C4170fT();
    public static final Set b = B52.i("last", "latest", "abhi wala", "ye wala", "yeh wala", "naya wala", "this", "it");
    public static final Set c = B52.i("aaj", "today", "aaj ka", "aajka");
    public static final Set d = B52.i("kal", "tomorrow");
    public static final Set e = B52.i("st", "nd", "rd", "th", "wa", "va", "wan", "wala");
    public static final Set f = B52.i("wala", "wali", "wale", "vala", "vali", "ka", "ki", "ke", "post", "reel", "carousel", "story", "item", "content", "row", "the", "one", "no", "number", "wla");
    public static final Map g = PU0.g(new C5911ly1("pehla", 1), new C5911ly1("pehle", 1), new C5911ly1("pahla", 1), new C5911ly1("first", 1), new C5911ly1("doosra", 2), new C5911ly1("dusra", 2), new C5911ly1("doosre", 2), new C5911ly1("dusre", 2), new C5911ly1("second", 2), new C5911ly1("teesra", 3), new C5911ly1("tisra", 3), new C5911ly1("teesre", 3), new C5911ly1("tisre", 3), new C5911ly1("third", 3), new C5911ly1("chautha", 4), new C5911ly1("chauthe", 4), new C5911ly1("fourth", 4), new C5911ly1("paanchva", 5), new C5911ly1("panchva", 5), new C5911ly1("paanchwa", 5), new C5911ly1("fifth", 5), new C5911ly1("chhatha", 6), new C5911ly1("chatha", 6), new C5911ly1("sixth", 6), new C5911ly1("saatva", 7), new C5911ly1("satva", 7), new C5911ly1("saatwa", 7), new C5911ly1("seventh", 7));

    public static AbstractC9331yi3 a(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? new ZS(AbstractC6552oM.l0(list, 6)) : new C3100bT((XS) list.get(0));
        }
        return C2832aT.a;
    }

    public static int b(long j, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        return calendar.get(6) + (calendar.get(1) * 1000);
    }

    public static ArrayList c(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((XS) obj).o > 0) {
                arrayList.add(obj);
            }
        }
        List listK0 = AbstractC6552oM.k0(arrayList, B52.b(WR.U, WR.V));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((XS) obj2).o <= 0) {
                arrayList2.add(obj2);
            }
        }
        return AbstractC6552oM.c0(AbstractC6552oM.k0(arrayList2, new C8751wa(29)), listK0);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0259  */
    /* JADX WARN: Code duplicated, block: B:150:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:320:0x02cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x02c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:? A[LOOP:16: B:151:0x02a8->B:322:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object, java.util.ArrayList] */
    public static AbstractC9331yi3 d(List list, String str, long j, TimeZone timeZone) {
        ?? r14;
        Integer num;
        Integer numValueOf;
        int i;
        String strSubstring;
        Iterable iterable;
        Iterator it;
        Iterator it2;
        String strSubstring2;
        Object next;
        int i2 = 0;
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        C2832aT c2832aT = C2832aT.a;
        if (length == 0 || list.isEmpty()) {
            return c2832aT;
        }
        ArrayList arrayListC = c(list);
        Long lK = AbstractC7743sn2.k(lowerCase);
        if (lK != null) {
            long jLongValue = lK.longValue();
            Iterator it3 = arrayListC.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (((XS) next).a != jLongValue);
            XS xs = (XS) next;
            if (xs != null) {
                return new C3100bT(xs);
            }
        }
        if (b.contains(lowerCase)) {
            Iterator it4 = list.iterator();
            if (!it4.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next2 = it4.next();
            if (it4.hasNext()) {
                long j2 = ((XS) next2).a;
                do {
                    Object next3 = it4.next();
                    long j3 = ((XS) next3).a;
                    if (j2 < j3) {
                        next2 = next3;
                        j2 = j3;
                    }
                } while (it4.hasNext());
            }
            return new C3100bT((XS) next2);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListC) {
            if (((XS) obj).b().equalsIgnoreCase(AbstractC5868ln2.s0(str).toString())) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            return a(arrayList);
        }
        List listD0 = AbstractC5868ln2.d0(lowerCase, new char[]{' '}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = listD0.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            r14 = f;
            if (!zHasNext) {
                break;
            }
            Object next4 = it5.next();
            String str2 = (String) next4;
            if (str2.length() > 0 && !r14.contains(str2)) {
                arrayList2.add(next4);
            }
        }
        String strQ = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
        ?? arrayList3 = new ArrayList();
        for (Object obj2 : arrayListC) {
            if (AbstractC5868ln2.x(((XS) obj2).b(), lowerCase, true)) {
                arrayList3.add(obj2);
            }
        }
        if (arrayList3.isEmpty()) {
            if (strQ.length() <= 0 || strQ.equals(lowerCase)) {
                arrayList3 = Q50.O;
            } else {
                arrayList3 = new ArrayList();
                for (Object obj3 : arrayListC) {
                    if (AbstractC5868ln2.x(((XS) obj3).b(), strQ, true)) {
                        arrayList3.add(obj3);
                    }
                }
            }
        }
        List listD1 = AbstractC5868ln2.d0(lowerCase, new char[]{' ', '-', '#'}, 0, 6);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : listD1) {
            String str3 = (String) obj4;
            if (str3.length() > 0 && !r14.contains(str3)) {
                arrayList4.add(obj4);
            }
        }
        boolean zIsEmpty = arrayList4.isEmpty();
        ?? r11 = g;
        ?? r15 = e;
        ?? r7 = d;
        ?? r1 = c;
        if (!zIsEmpty) {
            if (arrayList4.isEmpty()) {
                i2 = 1;
            } else {
                Iterator it6 = arrayList4.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        String str4 = (String) it6.next();
                        if (r11.containsKey(str4) || r1.contains(str4) || r7.contains(str4) || AbstractC2894ag3.b(str4, "day") || AbstractC2894ag3.b(str4, "din")) {
                            it2 = it6;
                        } else {
                            int length2 = str4.length();
                            while (true) {
                                if (i2 >= length2) {
                                    strSubstring2 = str4;
                                    break;
                                }
                                if (!Character.isDigit(str4.charAt(i2))) {
                                    strSubstring2 = str4.substring(0, i2);
                                    break;
                                }
                                i2++;
                                length2 = length2;
                            }
                            if (strSubstring2.length() > 0) {
                                it2 = it6;
                                if (strSubstring2.length() <= 2) {
                                    String strA = AbstractC5868ln2.A(strSubstring2.length(), str4);
                                    if (strA.length() != 0 && !r15.contains(strA)) {
                                    }
                                }
                            }
                            i2 = 0;
                        }
                        it6 = it2;
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                }
            }
        }
        if ((!arrayList3.isEmpty()) && i2 == 0) {
            return a(arrayList3);
        }
        if (i2 != 0 || (arrayList3.isEmpty() && arrayList2.size() <= 3)) {
            Iterable iterable2 = (Iterable) r1;
            if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                iterable = (Iterable) r7;
                if (!(iterable instanceof Collection)) {
                    it = iterable.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            num = null;
                            break;
                        }
                        if (AbstractC5868ln2.d0(lowerCase, new char[]{' '}, 0, 6).contains((String) it.next())) {
                            num = 1;
                            break;
                        }
                    }
                } else {
                    it = iterable.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            num = null;
                            break;
                        }
                        if (AbstractC5868ln2.d0(lowerCase, new char[]{' '}, 0, 6).contains((String) it.next())) {
                            num = 1;
                            break;
                        }
                    }
                }
            } else {
                Iterator it7 = iterable2.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        iterable = (Iterable) r7;
                        if (!(iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                            num = null;
                            break;
                        }
                        it = iterable.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                num = null;
                                break;
                            }
                            if (AbstractC5868ln2.d0(lowerCase, new char[]{' '}, 0, 6).contains((String) it.next())) {
                                num = 1;
                                break;
                            }
                        }
                    } else if (AbstractC5868ln2.d0(lowerCase, new char[]{' '}, 0, 6).contains((String) it7.next())) {
                        num = 0;
                    }
                }
            }
            if (num != null) {
                int iIntValue = num.intValue();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj5 : arrayListC) {
                    long j4 = ((XS) obj5).o;
                    if (j4 > 0) {
                        Calendar calendar = Calendar.getInstance(timeZone);
                        calendar.setTimeInMillis(j);
                        calendar.add(6, iIntValue);
                        if (b(j4, timeZone) == b(calendar.getTimeInMillis(), timeZone)) {
                            arrayList5.add(obj5);
                        }
                    }
                }
                return a(arrayList5);
            }
            Iterator it8 = AbstractC5868ln2.d0(lowerCase, new char[]{' ', '-', '#'}, 0, 6).iterator();
            while (true) {
                if (!it8.hasNext()) {
                    numValueOf = null;
                    break;
                }
                String str5 = (String) it8.next();
                Integer num2 = (Integer) r11.get(str5);
                if (num2 != null) {
                    numValueOf = Integer.valueOf(num2.intValue());
                    break;
                }
                int length3 = str5.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length3) {
                        strSubstring = str5;
                        break;
                    }
                    if (!Character.isDigit(str5.charAt(i3))) {
                        strSubstring = str5.substring(0, i3);
                        break;
                    }
                    i3++;
                }
                if (strSubstring.length() > 0 && strSubstring.length() <= 2) {
                    String strA2 = AbstractC5868ln2.A(strSubstring.length(), str5);
                    if (strA2.length() == 0 || r15.contains(strA2)) {
                        numValueOf = Integer.valueOf(Integer.parseInt(strSubstring));
                        break;
                    }
                }
            }
            if (numValueOf != null) {
                int iIntValue2 = numValueOf.intValue();
                ArrayList arrayList6 = new ArrayList();
                for (Object obj6 : arrayListC) {
                    if (((XS) obj6).o > 0) {
                        arrayList6.add(obj6);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj7 : arrayList6) {
                    Integer numValueOf2 = Integer.valueOf(b(((XS) obj7).o, timeZone));
                    ?? arrayList7 = linkedHashMap.get(numValueOf2);
                    if (arrayList7 == null) {
                        arrayList7 = new ArrayList();
                        linkedHashMap.put(numValueOf2, arrayList7);
                    }
                    ((List) arrayList7).add(obj7);
                }
                List listQ0 = AbstractC6552oM.q0(new TreeMap(linkedHashMap).values());
                if (AbstractC5868ln2.x(lowerCase, "day", false) || AbstractC5868ln2.x(lowerCase, "din", false)) {
                    i = 1;
                    if (1 <= iIntValue2 && iIntValue2 <= listQ0.size()) {
                        return a((List) listQ0.get(iIntValue2 - 1));
                    }
                } else {
                    i = 1;
                }
                if (i <= iIntValue2 && iIntValue2 <= arrayListC.size()) {
                    return new C3100bT((XS) arrayListC.get(iIntValue2 - i));
                }
            } else {
                i = 1;
            }
        } else {
            i = 1;
        }
        if (((arrayList3.isEmpty() ? 1 : 0) ^ i) != 0) {
            return a(arrayList3);
        }
        List listJ = Z93.j(lowerCase, arrayListC, 0.72f, WR.W);
        if (listJ.isEmpty()) {
            return c2832aT;
        }
        float fFloatValue = ((Number) ((C5911ly1) AbstractC6552oM.I(listJ)).P).floatValue();
        ArrayList arrayList8 = new ArrayList();
        for (Object obj8 : listJ) {
            if (fFloatValue - ((Number) ((C5911ly1) obj8).P).floatValue() < 0.05f) {
                arrayList8.add(obj8);
            }
        }
        ArrayList arrayList9 = new ArrayList(AbstractC7088qM.r(arrayList8, 10));
        Iterator it9 = arrayList8.iterator();
        while (it9.hasNext()) {
            arrayList9.add((XS) ((C5911ly1) it9.next()).O);
        }
        return a(arrayList9);
    }
}
