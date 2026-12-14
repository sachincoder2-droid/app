package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class R63 {
    public static final C6664ol2 a = new C6664ol2(0.45d, 2200);
    public static C6986pz0 b;

    public static final C3454cm1 a(Context context) {
        C3454cm1 c3454cm1 = new C3454cm1(context);
        C8542vm1 c8542vm1 = c3454cm1.v;
        c8542vm1.a(new XP(c8542vm1));
        c3454cm1.v.a(new ZP());
        c3454cm1.v.a(new VZ());
        return c3454cm1;
    }

    public static C2244Vo2 b(int i, long j, List list) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5 = AbstractC9316yf3.i(i, 1, 72);
        long j2 = j - (((long) i5) * 3600000);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            long j3 = ((C8283uo2) obj).b;
            if (j2 <= j3 && j3 <= j) {
                arrayList.add(obj);
            }
        }
        List<C8283uo2> listK0 = AbstractC6552oM.k0(arrayList, new O92(7));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listK0.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = ((C8283uo2) next).g;
            if (str.equals("sent") || AbstractC8011tn2.u(str, "hold:", false)) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listK0) {
            if (AbstractC2894ag3.b(((C8283uo2) obj2).g, "sent")) {
                arrayList3.add(obj2);
            }
        }
        Map mapO = AbstractC3137bb3.o(new C4374gD(arrayList3, 1));
        int size = mapO.size();
        List listSingletonList = Q50.O;
        if (size != 0) {
            Iterator it2 = mapO.entrySet().iterator();
            if (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (it2.hasNext()) {
                    ArrayList arrayList4 = new ArrayList(mapO.size());
                    arrayList4.add(new C5911ly1(entry.getKey(), entry.getValue()));
                    do {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        arrayList4.add(new C5911ly1(entry2.getKey(), entry2.getValue()));
                    } while (it2.hasNext());
                    listSingletonList = arrayList4;
                } else {
                    listSingletonList = Collections.singletonList(new C5911ly1(entry.getKey(), entry.getValue()));
                }
            }
        }
        List listK1 = AbstractC6552oM.k0(listSingletonList, new C4861i22(new O92(6), 2));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C8283uo2 c8283uo2 : listK0) {
            if (!AbstractC2894ag3.b(c8283uo2.g, "silent")) {
                String str2 = c8283uo2.g;
                if (!AbstractC2894ag3.b(str2, "no_pack") && (c8283uo2.e || AbstractC8011tn2.u(str2, "hold:", z))) {
                    linkedHashMap.put(AbstractC5868ln2.s0(c8283uo2.c).toString().toLowerCase(Locale.ROOT), new C2140Uo2(c8283uo2.c, c8283uo2.f, c8283uo2.d, c8283uo2.g, c8283uo2.b));
                    z = false;
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            C8283uo2 c8283uo3 = (C8283uo2) it3.next();
            String lowerCase = AbstractC5868ln2.s0(c8283uo3.c).toString().toLowerCase(Locale.ROOT);
            if (!linkedHashMap.containsKey(lowerCase)) {
                linkedHashMap2.put(lowerCase, new C2140Uo2(c8283uo3.c, c8283uo3.f, c8283uo3.d, c8283uo3.g, c8283uo3.b));
                it3 = it3;
            }
        }
        ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            arrayList5.add(AbstractC5868ln2.s0(((C8283uo2) it4.next()).c).toString().toLowerCase(Locale.ROOT));
        }
        int size2 = AbstractC6552oM.t0(arrayList5).size();
        int size3 = arrayList2.size();
        List listK2 = AbstractC6552oM.k0(linkedHashMap.values(), new O92(8));
        List listK3 = AbstractC6552oM.k0(linkedHashMap2.values(), new O92(9));
        if (listK0.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it5 = listK0.iterator();
            int i6 = 0;
            while (it5.hasNext()) {
                if (AbstractC2894ag3.b(((C8283uo2) it5.next()).g, "silent") && (i6 = i6 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
            i2 = i6;
        }
        if (listK0.isEmpty()) {
            i3 = 0;
        } else {
            Iterator it6 = listK0.iterator();
            int i7 = 0;
            while (it6.hasNext()) {
                if (AbstractC2894ag3.b(((C8283uo2) it6.next()).g, "no_pack") && (i7 = i7 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
            i3 = i7;
        }
        if (listK0.isEmpty()) {
            i4 = 0;
        } else {
            Iterator it7 = listK0.iterator();
            int i8 = 0;
            while (it7.hasNext()) {
                if (AbstractC2894ag3.b(((C8283uo2) it7.next()).g, "not_sent:no_notification") && (i8 = i8 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
            i4 = i8;
        }
        return new C2244Vo2(i5, size2, size3, listK1, listK2, listK3, i2, i3, i4);
    }

    public static void c(StringBuilder sb, List list, int i, long j, boolean z) {
        String strK;
        String str;
        String strF;
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            C2140Uo2 c2140Uo2 = (C2140Uo2) it.next();
            if (z) {
                String str2 = c2140Uo2.a;
                long jC = AbstractC9316yf3.c((j - c2140Uo2.c) / 60000, 0L);
                if (jC < 1) {
                    strF = "abhi";
                } else {
                    if (jC < 60) {
                        str = " min pehle";
                    } else if (jC < 120) {
                        strF = "1 ghanta pehle";
                    } else if (jC < 2880) {
                        jC /= (long) 60;
                        str = " ghante pehle";
                    } else {
                        jC /= (long) 1440;
                        str = " din pehle";
                    }
                    strF = AbstractC1329Mu.f(jC, str);
                }
                strK = AbstractC7055qD2.k(str2, " (", strF, ")");
            } else {
                strK = c2140Uo2.a;
            }
            String strG = AbstractC0094Ax.g(c2140Uo2.b, 110);
            if (c2140Uo2.a().length() > 0) {
                String strA = c2140Uo2.a();
                if (strA.equals("offline")) {
                    strA = "net nahi tha";
                } else if (strA.equals("no_model")) {
                    strA = "koi model set nahi tha";
                } else if (strA.equals("timeout")) {
                    strA = "model ne time pe jawab nahi diya";
                } else if (strA.equals("failed")) {
                    strA = "model tak baat nahi pahunchi";
                } else if (strA.equals("empty")) {
                    strA = "model ne khaali jawab diya";
                } else if (strA.equals("refused")) {
                    strA = "model ne likhne se mana kar diya";
                } else if (strA.equals("unsafe")) {
                    strA = "jawab me aisa link ya number tha jo list me nahi hai";
                } else if (strA.equals("unreadable")) {
                    strA = "model ka jawab sahi format me nahi tha";
                }
                strG = AbstractC6079mb1.e("jawab likh nahi payi - ", strA, ". Sirf hold wali line gayi");
            } else if (AbstractC2894ag3.b(c2140Uo2.e, "not_sent:no_notification")) {
                if (strG.length() == 0) {
                    strG = "jawab likha";
                }
                strG = strG.concat(" - par ye bheja nahi ja saka");
            } else if (strG.length() <= 0) {
                strG = "note nahi hai";
            }
            String strH = AbstractC1329Mu.h("\n- ", NK.g(strK, ": ", strG));
            if (strH.length() + sb.length() + 16 > i) {
                break;
            }
            sb.append(strH);
            i2++;
        }
        int size = list.size() - i2;
        if (size > 0) {
            AbstractC9355yo2.n("\n- aur ", size, " log", sb);
        }
    }
}
