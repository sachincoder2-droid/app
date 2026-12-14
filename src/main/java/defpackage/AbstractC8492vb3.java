package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: vb3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8492vb3 {
    public static final void a(DV0 dv0, DV0 dv1, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(-768171322);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(dv0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(dv1) ? 32 : 16;
        }
        if (((i2 | 384) & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            float f = AbstractC7156qc1.d;
            float f2 = AbstractC7156qc1.c;
            AbstractC4743hb3.b(interfaceC3170bi1D, null, null, 0L, null, 0.0f, new C2175Ux1(f, f2, f, f2), ZF2.m(800012918, c7639sQ, new I4(dv0, dv1, 1)), c7639sQ, 14155776, 62);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1(dv0, dv1, interfaceC3170bi2, i);
        }
    }

    public static final void b(TZ0 tz0, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1662697930);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(tz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (((i2 | 48) & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            interfaceC3170bi1 = C2527Yh1.b;
            String strI = AbstractC5952m63.i(R.string.toolsui_gz_add_friend, c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1E = a.e(AbstractC7183qh3.a(d.l(interfaceC3170bi1, AbstractC0039Aj0.T), RW1.a), false, null, new C6058mW1(0), tz0, 3);
            c7639sQ.b0(-1296619353);
            boolean zG = c7639sQ.g(strI);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new R8(strI, 16);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1A = androidx.compose.ui.draw.a.a(AbstractC5673l42.b(interfaceC3170bi1E, false, (InterfaceC0139Bi0) objQ), C3461co0.a0);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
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
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC3760dw0.a((C6986pz0) C0787Ho0.d.getValue(), null, d.l(interfaceC3170bi1, AbstractC0039Aj0.a0), C0247Cj0.j, c7639sQ, 432, 0);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3781e1(tz0, interfaceC3170bi1, i, 1);
        }
    }

    public static final void c(ArrayList arrayList, InterfaceC0139Bi0 interfaceC0139Bi0, TZ0 tz0, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1780029655);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
        Ki3 ki3 = AbstractC8255ui.a;
        Zg3.b(interfaceC3170bi1D, null, null, false, AbstractC8255ui.g(AbstractC0039Aj0.Y), null, null, false, new A1(arrayList, interfaceC0139Bi0, tz0, 25), c7639sQ, 24576, 238);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8(arrayList, interfaceC0139Bi0, tz0, c2527Yh1, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r27v0, types: [sQ] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v24 */
    public static final void d(ArrayList arrayList, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        float f;
        boolean z = false;
        c7639sQ.d0(-863984035);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        float f2 = 1.0f;
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
        Ki3 ki3 = AbstractC8255ui.a;
        int i2 = 6;
        MM mmA = KM.a(AbstractC8255ui.g(AbstractC0039Aj0.O), C8289uq0.a0, c7639sQ, 6);
        int i3 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
        Ve3.g(c7639sQ, C4962iQ.f, mmA);
        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
            AbstractC6494o8.n(i3, c7639sQ, i3, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        c7639sQ.b0(1687463264);
        for (List<C3732dp0> list : AbstractC6552oM.u0(arrayList, 2, 2, true)) {
            InterfaceC3170bi1 interfaceC3170bi1H = androidx.compose.foundation.layout.a.h(d.d(c2527Yh1, f2));
            Ki3 ki4 = AbstractC8255ui.a;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC0039Aj0.O), C8289uq0.X, c7639sQ, i2);
            int i4 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1H);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD1 = C4962iQ.b;
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
            MP mp2 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp2);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
            c7639sQ.b0(-1536866927);
            ?? r1 = z;
            for (C3732dp0 c3732dp0 : list) {
                String str = c3732dp0.a;
                c7639sQ.b0(-1536864802);
                int i5 = (((((i & 112) ^ 48) <= 32 || !c7639sQ.g(interfaceC0139Bi0)) && (i & 48) != 32) ? r1 : 1) | (c7639sQ.g(c3732dp0) ? 1 : 0);
                Object objQ = c7639sQ.Q();
                C6536oI c6536oI = C6300nQ.a;
                Object obj = objQ;
                if (i5 != 0 || objQ == c6536oI) {
                    C0891Io0 c0891Io0 = new C0891Io0(interfaceC0139Bi0, c3732dp0, r1);
                    c7639sQ.l0(c0891Io0);
                    obj = c0891Io0;
                }
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) obj;
                c7639sQ.r(r1);
                c7639sQ.b0(-1536864160);
                int i6 = (((((i & 896) ^ 384) <= 256 || !c7639sQ.g(interfaceC0139Bi1)) && (i & 384) != 256) ? r1 : 1) | (c7639sQ.g(c3732dp0) ? 1 : 0);
                Object objQ2 = c7639sQ.Q();
                Object obj2 = objQ2;
                if (i6 != 0 || objQ2 == c6536oI) {
                    C0891Io0 c0891Io1 = new C0891Io0(interfaceC0139Bi1, c3732dp0, 1);
                    c7639sQ.l0(c0891Io1);
                    obj2 = c0891Io1;
                }
                InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) obj2;
                c7639sQ.r(r1);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                f(str, c3732dp0.b, c3732dp0.c, interfaceC0035Ai0, interfaceC0035Ai1, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true).k(d.c), c7639sQ, 0);
                interfaceC0139Bi0 = interfaceC0139Bi0;
                z2 = z2;
                r1 = 0;
            }
            ?? r2 = r1;
            boolean z3 = z2;
            c7639sQ.r(r2);
            c7639sQ.b0(-1536861222);
            if (list.size() == 1) {
                f = 1.0f;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true));
            } else {
                f = 1.0f;
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            z2 = z3;
            f2 = f;
            z = false;
            i2 = 6;
        }
        BO1 bo1G = AbstractC9355yo2.g(c7639sQ, z ? 1 : 0, true);
        if (bo1G != null) {
            bo1G.d = new T8(arrayList, interfaceC0139Bi0, interfaceC0139Bi1, c2527Yh1, i, 5);
        }
    }

    public static final void e(ArrayList arrayList, String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(1126982143);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        String strI = AbstractC5952m63.i(R.string.toolsui_gz_pick_game, c7639sQ);
        float f = 1.0f;
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
        c7639sQ.b0(-837976556);
        boolean zG = c7639sQ.g(strI);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        if (zG || objQ == obj) {
            objQ = new R8(strI, 17);
            c7639sQ.l0(objQ);
        }
        boolean z = false;
        c7639sQ.r(false);
        InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(AbstractC5673l42.b(interfaceC3170bi1D, false, (InterfaceC0139Bi0) objQ), false, C5395k22.R);
        Ki3 ki3 = AbstractC8255ui.a;
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC0039Aj0.G), C8289uq0.X, c7639sQ, 6);
        int i2 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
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
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
            AbstractC6494o8.n(i2, c7639sQ, i2, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        c7639sQ.b0(-783486417);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C8013to0 c8013to0 = (C8013to0) it.next();
            boolean zB = AbstractC2894ag3.b(c8013to0.a, str);
            c7639sQ.b0(-783483418);
            boolean zG2 = (((((i & 896) ^ 384) <= 256 || !c7639sQ.g(interfaceC0139Bi0)) && (i & 384) != 256) ? z : true) | c7639sQ.g(c8013to0);
            Object objQ2 = c7639sQ.Q();
            if (zG2 || objQ2 == obj) {
                objQ2 = new C1458Oa0(7, interfaceC0139Bi0, c8013to0);
                c7639sQ.l0(objQ2);
            }
            InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) objQ2;
            c7639sQ.r(z);
            C4264fo0 c4264fo0 = zB ? AbstractC4532go0.e : AbstractC4532go0.f;
            if (f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            Bb3.e(interfaceC0035Ai1, c4264fo0, d.h(new LayoutWeightElement(AbstractC9316yf3.e(f, Float.MAX_VALUE), true), AbstractC0039Aj0.D, 0.0f, 2), false, false, Boolean.valueOf(zB), null, androidx.compose.foundation.layout.a.b(4, 0.0f, 2), ZF2.m(-921264929, c7639sQ, new C7689sc(c8013to0, zB, 3)), c7639sQ, 113270784, 72);
            obj = obj;
            f = f;
            z = false;
        }
        BO1 bo1G = AbstractC9355yo2.g(c7639sQ, z, true);
        if (bo1G != null) {
            bo1G.d = new T8(arrayList, str, interfaceC0139Bi0, c2527Yh1, i, 6);
        }
    }

    public static final void f(String str, String str2, String str3, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-505460396);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai1) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((i3 & 374491) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            QW1 qw1B = RW1.b(AbstractC0039Aj0.L);
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1, qw1B);
            long j = C0247Cj0.b;
            GD0 gd0 = AbstractC5416k63.a;
            InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(1, C0247Cj0.g, a.b(interfaceC3170bi1A, j, gd0), qw1B);
            C6536oI c6536oI = AbstractC8255ui.c;
            C1206Lp c1206Lp = C8289uq0.a0;
            MM mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(d.f(d.d(c2527Yh1, 1.0f), AbstractC0039Aj0.M), AbstractC6885pb3.n(str), gd0);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            AbstractC6885pb3.c(str, null, 0.0f, c7639sQ, i3 & 14, 6);
            c7639sQ.r(true);
            float f = 12;
            InterfaceC3170bi1 interfaceC3170bi1P = androidx.compose.foundation.layout.a.p(c2527Yh1, f, 10, f, f);
            MM mmA2 = KM.a(AbstractC8255ui.g(8), c1206Lp, c7639sQ, 6);
            int i6 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA2);
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
            Bb3.b(str2, AbstractC0143Bj0.p, C0247Cj0.i, AbstractC5673l42.b(c2527Yh1, false, C3461co0.b0), 5, 0L, c7639sQ, ((i3 >> 3) & 14) | 48, 32);
            int i7 = i3 >> 6;
            DA2.b(str3, null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0143Bj0.S, c7639sQ, i7 & 14, 1575984, 55290);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(6), C8289uq0.X, c7639sQ, 6);
            int i8 = c7639sQ.P;
            AB1 ab1N4 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            if (!z) {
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
            Ve3.g(c7639sQ, mp2, ab1N4);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C4);
            String strI = AbstractC5952m63.i(R.string.toolsui_gz_with_maya, c7639sQ);
            C4264fo0 c4264fo0 = AbstractC4532go0.c;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            float f2 = AbstractC0039Aj0.P;
            InterfaceC3170bi1 interfaceC3170bi1H = d.h(layoutWeightElement, f2, 0.0f, 2);
            float f3 = 4;
            Bb3.f(strI, interfaceC0035Ai0, c4264fo0, interfaceC3170bi1H, false, false, new C2175Ux1(f3, f3, f3, f3), c7639sQ, (i7 & 112) | 1573248, 48);
            String strI2 = AbstractC5952m63.i(R.string.toolsui_gz_with_online, c7639sQ);
            C4264fo0 c4264fo1 = AbstractC4532go0.d;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            Bb3.f(strI2, interfaceC0035Ai1, c4264fo1, d.h(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), f2, 0.0f, 2), false, false, new C2175Ux1(f3, f3, f3, f3), c7639sQ, ((i3 >> 9) & 112) | 1573248, 48);
            AbstractC9355yo2.l(c7639sQ, true, true, true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5665l3(str, str2, str3, interfaceC0035Ai0, interfaceC0035Ai1, interfaceC3170bi1, i, 7);
        }
    }

    public static final void g(String str, String str2, String str3, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(66808252);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if ((46811 & i3) == 9362 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            QW1 qw1B = RW1.b(AbstractC0039Aj0.q);
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(d.d(c2527Yh1, 1.0f), C0247Cj0.f, qw1B);
            float f = AbstractC0039Aj0.r;
            long j = C0247Cj0.y;
            InterfaceC3170bi1 interfaceC3170bi1B2 = C4401gJ2.b(f, j, interfaceC3170bi1B, qw1B);
            c7639sQ.b0(-1647290823);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            c7639sQ.r(false);
            float f2 = 12;
            InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(a.d(interfaceC3170bi1B2, (C1703Qj1) objQ, null, false, null, null, interfaceC0035Ai0, 28), 14, f2);
            C1309Mp c1309Mp = C8289uq0.Y;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f2), c1309Mp, c7639sQ, 54);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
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
            Ve3.g(c7639sQ, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            AbstractC6885pb3.d(str, null, c7639sQ, i3 & 14);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.g(3), C8289uq0.a0, c7639sQ, 6);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z) {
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(6), c1309Mp, c7639sQ, 54);
            int i6 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, c3118bX1B2);
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
            Bb3.c(j, AbstractC0039Aj0.w, AbstractC0039Aj0.x, null, c7639sQ, 432);
            DA2.b(AbstractC5952m63.i(R.string.toolsui_gz_live, c7639sQ), null, C0247Cj0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.z, c7639sQ, 0, 1572864, 65530);
            c7639sQ.r(true);
            DA2.b(str2, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0143Bj0.t, c7639sQ, (i3 >> 3) & 14, 1575984, 55290);
            c7639sQ.b0(1154041065);
            if (!AbstractC8011tn2.o(str3)) {
                DA2.b(str3, null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0143Bj0.M, c7639sQ, (i3 >> 6) & 14, 1575984, 55290);
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            float f3 = 10;
            Bb3.f(AbstractC5952m63.i(R.string.toolsui_gz_live_resume, c7639sQ), interfaceC0035Ai0, AbstractC4532go0.b, null, false, false, new C2175Ux1(f2, f3, f2, f3), c7639sQ, ((i3 >> 6) & 112) | 1573248, 56);
            c7639sQ.r(true);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1881Sc(str, str2, str3, interfaceC0035Ai0, interfaceC3170bi2, i, 7);
        }
    }

    public static final void h(String str, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(-1631095821);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(6), C8289uq0.Y, c7639sQ, 54);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            Bb3.a(0.0f, 0, C0247Cj0.A, c7639sQ, null);
            DA2.b(str, null, C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0143Bj0.M, c7639sQ, i3 & 14, 1575936, 57338);
            c7639sQ.r(true);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3728do0(i, 1, interfaceC3170bi2, str);
        }
    }

    public static final void i(ArrayList arrayList, String str, InterfaceC0139Bi0 interfaceC0139Bi0, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, String str3, String str4, boolean z, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-894314210);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, null, ZF2.m(1236624591, c7639sQ, new C1099Ko0(arrayList, str, interfaceC0139Bi0, interfaceC0035Ai0, true, str4, str3, str2)), c7639sQ, 12582912, 126);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1203Lo0(arrayList, str, interfaceC0139Bi0, str2, interfaceC0035Ai0, (InterfaceC3170bi1) c2527Yh1, str3, str4, true, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:51:0x00be  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:61:0x013f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01be  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public static final void j(String str, InterfaceC3170bi1 interfaceC3170bi1, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        String str3;
        int i4;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        int i5;
        int i6;
        C2527Yh1 c2527Yh1;
        String str4;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        C3118bX1 c3118bX1B;
        int i7;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        MP mp;
        ZA2 za2;
        long j;
        String str5;
        InterfaceC0035Ai0 interfaceC0035Ai3;
        InterfaceC3170bi1 interfaceC3170bi2;
        BO1 bo1V;
        c7639sQ.d0(1420021826);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i3 | 48;
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 896) == 0) {
                str3 = str2;
                i8 |= c7639sQ.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 7168) == 0) {
                    interfaceC0035Ai1 = interfaceC0035Ai0;
                    if (c7639sQ.i(interfaceC0035Ai1)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i8 |= i5;
                }
                i6 = i8;
                if ((i6 & 5851) == 1170 || !c7639sQ.F()) {
                    c2527Yh1 = C2527Yh1.b;
                    if (i9 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i4 != 0) {
                        interfaceC0035Ai2 = null;
                    } else {
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1Q = androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, 1.0f), 0.0f, 2, 0.0f, 0.0f, 13);
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                    i7 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    za2 = AbstractC0143Bj0.s;
                    j = C0247Cj0.j;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    DA2.b(str, AbstractC5673l42.b(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), false, C3461co0.d0), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, i6 & 14, 1572864, 65528);
                    c7639sQ.b0(-754900716);
                    if (str4 != null && interfaceC0035Ai2 != null) {
                        DA2.b(str4, androidx.compose.foundation.layout.a.o(a.e(c2527Yh1, false, null, new C6058mW1(0), interfaceC0035Ai2, 3), 0.0f, 4, 1), C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.F, c7639sQ, (i6 >> 6) & 14, 1572864, 65528);
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                    str5 = str4;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    interfaceC3170bi2 = c2527Yh1;
                } else {
                    c7639sQ.V();
                    str5 = str3;
                    interfaceC0035Ai3 = interfaceC0035Ai1;
                    interfaceC3170bi2 = interfaceC3170bi1;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C3405cc(str, interfaceC3170bi2, str5, interfaceC0035Ai3, i, i2, 1);
                }
            }
            i8 |= 3072;
            interfaceC0035Ai1 = interfaceC0035Ai0;
            i6 = i8;
            if ((i6 & 5851) == 1170) {
                c2527Yh1 = C2527Yh1.b;
                if (i9 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i4 != 0) {
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                InterfaceC3170bi1 interfaceC3170bi1Q2 = androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, 1.0f), 0.0f, 2, 0.0f, 0.0f, 13);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q2);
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
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                za2 = AbstractC0143Bj0.s;
                j = C0247Cj0.j;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                DA2.b(str, AbstractC5673l42.b(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), false, C3461co0.d0), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, i6 & 14, 1572864, 65528);
                c7639sQ.b0(-754900716);
                if (str4 != null) {
                    DA2.b(str4, androidx.compose.foundation.layout.a.o(a.e(c2527Yh1, false, null, new C6058mW1(0), interfaceC0035Ai2, 3), 0.0f, 4, 1), C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.F, c7639sQ, (i6 >> 6) & 14, 1572864, 65528);
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                str5 = str4;
                interfaceC0035Ai3 = interfaceC0035Ai2;
                interfaceC3170bi2 = c2527Yh1;
            } else {
                c2527Yh1 = C2527Yh1.b;
                if (i9 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i4 != 0) {
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                InterfaceC3170bi1 interfaceC3170bi1Q3 = androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, 1.0f), 0.0f, 2, 0.0f, 0.0f, 13);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q3);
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
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                za2 = AbstractC0143Bj0.s;
                j = C0247Cj0.j;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                DA2.b(str, AbstractC5673l42.b(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), false, C3461co0.d0), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, i6 & 14, 1572864, 65528);
                c7639sQ.b0(-754900716);
                if (str4 != null) {
                    DA2.b(str4, androidx.compose.foundation.layout.a.o(a.e(c2527Yh1, false, null, new C6058mW1(0), interfaceC0035Ai2, 3), 0.0f, 4, 1), C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.F, c7639sQ, (i6 >> 6) & 14, 1572864, 65528);
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                str5 = str4;
                interfaceC0035Ai3 = interfaceC0035Ai2;
                interfaceC3170bi2 = c2527Yh1;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3405cc(str, interfaceC3170bi2, str5, interfaceC0035Ai3, i, i2, 1);
            }
        }
        i8 = i3 | 432;
        str3 = str2;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 7168) == 0) {
                interfaceC0035Ai1 = interfaceC0035Ai0;
                if (c7639sQ.i(interfaceC0035Ai1)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i8 |= i5;
            }
            i6 = i8;
            if ((i6 & 5851) == 1170) {
                c2527Yh1 = C2527Yh1.b;
                if (i9 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i4 != 0) {
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                InterfaceC3170bi1 interfaceC3170bi1Q4 = androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, 1.0f), 0.0f, 2, 0.0f, 0.0f, 13);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q4);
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
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                za2 = AbstractC0143Bj0.s;
                j = C0247Cj0.j;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                DA2.b(str, AbstractC5673l42.b(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), false, C3461co0.d0), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, i6 & 14, 1572864, 65528);
                c7639sQ.b0(-754900716);
                if (str4 != null) {
                    DA2.b(str4, androidx.compose.foundation.layout.a.o(a.e(c2527Yh1, false, null, new C6058mW1(0), interfaceC0035Ai2, 3), 0.0f, 4, 1), C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.F, c7639sQ, (i6 >> 6) & 14, 1572864, 65528);
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                str5 = str4;
                interfaceC0035Ai3 = interfaceC0035Ai2;
                interfaceC3170bi2 = c2527Yh1;
            } else {
                c2527Yh1 = C2527Yh1.b;
                if (i9 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i4 != 0) {
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                InterfaceC3170bi1 interfaceC3170bi1Q5 = androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, 1.0f), 0.0f, 2, 0.0f, 0.0f, 13);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q5);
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
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                za2 = AbstractC0143Bj0.s;
                j = C0247Cj0.j;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                DA2.b(str, AbstractC5673l42.b(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), false, C3461co0.d0), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, i6 & 14, 1572864, 65528);
                c7639sQ.b0(-754900716);
                if (str4 != null) {
                    DA2.b(str4, androidx.compose.foundation.layout.a.o(a.e(c2527Yh1, false, null, new C6058mW1(0), interfaceC0035Ai2, 3), 0.0f, 4, 1), C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.F, c7639sQ, (i6 >> 6) & 14, 1572864, 65528);
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                str5 = str4;
                interfaceC0035Ai3 = interfaceC0035Ai2;
                interfaceC3170bi2 = c2527Yh1;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3405cc(str, interfaceC3170bi2, str5, interfaceC0035Ai3, i, i2, 1);
            }
        }
        i8 |= 3072;
        interfaceC0035Ai1 = interfaceC0035Ai0;
        i6 = i8;
        if ((i6 & 5851) == 1170) {
            c2527Yh1 = C2527Yh1.b;
            if (i9 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if (i4 != 0) {
                interfaceC0035Ai2 = null;
            } else {
                interfaceC0035Ai2 = interfaceC0035Ai1;
            }
            InterfaceC3170bi1 interfaceC3170bi1Q6 = androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, 1.0f), 0.0f, 2, 0.0f, 0.0f, 13);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            i7 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q6);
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
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            } else {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            za2 = AbstractC0143Bj0.s;
            j = C0247Cj0.j;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            DA2.b(str, AbstractC5673l42.b(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), false, C3461co0.d0), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, i6 & 14, 1572864, 65528);
            c7639sQ.b0(-754900716);
            if (str4 != null) {
                DA2.b(str4, androidx.compose.foundation.layout.a.o(a.e(c2527Yh1, false, null, new C6058mW1(0), interfaceC0035Ai2, 3), 0.0f, 4, 1), C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.F, c7639sQ, (i6 >> 6) & 14, 1572864, 65528);
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            str5 = str4;
            interfaceC0035Ai3 = interfaceC0035Ai2;
            interfaceC3170bi2 = c2527Yh1;
        } else {
            c2527Yh1 = C2527Yh1.b;
            if (i9 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if (i4 != 0) {
                interfaceC0035Ai2 = null;
            } else {
                interfaceC0035Ai2 = interfaceC0035Ai1;
            }
            InterfaceC3170bi1 interfaceC3170bi1Q7 = androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, 1.0f), 0.0f, 2, 0.0f, 0.0f, 13);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            i7 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q7);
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
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            } else {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            za2 = AbstractC0143Bj0.s;
            j = C0247Cj0.j;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            DA2.b(str, AbstractC5673l42.b(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), false, C3461co0.d0), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, i6 & 14, 1572864, 65528);
            c7639sQ.b0(-754900716);
            if (str4 != null) {
                DA2.b(str4, androidx.compose.foundation.layout.a.o(a.e(c2527Yh1, false, null, new C6058mW1(0), interfaceC0035Ai2, 3), 0.0f, 4, 1), C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.F, c7639sQ, (i6 >> 6) & 14, 1572864, 65528);
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            str5 = str4;
            interfaceC0035Ai3 = interfaceC0035Ai2;
            interfaceC3170bi2 = c2527Yh1;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3405cc(str, interfaceC3170bi2, str5, interfaceC0035Ai3, i, i2, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x028d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0294  */
    /* JADX WARN: Code duplicated, block: B:103:0x029a  */
    /* JADX WARN: Code duplicated, block: B:108:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:115:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:118:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:122:0x0345  */
    /* JADX WARN: Code duplicated, block: B:126:0x039f  */
    /* JADX WARN: Code duplicated, block: B:127:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:129:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:131:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:134:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:136:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:138:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:143:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:149:0x0414  */
    /* JADX WARN: Code duplicated, block: B:152:0x045b  */
    /* JADX WARN: Code duplicated, block: B:154:0x049e  */
    /* JADX WARN: Code duplicated, block: B:156:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:158:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:163:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:167:0x0514  */
    /* JADX WARN: Code duplicated, block: B:169:0x0518  */
    /* JADX WARN: Code duplicated, block: B:175:0x0543  */
    /* JADX WARN: Code duplicated, block: B:177:0x0547  */
    /* JADX WARN: Code duplicated, block: B:179:0x0551  */
    /* JADX WARN: Code duplicated, block: B:181:0x0555  */
    /* JADX WARN: Code duplicated, block: B:183:0x0559  */
    /* JADX WARN: Code duplicated, block: B:187:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x011d  */
    /* JADX WARN: Code duplicated, block: B:74:0x016b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0185  */
    /* JADX WARN: Code duplicated, block: B:81:0x019f A[LOOP:0: B:76:0x017f->B:81:0x019f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:95:0x0215  */
    public static final void k(String str, String str2, boolean z, int i, TZ0 tz0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, String str3, C7639sQ c7639sQ, int i2) {
        int i3;
        MP mp;
        MP mp2;
        int iCharCount;
        String upperCase;
        float f;
        MM mmA;
        int i4;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        MP mp3;
        MP mp4;
        C4643hD0 c4643hD1;
        MP mp5;
        C3118bX1 c3118bX1B;
        int i5;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        C4643hD0 c4643hD2;
        MP mp6;
        long j;
        ZA2 za2;
        long j2;
        MP mp7;
        C4643hD0 c4643hD3;
        C2527Yh1 c2527Yh1;
        String strValueOf;
        String str4;
        String strI;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i6;
        AB1 ab1N3;
        C2527Yh1 c2527Yh2;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        C4643hD0 c4643hD4;
        MP mp8;
        b bVar;
        MP mp9;
        C4643hD0 c4643hD5;
        String str5;
        C7639sQ c7639sQ2;
        boolean z2;
        boolean z3;
        InterfaceC3170bi1 interfaceC3170bi2;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        InterfaceC2611Zc1 interfaceC2611Zc1E2;
        int i7;
        AB1 ab1N4;
        InterfaceC3170bi1 interfaceC3170bi1C4;
        int iCodePointAt;
        c7639sQ.d0(-215375727);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= c7639sQ.e(i) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= c7639sQ.i(tz0) ? 16384 : 8192;
        }
        int i8 = i3 | 1769472;
        if ((29360128 & i2) == 0) {
            i8 |= c7639sQ.i(interfaceC0035Ai1) ? 8388608 : 4194304;
        }
        if ((234881024 & i2) == 0) {
            i8 |= c7639sQ.g(str3) ? 67108864 : 33554432;
        }
        int i9 = i8;
        if ((i9 & 191739611) == 38347922 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
            interfaceC0035Ai2 = interfaceC0035Ai0;
        } else {
            C2527Yh1 c2527Yh3 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh3, 1.0f);
            C1309Mp c1309Mp = C8289uq0.Y;
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(12), c1309Mp, c7639sQ, 54);
            int i10 = c7639sQ.P;
            AB1 ab1N5 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD6 = C4962iQ.b;
            boolean z4 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD6);
            } else {
                c7639sQ.o0();
            }
            MP mp10 = C4962iQ.f;
            Ve3.g(c7639sQ, mp10, c3118bX1B2);
            MP mp11 = C4962iQ.e;
            Ve3.g(c7639sQ, mp11, ab1N5);
            MP mp12 = C4962iQ.g;
            if (c7639sQ.O) {
                mp = mp11;
            } else {
                mp = mp11;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i10))) {
                }
                mp2 = C4962iQ.d;
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C5);
                c7639sQ.b0(-951736185);
                if (interfaceC0035Ai1 != null) {
                    C0453Ei2 c0453Ei2 = C0787Ho0.a;
                    AbstractC7420rb3.d((C6986pz0) C0787Ho0.f.getValue(), str3, C0247Cj0.i, AbstractC0039Aj0.I0, AbstractC0039Aj0.J0, interfaceC0035Ai1, null, 0L, c7639sQ, ((i9 >> 21) & 112) | 27648 | ((i9 >> 6) & 458752), 192);
                }
                
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x017b: INVOKE (r14v0 ?? I:??[OBJECT, ARRAY]), false VIRTUAL call: sQ.r(boolean):void A[MD:(boolean):void (m)] in method: vb3.k(java.lang.String, java.lang.String, boolean, int, TZ0, bi1, Ai0, Ai0, java.lang.String, sQ, int):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r14v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 1383
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC8492vb3.k(java.lang.String, java.lang.String, boolean, int, TZ0, bi1, Ai0, Ai0, java.lang.String, sQ, int):void");
            }

            public static C4106fD l() {
                C3571dD c3571dD = new C3571dD(0);
                c3571dD.a("getmaya.online", "sha256/C5+lpZ7tcVwmwQIMcRtPbsQtWLABXhQzejna0wHFr8M=", "sha256/diGVwiVYbubAI3RW4hB9xU8e/CH2GnkuvVFZE8zmgzI=", "sha256/nWN7PSep5XDQdge5zK24CnCRXHr3KvzhKEGxsdqCX9E=", "sha256/fk6IOKit1ild5647BH06ujSIq5XbCgqlbYl6ANhhi88=", "sha256/brzvtCELCIZUo4sD/qPX0ccRtPsd3DY6RfmxpOU9oB4=", "sha256/s/tdAOmUzd8syaTuqfgGvFcn6DzA5Cmb+Vby1ST+U3Y=", "sha256/sCkq5UWXjg+7mKu9lMhhYF5bGLsy7VI/UNW3tccdR7w=");
                c3571dD.a("*.getmaya.online", "sha256/C5+lpZ7tcVwmwQIMcRtPbsQtWLABXhQzejna0wHFr8M=", "sha256/diGVwiVYbubAI3RW4hB9xU8e/CH2GnkuvVFZE8zmgzI=", "sha256/nWN7PSep5XDQdge5zK24CnCRXHr3KvzhKEGxsdqCX9E=", "sha256/fk6IOKit1ild5647BH06ujSIq5XbCgqlbYl6ANhhi88=", "sha256/brzvtCELCIZUo4sD/qPX0ccRtPsd3DY6RfmxpOU9oB4=", "sha256/s/tdAOmUzd8syaTuqfgGvFcn6DzA5Cmb+Vby1ST+U3Y=", "sha256/sCkq5UWXjg+7mKu9lMhhYF5bGLsy7VI/UNW3tccdR7w=");
                c3571dD.a("sync.hunterislive.online", "sha256/C5+lpZ7tcVwmwQIMcRtPbsQtWLABXhQzejna0wHFr8M=", "sha256/diGVwiVYbubAI3RW4hB9xU8e/CH2GnkuvVFZE8zmgzI=", "sha256/nWN7PSep5XDQdge5zK24CnCRXHr3KvzhKEGxsdqCX9E=", "sha256/fk6IOKit1ild5647BH06ujSIq5XbCgqlbYl6ANhhi88=", "sha256/brzvtCELCIZUo4sD/qPX0ccRtPsd3DY6RfmxpOU9oB4=", "sha256/s/tdAOmUzd8syaTuqfgGvFcn6DzA5Cmb+Vby1ST+U3Y=", "sha256/sCkq5UWXjg+7mKu9lMhhYF5bGLsy7VI/UNW3tccdR7w=");
                c3571dD.a("ops.hunterailabs.online", "sha256/C5+lpZ7tcVwmwQIMcRtPbsQtWLABXhQzejna0wHFr8M=", "sha256/diGVwiVYbubAI3RW4hB9xU8e/CH2GnkuvVFZE8zmgzI=", "sha256/nWN7PSep5XDQdge5zK24CnCRXHr3KvzhKEGxsdqCX9E=", "sha256/fk6IOKit1ild5647BH06ujSIq5XbCgqlbYl6ANhhi88=", "sha256/brzvtCELCIZUo4sD/qPX0ccRtPsd3DY6RfmxpOU9oB4=", "sha256/s/tdAOmUzd8syaTuqfgGvFcn6DzA5Cmb+Vby1ST+U3Y=", "sha256/sCkq5UWXjg+7mKu9lMhhYF5bGLsy7VI/UNW3tccdR7w=");
                return new C4106fD(AbstractC6552oM.t0(c3571dD.a), null);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:30:0x006e  */
            /* JADX WARN: Code duplicated, block: B:37:0x0083  */
            public static JSONObject m(JSONObject jSONObject) throws JSONException {
                String lowerCase;
                String strOptString = jSONObject.optString("type");
                Locale locale = Locale.ROOT;
                String upperCase = strOptString.toUpperCase(locale);
                switch (AbstractC5868ln2.j0(upperCase, '.', upperCase)) {
                    case "NUMBER":
                        lowerCase = "number";
                        break;
                    case "OBJECT":
                        lowerCase = "object";
                        break;
                    case "STRING":
                        lowerCase = "string";
                        break;
                    case "INTEGER":
                        lowerCase = "integer";
                        break;
                    case "":
                        lowerCase = "string";
                        break;
                    case "NULL":
                        lowerCase = "null";
                        break;
                    case "ARRAY":
                        lowerCase = "array";
                        break;
                    case "TYPE_UNSPECIFIED":
                        lowerCase = "string";
                        break;
                    case "BOOLEAN":
                        lowerCase = "boolean";
                        break;
                    default:
                        lowerCase = strOptString.toLowerCase(locale);
                        break;
                }
                JSONObject jSONObjectP = AbstractC0094Ax.p("type", lowerCase);
                String strOptString2 = jSONObject.optString("description");
                if (strOptString2.length() <= 0) {
                    strOptString2 = null;
                }
                if (strOptString2 != null) {
                    jSONObjectP.put("description", strOptString2);
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("enum");
                if (jSONArrayOptJSONArray != null) {
                    if (jSONArrayOptJSONArray.length() <= 0) {
                        jSONArrayOptJSONArray = null;
                    }
                    if (jSONArrayOptJSONArray != null) {
                        jSONObjectP.put("enum", jSONArrayOptJSONArray);
                    }
                }
                String strOptString3 = jSONObject.optString("format");
                if (strOptString3.length() <= 0) {
                    strOptString3 = null;
                }
                if (strOptString3 != null) {
                    jSONObjectP.put("format", strOptString3);
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("properties");
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                        if (jSONObjectOptJSONObject2 != null) {
                            jSONObject2.put(next, m(jSONObjectOptJSONObject2));
                        }
                    }
                    jSONObjectP.put("properties", jSONObject2);
                } else if (lowerCase.equals("object")) {
                    jSONObjectP.put("properties", new JSONObject());
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("required");
                if (jSONArrayOptJSONArray2 != null) {
                    JSONArray jSONArray = jSONArrayOptJSONArray2.length() > 0 ? jSONArrayOptJSONArray2 : null;
                    if (jSONArray != null) {
                        jSONObjectP.put("required", jSONArray);
                    }
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("items");
                if (jSONObjectOptJSONObject3 != null) {
                    jSONObjectP.put("items", m(jSONObjectOptJSONObject3));
                } else if (lowerCase.equals("array")) {
                    jSONObjectP.put("items", new JSONObject().put("type", "string"));
                }
                return jSONObjectP;
            }

            public static JSONArray n(JSONArray jSONArray) throws JSONException {
                JSONArray jSONArray2 = new JSONArray();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("name");
                        if (strOptString.length() != 0) {
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("parameters");
                            JSONObject jSONObjectM = jSONObjectOptJSONObject2 != null ? m(jSONObjectOptJSONObject2) : null;
                            if (jSONObjectM == null || !AbstractC2894ag3.b(jSONObjectM.optString("type"), "object")) {
                                jSONObjectM = AbstractC0094Ax.p("type", "object").put("properties", new JSONObject());
                            }
                            String strOptString2 = jSONObjectOptJSONObject.optString("description");
                            if (strOptString2.length() > 1024) {
                                strOptString2 = AbstractC5868ln2.p0(1021, strOptString2).concat("...");
                            }
                            jSONArray2.put(AbstractC0094Ax.p("type", "function").put("function", AbstractC0094Ax.A("name", strOptString, "description", strOptString2).put("parameters", jSONObjectM)));
                        }
                    }
                }
                return jSONArray2;
            }
        }
