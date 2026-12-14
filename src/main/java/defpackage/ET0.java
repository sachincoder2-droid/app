package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class ET0 {
    public static final List a = AbstractC6820pM.i(new C5911ly1(0, AbstractC6820pM.i("pehli", "pehla", "pahli", "pahla", "pehle", "first", "1st", "pratham")), new C5911ly1(1, AbstractC6820pM.i("doosri", "dusri", "doosra", "dusra", "second", "2nd", "dooji")), new C5911ly1(2, AbstractC6820pM.i("teesri", "tisri", "teesra", "tisra", "third", "3rd")), new C5911ly1(3, AbstractC6820pM.i("chauthi", "chouthi", "chautha", "chotha", "fourth", "4th", "aakhri", "last")));
    public static final List b = AbstractC6820pM.i(new C5911ly1(0, AbstractC6820pM.i("ek", "one")), new C5911ly1(1, AbstractC6820pM.i("do", "two", "doo")), new C5911ly1(2, AbstractC6820pM.i("teen", "three", "tin")), new C5911ly1(3, AbstractC6820pM.i("char", "chaar", "four")));
    public static final Set c = B52.i("goti", "gotti", "goli", "token", "number", "no", "piece", "gitti");
    public static final List d = AbstractC6820pM.i("nikalo", "nikaal", "nikal", "bahar", "baahar", "nayi", "naya", "open", "kholo", "out");
    public static final List e = AbstractC6820pM.i("kaat", "kato", "kaato", "maar", "maaro", "maro", "capture", "cut", "kill", "uda");
    public static final List f = AbstractC6820pM.i("aage", "aagey", "sabse aage", "front", "furthest", "aage wali", "aage waali");
    public static final List g = AbstractC6820pM.i("peeche", "piche", "peechhe", "back", "last wali", "peeche wali");

    public static AbstractC8292ur a(String str, FT0 ft0, int i, int i2, List list) {
        Integer numValueOf;
        int iIntValue;
        C8720wS0 c8720wS0;
        List list2;
        String strE = AbstractC6079mb1.e(" ", AbstractC5868ln2.s0(Pattern.compile("\\s+").matcher(AbstractC2951au1.g("[^a-z0-9\\u0900-\\u097f ]", str.toLowerCase(Locale.ROOT), " ")).replaceAll(" ")).toString(), " ");
        List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(strE).toString(), new char[]{' '}, 0, 6);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = a.iterator();
        loop1: while (true) {
            if (!it.hasNext()) {
                Iterator it2 = arrayList.iterator();
                int i3 = 0;
                loop15: while (true) {
                    if (!it2.hasNext()) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            Integer numJ = AbstractC7743sn2.j(10, (String) it3.next());
                            if (numJ != null) {
                                arrayList2.add(numJ);
                            }
                        }
                        if (arrayList2.size() == 1 && 1 <= (iIntValue = ((Number) arrayList2.get(0)).intValue()) && iIntValue < 5) {
                            numValueOf = Integer.valueOf(((Number) arrayList2.get(0)).intValue() - 1);
                            break;
                        }
                        numValueOf = null;
                        break;
                    }
                    int i4 = i3 + 1;
                    String str2 = (String) it2.next();
                    Set set = c;
                    if (AbstractC6552oM.B(set, AbstractC6552oM.L(i3 - 1, arrayList)) || AbstractC6552oM.B(set, AbstractC6552oM.L(i4, arrayList))) {
                        Integer numJ2 = AbstractC7743sn2.j(10, str2);
                        if (numJ2 != null) {
                            if (new ZB0(1, 4, 1).e(numJ2.intValue())) {
                                numValueOf = Integer.valueOf(numJ2.intValue() - 1);
                                break;
                            }
                        } else {
                            Iterator it4 = b.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    C5911ly1 c5911ly1 = (C5911ly1) it4.next();
                                    int iIntValue2 = ((Number) c5911ly1.O).intValue();
                                    if (((List) c5911ly1.P).contains(str2)) {
                                        numValueOf = Integer.valueOf(iIntValue2);
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                    i3 = i4;
                }
            } else {
                C5911ly1 c5911ly2 = (C5911ly1) it.next();
                int iIntValue3 = ((Number) c5911ly2.O).intValue();
                List list3 = (List) c5911ly2.P;
                if (!arrayList.isEmpty()) {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        if (list3.contains((String) it5.next())) {
                            numValueOf = Integer.valueOf(iIntValue3);
                            break loop1;
                        }
                    }
                }
            }
        }
        if (numValueOf != null) {
            int iIntValue4 = numValueOf.intValue();
            return list.contains(Integer.valueOf(iIntValue4)) ? new DT0(iIntValue4) : new BT0(iIntValue4);
        }
        List<String> list4 = e;
        boolean z = list4 instanceof Collection;
        CT0 ct0 = CT0.e;
        if (!z || !list4.isEmpty()) {
            for (String str3 : list4) {
                if (!arrayList.isEmpty()) {
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        if (AbstractC8011tn2.u((String) it6.next(), str3, false)) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : list) {
                                C5911ly1 c5911ly1A = ft0.a(new C8184uS0(i2, ((Number) obj2).intValue(), false));
                                if (c5911ly1A != null && (c8720wS0 = (C8720wS0) c5911ly1A.P) != null && (list2 = c8720wS0.e) != null && (!list2.isEmpty())) {
                                    arrayList3.add(obj2);
                                }
                            }
                            if (arrayList3.size() == 1) {
                                return new DT0(((Number) arrayList3.get(0)).intValue());
                            }
                            if (arrayList3.size() > 1) {
                                return new AT0(arrayList3);
                            }
                            return list.size() == 1 ? new DT0(((Number) list.get(0)).intValue()) : ct0;
                        }
                    }
                }
            }
        }
        List<String> list5 = d;
        if (!(list5 instanceof Collection) || !list5.isEmpty()) {
            for (String str4 : list5) {
                if (!arrayList.isEmpty()) {
                    for (String str5 : arrayList) {
                        if (AbstractC2894ag3.b(str5, str4) || AbstractC8011tn2.u(str5, str4, false)) {
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj3 : list) {
                                if (ft0.j(i, ((Number) obj3).intValue()) == -1) {
                                    arrayList4.add(obj3);
                                }
                            }
                            if (!arrayList4.isEmpty()) {
                                return new DT0(((Number) AbstractC6552oM.I(arrayList4)).intValue());
                            }
                            return list.size() == 1 ? new DT0(((Number) list.get(0)).intValue()) : ct0;
                        }
                    }
                }
            }
        }
        List list6 = f;
        if (!(list6 instanceof Collection) || !list6.isEmpty()) {
            Iterator it7 = list6.iterator();
            while (it7.hasNext()) {
                if (AbstractC6494o8.q(" ", (String) it7.next(), " ", strE, false)) {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj4 : list) {
                        if (ft0.j(i, ((Number) obj4).intValue()) >= 0) {
                            arrayList5.add(obj4);
                        }
                    }
                    if (!(!arrayList5.isEmpty())) {
                        break;
                    }
                    Iterator it8 = arrayList5.iterator();
                    if (!it8.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    Object next = it8.next();
                    if (it8.hasNext()) {
                        int iJ = ft0.j(i, ((Number) next).intValue());
                        do {
                            Object next2 = it8.next();
                            int iJ2 = ft0.j(i, ((Number) next2).intValue());
                            if (iJ < iJ2) {
                                next = next2;
                                iJ = iJ2;
                            }
                        } while (it8.hasNext());
                    }
                    return new DT0(((Number) next).intValue());
                }
            }
        }
        List list7 = g;
        if (!(list7 instanceof Collection) || !list7.isEmpty()) {
            Iterator it9 = list7.iterator();
            while (it9.hasNext()) {
                if (AbstractC6494o8.q(" ", (String) it9.next(), " ", strE, false)) {
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj5 : list) {
                        if (ft0.j(i, ((Number) obj5).intValue()) >= 0) {
                            arrayList6.add(obj5);
                        }
                    }
                    if (!(!arrayList6.isEmpty())) {
                        break;
                    }
                    Iterator it10 = arrayList6.iterator();
                    if (!it10.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    Object next3 = it10.next();
                    if (it10.hasNext()) {
                        int iJ3 = ft0.j(i, ((Number) next3).intValue());
                        do {
                            Object next4 = it10.next();
                            int iJ4 = ft0.j(i, ((Number) next4).intValue());
                            if (iJ3 > iJ4) {
                                next3 = next4;
                                iJ3 = iJ4;
                            }
                        } while (it10.hasNext());
                    }
                    return new DT0(((Number) next3).intValue());
                }
            }
        }
        int size = list.size();
        if (size != 0) {
            return size != 1 ? new AT0(list) : new DT0(((Number) list.get(0)).intValue());
        }
        return ct0;
    }
}
