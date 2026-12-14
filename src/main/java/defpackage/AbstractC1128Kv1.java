package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Kv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1128Kv1 {
    public static final float a = 112;
    public static final float b = 44;

    public static final void a(int i, G3 g3, C7639sQ c7639sQ, int i2) {
        int i3;
        c7639sQ.d0(1965678811);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.i(g3) ? 32 : 16;
        }
        int i4 = i3;
        if ((i4 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i5 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i6 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D2);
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
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            String strI = AbstractC5952m63.i(R.string.settings_core_orb_character_size, c7639sQ);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2904ai3.b(0, 0, c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), strI);
            float f = i;
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(i + " x " + ((int) (1.8181819f * f)) + " dp", null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            c7639sQ.b0(-364952533);
            boolean z2 = (i4 & 112) == 32;
            Object objQ = c7639sQ.Q();
            if (z2 || objQ == C6300nQ.a) {
                objQ = new C2265Vu(10, g3);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            C7875tI c7875tI = new C7875tI(100.0f, 340.0f);
            C0637Gc2 c0637Gc2 = C0637Gc2.a;
            c4506gi.a();
            long j = C4506gi.c().k;
            c4506gi.a();
            long j2 = C4506gi.c().k;
            c4506gi.a();
            AbstractC1364Nc2.a(f, (InterfaceC0139Bi0) objQ, null, false, c7875tI, 23, null, C0637Gc2.c(j, j2, 0L, C4506gi.c().j, 0L, c7639sQ, 1012), null, c7639sQ, 196608, 332);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0504Ev1(i, g3, i2, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0435  */
    /* JADX WARN: Code duplicated, block: B:104:0x0441  */
    /* JADX WARN: Code duplicated, block: B:69:0x0238  */
    /* JADX WARN: Code duplicated, block: B:71:0x029a  */
    /* JADX WARN: Code duplicated, block: B:74:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:83:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:88:0x0308  */
    /* JADX WARN: Code duplicated, block: B:90:0x037b  */
    /* JADX WARN: Code duplicated, block: B:91:0x037d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0388  */
    public static final void b(C3752du0 c3752du0, boolean z, G3 g3, G3 g4, G3 g5, G3 g6, C7639sQ c7639sQ, int i) {
        int i2;
        MP mp;
        MP mp2;
        C4506gi c4506gi;
        float f;
        MP mp3;
        C3118bX1 c3118bX1B;
        int i3;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        String strI;
        boolean z2;
        Object objQ;
        c7639sQ.d0(-1150646747);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c3752du0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(g3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(g4) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i2 |= c7639sQ.i(g5) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= c7639sQ.i(g6) ? 131072 : 65536;
        }
        if ((374491 & i2) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(1198237787);
            Object objQ2 = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ2 == c6536oI) {
                objQ2 = AbstractC0450Ei.Q(EnumC3218bu0.values());
                c7639sQ.l0(objQ2);
            }
            List list = (List) objQ2;
            c7639sQ.r(false);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i4 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            int i5 = i2;
            boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z3) {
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
            Ve3.g(c7639sQ, mp4, mmA);
            MP mp5 = C4962iQ.e;
            Ve3.g(c7639sQ, mp5, ab1N2);
            MP mp6 = C4962iQ.g;
            if (c7639sQ.O) {
                mp = mp5;
            } else {
                mp = mp5;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                }
                mp2 = C4962iQ.d;
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C2);
                AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.i(R.string.settings_core_orb_hud_title, c7639sQ));
                float f2 = AbstractC7156qc1.b;
                String strD = PU1.d(c2527Yh1, f2, c7639sQ, R.string.settings_core_orb_hud_main, c7639sQ);
                ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi = C4506gi.a;
                c4506gi.a();
                long j = C4506gi.c().q;
                f = AbstractC7156qc1.a;
                mp3 = mp;
                DA2.b(strD, a.o(c2527Yh1, f, 0.0f, 2), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 48, 0, 65528);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                c(list, c3752du0.a, g3, c7639sQ, (i5 & 896) | 8);
                String strD2 = PU1.d(c2527Yh1, f2, c7639sQ, R.string.settings_core_orb_hud_core, c7639sQ);
                ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                DA2.b(strD2, a.o(c2527Yh1, f, 0.0f, 2), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 48, 0, 65528);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                c(list, c3752du0.b, g4, c7639sQ, ((i5 >> 3) & 896) | 8);
                c7639sQ.b0(-1517479158);
                if (z) {
                    String strJ = AbstractC5952m63.j(R.string.settings_core_orb_hud_theme_note, new Object[]{PU1.d(c2527Yh1, f, c7639sQ, R.string.settings_core_orb_colour_label, c7639sQ), AbstractC5952m63.i(R.string.shell_orb_theme_persona, c7639sQ)}, c7639sQ);
                    ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(strJ, a.o(c2527Yh1, f, 0.0f, 2), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, 48, 0, 65528);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1F = AbstractC9355yo2.f(c2527Yh1, AbstractC7156qc1.c, c7639sQ, c2527Yh1, 1.0f);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i3 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F);
                if (z3) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp4, c3118bX1B);
                Ve3.g(c7639sQ, mp3, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                    AbstractC6494o8.n(i3, c7639sQ, i3, mp6);
                }
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C);
                strI = AbstractC5952m63.i(R.string.settings_core_orb_hud_rays, c7639sQ);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC2904ai3.b(0, 0, c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), strI);
                StringBuilder sb = new StringBuilder();
                int i6 = c3752du0.c;
                String strL = AbstractC3708dj.l(sb, i6, "%");
                ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                DA2.b(strL, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ, 0, 0, 65530);
                c7639sQ.r(true);
                float f3 = i6;
                c7639sQ.b0(-1517445862);
                if ((i5 & 57344) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objQ = c7639sQ.Q();
                if (z2 || objQ == c6536oI) {
                    objQ = new C2265Vu(11, g5);
                    c7639sQ.l0(objQ);
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ;
                c7639sQ.r(false);
                C7875tI c7875tI = new C7875tI(50.0f, 150.0f);
                C0637Gc2 c0637Gc2 = C0637Gc2.a;
                c4506gi.a();
                long j2 = C4506gi.c().k;
                c4506gi.a();
                long j3 = C4506gi.c().k;
                c4506gi.a();
                AbstractC1364Nc2.a(f3, interfaceC0139Bi0, null, false, c7875tI, 9, null, C0637Gc2.c(j2, j3, 0L, C4506gi.c().j, 0L, c7639sQ, 1012), null, c7639sQ, 196608, 332);
                AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_core_orb_hud_ring, c7639sQ), c3752du0.d, g6, AbstractC5952m63.i(R.string.settings_core_orb_hud_ring_sub, c7639sQ), null, false, "appearance.hud_ring", c7639sQ, ((i5 >> 9) & 896) | 1572864, 48);
                c7639sQ.r(true);
            }
            AbstractC6494o8.n(i4, c7639sQ, i4, mp6);
            mp2 = C4962iQ.d;
            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C2);
            AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.i(R.string.settings_core_orb_hud_title, c7639sQ));
            float f4 = AbstractC7156qc1.b;
            String strD3 = PU1.d(c2527Yh1, f4, c7639sQ, R.string.settings_core_orb_hud_main, c7639sQ);
            ZA2 za2B4 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi = C4506gi.a;
            c4506gi.a();
            long j4 = C4506gi.c().q;
            f = AbstractC7156qc1.a;
            mp3 = mp;
            DA2.b(strD3, a.o(c2527Yh1, f, 0.0f, 2), j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B4, c7639sQ, 48, 0, 65528);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            c(list, c3752du0.a, g3, c7639sQ, (i5 & 896) | 8);
            String strD4 = PU1.d(c2527Yh1, f4, c7639sQ, R.string.settings_core_orb_hud_core, c7639sQ);
            ZA2 za2B5 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strD4, a.o(c2527Yh1, f, 0.0f, 2), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B5, c7639sQ, 48, 0, 65528);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            c(list, c3752du0.b, g4, c7639sQ, ((i5 >> 3) & 896) | 8);
            c7639sQ.b0(-1517479158);
            if (z) {
                String strJ2 = AbstractC5952m63.j(R.string.settings_core_orb_hud_theme_note, new Object[]{PU1.d(c2527Yh1, f, c7639sQ, R.string.settings_core_orb_colour_label, c7639sQ), AbstractC5952m63.i(R.string.shell_orb_theme_persona, c7639sQ)}, c7639sQ);
                ZA2 za2B6 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                DA2.b(strJ2, a.o(c2527Yh1, f, 0.0f, 2), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B6, c7639sQ, 48, 0, 65528);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1F2 = AbstractC9355yo2.f(c2527Yh1, AbstractC7156qc1.c, c7639sQ, c2527Yh1, 1.0f);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            i3 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F2);
            if (z3) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp4, c3118bX1B);
            Ve3.g(c7639sQ, mp3, ab1N);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp6);
            } else {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp6);
            }
            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C);
            strI = AbstractC5952m63.i(R.string.settings_core_orb_hud_rays, c7639sQ);
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2904ai3.b(0, 0, c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), strI);
            StringBuilder sb2 = new StringBuilder();
            int i7 = c3752du0.c;
            String strL2 = AbstractC3708dj.l(sb2, i7, "%");
            ZA2 za2B7 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strL2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B7, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            float f5 = i7;
            c7639sQ.b0(-1517445862);
            if ((i5 & 57344) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            objQ = c7639sQ.Q();
            if (z2) {
                objQ = new C2265Vu(11, g5);
                c7639sQ.l0(objQ);
            } else {
                objQ = new C2265Vu(11, g5);
                c7639sQ.l0(objQ);
            }
            InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) objQ;
            c7639sQ.r(false);
            C7875tI c7875tI2 = new C7875tI(50.0f, 150.0f);
            C0637Gc2 c0637Gc3 = C0637Gc2.a;
            c4506gi.a();
            long j5 = C4506gi.c().k;
            c4506gi.a();
            long j6 = C4506gi.c().k;
            c4506gi.a();
            AbstractC1364Nc2.a(f5, interfaceC0139Bi1, null, false, c7875tI2, 9, null, C0637Gc2.c(j5, j6, 0L, C4506gi.c().j, 0L, c7639sQ, 1012), null, c7639sQ, 196608, 332);
            AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_core_orb_hud_ring, c7639sQ), c3752du0.d, g6, AbstractC5952m63.i(R.string.settings_core_orb_hud_ring_sub, c7639sQ), null, false, "appearance.hud_ring", c7639sQ, ((i5 >> 9) & 896) | 1572864, 48);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0798Hr(c3752du0, z, g3, g4, g5, g6, i);
        }
    }

    public static final void c(List list, EnumC3218bu0 enumC3218bu0, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1438048445);
        Ki3 ki3 = AbstractC8255ui.a;
        Zg3.b(null, null, a.b(AbstractC7156qc1.a, 0.0f, 2), false, AbstractC8255ui.g(AbstractC7156qc1.c), null, null, false, new C7081qK0(list, enumC3218bu0, interfaceC0139Bi0, 17), c7639sQ, 24960, 235);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01(list, enumC3218bu0, interfaceC0139Bi0, i, 11);
        }
    }

    public static final void d(int i, G3 g3, C7639sQ c7639sQ, int i2) {
        int i3;
        int i4;
        c7639sQ.d0(-2022759791);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.i(g3) ? 32 : 16;
        }
        int i5 = i3;
        if ((i5 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            i4 = 1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i6 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i7 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D2);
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
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            String strI = AbstractC5952m63.i(R.string.settings_core_orb_orb_size, c7639sQ);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2904ai3.b(0, 0, c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), strI);
            String strL = AbstractC3708dj.l(new StringBuilder(), i, " dp");
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strL, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            i4 = 1;
            c7639sQ.r(true);
            float f = i;
            c7639sQ.b0(1865697589);
            boolean z2 = (i5 & 112) == 32;
            Object objQ = c7639sQ.Q();
            if (z2 || objQ == C6300nQ.a) {
                objQ = new C2265Vu(12, g3);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            C7875tI c7875tI = new C7875tI(120.0f, 300.0f);
            C0637Gc2 c0637Gc2 = C0637Gc2.a;
            c4506gi.a();
            long j = C4506gi.c().k;
            c4506gi.a();
            long j2 = C4506gi.c().k;
            c4506gi.a();
            AbstractC1364Nc2.a(f, (InterfaceC0139Bi0) objQ, null, false, c7875tI, 17, null, C0637Gc2.c(j, j2, 0L, C4506gi.c().j, 0L, c7639sQ, 1012), null, c7639sQ, 196608, 332);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0504Ev1(i, g3, i2, i4);
        }
    }

    public static final void e(EnumC0400Dv1 enumC0400Dv1, EnumC1543Ov1 enumC1543Ov1, long j, long j2, C3752du0 c3752du0, G3 g3, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(800545909);
        int i2 = (i & 14) == 0 ? (c7639sQ.g(enumC0400Dv1) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(enumC1543Ov1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.f(j2) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.g(c3752du0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= c7639sQ.i(g3) ? 131072 : 65536;
        }
        if ((i2 & 374491) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(1750757726);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = Boolean.valueOf(J93.b(context));
                c7639sQ.l0(objQ);
            }
            boolean zBooleanValue = ((Boolean) objQ).booleanValue();
            c7639sQ.r(false);
            c7639sQ.b0(1750759484);
            Object objQ2 = c7639sQ.Q();
            Object obj2 = objQ2;
            if (objQ2 == obj) {
                EnumC0400Dv1[] enumC0400Dv1ArrValues = EnumC0400Dv1.values();
                ArrayList arrayList = new ArrayList();
                for (EnumC0400Dv1 enumC0400Dv2 : enumC0400Dv1ArrValues) {
                    if (zBooleanValue || enumC0400Dv2.S < 0) {
                        arrayList.add(enumC0400Dv2);
                    }
                }
                c7639sQ.l0(arrayList);
                obj2 = arrayList;
            }
            List list = (List) obj2;
            c7639sQ.r(false);
            EnumC0400Dv1 enumC0400Dv1B = enumC0400Dv1.b(zBooleanValue);
            C9224yK0 c9224yK0A = AbstractC9492zK0.a(c7639sQ);
            A03.e(c7639sQ, new C0608Fv1(list, enumC0400Dv1B, c9224yK0A, null), UG2.a);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.i(R.string.settings_core_orb_style_label, c7639sQ));
            float f = AbstractC7156qc1.b;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            C7184qi c7184qiG = AbstractC8255ui.g(AbstractC7156qc1.c);
            float f2 = AbstractC7156qc1.a;
            Zg3.b(null, c9224yK0A, a.b(f2, 0.0f, 2), false, c7184qiG, null, null, false, new C0816Hv1(list, enumC0400Dv1B, enumC1543Ov1, j, j2, c3752du0, g3), c7639sQ, 24960, 233);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            String strI = AbstractC5952m63.i(enumC0400Dv1B.R, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi.a.a();
            DA2.b(strI, a.o(c2527Yh1, f2, 0.0f, 2), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 48, 0, 65528);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0920Iv1(enumC0400Dv1, enumC1543Ov1, j, j2, c3752du0, g3, i);
        }
    }

    public static final void f(EnumC1543Ov1 enumC1543Ov1, G3 g3, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-2024793050);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC1543Ov1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(g3) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(387565737);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = AbstractC0450Ei.Q(EnumC1543Ov1.values());
                c7639sQ.l0(objQ);
            }
            List list = (List) objQ;
            c7639sQ.r(false);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i3 = c7639sQ.P;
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.i(R.string.settings_core_orb_colour_label, c7639sQ));
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.b));
            Zg3.b(null, null, a.b(AbstractC7156qc1.a, 0.0f, 2), false, AbstractC8255ui.g(AbstractC7156qc1.c), null, null, false, new C7081qK0(list, enumC1543Ov1, g3, 18), c7639sQ, 24960, 235);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1395Nk1(enumC1543Ov1, g3, i, 4);
        }
    }

    public static final void g(EnumC3218bu0 enumC3218bu0, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        long j;
        long j2;
        c7639sQ.d0(-855754704);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC3218bu0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (z) {
                C4506gi.a.a();
                j = C4506gi.c().p;
            } else {
                C4506gi.a.a();
                j = C4506gi.c().j;
            }
            InterfaceC2232Vl2 interfaceC2232Vl2A = AbstractC1460Oa2.a(j, Ea3.h(200, 0, null, 6), "hudSwatchRing", c7639sQ, 432, 8);
            C1206Lp c1206Lp = C8289uq0.b0;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = AbstractC7156qc1.c;
            float f2 = b;
            InterfaceC3170bi1 interfaceC3170bi1P = d.p(c2527Yh1, f + f2);
            MM mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 48);
            int i3 = c7639sQ.P;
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, f2);
            QW1 qw1 = RW1.a;
            InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(z ? 2 : 1, ((C8427vM) interfaceC2232Vl2A.getValue()).a, androidx.compose.foundation.a.a(AbstractC7183qh3.a(interfaceC3170bi1L, qw1), new EN0(AbstractC6820pM.i(new C8427vM(Qh3.b(enumC3218bu0.P)), new C8427vM(Qh3.b(enumC3218bu0.Q))), null, 0L, 9187343241974906880L, 0), null, 6), qw1);
            c7639sQ.b0(-543930528);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            c7639sQ.r(false);
            AbstractC1837Rr.a(androidx.compose.foundation.a.d(interfaceC3170bi1B, (C1703Qj1) objQ, null, false, null, null, interfaceC0035Ai0, 28), c7639sQ, 0);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.a));
            String strI = AbstractC5952m63.i(enumC3218bu0.R, c7639sQ);
            ZA2 za2R = C6536oI.R();
            if (z) {
                C4506gi.a.a();
                j2 = C4506gi.c().p;
            } else {
                C4506gi.a.a();
                j2 = C4506gi.c().q;
            }
            DA2.b(strI, d.d(c2527Yh1, 1.0f), j2, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 2, false, 1, 0, null, za2R, c7639sQ, 48, 3120, 54776);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new BR(enumC3218bu0, z, interfaceC0035Ai0, i, 5);
        }
    }

    public static final void h(EnumC0400Dv1 enumC0400Dv1, boolean z, EnumC1543Ov1 enumC1543Ov1, long j, long j2, C3752du0 c3752du0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        long j3;
        long j4;
        c7639sQ.d0(872355715);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC0400Dv1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(enumC1543Ov1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.f(j) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i2 |= c7639sQ.f(j2) ? 16384 : 8192;
        }
        if ((i & 458752) == 0) {
            i2 |= c7639sQ.g(c3752du0) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 1048576 : 524288;
        }
        int i3 = i2;
        if ((i3 & 2995931) == 599186 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (z) {
                j3 = j;
            } else {
                C4506gi.a.a();
                j3 = C4506gi.c().j;
            }
            InterfaceC2232Vl2 interfaceC2232Vl2A = AbstractC1460Oa2.a(j3, Ea3.h(220, 0, null, 6), "orbTileBorder", c7639sQ, 432, 8);
            InterfaceC2232Vl2 interfaceC2232Vl2B = AbstractC3143bd.b(z ? 2.0f : 1.0f, Ea3.h(220, 0, null, 6), "orbTileBorderWidth", null, c7639sQ, 3120, 20);
            C1206Lp c1206Lp = C8289uq0.b0;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = a;
            InterfaceC3170bi1 interfaceC3170bi1P = d.p(c2527Yh1, f);
            MM mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 48);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, f);
            float f2 = 24;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1L, RW1.b(C4506gi.b().P * f2));
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1A, C4506gi.c().f, AbstractC5416k63.a);
            float fFloatValue = ((Number) interfaceC2232Vl2B.getValue()).floatValue();
            long j5 = ((C8427vM) interfaceC2232Vl2A.getValue()).a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B2 = C4401gJ2.b(fFloatValue, j5, interfaceC3170bi1B, RW1.b(C4506gi.b().P * f2));
            c7639sQ.b0(-1710092257);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1D = androidx.compose.foundation.a.d(interfaceC3170bi1B2, (C1703Qj1) objQ, null, false, null, null, interfaceC0035Ai0, 28);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            EnumC5004ia1 enumC5004ia1 = EnumC5004ia1.R;
            InterfaceC3170bi1 interfaceC3170bi1M = a.m(c2527Yh1, AbstractC7156qc1.a);
            float f3 = AbstractC7156qc1.b;
            int i6 = i3 << 3;
            Z93.b(enumC0400Dv1, "Maya", enumC5004ia1, 0.45f, j, j2, false, enumC1543Ov1, false, null, c3752du0, d.l(interfaceC3170bi1M, f - f3), null, c7639sQ, (i3 & 14) | 100666800 | (57344 & i6) | (i6 & 458752) | ((i3 << 15) & 29360128), ((i3 >> 15) & 14) | 48, 4672);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f3));
            String strI = AbstractC5952m63.i(enumC0400Dv1.Q, c7639sQ);
            ZA2 za2R = C6536oI.R();
            if (z) {
                c4506gi.a();
                j4 = C4506gi.c().p;
            } else {
                c4506gi.a();
                j4 = C4506gi.c().q;
            }
            DA2.b(strI, d.d(c2527Yh1, 1.0f), j4, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 2, false, 1, 0, null, za2R, c7639sQ, 48, 3120, 54776);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1024Jv1(enumC0400Dv1, z, enumC1543Ov1, j, j2, c3752du0, interfaceC0035Ai0, i);
        }
    }

    public static final void i(EnumC1543Ov1 enumC1543Ov1, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        long j;
        EN0 en0;
        long j2;
        c7639sQ.d0(-973011659);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC1543Ov1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (z) {
                C4506gi.a.a();
                j = C4506gi.c().p;
            } else {
                C4506gi.a.a();
                j = C4506gi.c().j;
            }
            InterfaceC2232Vl2 interfaceC2232Vl2A = AbstractC1460Oa2.a(j, Ea3.h(200, 0, null, 6), "swatchRing", c7639sQ, 432, 8);
            C1206Lp c1206Lp = C8289uq0.b0;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = AbstractC7156qc1.c;
            float f2 = b;
            InterfaceC3170bi1 interfaceC3170bi1P = d.p(c2527Yh1, f + f2);
            MM mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 48);
            int i3 = c7639sQ.P;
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, f2);
            QW1 qw1 = RW1.a;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1L, qw1);
            if (enumC1543Ov1.a()) {
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                C8427vM c8427vM = new C8427vM(C4506gi.c().k);
                c4506gi.a();
                en0 = new EN0(AbstractC6820pM.i(c8427vM, new C8427vM(C4506gi.c().l)), null, 0L, 9187343241974906880L, 0);
            } else {
                en0 = new EN0(AbstractC6820pM.i(new C8427vM(Qh3.b(enumC1543Ov1.P)), new C8427vM(Qh3.b(enumC1543Ov1.Q))), null, 0L, 9187343241974906880L, 0);
            }
            InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(z ? 2 : 1, ((C8427vM) interfaceC2232Vl2A.getValue()).a, androidx.compose.foundation.a.a(interfaceC3170bi1A, en0, null, 6), qw1);
            c7639sQ.b0(914379986);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            c7639sQ.r(false);
            AbstractC1837Rr.a(androidx.compose.foundation.a.d(interfaceC3170bi1B, (C1703Qj1) objQ, null, false, null, null, interfaceC0035Ai0, 28), c7639sQ, 0);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.a));
            String strI = AbstractC5952m63.i(enumC1543Ov1.S, c7639sQ);
            ZA2 za2R = C6536oI.R();
            if (z) {
                C4506gi.a.a();
                j2 = C4506gi.c().p;
            } else {
                C4506gi.a.a();
                j2 = C4506gi.c().q;
            }
            DA2.b(strI, d.d(c2527Yh1, 1.0f), j2, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 2, false, 1, 0, null, za2R, c7639sQ, 48, 3120, 54776);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new BR(enumC1543Ov1, z, interfaceC0035Ai0, i, 6);
        }
    }
}
