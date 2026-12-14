package defpackage;

import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: Ta, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1977Ta {
    public static final float a;
    public static final float b;

    static {
        float f = 25;
        a = f;
        b = (f * 2.0f) / 2.4142137f;
    }

    public static final void a(InterfaceC2455Xp1 interfaceC2455Xp1, InterfaceC3170bi1 interfaceC3170bi1, long j, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        c7639sQ.d0(1776202187);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? c7639sQ.g(interfaceC2455Xp1) : c7639sQ.i(interfaceC2455Xp1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if ((i2 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                i3 = i2 & (-897);
                j = 9205357640488583168L;
            } else {
                c7639sQ.V();
                i3 = i2 & (-897);
            }
            c7639sQ.s();
            int i4 = i3 & 14;
            boolean z = i4 == 4 || ((i3 & 8) != 0 && c7639sQ.i(interfaceC2455Xp1));
            Object objQ = c7639sQ.Q();
            if (z || objQ == C6300nQ.a) {
                objQ = new I(interfaceC2455Xp1, 7);
                c7639sQ.l0(objQ);
            }
            AbstractC7951ta3.a(interfaceC2455Xp1, C8289uq0.P, ZF2.m(-1653527038, c7639sQ, new C1561Pa(j, AbstractC5673l42.b(interfaceC3170bi1, false, (InterfaceC0139Bi0) objQ), 0)), c7639sQ, i4 | 432);
        }
        long j2 = j;
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1665Qa(interfaceC2455Xp1, interfaceC3170bi1, j2, i, 0);
        }
    }

    public static final void b(InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        c7639sQ.d0(694251107);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i3 & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (i4 != 0) {
                interfaceC3170bi1 = C2527Yh1.b;
            }
            AbstractC4857i13.a(c7639sQ, AbstractC3172bi3.a(d.m(interfaceC3170bi1, b, a), F1.R));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1769Ra(interfaceC3170bi1, i, i2, 0);
        }
    }
}
