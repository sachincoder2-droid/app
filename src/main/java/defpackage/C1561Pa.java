package defpackage;

import androidx.compose.foundation.layout.d;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: renamed from: Pa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1561Pa extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1561Pa(long j, Object obj, int i) {
        super(2);
        this.P = i;
        this.Q = j;
        this.R = obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x012e  */
    /* JADX WARN: Code duplicated, block: B:28:0x013e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0141  */
    /* JADX WARN: Code duplicated, block: B:31:0x0145 A[Catch: all -> 0x0161, TryCatch #0 {, blocks: (B:26:0x0138, B:31:0x0145, B:35:0x0159, B:34:0x0153), top: B:84:0x0138 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0151  */
    /* JADX WARN: Code duplicated, block: B:34:0x0153 A[Catch: all -> 0x0161, TryCatch #0 {, blocks: (B:26:0x0138, B:31:0x0145, B:35:0x0159, B:34:0x0153), top: B:84:0x0138 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0166  */
    /* JADX WARN: Code duplicated, block: B:43:0x0180  */
    /* JADX WARN: Code duplicated, block: B:44:0x0183  */
    /* JADX WARN: Code duplicated, block: B:84:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        double d;
        double dC;
        long j;
        HF2 hf2;
        long jMin;
        C7326rE2 c7326rE2;
        Object obj3;
        long j2;
        boolean z;
        String str;
        long jMax;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    long j3 = this.Q;
                    if (j3 != 9205357640488583168L) {
                        c7639sQ.b0(1828881000);
                        InterfaceC3170bi1 interfaceC3170bi1K = d.k((InterfaceC3170bi1) this.R, N10.b(j3), N10.a(j3), 0.0f, 0.0f, 12);
                        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.P, false);
                        int i = c7639sQ.P;
                        AB1 ab1N = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K);
                        InterfaceC5228jQ.g.getClass();
                        C4643hD0 c4643hD0 = C4962iQ.b;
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
                        MP mp = C4962iQ.g;
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                            AbstractC6494o8.n(i, c7639sQ, i, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        AbstractC1977Ta.b(null, c7639sQ, 0, 1);
                        c7639sQ.r(true);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1829217412);
                        AbstractC1977Ta.b((InterfaceC3170bi1) this.R, c7639sQ, 0, 0);
                        c7639sQ.r(false);
                    }
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    DA2.a(ZA2.b(C8289uq0.G(15.0f, C1794Rg0.X, 0.0f), this.Q, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), ZF2.m(-348911399, c7639sQ2, new S8((InterfaceC0659Gi0) this.R)), c7639sQ2, 48);
                }
                return UG2.a;
            case 2:
                float fFloatValue = ((Number) obj).floatValue();
                long jLongValue = ((Number) obj2).longValue();
                long jLongValue2 = ((Number) ((C7326rE2) this.R).l.a()).longValue();
                KF2 kf2C = ((C7326rE2) this.R).u.c();
                long jLongValue3 = ((Number) ((C7326rE2) this.R).m.a()).longValue();
                long jLongValue4 = ((Number) ((C7326rE2) this.R).o.a()).longValue();
                long jMax2 = Math.max(jLongValue3, kf2C.d);
                long jC = AbstractC9316yf3.c(jLongValue2, 1L);
                double d2 = jC / 700;
                float f = kf2C.e;
                float f2 = kf2C.a;
                float fH = AbstractC9316yf3.h(f, 1.0E-6f, f2);
                if (fFloatValue < f2) {
                    if (fFloatValue >= fH) {
                        dC = AbstractC9316yf3.c(jLongValue4, jC);
                    } else {
                        double dB = 1.0d - ((double) (AbstractC9316yf3.b(fFloatValue, 0.0f) / fH));
                        long j4 = kf2C.c;
                        d = ((jMax2 - j4) * dB) + j4;
                    }
                    j = AbstractC9316yf3.j((long) dC, 250L, jMax2);
                    hf2 = (HF2) ((C7326rE2) this.R).v.a();
                    float f3 = ((C7326rE2) this.R).u.c().a;
                    if (hf2.a || fFloatValue < Math.max(hf2.b, f3)) {
                        jMin = j;
                    } else {
                        jMin = Math.min(j, AbstractC9316yf3.j(hf2.c, 250L, 800L));
                    }
                    c7326rE2 = (C7326rE2) this.R;
                    obj3 = c7326rE2.k0;
                    j2 = this.Q;
                    synchronized (obj3) {
                        if (j2 == c7326rE2.l0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (fFloatValue >= c7326rE2.u.c().a) {
                                jMax = jMin;
                            } else {
                                jMax = Math.max(jMin, c7326rE2.q0);
                            }
                            c7326rE2.P.c(jMax);
                            c7326rE2.n0 = jMax;
                        }
                        break;
                    }
                    if (z) {
                        C7326rE2 c7326rE3 = (C7326rE2) this.R;
                        String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
                        if (jMin < j) {
                            str = " early=true";
                        } else {
                            str = "";
                        }
                        StringBuilder sbM = AbstractC0094Ax.m("p=", str2, " took_ms=", jLongValue);
                        sbM.append(str);
                        c7326rE3.m0 = sbM.toString();
                    }
                    return UG2.a;
                }
                d = kf2C.b;
                dC = d * d2;
                j = AbstractC9316yf3.j((long) dC, 250L, jMax2);
                hf2 = (HF2) ((C7326rE2) this.R).v.a();
                float f4 = ((C7326rE2) this.R).u.c().a;
                if (hf2.a) {
                    jMin = j;
                } else {
                    jMin = j;
                }
                c7326rE2 = (C7326rE2) this.R;
                obj3 = c7326rE2.k0;
                j2 = this.Q;
                synchronized (obj3) {
                    if (j2 == c7326rE2.l0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (fFloatValue >= c7326rE2.u.c().a) {
                            jMax = jMin;
                        } else {
                            jMax = Math.max(jMin, c7326rE2.q0);
                        }
                        c7326rE2.P.c(jMax);
                        c7326rE2.n0 = jMax;
                        break;
                    }
                    if (z) {
                        C7326rE2 c7326rE4 = (C7326rE2) this.R;
                        String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
                        if (jMin < j) {
                            str = " early=true";
                        } else {
                            str = "";
                        }
                        StringBuilder sbM2 = AbstractC0094Ax.m("p=", str3, " took_ms=", jLongValue);
                        sbM2.append(str);
                        c7326rE4.m0 = sbM2.toString();
                    }
                    return UG2.a;
                }
            default:
                C5499kQ2 c5499kQ2 = (C5499kQ2) obj;
                ((Number) obj2).longValue();
                Set set = C5767lQ2.a;
                long j5 = c5499kQ2.u;
                long j6 = this.Q;
                ((C4696hQ1) this.R).O = j5 != j6;
                return C5499kQ2.a(c5499kQ2, 0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0L, j6, 0, 0L, 0L, 0L, null, 0L, 0L, 267386879);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1561Pa(Object obj, long j, int i) {
        super(2);
        this.P = i;
        this.R = obj;
        this.Q = j;
    }
}
