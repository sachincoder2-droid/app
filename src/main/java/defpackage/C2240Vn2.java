package defpackage;

import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Vn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2240Vn2 {
    public static final HashMap d = new HashMap();
    public static final HashMap e = new HashMap();
    public static final AtomicLong f = new AtomicLong(0);
    public final InterfaceC0035Ai0 a;
    public final InterfaceC0035Ai0 b;
    public final InterfaceC0035Ai0 c;

    public C2240Vn2(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0035Ai0 interfaceC0035Ai2) {
        this.a = interfaceC0035Ai0;
        this.b = interfaceC0035Ai1;
        this.c = interfaceC0035Ai2;
    }

    public static final List a(C2240Vn2 c2240Vn2, int i) {
        ArrayList arrayList;
        ArrayList arrayListC0;
        ArrayList arrayListI = c2240Vn2.i();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListI) {
            if (g(n((C0265Cn2) obj)) <= jCurrentTimeMillis) {
                arrayList2.add(obj);
            }
        }
        boolean z = !arrayList2.isEmpty();
        List listK0 = arrayList2;
        if (!z) {
            listK0 = AbstractC6552oM.k0(arrayListI, new G30(c2240Vn2, 9));
        }
        if (listK0.size() <= 1) {
            return listK0;
        }
        EnumC0577Fn2 enumC0577Fn2 = (EnumC0577Fn2) c2240Vn2.c.a();
        long andIncrement = f.getAndIncrement();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listK0) {
            if (((C0265Cn2) obj2).c()) {
                arrayList3.add(obj2);
            } else {
                arrayList4.add(obj2);
            }
        }
        if (arrayList4.size() <= 1) {
            arrayListC0 = AbstractC6552oM.c0(arrayList4, arrayList3);
        } else {
            C6718oz0 c6718oz0 = EnumC0577Fn2.P;
            int size = arrayList4.size();
            c6718oz0.getClass();
            int i2 = 0;
            if (size <= 1) {
                arrayList = new ArrayList(size);
                while (i2 < size) {
                    arrayList.add(Integer.valueOf(i2));
                    i2++;
                }
            } else if (enumC0577Fn2 == EnumC0577Fn2.BEST_FIRST) {
                arrayList = new ArrayList(size);
                while (i2 < size) {
                    arrayList.add(Integer.valueOf(i2));
                    i2++;
                }
            } else {
                long j = andIncrement + ((long) i);
                ArrayList arrayList5 = new ArrayList(((size + 1) * size) / 2);
                for (int i3 = 0; i3 < size; i3++) {
                    for (int i4 = 0; i4 < size; i4++) {
                        if (size - i4 > i3) {
                            arrayList5.add(Integer.valueOf(i4));
                        }
                    }
                }
                int iIntValue = ((Number) arrayList5.get((int) (((j % ((long) arrayList5.size())) + ((long) arrayList5.size())) % ((long) arrayList5.size())))).intValue();
                ArrayList arrayList6 = new ArrayList(size);
                while (i2 < size) {
                    arrayList6.add(Integer.valueOf((iIntValue + i2) % size));
                    i2++;
                }
                arrayList = arrayList6;
            }
            ArrayList arrayList7 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList7.add((C0265Cn2) arrayList4.get(((Number) it.next()).intValue()));
            }
            arrayListC0 = AbstractC6552oM.c0(arrayList7, arrayList3);
        }
        return arrayListC0;
    }

    public static final void b(C2240Vn2 c2240Vn2, String str, long j) {
        HashMap map = d;
        synchronized (map) {
            map.put(str, Long.valueOf(System.currentTimeMillis() + j));
        }
    }

    public static final String c(C2240Vn2 c2240Vn2, C0265Cn2 c0265Cn2) {
        c2240Vn2.getClass();
        if (c0265Cn2.b()) {
            String str = (String) AbstractC6552oM.K(j(c2240Vn2, c0265Cn2));
            return str == null ? "gemini" : str;
        }
        boolean zA = c0265Cn2.a();
        String str2 = c0265Cn2.e;
        return (zA && AbstractC8011tn2.o(str2)) ? "claude-haiku-4-5" : str2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object d(C2240Vn2 c2240Vn2, String str, InterfaceC4174fU interfaceC4174fU) {
        C2032Tn2 c2032Tn2;
        long j;
        c2240Vn2.getClass();
        if (interfaceC4174fU instanceof C2032Tn2) {
            c2032Tn2 = (C2032Tn2) interfaceC4174fU;
            int i = c2032Tn2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2032Tn2.U = i - Integer.MIN_VALUE;
            } else {
                c2032Tn2 = new C2032Tn2(c2240Vn2, interfaceC4174fU);
            }
        } else {
            c2032Tn2 = new C2032Tn2(c2240Vn2, interfaceC4174fU);
        }
        Object obj = c2032Tn2.S;
        XU xu = XU.O;
        int i2 = c2032Tn2.U;
        if (i2 == 0) {
            Gg3.i(obj);
            HashMap map = e;
            synchronized (map) {
                Long l = (Long) map.get(str);
                if (l == null) {
                    l = new Long(0L);
                }
                long jLongValue = l.longValue() + 1100;
                long jCurrentTimeMillis = System.currentTimeMillis();
                j = jLongValue > jCurrentTimeMillis ? jLongValue - jCurrentTimeMillis : 0L;
            }
            if (j > 0) {
                c2032Tn2.R = str;
                c2032Tn2.U = 1;
                if (R03.b(j, c2032Tn2) == xu) {
                    return xu;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c2032Tn2.R;
            Gg3.i(obj);
        }
        HashMap map2 = e;
        synchronized (map2) {
            map2.put(str, new Long(System.currentTimeMillis()));
        }
        return UG2.a;
    }

    public static C0681Gn2 e(C2240Vn2 c2240Vn2, C0265Cn2 c0265Cn2, String str, String str2, String str3, List list, boolean z, int i) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            list = C7461rk0.o;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        String strH = c2240Vn2.h(c0265Cn2);
        int i2 = 8192;
        int i3 = 8192;
        if (c0265Cn2.c()) {
            KE1 ke1 = new KE1(0, str3, 8192, 57);
            return new C0681Gn2(ke1.a(str, str2), ke1.g);
        }
        if (c0265Cn2.b()) {
            if (!AbstractC8011tn2.o(c0265Cn2.e)) {
                list = AbstractC6552oM.c0(list, Collections.singletonList(c0265Cn2.e));
            }
            C7461rk0 c7461rk0 = new C7461rk0(strH, list, 0, false, !z, 44);
            return new C0681Gn2(c7461rk0.c(str, str2), c7461rk0.h, c7461rk0.i, c7461rk0.j, c7461rk0.k, c7461rk0.l);
        }
        if (!c0265Cn2.a()) {
            C1394Nk0 c1394Nk0 = new C1394Nk0(strH, c0265Cn2.c, c0265Cn2.e, c0265Cn2.b, (Integer) i3, 32);
            return new C0681Gn2(c1394Nk0.a(str, str2), c1394Nk0.a);
        }
        C2197Vd c2197Vd = new C2197Vd(i2, 8, strH, c0265Cn2.e);
        return new C0681Gn2(c2197Vd.a(str, str2), c2197Vd.e);
    }

    public static Object f(C2240Vn2 c2240Vn2, String str, String str2, AbstractC4710hU abstractC4710hU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C1616Pn2(c2240Vn2, 0, new C1097Kn2(c2240Vn2, str, str2, null), "code", 90000L, null), abstractC4710hU);
    }

    public static long g(String str) {
        Long l;
        HashMap map = d;
        synchronized (map) {
            l = (Long) map.get(str);
            if (l == null) {
                l = 0L;
            }
        }
        return l.longValue();
    }

    public static List j(C2240Vn2 c2240Vn2, C0265Cn2 c0265Cn2) {
        List list = C7461rk0.o;
        c2240Vn2.getClass();
        String str = c0265Cn2.e;
        return AbstractC8011tn2.o(str) ^ true ? AbstractC6552oM.c0(list, Collections.singletonList(str)) : list;
    }

    public static String n(C0265Cn2 c0265Cn2) {
        StringBuilder sbI = AbstractC6079mb1.i(c0265Cn2.b, "|");
        sbI.append(c0265Cn2.c);
        sbI.append("|");
        sbI.append(c0265Cn2.e);
        return sbI.toString();
    }

    public static Object q(C2240Vn2 c2240Vn2, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        c2240Vn2.getClass();
        return c2240Vn2.p("text", 0, new C1824Rn2(c2240Vn2, str, str2, null), interfaceC4174fU);
    }

    public static Object r(C2240Vn2 c2240Vn2, String str, String str2, AbstractC4710hU abstractC4710hU) {
        c2240Vn2.getClass();
        return AbstractC5030if3.h(AbstractC5651l00.b, new C1616Pn2(c2240Vn2, 0, new C1928Sn2(c2240Vn2, str, str2, null), "think", 60000L, null), abstractC4710hU);
    }

    public final String h(C0265Cn2 c0265Cn2) {
        boolean zB = c0265Cn2.b();
        String str = c0265Cn2.d;
        return (zB && AbstractC8011tn2.o(str)) ? (String) this.b.a() : str;
    }

    public final ArrayList i() {
        List list = (List) this.a.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C0265Cn2 c0265Cn2 = (C0265Cn2) obj;
            if (c0265Cn2.g && (c0265Cn2.c() || (!AbstractC8011tn2.o(h(c0265Cn2))))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:151:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:155:0x0512  */
    /* JADX WARN: Code duplicated, block: B:157:0x051d  */
    /* JADX WARN: Code duplicated, block: B:158:0x051f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0533  */
    /* JADX WARN: Code duplicated, block: B:163:0x053c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0543  */
    /* JADX WARN: Code duplicated, block: B:167:0x0547  */
    /* JADX WARN: Code duplicated, block: B:168:0x054d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0551  */
    /* JADX WARN: Code duplicated, block: B:173:0x0555  */
    /* JADX WARN: Code duplicated, block: B:179:0x0599  */
    /* JADX WARN: Code duplicated, block: B:181:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:192:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:197:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:19:0x00db  */
    /* JADX WARN: Code duplicated, block: B:202:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:204:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:207:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:208:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:210:0x0602  */
    /* JADX WARN: Code duplicated, block: B:211:0x0607  */
    /* JADX WARN: Code duplicated, block: B:214:0x060f  */
    /* JADX WARN: Code duplicated, block: B:218:0x0618  */
    /* JADX WARN: Code duplicated, block: B:222:0x062c  */
    /* JADX WARN: Code duplicated, block: B:224:0x0630  */
    /* JADX WARN: Code duplicated, block: B:226:0x0637  */
    /* JADX WARN: Code duplicated, block: B:228:0x063b  */
    /* JADX WARN: Code duplicated, block: B:229:0x063e  */
    /* JADX WARN: Code duplicated, block: B:232:0x0649  */
    /* JADX WARN: Code duplicated, block: B:234:0x0651  */
    /* JADX WARN: Code duplicated, block: B:307:0x04b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x065a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x05d2 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:0x05cc A[EDGE_INSN: B:335:0x05cc->B:188:0x05cc BREAK  A[LOOP:1: B:44:0x0195->B:187:0x05b9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x05cc A[ADDED_TO_REGION, EDGE_INSN: B:336:0x05cc->B:188:0x05cc BREAK  A[LOOP:1: B:44:0x0195->B:187:0x05b9], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0150  */
    public final AbstractC7904tP0 k(C0265Cn2 c0265Cn2, String str, boolean z, String str2, C3020b90 c3020b90, C1799Rh1 c1799Rh1, SD0 sd0) throws JSONException {
        String strE;
        RN1 rn1;
        Long lValueOf;
        boolean z2;
        ArrayList arrayList;
        long j;
        int i;
        C1390Nj0 c1390Nj0;
        Object nu1;
        AbstractC7904tP0 abstractC7904tP0D;
        String str3;
        long jCurrentTimeMillis;
        boolean z3;
        AbstractC4248fk0 abstractC4248fk0;
        AbstractC4248fk0 abstractC4248fk1;
        C7368rP0 c7368rP0;
        int i2;
        Integer numValueOf;
        Integer num;
        boolean zEquals;
        String str4;
        boolean z4;
        C7368rP0 c7368rP1;
        EnumC4642hD enumC4642hD;
        EnumC4642hD enumC4642hD2;
        RN1 rn2;
        Long l;
        long jLongValue;
        Long l2;
        String str5 = str2;
        C3020b90 c3020b91 = c3020b90;
        SD0 sd1 = sd0;
        C1390Nj0 c1390Nj1 = C1390Nj0.d;
        C3208br2 c3208br2 = C7461rk0.n;
        int iA = AbstractC8755wa3.a(c3020b91.a, 0, c3020b91.b);
        C1702Qj0 c1702Qj0 = C6390nk0.a;
        ArrayList<String> arrayListG = C6390nk0.g(str, j(this, c0265Cn2));
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C7368rP0 c7368rP2 = new C7368rP0("no model", true, false, false, null, null, 60);
        Object obj = null;
        AbstractC7904tP0 c7368rP3 = c7368rP2;
        C7636sP0 c7636sP0 = null;
        Long l3 = null;
        for (String str6 : arrayListG) {
            if (sd1 != null && !sd0.c()) {
                return new C7368rP0("cancelled", false, false, false, null, null, 60);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            ArrayList arrayList4 = arrayListG;
            C7636sP0 c7636sP1 = c7636sP0;
            int i3 = iA;
            AbstractC7904tP0 abstractC7904tP0 = c7368rP3;
            Long l4 = l3;
            iA = iA;
            ArrayList arrayList5 = arrayList3;
            AbstractC6612oa3 abstractC6612oa3A = c1390Nj1.a(i3, jCurrentTimeMillis2, str2, str6);
            if (abstractC6612oa3A instanceof C1183Lj0) {
                C1183Lj0 c1183Lj0 = (C1183Lj0) abstractC6612oa3A;
                arrayList2.add(c1183Lj0.b);
                arrayList5.add(str6 + ":pace" + (c1183Lj0.a / ((long) 1000)) + "s");
                if (c1183Lj0.b.b()) {
                    lValueOf = Long.valueOf(Math.min(l4 != null ? l4.longValue() : Long.MAX_VALUE, c1183Lj0.a));
                    l3 = lValueOf;
                } else {
                    l3 = l4;
                }
                arrayListG = arrayList4;
                arrayList3 = arrayList5;
                iA = iA;
                c7636sP0 = c7636sP1;
                c7368rP3 = abstractC7904tP0;
                obj = null;
            } else if (abstractC6612oa3A instanceof C1286Mj0) {
                C1286Mj0 c1286Mj0 = (C1286Mj0) abstractC6612oa3A;
                arrayList2.add(c1286Mj0.a);
                arrayList5.add(str6 + ":" + c1286Mj0.a.name());
                if (c1286Mj0.a.b()) {
                    lValueOf = Long.valueOf(Math.min(l4 != null ? l4.longValue() : Long.MAX_VALUE, AbstractC9316yf3.c(c1286Mj0.b - jCurrentTimeMillis2, 0L)));
                    l3 = lValueOf;
                } else {
                    l3 = l4;
                }
                arrayListG = arrayList4;
                arrayList3 = arrayList5;
                iA = iA;
                c7636sP0 = c7636sP1;
                c7368rP3 = abstractC7904tP0;
                obj = null;
            } else {
                abstractC6612oa3A.equals(C1079Kj0.a);
                AP0 ap0 = AP0.a;
                if (!AbstractC8011tn2.o(str)) {
                    if (!z) {
                        C0432Ed1 c0432Ed1 = C8648wA0.a;
                        if (C8648wA0.a()) {
                            z2 = false;
                        }
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 || !AP0.e.contains(str6)) {
                    C1390Nj0 c1390Nj2 = C1390Nj0.d;
                    int i4 = AbstractC8011tn2.u(str6, "gemini-3", false) ? 1 : 2;
                    boolean z5 = true;
                    while (true) {
                        JSONObject jSONObject = new JSONObject();
                        if (!AbstractC8011tn2.o(c3020b91.a)) {
                            jSONObject.put("system_instruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", c3020b91.a))));
                        }
                        arrayList = arrayList5;
                        jSONObject.put("contents", new JSONArray().put(AbstractC0094Ax.p("role", "user").put("parts", new JSONArray().put(new JSONObject().put("text", c3020b91.b)))));
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("maxOutputTokens", c3020b91.c);
                        int iC = AbstractC0094Ax.C(i4);
                        if (iC == 0) {
                            jSONObject2.put("thinkingConfig", new JSONObject().put("thinkingLevel", "medium").put("includeThoughts", true));
                        } else if (iC == 1) {
                            jSONObject2.put("thinkingConfig", new JSONObject().put("thinkingBudget", -1).put("includeThoughts", true));
                        }
                        jSONObject.put("generationConfig", jSONObject2);
                        String string = jSONObject.toString();
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        if (!z5) {
                            synchronized (c1390Nj2.b) {
                                C0975Jj0 c0975Jj0I = c1390Nj2.i(jCurrentTimeMillis3, str5, str6);
                                C1390Nj0.f(c0975Jj0I, jCurrentTimeMillis3);
                                c0975Jj0I.a.h(Long.valueOf(jCurrentTimeMillis3));
                            }
                        }
                        C8440vP0 c8440vP0 = new C8440vP0();
                        if (z2) {
                            S72.g.getClass();
                            if (C3809e62.f(str)) {
                                KT1 kt1 = new KT1();
                                kt1.f("https://generativelanguage.googleapis.com/v1beta/models/" + str6 + ":streamGenerateContent?alt=sse");
                                kt1.c.g("x-goog-api-key", str);
                                Charset charset = SD.a;
                                C0432Ed1 c0432Ed1D = AP0.b;
                                if (c0432Ed1D != null) {
                                    Charset charsetA = c0432Ed1D.a(null);
                                    if (charsetA == null) {
                                        Pattern pattern = C0432Ed1.d;
                                        c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                                    } else {
                                        charset = charsetA;
                                    }
                                }
                                byte[] bytes = string.getBytes(charset);
                                int length = bytes.length;
                                AbstractC5471kJ2.c(bytes.length, 0, length);
                                kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
                                j = jCurrentTimeMillis3;
                                i = i4;
                                c1390Nj0 = c1390Nj2;
                                abstractC7904tP0D = AP0.b(kt1.a(), sd1, c8440vP0, new C5670l4(str6, c1799Rh1, sd0, c8440vP0, 16));
                            } else {
                                abstractC7904tP0D = new C7368rP0("key has whitespace", false, false, true, null, EnumC4642hD.V, 20);
                                j = jCurrentTimeMillis3;
                                i = i4;
                                c1390Nj0 = c1390Nj2;
                            }
                        } else {
                            j = jCurrentTimeMillis3;
                            i = i4;
                            c1390Nj0 = c1390Nj2;
                            try {
                                C0432Ed1 c0432Ed2 = C8648wA0.a;
                                AbstractC8780wf3 abstractC8780wf3L = C8648wA0.l(str6, string, new C2650Zm0(c8440vP0, 18));
                                if (abstractC8780wf3L instanceof C7308rA0) {
                                    GU1 gu1 = ((C7308rA0) abstractC8780wf3L).a;
                                    InterfaceC8062u00 interfaceC8062u00U = sd1 != null ? sd1.U(new C2650Zm0(gu1, 17)) : null;
                                    try {
                                        try {
                                            abstractC7904tP0D = ap0.a(str6, gu1.U.w(), c1799Rh1, sd0, c8440vP0);
                                            if (interfaceC8062u00U != null) {
                                                interfaceC8062u00U.a();
                                            }
                                        } catch (Exception e2) {
                                            if (sd1 == null || sd0.c()) {
                                                String message = e2.getMessage();
                                                if (message == null) {
                                                    message = e2.getClass().getSimpleName();
                                                }
                                                abstractC7904tP0D = new C7368rP0("stream broke: ".concat(message), true, false, false, new C2534Yj0(e2.getClass().getSimpleName()), null, 44);
                                            } else {
                                                abstractC7904tP0D = new C7368rP0("cancelled", false, false, false, null, null, 60);
                                            }
                                            if (interfaceC8062u00U != null) {
                                            }
                                            gu1.close();
                                            c8440vP0.b();
                                            synchronized (c8440vP0.a) {
                                                str3 = c8440vP0.e;
                                                if (str3 != null) {
                                                    zEquals = str3.equals("first byte");
                                                    if (zEquals) {
                                                        str4 = "no first word in 60s";
                                                    } else {
                                                        str4 = "not done in 300s";
                                                    }
                                                    abstractC7904tP0D = new C7368rP0(AbstractC7055qD2.k(str6, ": too slow (", str4, ")"), true, false, false, new C3445ck0(System.currentTimeMillis() - c8440vP0.b, zEquals), null, 44);
                                                }
                                                jCurrentTimeMillis = System.currentTimeMillis();
                                                if (!(abstractC7904tP0D instanceof C7101qP0)) {
                                                    i2 = ((C7101qP0) abstractC7904tP0D).c;
                                                    numValueOf = Integer.valueOf(i2);
                                                    if (i2 > 0) {
                                                        num = numValueOf;
                                                    } else {
                                                        num = null;
                                                    }
                                                    arrayListG = arrayList4;
                                                    arrayList2 = arrayList2;
                                                    z3 = true;
                                                    c1390Nj0.h(str2, str6, num, j, jCurrentTimeMillis);
                                                } else {
                                                    arrayListG = arrayList4;
                                                    arrayList2 = arrayList2;
                                                    z3 = true;
                                                    if (!(abstractC7904tP0D instanceof C7636sP0)) {
                                                        abstractC4248fk1 = ((C7636sP0) abstractC7904tP0D).c;
                                                    } else {
                                                        if (abstractC7904tP0D instanceof C7368rP0) {
                                                            abstractC4248fk1 = ((C7368rP0) abstractC7904tP0D).e;
                                                        } else {
                                                            if (abstractC7904tP0D instanceof C6833pP0) {
                                                                throw new C6288nN();
                                                            }
                                                            abstractC4248fk0 = null;
                                                        }
                                                        if (abstractC4248fk0 == null) {
                                                            c1390Nj0.g(str2, str6, abstractC4248fk0, jCurrentTimeMillis);
                                                            try {
                                                                File file = AbstractC3806e6.a;
                                                                String strA = abstractC4248fk0.a();
                                                                long j2 = jCurrentTimeMillis - j;
                                                                StringBuilder sb = new StringBuilder("GEMINI fault model=");
                                                                sb.append(str6);
                                                                sb.append(" ");
                                                                sb.append(strA);
                                                                sb.append(" route=");
                                                                str5 = str2;
                                                                try {
                                                                    sb.append(str5);
                                                                    sb.append(" ms=");
                                                                    sb.append(j2);
                                                                    sb.append(" stream=1");
                                                                    AbstractC3806e6.c(sb.toString());
                                                                } catch (Throwable unused) {
                                                                }
                                                            } catch (Throwable unused2) {
                                                                str5 = str2;
                                                            }
                                                        }
                                                        if (abstractC7904tP0D instanceof C7368rP0) {
                                                            break;
                                                        }
                                                        c7368rP0 = (C7368rP0) abstractC7904tP0D;
                                                        if (!AbstractC5868ln2.x(c7368rP0.a, "thinking", z3)) {
                                                            break;
                                                        }
                                                        break;
                                                        c7368rP3 = abstractC7904tP0D;
                                                        if (!(c7368rP3 instanceof C7101qP0)) {
                                                            return c7368rP3;
                                                        }
                                                        z4 = c7368rP3 instanceof C7368rP0;
                                                        if (!z4) {
                                                        }
                                                        if (c7368rP3 instanceof C7636sP0) {
                                                            c7636sP0 = (C7636sP0) c7368rP3;
                                                            enumC4642hD2 = c7636sP0.d;
                                                            if (enumC4642hD2 == null) {
                                                                enumC4642hD2 = EnumC4642hD.S;
                                                            }
                                                            arrayList2.add(enumC4642hD2);
                                                            rn2 = c7636sP0.a;
                                                            if (rn2.b) {
                                                                c7636sP0 = c7636sP1;
                                                            } else if (c7636sP1 != null) {
                                                                l = rn2.a;
                                                                if (l != null) {
                                                                    jLongValue = l.longValue();
                                                                } else {
                                                                    jLongValue = Long.MAX_VALUE;
                                                                }
                                                                l2 = c7636sP1.a.a;
                                                                if (jLongValue >= (l2 != null ? l2.longValue() : Long.MAX_VALUE)) {
                                                                    c7636sP0 = c7636sP1;
                                                                }
                                                            }
                                                        } else {
                                                            if (z4) {
                                                                c7368rP1 = (C7368rP0) c7368rP3;
                                                                enumC4642hD = c7368rP1.f;
                                                                if (enumC4642hD == null) {
                                                                    if (c7368rP1.c) {
                                                                        enumC4642hD = EnumC4642hD.X;
                                                                    } else {
                                                                        enumC4642hD = EnumC4642hD.b0;
                                                                    }
                                                                }
                                                                arrayList2.add(enumC4642hD);
                                                                if (c7368rP1.e instanceof C2430Xj0) {
                                                                    C1702Qj0 c1702Qj1 = C6390nk0.a;
                                                                    C6390nk0.f(str);
                                                                }
                                                                c7636sP0 = c7636sP1;
                                                            } else {
                                                                str5 = str5;
                                                                c7636sP0 = c7636sP1;
                                                                c7368rP3 = abstractC7904tP0;
                                                            }
                                                            l3 = l4;
                                                            c1390Nj1 = c1390Nj1;
                                                            arrayList3 = arrayList;
                                                            obj = null;
                                                            c3020b91 = c3020b90;
                                                            sd1 = sd0;
                                                        }
                                                        l3 = l4;
                                                        c1390Nj1 = c1390Nj1;
                                                        arrayList3 = arrayList;
                                                        obj = null;
                                                        c3020b91 = c3020b90;
                                                        sd1 = sd0;
                                                    }
                                                    abstractC4248fk0 = abstractC4248fk1;
                                                    if (abstractC4248fk0 == null) {
                                                        c1390Nj0.g(str2, str6, abstractC4248fk0, jCurrentTimeMillis);
                                                        File file2 = AbstractC3806e6.a;
                                                        String strA2 = abstractC4248fk0.a();
                                                        long j3 = jCurrentTimeMillis - j;
                                                        StringBuilder sb2 = new StringBuilder("GEMINI fault model=");
                                                        sb2.append(str6);
                                                        sb2.append(" ");
                                                        sb2.append(strA2);
                                                        sb2.append(" route=");
                                                        str5 = str2;
                                                        sb2.append(str5);
                                                        sb2.append(" ms=");
                                                        sb2.append(j3);
                                                        sb2.append(" stream=1");
                                                        AbstractC3806e6.c(sb2.toString());
                                                    }
                                                    if (abstractC7904tP0D instanceof C7368rP0) {
                                                        break;
                                                        break;
                                                    }
                                                    c7368rP0 = (C7368rP0) abstractC7904tP0D;
                                                    if (!AbstractC5868ln2.x(c7368rP0.a, "thinking", z3)) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    c7368rP3 = abstractC7904tP0D;
                                                    if (!(c7368rP3 instanceof C7101qP0)) {
                                                        return c7368rP3;
                                                    }
                                                    z4 = c7368rP3 instanceof C7368rP0;
                                                    if (!z4) {
                                                    }
                                                    if (c7368rP3 instanceof C7636sP0) {
                                                        c7636sP0 = (C7636sP0) c7368rP3;
                                                        enumC4642hD2 = c7636sP0.d;
                                                        if (enumC4642hD2 == null) {
                                                            enumC4642hD2 = EnumC4642hD.S;
                                                        }
                                                        arrayList2.add(enumC4642hD2);
                                                        rn2 = c7636sP0.a;
                                                        if (rn2.b) {
                                                            c7636sP0 = c7636sP1;
                                                        } else if (c7636sP1 != null) {
                                                            l = rn2.a;
                                                            if (l != null) {
                                                                jLongValue = l.longValue();
                                                            } else {
                                                                jLongValue = Long.MAX_VALUE;
                                                            }
                                                            l2 = c7636sP1.a.a;
                                                            if (jLongValue >= (l2 != null ? l2.longValue() : Long.MAX_VALUE)) {
                                                                c7636sP0 = c7636sP1;
                                                            }
                                                        }
                                                    } else {
                                                        if (z4) {
                                                            c7368rP1 = (C7368rP0) c7368rP3;
                                                            enumC4642hD = c7368rP1.f;
                                                            if (enumC4642hD == null) {
                                                                if (c7368rP1.c) {
                                                                    enumC4642hD = EnumC4642hD.X;
                                                                } else {
                                                                    enumC4642hD = EnumC4642hD.b0;
                                                                }
                                                            }
                                                            arrayList2.add(enumC4642hD);
                                                            if (c7368rP1.e instanceof C2430Xj0) {
                                                                C1702Qj0 c1702Qj2 = C6390nk0.a;
                                                                C6390nk0.f(str);
                                                            }
                                                            c7636sP0 = c7636sP1;
                                                        } else {
                                                            str5 = str5;
                                                            c7636sP0 = c7636sP1;
                                                            c7368rP3 = abstractC7904tP0;
                                                        }
                                                        l3 = l4;
                                                        c1390Nj1 = c1390Nj1;
                                                        arrayList3 = arrayList;
                                                        obj = null;
                                                        c3020b91 = c3020b90;
                                                        sd1 = sd0;
                                                    }
                                                    l3 = l4;
                                                    c1390Nj1 = c1390Nj1;
                                                    arrayList3 = arrayList;
                                                    obj = null;
                                                    c3020b91 = c3020b90;
                                                    sd1 = sd0;
                                                }
                                                str5 = str2;
                                                if (abstractC7904tP0D instanceof C7368rP0) {
                                                    break;
                                                    break;
                                                }
                                                c7368rP0 = (C7368rP0) abstractC7904tP0D;
                                                if (!AbstractC5868ln2.x(c7368rP0.a, "thinking", z3)) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                c7368rP3 = abstractC7904tP0D;
                                                if (!(c7368rP3 instanceof C7101qP0)) {
                                                    return c7368rP3;
                                                }
                                                z4 = c7368rP3 instanceof C7368rP0;
                                                if (!z4) {
                                                }
                                                if (c7368rP3 instanceof C7636sP0) {
                                                    c7636sP0 = (C7636sP0) c7368rP3;
                                                    enumC4642hD2 = c7636sP0.d;
                                                    if (enumC4642hD2 == null) {
                                                        enumC4642hD2 = EnumC4642hD.S;
                                                    }
                                                    arrayList2.add(enumC4642hD2);
                                                    rn2 = c7636sP0.a;
                                                    if (rn2.b) {
                                                        c7636sP0 = c7636sP1;
                                                    } else if (c7636sP1 != null) {
                                                        l = rn2.a;
                                                        if (l != null) {
                                                            jLongValue = l.longValue();
                                                        } else {
                                                            jLongValue = Long.MAX_VALUE;
                                                        }
                                                        l2 = c7636sP1.a.a;
                                                        if (jLongValue >= (l2 != null ? l2.longValue() : Long.MAX_VALUE)) {
                                                            c7636sP0 = c7636sP1;
                                                        }
                                                    }
                                                } else {
                                                    if (z4) {
                                                        c7368rP1 = (C7368rP0) c7368rP3;
                                                        enumC4642hD = c7368rP1.f;
                                                        if (enumC4642hD == null) {
                                                            if (c7368rP1.c) {
                                                                enumC4642hD = EnumC4642hD.X;
                                                            } else {
                                                                enumC4642hD = EnumC4642hD.b0;
                                                            }
                                                        }
                                                        arrayList2.add(enumC4642hD);
                                                        if (c7368rP1.e instanceof C2430Xj0) {
                                                            C1702Qj0 c1702Qj3 = C6390nk0.a;
                                                            C6390nk0.f(str);
                                                        }
                                                        c7636sP0 = c7636sP1;
                                                    } else {
                                                        str5 = str5;
                                                        c7636sP0 = c7636sP1;
                                                        c7368rP3 = abstractC7904tP0;
                                                    }
                                                    l3 = l4;
                                                    c1390Nj1 = c1390Nj1;
                                                    arrayList3 = arrayList;
                                                    obj = null;
                                                    c3020b91 = c3020b90;
                                                    sd1 = sd0;
                                                }
                                                l3 = l4;
                                                c1390Nj1 = c1390Nj1;
                                                arrayList3 = arrayList;
                                                obj = null;
                                                c3020b91 = c3020b90;
                                                sd1 = sd0;
                                            }
                                        }
                                        try {
                                            gu1.close();
                                        } catch (Throwable unused3) {
                                        }
                                    } catch (Throwable th) {
                                        if (interfaceC8062u00U != null) {
                                            interfaceC8062u00U.a();
                                        }
                                        try {
                                            gu1.close();
                                        } catch (Throwable unused4) {
                                        }
                                        throw th;
                                    }
                                } else if (abstractC8780wf3L instanceof C6505oA0) {
                                    try {
                                        nu1 = new JSONObject(((C6505oA0) abstractC8780wf3L).b).optString("error");
                                    } catch (Throwable th2) {
                                        nu1 = new NU1(th2);
                                    }
                                    if (nu1 instanceof NU1) {
                                        nu1 = "";
                                    }
                                    if (AbstractC2894ag3.b(nu1, "model_denied")) {
                                        AP0.e.add(str6);
                                        abstractC7904tP0D = new C7368rP0(str6.concat(" relay allowlist me nahi"), false, true, false, null, EnumC4642hD.X, 24);
                                    } else {
                                        abstractC7904tP0D = AP0.d(((C6505oA0) abstractC8780wf3L).a, str6, null, ((C6505oA0) abstractC8780wf3L).b);
                                    }
                                } else if (abstractC8780wf3L instanceof C7041qA0) {
                                    abstractC7904tP0D = new C6833pP0(AbstractC5868ln2.s0("relay " + ((C7041qA0) abstractC8780wf3L).a + ": " + ((C7041qA0) abstractC8780wf3L).b).toString());
                                } else if (abstractC8780wf3L instanceof C7576sA0) {
                                    abstractC7904tP0D = new C7368rP0("relay: " + ((C7576sA0) abstractC8780wf3L).a, true, false, false, new C2534Yj0(AbstractC5868ln2.p0(60, ((C7576sA0) abstractC8780wf3L).a)), null, 44);
                                } else {
                                    if (!abstractC8780wf3L.equals(C6773pA0.a)) {
                                        throw new C6288nN();
                                    }
                                    abstractC7904tP0D = new C7368rP0(str6.concat(": no relay and no key"), false, false, false, null, EnumC4642hD.W, 28);
                                }
                                c8440vP0.b();
                            } catch (Throwable th3) {
                                c8440vP0.b();
                                throw th3;
                            }
                        }
                        synchronized (c8440vP0.a) {
                            str3 = c8440vP0.e;
                        }
                        if (str3 != null && ((sd1 == null || sd0.c()) && (!(abstractC7904tP0D instanceof C7101qP0) || ((C7101qP0) abstractC7904tP0D).b))) {
                            zEquals = str3.equals("first byte");
                            if (zEquals) {
                                str4 = "no first word in 60s";
                            } else {
                                str4 = "not done in 300s";
                            }
                            abstractC7904tP0D = new C7368rP0(AbstractC7055qD2.k(str6, ": too slow (", str4, ")"), true, false, false, new C3445ck0(System.currentTimeMillis() - c8440vP0.b, zEquals), null, 44);
                        }
                        jCurrentTimeMillis = System.currentTimeMillis();
                        if (!(abstractC7904tP0D instanceof C7101qP0)) {
                            arrayListG = arrayList4;
                            arrayList2 = arrayList2;
                            z3 = true;
                            if (!(abstractC7904tP0D instanceof C7636sP0)) {
                                if (abstractC7904tP0D instanceof C7368rP0) {
                                    abstractC4248fk1 = ((C7368rP0) abstractC7904tP0D).e;
                                } else {
                                    if (abstractC7904tP0D instanceof C6833pP0) {
                                        throw new C6288nN();
                                    }
                                    abstractC4248fk0 = null;
                                }
                                if (abstractC4248fk0 == null) {
                                    c1390Nj0.g(str2, str6, abstractC4248fk0, jCurrentTimeMillis);
                                    File file3 = AbstractC3806e6.a;
                                    String strA3 = abstractC4248fk0.a();
                                    long j4 = jCurrentTimeMillis - j;
                                    StringBuilder sb3 = new StringBuilder("GEMINI fault model=");
                                    sb3.append(str6);
                                    sb3.append(" ");
                                    sb3.append(strA3);
                                    sb3.append(" route=");
                                    str5 = str2;
                                    sb3.append(str5);
                                    sb3.append(" ms=");
                                    sb3.append(j4);
                                    sb3.append(" stream=1");
                                    AbstractC3806e6.c(sb3.toString());
                                }
                                if (abstractC7904tP0D instanceof C7368rP0) {
                                    break;
                                    break;
                                }
                                c7368rP0 = (C7368rP0) abstractC7904tP0D;
                                if (!AbstractC5868ln2.x(c7368rP0.a, "thinking", z3) || !AbstractC5868ln2.x(c7368rP0.a, "400", false)) {
                                    break;
                                    break;
                                }
                                int i5 = 3;
                                if (i == 3) {
                                    break;
                                }
                                if (i == z3) {
                                    i5 = 2;
                                }
                                str5 = str5;
                                arrayList4 = arrayListG;
                                arrayList2 = arrayList2;
                                c1390Nj2 = c1390Nj0;
                                l4 = l4;
                                c1390Nj1 = c1390Nj1;
                                arrayList5 = arrayList;
                                c3020b91 = c3020b90;
                                sd1 = sd0;
                                i4 = i5;
                                z5 = false;
                            } else {
                                abstractC4248fk1 = ((C7636sP0) abstractC7904tP0D).c;
                            }
                            abstractC4248fk0 = abstractC4248fk1;
                            if (abstractC4248fk0 == null) {
                                c1390Nj0.g(str2, str6, abstractC4248fk0, jCurrentTimeMillis);
                                File file4 = AbstractC3806e6.a;
                                String strA4 = abstractC4248fk0.a();
                                long j5 = jCurrentTimeMillis - j;
                                StringBuilder sb4 = new StringBuilder("GEMINI fault model=");
                                sb4.append(str6);
                                sb4.append(" ");
                                sb4.append(strA4);
                                sb4.append(" route=");
                                str5 = str2;
                                sb4.append(str5);
                                sb4.append(" ms=");
                                sb4.append(j5);
                                sb4.append(" stream=1");
                                AbstractC3806e6.c(sb4.toString());
                            }
                            if (abstractC7904tP0D instanceof C7368rP0) {
                                break;
                                break;
                            }
                            c7368rP0 = (C7368rP0) abstractC7904tP0D;
                            if (!AbstractC5868ln2.x(c7368rP0.a, "thinking", z3)) {
                                break;
                                break;
                            }
                            break;
                            break;
                        }
                        i2 = ((C7101qP0) abstractC7904tP0D).c;
                        numValueOf = Integer.valueOf(i2);
                        if (i2 > 0) {
                            num = numValueOf;
                        } else {
                            num = null;
                        }
                        arrayListG = arrayList4;
                        arrayList2 = arrayList2;
                        z3 = true;
                        c1390Nj0.h(str2, str6, num, j, jCurrentTimeMillis);
                        str5 = str2;
                        if (abstractC7904tP0D instanceof C7368rP0) {
                            break;
                            break;
                        }
                        c7368rP0 = (C7368rP0) abstractC7904tP0D;
                        if (!AbstractC5868ln2.x(c7368rP0.a, "thinking", z3)) {
                            break;
                            break;
                        }
                        break;
                        break;
                    }
                    c7368rP3 = abstractC7904tP0D;
                } else {
                    arrayListG = arrayList4;
                    c7368rP3 = new C7368rP0(str6.concat(" relay allowlist me nahi (cached)"), false, true, false, null, EnumC4642hD.X, 24);
                    l4 = l4;
                    arrayList2 = arrayList2;
                    str5 = str5;
                    c1390Nj1 = c1390Nj1;
                    arrayList = arrayList5;
                }
                if (!(c7368rP3 instanceof C7101qP0) || (c7368rP3 instanceof C6833pP0)) {
                    return c7368rP3;
                }
                z4 = c7368rP3 instanceof C7368rP0;
                if (!z4 && ((C7368rP0) c7368rP3).d) {
                    return c7368rP3;
                }
                if (c7368rP3 instanceof C7636sP0) {
                    c7636sP0 = (C7636sP0) c7368rP3;
                    enumC4642hD2 = c7636sP0.d;
                    if (enumC4642hD2 == null) {
                        enumC4642hD2 = EnumC4642hD.S;
                    }
                    arrayList2.add(enumC4642hD2);
                    rn2 = c7636sP0.a;
                    if (rn2.b) {
                        c7636sP0 = c7636sP1;
                    } else if (c7636sP1 != null) {
                        l = rn2.a;
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = Long.MAX_VALUE;
                        }
                        l2 = c7636sP1.a.a;
                        if (jLongValue >= (l2 != null ? l2.longValue() : Long.MAX_VALUE)) {
                            c7636sP0 = c7636sP1;
                        }
                    }
                } else {
                    if (z4) {
                        c7368rP1 = (C7368rP0) c7368rP3;
                        enumC4642hD = c7368rP1.f;
                        if (enumC4642hD == null) {
                            if (c7368rP1.c) {
                                enumC4642hD = EnumC4642hD.X;
                            } else {
                                enumC4642hD = EnumC4642hD.b0;
                            }
                        }
                        arrayList2.add(enumC4642hD);
                        if (c7368rP1.e instanceof C2430Xj0) {
                            C1702Qj0 c1702Qj4 = C6390nk0.a;
                            C6390nk0.f(str);
                        }
                        c7636sP0 = c7636sP1;
                    } else {
                        str5 = str5;
                        c7636sP0 = c7636sP1;
                        c7368rP3 = abstractC7904tP0;
                    }
                    l3 = l4;
                    c1390Nj1 = c1390Nj1;
                    arrayList3 = arrayList;
                    obj = null;
                    c3020b91 = c3020b90;
                    sd1 = sd0;
                }
                l3 = l4;
                c1390Nj1 = c1390Nj1;
                arrayList3 = arrayList;
                obj = null;
                c3020b91 = c3020b90;
                sd1 = sd0;
            }
        }
        boolean z6 = true;
        AbstractC7904tP0 abstractC7904tP1 = c7368rP3;
        Long l5 = l3;
        ArrayList arrayList6 = arrayList3;
        ArrayList arrayList7 = arrayListG;
        ArrayList arrayList8 = arrayList2;
        String str7 = str5;
        C1390Nj0 c1390Nj3 = c1390Nj1;
        C7636sP0 c7636sP2 = c7636sP0;
        if (!arrayList6.isEmpty()) {
            File file5 = AbstractC3806e6.a;
            AbstractC3806e6.c("  CODE gemini pace/skip ".concat(AbstractC5868ln2.p0(300, AbstractC6552oM.Q(arrayList6, " ", null, null, null, 62))));
        }
        List list = EnumC4642hD.O;
        EnumC4642hD enumC4642hDB = Mg3.b(arrayList8);
        Long lC = enumC4642hDB.a() ? C1390Nj0.c(c1390Nj3, str7, arrayList7) : null;
        if (enumC4642hDB == EnumC4642hD.P) {
            return new C7636sP0(new RN1((Long) null, true, 4), "gemini: every model is out of today's quota", null, enumC4642hDB, lC, 4);
        }
        if (enumC4642hDB.b() || c7636sP2 != null) {
            Long l6 = (Long) AbstractC6552oM.Y(AbstractC0450Ei.A(new Long[]{(c7636sP2 == null || (rn1 = c7636sP2.a) == null) ? null : rn1.a, l5}));
            if (c7636sP2 != null || l6 != null) {
                RN1 rn3 = new RN1(l6, false, 6);
                if (c7636sP2 == null || (strE = c7636sP2.b) == null) {
                    strE = AbstractC6079mb1.e("gemini: every model is pacing (", AbstractC5868ln2.p0(120, AbstractC6552oM.Q(arrayList6, ",", null, null, null, 62)), ")");
                }
                return new C7636sP0(rn3, strE, c7636sP2 != null ? c7636sP2.c : null, enumC4642hDB, lC);
            }
        }
        if (!(abstractC7904tP1 instanceof C7368rP0)) {
            if (!(abstractC7904tP1 instanceof C7636sP0)) {
                return abstractC7904tP1;
            }
            C7636sP0 c7636sP3 = (C7636sP0) abstractC7904tP1;
            return new C7636sP0(c7636sP3.a, c7636sP3.b, c7636sP3.c, enumC4642hDB, lC);
        }
        C7368rP0 c7368rP4 = (C7368rP0) abstractC7904tP1;
        boolean z7 = enumC4642hDB == EnumC4642hD.X;
        if (!c7368rP4.b && enumC4642hDB != EnumC4642hD.T && enumC4642hDB != EnumC4642hD.U && enumC4642hDB != EnumC4642hD.Z) {
            z6 = false;
        }
        return new C7368rP0(c7368rP4.a, z6, z7, c7368rP4.d, c7368rP4.e, enumC4642hDB);
    }

    public final boolean l() {
        return !i().isEmpty();
    }

    public final boolean m() {
        return !i().isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        C1304Mn2 c1304Mn2;
        if (interfaceC4174fU instanceof C1304Mn2) {
            c1304Mn2 = (C1304Mn2) interfaceC4174fU;
            int i = c1304Mn2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1304Mn2.T = i - Integer.MIN_VALUE;
            } else {
                c1304Mn2 = new C1304Mn2(this, interfaceC4174fU);
            }
        } else {
            c1304Mn2 = new C1304Mn2(this, interfaceC4174fU);
        }
        Object objH = c1304Mn2.R;
        XU xu = XU.O;
        int i2 = c1304Mn2.T;
        if (i2 == 0) {
            Gg3.i(objH);
            C1408Nn2 c1408Nn2 = new C1408Nn2(this, str, str2, null);
            c1304Mn2.T = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C1616Pn2(this, 0, c1408Nn2, "text", 5000L, null), c1304Mn2);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        return ((C0785Hn2) objH).a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(String str, int i, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        C1512On2 c1512On2;
        if (interfaceC4174fU instanceof C1512On2) {
            c1512On2 = (C1512On2) interfaceC4174fU;
            int i2 = c1512On2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1512On2.T = i2 - Integer.MIN_VALUE;
            } else {
                c1512On2 = new C1512On2(this, interfaceC4174fU);
            }
        } else {
            c1512On2 = new C1512On2(this, interfaceC4174fU);
        }
        Object objH = c1512On2.R;
        XU xu = XU.O;
        int i3 = c1512On2.T;
        if (i3 == 0) {
            Gg3.i(objH);
            c1512On2.T = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C1616Pn2(this, i, interfaceC0555Fi0, str, 60000L, null), c1512On2);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        return ((C0785Hn2) objH).a;
    }

    public final Object s(String str, String str2, List list, InterfaceC4174fU interfaceC4174fU) {
        return p("vision", 0, new C2136Un2(this, str, str2, list, null), interfaceC4174fU);
    }

    public C2240Vn2(String str, List list) {
        this(new C1518Op0(1, list), new C4956iO1(str, 20), K52.t0);
    }
}
