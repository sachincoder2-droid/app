package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: wY2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8746wY2 {
    public static final C2659Zo1 a = new C2659Zo1("CLOSED", 7);

    public static final void a(int i, long j, C7639sQ c7639sQ, InterfaceC0035Ai0 interfaceC0035Ai0, C6986pz0 c6986pz0, InterfaceC3170bi1 interfaceC3170bi1, String str, boolean z) {
        int i2;
        long j2;
        c7639sQ.d0(-355947560);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(c6986pz0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(str) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.h(z) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.f(j) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((374491 & i3) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (z) {
                j2 = j;
            } else {
                C4506gi.a.a();
                j2 = C4506gi.c().r;
            }
            InterfaceC2232Vl2 interfaceC2232Vl2A = AbstractC1460Oa2.a(j2, null, "tabTint", c7639sQ, 384, 10);
            c7639sQ.b0(383340880);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1.k(d.b);
            C7204qm2 c7204qm2 = AbstractC3649dW1.a;
            InterfaceC3170bi1 interfaceC3170bi1D = a.d(interfaceC3170bi1K, (C1703Qj1) objQ, AbstractC3649dW1.a(32, C8427vM.h, false), false, null, null, interfaceC0035Ai0, 28);
            MM mmA = KM.a(AbstractC8255ui.e, C8289uq0.b0, c7639sQ, 54);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
            long j3 = ((C8427vM) interfaceC2232Vl2A.getValue()).a;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            int i5 = i3 >> 3;
            AbstractC3760dw0.a(c6986pz0, str, d.l(c2527Yh1, 22), j3, c7639sQ, (i5 & 14) | 384 | (i5 & 112), 0);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 3));
            DA2.b(str, null, ((C8427vM) interfaceC2232Vl2A.getValue()).a, 0L, null, z ? C1794Rg0.U : C1794Rg0.T, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, (i3 >> 6) & 14, 0, 65498);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C01(interfaceC3170bi1, c6986pz0, str, z, j, interfaceC0035Ai0, i);
        }
    }

    public static final void b(String str, BZ0 bz0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-831971218);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(bz0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 12;
            InterfaceC3170bi1 interfaceC3170bi1O = androidx.compose.foundation.layout.a.o(AbstractC6647oh3.f(d.f(androidx.compose.foundation.layout.a.p(Dg3.i(d.d(c2527Yh1, 1.0f)), f, 6, f, 10), 68), KH.Q, 28), 8, 0.0f, 2);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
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
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            C3653dX1 c3653dX1 = C3653dX1.a;
            InterfaceC3170bi1 interfaceC3170bi1A = c3653dX1.a(true);
            C6986pz0 c6986pz0G = AbstractC9301yc3.g();
            String strI = AbstractC5952m63.i(R.string.shell_common_home, c7639sQ);
            boolean zEquals = str.equals("home");
            c7639sQ.b0(1620443684);
            int i4 = i2 & 112;
            boolean z = i4 == 32;
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (z || objQ == c6536oI) {
                objQ = new C4863i3(6, bz0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            c(0, c7639sQ, (InterfaceC0035Ai0) objQ, c6986pz0G, interfaceC3170bi1A, strI, zEquals);
            InterfaceC3170bi1 interfaceC3170bi1A2 = c3653dX1.a(true);
            C6986pz0 c6986pz0F = Jg3.f();
            String strI2 = AbstractC5952m63.i(R.string.shell_home_tab_scan, c7639sQ);
            boolean zEquals2 = str.equals("scanner");
            c7639sQ.b0(1620448775);
            boolean z2 = i4 == 32;
            Object objQ2 = c7639sQ.Q();
            if (z2 || objQ2 == c6536oI) {
                objQ2 = new C4863i3(7, bz0);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            c(0, c7639sQ, (InterfaceC0035Ai0) objQ2, c6986pz0F, interfaceC3170bi1A2, strI2, zEquals2);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 72));
            InterfaceC3170bi1 interfaceC3170bi1A3 = c3653dX1.a(true);
            C6986pz0 c6986pz0E = AbstractC5030if3.e();
            String strI3 = AbstractC5952m63.i(R.string.shell_common_memories, c7639sQ);
            boolean zEquals3 = str.equals("yaadein");
            c7639sQ.b0(1620455367);
            boolean z3 = i4 == 32;
            Object objQ3 = c7639sQ.Q();
            if (z3 || objQ3 == c6536oI) {
                objQ3 = new C4863i3(8, bz0);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            c(0, c7639sQ, (InterfaceC0035Ai0) objQ3, c6986pz0E, interfaceC3170bi1A3, strI3, zEquals3);
            InterfaceC3170bi1 interfaceC3170bi1A4 = c3653dX1.a(true);
            C6986pz0 c6986pz0M = AbstractC6726p03.m();
            String strI4 = AbstractC5952m63.i(R.string.shell_common_chat, c7639sQ);
            boolean zEquals4 = str.equals("chat");
            c7639sQ.b0(1620460388);
            boolean z4 = i4 == 32;
            Object objQ4 = c7639sQ.Q();
            if (z4 || objQ4 == c6536oI) {
                objQ4 = new C4863i3(9, bz0);
                c7639sQ.l0(objQ4);
            }
            c7639sQ.r(false);
            c(0, c7639sQ, (InterfaceC0035Ai0) objQ4, c6986pz0M, interfaceC3170bi1A4, strI4, zEquals4);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(str, bz0, i, 29);
        }
    }

    public static final void c(int i, C7639sQ c7639sQ, InterfaceC0035Ai0 interfaceC0035Ai0, C6986pz0 c6986pz0, InterfaceC3170bi1 interfaceC3170bi1, String str, boolean z) {
        int i2;
        c7639sQ.d0(2085718049);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(c6986pz0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(str) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.h(z) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 16384 : 8192;
        }
        if ((46811 & i2) == 9362 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1.k(d.b);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z2 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1F = z ? AbstractC6647oh3.f(c2527Yh1, KH.S, 18) : c2527Yh1;
            c7639sQ.b0(1446485693);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(a.d(interfaceC3170bi1F, (C1703Qj1) objQ, null, false, null, null, interfaceC0035Ai0, 28), 8, 6);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i4 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            long jE = z ? KH.S.a().d : AbstractC8407vH.e();
            int i5 = i2 >> 3;
            AbstractC3760dw0.a(c6986pz0, str, d.l(c2527Yh1, 22), jE, c7639sQ, (i5 & 14) | 384 | (i5 & 112), 0);
            DA2.b(str, null, jE, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ZA2.b(C8289uq0.G(11.5f, C1794Rg0.X, 0.3f), 0L, 0L, null, null, null, null, C3298cB2.c, null, 0, 0L, null, null, 16777087), c7639sQ, (i2 >> 6) & 14, 3456, 53242);
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new RH(interfaceC3170bi1, c6986pz0, str, z, interfaceC0035Ai0, i);
        }
    }

    public static final C3639dU d(PU pu) {
        if (pu.N(Rg3.X) == null) {
            pu = pu.H(AbstractC7981tg3.a());
        }
        return new C3639dU(pu);
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0299  */
    /* JADX WARN: Code duplicated, block: B:90:0x029b  */
    /* JADX WARN: Code duplicated, block: B:94:0x02a4  */
    public static final void e(String str, long j, BZ0 bz0, C7639sQ c7639sQ, int i) {
        int i2;
        C6536oI c6536oI;
        boolean z;
        Object objQ;
        c7639sQ.d0(817406492);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(bz0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(1595832446);
            if (AbstractC6647oh3.g()) {
                b(str, bz0, c7639sQ, ((i2 >> 3) & 112) | (i2 & 14));
                c7639sQ.r(false);
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new D01(str, j, bz0, i, 0);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1F = d.f(d.d(c2527Yh1, 1.0f), 64);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            long j2 = C4506gi.c().g;
            GD0 gd0 = AbstractC5416k63.a;
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1F, j2, gd0);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z2 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, mmA);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1F2 = d.f(d.d(c2527Yh1, 1.0f), 1);
            c4506gi.a();
            int i4 = i2;
            AbstractC1837Rr.a(a.b(interfaceC3170bi1F2, C4506gi.c().j, gd0), c7639sQ, 0);
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1D.k(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true));
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g, C8289uq0.Y, c7639sQ, 54);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K);
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, c3118bX1B);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C3653dX1 c3653dX1 = C3653dX1.a;
            InterfaceC3170bi1 interfaceC3170bi1A = c3653dX1.a(true);
            C6986pz0 c6986pz0G = AbstractC9301yc3.g();
            String strI = AbstractC5952m63.i(R.string.shell_common_home, c7639sQ);
            boolean zEquals = str.equals("home");
            c7639sQ.b0(-2071856092);
            int i6 = i4 & 896;
            boolean z3 = i6 == 256;
            Object objQ2 = c7639sQ.Q();
            C6536oI c6536oI2 = C6300nQ.a;
            if (z3 || objQ2 == c6536oI2) {
                objQ2 = new C4863i3(10, bz0);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            int i7 = (i4 << 9) & 57344;
            a(i7, j, c7639sQ, (InterfaceC0035Ai0) objQ2, c6986pz0G, interfaceC3170bi1A, strI, zEquals);
            InterfaceC3170bi1 interfaceC3170bi1A2 = c3653dX1.a(true);
            C6986pz0 c6986pz0F = Jg3.f();
            String strI2 = AbstractC5952m63.i(R.string.shell_home_tab_scan, c7639sQ);
            boolean zEquals2 = str.equals("scanner");
            c7639sQ.b0(-2071849721);
            boolean z4 = i6 == 256;
            Object objQ3 = c7639sQ.Q();
            if (z4 || objQ3 == c6536oI2) {
                objQ3 = new C4863i3(11, bz0);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            a(i7, j, c7639sQ, (InterfaceC0035Ai0) objQ3, c6986pz0F, interfaceC3170bi1A2, strI2, zEquals2);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 72));
            InterfaceC3170bi1 interfaceC3170bi1A3 = c3653dX1.a(true);
            C6986pz0 c6986pz0E = AbstractC5030if3.e();
            String strI3 = AbstractC5952m63.i(R.string.shell_common_memories, c7639sQ);
            boolean zEquals3 = str.equals("yaadein");
            c7639sQ.b0(-2071840025);
            boolean z5 = i6 == 256;
            Object objQ4 = c7639sQ.Q();
            if (z5) {
                c6536oI = c6536oI2;
            } else {
                c6536oI = c6536oI2;
                if (objQ4 == c6536oI) {
                }
                c7639sQ.r(false);
                a(i7, j, c7639sQ, (InterfaceC0035Ai0) objQ4, c6986pz0E, interfaceC3170bi1A3, strI3, zEquals3);
                InterfaceC3170bi1 interfaceC3170bi1A4 = c3653dX1.a(true);
                C6986pz0 c6986pz0M = AbstractC6726p03.m();
                String strI4 = AbstractC5952m63.i(R.string.shell_common_chat, c7639sQ);
                boolean zEquals4 = str.equals("chat");
                c7639sQ.b0(-2071833724);
                if (i6 == 256) {
                    z = true;
                } else {
                    z = false;
                }
                objQ = c7639sQ.Q();
                if (z || objQ == c6536oI) {
                    objQ = new C4863i3(13, bz0);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                a(i7, j, c7639sQ, (InterfaceC0035Ai0) objQ, c6986pz0M, interfaceC3170bi1A4, strI4, zEquals4);
                c7639sQ.r(true);
                c7639sQ.r(true);
            }
            objQ4 = new C4863i3(12, bz0);
            c7639sQ.l0(objQ4);
            c7639sQ.r(false);
            a(i7, j, c7639sQ, (InterfaceC0035Ai0) objQ4, c6986pz0E, interfaceC3170bi1A3, strI3, zEquals3);
            InterfaceC3170bi1 interfaceC3170bi1A5 = c3653dX1.a(true);
            C6986pz0 c6986pz0M2 = AbstractC6726p03.m();
            String strI5 = AbstractC5952m63.i(R.string.shell_common_chat, c7639sQ);
            boolean zEquals5 = str.equals("chat");
            c7639sQ.b0(-2071833724);
            if (i6 == 256) {
                z = true;
            } else {
                z = false;
            }
            objQ = c7639sQ.Q();
            if (z) {
                objQ = new C4863i3(13, bz0);
                c7639sQ.l0(objQ);
            } else {
                objQ = new C4863i3(13, bz0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            a(i7, j, c7639sQ, (InterfaceC0035Ai0) objQ, c6986pz0M2, interfaceC3170bi1A5, strI5, zEquals5);
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new D01(str, j, bz0, i, 1);
        }
    }

    public static final void f(WU wu, CancellationException cancellationException) {
        SD0 sd0 = (SD0) wu.i().N(Rg3.X);
        if (sd0 != null) {
            sd0.g(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + wu).toString());
        }
    }

    public static C5911ly1 g(int i) {
        if (1 > i || i >= 101) {
            return null;
        }
        int i2 = i - 1;
        int i3 = i2 / 10;
        int i4 = i2 % 10;
        if (i3 % 2 != 0) {
            i4 = 9 - i4;
        }
        return new C5911ly1(Integer.valueOf(i4), Integer.valueOf(i3));
    }

    public static final Object h(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        KZ1 kz1 = new KZ1(interfaceC4174fU, interfaceC4174fU.h());
        return Cc3.f(kz1, kz1, interfaceC0555Fi0);
    }

    public static final Object i(B22 b22, long j, InterfaceC0555Fi0 interfaceC0555Fi0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (b22.Q >= j && !b22.d()) {
                return b22;
            }
            Object obj = JQ.O.get(b22);
            C2659Zo1 c2659Zo1 = a;
            if (obj == c2659Zo1) {
                return c2659Zo1;
            }
            B22 b23 = (B22) ((JQ) obj);
            if (b23 == null) {
                b23 = (B22) interfaceC0555Fi0.j(Long.valueOf(b22.Q + 1), b22);
                do {
                    atomicReferenceFieldUpdater = JQ.O;
                    if (atomicReferenceFieldUpdater.compareAndSet(b22, null, b23)) {
                        if (b22.d()) {
                            b22.e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(b22) == null);
            }
            b22 = b23;
        }
    }

    public static final boolean j(WU wu) {
        SD0 sd0 = (SD0) wu.i().N(Rg3.X);
        if (sd0 != null) {
            return sd0.c();
        }
        return true;
    }
}
