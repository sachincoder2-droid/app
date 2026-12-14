package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: ss1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7762ss1 implements InterfaceC0145Bj2 {
    public final WU O;
    public final N60 P;
    public final InterfaceC0035Ai0 Q;
    public final InterfaceC0139Bi0 R;
    public final InterfaceC0139Bi0 S;
    public final InterfaceC0139Bi0 T;
    public final InterfaceC0035Ai0 U;
    public final long V;
    public final long W;
    public final InterfaceC0035Ai0 X;
    public final InterfaceC0555Fi0 Y;
    public final InterfaceC0139Bi0 Z;
    public final InterfaceC0139Bi0 a0;
    public final InterfaceC0555Fi0 b0;
    public final long c0;
    public final InterfaceC0035Ai0 d0;
    public final C0772Hk1 e0;
    public final AtomicInteger f0;
    public volatile boolean g0;
    public volatile long h0;
    public volatile String i0;
    public String j0;
    public C1032Jx1 k0;
    public final YI1 l0;
    public final V42 m0;
    public int n0;
    public C7103qP2 o0;
    public InterfaceC1551Ox1 p0;
    public String q0;
    public boolean r0;
    public boolean s0;

    public C7762ss1(WU wu, DV0 dv0, InterfaceC0139Bi0 interfaceC0139Bi0, C7949ta1 c7949ta1, C6762p8 c6762p8, C6742p4 c6742p4, C6742p4 c6742p5, C6762p8 c6762p9, DV0 dv1) {
        C7345rJ1 c7345rJ1 = C7345rJ1.a;
        C6724p01 c6724p01 = C6724p01.p0;
        EZ0 ez0 = EZ0.k0;
        C5887ls1 c5887ls1 = C5887ls1.W;
        this.O = wu;
        this.P = c7345rJ1;
        this.Q = dv0;
        this.R = interfaceC0139Bi0;
        this.S = c6724p01;
        this.T = c7949ta1;
        this.U = c5887ls1;
        this.V = 5000L;
        this.W = 180000L;
        this.X = ez0;
        this.Y = c6762p8;
        this.Z = c6742p4;
        this.a0 = c6742p5;
        this.b0 = c6762p9;
        this.c0 = 12000L;
        this.d0 = dv1;
        this.e0 = AbstractC9162y53.a();
        this.f0 = new AtomicInteger();
        this.i0 = "";
        this.j0 = "";
        this.l0 = new YI1();
        this.m0 = new V42();
        this.n0 = -1;
        this.o0 = new C7103qP2(null, 3);
        this.p0 = C1239Lx1.a;
        this.q0 = "";
    }

    public static String e(double d) {
        return String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    @Override // defpackage.InterfaceC0145Bj2
    public final void a() {
        if (this.g0) {
            return;
        }
        AbstractC5030if3.f(this.O, AbstractC5651l00.b, 0, new C7494rs1(this, null), 2);
    }

    @Override // defpackage.InterfaceC0145Bj2
    public final void b() {
        this.f0.incrementAndGet();
        ((C7345rJ1) this.P).a(this);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0092 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002d, B:33:0x0088, B:35:0x0092), top: B:40:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC0145Bj2
    public final Object c(String str, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7227qs1 c7227qs1;
        C0772Hk1 c0772Hk1;
        C7762ss1 c7762ss1;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        C7762ss1 c7762ss2;
        AbstractC0660Gi1 abstractC0660Gi1;
        if (interfaceC4174fU instanceof C7227qs1) {
            c7227qs1 = (C7227qs1) interfaceC4174fU;
            int i = c7227qs1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7227qs1.W = i - Integer.MIN_VALUE;
            } else {
                c7227qs1 = new C7227qs1(this, interfaceC4174fU);
            }
        } else {
            c7227qs1 = new C7227qs1(this, interfaceC4174fU);
        }
        Object obj = c7227qs1.U;
        XU xu = XU.O;
        int i2 = c7227qs1.W;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                c7227qs1.R = this;
                c7227qs1.S = str;
                c0772Hk1 = this.e0;
                c7227qs1.T = c0772Hk1;
                c7227qs1.W = 1;
                if (c0772Hk1.d(c7227qs1, null) == xu) {
                    return xu;
                }
                c7762ss1 = this;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) c7227qs1.S;
                    c7762ss2 = c7227qs1.R;
                    try {
                        Gg3.i(obj);
                        abstractC0660Gi1 = (AbstractC0660Gi1) obj;
                        if (!AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.c)) {
                            c7762ss2.f();
                        }
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        return abstractC0660Gi1;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        throw th;
                    }
                }
                C0772Hk1 c0772Hk2 = c7227qs1.T;
                String str2 = (String) c7227qs1.S;
                c7762ss1 = c7227qs1.R;
                Gg3.i(obj);
                c0772Hk1 = c0772Hk2;
                str = str2;
            }
            int i3 = c7762ss1.f0.get();
            if (c7762ss1.n0 != i3) {
                c7762ss1.f();
                c7762ss1.n0 = i3;
            }
            c7227qs1.R = c7762ss1;
            c7227qs1.S = c0772Hk1;
            c7227qs1.T = null;
            c7227qs1.W = 2;
            Object objG = c7762ss1.g(str, i3, false, c7227qs1);
            if (objG == xu) {
                return xu;
            }
            c7762ss2 = c7762ss1;
            C0772Hk1 c0772Hk3 = c0772Hk1;
            obj = objG;
            interfaceC0460Ek1 = c0772Hk3;
            abstractC0660Gi1 = (AbstractC0660Gi1) obj;
            if (!AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.c)) {
                c7762ss2.f();
            }
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return abstractC0660Gi1;
        } catch (Throwable th3) {
            C0772Hk1 c0772Hk4 = c0772Hk1;
            th = th3;
            interfaceC0460Ek1 = c0772Hk4;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }

    @Override // defpackage.InterfaceC0145Bj2
    public final void close() {
        this.g0 = true;
        ((C7345rJ1) this.P).a(this);
    }

    public final String d() {
        return ((Number) this.U.a()).longValue() < this.h0 ? this.i0 : "";
    }

    public final void f() {
        V42 v42 = this.m0;
        v42.v = 1;
        v42.h.b = 0;
        v42.j = 0;
        v42.l = 0;
        v42.m.b = 0;
        v42.n = false;
        v42.o = 0;
        v42.p = false;
        v42.q = false;
        v42.r = 0L;
        this.o0.d();
        YI1 yi1 = this.l0;
        yi1.b = true;
        yi1.c = -1L;
        yi1.d = 0L;
        yi1.e = 0L;
        yi1.f = false;
        yi1.g = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:230:0x075c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r45v1 */
    /* JADX WARN: Type inference failed for: r45v2 */
    /* JADX WARN: Type inference failed for: r45v4 */
    public final Object g(String str, int i, boolean z, InterfaceC4174fU interfaceC4174fU) {
        C6423ns1 c6423ns1;
        Object nu1;
        Object nu2;
        C1032Jx1 c1032Jx1;
        long jMin;
        Object nu3;
        long jMax;
        boolean z2;
        C6423ns1 c6423ns2;
        S60 s60;
        long j;
        List list;
        XU xu;
        boolean z3;
        C5498kQ1 c5498kQ1;
        Object obj;
        C7762ss1 c7762ss1;
        C5498kQ1 c5498kQ2;
        C5230jQ1 c5230jQ1;
        C5498kQ1 c5498kQ3;
        C5498kQ1 c5498kQ4;
        C5498kQ1 c5498kQ5;
        C5498kQ1 c5498kQ6;
        C4696hQ1 c4696hQ1;
        double d;
        String str2;
        String str3;
        int i2;
        String str4;
        C1032Jx1 c1032Jx2;
        ?? r45;
        C1032Jx1 c1032Jx3;
        Object obj2;
        C7762ss1 c7762ss2;
        S60 s61;
        if (interfaceC4174fU instanceof C6423ns1) {
            c6423ns1 = (C6423ns1) interfaceC4174fU;
            int i3 = c6423ns1.p0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6423ns1.p0 = i3 - Integer.MIN_VALUE;
            } else {
                c6423ns1 = new C6423ns1(this, interfaceC4174fU);
            }
        } else {
            c6423ns1 = new C6423ns1(this, interfaceC4174fU);
        }
        C6423ns1 c6423ns3 = c6423ns1;
        Object objG = c6423ns3.n0;
        XU xu2 = XU.O;
        int i4 = c6423ns3.p0;
        C0452Ei1 c0452Ei1 = C0452Ei1.b;
        String string = "";
        if (i4 != 0) {
            if (i4 == 1) {
                long j2 = c6423ns3.l0;
                double d2 = c6423ns3.m0;
                long j3 = c6423ns3.k0;
                boolean z4 = c6423ns3.j0;
                int i5 = c6423ns3.h0;
                boolean z5 = c6423ns3.i0;
                int i6 = c6423ns3.g0;
                C5498kQ1 c5498kQ7 = c6423ns3.f0;
                C5230jQ1 c5230jQ2 = c6423ns3.e0;
                C5498kQ1 c5498kQ8 = c6423ns3.d0;
                C5498kQ1 c5498kQ9 = c6423ns3.c0;
                String str5 = c6423ns3.b0;
                C5498kQ1 c5498kQ10 = c6423ns3.a0;
                C5498kQ1 c5498kQ11 = c6423ns3.Z;
                C5498kQ1 c5498kQ12 = c6423ns3.Y;
                C4696hQ1 c4696hQ2 = c6423ns3.X;
                List list2 = c6423ns3.W;
                String str6 = c6423ns3.V;
                C1032Jx1 c1032Jx4 = c6423ns3.U;
                S60 s62 = c6423ns3.T;
                String str7 = c6423ns3.S;
                C7762ss1 c7762ss3 = c6423ns3.R;
                Gg3.i(objG);
                c5498kQ2 = c5498kQ8;
                c5498kQ1 = c5498kQ7;
                r45 = i5;
                jMax = j3;
                xu = xu2;
                z2 = z4;
                c5230jQ1 = c5230jQ2;
                c5498kQ3 = c5498kQ9;
                c5498kQ4 = c5498kQ10;
                c5498kQ6 = c5498kQ11;
                str2 = str6;
                s60 = s62;
                c5498kQ5 = c5498kQ12;
                c4696hQ1 = c4696hQ2;
                list = list2;
                d = d2;
                z3 = z5;
                j = j2;
                str4 = str5;
                c1032Jx2 = c1032Jx4;
                obj = objG;
                str3 = str7;
                c7762ss1 = c7762ss3;
                i2 = i6;
                c6423ns2 = c6423ns3;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objG);
            }
        }
        Gg3.i(objG);
        if (this.g0) {
            return new C0556Fi1("closed");
        }
        String strD = d();
        if (strD.length() <= 0) {
            strD = null;
        }
        if (strD != null) {
            return new C0556Fi1(strD);
        }
        InterfaceC0096Ax1 interfaceC0096Ax1 = (InterfaceC0096Ax1) this.Q.a();
        if (!(interfaceC0096Ax1 instanceof C9658zx1)) {
            if (interfaceC0096Ax1 instanceof C9390yx1) {
                return h(((C9390yx1) interfaceC0096Ax1).a);
            }
            throw new C6288nN();
        }
        S60 s63 = ((C9658zx1) interfaceC0096Ax1).a;
        C1032Jx1 c1032Jx5 = this.k0;
        if (c1032Jx5 == null) {
            try {
                nu1 = new Double(((Number) this.Z.k(s63)).doubleValue());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Double d3 = new Double(0.5d);
            boolean z6 = nu1 instanceof NU1;
            Object obj3 = nu1;
            if (z6) {
                obj3 = d3;
            }
            double dDoubleValue = ((Number) obj3).doubleValue();
            try {
                Boolean bool = (Boolean) this.a0.k(s63);
                bool.getClass();
                nu2 = bool;
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            Boolean bool2 = Boolean.FALSE;
            boolean z7 = nu2 instanceof NU1;
            Object obj4 = nu2;
            if (z7) {
                obj4 = bool2;
            }
            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
            C1032Jx1 c1032Jx6 = new C1032Jx1();
            c1032Jx6.a = dDoubleValue;
            c1032Jx6.b = dDoubleValue;
            c1032Jx6.c = 85.0d;
            c1032Jx6.d = zBooleanValue;
            this.k0 = c1032Jx6;
            if (zBooleanValue) {
                this.S.k("VOICE hunter_local late on why=start pace=" + e(dDoubleValue) + "/" + e(c1032Jx6.b));
            }
            c1032Jx1 = c1032Jx6;
        } else {
            c1032Jx1 = c1032Jx5;
        }
        LQ1 lq1 = AbstractC1226Lu0.a;
        String strP0 = AbstractC5868ln2.p0(1200, AbstractC1226Lu0.a(str, this.j0));
        Map map = C5619ks1.a;
        InterfaceC5084is1 interfaceC5084is1E = C5619ks1.e(strP0, "neutral", s63.c());
        if (!(interfaceC5084is1E instanceof C4281fs1)) {
            if (interfaceC5084is1E.equals(C4817hs1.a)) {
                return c0452Ei1;
            }
            if (!(interfaceC5084is1E instanceof C4549gs1)) {
                throw new C6288nN();
            }
            C4549gs1 c4549gs1 = (C4549gs1) interfaceC5084is1E;
            this.S.k("VOICE hunter_local fault=SCRIPT started=false latin_words=" + c4549gs1.a.size());
            return new C0556Fi1(AbstractC7055qD2.u(4) + ": " + c4549gs1.a.size() + " words in Latin letters");
        }
        List list3 = ((C4281fs1) interfaceC5084is1E).a;
        InterfaceC1551Ox1 interfaceC1551Ox1A = s63.a();
        if (!AbstractC2894ag3.b(s63.b(), this.q0) || !AbstractC2894ag3.b(interfaceC1551Ox1A, this.p0)) {
            C6835pP2 c6835pP2F = AbstractC6612oa3.f(this.p0);
            C6835pP2 c6835pP2F2 = AbstractC6612oa3.f(interfaceC1551Ox1A);
            this.q0 = s63.b();
            this.p0 = interfaceC1551Ox1A;
            if (!AbstractC2894ag3.b(c6835pP2F2, c6835pP2F)) {
                this.o0 = new C7103qP2(c6835pP2F2, 2);
            }
            if (!(interfaceC1551Ox1A instanceof C1239Lx1) || !AbstractC2894ag3.b(c6835pP2F2, c6835pP2F)) {
                this.S.k(AbstractC1258Mc0.j("VOICE hunter_local ", AbstractC6612oa3.c(interfaceC1551Ox1A), " pack=", s63.b()));
            }
        }
        boolean zBooleanValue2 = ((Boolean) this.X.a()).booleanValue();
        if (zBooleanValue2 != this.r0) {
            this.o0.d();
            this.r0 = zBooleanValue2;
        }
        long jLongValue = ((Number) this.U.a()).longValue();
        C4696hQ1 c4696hQ3 = new C4696hQ1();
        C5498kQ1 c5498kQ13 = new C5498kQ1();
        C5498kQ1 c5498kQ14 = new C5498kQ1();
        C5498kQ1 c5498kQ15 = new C5498kQ1();
        C5498kQ1 c5498kQ16 = new C5498kQ1();
        this.m0.d();
        YI1 yi1 = this.l0;
        yi1.a(jLongValue);
        long jMax2 = yi1.b ? yi1.d / 1000 : Math.max(0L, (yi1.e / 1000) - jLongValue);
        boolean z8 = jMax2 < 300;
        long length = ((long) str.length()) * 70;
        if (!c1032Jx1.d && c1032Jx1.b(length, jMax2) > 900 && !c1032Jx1.d) {
            c1032Jx1.d = true;
            c1032Jx1.e = 0;
            i(s63, c1032Jx1, "need");
        }
        boolean z9 = c1032Jx1.d;
        if (z9) {
            jMax2 = jMax2;
            jMin = 0;
        } else {
            long jB = c1032Jx1.b(length, jMax2);
            jMin = jB < 120 ? 0L : Math.min(jB, 900L);
        }
        long jRound = z9 ? Math.round(c1032Jx1.c * ((double) str.length())) : 0L;
        Iterator it = list3.iterator();
        int length2 = 0;
        while (it.hasNext()) {
            length2 += ((C5351js1) it.next()).b.length();
        }
        if (length2 < 1) {
            length2 = 1;
        }
        double d4 = z8 ? c1032Jx1.a : c1032Jx1.b;
        try {
            nu3 = (String) this.d0.a();
        } catch (Throwable th3) {
            nu3 = new NU1(th3);
        }
        boolean z10 = nu3 instanceof NU1;
        Object obj5 = nu3;
        if (z10) {
            obj5 = "";
        }
        String strP1 = AbstractC5868ln2.p0(80, (String) obj5);
        YI1 yi2 = this.l0;
        yi2.f = false;
        yi2.a(jLongValue);
        long jMax3 = z9 ? Math.max(this.V, this.c0) : this.V;
        C5498kQ1 c5498kQ17 = new C5498kQ1();
        C5498kQ1 c5498kQ18 = new C5498kQ1();
        C5230jQ1 c5230jQ3 = new C5230jQ1();
        C5498kQ1 c5498kQ19 = new C5498kQ1();
        c5498kQ19.O = -1L;
        N60 n60 = this.P;
        boolean z11 = z8;
        long j4 = this.W;
        jMax = jMin;
        C1032Jx1 c1032Jx7 = c1032Jx1;
        z2 = z9;
        C6959ps1 c6959ps1 = new C6959ps1(this, (ArrayList) list3, i, z9, jRound, length2, c5498kQ16, c5498kQ15, c5498kQ13, d4, c4696hQ3, jMax, jLongValue, str, c5498kQ19, z11, jMax2, c5498kQ14, c5498kQ17, c5498kQ18, c5230jQ3);
        c6423ns2 = c6423ns3;
        c6423ns2.R = this;
        c6423ns2.S = str;
        s60 = s63;
        c6423ns2.T = s60;
        c6423ns2.U = c1032Jx7;
        c6423ns2.V = strP0;
        c6423ns2.W = list3;
        c6423ns2.X = c4696hQ3;
        c6423ns2.Y = c5498kQ13;
        c6423ns2.Z = c5498kQ14;
        c6423ns2.a0 = c5498kQ16;
        c6423ns2.b0 = strP1;
        c6423ns2.c0 = c5498kQ17;
        c6423ns2.d0 = c5498kQ18;
        c6423ns2.e0 = c5230jQ3;
        c6423ns2.f0 = c5498kQ19;
        c6423ns2.g0 = i;
        c6423ns2.i0 = z;
        c6423ns2.h0 = z11 ? 1 : 0;
        c6423ns2.j0 = z2;
        c6423ns2.k0 = jMax;
        c6423ns2.m0 = d4;
        j = jMax3;
        c6423ns2.l0 = j;
        c6423ns2.p0 = 1;
        list = list3;
        Object objJ = ((C7345rJ1) n60).j(s60, this, j, j4, c6959ps1, c6423ns2);
        xu = xu2;
        if (objJ == xu) {
            return xu;
        }
        z3 = z;
        c5498kQ1 = c5498kQ19;
        obj = objJ;
        c7762ss1 = this;
        c5498kQ2 = c5498kQ18;
        c5230jQ1 = c5230jQ3;
        c5498kQ3 = c5498kQ17;
        c5498kQ4 = c5498kQ16;
        c5498kQ5 = c5498kQ13;
        c5498kQ6 = c5498kQ14;
        c4696hQ1 = c4696hQ3;
        d = d4;
        str2 = strP0;
        str3 = str;
        i2 = i;
        str4 = strP1;
        c1032Jx2 = c1032Jx7;
        r45 = z11;
        M60 m60 = (M60) obj;
        C5498kQ1 c5498kQ20 = c5498kQ6;
        c7762ss1.l0.f = false;
        int i7 = c7762ss1.f0.get();
        C0452Ei1 c0452Ei2 = C0452Ei1.a;
        if (i7 != i2) {
            return c0452Ei2;
        }
        if (c7762ss1.g0) {
            return new C0556Fi1("closed");
        }
        if (AbstractC2894ag3.b(m60, J60.a)) {
            c7762ss1.S.k("VOICE hunter_local fault=BUSY started=false still loading after " + j + "ms");
            return new C0556Fi1(AbstractC7055qD2.u(3).concat(": the voice is still loading"));
        }
        if (m60 instanceof L60) {
            if (z3) {
                s61 = null;
            } else {
                InterfaceC2043Tq1 interfaceC2043Tq1 = ((L60) m60).a;
                InterfaceC0096Ax1 interfaceC0096Ax2 = (InterfaceC0096Ax1) c7762ss1.Q.a();
                if (interfaceC2043Tq1.equals(C1939Sq1.a) || (interfaceC2043Tq1 instanceof C1835Rq1)) {
                    C9658zx1 c9658zx1 = interfaceC0096Ax2 instanceof C9658zx1 ? (C9658zx1) interfaceC0096Ax2 : null;
                    if (c9658zx1 == null || (s61 = c9658zx1.a) == null || !(!AbstractC2894ag3.b(s61.d(), s60.d()))) {
                        s61 = null;
                    }
                } else {
                    s61 = null;
                }
            }
            if (s61 == null) {
                return c7762ss1.h(((L60) m60).a);
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = c7762ss1.S;
            String strB = s60.b();
            String strB2 = s61.b();
            String strB3 = ((L60) m60).a.b();
            StringBuilder sbN = AbstractC0094Ax.n("VOICE hunter_local pack moved ", strB, " -> ", strB2, " (");
            sbN.append(strB3);
            sbN.append("): the line is said with it");
            interfaceC0139Bi0.k(sbN.toString());
            c6423ns2.R = null;
            c6423ns2.S = null;
            c6423ns2.T = null;
            c6423ns2.U = null;
            c6423ns2.V = null;
            c6423ns2.W = null;
            c6423ns2.X = null;
            c6423ns2.Y = null;
            c6423ns2.Z = null;
            c6423ns2.a0 = null;
            c6423ns2.b0 = null;
            c6423ns2.c0 = null;
            c6423ns2.d0 = null;
            c6423ns2.e0 = null;
            c6423ns2.f0 = null;
            c6423ns2.p0 = 2;
            objG = c7762ss1.g(str3, i2, true, c6423ns2);
            return objG == xu ? xu : objG;
        }
        if (!(m60 instanceof K60)) {
            throw new C6288nN();
        }
        InterfaceC0041Aj2 interfaceC0041Aj2 = (InterfaceC0041Aj2) ((K60) m60).a;
        if (!c4696hQ1.O) {
            C7762ss1 c7762ss4 = c7762ss1;
            if (interfaceC0041Aj2 instanceof C9067xj2) {
                return c7762ss4.h(new C1315Mq1(((C9067xj2) interfaceC0041Aj2).a));
            }
            if (AbstractC2894ag3.b(interfaceC0041Aj2, C8799wj2.a)) {
                return c0452Ei2;
            }
            if (AbstractC2894ag3.b(interfaceC0041Aj2, C9335yj2.a) ? true : AbstractC2894ag3.b(interfaceC0041Aj2, C9603zj2.a)) {
                return c0452Ei1;
            }
            throw new C6288nN();
        }
        C6869pY0 c6869pY0 = (C6869pY0) Z42.j(LQ1.c(AbstractC1226Lu0.a, str2));
        String strGroup = c6869pY0 != null ? c6869pY0.a.group() : null;
        if (strGroup != null) {
            c7762ss1.j0 = strGroup;
        }
        long j5 = (c5498kQ5.O * 1000) / 48000;
        double d5 = j5 > 0 ? c5498kQ4.O / j5 : 0.0d;
        C6107mh c6107mhD = c7762ss1.m0.d();
        YI1 yi3 = c7762ss1.l0;
        int i8 = yi3.h;
        long j6 = yi3.i;
        S60 s64 = s60;
        yi3.h = 0;
        yi3.i = 0L;
        yi3.j = 0L;
        long j7 = c5498kQ2.O + j6;
        InterfaceC0139Bi0 interfaceC0139Bi1 = c7762ss1.S;
        int size = list.size();
        C7762ss1 c7762ss5 = c7762ss1;
        long j8 = c5498kQ4.O;
        String strE = e(d5);
        double d6 = d5;
        long j9 = (c5498kQ20.O * 1000) / 48000;
        long j10 = c6107mhD.a;
        String str8 = str3;
        int i9 = c6107mhD.c;
        long j11 = c6107mhD.b;
        if (z2) {
            jMax = Math.max(0L, c5498kQ1.O);
        }
        long j12 = jMax;
        boolean z12 = r45 != 0;
        String strE2 = e(d);
        String strConcat = str4.length() > 0 ? " ".concat(str4) : "";
        boolean z13 = interfaceC0041Aj2 instanceof C9067xj2;
        String strConcat2 = z13 ? " ended_early=".concat(AbstractC5868ln2.p0(60, ((C9067xj2) interfaceC0041Aj2).a)) : "";
        if (z2) {
            long j13 = c5498kQ3.O;
            int i10 = c5230jQ1.O;
            StringBuilder sbA = AbstractC2868ab2.a(j7, " late=1 late_ms=", " held_ms=");
            sbA.append(j13);
            sbA.append(" holds=");
            sbA.append(i10);
            string = sbA.toString();
        }
        String str9 = string;
        StringBuilder sb = new StringBuilder("VOICE hunter_local line segs=");
        sb.append(size);
        sb.append(" audio_ms=");
        sb.append(j5);
        PU1.h(sb, " gen_ms=", j8, " rtf=");
        sb.append(strE);
        sb.append(" played_ms=");
        sb.append(j9);
        PU1.h(sb, " trimmed_ms=", j10, " joins=");
        sb.append(i9);
        sb.append(" wait_ms=");
        sb.append(j11);
        PU1.h(sb, " dry_ms=", j6, " dries=");
        sb.append(i8);
        sb.append(" hold_ms=");
        sb.append(j12);
        sb.append(" first=");
        sb.append(z12);
        sb.append(" pace=");
        sb.append(strE2);
        sb.append(strConcat);
        sb.append(strConcat2);
        sb.append(str9);
        interfaceC0139Bi1.k(sb.toString());
        if (z13) {
            c7762ss5.f();
        }
        boolean z14 = r45 != 0;
        int length3 = str8.length();
        c1032Jx2.getClass();
        if (j5 < 1000 || d6 <= 0.0d) {
            c1032Jx3 = c1032Jx2;
        } else {
            c1032Jx3 = c1032Jx2;
            if (z14) {
                c1032Jx3.a = C1032Jx1.a(c1032Jx3.a, d6);
            } else {
                c1032Jx3.b = C1032Jx1.a(c1032Jx3.b, d6);
            }
        }
        if (j5 >= 1000 && length3 > 0) {
            c1032Jx3.c = C1032Jx1.a(c1032Jx3.c, j5 / ((double) length3));
        }
        C0824Hx1 c0824Hx1 = C0824Hx1.a;
        C0928Ix1 c0928Ix1 = C0928Ix1.a;
        if (j6 >= 250) {
            boolean z15 = c1032Jx3.d;
            if (!z15) {
                int i11 = c1032Jx3.e + 1;
                c1032Jx3.e = i11;
                if (i11 >= 3) {
                    if (!z15) {
                        c1032Jx3.d = true;
                        c1032Jx3.e = 0;
                    }
                    obj2 = c0928Ix1;
                }
            }
            if (obj2.equals(c0824Hx1) && obj2.equals(c0928Ix1)) {
                c7762ss2 = c7762ss5;
                c7762ss2.i(s64, c1032Jx3, "stutter");
            } else {
                c7762ss2 = c7762ss5;
            }
            if (z2 && j7 > 0) {
                try {
                    c7762ss2.b0.j(new Long(j7), new Double(d));
                } catch (Throwable unused) {
                }
            }
            return C0452Ei1.c;
        }
        c1032Jx3.e = 0;
        obj2 = c0824Hx1;
        if (obj2.equals(c0824Hx1)) {
            c7762ss2 = c7762ss5;
        } else {
            c7762ss2 = c7762ss5;
        }
        if (z2) {
            c7762ss2.b0.j(new Long(j7), new Double(d));
        }
        return C0452Ei1.c;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0071  */
    public final C0556Fi1 h(InterfaceC2043Tq1 interfaceC2043Tq1) {
        boolean z;
        C7095qN2 c7095qN2A = interfaceC2043Tq1.a();
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.S;
        int i = c7095qN2A.a;
        interfaceC0139Bi0.k("VOICE hunter_local fault=" + AbstractC7055qD2.u(i) + " started=false " + AbstractC5868ln2.p0(120, c7095qN2A.b));
        int i2 = c7095qN2A.a;
        String str = AbstractC7055qD2.u(i2) + ": " + AbstractC5868ln2.p0(80, c7095qN2A.b);
        if (c7095qN2A.c > 0) {
            if (d().length() != 0) {
                z = AbstractC8011tn2.u(this.i0, AbstractC7055qD2.q(c7095qN2A.a), false) ? false : true;
            }
            this.h0 = ((Number) this.U.a()).longValue() + c7095qN2A.c;
            this.i0 = str;
            if (z) {
                this.S.k("VOICE hunter_local standing down for " + (c7095qN2A.c / ((long) 1000)) + "s: " + str);
                try {
                    this.T.k(c7095qN2A);
                } catch (Throwable unused) {
                }
            }
        }
        return new C0556Fi1(str);
    }

    public final void i(S60 s60, C1032Jx1 c1032Jx1, String str) {
        double dMax = Math.max(c1032Jx1.a, c1032Jx1.b);
        String strE = e(c1032Jx1.a);
        String strE2 = e(c1032Jx1.b);
        StringBuilder sbN = AbstractC0094Ax.n("VOICE hunter_local late on why=", str, " pace=", strE, "/");
        sbN.append(strE2);
        this.S.k(sbN.toString());
        if (this.s0) {
            return;
        }
        this.s0 = true;
        try {
            this.Y.j(s60, Double.valueOf(dMax));
        } catch (Throwable unused) {
        }
    }
}
