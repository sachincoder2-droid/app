package defpackage;

import androidx.security.crypto.MasterKey;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class XV {
    public static final InterfaceC4174fU[] a = new InterfaceC4174fU[0];

    public static final void a(C2836aU c2836aU, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(645832757);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(c2836aU) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= c7639sQ.i(interfaceC0139Bi0) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            ZT zt = (ZT) c2836aU.a.getValue();
            if (!(zt instanceof YT)) {
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new OT(c2836aU, interfaceC0035Ai0, c2527Yh1, interfaceC0139Bi0, i, 0);
                    return;
                }
                return;
            }
            boolean zG = c7639sQ.g(zt);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new TT(Kf3.j(((YT) zt).a));
                c7639sQ.l0(objQ);
            }
            AbstractC3104bU.d((TT) objQ, interfaceC0035Ai0, c2527Yh1, interfaceC0139Bi0, c7639sQ, i3 & 8176);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new OT(c2836aU, interfaceC0035Ai0, interfaceC3170bi2, interfaceC0139Bi0, i, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:70:0x011b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0130  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void b(C2836aU c2836aU, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, JN jn, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        boolean z2;
        C2527Yh1 c2527Yh1;
        boolean z3;
        InterfaceC3170bi1 interfaceC3170bi1A;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i4;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        MP mp;
        InterfaceC3170bi1 interfaceC3170bi2;
        boolean z4;
        BO1 bo1V;
        int i5;
        c7639sQ.d0(-84584070);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.g(c2836aU) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= c7639sQ.i(interfaceC0139Bi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i6 = i3 | 3072;
        int i7 = i2 & 16;
        if (i7 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i6 |= c7639sQ.h(z2) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                if (c7639sQ.i(jn)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i6 |= i5;
            }
            if ((74899 & i6) == 74898 || !c7639sQ.F()) {
                c2527Yh1 = C2527Yh1.b;
                if (i7 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    interfaceC3170bi1A = AbstractC2456Xp2.a(c2527Yh1, Rg3.S, new RT(c2836aU, null));
                } else {
                    interfaceC3170bi1A = c2527Yh1;
                }
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, true);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                jn.j(c7639sQ, Integer.valueOf((i6 >> 15) & 14));
                a(c2836aU, interfaceC0035Ai0, null, interfaceC0139Bi0, c7639sQ, (i6 & 126) | ((i6 << 3) & 7168));
                c7639sQ.r(true);
                interfaceC3170bi2 = c2527Yh1;
                z4 = z3;
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
                z4 = z2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7159qd(c2836aU, interfaceC0035Ai0, interfaceC0139Bi0, interfaceC3170bi2, z4, jn, i, i2);
            }
        }
        i6 = i3 | 27648;
        z2 = z;
        if ((196608 & i) == 0) {
            if (c7639sQ.i(jn)) {
                i5 = 131072;
            } else {
                i5 = 65536;
            }
            i6 |= i5;
        }
        if ((74899 & i6) == 74898) {
            c2527Yh1 = C2527Yh1.b;
            if (i7 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (z3) {
                interfaceC3170bi1A = AbstractC2456Xp2.a(c2527Yh1, Rg3.S, new RT(c2836aU, null));
            } else {
                interfaceC3170bi1A = c2527Yh1;
            }
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, true);
            i4 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            } else {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            jn.j(c7639sQ, Integer.valueOf((i6 >> 15) & 14));
            a(c2836aU, interfaceC0035Ai0, null, interfaceC0139Bi0, c7639sQ, (i6 & 126) | ((i6 << 3) & 7168));
            c7639sQ.r(true);
            interfaceC3170bi2 = c2527Yh1;
            z4 = z3;
        } else {
            c2527Yh1 = C2527Yh1.b;
            if (i7 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (z3) {
                interfaceC3170bi1A = AbstractC2456Xp2.a(c2527Yh1, Rg3.S, new RT(c2836aU, null));
            } else {
                interfaceC3170bi1A = c2527Yh1;
            }
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, true);
            i4 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            } else {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            jn.j(c7639sQ, Integer.valueOf((i6 >> 15) & 14));
            a(c2836aU, interfaceC0035Ai0, null, interfaceC0139Bi0, c7639sQ, (i6 & 126) | ((i6 << 3) & 7168));
            c7639sQ.r(true);
            interfaceC3170bi2 = c2527Yh1;
            z4 = z3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7159qd(c2836aU, interfaceC0035Ai0, interfaceC0139Bi0, interfaceC3170bi2, z4, jn, i, i2);
        }
    }

    public static Integer c(String str, JSONObject jSONObject) {
        if (!jSONObject.has(str)) {
            return null;
        }
        Object objOpt = jSONObject.opt(str);
        if (objOpt instanceof Integer) {
            return (Integer) objOpt;
        }
        if (objOpt instanceof Long) {
            Number number = (Number) objOpt;
            int iLongValue = (int) number.longValue();
            Integer numValueOf = Integer.valueOf(iLongValue);
            long j = iLongValue;
            if ((objOpt instanceof Long) && j == number.longValue()) {
                return numValueOf;
            }
            return null;
        }
        if (!(objOpt instanceof Double)) {
            return null;
        }
        int iDoubleValue = (int) ((Number) objOpt).doubleValue();
        Integer numValueOf2 = Integer.valueOf(iDoubleValue);
        double d = iDoubleValue;
        Double d2 = (Double) objOpt;
        if (d2 == null || d != d2.doubleValue()) {
            return null;
        }
        return numValueOf2;
    }

    public static C8184uS0 d(String str) {
        Object nu1;
        Integer numC;
        int iIntValue;
        int iIntValue2;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || (numC = c("roll", jSONObject)) == null || 1 > (iIntValue = numC.intValue()) || iIntValue >= 7) {
            return null;
        }
        if (jSONObject.has("pass") && jSONObject.optBoolean("pass", false)) {
            if (jSONObject.has("token")) {
                return null;
            }
            return new C8184uS0(iIntValue, -1, true);
        }
        Integer numC2 = c("token", jSONObject);
        if (numC2 == null || (iIntValue2 = numC2.intValue()) < 0 || iIntValue2 >= 4) {
            return null;
        }
        return new C8184uS0(iIntValue, iIntValue2, false);
    }

    public static C1668Qa2 e(String str) {
        Object nu1;
        if (str != null && !AbstractC8011tn2.o(str)) {
            try {
                nu1 = new URI(AbstractC5868ln2.s0(str).toString());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            URI uri = (URI) nu1;
            if (uri != null && AbstractC8011tn2.n(uri.getScheme(), "https") && AbstractC8011tn2.n(uri.getHost(), "sites.maya.invalid")) {
                String path = uri.getPath();
                if (path == null) {
                    path = "";
                }
                List listD0 = AbstractC5868ln2.d0(path, new char[]{'/'}, 0, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listD0) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                String str2 = (String) AbstractC6552oM.K(arrayList);
                if (str2 == null || AbstractC5868ln2.f0(str2, '.')) {
                    return null;
                }
                List<String> listD = AbstractC6552oM.D(arrayList, 1);
                if (!listD.isEmpty()) {
                    for (String str3 : listD) {
                        if (AbstractC5868ln2.f0(str3, '.') || AbstractC5868ln2.y(str3, '\\')) {
                            return null;
                        }
                    }
                }
                return new C1668Qa2(str2, AbstractC6552oM.Q(listD, "/", null, null, null, 62));
            }
        }
        return null;
    }

    public static Integer f(String str) {
        int iIntValue;
        Integer numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.s0(str).toString());
        if (numJ == null || (iIntValue = numJ.intValue()) < 0 || iIntValue >= 4) {
            return null;
        }
        return numJ;
    }
}
