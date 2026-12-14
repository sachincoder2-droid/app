package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: Zh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2630Zh0 {
    public static final Object h = new Object();
    public final InterfaceC2526Yh0 a;
    public final InterfaceC0035Ai0 b;
    public final InterfaceC0139Bi0 c;
    public final InterfaceC0035Ai0 d;
    public final InterfaceC0035Ai0 e;
    public final InterfaceC0139Bi0 f;
    public volatile List g;

    public C2630Zh0(C1951St1 c1951St1, E0 e0, C6742p4 c6742p4, InterfaceC0139Bi0 interfaceC0139Bi0) {
        C2214Vh0 c2214Vh0 = C2214Vh0.W;
        C2618Ze0 c2618Ze0 = C2618Ze0.T;
        this.a = c1951St1;
        this.b = e0;
        this.c = c6742p4;
        this.d = c2214Vh0;
        this.e = c2618Ze0;
        this.f = interfaceC0139Bi0;
        this.g = Q50.O;
    }

    public static EnumC2318Wh0 a(EnumC2901ai0 enumC2901ai0) {
        int iOrdinal = enumC2901ai0.ordinal();
        if (iOrdinal == 4) {
            return EnumC2318Wh0.Q;
        }
        if (iOrdinal == 5) {
            return EnumC2318Wh0.R;
        }
        if (iOrdinal != 6) {
            return iOrdinal != 7 ? EnumC2318Wh0.U : EnumC2318Wh0.T;
        }
        return EnumC2318Wh0.S;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003f  */
    public static final C2422Xh0 d(ArrayList arrayList, HashMap map, long j, C2630Zh0 c2630Zh0, C2221Vj c2221Vj, C2117Uj c2117Uj, long j2, int i) {
        String str;
        String str2 = c2117Uj.a;
        C2221Vj c2221Vj2 = new C2221Vj(str2, j2, c2117Uj.b, arrayList, PU0.h(str2, map), j);
        c2630Zh0.c.k(c2221Vj2);
        String str3 = c2221Vj != null ? c2221Vj.a : null;
        String str4 = c2117Uj.a;
        boolean z = !AbstractC2894ag3.b(str3, str4);
        if (c2221Vj == null || (str = c2221Vj.a) == null) {
            str = "none";
        } else {
            if (AbstractC8011tn2.o(str)) {
                str = null;
            }
            if (str == null) {
                str = "none";
            }
        }
        StringBuilder sbN = AbstractC0094Ax.n("AGENTIC free pick=", str4, " was=", str, " probes=");
        sbN.append(i);
        c2630Zh0.f.k(sbN.toString());
        return new C2422Xh0(c2221Vj2, null, i, z);
    }

    public final void b(String str) {
        Map mapSingletonMap;
        if (AbstractC8011tn2.o(str)) {
            return;
        }
        C2221Vj c2221Vj = (C2221Vj) this.b.a();
        if (c2221Vj == null) {
            c2221Vj = new C2221Vj("", 0L, false, Q50.O, R50.O, 0L);
        }
        Object objA = this.d.a();
        Map map = c2221Vj.e;
        if (map.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(str, objA);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(str, objA);
            mapSingletonMap = linkedHashMap;
        }
        List<Map.Entry> listM0 = AbstractC6552oM.m0(12, AbstractC6552oM.k0(mapSingletonMap.entrySet(), new BT(19)));
        int iF = PU0.f(AbstractC7088qM.r(listM0, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iF);
        for (Map.Entry entry : listM0) {
            linkedHashMap2.put(entry.getKey(), entry.getValue());
        }
        this.c.k(new C2221Vj(c2221Vj.a, c2221Vj.b, c2221Vj.c, c2221Vj.d, linkedHashMap2, c2221Vj.f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v27 */
    public final C2422Xh0 c(boolean z) {
        String strA;
        JSONArray jSONArrayOptJSONArray;
        ?? arrayList;
        ArrayList arrayList2;
        Iterator it;
        boolean z2;
        Object next;
        String str;
        int i;
        EnumC2318Wh0 enumC2318Wh0A;
        boolean z3;
        Object next2;
        Object next3;
        String str2;
        Map map;
        String str3;
        Iterator it2;
        Long lA;
        String str4;
        C2221Vj c2221Vj = (C2221Vj) this.b.a();
        long jLongValue = ((Number) this.d.a()).longValue();
        try {
            strA = ((C1951St1) this.a).a();
        } catch (Exception unused) {
            strA = null;
        }
        boolean z4 = false;
        String str5 = "nothing";
        if (strA == null) {
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.f;
            if (c2221Vj != null && (str4 = c2221Vj.a) != null) {
                String str6 = AbstractC8011tn2.o(str4) ? null : str4;
                if (str6 != null) {
                    str5 = str6;
                }
            }
            interfaceC0139Bi0.k("AGENTIC free list unreachable - keeping ".concat(str5));
            return new C2422Xh0(h(), EnumC2318Wh0.O, 0, false);
        }
        List list = AbstractC2110Uh0.a;
        String str7 = (String) this.e.a();
        try {
            jSONArrayOptJSONArray = new JSONObject(strA).optJSONArray("data");
            while (true) {
                boolean zHasNext = it.hasNext();
                List list2 = AbstractC2110Uh0.a;
                if (!zHasNext) {
                    break;
                }
                Object next4 = it.next();
                C2006Th0 c2006Th0 = (C2006Th0) next4;
                String str8 = c2006Th0.a;
                if (!AbstractC8011tn2.u(str8, "~", false) && (AbstractC8011tn2.l(str8, ":free", false) || str8.equals("openrouter/free"))) {
                    if (AbstractC2894ag3.a(c2006Th0.b, 0.0d) && AbstractC2894ag3.a(c2006Th0.c, 0.0d)) {
                        Double d = c2006Th0.d;
                        if ((d != null ? d.doubleValue() : 0.0d) == 0.0d && c2006Th0.h.contains("tools") && c2006Th0.f.contains("text") && c2006Th0.g.contains("text") && c2006Th0.e >= 100000 && ((lA = AbstractC2110Uh0.a(c2006Th0.i, str7)) == null || lA.longValue() > 3)) {
                            arrayList2.add(next4);
                        }
                    }
                }
            }
        } catch (Exception unused2) {
            jSONArrayOptJSONArray = null;
        }
        Q50 q50 = Q50.O;
        String str9 = "";
        if (jSONArrayOptJSONArray == null) {
            arrayList = q50;
        } else {
            arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null) {
                    String string = AbstractC5868ln2.s0(jSONObjectOptJSONObject.isNull("id") ? "" : jSONObjectOptJSONObject.optString("id")).toString();
                    if (string.length() != 0) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("pricing");
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("architecture");
                        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("benchmarks");
                        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONObject("artificial_analysis") : null;
                        Double dB = AbstractC2110Uh0.b("prompt", jSONObjectOptJSONObject2);
                        Double dB2 = AbstractC2110Uh0.b("completion", jSONObjectOptJSONObject2);
                        Double dB3 = AbstractC2110Uh0.b("request", jSONObjectOptJSONObject2);
                        int iOptInt = jSONObjectOptJSONObject.optInt("context_length", 0);
                        Set setD = AbstractC2110Uh0.d(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONArray("input_modalities") : null);
                        Set setD2 = AbstractC2110Uh0.d(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONArray("output_modalities") : null);
                        Set setD3 = AbstractC2110Uh0.d(jSONObjectOptJSONObject.optJSONArray("supported_parameters"));
                        String string2 = AbstractC5868ln2.s0(jSONObjectOptJSONObject.isNull("expiration_date") ? "" : jSONObjectOptJSONObject.optString("expiration_date")).toString();
                        JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject.optJSONObject("reasoning");
                        arrayList.add(new C2006Th0(string, dB, dB2, dB3, iOptInt, setD, setD2, setD3, string2, jSONObjectOptJSONObject6 != null && jSONObjectOptJSONObject6.optBoolean("mandatory", false), AbstractC2110Uh0.b("intelligence_index", jSONObjectOptJSONObject5), AbstractC2110Uh0.b("agentic_index", jSONObjectOptJSONObject5)));
                    }
                }
            }
        }
        arrayList2 = new ArrayList();
        it = arrayList.iterator();
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            C2006Th0 c2006Th1 = (C2006Th0) it3.next();
            String str10 = c2006Th1.a;
            boolean zContains = c2006Th1.f.contains("image");
            Double d2 = c2006Th1.k;
            double dDoubleValue = d2 != null ? d2.doubleValue() : 12.0d;
            Double d3 = c2006Th1.l;
            double dDoubleValue2 = ((d3 != null ? d3.doubleValue() : 0.0d) / 2.0d) + dDoubleValue;
            if (c2006Th1.f.contains("image")) {
                dDoubleValue2 += 5.0d;
            }
            int i3 = c2006Th1.e;
            double d4 = dDoubleValue2 + (i3 >= 1000000 ? 6.0d : i3 >= 250000 ? 4.0d : 0.0d);
            List list3 = AbstractC2110Uh0.a;
            boolean z5 = list3 instanceof Collection;
            String str11 = c2006Th1.a;
            if (!z5 || !list3.isEmpty()) {
                Iterator it4 = list3.iterator();
                while (it4.hasNext()) {
                    if (AbstractC8011tn2.u(str11, (String) it4.next(), z4)) {
                        d4 += 4.0d;
                        break;
                    }
                }
            }
            if (c2006Th1.j) {
                d4 -= 10.0d;
            }
            String lowerCase = str11.toLowerCase(Locale.ROOT);
            List list4 = AbstractC2110Uh0.b;
            if ((list4 instanceof Collection) && list4.isEmpty()) {
                it2 = it3;
                break;
            }
            Iterator it5 = list4.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    it2 = it3;
                    break;
                }
                it2 = it3;
                if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                    d4 -= 8.0d;
                    break;
                }
                it3 = it2;
            }
            Set set = c2006Th1.g;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it6 = set.iterator();
                while (it6.hasNext()) {
                    if (!AbstractC2894ag3.b((String) it6.next(), "text")) {
                        d4 -= 10.0d;
                        break;
                    }
                }
            }
            Long lA2 = AbstractC2110Uh0.a(c2006Th1.i, str7);
            if (lA2 != null && lA2.longValue() <= 14) {
                d4 -= 6.0d;
            }
            arrayList3.add(new C1902Sh0(str10, zContains, c2006Th1.e, d4, str11.equals("openrouter/free")));
            it3 = it2;
            z4 = false;
        }
        List<C1902Sh0> listK0 = AbstractC6552oM.k0(arrayList3, new C0002Aa(new C0002Aa(new BT(18), 8), 7));
        if (!listK0.isEmpty()) {
            if (listK0.isEmpty()) {
                listK0 = AbstractC6552oM.d0(new C1902Sh0("openrouter/free", false, 0, 0.0d, true), listK0);
                break;
            }
            Iterator it7 = listK0.iterator();
            do {
                if (!it7.hasNext()) {
                    listK0 = AbstractC6552oM.d0(new C1902Sh0("openrouter/free", false, 0, 0.0d, true), listK0);
                    break;
                }
            } while (!((C1902Sh0) it7.next()).e);
        }
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(listK0, 10));
        for (C1902Sh0 c1902Sh0 : listK0) {
            arrayList4.add(new C2117Uj(c1902Sh0.a, c1902Sh0.b));
        }
        this.g = arrayList4;
        if (arrayList4.isEmpty()) {
            this.f.k("AGENTIC free list has no free model with tools");
            this.c.k(new C2221Vj("", 0L, false, q50, R50.O, jLongValue));
            return new C2422Xh0(null, EnumC2318Wh0.P, 0, (c2221Vj == null || (str3 = c2221Vj.a) == null || !(AbstractC8011tn2.o(str3) ^ true)) ? false : true);
        }
        HashMap map2 = new HashMap();
        if (!z && c2221Vj != null && (map = c2221Vj.e) != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str12 = (String) entry.getKey();
                long jLongValue2 = ((Number) entry.getValue()).longValue();
                if (jLongValue - jLongValue2 < 21600000 && !arrayList4.isEmpty()) {
                    Iterator it8 = arrayList4.iterator();
                    while (it8.hasNext()) {
                        if (AbstractC2894ag3.b(((C2117Uj) it8.next()).a, str12)) {
                            map2.put(str12, Long.valueOf(jLongValue2));
                            break;
                        }
                    }
                }
            }
        }
        if (c2221Vj != null && (!AbstractC8011tn2.o(c2221Vj.a)) && !arrayList4.isEmpty()) {
            Iterator it9 = arrayList4.iterator();
            while (true) {
                if (!it9.hasNext()) {
                    z2 = false;
                    break;
                }
                if (AbstractC2894ag3.b(((C2117Uj) it9.next()).a, c2221Vj.a)) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        boolean z6 = z2 && !z && !map2.containsKey(c2221Vj.a) && jLongValue - c2221Vj.b < 21600000;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : arrayList4) {
            if (!map2.containsKey(((C2117Uj) obj).a)) {
                arrayList5.add(obj);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : arrayList5) {
            if (!AbstractC2894ag3.b(((C2117Uj) obj2).a, "openrouter/free")) {
                arrayList6.add(obj2);
            }
        }
        Iterator it10 = arrayList5.iterator();
        do {
            if (!it10.hasNext()) {
                next = null;
                break;
            }
            next = it10.next();
        } while (!AbstractC2894ag3.b(((C2117Uj) next).a, "openrouter/free"));
        C2117Uj c2117Uj = (C2117Uj) next;
        InterfaceC0139Bi0 interfaceC0139Bi1 = this.f;
        int size = arrayList4.size();
        C2117Uj c2117Uj2 = (C2117Uj) AbstractC6552oM.K(arrayList5);
        String str13 = "none";
        if (c2117Uj2 == null || (str = c2117Uj2.a) == null) {
            str = "none";
        }
        if (c2221Vj != null && (str2 = c2221Vj.a) != null) {
            if (AbstractC8011tn2.o(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                str13 = str2;
            }
        }
        StringBuilder sbK = AbstractC0094Ax.k("AGENTIC free list ranked=", size, " top=", str, " in_use=");
        sbK.append(str13);
        interfaceC0139Bi1.k(sbK.toString());
        ArrayList arrayList7 = new ArrayList();
        HashSet hashSet = new HashSet();
        int i4 = c2117Uj != null ? 2 : 3;
        Iterator it11 = arrayList6.iterator();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (it11.hasNext()) {
                C2117Uj c2117Uj3 = (C2117Uj) it11.next();
                if (z6 && AbstractC2894ag3.b(c2117Uj3.a, c2221Vj.a)) {
                    return d(arrayList4, map2, jLongValue, this, c2221Vj, c2117Uj3, c2221Vj.b, i6);
                }
                String str14 = c2117Uj3.a;
                if (!hashSet.contains(AbstractC5868ln2.l0(str14, '/', str14))) {
                    if (i6 < i4) {
                        i6++;
                        EnumC2901ai0 enumC2901ai0F = f(c2117Uj3.a);
                        int iOrdinal = enumC2901ai0F.ordinal();
                        if (iOrdinal == 0) {
                            return d(arrayList4, map2, jLongValue, this, c2221Vj, c2117Uj3, ((Number) this.d.a()).longValue(), i6);
                        }
                        Iterator it12 = it11;
                        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                            map2.put(c2117Uj3.a, this.d.a());
                            i5++;
                        } else {
                            if (iOrdinal != 6 && iOrdinal != 7) {
                                enumC2318Wh0A = a(enumC2901ai0F);
                                i = i6;
                                break;
                            }
                            map2.put(c2117Uj3.a, this.d.a());
                            arrayList7.add(enumC2901ai0F);
                            String str15 = c2117Uj3.a;
                            hashSet.add(AbstractC5868ln2.l0(str15, '/', str15));
                        }
                        it11 = it12;
                    }
                }
            } else {
                str9 = str9;
            }
            i = i6;
            enumC2318Wh0A = null;
            break;
        }
        if (enumC2318Wh0A == null && z6) {
            Iterator it13 = arrayList4.iterator();
            do {
                if (!it13.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it13.next();
            } while (!AbstractC2894ag3.b(((C2117Uj) next3).a, c2221Vj.a));
            C2117Uj c2117Uj4 = (C2117Uj) next3;
            if (c2117Uj4 != null) {
                return d(arrayList4, map2, jLongValue, this, c2221Vj, c2117Uj4, c2221Vj.b, i);
            }
        }
        if (enumC2318Wh0A == null && c2117Uj != null) {
            i++;
            EnumC2901ai0 enumC2901ai0F2 = f(c2117Uj.a);
            int iOrdinal2 = enumC2901ai0F2.ordinal();
            if (iOrdinal2 == 0) {
                return d(arrayList4, map2, jLongValue, this, c2221Vj, c2117Uj, ((Number) this.d.a()).longValue(), i);
            }
            if (iOrdinal2 == 1 || iOrdinal2 == 2 || iOrdinal2 == 3) {
                map2.put(c2117Uj.a, this.d.a());
                i5++;
            } else if (iOrdinal2 == 6 || iOrdinal2 == 7) {
                map2.put(c2117Uj.a, this.d.a());
                arrayList7.add(enumC2901ai0F2);
            } else {
                enumC2318Wh0A = a(enumC2901ai0F2);
            }
        }
        if (enumC2318Wh0A == null && arrayList7.size() >= 2 && i5 == 0 && AbstractC6552oM.C(arrayList7).size() == 1) {
            z3 = false;
            enumC2318Wh0A = a((EnumC2901ai0) arrayList7.get(0));
        } else {
            z3 = false;
        }
        String str16 = (!z2 || map2.containsKey(c2221Vj.a)) ? str9 : c2221Vj.a;
        long j = str16.length() == 0 ? 0L : c2221Vj.b;
        Iterator it14 = arrayList4.iterator();
        do {
            if (!it14.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it14.next();
        } while (!AbstractC2894ag3.b(((C2117Uj) next2).a, str16));
        C2117Uj c2117Uj5 = (C2117Uj) next2;
        if (c2117Uj5 != null) {
            z3 = c2117Uj5.b;
        }
        C2221Vj c2221Vj2 = new C2221Vj(str16, j, z3, arrayList4, map2, jLongValue);
        this.c.k(c2221Vj2);
        if (enumC2318Wh0A == null) {
            enumC2318Wh0A = EnumC2318Wh0.V;
        }
        this.f.k("AGENTIC free pick none why=" + enumC2318Wh0A + " probes=" + i + " kept=" + ((Object) (str16.length() == 0 ? "nothing" : str16)));
        if (str16.length() <= 0) {
            c2221Vj2 = null;
        }
        String str17 = c2221Vj != null ? c2221Vj.a : null;
        return new C2422Xh0(c2221Vj2, enumC2318Wh0A, i, !(str17 == null ? str9 : str17).equals(str16));
    }

    public final C2117Uj e(String str, HashSet hashSet) {
        Map map;
        Long l;
        C2221Vj c2221Vj = (C2221Vj) this.b.a();
        long jLongValue = ((Number) this.d.a()).longValue();
        List list = this.g;
        Object obj = null;
        if (list.isEmpty()) {
            list = c2221Vj != null ? c2221Vj.d : null;
            if (list == null) {
                list = Q50.O;
            }
        }
        for (Object obj2 : list) {
            C2117Uj c2117Uj = (C2117Uj) obj2;
            if (!AbstractC2894ag3.b(c2117Uj.a, str) && !hashSet.contains(c2117Uj.a) && (c2221Vj == null || (map = c2221Vj.e) == null || (l = (Long) map.get(c2117Uj.a)) == null || jLongValue - l.longValue() >= 21600000)) {
                obj = obj2;
                break;
            }
        }
        return (C2117Uj) obj;
    }

    public final EnumC2901ai0 f(String str) {
        EnumC2901ai0 enumC2901ai0B;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.d;
        long jLongValue = ((Number) interfaceC0035Ai0.a()).longValue();
        try {
            enumC2901ai0B = ((C1951St1) this.a).b(str);
        } catch (Exception unused) {
            enumC2901ai0B = EnumC2901ai0.W;
        }
        this.f.k("AGENTIC free probe model=" + str + " verdict=" + enumC2901ai0B + " ms=" + (((Number) interfaceC0035Ai0.a()).longValue() - jLongValue));
        return enumC2901ai0B;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0087  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c1  */
    public final void g(String str) {
        Object next;
        boolean z;
        boolean z2;
        List list;
        Object next2;
        List list2;
        Map map;
        long j;
        if (AbstractC8011tn2.o(str)) {
            return;
        }
        C2221Vj c2221Vj = (C2221Vj) this.b.a();
        long jLongValue = ((Number) this.d.a()).longValue();
        if (c2221Vj == null || !AbstractC2894ag3.b(c2221Vj.a, str) || c2221Vj.e.containsKey(str) || jLongValue - c2221Vj.b >= 600000) {
            Iterator it = this.g.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC2894ag3.b(((C2117Uj) next).a, str));
            C2117Uj c2117Uj = (C2117Uj) next;
            if (c2117Uj == null) {
                if (c2221Vj != null && (list = c2221Vj.d) != null) {
                    Iterator it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!AbstractC2894ag3.b(((C2117Uj) next2).a, str));
                    C2117Uj c2117Uj2 = (C2117Uj) next2;
                    if (c2117Uj2 != null) {
                        z = c2117Uj2.b;
                    } else {
                        if (c2221Vj == null) {
                        }
                        z = false;
                    }
                } else if (c2221Vj == null && c2221Vj.c && AbstractC2894ag3.b(c2221Vj.a, str)) {
                    z2 = true;
                } else {
                    z = false;
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.c;
                list2 = this.g;
                if (list2.isEmpty()) {
                    if (c2221Vj != null) {
                        list2 = c2221Vj.d;
                    } else {
                        list2 = null;
                    }
                    if (list2 == null) {
                        list2 = Q50.O;
                    }
                }
                List list3 = list2;
                map = c2221Vj != null ? c2221Vj.e : null;
                if (map == null) {
                    map = R50.O;
                }
                Map mapH = PU0.h(str, map);
                if (c2221Vj != null) {
                    j = c2221Vj.f;
                } else {
                    j = 0;
                }
                interfaceC0139Bi0.k(new C2221Vj(str, jLongValue, z2, list3, mapH, j));
            }
            z = c2117Uj.b;
            z2 = z;
            InterfaceC0139Bi0 interfaceC0139Bi1 = this.c;
            list2 = this.g;
            if (list2.isEmpty()) {
                if (c2221Vj != null) {
                    list2 = c2221Vj.d;
                } else {
                    list2 = null;
                }
                if (list2 == null) {
                    list2 = Q50.O;
                }
            }
            List list4 = list2;
            if (c2221Vj != null) {
            }
            if (map == null) {
                map = R50.O;
            }
            Map mapH2 = PU0.h(str, map);
            if (c2221Vj != null) {
                j = c2221Vj.f;
            } else {
                j = 0;
            }
            interfaceC0139Bi1.k(new C2221Vj(str, jLongValue, z2, list4, mapH2, j));
        }
    }

    public final C2221Vj h() {
        C2221Vj c2221Vj = (C2221Vj) this.b.a();
        if (c2221Vj == null) {
            return null;
        }
        String str = c2221Vj.a;
        if (AbstractC8011tn2.o(str)) {
            return null;
        }
        Long l = (Long) c2221Vj.e.get(str);
        if (l == null) {
            return c2221Vj;
        }
        if (((Number) this.d.a()).longValue() - l.longValue() < 21600000) {
            return null;
        }
        return c2221Vj;
    }
}
