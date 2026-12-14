package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: l82, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5693l82 {
    public static final float a = 110;

    public static final void a(List list, InterfaceC0139Bi0 interfaceC0139Bi0, TW0 tw0, C2045Tr c2045Tr, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(388878298);
        float f = 20;
        Zg3.a(d.d(C2527Yh1.b, 1.0f), null, new C2175Ux1(f, 4, f, 24), false, null, null, null, false, new C5670l4(list, c2045Tr, tw0, interfaceC0139Bi0, 26), c7639sQ, 6, 250);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8((Object) list, (Object) interfaceC0139Bi0, (InterfaceC0035Ai0) tw0, (InterfaceC0347Di0) c2045Tr, i, 15);
        }
    }

    public static final void b(String str, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        long jD;
        long jE;
        c7639sQ.d0(-109082216);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 28;
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(d.d(c2527Yh1, 1.0f), f, f);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i3 = c7639sQ.P;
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            String strJ = AbstractC5952m63.j(R.string.settings_core_search_no_results, new Object[]{AbstractC5868ln2.s0(str).toString()}, c7639sQ);
            ZA2 za2G = AbstractC6647oh3.g() ? C8289uq0.G(17.0f, C1794Rg0.X, 0.0f) : C6536oI.N();
            if (AbstractC6647oh3.g()) {
                jD = AbstractC8407vH.d();
            } else {
                C4506gi.a.a();
                jD = C4506gi.c().p;
            }
            DA2.b(strJ, null, jD, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2G, c7639sQ, 0, 0, 65530);
            String strD = PU1.d(c2527Yh1, 6, c7639sQ, R.string.settings_core_search_no_results_hint, c7639sQ);
            ZA2 za2G2 = AbstractC6647oh3.g() ? C8289uq0.G(13.0f, C1794Rg0.V, 0.0f) : C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            if (AbstractC6647oh3.g()) {
                jE = AbstractC8407vH.e();
            } else {
                C4506gi.a.a();
                jE = C4506gi.c().q;
            }
            DA2.b(strD, null, jE, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2G2, c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 18));
            IH.c(interfaceC0035Ai0, null, false, null, null, null, null, null, null, AbstractC7100qP.h, c7639sQ, ((i2 >> 3) & 14) | 805306368, 510);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new MY0(str, interfaceC0035Ai0, i, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x008b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:47:0x010b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0119  */
    /* JADX WARN: Code duplicated, block: B:52:0x012b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0131  */
    /* JADX WARN: Code duplicated, block: B:57:0x015b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0166  */
    /* JADX WARN: Code duplicated, block: B:62:0x0177  */
    /* JADX WARN: Code duplicated, block: B:64:0x017d  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public static final void c(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        C2527Yh1 c2527Yh1;
        InterfaceC3170bi1 interfaceC3170bi3;
        String strI;
        float f;
        QW1 qw1B;
        InterfaceC3170bi1 interfaceC3170bi1B;
        C3118bX1 c3118bX1B;
        int i4;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        MP mp;
        long jE;
        ZA2 za2B0;
        long jE2;
        InterfaceC3170bi1 interfaceC3170bi4;
        BO1 bo1V;
        c7639sQ.d0(1573541953);
        if ((i & 14) == 0) {
            i3 = i | (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 112) == 0) {
                interfaceC3170bi2 = interfaceC3170bi1;
                i3 |= c7639sQ.g(interfaceC3170bi2) ? 32 : 16;
            }
            if ((i3 & 91) == 18 || !c7639sQ.F()) {
                c2527Yh1 = C2527Yh1.b;
                if (i5 != 0) {
                    interfaceC3170bi3 = c2527Yh1;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                strI = AbstractC5952m63.i(R.string.settings_core_search_hint, c7639sQ);
                if (AbstractC6647oh3.g()) {
                    f = 18;
                } else {
                    C4506gi.a.a();
                    f = 20 * C4506gi.b().P;
                }
                qw1B = RW1.b(f);
                InterfaceC3170bi1 interfaceC3170bi1H = d.h(d.d(interfaceC3170bi3, 1.0f), 50, 0.0f, 2);
                if (AbstractC6647oh3.g()) {
                    interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.T, 18);
                } else {
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    InterfaceC3170bi1 interfaceC3170bi1B2 = androidx.compose.foundation.a.b(c2527Yh1, C4506gi.c().i, qw1B);
                    c4506gi.a();
                    interfaceC3170bi1B = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B2, qw1B);
                }
                InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.e(interfaceC3170bi1H.k(interfaceC3170bi1B), false, strI, new C6058mW1(0), interfaceC0035Ai0, 1), 16, 12);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i4 = c7639sQ.P;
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
                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                C6986pz0 c6986pz0B = Dh3.b();
                if (AbstractC6647oh3.g()) {
                    jE = AbstractC8407vH.e();
                } else {
                    C4506gi.a.a();
                    jE = C4506gi.c().q;
                }
                AbstractC3760dw0.a(c6986pz0B, null, d.l(c2527Yh1, 20), jE, c7639sQ, 432, 0);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 10));
                if (AbstractC6647oh3.g()) {
                    za2B0 = C8289uq0.G(15.0f, C1794Rg0.V, 0.0f);
                } else {
                    za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                }
                ZA2 za2 = za2B0;
                if (AbstractC6647oh3.g()) {
                    jE2 = AbstractC8407vH.e();
                } else {
                    C4506gi.a.a();
                    jE2 = C4506gi.c().q;
                }
                DA2.b(strI, null, jE2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2, c7639sQ, 0, 3120, 55290);
                c7639sQ.r(true);
                interfaceC3170bi4 = interfaceC3170bi3;
            } else {
                c7639sQ.V();
                interfaceC3170bi4 = interfaceC3170bi2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C1202Lo(interfaceC0035Ai0, interfaceC3170bi4, i, i2, 6);
            }
        }
        i3 |= 48;
        interfaceC3170bi2 = interfaceC3170bi1;
        if ((i3 & 91) == 18) {
            c2527Yh1 = C2527Yh1.b;
            if (i5 != 0) {
                interfaceC3170bi3 = c2527Yh1;
            } else {
                interfaceC3170bi3 = interfaceC3170bi2;
            }
            strI = AbstractC5952m63.i(R.string.settings_core_search_hint, c7639sQ);
            if (AbstractC6647oh3.g()) {
                f = 18;
            } else {
                C4506gi.a.a();
                f = 20 * C4506gi.b().P;
            }
            qw1B = RW1.b(f);
            InterfaceC3170bi1 interfaceC3170bi1H2 = d.h(d.d(interfaceC3170bi3, 1.0f), 50, 0.0f, 2);
            if (AbstractC6647oh3.g()) {
                interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.T, 18);
            } else {
                C4506gi c4506gi2 = C4506gi.a;
                c4506gi2.a();
                InterfaceC3170bi1 interfaceC3170bi1B3 = androidx.compose.foundation.a.b(c2527Yh1, C4506gi.c().i, qw1B);
                c4506gi2.a();
                interfaceC3170bi1B = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B3, qw1B);
            }
            InterfaceC3170bi1 interfaceC3170bi1N2 = a.n(androidx.compose.foundation.a.e(interfaceC3170bi1H2.k(interfaceC3170bi1B), false, strI, new C6058mW1(0), interfaceC0035Ai0, 1), 16, 12);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            i4 = c7639sQ.P;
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
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            } else {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            C6986pz0 c6986pz0B2 = Dh3.b();
            if (AbstractC6647oh3.g()) {
                jE = AbstractC8407vH.e();
            } else {
                C4506gi.a.a();
                jE = C4506gi.c().q;
            }
            AbstractC3760dw0.a(c6986pz0B2, null, d.l(c2527Yh1, 20), jE, c7639sQ, 432, 0);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 10));
            if (AbstractC6647oh3.g()) {
                za2B0 = C8289uq0.G(15.0f, C1794Rg0.V, 0.0f);
            } else {
                za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            }
            ZA2 za3 = za2B0;
            if (AbstractC6647oh3.g()) {
                jE2 = AbstractC8407vH.e();
            } else {
                C4506gi.a.a();
                jE2 = C4506gi.c().q;
            }
            DA2.b(strI, null, jE2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za3, c7639sQ, 0, 3120, 55290);
            c7639sQ.r(true);
            interfaceC3170bi4 = interfaceC3170bi3;
        } else {
            c2527Yh1 = C2527Yh1.b;
            if (i5 != 0) {
                interfaceC3170bi3 = c2527Yh1;
            } else {
                interfaceC3170bi3 = interfaceC3170bi2;
            }
            strI = AbstractC5952m63.i(R.string.settings_core_search_hint, c7639sQ);
            if (AbstractC6647oh3.g()) {
                f = 18;
            } else {
                C4506gi.a.a();
                f = 20 * C4506gi.b().P;
            }
            qw1B = RW1.b(f);
            InterfaceC3170bi1 interfaceC3170bi1H3 = d.h(d.d(interfaceC3170bi3, 1.0f), 50, 0.0f, 2);
            if (AbstractC6647oh3.g()) {
                interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.T, 18);
            } else {
                C4506gi c4506gi3 = C4506gi.a;
                c4506gi3.a();
                InterfaceC3170bi1 interfaceC3170bi1B4 = androidx.compose.foundation.a.b(c2527Yh1, C4506gi.c().i, qw1B);
                c4506gi3.a();
                interfaceC3170bi1B = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B4, qw1B);
            }
            InterfaceC3170bi1 interfaceC3170bi1N3 = a.n(androidx.compose.foundation.a.e(interfaceC3170bi1H3.k(interfaceC3170bi1B), false, strI, new C6058mW1(0), interfaceC0035Ai0, 1), 16, 12);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            i4 = c7639sQ.P;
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
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            } else {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            C6986pz0 c6986pz0B3 = Dh3.b();
            if (AbstractC6647oh3.g()) {
                jE = AbstractC8407vH.e();
            } else {
                C4506gi.a.a();
                jE = C4506gi.c().q;
            }
            AbstractC3760dw0.a(c6986pz0B3, null, d.l(c2527Yh1, 20), jE, c7639sQ, 432, 0);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 10));
            if (AbstractC6647oh3.g()) {
                za2B0 = C8289uq0.G(15.0f, C1794Rg0.V, 0.0f);
            } else {
                za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            }
            ZA2 za4 = za2B0;
            if (AbstractC6647oh3.g()) {
                jE2 = AbstractC8407vH.e();
            } else {
                C4506gi.a.a();
                jE2 = C4506gi.c().q;
            }
            DA2.b(strI, null, jE2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za4, c7639sQ, 0, 3120, 55290);
            c7639sQ.r(true);
            interfaceC3170bi4 = interfaceC3170bi3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1202Lo(interfaceC0035Ai0, interfaceC3170bi4, i, i2, 6);
        }
    }

    public static final void d(boolean z, OZ0 oz0, OZ0 oz1, C7639sQ c7639sQ, int i) {
        int i2;
        JN jnM;
        boolean z2;
        boolean z3;
        C7639sQ c7639sQ2;
        boolean z4;
        c7639sQ.d0(663774075);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(oz0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(oz1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, K52.S, c7639sQ, 3080, 6);
            InterfaceC6123mk1 interfaceC6123mk1B = T03.b(L12.c, c7639sQ);
            c7639sQ.b0(1639259269);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = R03.d(0);
                c7639sQ.l0(objQ2);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objQ2;
            Object objI = AbstractC9355yo2.i(1639260999, c7639sQ, false);
            Q50 q50 = Q50.O;
            H53 h53 = H53.Y;
            if (objI == c6536oI) {
                objI = T03.h(q50, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1639263744, c7639sQ, false);
            R50 r50 = R50.O;
            if (objI2 == c6536oI) {
                objI2 = T03.h(r50, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(1639266343, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(r50, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(1639269114, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(q50, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1B2 = T03.b(WM0.w.v(context).p, c7639sQ);
            c7639sQ.b0(1639274465);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                objQ3 = new C0335Df0();
                c7639sQ.l0(objQ3);
            }
            C0335Df0 c0335Df0 = (C0335Df0) objQ3;
            c7639sQ.r(false);
            InterfaceC0141Bi2 interfaceC0141Bi2 = (InterfaceC0141Bi2) c7639sQ.l(CQ.n);
            A03.e(c7639sQ, new X72(context, null), Integer.valueOf(c8322uy1.h()));
            UG2 ug2 = UG2.a;
            A03.e(c7639sQ, new Z72(null, interfaceC6123mk5, context), ug2);
            InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
            C3639dU c3639dU = (C3639dU) wu;
            A03.a(interfaceC6289nN0, new Q2(interfaceC6289nN0, c3639dU, context, interfaceC6123mk3, interfaceC6123mk4, 13), c7639sQ);
            c7639sQ.b0(1639305679);
            boolean zG = c7639sQ.g(interfaceC0141Bi2);
            Object objQ4 = c7639sQ.Q();
            if (zG || objQ4 == c6536oI) {
                objQ4 = new C3017b82(interfaceC0141Bi2, c0335Df0, null);
                c7639sQ.l0(objQ4);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ4, ug2);
            H12 h12 = (H12) interfaceC6123mk1B.getValue();
            G12 g12 = h12 instanceof G12 ? (G12) h12 : null;
            Z52 z52 = g12 != null ? g12.a : null;
            A03.f((String) interfaceC6123mk1.getValue(), z52, new C3552d82(z52, interfaceC6123mk1, interfaceC6123mk2, null), c7639sQ);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            FillElement fillElement = d.c;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            Z52 z53 = z52;
            C8427vM c8427vM = new C8427vM(C4506gi.c().f);
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1H = Dg3.h(androidx.compose.foundation.a.a(fillElement, C0675Gm0.d0(AbstractC6820pM.i(c8427vM, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6));
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1H);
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
            String str = (String) interfaceC6123mk1.getValue();
            c7639sQ.b0(-463952379);
            if (((String) interfaceC6123mk1.getValue()).length() == 0) {
                z2 = false;
                jnM = null;
            } else {
                jnM = ZF2.m(1293365879, c7639sQ, new GA1(3, interfaceC6123mk1, c0335Df0));
                z2 = false;
            }
            c7639sQ.r(z2);
            C9476zG0 c9476zG0 = new C9476zG0(0, null, 0, 3, 119);
            C8940xG0 c8940xG0 = new C8940xG0(null, null, new Q2(interfaceC0141Bi2, c3639dU, interfaceC6123mk1, context, interfaceC6123mk5, 14), null, 47);
            C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ);
            float f = 20;
            float f2 = 10;
            InterfaceC3170bi1 interfaceC3170bi1A = androidx.compose.ui.focus.a.a(a.n(d.d(c2527Yh1, 1.0f), f, f2), c0335Df0);
            c7639sQ.b0(-463962495);
            boolean zG2 = c7639sQ.g(interfaceC6123mk1);
            Object objQ5 = c7639sQ.Q();
            if (zG2 || objQ5 == c6536oI) {
                objQ5 = new C4187fX0(interfaceC6123mk1, 29);
                c7639sQ.l0(objQ5);
            }
            c7639sQ.r(false);
            IH.i(str, (InterfaceC0139Bi0) objQ5, interfaceC3170bi1A, false, false, null, null, AbstractC7100qP.b, AbstractC7100qP.c, jnM, null, null, null, false, null, c9476zG0, c8940xG0, true, 0, 0, null, c1041Jz2N, c7639sQ, 113246208, 12779520, 0, 1866872);
            if (((H12) interfaceC6123mk1B.getValue()) instanceof F12) {
                c7639sQ.b0(-463925120);
                e(AbstractC5952m63.i(R.string.settings_core_search_failed, c7639sQ), ZF2.m(-1445841174, c7639sQ, new C3384cX0(1, c8322uy1)), c7639sQ, 48);
                c7639sQ.r(false);
            } else {
                if (z53 == null) {
                    c7639sQ.b0(-463918172);
                    e(AbstractC5952m63.i(R.string.settings_core_search_loading, c7639sQ), AbstractC7100qP.e, c7639sQ, 48);
                    c7639sQ.r(false);
                } else {
                    if (AbstractC8011tn2.o((String) interfaceC6123mk1.getValue())) {
                        c7639sQ.b0(-463914863);
                        List list = (List) interfaceC6123mk5.getValue();
                        c7639sQ.b0(-463912815);
                        boolean zG3 = c7639sQ.g(interfaceC6123mk1);
                        Object objQ6 = c7639sQ.Q();
                        if (zG3 || objQ6 == c6536oI) {
                            objQ6 = new C3819e82(interfaceC6123mk1, 0);
                            c7639sQ.l0(objQ6);
                        }
                        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ6;
                        c7639sQ.r(false);
                        TW0 tw0 = new TW0((Object) c3639dU, (Object) interfaceC6123mk5, context, 23);
                        C2045Tr c2045Tr = new C2045Tr(interfaceC0141Bi2, oz0, c3639dU, interfaceC6123mk1, context, interfaceC6123mk5, 8);
                        z3 = true;
                        a(list, interfaceC0139Bi0, tw0, c2045Tr, c7639sQ, 8);
                        c7639sQ.r(false);
                    } else {
                        z3 = true;
                        if (((List) interfaceC6123mk2.getValue()).isEmpty()) {
                            c7639sQ.b0(-463905365);
                            String str2 = (String) interfaceC6123mk1.getValue();
                            c7639sQ.b0(-463904745);
                            boolean zG4 = ((i3 & 896) == 256) | c7639sQ.g(interfaceC6123mk1);
                            Object objQ7 = c7639sQ.Q();
                            if (zG4 || objQ7 == c6536oI) {
                                objQ7 = new C1250Ma0(oz1, interfaceC6123mk1, 5);
                                c7639sQ.l0(objQ7);
                            }
                            c7639sQ.r(false);
                            b(str2, (InterfaceC0035Ai0) objQ7, c7639sQ, 0);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(-463901424);
                            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                            if (1.0f <= 0.0d) {
                                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                            }
                            c7639sQ2 = c7639sQ;
                            Zg3.a(interfaceC3170bi1D.k(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true)), null, new C2175Ux1(f, 4, f, 24), false, AbstractC8255ui.g(AbstractC6647oh3.g() ? f2 : 8), null, null, false, new C4623h82(interfaceC6123mk2, z, interfaceC6123mk1B2, interfaceC6123mk1, interfaceC6123mk3, interfaceC6123mk4, c3639dU, context, interfaceC0141Bi2, oz0, interfaceC6123mk5, oz1), c7639sQ, 0, 234);
                            c7639sQ2.r(false);
                            z4 = true;
                        }
                    }
                    c7639sQ2 = c7639sQ;
                    z4 = z3;
                }
                c7639sQ2.r(z4);
            }
            z4 = true;
            c7639sQ2 = c7639sQ;
            c7639sQ2.r(z4);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new BR(z, oz0, oz1, i, 8);
        }
    }

    public static final void e(String str, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        long jE;
        JN jn2 = jn;
        c7639sQ.d0(-1140642028);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(jn2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(d.d(c2527Yh1, 1.0f), 28, 32);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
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
            ZA2 za2G = AbstractC6647oh3.g() ? C8289uq0.G(13.0f, C1794Rg0.V, 0.0f) : C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            if (AbstractC6647oh3.g()) {
                jE = AbstractC8407vH.e();
            } else {
                C4506gi.a.a();
                jE = C4506gi.c().q;
            }
            DA2.b(str, null, jE, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2G, c7639sQ, i3 & 14, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 16));
            jn2 = jn;
            AbstractC1258Mc0.l((i3 >> 3) & 14, jn2, c7639sQ, true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1395Nk1(str, jn2, i, 7);
        }
    }

    public static final void f(int i, C7639sQ c7639sQ, String str) {
        int i2;
        long jE;
        c7639sQ.d0(50787452);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String upperCase = str.toUpperCase(Locale.ROOT);
            ZA2 za2G = AbstractC6647oh3.g() ? C8289uq0.G(13.0f, C1794Rg0.W, 0.0f) : C6536oI.P();
            if (AbstractC6647oh3.g()) {
                jE = AbstractC8407vH.e();
            } else {
                C4506gi.a.a();
                jE = C4506gi.c().q;
            }
            DA2.b(upperCase, a.q(C2527Yh1.b, 4, 8, 0.0f, 10, 4), jE, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2G, c7639sQ, 48, 0, 65528);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7005q3(str, i, 11);
        }
    }

    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v43 */
    public static final void g(H52 h52, String str, String str2, boolean z, Boolean bool, Q2 q2, FR fr, C7639sQ c7639sQ, int i) {
        long jA;
        float f;
        InterfaceC3170bi1 interfaceC3170bi1B;
        MP mp;
        MP mp2;
        boolean z2;
        C2527Yh1 c2527Yh1;
        int i2;
        MP mp3;
        ?? r5;
        float f2;
        Object nu1;
        char c;
        C0950Jd c0950JdG;
        long jD;
        String strQ;
        float f3;
        ZA2 za2B0;
        long jE;
        C2527Yh1 c2527Yh2;
        boolean z3;
        long jE2;
        long jB;
        c7639sQ.d0(859232979);
        String strI = AbstractC5952m63.i(h52.c, c7639sQ);
        if (AbstractC6647oh3.g()) {
            jA = AbstractC8407vH.a();
        } else {
            C4506gi.a.a();
            jA = C4506gi.c().k;
        }
        long j = jA;
        if (AbstractC6647oh3.g()) {
            f = 22;
        } else {
            C4506gi.a.a();
            f = 14 * C4506gi.b().P;
        }
        QW1 qw1B = RW1.b(f);
        C2527Yh1 c2527Yh3 = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh3, 1.0f);
        if (AbstractC6647oh3.g()) {
            interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh3, KH.R, 22);
        } else {
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B2 = androidx.compose.foundation.a.b(c2527Yh3, C4506gi.c().h, qw1B);
            c4506gi.a();
            interfaceC3170bi1B = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B2, qw1B);
        }
        float f4 = 14;
        float f5 = 12;
        InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.e(interfaceC3170bi1D.k(interfaceC3170bi1B), false, null, null, fr, 7), f4, f5);
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
        int i3 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
        MP mp4 = C4962iQ.f;
        Ve3.g(c7639sQ, mp4, c3118bX1B);
        MP mp5 = C4962iQ.e;
        Ve3.g(c7639sQ, mp5, ab1N);
        MP mp6 = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
            AbstractC6494o8.n(i3, c7639sQ, i3, mp6);
        }
        MP mp7 = C4962iQ.d;
        Ve3.g(c7639sQ, mp7, interfaceC3170bi1C);
        boolean zG = AbstractC6647oh3.g();
        N12 n12 = h52.h;
        if (zG) {
            c7639sQ.b0(334760427);
            mp = mp5;
            mp2 = mp6;
            z2 = z4;
            c2527Yh1 = c2527Yh3;
            ZH.c(h(n12), 38, f4, false, false, 19, c7639sQ, 197040, 24);
            i2 = 0;
            c7639sQ.r(false);
            f2 = f5;
            mp3 = mp4;
            r5 = 1;
        } else {
            mp = mp5;
            mp2 = mp6;
            z2 = z4;
            c2527Yh1 = c2527Yh3;
            i2 = 0;
            c7639sQ.b0(334763003);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 36);
            C4506gi.a.a();
            InterfaceC3170bi1 interfaceC3170bi1B3 = androidx.compose.foundation.a.b(interfaceC3170bi1L, C4506gi.c().i, RW1.b(AbstractC7156qc1.c));
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i4 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B3);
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
            Ve3.g(c7639sQ, mp4, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp2);
            }
            Ve3.g(c7639sQ, mp7, interfaceC3170bi1C2);
            mp3 = mp4;
            AbstractC3760dw0.a(h(n12), null, d.l(c2527Yh1, 18), j, c7639sQ, 432, 0);
            r5 = 1;
            c7639sQ.r(true);
            c7639sQ.r(false);
            f2 = f5;
        }
        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f2));
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), r5);
        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, i2);
        int i5 = c7639sQ.P;
        AB1 ab1N3 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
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
        Ve3.g(c7639sQ, mp3, mmA);
        Ve3.g(c7639sQ, mp, ab1N3);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
            AbstractC6494o8.n(i5, c7639sQ, i5, mp2);
        }
        Ve3.g(c7639sQ, mp7, interfaceC3170bi1C3);
        try {
            HashSet hashSet = Z52.h;
            L12 l12 = L12.a;
            try {
                nu1 = AbstractC3439ci3.d(strI, str, (D12) L12.e.getValue());
            } catch (Throwable th) {
                th = th;
                nu1 = new NU1(th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Object obj = Q50.O;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        List<ZB0> list = (List) nu1;
        if (list.isEmpty()) {
            c = 6;
            c0950JdG = new C0950Jd(6, strI, null);
        } else {
            c = 6;
            C0742Hd c0742Hd = new C0742Hd();
            c0742Hd.c(strI);
            for (ZB0 zb0 : list) {
                int i6 = zb0.P + r5;
                int length = strI.length();
                if (i6 > length) {
                    i6 = length;
                }
                int i7 = zb0.O;
                if (i7 >= 0 && i7 < i6) {
                    c0742Hd.a(new C7192qj2(j, 0L, C1794Rg0.X, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530), i7, i6);
                }
            }
            c0950JdG = c0742Hd.g();
        }
        C0950Jd c0950Jd = c0950JdG;
        ZA2 za2G = AbstractC6647oh3.g() ? C8289uq0.G(16.0f, C1794Rg0.X, 0.0f) : C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
        if (AbstractC6647oh3.g()) {
            jD = AbstractC8407vH.d();
        } else {
            C4506gi.a.a();
            jD = C4506gi.c().p;
        }
        DA2.c(c0950Jd, null, jD, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, null, za2G, c7639sQ, 0, 3120, 120826);
        c7639sQ.b0(2018387247);
        String str3 = " " + AbstractC5952m63.i(R.string.settings_core_search_crumb_sep, c7639sQ) + " ";
        c7639sQ.b0(-56645616);
        C2527Yh1 c2527Yh4 = c2527Yh1;
        if (h52.b == 4) {
            strQ = AbstractC5952m63.i(R.string.settings_core_search_crumb_phone, c7639sQ);
            c7639sQ.r(false);
            c7639sQ.r(false);
        } else {
            c7639sQ.r(false);
            c7639sQ.b0(-56641296);
            ArrayList arrayListB = O52.b(h52);
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListB, 10));
            Iterator it = arrayListB.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC5952m63.i(((H52) it.next()).c, c7639sQ));
            }
            c7639sQ.r(false);
            strQ = AbstractC6552oM.Q(arrayList.isEmpty() ? Collections.singletonList(AbstractC5952m63.i(R.string.settings_core_search_crumb_menu, c7639sQ)) : arrayList, str3, null, null, null, 62);
            c7639sQ.r(false);
        }
        if (AbstractC6647oh3.g()) {
            f3 = 0.0f;
            za2B0 = C8289uq0.G(13.0f, C1794Rg0.V, 0.0f);
        } else {
            f3 = 0.0f;
            za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
        }
        ZA2 za2 = za2B0;
        if (AbstractC6647oh3.g()) {
            jE = AbstractC8407vH.e();
        } else {
            C4506gi.a.a();
            jE = C4506gi.c().q;
        }
        float f6 = f3;
        DA2.b(strQ, a.q(c2527Yh4, 0.0f, 2, 0.0f, 0.0f, 13), jE, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2, c7639sQ, 48, 3120, 55288);
        c7639sQ.r(true);
        c7639sQ.b0(334795904);
        if (z) {
            c2527Yh2 = c2527Yh4;
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, 8));
            C6986pz0 c6986pz0D = AbstractC3707di3.d();
            String strI2 = AbstractC5952m63.i(R.string.settings_core_search_locked, c7639sQ);
            if (AbstractC6647oh3.g()) {
                jB = AbstractC8407vH.b();
            } else {
                C4506gi.a.a();
                jB = C4506gi.c().k;
            }
            AbstractC3760dw0.a(c6986pz0D, strI2, d.l(c2527Yh2, 18), jB, c7639sQ, 384, 0);
        } else {
            c2527Yh2 = c2527Yh4;
        }
        c7639sQ.r(false);
        if (bool != null) {
            c7639sQ.b0(1789096887);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, 10));
            IH.h(bool.booleanValue(), q2, null, null, false, null, null, c7639sQ, (i >> 12) & 126, 124);
            c7639sQ.r(false);
            z3 = true;
        } else {
            if (str2 == null || z) {
                c7639sQ.b0(1789654515);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(1789264349);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, 8));
                ZA2 za2G2 = AbstractC6647oh3.g() ? C8289uq0.G(13.0f, C1794Rg0.V, f6) : C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, f6);
                if (AbstractC6647oh3.g()) {
                    jE2 = AbstractC8407vH.e();
                } else {
                    C4506gi.a.a();
                    jE2 = C4506gi.c().q;
                }
                DA2.b(str2, d.q(c2527Yh2, a), jE2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2G2, c7639sQ, ((i >> 6) & 14) | 48, 3120, 55288);
                c7639sQ.r(false);
            }
            z3 = true;
        }
        c7639sQ.r(z3);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7426rd(h52, str, str2, z, bool, q2, fr, i);
        }
    }

    public static final C6986pz0 h(N12 n12) {
        switch (n12.ordinal()) {
            case 0:
                return AbstractC6726p03.n0();
            case 1:
                return AbstractC6726p03.d0();
            case 2:
                return AbstractC6086mc3.p();
            case 3:
                return Hf3.a();
            case 4:
                return AbstractC3707di3.d();
            case 5:
                return Ze3.b();
            case 6:
                return AbstractC6726p03.u0();
            case 7:
                return AbstractC6726p03.E();
            case 8:
                return AbstractC6726p03.m();
            case 9:
                return AbstractC6726p03.o0();
            case 10:
                return AbstractC6726p03.x();
            case 11:
                return AbstractC6726p03.i();
            case 12:
                return AbstractC6726p03.f();
            case TYPE_UINT32_VALUE:
                return AbstractC6726p03.Q();
            case TYPE_ENUM_VALUE:
                return AbstractC6726p03.g0();
            case TYPE_SFIXED32_VALUE:
                return AbstractC3409cc3.c();
            case 16:
                return N73.b();
            case TYPE_SINT32_VALUE:
                return AbstractC3409cc3.c();
            case TYPE_SINT64_VALUE:
                return P53.a();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Gh3.a();
            case 20:
                return AbstractC6726p03.H();
            case 21:
                return AbstractC6726p03.A();
            case 22:
                return AbstractC6726p03.y0();
            case 23:
                return AbstractC3707di3.d();
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Gh3.a();
            case 25:
                return AbstractC3429cg3.a();
            case 26:
                return Jg3.f();
            case 27:
                return AbstractC6726p03.L();
            case 28:
                return AbstractC6726p03.R();
            case 29:
                return Z03.c();
            case 30:
                return AbstractC9301yc3.g();
            case 31:
                return AbstractC9301yc3.g();
            case 32:
                return AbstractC6726p03.U();
            case 33:
                return AbstractC6726p03.T();
            case 34:
                return AbstractC6726p03.K();
            case 35:
                return AbstractC6726p03.w();
            case 36:
                return AbstractC6726p03.x0();
            case 37:
                return AbstractC6726p03.o();
            case 38:
                return AbstractC6726p03.S();
            case 39:
                return AbstractC6726p03.d();
            case 40:
                return AbstractC6726p03.l0();
            case 41:
                return AbstractC6726p03.c0();
            case 42:
                return AbstractC6726p03.c();
            case 43:
                return K53.b();
            case 44:
                return AbstractC6726p03.P();
            case 45:
                return AbstractC5030if3.e();
            case 46:
                return Jg3.f();
            case 47:
                return AbstractC6726p03.e0();
            case 48:
                return AbstractC6726p03.Y();
            case 49:
                return AbstractC6726p03.S();
            case 50:
                return AbstractC6726p03.j();
            case 51:
                return AbstractC6726p03.D();
            case 52:
                return AbstractC6726p03.f0();
            case 53:
                return AbstractC6726p03.b("update");
            case 54:
                return AbstractC6726p03.W();
            case 55:
                return AbstractC6726p03.b0();
            case 56:
                return AbstractC6726p03.y();
            case 57:
                return Hf3.a();
            default:
                throw new C6288nN();
        }
    }
}
