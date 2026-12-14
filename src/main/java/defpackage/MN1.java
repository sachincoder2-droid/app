package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.foundation.selection.b;
import androidx.compose.material3.MinimumInteractiveModifier;

/* JADX INFO: loaded from: classes.dex */
public abstract class MN1 {
    public static final float a;
    public static final float b = 12;
    public static final float c;

    static {
        float f = 2;
        a = f;
        c = f;
    }

    public static final void a(boolean z, C2552Yn2 c2552Yn2, InterfaceC3170bi1 interfaceC3170bi1, boolean z2, LN1 ln1, C1703Qj1 c1703Qj1, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z3;
        InterfaceC3170bi1 interfaceC3170bi2;
        C1703Qj1 c1703Qj2;
        long j;
        Object objO;
        InterfaceC3170bi1 interfaceC3170bi3;
        boolean z4;
        C1703Qj1 c1703Qj3;
        c7639sQ.d0(408580840);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(c2552Yn2) ? 32 : 16;
        }
        int i3 = i2 | 3456;
        if ((i & 24576) == 0) {
            i3 |= c7639sQ.g(ln1) ? 16384 : 8192;
        }
        if (((i3 | 196608) & 74899) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi3 = interfaceC3170bi1;
            z4 = z2;
            c1703Qj3 = c1703Qj1;
        } else {
            c7639sQ.X();
            int i4 = i & 1;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            if (i4 == 0 || c7639sQ.D()) {
                z3 = true;
                interfaceC3170bi2 = c2527Yh1;
                c1703Qj2 = null;
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
                z3 = z2;
                c1703Qj2 = c1703Qj1;
            }
            c7639sQ.s();
            InterfaceC2232Vl2 interfaceC2232Vl2A = AbstractC3143bd.a(z ? b / 2 : 0, Ea3.h(100, 0, null, 6), null, c7639sQ, 48, 12);
            ln1.getClass();
            if (z3 && z) {
                j = ln1.a;
            } else if (!z3 || z) {
                j = (z3 || !z) ? ln1.d : ln1.c;
            } else {
                j = ln1.b;
            }
            if (z3) {
                c7639sQ.b0(350067971);
                objO = AbstractC1460Oa2.a(j, Ea3.h(100, 0, null, 6), null, c7639sQ, 48, 12);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(350170674);
                objO = T03.o(new C8427vM(j), c7639sQ);
                c7639sQ.r(false);
            }
            Object obj = objO;
            c7639sQ.b0(1327106656);
            InterfaceC3170bi1 interfaceC3170bi1A = b.a(c2527Yh1, z, c1703Qj2, AbstractC3649dW1.b(false, NN1.b / 2, 0L, c7639sQ, 54, 4), z3, new C6058mW1(3), c2552Yn2);
            c7639sQ.r(false);
            C7204qm2 c7204qm2 = AbstractC5709lC0.a;
            InterfaceC3170bi1 interfaceC3170bi1I = d.i(a.m(d.s(interfaceC3170bi2.k(MinimumInteractiveModifier.b).k(interfaceC3170bi1A), C8289uq0.S), a), NN1.a);
            boolean zG = c7639sQ.g(obj) | c7639sQ.g(interfaceC2232Vl2A);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C5891lt1(obj, interfaceC2232Vl2A, 8);
                c7639sQ.l0(objQ);
            }
            AbstractC6106mg3.a(interfaceC3170bi1I, (InterfaceC0139Bi0) objQ, c7639sQ, 0);
            interfaceC3170bi3 = interfaceC3170bi2;
            z4 = z3;
            c1703Qj3 = c1703Qj2;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7323rE(z, c2552Yn2, interfaceC3170bi3, z4, ln1, c1703Qj3, i, 2);
        }
    }
}
