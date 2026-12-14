package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.c;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8060u extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8060u(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = context;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0716  */
    /* JADX WARN: Code duplicated, block: B:55:0x0258  */
    /* JADX WARN: Code duplicated, block: B:57:0x0261  */
    /* JADX WARN: Code duplicated, block: B:58:0x0265  */
    /* JADX WARN: Code duplicated, block: B:63:0x0280  */
    /* JADX WARN: Code duplicated, block: B:66:0x0431  */
    /* JADX WARN: Code duplicated, block: B:68:0x0438  */
    /* JADX WARN: Code duplicated, block: B:69:0x043c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0457  */
    /* JADX WARN: Code duplicated, block: B:79:0x0489  */
    /* JADX WARN: Code duplicated, block: B:82:0x0495  */
    /* JADX WARN: Code duplicated, block: B:84:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:88:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:92:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:96:0x0692  */
    /* JADX WARN: Code duplicated, block: B:99:0x0712  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        UG2 ug2;
        MP mp;
        C6536oI c6536oI;
        MM mmA;
        int i;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4506gi c4506gi;
        float f;
        MM mmA2;
        int i2;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        String strC;
        String strJ;
        boolean zG;
        Object objQ;
        C6986pz0 c6986pz0B;
        boolean zG2;
        Object objQ2;
        Context context = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
        int i3 = 3;
        UG2 ug3 = UG2.a;
        switch (this.P) {
            case 0:
                c cVar = (c) obj;
                C7639sQ c7639sQ = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ.g(cVar) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18 && c7639sQ.F()) {
                    c7639sQ.V();
                    return ug3;
                }
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                float f2 = 32;
                InterfaceC3170bi1 interfaceC3170bi1M = a.m(d.h(AbstractC9058xh3.d(d.d(c2527Yh1, 1.0f), AbstractC9058xh3.c(0, c7639sQ, 0, 1)), cVar.b(), 0.0f, 2), f2);
                C1206Lp c1206Lp = C8289uq0.b0;
                MM mmA3 = KM.a(AbstractC8255ui.g, c1206Lp, c7639sQ, 54);
                int i4 = c7639sQ.P;
                AB1 ab1N3 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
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
                MP mp2 = C4962iQ.f;
                Ve3.g(c7639sQ, mp2, mmA3);
                MP mp3 = C4962iQ.e;
                Ve3.g(c7639sQ, mp3, ab1N3);
                MP mp4 = C4962iQ.g;
                if (!c7639sQ.O) {
                    ug2 = ug3;
                    if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    }
                    mp = C4962iQ.d;
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                    c6536oI = AbstractC8255ui.c;
                    mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 48);
                    i = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                    if (z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp2, mmA);
                    Ve3.g(c7639sQ, mp3, ab1N);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp4);
                    }
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 60));
                    C6986pz0 c6986pz0B2 = N73.b();
                    c4506gi = C4506gi.a;
                    c4506gi.a();
                    AbstractC3760dw0.a(c6986pz0B2, null, d.l(c2527Yh1, 56), C4506gi.c().k, c7639sQ, 432, 0);
                    f = 16;
                    String strH = AbstractC7896tN0.h(c2527Yh1, f, c7639sQ, R.string.settings_core_hub_maya_title, c7639sQ);
                    c4506gi.a();
                    DA2.b(strH, null, C4506gi.c().p, 0L, null, null, null, Xa3.m(4), null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 12582912, 0, 65402);
                    String strI = AbstractC5952m63.i(R.string.settings_core_about_tagline, c7639sQ);
                    c4506gi.a();
                    DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                    float f3 = 40;
                    String strH2 = AbstractC7896tN0.h(c2527Yh1, f3, c7639sQ, R.string.settings_core_about_created_by, c7639sQ);
                    c4506gi.a();
                    DA2.b(strH2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 4));
                    c4506gi.a();
                    DA2.b("The Hunter AI", null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 6, 0, 65530);
                    String strH3 = AbstractC7896tN0.h(c2527Yh1, f3, c7639sQ, R.string.settings_core_about_blurb, c7639sQ);
                    c4506gi.a();
                    DA2.b(strH3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                    c7639sQ.r(true);
                    mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 48);
                    i2 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                    if (z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp2, mmA2);
                    Ve3.g(c7639sQ, mp3, ab1N2);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
                    }
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                    C6986pz0 c6986pz0S = AbstractC6726p03.S();
                    String strI2 = AbstractC5952m63.i(R.string.settings_core_ui_language_title, c7639sQ);
                    Object obj4 = BG2.a;
                    C8128uE0 c8128uE0 = EnumC8942xG2.P;
                    String strA = BG2.a(context);
                    c8128uE0.getClass();
                    EnumC8942xG2 enumC8942xG2F = C8128uE0.f(strA);
                    strC = enumC8942xG2F != null ? AbstractC8229uc3.c(enumC8942xG2F) : null;
                    c7639sQ.b0(1658561044);
                    if (strC == null) {
                        strJ = AbstractC5952m63.j(R.string.settings_core_ui_language_follow, new Object[]{AbstractC8229uc3.c(BG2.e(context))}, c7639sQ);
                    } else {
                        strJ = strC;
                    }
                    c7639sQ.r(false);
                    c7639sQ.b0(1658568754);
                    zG = c7639sQ.g(interfaceC6123mk2);
                    objQ = c7639sQ.Q();
                    C6536oI c6536oI2 = C6300nQ.a;
                    if (zG || objQ == c6536oI2) {
                        objQ = new r(interfaceC6123mk2, 2);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    AbstractC2904ai3.h(c6986pz0S, strI2, strJ, (InterfaceC0035Ai0) objQ, null, 0L, "about.ui_language", c7639sQ, 1572864);
                    float f4 = 12;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f4));
                    c6986pz0B = AbstractC4882i63.P;
                    if (c6986pz0B == null) {
                        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Movie", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i5 = ZJ2.a;
                        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                        C0724Gy1 c0724Gy1D = NK.d(18.0f, 4.0f, 1.82f, 3.64f);
                        c0724Gy1D.d(0.08f, 0.16f, -0.04f, 0.36f, -0.22f, 0.36f);
                        c0724Gy1D.f(-1.98f);
                        c0724Gy1D.d(-0.38f, 0.0f, -0.73f, -0.21f, -0.89f, -0.55f);
                        c0724Gy1D.g(15.0f, 4.0f);
                        c0724Gy1D.f(-2.0f);
                        c0724Gy1D.h(1.82f, 3.64f);
                        c0724Gy1D.d(0.08f, 0.16f, -0.04f, 0.36f, -0.22f, 0.36f);
                        c0724Gy1D.f(-1.98f);
                        c0724Gy1D.d(-0.38f, 0.0f, -0.73f, -0.21f, -0.89f, -0.55f);
                        c0724Gy1D.g(10.0f, 4.0f);
                        c0724Gy1D.e(8.0f);
                        c0724Gy1D.h(1.82f, 3.64f);
                        c0724Gy1D.d(0.08f, 0.16f, -0.04f, 0.36f, -0.22f, 0.36f);
                        c0724Gy1D.e(7.62f);
                        c0724Gy1D.d(-0.38f, 0.0f, -0.73f, -0.21f, -0.9f, -0.55f);
                        c0724Gy1D.g(5.0f, 4.0f);
                        c0724Gy1D.e(4.0f);
                        c0724Gy1D.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        c0724Gy1D.m(12.0f);
                        c0724Gy1D.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        c0724Gy1D.f(16.0f);
                        c0724Gy1D.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        c0724Gy1D.l(5.0f);
                        c0724Gy1D.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                        c0724Gy1D.f(-3.0f);
                        c0724Gy1D.b();
                        C6450nz0.a(c6450nz0, c0724Gy1D.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                        c6986pz0B = c6450nz0.b();
                        AbstractC4882i63.P = c6986pz0B;
                    }
                    AbstractC2904ai3.h(c6986pz0B, AbstractC5952m63.i(R.string.shell_intro_replay_title, c7639sQ), AbstractC5952m63.i(R.string.shell_intro_replay_sub, c7639sQ), C7792t.Q, null, 0L, "about.intro_film", c7639sQ, 1575936);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f4));
                    C6986pz0 c6986pz0C = Z03.c();
                    String strI3 = AbstractC5952m63.i(R.string.settings_core_oss_title, c7639sQ);
                    String strI4 = AbstractC5952m63.i(R.string.settings_core_oss_sub, c7639sQ);
                    c7639sQ.b0(1658607248);
                    zG2 = c7639sQ.g(interfaceC6123mk1);
                    objQ2 = c7639sQ.Q();
                    if (zG2 || objQ2 == c6536oI2) {
                        objQ2 = new r(interfaceC6123mk1, 3);
                        c7639sQ.l0(objQ2);
                    }
                    c7639sQ.r(false);
                    AbstractC2904ai3.h(c6986pz0C, strI3, strI4, (InterfaceC0035Ai0) objQ2, null, 0L, "about.licences", c7639sQ, 1572864);
                    String str = "v5.2.73  •  " + AbstractC7896tN0.h(c2527Yh1, f, c7639sQ, R.string.settings_core_about_powered_by, c7639sQ);
                    c4506gi.a();
                    DA2.b(str, null, C8427vM.b(0.5f, C4506gi.c().q), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                    return ug2;
                }
                ug2 = ug3;
                AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
                mp = C4962iQ.d;
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                c6536oI = AbstractC8255ui.c;
                mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 48);
                i = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (z) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp2, mmA);
                Ve3.g(c7639sQ, mp3, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i, c7639sQ, i, mp4);
                } else {
                    AbstractC6494o8.n(i, c7639sQ, i, mp4);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 60));
                C6986pz0 c6986pz0B3 = N73.b();
                c4506gi = C4506gi.a;
                c4506gi.a();
                AbstractC3760dw0.a(c6986pz0B3, null, d.l(c2527Yh1, 56), C4506gi.c().k, c7639sQ, 432, 0);
                f = 16;
                String strH4 = AbstractC7896tN0.h(c2527Yh1, f, c7639sQ, R.string.settings_core_hub_maya_title, c7639sQ);
                c4506gi.a();
                DA2.b(strH4, null, C4506gi.c().p, 0L, null, null, null, Xa3.m(4), null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 12582912, 0, 65402);
                String strI5 = AbstractC5952m63.i(R.string.settings_core_about_tagline, c7639sQ);
                c4506gi.a();
                DA2.b(strI5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                float f5 = 40;
                String strH5 = AbstractC7896tN0.h(c2527Yh1, f5, c7639sQ, R.string.settings_core_about_created_by, c7639sQ);
                c4506gi.a();
                DA2.b(strH5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 4));
                c4506gi.a();
                DA2.b("The Hunter AI", null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 6, 0, 65530);
                String strH6 = AbstractC7896tN0.h(c2527Yh1, f5, c7639sQ, R.string.settings_core_about_blurb, c7639sQ);
                c4506gi.a();
                DA2.b(strH6, null, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                c7639sQ.r(true);
                mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 48);
                i2 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (z) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp2, mmA2);
                Ve3.g(c7639sQ, mp3, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
                } else {
                    AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                C6986pz0 c6986pz0S2 = AbstractC6726p03.S();
                String strI6 = AbstractC5952m63.i(R.string.settings_core_ui_language_title, c7639sQ);
                Object obj5 = BG2.a;
                C8128uE0 c8128uE1 = EnumC8942xG2.P;
                String strA2 = BG2.a(context);
                c8128uE1.getClass();
                EnumC8942xG2 enumC8942xG2F2 = C8128uE0.f(strA2);
                if (enumC8942xG2F2 != null) {
                }
                c7639sQ.b0(1658561044);
                if (strC == null) {
                    strJ = AbstractC5952m63.j(R.string.settings_core_ui_language_follow, new Object[]{AbstractC8229uc3.c(BG2.e(context))}, c7639sQ);
                } else {
                    strJ = strC;
                }
                c7639sQ.r(false);
                c7639sQ.b0(1658568754);
                zG = c7639sQ.g(interfaceC6123mk2);
                objQ = c7639sQ.Q();
                C6536oI c6536oI3 = C6300nQ.a;
                if (zG) {
                    objQ = new r(interfaceC6123mk2, 2);
                    c7639sQ.l0(objQ);
                } else {
                    objQ = new r(interfaceC6123mk2, 2);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                AbstractC2904ai3.h(c6986pz0S2, strI6, strJ, (InterfaceC0035Ai0) objQ, null, 0L, "about.ui_language", c7639sQ, 1572864);
                float f6 = 12;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f6));
                c6986pz0B = AbstractC4882i63.P;
                if (c6986pz0B == null) {
                    C6450nz0 c6450nz1 = new C6450nz0("Rounded.Movie", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i6 = ZJ2.a;
                    C0453Ei2 c0453Ei3 = new C0453Ei2(C8427vM.b);
                    C0724Gy1 c0724Gy1D2 = NK.d(18.0f, 4.0f, 1.82f, 3.64f);
                    c0724Gy1D2.d(0.08f, 0.16f, -0.04f, 0.36f, -0.22f, 0.36f);
                    c0724Gy1D2.f(-1.98f);
                    c0724Gy1D2.d(-0.38f, 0.0f, -0.73f, -0.21f, -0.89f, -0.55f);
                    c0724Gy1D2.g(15.0f, 4.0f);
                    c0724Gy1D2.f(-2.0f);
                    c0724Gy1D2.h(1.82f, 3.64f);
                    c0724Gy1D2.d(0.08f, 0.16f, -0.04f, 0.36f, -0.22f, 0.36f);
                    c0724Gy1D2.f(-1.98f);
                    c0724Gy1D2.d(-0.38f, 0.0f, -0.73f, -0.21f, -0.89f, -0.55f);
                    c0724Gy1D2.g(10.0f, 4.0f);
                    c0724Gy1D2.e(8.0f);
                    c0724Gy1D2.h(1.82f, 3.64f);
                    c0724Gy1D2.d(0.08f, 0.16f, -0.04f, 0.36f, -0.22f, 0.36f);
                    c0724Gy1D2.e(7.62f);
                    c0724Gy1D2.d(-0.38f, 0.0f, -0.73f, -0.21f, -0.9f, -0.55f);
                    c0724Gy1D2.g(5.0f, 4.0f);
                    c0724Gy1D2.e(4.0f);
                    c0724Gy1D2.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    c0724Gy1D2.m(12.0f);
                    c0724Gy1D2.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    c0724Gy1D2.f(16.0f);
                    c0724Gy1D2.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    c0724Gy1D2.l(5.0f);
                    c0724Gy1D2.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    c0724Gy1D2.f(-3.0f);
                    c0724Gy1D2.b();
                    C6450nz0.a(c6450nz1, c0724Gy1D2.O, "", c0453Ei3, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c6986pz0B = c6450nz1.b();
                    AbstractC4882i63.P = c6986pz0B;
                }
                AbstractC2904ai3.h(c6986pz0B, AbstractC5952m63.i(R.string.shell_intro_replay_title, c7639sQ), AbstractC5952m63.i(R.string.shell_intro_replay_sub, c7639sQ), C7792t.Q, null, 0L, "about.intro_film", c7639sQ, 1575936);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f6));
                C6986pz0 c6986pz0C2 = Z03.c();
                String strI7 = AbstractC5952m63.i(R.string.settings_core_oss_title, c7639sQ);
                String strI8 = AbstractC5952m63.i(R.string.settings_core_oss_sub, c7639sQ);
                c7639sQ.b0(1658607248);
                zG2 = c7639sQ.g(interfaceC6123mk1);
                objQ2 = c7639sQ.Q();
                if (zG2) {
                    objQ2 = new r(interfaceC6123mk1, 3);
                    c7639sQ.l0(objQ2);
                } else {
                    objQ2 = new r(interfaceC6123mk1, 3);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                AbstractC2904ai3.h(c6986pz0C2, strI7, strI8, (InterfaceC0035Ai0) objQ2, null, 0L, "about.licences", c7639sQ, 1572864);
                String str2 = "v5.2.73  •  " + AbstractC7896tN0.h(c2527Yh1, f, c7639sQ, R.string.settings_core_about_powered_by, c7639sQ);
                c4506gi.a();
                DA2.b(str2, null, C8427vM.b(0.5f, C4506gi.c().q), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.r(true);
                c7639sQ.r(true);
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_core_tap_receive_label, c7639sQ2), ((Boolean) interfaceC6123mk2.getValue()).booleanValue(), new J3(i3, interfaceC6123mk2, context), AbstractC5952m63.i(R.string.settings_core_tap_receive_label_sub, c7639sQ2), null, ((Boolean) interfaceC6123mk1.getValue()).booleanValue(), "behaviour.tap_receive", c7639sQ2, 1572864, 16);
                }
                return ug3;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    String strI9 = AbstractC5952m63.i(R.string.settings_safety_screenlock_swipe_body, c7639sQ3);
                    ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI9, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ3, 0, 0, 65530);
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh2, AbstractC7156qc1.c));
                    c7639sQ3.b0(1848050119);
                    EnumC4274fq2[] enumC4274fq2ArrValues = EnumC4274fq2.values();
                    int length = enumC4274fq2ArrValues.length;
                    for (int i7 = 0; i7 < length; i7++) {
                        EnumC4274fq2 enumC4274fq2 = enumC4274fq2ArrValues[i7];
                        String str3 = enumC4274fq2.P;
                        InterfaceC6123mk1 interfaceC6123mk3 = this.Q;
                        AbstractC2904ai3.e(str3, enumC4274fq2.S, ((EnumC4274fq2) interfaceC6123mk3.getValue()) == enumC4274fq2, new C1591Ph1(enumC4274fq2, this.S, interfaceC6123mk3, this.R, 6), a.q(c2527Yh2, 0.0f, 0.0f, 0.0f, AbstractC7156qc1.b, 7), false, null, null, false, null, "screenlock.swipe", c7639sQ3, 24576, 6, 992);
                    }
                    c7639sQ3.r(false);
                    String strI10 = AbstractC5952m63.i(R.string.settings_safety_screenlock_swipe_note, c7639sQ3);
                    ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI10, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ3, 0, 0, 65530);
                }
                return ug3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8060u(InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC6123mk1 interfaceC6123mk2) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.S = context;
        this.R = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8060u(Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(3);
        this.S = context;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
    }
}
