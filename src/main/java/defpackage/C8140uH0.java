package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: uH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8140uH0 {
    public static final C8140uH0 a = new C8140uH0();

    /* JADX WARN: Code duplicated, block: B:13:0x007a  */
    public static ArrayList a(C7604sH0 c7604sH0, C7604sH0 c7604sH1, C7336rH0 c7336rH0) {
        Double d;
        Double d2;
        Double dC;
        Double d3;
        Double d4;
        Double dC2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = AbstractC6552oM.c0(c7604sH1.i, c7604sH0.i).iterator();
        while (it.hasNext()) {
            hashSet.add(((C6801pH0) it.next()).c);
        }
        EnumC8408vH0 enumC8408vH0 = EnumC8408vH0.SPEND;
        EnumC8408vH0 enumC8408vH1 = EnumC8408vH0.LEADS;
        boolean zB = b(hashSet, enumC8408vH0, enumC8408vH1);
        double d5 = c7336rH0.a;
        if (zB && (dC2 = c((d3 = c7604sH0.d), (d4 = c7604sH1.d))) != null) {
            double dDoubleValue = dC2.doubleValue();
            if (dDoubleValue >= d5) {
                arrayList.add(new C7069qH0("CPL", NK.h(AbstractC0094Ax.n("Cost per lead ", f(0, dDoubleValue), "% badh gaya (", d(d4), " -> "), d(d3), "). Creative, audience ya landing page check karo.")));
            }
        }
        if (b(hashSet, enumC8408vH0, EnumC8408vH0.CONVERSIONS) && (dC = c((d = c7604sH0.e), (d2 = c7604sH1.e))) != null) {
            double dDoubleValue2 = dC.doubleValue();
            if (dDoubleValue2 >= d5) {
                arrayList.add(new C7069qH0("CPA", NK.h(AbstractC0094Ax.n("Cost per conversion ", f(0, dDoubleValue2), "% badh gaya (", d(d2), " -> "), d(d), ").")));
            }
        }
        Double d6 = c7604sH0.f;
        if (d6 != null) {
            double dDoubleValue3 = d6.doubleValue() * ((double) 100);
            double d7 = c7336rH0.b;
            if (dDoubleValue3 < d7) {
                arrayList.add(new C7069qH0("Conversion rate", "Conversion rate " + f(1, dDoubleValue3) + "% hai (" + d7 + "% se kam) - page ka CTA, speed aur offer dekho."));
            }
        }
        if (b(hashSet, enumC8408vH1)) {
            Map map = c7604sH0.c;
            Double d8 = (Double) map.get(enumC8408vH1);
            Map map2 = c7604sH1.c;
            Double dC3 = c(d8, (Double) map2.get(enumC8408vH1));
            if (dC3 != null) {
                double dDoubleValue4 = dC3.doubleValue();
                if (dDoubleValue4 <= (-c7336rH0.c)) {
                    arrayList.add(new C7069qH0("Leads", NK.h(AbstractC0094Ax.n("Leads ", f(0, -dDoubleValue4), "% gire (", e((Double) map2.get(enumC8408vH1)), " -> "), e((Double) map.get(enumC8408vH1)), ").")));
                }
            }
        }
        if (!hashSet.isEmpty()) {
            arrayList.add(new C7069qH0("Data", AbstractC6552oM.Q(hashSet, ", ", null, null, C7872tH0.Q, 30).concat(" ka comparison nahi kiya - koi entry period ke andar poori nahi aati (jaise hafte ki entry jo do mahinon me baant jaati hai). Usi period ke hisaab se entry karo to comparison saaf aayega.")));
        }
        return arrayList;
    }

    public static final boolean b(HashSet hashSet, EnumC8408vH0... enumC8408vH0Arr) {
        for (EnumC8408vH0 enumC8408vH0 : enumC8408vH0Arr) {
            if (hashSet.contains(enumC8408vH0)) {
                return false;
            }
        }
        return true;
    }

    public static Double c(Double d, Double d2) {
        if (d == null || d2 == null || AbstractC2894ag3.a(d2, 0.0d)) {
            return null;
        }
        return Double.valueOf(((d.doubleValue() - d2.doubleValue()) / d2.doubleValue()) * 100.0d);
    }

    public static String d(Double d) {
        return d == null ? "data nahi" : "Rs ".concat(e(d));
    }

    public static String e(Double d) {
        if (d == null) {
            return "data nahi";
        }
        return (!AbstractC2894ag3.a(d, Math.floor(d.doubleValue())) || d.doubleValue() >= 1.0E12d) ? String.format(Locale.ENGLISH, "%,.1f", Arrays.copyOf(new Object[]{d}, 1)) : String.format(Locale.ENGLISH, "%,d", Arrays.copyOf(new Object[]{Long.valueOf((long) d.doubleValue())}, 1));
    }

    public static String f(int i, double d) {
        return i == 0 ? String.format(Locale.ENGLISH, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)) : String.format(Locale.ENGLISH, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    public static String h(C7604sH0 c7604sH0) {
        List list = c7604sH0.i;
        if (list.isEmpty()) {
            return null;
        }
        return list.size() + " entry is period me poori nahi aati, isliye gini nahi gayi: " + AbstractC6552oM.Q(AbstractC6552oM.l0(list, 4), "; ", null, null, C7872tH0.R, 30) + (list.size() > 4 ? " aur baaki." : ".");
    }

    public static C7604sH0 i(List list, long j, long j2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C6801pH0 c6801pH0 = (C6801pH0) obj;
            if (c6801pH0.f >= j && c6801pH0.g <= j2) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            C6801pH0 c6801pH1 = (C6801pH0) obj2;
            if (c6801pH1.f <= j2 && c6801pH1.g >= j) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            C6801pH0 c6801pH2 = (C6801pH0) obj3;
            if (c6801pH2.f < j || c6801pH2.g > j2) {
                arrayList3.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj4 : arrayList) {
            EnumC8408vH0 enumC8408vH0 = ((C6801pH0) obj4).c;
            Object arrayList4 = linkedHashMap.get(enumC8408vH0);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(enumC8408vH0, arrayList4);
            }
            ((List) arrayList4).add(obj4);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(PU0.f(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            double d = 0.0d;
            while (it.hasNext()) {
                d += ((C6801pH0) it.next()).d;
            }
            linkedHashMap2.put(key, Double.valueOf(d));
        }
        EnumC8408vH0 enumC8408vH1 = EnumC8408vH0.SPEND;
        EnumC8408vH0 enumC8408vH2 = EnumC8408vH0.LEADS;
        Double dJ = j(linkedHashMap2, enumC8408vH1, enumC8408vH2);
        EnumC8408vH0 enumC8408vH3 = EnumC8408vH0.CONVERSIONS;
        Double dJ2 = j(linkedHashMap2, enumC8408vH1, enumC8408vH3);
        EnumC8408vH0 enumC8408vH4 = EnumC8408vH0.SESSIONS;
        Double dJ3 = j(linkedHashMap2, enumC8408vH3, enumC8408vH4);
        Double dJ4 = j(linkedHashMap2, enumC8408vH2, enumC8408vH4);
        ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbstractC0094Ax.w(((C6801pH0) it2.next()).h, arrayList5);
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj5 : arrayList5) {
            if (((String) obj5).length() > 0) {
                arrayList6.add(obj5);
            }
        }
        return new C7604sH0(j, j2, linkedHashMap2, dJ, dJ2, dJ3, dJ4, AbstractC6552oM.C(arrayList6), arrayList3);
    }

    public static final Double j(LinkedHashMap linkedHashMap, EnumC8408vH0 enumC8408vH0, EnumC8408vH0 enumC8408vH1) {
        Double d = (Double) linkedHashMap.get(enumC8408vH0);
        if (d == null) {
            return null;
        }
        double dDoubleValue = d.doubleValue();
        Double d2 = (Double) linkedHashMap.get(enumC8408vH1);
        if (d2 == null) {
            return null;
        }
        double dDoubleValue2 = d2.doubleValue();
        if (dDoubleValue2 <= 0.0d) {
            return null;
        }
        return Double.valueOf(dDoubleValue / dDoubleValue2);
    }

    public final String g(Double d, Double d2) {
        if (d2.doubleValue() <= 0.0d) {
            return null;
        }
        if (d == null) {
            return AbstractC6079mb1.e("data nahi / ", e(d2), " (number bataya hi nahi gaya)");
        }
        StringBuilder sbC = AbstractC2868ab2.c(e(d), " / ", e(d2), " (", f(0, (d.doubleValue() / d2.doubleValue()) * ((double) 100)));
        sbC.append("%)");
        return sbC.toString();
    }
}
