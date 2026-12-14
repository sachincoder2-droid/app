package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ca3 {
    public static final void a(OE2 oe2, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0, X8 x8, InterfaceC0139Bi0 interfaceC0139Bi1, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        C2628Zg2 c2628Zg2;
        Object obj;
        C4249fk1 c4249fk1;
        boolean z;
        int i3;
        c7639sQ.d0(-114689412);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(oe2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.g(x8) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c7639sQ.i(jn) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int i4 = i2 & 14;
            boolean z2 = i4 == 4;
            Object objQ = c7639sQ.Q();
            Object obj2 = C6300nQ.a;
            if (z2 || objQ == obj2) {
                objQ = new C5819ld(oe2, x8);
                c7639sQ.l0(objQ);
            }
            C5819ld c5819ld = (C5819ld) objQ;
            boolean z3 = i4 == 4;
            Object objQ2 = c7639sQ.Q();
            Object obj3 = objQ2;
            if (z3 || objQ2 == obj2) {
                Object[] objArr = {oe2.c()};
                C2628Zg2 c2628Zg3 = new C2628Zg2();
                c2628Zg3.addAll(AbstractC0450Ei.Q(objArr));
                c7639sQ.l0(c2628Zg3);
                obj3 = c2628Zg3;
            }
            C2628Zg2 c2628Zg4 = (C2628Zg2) obj3;
            boolean z4 = i4 == 4;
            Object objQ3 = c7639sQ.Q();
            if (z4 || objQ3 == obj2) {
                long[] jArr = BY1.a;
                objQ3 = new C4249fk1();
                c7639sQ.l0(objQ3);
            }
            C4249fk1 c4249fk2 = (C4249fk1) objQ3;
            if (!c2628Zg4.contains(oe2.c())) {
                c2628Zg4.clear();
                c2628Zg4.add(oe2.c());
            }
            Object objC = oe2.c();
            C9126xy1 c9126xy1 = oe2.d;
            if (AbstractC2894ag3.b(objC, c9126xy1.getValue())) {
                if (c2628Zg4.size() != 1 || !AbstractC2894ag3.b(c2628Zg4.get(0), oe2.c())) {
                    c2628Zg4.clear();
                    c2628Zg4.add(oe2.c());
                }
                if (c4249fk2.e != 1 || c4249fk2.b(oe2.c())) {
                    c4249fk2.a();
                }
                c5819ld.b = x8;
            }
            if (!AbstractC2894ag3.b(oe2.c(), c9126xy1.getValue()) && !c2628Zg4.contains(c9126xy1.getValue())) {
                ListIterator listIterator = c2628Zg4.listIterator();
                int i5 = 0;
                while (true) {
                    C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                    if (!c2042Tq0.hasNext()) {
                        i3 = -1;
                        i5 = -1;
                        break;
                    }
                    Object objK = interfaceC0139Bi1.k(c2042Tq0.next());
                    ListIterator listIterator2 = listIterator;
                    if (AbstractC2894ag3.b(objK, interfaceC0139Bi1.k(c9126xy1.getValue()))) {
                        i3 = -1;
                        break;
                    } else {
                        i5++;
                        listIterator = listIterator2;
                    }
                }
                if (i5 == i3) {
                    c2628Zg4.add(c9126xy1.getValue());
                } else {
                    c2628Zg4.set(i5, c9126xy1.getValue());
                }
            }
            if (c4249fk2.b(c9126xy1.getValue()) && c4249fk2.b(oe2.c())) {
                c7639sQ.b0(915535767);
                c7639sQ.r(false);
                c4249fk1 = c4249fk2;
                c2628Zg2 = c2628Zg4;
                obj = obj2;
            } else {
                boolean z5 = false;
                c7639sQ.b0(912931457);
                c4249fk2.a();
                int size = c2628Zg4.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj4 = c2628Zg4.get(i6);
                    C4249fk1 c4249fk3 = c4249fk2;
                    C2628Zg2 c2628Zg5 = c2628Zg4;
                    c4249fk3.i(obj4, ZF2.m(885640742, c7639sQ, new C3945ed(oe2, obj4, interfaceC0139Bi0, c5819ld, c2628Zg5, jn, 0)));
                    i6++;
                    c4249fk2 = c4249fk3;
                    c2628Zg4 = c2628Zg5;
                    obj2 = obj2;
                    z5 = false;
                }
                c2628Zg2 = c2628Zg4;
                obj = obj2;
                boolean z6 = z5;
                c4249fk1 = c4249fk2;
                c7639sQ.r(z6);
            }
            boolean zG = c7639sQ.g(oe2.f()) | c7639sQ.g(c5819ld);
            Object objQ4 = c7639sQ.Q();
            Object obj5 = obj;
            if (zG || objQ4 == obj5) {
                objQ4 = (GT) interfaceC0139Bi0.k(c5819ld);
                c7639sQ.l0(objQ4);
            }
            GT gt = (GT) objQ4;
            c5819ld.getClass();
            boolean zG2 = c7639sQ.g(c5819ld);
            Object objQ5 = c7639sQ.Q();
            if (zG2 || objQ5 == obj5) {
                objQ5 = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ5);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ5;
            InterfaceC6123mk1 interfaceC6123mk1O = T03.o(gt.d, c7639sQ);
            OE2 oe3 = c5819ld.a;
            if (AbstractC2894ag3.b(oe3.c(), oe3.d.getValue())) {
                interfaceC6123mk1.setValue(Boolean.FALSE);
            } else if (interfaceC6123mk1O.getValue() != null) {
                interfaceC6123mk1.setValue(Boolean.TRUE);
            }
            boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            InterfaceC3170bi1 interfaceC3170bi1B = C2527Yh1.b;
            if (zBooleanValue) {
                c7639sQ.b0(249037309);
                JE2 je2A = RE2.a(c5819ld.a, VJ2.h, null, c7639sQ, 0, 2);
                boolean zG3 = c7639sQ.g(je2A);
                Object objQ6 = c7639sQ.Q();
                if (zG3 || objQ6 == obj5) {
                    C2400Xb2 c2400Xb2 = (C2400Xb2) interfaceC6123mk1O.getValue();
                    if (c2400Xb2 == null || c2400Xb2.a) {
                        interfaceC3170bi1B = AbstractC7183qh3.b(interfaceC3170bi1B);
                    }
                    objQ6 = interfaceC3170bi1B.k(new C5551kd(c5819ld, je2A, interfaceC6123mk1O));
                    c7639sQ.l0(objQ6);
                }
                interfaceC3170bi1B = (InterfaceC3170bi1) objQ6;
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(249353726);
                c7639sQ.r(false);
            }
            InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1.k(interfaceC3170bi1B);
            Object objQ7 = c7639sQ.Q();
            if (objQ7 == obj5) {
                objQ7 = new C4481gd(c5819ld);
                c7639sQ.l0(objQ7);
            }
            C4481gd c4481gd = (C4481gd) objQ7;
            int i7 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c4481gd);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.b0(-1491001814);
            int size2 = c2628Zg2.size();
            int i8 = 0;
            while (i8 < size2) {
                C2628Zg2 c2628Zg6 = c2628Zg2;
                Object obj6 = c2628Zg6.get(i8);
                c7639sQ.Z(1908315325, interfaceC0139Bi1.k(obj6));
                InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) c4249fk1.e(obj6);
                if (interfaceC0555Fi0 == null) {
                    c7639sQ.b0(-971711888);
                    z = false;
                } else {
                    z = false;
                    c7639sQ.b0(1908317105);
                    interfaceC0555Fi0.j(c7639sQ, 0);
                }
                c7639sQ.r(z);
                c7639sQ.r(z);
                i8++;
                c2628Zg2 = c2628Zg6;
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5665l3(oe2, interfaceC3170bi1, interfaceC0139Bi0, x8, interfaceC0139Bi1, jn, i);
        }
    }

    public static C0942Jb b(String str, ZA2 za2, long j, GY gy, InterfaceC7175qg0 interfaceC7175qg0, List list, int i, int i2) {
        int i3 = i2 & 32;
        Q50 q50 = Q50.O;
        return new C0942Jb(new C1357Nb(str, za2, i3 != 0 ? q50 : list, q50, interfaceC7175qg0, gy), i, false, j);
    }

    public static final void c(JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(2045132488);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(jn) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC7865tF1.a(jn, c7639sQ, ((i2 << 3) & 112) | 6);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O8(jn, i, 3);
        }
    }

    public static final String d(float f) {
        if (Float.isNaN(f)) {
            return "NaN";
        }
        if (Float.isInfinite(f)) {
            return f < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f2 = f * fPow;
        int i = (int) f2;
        if (f2 - i >= 0.5f) {
            i++;
        }
        float f3 = i / fPow;
        return iMax > 0 ? String.valueOf(f3) : String.valueOf((int) f3);
    }
}
