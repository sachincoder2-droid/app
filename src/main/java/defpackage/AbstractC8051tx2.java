package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: tx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8051tx2 {
    public static final C6172mw2 a = new C6172mw2(0, "", Q50.O);

    public static final void a(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(884008153);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1M = a.m(d.c, 20);
            MM mmA = KM.a(AbstractC8255ui.e, C8289uq0.a0, c7639sQ, 6);
            int i2 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            DA2.b("maya@termux:~ $ _", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(AbstractC8587vx2.x, AbstractC8587vx2.f, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 6, 0, 65534);
            DA2.b(PU1.d(c2527Yh1, 14, c7639sQ, R.string.toolsui_term_empty_title, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(AbstractC8587vx2.D, AbstractC8587vx2.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
            DA2.b(PU1.d(c2527Yh1, 6, c7639sQ, R.string.toolsui_term_empty_body, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(AbstractC8587vx2.E, AbstractC8587vx2.e, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i, 17);
        }
    }

    public static final void b(String str, Integer num, Long l, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z;
        c7639sQ.d0(1776317903);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(num) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(l) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strD = l != null ? AbstractC6820pM.d(l.longValue()) : null;
            if (strD == null) {
                strD = "";
            }
            if (str.equals("done")) {
                c7639sQ.b0(-1020197513);
                if (num != null && num.intValue() == 0) {
                    c7639sQ.b0(-1561340638);
                    DA2.b(AbstractC1329Mu.h("✓ ", AbstractC5952m63.j(R.string.toolsui_term_done, new Object[]{strD}, c7639sQ)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(AbstractC8587vx2.D, AbstractC8587vx2.h, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
                    z = false;
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-1561188459);
                    DA2.b(AbstractC1329Mu.h("✗ ", AbstractC5952m63.j(R.string.toolsui_term_exit, new Object[]{String.valueOf(num != null ? num.intValue() : -1), strD}, c7639sQ)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(AbstractC8587vx2.D, AbstractC8587vx2.i, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
                    z = false;
                    c7639sQ.r(false);
                }
                c7639sQ.r(z);
            } else if (str.equals("stopped")) {
                c7639sQ.b0(-1020184474);
                DA2.b(AbstractC1329Mu.h("■ ", AbstractC5952m63.j(R.string.toolsui_term_stopped, new Object[]{String.valueOf(num != null ? num.intValue() : -1)}, c7639sQ)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(AbstractC8587vx2.D, AbstractC8587vx2.j, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-1020178139);
                DA2.b(AbstractC1329Mu.h("? ", AbstractC5952m63.i(R.string.toolsui_term_lost, c7639sQ)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(AbstractC8587vx2.D, AbstractC8587vx2.e, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
                c7639sQ.r(false);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01(str, num, l, i, 23);
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:80:0x0400  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void c(C9224yK0 c9224yK0, int i, C5911ly1 c5911ly1, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i2) {
        MP mp;
        C7639sQ c7639sQ2;
        boolean z;
        BO1 bo1G;
        c7639sQ.d0(19213674);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        c7639sQ.b0(-1821740592);
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == c6536oI) {
            objQ2 = T03.h(Boolean.TRUE, H53.Y);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
        c7639sQ.r(false);
        c7639sQ.b0(-1821730559);
        int i3 = (i2 & 14) ^ 6;
        boolean z2 = (i3 > 4 && c7639sQ.g(c9224yK0)) || (i2 & 6) == 4;
        Object objQ3 = c7639sQ.Q();
        if (z2 || objQ3 == c6536oI) {
            objQ3 = new C2692Zw2(c9224yK0, interfaceC6123mk1, null);
            c7639sQ.l0(objQ3);
        }
        c7639sQ.r(false);
        A03.e(c7639sQ, (InterfaceC0555Fi0) objQ3, c9224yK0);
        Integer numValueOf = Integer.valueOf(i);
        Boolean bool = (Boolean) interfaceC6123mk1.getValue();
        bool.booleanValue();
        c7639sQ.b0(-1821722655);
        boolean z3 = ((i3 > 4 && c7639sQ.g(c9224yK0)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && c7639sQ.e(i)) || (i2 & 48) == 32);
        Object objQ4 = c7639sQ.Q();
        if (z3 || objQ4 == c6536oI) {
            objQ4 = new C2964ax2(i, c9224yK0, interfaceC6123mk1, null);
            c7639sQ.l0(objQ4);
        }
        c7639sQ.r(false);
        A03.g(numValueOf, c5911ly1, bool, (InterfaceC0555Fi0) objQ4, c7639sQ);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        FillElement fillElement = d.c;
        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
        int i4 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, fillElement);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z4 = c7639sQ.a instanceof InterfaceC5041ii;
        if (!z4) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        MP mp2 = C4962iQ.f;
        Ve3.g(c7639sQ, mp2, interfaceC2611Zc1E);
        MP mp3 = C4962iQ.e;
        Ve3.g(c7639sQ, mp3, ab1N);
        MP mp4 = C4962iQ.g;
        if (!c7639sQ.O) {
            mp = mp3;
            if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
            }
            MP mp5 = C4962iQ.d;
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
            b bVar = b.a;
            float f = 12;
            float f2 = 8;
            MP mp6 = mp;
            Zg3.a(fillElement, c9224yK0, new C2175Ux1(f, f2, f, 64), false, null, null, null, false, interfaceC0139Bi0, c7639sQ, ((i2 << 3) & 112) | 6 | ((i2 << 15) & 234881024), 248);
            c7639sQ.b0(1886657527);
            if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue() || i <= 0) {
                c7639sQ2 = c7639sQ;
                z = true;
            } else {
                float f3 = 14;
                z = true;
                InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.e(C4401gJ2.b(1, AbstractC8587vx2.c, androidx.compose.foundation.a.b(AbstractC7183qh3.a(a.q(bVar.b(c2527Yh1, C8289uq0.V), 0.0f, 0.0f, 0.0f, f3, 7), RW1.a()), AbstractC8587vx2.b, AbstractC5416k63.a), RW1.a()), false, null, null, new G80((C3639dU) wu, interfaceC6123mk1, c9224yK0, i, 2), 7), f3, f2);
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                int i5 = c7639sQ.P;
                AB1 ab1N2 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                if (!z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp2, c3118bX1B);
                Ve3.g(c7639sQ, mp6, ab1N2);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp4);
                }
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                C6986pz0 c6986pz0B = Gg3.a;
                if (c6986pz0B == null) {
                    C6450nz0 c6450nz0 = new C6450nz0("Rounded.KeyboardDoubleArrowDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i6 = ZJ2.a;
                    long j = C8427vM.b;
                    C0453Ei2 c0453Ei2 = new C0453Ei2(j);
                    C0724Gy1 c0724Gy1G = AbstractC3708dj.g(17.29f, 5.71f, 17.29f, 5.71f);
                    c0724Gy1G.d(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                    c0724Gy1G.g(12.0f, 9.58f);
                    c0724Gy1G.g(8.11f, 5.7f);
                    c0724Gy1G.d(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                    c0724Gy1G.h(0.0f, 0.0f);
                    c0724Gy1G.d(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                    c0724Gy1G.h(4.59f, 4.59f);
                    c0724Gy1G.d(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                    c0724Gy1G.h(4.59f, -4.59f);
                    c0724Gy1G.c(17.68f, 6.73f, 17.68f, 6.1f, 17.29f, 5.71f);
                    c0724Gy1G.b();
                    C6450nz0.a(c6450nz0, c0724Gy1G.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    C0453Ei2 c0453Ei3 = new C0453Ei2(j);
                    C0724Gy1 c0724Gy1G2 = AbstractC3708dj.g(17.29f, 12.3f, 17.29f, 12.3f);
                    c0724Gy1G2.d(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                    c0724Gy1G2.g(12.0f, 16.17f);
                    c0724Gy1G2.h(-3.88f, -3.88f);
                    c0724Gy1G2.d(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                    c0724Gy1G2.h(0.0f, 0.0f);
                    c0724Gy1G2.d(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                    c0724Gy1G2.h(4.59f, 4.59f);
                    c0724Gy1G2.d(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                    c0724Gy1G2.h(4.59f, -4.59f);
                    c0724Gy1G2.c(17.68f, 13.32f, 17.68f, 12.69f, 17.29f, 12.3f);
                    c0724Gy1G2.b();
                    C6450nz0.a(c6450nz0, c0724Gy1G2.O, "", c0453Ei3, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c6986pz0B = c6450nz0.b();
                    Gg3.a = c6986pz0B;
                }
                long j2 = AbstractC8587vx2.d;
                AbstractC3760dw0.a(c6986pz0B, null, d.l(c2527Yh1, 16), j2, c7639sQ, 432, 0);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 6));
                c7639sQ2 = c7639sQ;
                DA2.b(AbstractC5952m63.i(R.string.toolsui_term_jump, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(AbstractC8587vx2.C, j2, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
                c7639sQ2.r(true);
            }
            bo1G = AbstractC9355yo2.g(c7639sQ2, false, z);
            if (bo1G != null) {
                bo1G.d = new C2185Va(c9224yK0, i, c5911ly1, interfaceC0139Bi0, i2, 11);
            }
        }
        mp = mp3;
        AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
        MP mp7 = C4962iQ.d;
        Ve3.g(c7639sQ, mp7, interfaceC3170bi1C);
        b bVar2 = b.a;
        float f4 = 12;
        float f5 = 8;
        MP mp8 = mp;
        Zg3.a(fillElement, c9224yK0, new C2175Ux1(f4, f5, f4, 64), false, null, null, null, false, interfaceC0139Bi0, c7639sQ, ((i2 << 3) & 112) | 6 | ((i2 << 15) & 234881024), 248);
        c7639sQ.b0(1886657527);
        if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
            c7639sQ2 = c7639sQ;
            z = true;
        } else {
            c7639sQ2 = c7639sQ;
            z = true;
        }
        bo1G = AbstractC9355yo2.g(c7639sQ2, false, z);
        if (bo1G != null) {
            bo1G.d = new C2185Va(c9224yK0, i, c5911ly1, interfaceC0139Bi0, i2, 11);
        }
    }

    public static final void d(C6986pz0 c6986pz0, String str, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-368681720);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c6986pz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1E = androidx.compose.foundation.a.e(AbstractC7183qh3.a(d.l(c2527Yh1, 40), RW1.a), false, null, null, interfaceC0035Ai0, 7);
            c7639sQ.b0(1466953469);
            boolean z = (i2 & 112) == 32;
            Object objQ = c7639sQ.Q();
            if (z || objQ == C6300nQ.a) {
                objQ = new C7419rb2(str, 12);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1E, false, (InterfaceC0139Bi0) objQ);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 20), AbstractC8587vx2.d, c7639sQ, (i2 & 14) | 432, 0);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new FD1(c6986pz0, str, interfaceC0035Ai0, i, 1);
        }
    }

    public static final void e(ZA2 za2, C7639sQ c7639sQ, int i, int i2) {
        ZA2 za3;
        int i3;
        int i4;
        c7639sQ.d0(1543840679);
        if ((i & 14) == 0) {
            if ((i2 & 1) == 0) {
                za3 = za2;
                if (c7639sQ.g(za3)) {
                    i4 = 4;
                }
                i3 = i4 | i;
            } else {
                za3 = za2;
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            za3 = za2;
            i3 = i;
        }
        if ((i3 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i & 1) != 0 && !c7639sQ.D()) {
                c7639sQ.V();
                int i5 = i2 & 1;
            } else if ((i2 & 1) != 0) {
                za3 = AbstractC8587vx2.D;
            }
            ZA2 za4 = za3;
            c7639sQ.s();
            C9184yA0 c9184yA0C = AbstractC9048xf3.c(AbstractC9048xf3.h(0, c7639sQ, "live"), 1.0f, 0.25f, Ea3.d(Ea3.h(700, 0, AbstractC6207n40.d, 2), 2, 4), "liveDot", c7639sQ, 29112, 0);
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i6 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 9);
            c7639sQ.b0(2101721187);
            boolean zG = c7639sQ.g(c9184yA0C);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C8731wV(c9184yA0C, 8);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(androidx.compose.ui.graphics.a.a(interfaceC3170bi1L, (InterfaceC0139Bi0) objQ), RW1.a);
            long j = AbstractC8587vx2.k;
            AbstractC1837Rr.a(androidx.compose.foundation.a.b(interfaceC3170bi1A, j, AbstractC5416k63.a), c7639sQ, 0);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 6));
            DA2.b(AbstractC5952m63.i(R.string.toolsui_term_live, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(za4, j, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
            c7639sQ.r(true);
            za3 = za4;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new K90(za3, i, i2, 2);
        }
    }

    public static final void f(int i, C7639sQ c7639sQ, String str) {
        int i2;
        c7639sQ.d0(-1036486341);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            DA2.b("# ".concat(str), a.o(C2527Yh1.b, 0.0f, 2, 1), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(AbstractC8587vx2.C, AbstractC8587vx2.l, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 48, 0, 65532);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7005q3(str, i, 13);
        }
    }

    public static final void g(boolean z, C3557d92 c3557d92, C7639sQ c7639sQ, int i) {
        int i2;
        int i3 = i;
        c7639sQ.d0(1612014273);
        if ((i3 & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i3;
        } else {
            i2 = i3;
        }
        if ((i3 & 112) == 0) {
            i2 |= c7639sQ.i(c3557d92) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            i3 = i3;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.b(d.d(c2527Yh1, 1.0f), AbstractC8587vx2.b, AbstractC5416k63.a), 14, 10);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
            DA2.b(AbstractC5952m63.i(z ? R.string.toolsui_term_off_user : R.string.toolsui_term_off_server, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC8587vx2.E, c7639sQ, 0, 0, 65534);
            c7639sQ.b0(1234823400);
            if (z) {
                j(PU1.d(c2527Yh1, 8, c7639sQ, R.string.toolsui_term_turn_on, c7639sQ), AbstractC8587vx2.f, c3557d92, c7639sQ, (i2 << 3) & 896);
            }
            
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0111: INVOKE (r6v0 ?? I:??[OBJECT, ARRAY]), false VIRTUAL call: sQ.r(boolean):void A[MD:(boolean):void (m)] in method: tx2.g(boolean, d92, sQ, int):void, file: classes.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 300
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC8051tx2.g(boolean, d92, sQ, int):void");
        }

        public static final void h(String str, List list, ZA2 za2, Integer num, boolean z, Integer num2, C7639sQ c7639sQ, int i, int i2) {
            MP mp;
            MP mp2;
            C2527Yh1 c2527Yh1;
            Throwable th;
            c7639sQ.d0(-2017461289);
            Integer num3 = (i2 & 8) != 0 ? null : num;
            boolean z2 = (i2 & 16) != 0 ? false : z;
            Integer num4 = (i2 & 32) != 0 ? null : num2;
            String strQ = AbstractC6552oM.Q(list, "\n", null, null, null, 62);
            c7639sQ.b0(188209310);
            boolean zG = c7639sQ.g(strQ);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (zG || objQ == obj) {
                objQ = R03.d(z2 ? 0 : strQ.length());
                c7639sQ.l0(objQ);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objQ;
            c7639sQ.r(false);
            c7639sQ.b0(188211959);
            if (num4 == null && z2) {
                c7639sQ.b0(188213844);
                boolean zG2 = c7639sQ.g(c8322uy1) | c7639sQ.g(strQ);
                Object objQ2 = c7639sQ.Q();
                if (zG2 || objQ2 == obj) {
                    objQ2 = new C3499cx2(strQ, c8322uy1, null);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, strQ);
            }
            c7639sQ.r(false);
            List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.p0(num4 != null ? num4.intValue() : c8322uy1.h(), strQ), new char[]{'\n'}, 0, 6);
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1Q = a.q(c2527Yh2, 0.0f, 10, 0.0f, 2, 5);
            C6536oI c6536oI = AbstractC8255ui.c;
            C1206Lp c1206Lp = C8289uq0.a0;
            MM mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
            boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z3) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai0);
            } else {
                c7639sQ.o0();
            }
            MP mp3 = C4962iQ.f;
            Ve3.g(c7639sQ, mp3, mmA);
            MP mp4 = C4962iQ.e;
            Ve3.g(c7639sQ, mp4, ab1N);
            MP mp5 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp5);
            }
            MP mp6 = C4962iQ.d;
            Ve3.g(c7639sQ, mp6, interfaceC3170bi1C);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 48);
            int i4 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
            if (!z3) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp3, c3118bX1B);
            Ve3.g(c7639sQ, mp4, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp5);
            }
            Ve3.g(c7639sQ, mp6, interfaceC3170bi1C2);
            c7639sQ.b0(-107522236);
            if (num3 != null) {
                List list2 = AbstractC8587vx2.m;
                int iIntValue = num3.intValue() - 1;
                int size = list2.size();
                int i5 = iIntValue % size;
                long j = ((C8427vM) list2.get(i5 + (size & (((i5 ^ size) & ((-i5) | i5)) >> 31)))).a;
                float f = 4;
                th = null;
                mp2 = mp5;
                mp = mp4;
                DA2.b("#" + num3, a.o(androidx.compose.foundation.a.b(AbstractC7183qh3.a(c2527Yh2, RW1.b(f)), j, AbstractC5416k63.a), f, 0.0f, 2), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(za2, AbstractC8587vx2.a, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65532);
                c2527Yh1 = c2527Yh2;
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, (float) 6));
            } else {
                mp = mp4;
                mp2 = mp5;
                c2527Yh1 = c2527Yh2;
                th = null;
            }
            boolean z4 = false;
            c7639sQ.r(false);
            MM mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
            int i6 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            if (!z3) {
                AbstractC2904ai3.m();
                throw th;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp3, mmA2);
            Ve3.g(c7639sQ, mp, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp2);
            }
            Ve3.g(c7639sQ, mp6, interfaceC3170bi1C3);
            c7639sQ.b0(-1365447947);
            int i7 = 0;
            for (Object obj2 : listD0) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    AbstractC6820pM.q();
                    throw th;
                }
                String str2 = (String) obj2;
                if (i7 == 0) {
                    c7639sQ.b0(-888550927);
                    C0742Hd c0742Hd = new C0742Hd();
                    long j2 = AbstractC8587vx2.f;
                    c0742Hd.f(new C7192qj2(j2, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                    c0742Hd.c(AbstractC5868ln2.l0(str, ':', str));
                    c0742Hd.d();
                    c0742Hd.f(new C7192qj2(AbstractC8587vx2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                    c0742Hd.c(":");
                    c0742Hd.d();
                    c0742Hd.f(new C7192qj2(AbstractC8587vx2.g, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                    c0742Hd.c(AbstractC5868ln2.u0(AbstractC5868ln2.Z(AbstractC5868ln2.h0(str, ':', str), "$")).toString());
                    c0742Hd.d();
                    c0742Hd.f(new C7192qj2(j2, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                    c0742Hd.c(" $ ");
                    c0742Hd.d();
                    c0742Hd.c(str2);
                    DA2.c(c0742Hd.g(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, za2, c7639sQ, 0, (i << 15) & 29360128, 131070);
                    z4 = false;
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-888452161);
                    DA2.b("> " + str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(za2, AbstractC8587vx2.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
                    z4 = false;
                    c7639sQ.r(false);
                }
                i7 = i8;
            }
            c7639sQ.r(z4);
            c7639sQ.r(true);
            c7639sQ.r(true);
            c7639sQ.r(true);
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7159qd(str, list, za2, num3, z2, num4, i, i2);
            }
        }

        /* JADX WARN: Code duplicated, block: B:40:0x0134  */
        /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
        public static final void i(EnumC0925Iw2 enumC0925Iw2, C4838hx2 c4838hx2, C4838hx2 c4838hx3, C7639sQ c7639sQ, int i) {
            int i2;
            BO1 bo1V;
            c7639sQ.d0(1662342222);
            if ((i & 14) == 0) {
                i2 = (c7639sQ.g(enumC0925Iw2) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 112) == 0) {
                i2 |= c7639sQ.i(c4838hx2) ? 32 : 16;
            }
            if ((i & 896) == 0) {
                i2 |= c7639sQ.i(c4838hx3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            if ((i2 & 731) != 146 || !c7639sQ.F()) {
                switch (enumC0925Iw2.ordinal()) {
                    case 0:
                    case 6:
                    case 7:
                        c7639sQ.b0(-986497036);
                        j(AbstractC1329Mu.h("■ ", AbstractC5952m63.i(R.string.toolsui_term_stop, c7639sQ)), AbstractC8587vx2.i, c4838hx2, c7639sQ, (i2 << 3) & 896);
                        c7639sQ.r(false);
                        break;
                    case 1:
                    case 4:
                        c7639sQ.b0(-986513300);
                        DA2.b(AbstractC5952m63.i(R.string.toolsui_term_stopping, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC8587vx2.C, c7639sQ, 0, 0, 65534);
                        c7639sQ.r(false);
                        break;
                    case 2:
                    case 5:
                        c7639sQ.b0(-986508051);
                        DA2.b(AbstractC5952m63.i(R.string.toolsui_term_stop_sent, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC8587vx2.C, c7639sQ, 0, 0, 65534);
                        c7639sQ.r(false);
                        break;
                    case 3:
                        c7639sQ.b0(-986503473);
                        j(AbstractC5952m63.i(R.string.toolsui_term_force, c7639sQ), AbstractC8587vx2.i, c4838hx3, c7639sQ, i2 & 896);
                        c7639sQ.r(false);
                        break;
                    default:
                        c7639sQ.b0(-516545561);
                        c7639sQ.r(false);
                        break;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7259r01((Object) enumC0925Iw2, (InterfaceC0035Ai0) c4838hx2, (InterfaceC0347Di0) c4838hx3, i, 25);
                }
            }
            c7639sQ.V();
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7259r01((Object) enumC0925Iw2, (InterfaceC0035Ai0) c4838hx2, (InterfaceC0347Di0) c4838hx3, i, 25);
            }
        }

        public static final void j(String str, long j, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
            int i2;
            c7639sQ.d0(-131534894);
            if ((i & 14) == 0) {
                i2 = (c7639sQ.g(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 112) == 0) {
                i2 |= c7639sQ.f(j) ? 32 : 16;
            }
            if ((i & 896) == 0) {
                i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            int i3 = i2;
            if ((i3 & 731) == 146 && c7639sQ.F()) {
                c7639sQ.V();
            } else {
                ZA2 za2B = ZA2.b(AbstractC8587vx2.D, j, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
                float f = 6;
                InterfaceC3170bi1 interfaceC3170bi1E = androidx.compose.foundation.a.e(C4401gJ2.b(1, C8427vM.b(0.7f, j), AbstractC7183qh3.a(C2527Yh1.b, RW1.b(f)), RW1.b(f)), false, null, null, interfaceC0035Ai0, 7);
                c7639sQ.b0(1695011932);
                int i4 = i3 & 14;
                boolean z = i4 == 4;
                Object objQ = c7639sQ.Q();
                if (z || objQ == C6300nQ.a) {
                    objQ = new C7419rb2(str, 13);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                DA2.b(str, a.n(AbstractC5673l42.b(interfaceC3170bi1E, false, (InterfaceC0139Bi0) objQ), 12, 7), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B, c7639sQ, i4, 0, 65532);
            }
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new P91(str, j, interfaceC0035Ai0, i, 2);
            }
        }

        public static final void k(C6172mw2 c6172mw2, ZA2 za2, boolean z, C7639sQ c7639sQ, int i) {
            Object obj;
            long j;
            long jB;
            c7639sQ.d0(24645860);
            c7639sQ.b0(161319426);
            boolean zG = c7639sQ.g(c6172mw2);
            Object objQ = c7639sQ.Q();
            Object obj2 = C6300nQ.a;
            int i2 = 0;
            if (zG || objQ == obj2) {
                List<C6976pw2> list = c6172mw2.b;
                boolean zIsEmpty = list.isEmpty();
                String str = c6172mw2.a;
                if (zIsEmpty) {
                    objQ = new C0950Jd(6, str, null);
                    obj = obj2;
                } else {
                    C0742Hd c0742Hd = new C0742Hd();
                    c0742Hd.c(str);
                    int length = str.length();
                    for (C6976pw2 c6976pw2 : list) {
                        int i3 = AbstractC9316yf3.i(c6976pw2.a, i2, length);
                        int i4 = AbstractC9316yf3.i(c6976pw2.b, i3, length);
                        if (i4 > i3) {
                            C7244qw2 c7244qw2 = c6976pw2.c;
                            int i5 = c7244qw2.a;
                            long jB2 = i5 == 0 ? C8427vM.h : Qh3.b(i5);
                            int i6 = c7244qw2.b;
                            int i7 = length;
                            long jB3 = i6 == 0 ? C8427vM.h : Qh3.b(i6);
                            Object obj3 = obj2;
                            if (c7244qw2.g) {
                                long j2 = C8427vM.h;
                                if (C8427vM.c(jB2, j2)) {
                                    jB2 = AbstractC8587vx2.d;
                                }
                                if (C8427vM.c(jB3, j2)) {
                                    jB3 = AbstractC8587vx2.a;
                                }
                                j = jB2;
                                jB2 = jB3;
                            } else {
                                j = jB3;
                            }
                            if (c7244qw2.d) {
                                if (C8427vM.c(jB2, C8427vM.h)) {
                                    jB2 = AbstractC8587vx2.d;
                                }
                                jB = C8427vM.b(0.62f, jB2);
                            } else {
                                jB = jB2;
                            }
                            c0742Hd.a(new C7192qj2(jB, 0L, c7244qw2.c ? C1794Rg0.V : null, c7244qw2.e ? new C1378Ng0(1) : null, null, null, null, 0L, null, null, null, j, c7244qw2.f ? C0521Ez2.c : null, null, 59378), i3, i4);
                            obj2 = obj3;
                            length = i7;
                            i2 = 0;
                        }
                    }
                    obj = obj2;
                    objQ = c0742Hd.g();
                }
                c7639sQ.l0(objQ);
            } else {
                obj = obj2;
            }
            C0950Jd c0950Jd = (C0950Jd) objQ;
            c7639sQ.r(false);
            c7639sQ.b0(161320726);
            if (!z) {
                DA2.c(c0950Jd, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, true, 0, 0, null, null, za2, c7639sQ, 0, ((i << 18) & 29360128) | 384, 126974);
                c7639sQ.r(false);
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C3766dx2(c6172mw2, za2, z, i, 0);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            BA0 ba0H = AbstractC9048xf3.h(0, c7639sQ, "cursor");
            C5062in c5062in = new C5062in(6);
            c5062in.a = 1060;
            c5062in.a(0, Float.valueOf(1.0f));
            c5062in.a(529, Float.valueOf(1.0f));
            c5062in.a(530, Float.valueOf(0.0f));
            c5062in.a(1059, Float.valueOf(0.0f));
            C9184yA0 c9184yA0C = AbstractC9048xf3.c(ba0H, 1.0f, 1.0f, Ea3.d(new DG0(c5062in), 0, 6), "cursorBlink", c7639sQ, 29112, 0);
            C1309Mp c1309Mp = C8289uq0.Z;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i8 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            Object obj4 = obj;
            DA2.c(c0950Jd, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), false), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, true, 0, 0, null, null, za2, c7639sQ, 0, ((i << 18) & 29360128) | 384, 126972);
            ZA2 za2B = ZA2.b(za2, AbstractC8587vx2.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            c7639sQ.b0(1497653644);
            boolean zG2 = c7639sQ.g(c9184yA0C);
            Object objQ2 = c7639sQ.Q();
            if (zG2 || objQ2 == obj4) {
                objQ2 = new C8731wV(c9184yA0C, 9);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            DA2.b("█", androidx.compose.ui.graphics.a.a(c2527Yh1, (InterfaceC0139Bi0) objQ2), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B, c7639sQ, 6, 0, 65532);
            c7639sQ.r(true);
            BO1 bo1V2 = c7639sQ.v();
            if (bo1V2 != null) {
                bo1V2.d = new C3766dx2(c6172mw2, za2, z, i, 1);
            }
        }

        public static final void l(boolean z, EnumC4305fy1 enumC4305fy1, InterfaceC0035Ai0 interfaceC0035Ai0, C1591Ph1 c1591Ph1, C7639sQ c7639sQ, int i) {
            int i2;
            c7639sQ.d0(1176972257);
            if ((i & 14) == 0) {
                i2 = i | (c7639sQ.h(z) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i & 112) == 0) {
                i2 |= c7639sQ.g(enumC4305fy1) ? 32 : 16;
            }
            if ((i & 896) == 0) {
                i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            if ((i & 7168) == 0) {
                i2 |= c7639sQ.i(c1591Ph1) ? 2048 : 1024;
            }
            int i3 = i2;
            if ((i3 & 5851) == 1170 && c7639sQ.F()) {
                c7639sQ.V();
            } else {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                float f = 6;
                InterfaceC3170bi1 interfaceC3170bi1P = a.p(androidx.compose.foundation.a.b(d.d(c2527Yh1, 1.0f), AbstractC8587vx2.b, AbstractC5416k63.a), 14, f, f, f);
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                int i4 = c7639sQ.P;
                AB1 ab1N = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P);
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
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                C6986pz0 c6986pz0X0 = AbstractC6726p03.x0();
                long j = AbstractC8587vx2.f;
                AbstractC3760dw0.a(c6986pz0X0, null, d.l(c2527Yh1, 18), j, c7639sQ, 432, 0);
                float f2 = 8;
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f2));
                ZA2 za2B = ZA2.b(AbstractC8587vx2.D, j, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                DA2.b("maya@termux", new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B, c7639sQ, 6, 0, 65532);
                c7639sQ.b0(1319829246);
                if (z) {
                    e(null, c7639sQ, 0, 1);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f2));
                }
                c7639sQ.r(false);
                EnumC4305fy1 enumC4305fy2 = EnumC4305fy1.O;
                d(enumC4305fy1 == enumC4305fy2 ? AbstractC6726p03.M() : AbstractC6726p03.x0(), AbstractC5952m63.i(enumC4305fy1 == enumC4305fy2 ? R.string.toolsui_term_history : R.string.toolsui_term_back_live, c7639sQ), interfaceC0035Ai0, c7639sQ, i3 & 896);
                C6986pz0 c6986pz0B = X93.a;
                if (c6986pz0B == null) {
                    C6450nz0 c6450nz0 = new C6450nz0("Rounded.Fullscreen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i5 = ZJ2.a;
                    C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                    C0724Gy1 c0724Gy1C = AbstractC1329Mu.c(6.0f, 14.0f);
                    c0724Gy1C.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    c0724Gy1C.m(3.0f);
                    c0724Gy1C.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                    c0724Gy1C.f(3.0f);
                    c0724Gy1C.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    c0724Gy1C.k(-0.45f, -1.0f, -1.0f, -1.0f);
                    c0724Gy1C.g(7.0f, 17.0f);
                    c0724Gy1C.m(-2.0f);
                    c0724Gy1C.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    c0724Gy1C.b();
                    c0724Gy1C.i(6.0f, 10.0f);
                    c0724Gy1C.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    c0724Gy1C.g(7.0f, 7.0f);
                    c0724Gy1C.f(2.0f);
                    c0724Gy1C.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    c0724Gy1C.k(-0.45f, -1.0f, -1.0f, -1.0f);
                    c0724Gy1C.g(6.0f, 5.0f);
                    c0724Gy1C.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    c0724Gy1C.m(3.0f);
                    c0724Gy1C.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                    c0724Gy1C.b();
                    c0724Gy1C.i(17.0f, 17.0f);
                    c0724Gy1C.f(-2.0f);
                    c0724Gy1C.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    c0724Gy1C.k(0.45f, 1.0f, 1.0f, 1.0f);
                    c0724Gy1C.f(3.0f);
                    c0724Gy1C.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    c0724Gy1C.m(-3.0f);
                    c0724Gy1C.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    c0724Gy1C.k(-1.0f, 0.45f, -1.0f, 1.0f);
                    c0724Gy1C.m(2.0f);
                    c0724Gy1C.b();
                    c0724Gy1C.i(14.0f, 6.0f);
                    c0724Gy1C.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                    c0724Gy1C.f(2.0f);
                    c0724Gy1C.m(2.0f);
                    c0724Gy1C.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                    c0724Gy1C.k(1.0f, -0.45f, 1.0f, -1.0f);
                    c0724Gy1C.g(19.0f, 6.0f);
                    c0724Gy1C.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    c0724Gy1C.f(-3.0f);
                    c0724Gy1C.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    c0724Gy1C.b();
                    C6450nz0.a(c6450nz0, c0724Gy1C.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c6986pz0B = c6450nz0.b();
                    X93.a = c6986pz0B;
                }
                d(c6986pz0B, AbstractC5952m63.i(R.string.toolsui_term_reel, c7639sQ), c1591Ph1, c7639sQ, (i3 >> 3) & 896);
                c7639sQ.r(true);
            }
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C9173y8(z, enumC4305fy1, interfaceC0035Ai0, c1591Ph1, i, 12);
            }
        }

        /* JADX WARN: Code duplicated, block: B:44:0x0133  */
        public static final void m(List list, List list2, boolean z, C9224yK0 c9224yK0, C7639sQ c7639sQ, int i) {
            C5911ly1 c5911ly1;
            int iA;
            c7639sQ.d0(-1043045827);
            C9224yK0 c9224yK0A = AbstractC9492zK0.a(c7639sQ);
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            ZA2 za2 = z ? AbstractC8587vx2.B : AbstractC8587vx2.x;
            c7639sQ.b0(-1609388197);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = new HashMap();
                c7639sQ.l0(objQ);
            }
            HashMap map = (HashMap) objQ;
            c7639sQ.r(false);
            c7639sQ.b0(-1609386448);
            boolean zG = c7639sQ.g(list) | c7639sQ.g(list2);
            Object objQ2 = c7639sQ.Q();
            if (zG || objQ2 == c6536oI) {
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C4884i70((C1029Jw2) it.next()));
                }
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new C5150j70((C0821Hw2) it2.next()));
                }
                objQ2 = AbstractC6552oM.k0(AbstractC6552oM.c0(arrayList2, arrayList), new O92(11));
                c7639sQ.l0(objQ2);
            }
            List<AbstractC5418k70> list3 = (List) objQ2;
            c7639sQ.r(false);
            int iF = PU0.f(AbstractC7088qM.r(list, 10));
            if (iF < 16) {
                iF = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
            Iterator it3 = list.iterator();
            while (true) {
                boolean z2 = true;
                if (!it3.hasNext()) {
                    break;
                }
                C1029Jw2 c1029Jw2 = (C1029Jw2) it3.next();
                Integer numValueOf = Integer.valueOf(c1029Jw2.a);
                Object obj = map.get(numValueOf);
                Iterator it4 = it3;
                long j = c1029Jw2.g;
                Object obj2 = obj;
                if (obj == null) {
                    Long lValueOf = Long.valueOf(j);
                    map.put(numValueOf, lValueOf);
                    obj2 = lValueOf;
                }
                long jLongValue = ((Number) obj2).longValue();
                Iterator it5 = c1029Jw2.c.iterator();
                int length = 0;
                while (it5.hasNext()) {
                    length = ((String) it5.next()).length() + 1 + length;
                }
                Integer numValueOf2 = Integer.valueOf(c1029Jw2.a);
                if (jLongValue < 1500) {
                    List list4 = VO0.a;
                    if (j >= AbstractC9316yf3.f(((long) (length < 0 ? 0 : length)) * 28, 1500L)) {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                linkedHashMap.put(numValueOf2, Boolean.valueOf(z2));
                it3 = it4;
            }
            int i2 = 0;
            for (AbstractC5418k70 abstractC5418k70 : list3) {
                if (abstractC5418k70 instanceof C4884i70) {
                    C1029Jw2 c1029Jw3 = ((C4884i70) abstractC5418k70).b;
                    iA = 2;
                    if (!AbstractC2894ag3.b(linkedHashMap.get(Integer.valueOf(c1029Jw3.a)), Boolean.TRUE)) {
                        int size = c1029Jw3.m.size() + 2;
                        C6708ow2 c6708ow2 = c1029Jw3.i;
                        iA = c6708ow2.a() + size + (c6708ow2.e > 0 ? 1 : 0) + (c1029Jw3.j > 0 ? 1 : 0) + ((p(c1029Jw3) && c6708ow2.a() == 0) ? 1 : 0) + (c1029Jw3.k ? 1 : 0);
                    }
                } else {
                    if (!(abstractC5418k70 instanceof C5150j70)) {
                        throw new C6288nN();
                    }
                    iA = 1;
                }
                i2 += iA;
                c9224yK0A = c9224yK0A;
            }
            C9224yK0 c9224yK1 = c9224yK0A;
            C1029Jw2 c1029Jw4 = (C1029Jw2) AbstractC6552oM.S(list);
            if (c1029Jw4 != null) {
                C6708ow2 c6708ow3 = c1029Jw4.i;
                c5911ly1 = new C5911ly1(Integer.valueOf(c6708ow3.a()), Integer.valueOf(c6708ow3.b().length()));
            } else {
                c5911ly1 = null;
            }
            c(c9224yK1, i2, c5911ly1, new M3(list3, linkedHashMap, za2, map, z, context), c7639sQ, 0);
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C9173y8(list, list2, z, c9224yK1, i, 13);
            }
        }

        /* JADX WARN: Type inference failed for: r9v6 */
        /* JADX WARN: Type inference failed for: r9v7, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r9v9 */
        public static final void n(int i, C7639sQ c7639sQ) {
            boolean z;
            InterfaceC6123mk1 interfaceC6123mk1;
            Object obj;
            boolean z2;
            boolean z3;
            boolean z4;
            ?? r9;
            Object next;
            Object c1240Lx2;
            c7639sQ.d0(951647540);
            if (i == 0 && c7639sQ.F()) {
                c7639sQ.V();
            } else {
                Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
                InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
                c7639sQ.b0(1653153897);
                Object objQ = c7639sQ.Q();
                Object obj2 = C6300nQ.a;
                if (objQ == obj2) {
                    objQ = R03.d(0);
                    c7639sQ.l0(objQ);
                }
                C8322uy1 c8322uy1 = (C8322uy1) objQ;
                c7639sQ.r(false);
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C8823wp2.R, c7639sQ, 3080, 6);
                C8590vy1 c8590vy1 = (C8590vy1) AbstractC6374ng3.d(new Object[0], null, C8823wp2.S, c7639sQ, 3080, 6);
                C8322uy1 c8322uy2 = (C8322uy1) AbstractC6374ng3.d(new Object[0], null, C8823wp2.T, c7639sQ, 3080, 6);
                A03.a(interfaceC6289nN0, new C0317Da2(interfaceC6289nN0, context, c8322uy1, 9), c7639sQ);
                EnumC4305fy1 enumC4305fy1 = (EnumC4305fy1) interfaceC6123mk2.getValue();
                EnumC4305fy1 enumC4305fy2 = EnumC4305fy1.O;
                boolean z5 = enumC4305fy1 != enumC4305fy2;
                c7639sQ.b0(1653189055);
                boolean zG = c7639sQ.g(interfaceC6123mk2);
                Object objQ2 = c7639sQ.Q();
                if (zG || objQ2 == obj2) {
                    objQ2 = new C5372jx2(interfaceC6123mk2, 0);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                AbstractC7693sc3.a(z5, (InterfaceC0035Ai0) objQ2, c7639sQ, 0, 0);
                C5911ly1 c5911ly1Q = q(c7639sQ);
                List list = (List) c5911ly1Q.O;
                List list2 = (List) c5911ly1Q.P;
                boolean z6 = list instanceof Collection;
                if (!z6 || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        } else if (p((C1029Jw2) it.next())) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                InterfaceC6123mk1 interfaceC6123mk1F = I2.f(C2276Vw2.l, c7639sQ);
                InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(AbstractC8319ux2.c, c7639sQ);
                InterfaceC6123mk1 interfaceC6123mk1F3 = I2.f(AbstractC8319ux2.d, c7639sQ);
                InterfaceC6123mk1 interfaceC6123mk1F4 = I2.f(C0509Ew2.d, c7639sQ);
                UG2 ug2 = UG2.a;
                A03.e(c7639sQ, new C5640kx2(context, null), ug2);
                c7639sQ.b0(1653211324);
                Object objQ3 = c7639sQ.Q();
                if (objQ3 == obj2) {
                    objQ3 = T03.h(null, H53.Y);
                    c7639sQ.l0(objQ3);
                }
                InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objQ3;
                c7639sQ.r(false);
                A03.e(c7639sQ, new C6176mx2(null, interfaceC6123mk3, context), Integer.valueOf(c8322uy1.h()));
                C1033Jx2 c1033Jx2 = (C1033Jx2) interfaceC6123mk3.getValue();
                C1137Kx2 c1137Kx2 = C1137Kx2.e;
                if (c1033Jx2 != null) {
                    if (!c1033Jx2.a) {
                        c1240Lx2 = C1137Kx2.f;
                        interfaceC6123mk1 = interfaceC6123mk3;
                    } else if (c1033Jx2.f) {
                        interfaceC6123mk1 = interfaceC6123mk3;
                        c1240Lx2 = c1137Kx2;
                    } else {
                        interfaceC6123mk1 = interfaceC6123mk3;
                        c1240Lx2 = AbstractC2894ag3.b(c1033Jx2.d, Boolean.FALSE) ? new C1240Lx2(c1033Jx2.a(), c1033Jx2.b) : null;
                    }
                    obj = c1240Lx2;
                } else {
                    interfaceC6123mk1 = interfaceC6123mk3;
                    obj = null;
                }
                FillElement fillElement = d.c;
                long j = AbstractC8587vx2.a;
                GD0 gd0 = AbstractC5416k63.a;
                InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(fillElement, j, gd0);
                Object obj3 = obj;
                MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                int i2 = c7639sQ.P;
                AB1 ab1N = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
                InterfaceC5228jQ.g.getClass();
                InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
                boolean z7 = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z7) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, mmA);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                MP mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ, i2, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                if (!z6 || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = true;
                            z3 = false;
                            break;
                        } else {
                            z2 = true;
                            if (((C1029Jw2) it2.next()).d == 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                } else {
                    z3 = false;
                    z2 = true;
                }
                EnumC4305fy1 enumC4305fy3 = (EnumC4305fy1) interfaceC6123mk2.getValue();
                c7639sQ.b0(-1640716784);
                boolean zG2 = c7639sQ.g(interfaceC6123mk2);
                Object objQ4 = c7639sQ.Q();
                if (zG2 || objQ4 == obj2) {
                    objQ4 = new C5372jx2(interfaceC6123mk2, 1);
                    c7639sQ.l0(objQ4);
                }
                c7639sQ.r(false);
                boolean z8 = z2;
                l(z3, enumC4305fy3, (InterfaceC0035Ai0) objQ4, new C1591Ph1(context, interfaceC6123mk2, c8590vy1, c8322uy2, 16), c7639sQ, 0);
                c7639sQ.b0(-1640699799);
                if (((Boolean) interfaceC6123mk1F2.getValue()).booleanValue() && ((Boolean) interfaceC6123mk1F3.getValue()).booleanValue()) {
                    z4 = false;
                } else {
                    z4 = false;
                    g(((Boolean) interfaceC6123mk1F2.getValue()).booleanValue() ^ z8, new C3557d92(context, 9), c7639sQ, 0);
                }
                c7639sQ.r(z4);
                C1033Jx2 c1033Jx3 = (C1033Jx2) interfaceC6123mk1.getValue();
                c7639sQ.b0(-1640694528);
                EnumC4305fy1 enumC4305fy4 = (EnumC4305fy1) interfaceC6123mk2.getValue();
                C1413Np c1413Np = C8289uq0.O;
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                if (enumC4305fy4 == enumC4305fy2 && c1033Jx3 != null && !AbstractC2894ag3.b(obj3, c1137Kx2)) {
                    InterfaceC3170bi1 interfaceC3170bi1N = a.n(c2527Yh1, 12, 8);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
                    int i3 = c7639sQ.P;
                    AB1 ab1N2 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                    InterfaceC5228jQ.g.getClass();
                    InterfaceC0035Ai0 interfaceC0035Ai1 = C4962iQ.b;
                    if (!z7) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(interfaceC0035Ai1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp2);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                    c7639sQ.b0(-252480137);
                    Object objQ5 = c7639sQ.Q();
                    if (objQ5 == obj2) {
                        objQ5 = new C1360Nb2(5, c8322uy1);
                        c7639sQ.l0(objQ5);
                    }
                    c7639sQ.r(false);
                    Za3.d(c1033Jx3, (InterfaceC0035Ai0) objQ5, c7639sQ, 48);
                    c7639sQ.r(z8);
                }
                if (((EnumC4305fy1) AbstractC6494o8.h(c7639sQ, false, -1640686087, interfaceC6123mk2)) == enumC4305fy2 && ((Boolean) interfaceC6123mk1F.getValue()).booleanValue() && z) {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_term_cannot_read, c7639sQ), a.n(androidx.compose.foundation.a.b(d.d(c2527Yh1, 1.0f), AbstractC8587vx2.b, gd0), 14, 8), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(AbstractC8587vx2.C, AbstractC8587vx2.j, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65532);
                    r9 = 0;
                } else {
                    r9 = 0;
                }
                c7639sQ.r(r9);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, r9);
                int i4 = c7639sQ.P;
                AB1 ab1N3 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
                InterfaceC5228jQ.g.getClass();
                InterfaceC0035Ai0 interfaceC0035Ai2 = C4962iQ.b;
                if (!z7) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E2);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N3);
                MP mp3 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C3);
                int iOrdinal = ((EnumC4305fy1) interfaceC6123mk2.getValue()).ordinal();
                if (iOrdinal == 0) {
                    c7639sQ.b0(-252461499);
                    if (list.isEmpty() && list2.isEmpty()) {
                        c7639sQ.b0(-252460335);
                        a(r9, c7639sQ);
                    } else {
                        c7639sQ.b0(-252459763);
                        m(list, list2, false, null, c7639sQ, 456);
                    }
                    c7639sQ.r(r9);
                    c7639sQ.r(r9);
                } else if (iOrdinal == 1) {
                    c7639sQ.b0(-252457234);
                    C6333nY0 c6333nY0 = new C6333nY0((List) interfaceC6123mk1F4.getValue());
                    c7639sQ.b0(-252456180);
                    boolean zG3 = c7639sQ.g(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0534: ARITH (r4v12 'zG3' boolean) = (wrap boolean:0x052c: INVOKE (r58v0 'c7639sQ' sQ A[IMMUTABLE_TYPE, METHOD_ARGUMENT]), (r24v1 ?? I:java.lang.Object) VIRTUAL call: sQ.g(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) | (wrap boolean:0x0530: INVOKE (r58v0 'c7639sQ' sQ A[IMMUTABLE_TYPE, METHOD_ARGUMENT]), (r12v1 'interfaceC6123mk2' mk1) VIRTUAL call: sQ.g(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) A[DECLARE_VAR] in method: tx2.n(int, sQ):void, file: classes.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r24v1 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 1465
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC8051tx2.n(int, sQ):void");
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v2 */
                /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r2v7 */
                /* JADX WARN: Type inference failed for: r33v0, types: [sQ] */
                /* JADX WARN: Type inference failed for: r8v11 */
                /* JADX WARN: Type inference failed for: r8v3 */
                /* JADX WARN: Type inference failed for: r8v4, types: [int] */
                public static final void o(C1029Jw2 c1029Jw2, C4838hx2 c4838hx2, C4838hx2 c4838hx3, C7639sQ c7639sQ, int i) {
                    ?? r8;
                    ?? r2;
                    int i2;
                    Integer num;
                    String strC;
                    Integer numValueOf;
                    boolean z;
                    c7639sQ.d0(98527471);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    float f = 10;
                    InterfaceC3170bi1 interfaceC3170bi1Q = a.q(c2527Yh1, 0.0f, 4, 0.0f, f, 5);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                    int i3 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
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
                    boolean zP = p(c1029Jw2);
                    GD0 gd0 = AbstractC5416k63.a;
                    int i4 = c1029Jw2.d;
                    if (zP) {
                        c7639sQ.b0(-423106547);
                        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                        int i5 = c7639sQ.P;
                        AB1 ab1N2 = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                        if (i4 == 1) {
                            c7639sQ.b0(1488955919);
                            num = null;
                            e(null, c7639sQ, 0, 1);
                            c7639sQ.r(false);
                        } else {
                            num = null;
                            c7639sQ.b0(1488957037);
                            AbstractC1837Rr.a(androidx.compose.foundation.a.b(AbstractC7183qh3.a(d.l(c2527Yh1, 9), RW1.a), AbstractC8587vx2.j, gd0), c7639sQ, 0);
                            c7639sQ.r(false);
                        }
                        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
                        if (i4 == 1) {
                            c7639sQ.b0(1488964435);
                            strC = AbstractC5952m63.j(R.string.toolsui_term_running, new Object[]{AbstractC6820pM.d(c1029Jw2.g)}, c7639sQ);
                            c7639sQ.r(false);
                        } else {
                            strC = PU1.c(c7639sQ, 1488967764, R.string.toolsui_term_background, c7639sQ, false);
                        }
                        ZA2 za2 = AbstractC8587vx2.C;
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        Integer num2 = num;
                        DA2.b(strC, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, 0, 0, 65532);
                        EnumC0925Iw2 enumC0925Iw2 = c1029Jw2.h;
                        i(enumC0925Iw2, c4838hx2, c4838hx3, c7639sQ, i & 1008);
                        r2 = 1;
                        c7639sQ.r(true);
                        int iOrdinal = enumC0925Iw2.ordinal();
                        i2 = 6;
                        if (iOrdinal != 6) {
                            numValueOf = iOrdinal != 7 ? num2 : Integer.valueOf(R.string.toolsui_term_stop_failed);
                        } else {
                            numValueOf = Integer.valueOf(R.string.toolsui_term_stop_not_found);
                        }
                        if (numValueOf == null) {
                            z = false;
                        } else {
                            z = false;
                            f(0, c7639sQ, AbstractC5952m63.i(numValueOf.intValue(), c7639sQ));
                        }
                        c7639sQ.r(z);
                        r8 = z;
                    } else {
                        r8 = 0;
                        r2 = 1;
                        i2 = 6;
                        c7639sQ.b0(-422313939);
                        b(AbstractC9355yo2.o(i4).toLowerCase(Locale.ROOT), c1029Jw2.e, c1029Jw2.f, c7639sQ, 0);
                        c7639sQ.r(false);
                    }
                    AbstractC1837Rr.a(androidx.compose.foundation.a.b(d.f(AbstractC9355yo2.f(c2527Yh1, i2, c7639sQ, c2527Yh1, 1.0f), (float) r2), AbstractC8587vx2.c, gd0), c7639sQ, r8);
                    c7639sQ.r(r2);
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C7259r01((Object) c1029Jw2, (InterfaceC0035Ai0) c4838hx2, (InterfaceC0347Di0) c4838hx3, i, 24);
                    }
                }

                public static final boolean p(C1029Jw2 c1029Jw2) {
                    int i = c1029Jw2.d;
                    return i == 1 || i == 2;
                }

                public static final C5911ly1 q(C7639sQ c7639sQ) {
                    boolean z;
                    Object objG = AbstractC6494o8.g(1150285933, -866031662, c7639sQ);
                    C6536oI c6536oI = C6300nQ.a;
                    if (objG == c6536oI) {
                        Q50 q50 = Q50.O;
                        objG = T03.h(new C5911ly1(q50, q50), H53.Y);
                        c7639sQ.l0(objG);
                    }
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objG;
                    c7639sQ.r(false);
                    UG2 ug2 = UG2.a;
                    c7639sQ.b0(-866027650);
                    Object objQ = c7639sQ.Q();
                    if (objQ == c6536oI) {
                        objQ = new C7248qx2(interfaceC6123mk1, null);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    A03.e(c7639sQ, (InterfaceC0555Fi0) objQ, ug2);
                    Iterable iterable = (Iterable) ((C5911ly1) interfaceC6123mk1.getValue()).O;
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        Iterator it = iterable.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            if (p((C1029Jw2) it.next())) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    c7639sQ.b0(-866015578);
                    boolean zH = c7639sQ.h(z);
                    Object objQ2 = c7639sQ.Q();
                    if (zH || objQ2 == c6536oI) {
                        objQ2 = new C7783sx2(z, interfaceC6123mk1, null);
                        c7639sQ.l0(objQ2);
                    }
                    c7639sQ.r(false);
                    A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, boolValueOf);
                    C5911ly1 c5911ly1 = (C5911ly1) interfaceC6123mk1.getValue();
                    c7639sQ.r(false);
                    return c5911ly1;
                }
            }
