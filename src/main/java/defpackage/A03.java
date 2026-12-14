package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class A03 {
    public static final C7526s00 a = new C7526s00();

    public static final void a(Object obj, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ) {
        boolean zG = c7639sQ.g(obj);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            objQ = new C6991q00(interfaceC0139Bi0);
            c7639sQ.l0(objQ);
        }
    }

    public static final void b(Object obj, Object obj2, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ) {
        boolean zG = c7639sQ.g(obj) | c7639sQ.g(obj2);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            objQ = new C6991q00(interfaceC0139Bi0);
            c7639sQ.l0(objQ);
        }
    }

    public static final void c(Object[] objArr, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ) {
        boolean zG = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zG |= c7639sQ.g(obj);
        }
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            c7639sQ.l0(new C6991q00(interfaceC0139Bi0));
        }
    }

    public static final void d(String str, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC1967Sx1 interfaceC1967Sx1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC1967Sx1 interfaceC1967Sx2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(1363475627);
        if ((i & 14) == 0) {
            i2 = i | (c7639sQ.g(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | 432;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
            interfaceC1967Sx2 = interfaceC1967Sx1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = AbstractC7156qc1.g;
            C2175Ux1 c2175Ux1 = new C2175Ux1(f, f, f, f);
            InterfaceC3170bi1 interfaceC3170bi1L = a.l(d.d(c2527Yh1, 1.0f), c2175Ux1);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L);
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            C4506gi.a.a();
            DA2.b(str, null, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za2B0, c7639sQ, i3 & 14, 0, 65018);
            c7639sQ.r(true);
            interfaceC1967Sx2 = c2175Ux1;
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01(str, interfaceC3170bi2, interfaceC1967Sx2, i, 5);
        }
    }

    public static final void e(C7639sQ c7639sQ, InterfaceC0555Fi0 interfaceC0555Fi0, Object obj) {
        PU puH = c7639sQ.b.h();
        boolean zG = c7639sQ.g(obj);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            objQ = new C6537oI0(puH, interfaceC0555Fi0);
            c7639sQ.l0(objQ);
        }
    }

    public static final void f(Object obj, Object obj2, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ) {
        PU puH = c7639sQ.b.h();
        boolean zG = c7639sQ.g(obj) | c7639sQ.g(obj2);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            objQ = new C6537oI0(puH, interfaceC0555Fi0);
            c7639sQ.l0(objQ);
        }
    }

    public static final void g(Object obj, Object obj2, Object obj3, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ) {
        PU puH = c7639sQ.b.h();
        boolean zG = c7639sQ.g(obj) | c7639sQ.g(obj2) | c7639sQ.g(obj3);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            objQ = new C6537oI0(puH, interfaceC0555Fi0);
            c7639sQ.l0(objQ);
        }
    }

    public static final void h(Object[] objArr, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ) {
        PU puH = c7639sQ.b.h();
        boolean zG = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zG |= c7639sQ.g(obj);
        }
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            c7639sQ.l0(new C6537oI0(puH, interfaceC0555Fi0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:0x0038  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:41:0x0102  */
    /* JADX WARN: Code duplicated, block: B:43:0x0110  */
    /* JADX WARN: Code duplicated, block: B:47:0x0136  */
    /* JADX WARN: Code duplicated, block: B:49:0x0145  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    public static final void i(InterfaceC3170bi1 interfaceC3170bi1, boolean z, float f, float f2, InterfaceC7451ri interfaceC7451ri, JN jn, C7639sQ c7639sQ, int i, int i2) {
        boolean z2;
        int i3;
        C2527Yh1 c2527Yh1;
        float f3;
        float f4;
        C6536oI c6536oI;
        InterfaceC3170bi1 interfaceC3170bi1D;
        int i4;
        MM mmA;
        int i5;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        MP mp;
        InterfaceC3170bi1 interfaceC3170bi2;
        float f5;
        InterfaceC7451ri interfaceC7451ri2;
        float f6;
        boolean z3;
        BO1 bo1V;
        int i6;
        c7639sQ.d0(537922002);
        int i7 = i | 6;
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 112) == 0) {
                z2 = z;
                i7 |= c7639sQ.h(z2) ? 32 : 16;
            }
            i3 = i7 | 28032;
            if ((i & 458752) == 0) {
                if (c7639sQ.i(jn)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i3 |= i6;
            }
            if ((374491 & i3) == 74898 || !c7639sQ.F()) {
                c2527Yh1 = C2527Yh1.b;
                if (i8 != 0) {
                    z2 = true;
                }
                f3 = AbstractC7156qc1.e;
                f4 = AbstractC7156qc1.d;
                c6536oI = AbstractC8255ui.c;
                FillElement fillElement = d.c;
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                C8427vM c8427vM = new C8427vM(C4506gi.c().f);
                c4506gi.a();
                InterfaceC3170bi1 interfaceC3170bi1H = Dg3.h(androidx.compose.foundation.a.a(fillElement, C0675Gm0.d0(AbstractC6820pM.i(c8427vM, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6));
                c7639sQ.b0(1296690458);
                if (z2) {
                    interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
                } else {
                    interfaceC3170bi1D = c2527Yh1;
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1N = a.n(interfaceC3170bi1H.k(interfaceC3170bi1D), f3, f4);
                i4 = ((i3 >> 6) & 7168) | ((i3 >> 9) & 112);
                mmA = KM.a(c6536oI, C8289uq0.a0, c7639sQ, 14 & (i4 >> 3));
                i5 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
                Ve3.g(c7639sQ, C4962iQ.f, mmA);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                jn.i(NM.a, c7639sQ, Integer.valueOf(((i4 >> 6) & 112) | 6));
                c7639sQ.r(true);
                interfaceC3170bi2 = c2527Yh1;
                f5 = f4;
                interfaceC7451ri2 = c6536oI;
                boolean z4 = z2;
                f6 = f3;
                z3 = z4;
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
                f5 = f2;
                interfaceC7451ri2 = interfaceC7451ri;
                z3 = z2;
                f6 = f;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new T91(interfaceC3170bi2, z3, f6, f5, interfaceC7451ri2, jn, i, i2);
            }
        }
        i7 = i | 54;
        z2 = z;
        i3 = i7 | 28032;
        if ((i & 458752) == 0) {
            if (c7639sQ.i(jn)) {
                i6 = 131072;
            } else {
                i6 = 65536;
            }
            i3 |= i6;
        }
        if ((374491 & i3) == 74898) {
            c2527Yh1 = C2527Yh1.b;
            if (i8 != 0) {
                z2 = true;
            }
            f3 = AbstractC7156qc1.e;
            f4 = AbstractC7156qc1.d;
            c6536oI = AbstractC8255ui.c;
            FillElement fillElement2 = d.c;
            C4506gi c4506gi2 = C4506gi.a;
            c4506gi2.a();
            C8427vM c8427vM2 = new C8427vM(C4506gi.c().f);
            c4506gi2.a();
            InterfaceC3170bi1 interfaceC3170bi1H2 = Dg3.h(androidx.compose.foundation.a.a(fillElement2, C0675Gm0.d0(AbstractC6820pM.i(c8427vM2, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6));
            c7639sQ.b0(1296690458);
            if (z2) {
                interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
            } else {
                interfaceC3170bi1D = c2527Yh1;
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1N2 = a.n(interfaceC3170bi1H2.k(interfaceC3170bi1D), f3, f4);
            i4 = ((i3 >> 6) & 7168) | ((i3 >> 9) & 112);
            mmA = KM.a(c6536oI, C8289uq0.a0, c7639sQ, 14 & (i4 >> 3));
            i5 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N2);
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp);
            } else {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            jn.i(NM.a, c7639sQ, Integer.valueOf(((i4 >> 6) & 112) | 6));
            c7639sQ.r(true);
            interfaceC3170bi2 = c2527Yh1;
            f5 = f4;
            interfaceC7451ri2 = c6536oI;
            boolean z5 = z2;
            f6 = f3;
            z3 = z5;
        } else {
            c2527Yh1 = C2527Yh1.b;
            if (i8 != 0) {
                z2 = true;
            }
            f3 = AbstractC7156qc1.e;
            f4 = AbstractC7156qc1.d;
            c6536oI = AbstractC8255ui.c;
            FillElement fillElement3 = d.c;
            C4506gi c4506gi3 = C4506gi.a;
            c4506gi3.a();
            C8427vM c8427vM3 = new C8427vM(C4506gi.c().f);
            c4506gi3.a();
            InterfaceC3170bi1 interfaceC3170bi1H3 = Dg3.h(androidx.compose.foundation.a.a(fillElement3, C0675Gm0.d0(AbstractC6820pM.i(c8427vM3, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6));
            c7639sQ.b0(1296690458);
            if (z2) {
                interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
            } else {
                interfaceC3170bi1D = c2527Yh1;
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1N3 = a.n(interfaceC3170bi1H3.k(interfaceC3170bi1D), f3, f4);
            i4 = ((i3 >> 6) & 7168) | ((i3 >> 9) & 112);
            mmA = KM.a(c6536oI, C8289uq0.a0, c7639sQ, 14 & (i4 >> 3));
            i5 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N3);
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp);
            } else {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            jn.i(NM.a, c7639sQ, Integer.valueOf(((i4 >> 6) & 112) | 6));
            c7639sQ.r(true);
            interfaceC3170bi2 = c2527Yh1;
            f5 = f4;
            interfaceC7451ri2 = c6536oI;
            boolean z6 = z2;
            f6 = f3;
            z3 = z6;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T91(interfaceC3170bi2, z3, f6, f5, interfaceC7451ri2, jn, i, i2);
        }
    }

    public static final void j(InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ) {
        C7855tD c7855tD = c7639sQ.L.b;
        c7855tD.getClass();
        C1331Mu1 c1331Mu1 = C1331Mu1.c;
        C2475Xu1 c2475Xu1 = c7855tD.a;
        c2475Xu1.D(c1331Mu1);
        I83.g(c2475Xu1, 0, interfaceC0035Ai0);
        int i = c2475Xu1.g;
        int i2 = c1331Mu1.a;
        int iX = C2475Xu1.x(c2475Xu1, i2);
        int i3 = c1331Mu1.b;
        if (i == iX && c2475Xu1.h == C2475Xu1.x(c2475Xu1, i3)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            if (((1 << i5) & c2475Xu1.g) != 0) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(c1331Mu1.b(i5));
                i4++;
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            if (((1 << i7) & c2475Xu1.h) != 0) {
                if (i4 > 0) {
                    sb2.append(", ");
                }
                sb2.append(c1331Mu1.c(i7));
                i6++;
            }
        }
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(c1331Mu1);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i4);
        sb3.append(" int arguments (");
        NK.i(i6, string, ") and ", " object arguments (", sb3);
        NK.j(sb3, string2, ").");
        throw null;
    }

    public static final C3639dU k(C7639sQ c7639sQ) {
        O50 o50 = O50.O;
        Rg3 rg3 = Rg3.X;
        PU puH = c7639sQ.b.h();
        return AbstractC8746wY2.d(puH.H(new XD0((SD0) puH.N(rg3))).H(o50));
    }

    public static void l(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (C2844aW c2844aW : (Set) it2.next()) {
                        for (JY jy : c2844aW.a.c) {
                            if (jy.c == 0) {
                                Set<C2844aW> set = (Set) map.get(new C3112bW(jy.a, jy.b == 2));
                                if (set != null) {
                                    for (C2844aW c2844aW2 : set) {
                                        c2844aW.b.add(c2844aW2);
                                        c2844aW2.c.add(c2844aW);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet<C2844aW> hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                for (C2844aW c2844aW3 : hashSet) {
                    if (c2844aW3.c.isEmpty()) {
                        hashSet2.add(c2844aW3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    C2844aW c2844aW4 = (C2844aW) hashSet2.iterator().next();
                    hashSet2.remove(c2844aW4);
                    i++;
                    for (C2844aW c2844aW5 : c2844aW4.b) {
                        c2844aW5.c.remove(c2844aW4);
                        if (c2844aW5.c.isEmpty()) {
                            hashSet2.add(c2844aW5);
                        }
                    }
                }
                if (i == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (C2844aW c2844aW6 : hashSet) {
                    if (!c2844aW6.c.isEmpty() && !c2844aW6.b.isEmpty()) {
                        arrayList2.add(c2844aW6.a);
                    }
                }
                throw new LY(arrayList2);
            }
            C7092qN c7092qN = (C7092qN) it.next();
            C2844aW c2844aW7 = new C2844aW(c7092qN);
            for (C3345cN1 c3345cN1 : c7092qN.b) {
                boolean z = !(c7092qN.e == 0);
                C3112bW c3112bW = new C3112bW(c3345cN1, z);
                if (!map.containsKey(c3112bW)) {
                    map.put(c3112bW, new HashSet());
                }
                Set set2 = (Set) map.get(c3112bW);
                if (!set2.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + c3345cN1 + ".");
                }
                set2.add(c2844aW7);
            }
        }
    }
}
