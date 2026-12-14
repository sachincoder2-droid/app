package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Zh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2629Zh {
    public static final HashSet a;
    public static final List b;
    public static final HashSet c;
    public static final Map d;
    public static final LinkedHashMap e;
    public static final LinkedHashMap f;
    public static final LinkedHashMap g;

    static {
        Set setI = B52.i("open", "opan", "kholo", "khol", "kholna", "kholiye", "kholiyo", "kholdo", "kholde", "kholke", "khole", "kholne", "kholi", "khola", "chalao", "chala", "chalado", "chalu", "launch", "start", "jao", "chalo", "lagao", "dikhao");
        HashSet hashSet = new HashSet();
        Iterator it = setI.iterator();
        while (it.hasNext()) {
            hashSet.add(a((String) it.next()));
        }
        a = hashSet;
        b = AbstractC6820pM.i("khol", "open");
        Set setI2 = B52.i("app", "apps", "application", "wala", "wali", "vala", "vali", "the", "my", "mera", "meri", "mere", "vo", "wo", "ye", "yah", "woh", "pe", "par", "pr", "me", "mein", "ko", "ka", "ki", "ke", "se", "karo", "kar", "kardo", "do", "de", "dena", "ek", "bhi", "aur", "or", "and", "zara", "jara", "jaldi", "please", "plz", "abhi", "bas", "to", "toh", "na", "haan", "han", "ha", "nahi", "mujhe", "tum", "aap", "hai", "hain", "baby", "babu", "jaan", "yaar", "bhai", "maya", "phir", "fir");
        HashSet hashSet2 = new HashSet();
        Iterator it2 = setI2.iterator();
        while (it2.hasNext()) {
            hashSet2.add(a((String) it2.next()));
        }
        c = hashSet2;
        Map map = AbstractC2213Vh.c;
        d = map;
        Set<Map.Entry> setEntrySet = map.entrySet();
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new C5911ly1(entry.getValue(), entry.getKey()));
        }
        ArrayList<C5911ly1> arrayListC0 = AbstractC6552oM.c0(AbstractC6820pM.i(new C5911ly1("facebook", "fb"), new C5911ly1("youtube", "yt")), arrayList);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C5911ly1 c5911ly1 : arrayListC0) {
            String strA = a((String) c5911ly1.O);
            Object arrayList2 = linkedHashMap.get(strA);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(strA, arrayList2);
            }
            ((List) arrayList2).add((String) c5911ly1.P);
        }
        e = linkedHashMap;
        Map map2 = d;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(PU0.f(map2.size()));
        for (Map.Entry entry2 : map2.entrySet()) {
            linkedHashMap2.put(a((String) entry2.getKey()), entry2.getValue());
        }
        f = linkedHashMap2;
        Map map3 = AbstractC2213Vh.a;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(PU0.f(map3.size()));
        for (Map.Entry entry3 : map3.entrySet()) {
            linkedHashMap3.put(a((String) entry3.getKey()), entry3.getValue());
        }
        g = linkedHashMap3;
    }

    public static String a(String str) {
        return AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(str, "aa", "a", false), "ee", "i", false), "oo", "u", false);
    }

    public static boolean b(String str) {
        if (!a.contains(str)) {
            List list = b;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC8011tn2.u(str, (String) it.next(), false)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x01a8  */
    public static AbstractC2525Yh c(String str, String str2, String str3, List list, LinkedHashMap linkedHashMap, String str4) {
        int i;
        HashSet hashSet;
        List list2;
        C0854If c0854If;
        List list3;
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return new C2317Wh(1);
        }
        ArrayList arrayListE = e(string);
        int i2 = 2;
        if (!arrayListE.isEmpty()) {
            Iterator it = arrayListE.iterator();
            while (it.hasNext()) {
                if (b((String) it.next())) {
                    int iF = PU0.f(AbstractC7088qM.r(list, 10));
                    if (iF < 16) {
                        iF = 16;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(iF);
                    for (Object obj : list) {
                        linkedHashMap2.put(((C0854If) obj).a, obj);
                    }
                    HashMap map = new HashMap();
                    Iterator it2 = list.iterator();
                    while (true) {
                        i = 3;
                        if (!it2.hasNext()) {
                            break;
                        }
                        C0854If c0854If2 = (C0854If) it2.next();
                        Map map2 = AbstractC6392nk2.a;
                        String strA = a(AbstractC6392nk2.m(AbstractC6392nk2.i(c0854If2.b)));
                        if (strA.length() >= 3) {
                            Object arrayList = map.get(strA);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                map.put(strA, arrayList);
                            }
                            ((Collection) arrayList).add(c0854If2);
                        }
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(PU0.f(linkedHashMap.size()));
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        linkedHashMap3.put(a((String) entry.getKey()), entry.getValue());
                    }
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    HashSet hashSet2 = new HashSet();
                    int i3 = 0;
                    while (true) {
                        int size = arrayListE.size();
                        hashSet = c;
                        if (i3 >= size) {
                            break;
                        }
                        int i4 = i;
                        while (true) {
                            if (i4 <= 0) {
                                i4 = 0;
                                break;
                            }
                            int i5 = i3 + i4;
                            if (i5 <= arrayListE.size()) {
                                List<String> listSubList = arrayListE.subList(i3, i5);
                                if (!(listSubList instanceof Collection) || !listSubList.isEmpty()) {
                                    for (String str5 : listSubList) {
                                        if (!hashSet.contains(str5) && !b(str5)) {
                                            String strQ = AbstractC6552oM.Q(listSubList, " ", null, null, null, 62);
                                            String str6 = (String) linkedHashMap3.get(strQ);
                                            if (str6 == null || (c0854If = (C0854If) linkedHashMap2.get(str6)) == null) {
                                                String str7 = (String) f.get(strQ);
                                                if (str7 == null) {
                                                    str7 = strQ;
                                                }
                                                String strA2 = a(str7);
                                                if (strA2.length() < i2 || (list3 = (List) g.get(strA2)) == null) {
                                                    list2 = (List) map.get(strA2);
                                                    if (list2 == null && list2.size() == 1) {
                                                        c0854If = (C0854If) list2.get(0);
                                                    } else {
                                                        c0854If = null;
                                                    }
                                                } else {
                                                    Iterator it3 = list3.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            C0854If c0854If3 = (C0854If) linkedHashMap2.get((String) it3.next());
                                                            if (c0854If3 != null) {
                                                                c0854If = c0854If3;
                                                            }
                                                        } else {
                                                            list2 = (List) map.get(strA2);
                                                            if (list2 == null) {
                                                                c0854If = null;
                                                            } else {
                                                                c0854If = null;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            if (c0854If == null) {
                                                break;
                                            }
                                            String str8 = c0854If.a;
                                            if (AbstractC2894ag3.b(str8, str4) || !hashSet2.add(str8)) {
                                                break;
                                                break;
                                            }
                                            linkedHashMap4.put(strQ, c0854If);
                                            break;
                                        }
                                        i2 = 2;
                                    }
                                }
                            }
                            i4--;
                            i2 = 2;
                        }
                        if (i4 <= 0) {
                            i4 = 1;
                        }
                        i3 += i4;
                        i2 = 2;
                        i = 3;
                    }
                    if (linkedHashMap4.isEmpty()) {
                        return new C2317Wh(3);
                    }
                    if (linkedHashMap4.size() > 1) {
                        return new C2317Wh(4);
                    }
                    Map.Entry entry2 = (Map.Entry) AbstractC6552oM.H(linkedHashMap4.entrySet());
                    C0854If c0854If4 = (C0854If) entry2.getValue();
                    String str9 = (String) entry2.getKey();
                    if (!AbstractC2894ag3.b(c0854If4.a, str3)) {
                        C0130Bg c0130Bg = C0130Bg.a;
                        String str10 = c0854If4.a;
                        if (!C0130Bg.a(str10, str3) && !C0130Bg.a(str3, str10)) {
                            ArrayList arrayListE2 = e(str2);
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : arrayListE2) {
                                if (!hashSet.contains((String) obj2)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                String strE = AbstractC6079mb1.e(" ", AbstractC6552oM.Q(arrayListE, " ", null, null, null, 62), " ");
                                if (!AbstractC6494o8.q(" ", AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62), " ", strE, false)) {
                                    Iterable iterable = (List) e.get(AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62));
                                    if (iterable == null) {
                                        iterable = Q50.O;
                                    }
                                    ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(iterable, 10));
                                    Iterator it4 = iterable.iterator();
                                    while (it4.hasNext()) {
                                        arrayList3.add(a((String) it4.next()));
                                    }
                                    if (!arrayList3.isEmpty()) {
                                        Iterator it5 = arrayList3.iterator();
                                        while (it5.hasNext()) {
                                            if (AbstractC6494o8.q(" ", (String) it5.next(), " ", strE, false)) {
                                            }
                                        }
                                    }
                                }
                                return new C2317Wh(6);
                            }
                            return new C2421Xh(c0854If4, str9);
                        }
                    }
                    return new C2317Wh(5);
                }
            }
        }
        return new C2317Wh(2);
    }

    public static String d(C2421Xh c2421Xh, String str) {
        String strP0 = AbstractC5868ln2.p0(40, str);
        String str2 = c2421Xh.a.b;
        String strP1 = AbstractC5868ln2.p0(40, str);
        StringBuilder sb = new StringBuilder("User ne '");
        AbstractC0707Gu0.p(sb, c2421Xh.b, "' bola tha aur tumne '", strP0, "' maanga - isliye user wala app ");
        return AbstractC1329Mu.j(sb, str2, " khola, '", strP1, "' nahi. ");
    }

    public static ArrayList e(String str) {
        List listD0 = AbstractC5868ln2.d0(a(AbstractC6392nk2.m(AbstractC6392nk2.i(str))), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
