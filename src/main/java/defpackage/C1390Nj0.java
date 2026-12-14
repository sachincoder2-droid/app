package defpackage;

import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: Nj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1390Nj0 {
    public static final C1390Nj0 d = new C1390Nj0();
    public static final ZoneId e = ZoneId.of("America/Los_Angeles");
    public static final char[] f = "0123456789abcdef".toCharArray();
    public final InterfaceC0035Ai0 a = C2618Ze0.V;
    public final HashMap b = new HashMap();
    public volatile InterfaceC0035Ai0 c;

    public static void b(C0975Jj0 c0975Jj0, long j, EnumC4642hD enumC4642hD, long j2) {
        long j3 = c0975Jj0.m;
        if (j > j3 || j3 <= j2) {
            c0975Jj0.m = j;
            c0975Jj0.n = enumC4642hD;
            c0975Jj0.o = j2;
        }
    }

    public static Long c(C1390Nj0 c1390Nj0, String str, ArrayList arrayList) {
        Long lValueOf;
        long j;
        long jLongValue = ((Number) c1390Nj0.a.a()).longValue();
        synchronized (c1390Nj0.b) {
            try {
                Iterator it = arrayList.iterator();
                lValueOf = null;
                while (it.hasNext()) {
                    AbstractC6612oa3 abstractC6612oa3E = e(c1390Nj0.i(jLongValue, str, (String) it.next()), jLongValue, 0);
                    if (abstractC6612oa3E instanceof C1079Kj0) {
                        j = jLongValue;
                    } else if (abstractC6612oa3E instanceof C1183Lj0) {
                        j = ((C1183Lj0) abstractC6612oa3E).a + jLongValue;
                    } else {
                        if (!(abstractC6612oa3E instanceof C1286Mj0)) {
                            throw new C6288nN();
                        }
                        if (((C1286Mj0) abstractC6612oa3E).a != EnumC4642hD.X) {
                            j = ((C1286Mj0) abstractC6612oa3E).b;
                        }
                    }
                    if (lValueOf == null || j < lValueOf.longValue()) {
                        lValueOf = Long.valueOf(j);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return lValueOf;
    }

    public static AbstractC6612oa3 e(C0975Jj0 c0975Jj0, long j, int i) {
        long j2 = c0975Jj0.q;
        if (j2 > j) {
            return new C1286Mj0(j2, EnumC4642hD.X);
        }
        long j3 = c0975Jj0.m;
        if (j3 > j) {
            EnumC4642hD enumC4642hD = c0975Jj0.n;
            if (enumC4642hD == null) {
                enumC4642hD = EnumC4642hD.S;
            }
            if (enumC4642hD == EnumC4642hD.P) {
                return new C1286Mj0(j3, enumC4642hD);
            }
            long j4 = j3 - j;
            return j4 <= 3000 ? new C1183Lj0(j4, enumC4642hD) : new C1286Mj0(j3, enumC4642hD);
        }
        int i2 = c0975Jj0.k;
        if (i2 <= 0 || j - c0975Jj0.l >= 259200000) {
            i2 = 0;
        }
        if (i2 > 0 && c0975Jj0.f >= i2) {
            EnumC4642hD enumC4642hD2 = EnumC4642hD.P;
            Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
            ZoneId zoneId = e;
            return new C1286Mj0(instantOfEpochMilli.atZone(zoneId).toLocalDate().plusDays(1L).atStartOfDay(zoneId).toInstant().toEpochMilli(), enumC4642hD2);
        }
        f(c0975Jj0, j);
        int i3 = c0975Jj0.g;
        if (i3 <= 0 || j - c0975Jj0.h >= 259200000) {
            i3 = 0;
        }
        Integer numValueOf = Integer.valueOf(i3);
        if (i3 <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 10;
        C8791wi c8791wi = c0975Jj0.a;
        if (c8791wi.Q >= iIntValue) {
            return new C1183Lj0(AbstractC9316yf3.c(((((Number) c8791wi.first()).longValue() + 60000) - j) + 250, 250L), EnumC4642hD.Q);
        }
        long j5 = c0975Jj0.i;
        if (j5 <= 0 || j - c0975Jj0.j >= 259200000) {
            j5 = 0;
        }
        if (j5 > 0) {
            long jLongValue = c0975Jj0.d;
            if (jLongValue > 0) {
                long j6 = i;
                if (jLongValue + j6 > j5) {
                    C8791wi c8791wi2 = c0975Jj0.b;
                    int i4 = c8791wi2.Q;
                    long jLongValue2 = j;
                    for (int i5 = 0; i5 < i4; i5++) {
                        jLongValue -= ((Number) c0975Jj0.c.get(i5)).longValue();
                        jLongValue2 = ((Number) c8791wi2.get(i5)).longValue();
                        if (jLongValue + j6 <= j5) {
                            break;
                        }
                    }
                    return new C1183Lj0(AbstractC9316yf3.c(((jLongValue2 + 60000) - j) + 250, 250L), EnumC4642hD.R);
                }
            }
        }
        return C1079Kj0.a;
    }

    public static void f(C0975Jj0 c0975Jj0, long j) {
        C8791wi c8791wi;
        long j2 = j - 60000;
        while (true) {
            C8791wi c8791wi2 = c0975Jj0.a;
            if (!(!c8791wi2.isEmpty()) || ((Number) c8791wi2.first()).longValue() > j2) {
                break;
            } else {
                c8791wi2.o();
            }
        }
        while (true) {
            c8791wi = c0975Jj0.b;
            if (!(!c8791wi.isEmpty()) || ((Number) c8791wi.first()).longValue() > j2) {
                break;
            }
            c8791wi.o();
            c0975Jj0.d -= ((Number) c0975Jj0.c.o()).longValue();
        }
        if (c8791wi.isEmpty()) {
            c0975Jj0.d = 0L;
        }
    }

    public final AbstractC6612oa3 a(int i, long j, String str, String str2) {
        AbstractC6612oa3 abstractC6612oa3E;
        boolean z;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        synchronized (this.b) {
            try {
                C0975Jj0 c0975Jj0I = i(j, str, str2);
                abstractC6612oa3E = e(c0975Jj0I, j, i);
                if (abstractC6612oa3E instanceof C1079Kj0) {
                    f(c0975Jj0I, j);
                    c0975Jj0I.a.h(Long.valueOf(j));
                } else if (abstractC6612oa3E instanceof C1286Mj0) {
                    if (((C1286Mj0) abstractC6612oa3E).a == EnumC4642hD.P && j - c0975Jj0I.p >= 3600000) {
                        c0975Jj0I.p = j;
                        f(c0975Jj0I, j);
                        c0975Jj0I.a.h(Long.valueOf(j));
                        abstractC6612oa3E = C1079Kj0.a;
                        z = true;
                    }
                } else if (!(abstractC6612oa3E instanceof C1183Lj0)) {
                    throw new C6288nN();
                }
                z = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z && (interfaceC0035Ai0 = this.c) != null) {
            interfaceC0035Ai0.a();
        }
        return abstractC6612oa3E;
    }

    public final void d(JSONObject jSONObject, long j) {
        Object nu1;
        C1390Nj0 c1390Nj0 = this;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rows");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        synchronized (c1390Nj0.b) {
            long epochDay = Instant.ofEpochMilli(j).atZone(e).toLocalDate().toEpochDay();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject2 != null) {
                    if (AbstractC5868ln2.y(next, '|')) {
                        try {
                            int iK = AbstractC5868ln2.K(next, '|', 0, false, 6);
                            C0975Jj0 c0975Jj0I = c1390Nj0.i(j, next.substring(0, iK), next.substring(iK + 1));
                            if (jSONObjectOptJSONObject2.optLong("day", Long.MIN_VALUE) == epochDay) {
                                c0975Jj0I.f = Math.max(c0975Jj0I.f, jSONObjectOptJSONObject2.optInt("dc", 0));
                            }
                            long jOptLong = jSONObjectOptJSONObject2.optLong("rpmAt", 0L);
                            if (jOptLong > c0975Jj0I.h && jSONObjectOptJSONObject2.optInt("rpm", 0) > 0) {
                                c0975Jj0I.g = jSONObjectOptJSONObject2.optInt("rpm");
                                c0975Jj0I.h = jOptLong;
                            }
                            long jOptLong2 = jSONObjectOptJSONObject2.optLong("tpmAt", 0L);
                            if (jOptLong2 > c0975Jj0I.j && jSONObjectOptJSONObject2.optLong("tpm", 0L) > 0) {
                                c0975Jj0I.i = jSONObjectOptJSONObject2.optLong("tpm");
                                c0975Jj0I.j = jOptLong2;
                            }
                            long jOptLong3 = jSONObjectOptJSONObject2.optLong("rpdAt", 0L);
                            if (jOptLong3 > c0975Jj0I.l && jSONObjectOptJSONObject2.optInt("rpd", 0) > 0) {
                                c0975Jj0I.k = jSONObjectOptJSONObject2.optInt("rpd");
                                c0975Jj0I.l = jOptLong3;
                            }
                            long jOptLong4 = jSONObjectOptJSONObject2.optLong("bu", 0L);
                            if (jOptLong4 > j && jOptLong4 > c0975Jj0I.m) {
                                c0975Jj0I.m = jOptLong4;
                                try {
                                    nu1 = EnumC4642hD.valueOf(jSONObjectOptJSONObject2.optString("bk"));
                                } catch (Throwable th) {
                                    nu1 = new NU1(th);
                                }
                                Object obj = EnumC4642hD.S;
                                if (nu1 instanceof NU1) {
                                    nu1 = obj;
                                }
                                c0975Jj0I.n = (EnumC4642hD) nu1;
                                c0975Jj0I.o = jSONObjectOptJSONObject2.optLong("bs", 0L);
                            }
                            c0975Jj0I.p = Math.max(c0975Jj0I.p, jSONObjectOptJSONObject2.optLong("probe", 0L));
                            long jOptLong5 = jSONObjectOptJSONObject2.optLong("gone", 0L);
                            if (jOptLong5 > j && jOptLong5 > c0975Jj0I.q) {
                                c0975Jj0I.q = jOptLong5;
                                c0975Jj0I.r = jSONObjectOptJSONObject2.optLong("gs", 0L);
                                c0975Jj0I.s = jSONObjectOptJSONObject2.optBoolean("tier0", false);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    c1390Nj0 = this;
                }
            }
        }
    }

    public final void g(String str, String str2, AbstractC4248fk0 abstractC4248fk0, long j) {
        Long l;
        synchronized (this.b) {
            try {
                C0975Jj0 c0975Jj0I = i(j, str, str2);
                if (abstractC4248fk0 instanceof C2326Wj0) {
                    Long l2 = ((C2326Wj0) abstractC4248fk0).g;
                    if (l2 != null) {
                        l = l2.longValue() > 0 ? l2 : null;
                        if (l != null) {
                            c0975Jj0I.g = (int) AbstractC9316yf3.f(l.longValue(), 100000L);
                            c0975Jj0I.h = j;
                        }
                    }
                    Long l3 = ((C2326Wj0) abstractC4248fk0).f;
                    b(c0975Jj0I, j + (l3 != null ? l3.longValue() : 30000L), EnumC4642hD.Q, j);
                } else if (abstractC4248fk0 instanceof C3713dk0) {
                    Long l4 = ((C3713dk0) abstractC4248fk0).g;
                    if (l4 != null) {
                        l = l4.longValue() > 0 ? l4 : null;
                        if (l != null) {
                            c0975Jj0I.i = l.longValue();
                            c0975Jj0I.j = j;
                        }
                    }
                    Long l5 = ((C3713dk0) abstractC4248fk0).f;
                    b(c0975Jj0I, j + (l5 != null ? l5.longValue() : 30000L), EnumC4642hD.R, j);
                } else if (abstractC4248fk0 instanceof C3980ek0) {
                    Long l6 = ((C3980ek0) abstractC4248fk0).f;
                    b(c0975Jj0I, j + (l6 != null ? l6.longValue() : 30000L), EnumC4642hD.S, j);
                } else if (abstractC4248fk0 instanceof C2118Uj0) {
                    Long l7 = ((C2118Uj0) abstractC4248fk0).f;
                    if (l7 != null) {
                        l = l7.longValue() > 0 ? l7 : null;
                        if (l != null) {
                            c0975Jj0I.k = (int) AbstractC9316yf3.f(l.longValue(), 10000000L);
                            c0975Jj0I.l = j;
                        }
                    }
                    Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
                    ZoneId zoneId = e;
                    b(c0975Jj0I, instantOfEpochMilli.atZone(zoneId).toLocalDate().plusDays(1L).atStartOfDay(zoneId).toInstant().toEpochMilli(), EnumC4642hD.P, j);
                    c0975Jj0I.p = j;
                } else {
                    boolean z = true;
                    if (abstractC4248fk0 instanceof C2910ak0) {
                        int i = c0975Jj0I.t + 1;
                        c0975Jj0I.t = i;
                        b(c0975Jj0I, j + Math.min(60000L, 10000 << (AbstractC9316yf3.i(i, 1, 4) - 1)), EnumC4642hD.T, j);
                    } else if (abstractC4248fk0 instanceof C3445ck0) {
                        b(c0975Jj0I, j + 20000, EnumC4642hD.U, j);
                    } else if (abstractC4248fk0 instanceof C2430Xj0) {
                        c0975Jj0I.q = 86400000 + j;
                        c0975Jj0I.r = j;
                        c0975Jj0I.s = ((C2430Xj0) abstractC4248fk0).g;
                    } else {
                        if (!(abstractC4248fk0 instanceof C2222Vj0 ? true : abstractC4248fk0 instanceof C3178bk0 ? true : abstractC4248fk0 instanceof C2534Yj0)) {
                            z = abstractC4248fk0 instanceof C2638Zj0;
                        }
                        if (z) {
                            return;
                        }
                    }
                }
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.c;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(String str, String str2, Integer num, long j, long j2) {
        synchronized (this.b) {
            try {
                C0975Jj0 c0975Jj0I = i(j2, str, str2);
                int i = c0975Jj0I.f + 1;
                c0975Jj0I.f = i;
                int i2 = c0975Jj0I.k;
                if (i2 > 0 && i > i2) {
                    c0975Jj0I.k = 0;
                    c0975Jj0I.l = 0L;
                }
                if (num != null && num.intValue() > 0) {
                    f(c0975Jj0I, j2);
                    c0975Jj0I.b.h(Long.valueOf(j2));
                    c0975Jj0I.c.h(num);
                    c0975Jj0I.d += (long) num.intValue();
                }
                c0975Jj0I.t = 0;
                if (c0975Jj0I.m > 0 && c0975Jj0I.o <= j) {
                    c0975Jj0I.m = 0L;
                    c0975Jj0I.n = null;
                }
                if (c0975Jj0I.q > 0 && c0975Jj0I.r <= j) {
                    c0975Jj0I.q = 0L;
                    c0975Jj0I.s = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.c;
        if (interfaceC0035Ai0 != null) {
            interfaceC0035Ai0.a();
        }
    }

    public final C0975Jj0 i(long j, String str, String str2) {
        HashMap map = this.b;
        String strG = NK.g(str, "|", str2);
        Object c0975Jj0 = map.get(strG);
        if (c0975Jj0 == null) {
            c0975Jj0 = new C0975Jj0();
            map.put(strG, c0975Jj0);
        }
        C0975Jj0 c0975Jj1 = (C0975Jj0) c0975Jj0;
        long epochDay = Instant.ofEpochMilli(j).atZone(e).toLocalDate().toEpochDay();
        if (c0975Jj1.e != epochDay) {
            c0975Jj1.e = epochDay;
            c0975Jj1.f = 0;
        }
        return c0975Jj1;
    }

    public final JSONObject j(long j) {
        JSONObject jSONObject = new JSONObject();
        synchronized (this.b) {
            try {
                long epochDay = Instant.ofEpochMilli(j).atZone(e).toLocalDate().toEpochDay();
                for (Map.Entry entry : this.b.entrySet()) {
                    String str = (String) entry.getKey();
                    C0975Jj0 c0975Jj0 = (C0975Jj0) entry.getValue();
                    JSONObject jSONObject2 = new JSONObject();
                    long j2 = c0975Jj0.e;
                    if (j2 == epochDay && c0975Jj0.f > 0) {
                        jSONObject2.put("day", j2);
                        jSONObject2.put("dc", c0975Jj0.f);
                    }
                    int i = c0975Jj0.g;
                    if (((i <= 0 || j - c0975Jj0.h >= 259200000) ? 0 : i) > 0) {
                        jSONObject2.put("rpm", i);
                        jSONObject2.put("rpmAt", c0975Jj0.h);
                    }
                    long j3 = c0975Jj0.i;
                    if (((j3 <= 0 || j - c0975Jj0.j >= 259200000) ? 0L : j3) > 0) {
                        jSONObject2.put("tpm", j3);
                        jSONObject2.put("tpmAt", c0975Jj0.j);
                    }
                    int i2 = c0975Jj0.k;
                    if (((i2 <= 0 || j - c0975Jj0.l >= 259200000) ? 0 : i2) > 0) {
                        jSONObject2.put("rpd", i2);
                        jSONObject2.put("rpdAt", c0975Jj0.l);
                    }
                    long j4 = c0975Jj0.m;
                    if (j4 > j) {
                        jSONObject2.put("bu", j4);
                        EnumC4642hD enumC4642hD = c0975Jj0.n;
                        if (enumC4642hD == null) {
                            enumC4642hD = EnumC4642hD.S;
                        }
                        jSONObject2.put("bk", enumC4642hD.name());
                        jSONObject2.put("bs", c0975Jj0.o);
                        long j5 = c0975Jj0.p;
                        if (j5 > 0) {
                            jSONObject2.put("probe", j5);
                        }
                    }
                    long j6 = c0975Jj0.q;
                    if (j6 > j) {
                        jSONObject2.put("gone", j6);
                        jSONObject2.put("gs", c0975Jj0.r);
                        jSONObject2.put("tier0", c0975Jj0.s);
                    }
                    if (jSONObject2.length() > 0) {
                        jSONObject.put(str, jSONObject2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new JSONObject().put("v", 1).put("rows", jSONObject);
    }
}
