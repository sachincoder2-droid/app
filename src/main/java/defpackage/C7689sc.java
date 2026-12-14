package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.draw.a;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: sc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7689sc extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7689sc(Object obj, boolean z, int i) {
        super(3);
        this.P = i;
        this.R = obj;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j;
        long j2;
        InterfaceC3170bi1 interfaceC3170bi1M;
        switch (this.P) {
            case 0:
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) obj;
                C7639sQ c7639sQ = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ.b0(-196777734);
                long j3 = ((UA2) c7639sQ.l(VA2.a)).a;
                boolean zF = c7639sQ.f(j3);
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.R;
                boolean zG = zF | c7639sQ.g(interfaceC0035Ai0);
                boolean z = this.Q;
                boolean zH = zG | c7639sQ.h(z);
                Object objQ = c7639sQ.Q();
                if (zH || objQ == C6300nQ.a) {
                    objQ = new C7421rc(j3, interfaceC0035Ai0, z);
                    c7639sQ.l0(objQ);
                }
                InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1, (InterfaceC0139Bi0) objQ);
                c7639sQ.r(false);
                return interfaceC3170bi1B;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1M2 = androidx.compose.foundation.layout.a.m(c2527Yh1, 16);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1M2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z2 = c7639sQ2.a instanceof InterfaceC5041ii;
                    if (!z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ2, mp, mmA);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ2, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ2, i, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ2, 48);
                    int i2 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                    if (!z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, mp, c3118bX1B);
                    Ve3.g(c7639sQ2, mp2, ab1N2);
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp3);
                    }
                    Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C2);
                    C6986pz0 c6986pz0U0 = AbstractC6726p03.u0();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    AbstractC3760dw0.a(c6986pz0U0, null, d.l(c2527Yh1, 18), C4506gi.c().q, c7639sQ2, 432, 0);
                    float f = 8;
                    AbstractC4857i13.a(c7639sQ2, d.l(c2527Yh1, f));
                    String strI = AbstractC5952m63.i(R.string.toolsui_code_subagent_brains, c7639sQ2);
                    c4506gi.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ2, 0, 0, 65530);
                    c7639sQ2.r(true);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                    String strG = this.Q ? AbstractC7896tN0.g(c7639sQ2, -1923044053, R.string.toolsui_code_custom_chain, c7639sQ2, false) : AbstractC7896tN0.g(c7639sQ2, -1923041620, R.string.toolsui_code_default_chain, c7639sQ2, false);
                    c4506gi.a();
                    DA2.b(strG, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                    C2527Yh1 c2527Yh2 = c2527Yh1;
                    String strH = AbstractC7896tN0.h(c2527Yh2, 6, c7639sQ2, R.string.toolsui_code_unnamed, c7639sQ2);
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_code_default_model, c7639sQ2);
                    String strI3 = AbstractC5952m63.i(R.string.toolsui_code_off, c7639sQ2);
                    c7639sQ2.b0(-1923026636);
                    int i3 = 0;
                    for (Object obj4 : (List) this.R) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        C0265Cn2 c0265Cn2 = (C0265Cn2) obj4;
                        String str = c0265Cn2.b;
                        if (AbstractC8011tn2.o(str)) {
                            str = strH;
                        }
                        String str2 = c0265Cn2.e;
                        if (AbstractC8011tn2.o(str2)) {
                            str2 = strI2;
                        }
                        boolean z3 = c0265Cn2.g;
                        String str3 = i4 + ". " + ((Object) str) + "  ·  " + ((Object) str2) + (!z3 ? AbstractC1329Mu.h("  ·  ", strI3) : "");
                        if (z3) {
                            C4506gi.a.a();
                            j = C4506gi.c().p;
                        } else {
                            C4506gi.a.a();
                            j = C4506gi.c().q;
                        }
                        DA2.b(str3, androidx.compose.foundation.layout.a.q(c2527Yh2, 0.0f, 0.0f, 0.0f, 2, 7), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 48, 0, 65528);
                        i3 = i4;
                        c2527Yh2 = c2527Yh2;
                        strI3 = strI3;
                    }
                    c7639sQ2.r(false);
                    c7639sQ2.r(true);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    AbstractC2190Vb0.f(AbstractC3707di3.d(), AbstractC5952m63.i(R.string.settings_safety_faces_pill_local, c7639sQ3), 0L, c7639sQ3, 0, 4);
                    boolean z4 = this.Q;
                    String strI4 = AbstractC5952m63.i(z4 ? R.string.settings_safety_faces_pill_model_ready : R.string.settings_safety_faces_pill_model_missing, c7639sQ3);
                    if (z4) {
                        j2 = AbstractC2190Vb0.a;
                    } else {
                        C4506gi.a.a();
                        j2 = C4506gi.c().q;
                    }
                    AbstractC2190Vb0.f(null, strI4, j2, c7639sQ3, 6, 0);
                    C2628Zg2 c2628Zg2 = (C2628Zg2) this.R;
                    AbstractC2190Vb0.f(null, AbstractC5952m63.h(R.plurals.settings_safety_faces_pill_saved, c2628Zg2.size(), new Object[]{String.valueOf(c2628Zg2.size())}, c7639sQ3), 0L, c7639sQ3, 6, 4);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    Bb3.b(((C8013to0) this.R).b, AbstractC0143Bj0.G, this.Q ? C0247Cj0.s : C0247Cj0.i, null, 0, 0L, c7639sQ4, 48, 56);
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C2527Yh1 c2527Yh3 = C2527Yh1.b;
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ5, 48);
                    int i5 = c7639sQ5.P;
                    AB1 ab1N3 = c7639sQ5.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ5, c2527Yh3);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    boolean z5 = c7639sQ5.a instanceof InterfaceC5041ii;
                    if (!z5) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ5.f0();
                    if (c7639sQ5.O) {
                        c7639sQ5.m(c4643hD1);
                    } else {
                        c7639sQ5.o0();
                    }
                    MP mp5 = C4962iQ.f;
                    Ve3.g(c7639sQ5, mp5, c3118bX1B2);
                    MP mp6 = C4962iQ.e;
                    Ve3.g(c7639sQ5, mp6, ab1N3);
                    MP mp7 = C4962iQ.g;
                    if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ5, i5, mp7);
                    }
                    MP mp8 = C4962iQ.d;
                    Ve3.g(c7639sQ5, mp8, interfaceC3170bi1C3);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA2 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ5, 0);
                    int i6 = c7639sQ5.P;
                    AB1 ab1N4 = c7639sQ5.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ5, layoutWeightElement);
                    if (!z5) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ5.f0();
                    if (c7639sQ5.O) {
                        c7639sQ5.m(c4643hD1);
                    } else {
                        c7639sQ5.o0();
                    }
                    Ve3.g(c7639sQ5, mp5, mmA2);
                    Ve3.g(c7639sQ5, mp6, ab1N4);
                    if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ5, i6, mp7);
                    }
                    Ve3.g(c7639sQ5, mp8, interfaceC3170bi1C4);
                    String strI5 = AbstractC5952m63.i(R.string.shell_yaad_autosave_title, c7639sQ5);
                    C4506gi c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    DA2.b(strI5, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ5, 0, 0, 65530);
                    String strI6 = AbstractC5952m63.i(R.string.shell_yaad_autosave_sub, c7639sQ5);
                    c4506gi2.a();
                    DA2.b(strI6, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ5, 0, 0, 65530);
                    c7639sQ5.r(true);
                    AbstractC4857i13.a(c7639sQ5, d.p(c2527Yh3, 8));
                    IH.h(this.Q, (InterfaceC0139Bi0) this.R, null, null, false, null, null, c7639sQ5, 0, 124);
                    c7639sQ5.r(true);
                }
                return UG2.a;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    boolean z6 = this.Q;
                    C2527Yh1 c2527Yh4 = C2527Yh1.b;
                    if (z6) {
                        float f2 = 8;
                        interfaceC3170bi1M = androidx.compose.foundation.layout.a.p(c2527Yh4, 16, 12, f2, f2);
                    } else {
                        interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(c2527Yh4, 16);
                    }
                    MM mmA3 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ6, 0);
                    int i7 = c7639sQ6.P;
                    AB1 ab1N5 = c7639sQ6.n();
                    InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ6, interfaceC3170bi1M);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    if (!(c7639sQ6.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ6.f0();
                    if (c7639sQ6.O) {
                        c7639sQ6.m(c4643hD2);
                    } else {
                        c7639sQ6.o0();
                    }
                    Ve3.g(c7639sQ6, C4962iQ.f, mmA3);
                    Ve3.g(c7639sQ6, C4962iQ.e, ab1N5);
                    MP mp9 = C4962iQ.g;
                    if (c7639sQ6.O || !AbstractC2894ag3.b(c7639sQ6.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ6, i7, mp9);
                    }
                    Ve3.g(c7639sQ6, C4962iQ.d, interfaceC3170bi1C5);
                    ((InterfaceC0555Fi0) this.R).j(c7639sQ6, 0);
                    c7639sQ6.r(true);
                }
                return UG2.a;
            case 6:
                C0637Gc2.a.b((C1572Pc2) obj, null, this.Q, (C0117Bc2) this.R, null, null, 0.0f, 0.0f, (C7639sQ) obj2, (((Number) obj3).intValue() & 14) | 100663296);
                return UG2.a;
            default:
                InterfaceC3385cX1 interfaceC3385cX1 = (InterfaceC3385cX1) obj;
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ7.g(interfaceC3385cX1) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    int i8 = (iIntValue & 14) | 199680;
                    AbstractC7956tb3.b(interfaceC3385cX1, AbstractC3409cc3.c(), AbstractC5952m63.i(R.string.toolsui_snakes_roll_for_me, c7639sQ7), K52.h0, this.Q, AbstractC4532go0.v, c7639sQ7, i8, 0);
                    C6986pz0 c6986pz0R0 = AbstractC6726p03.r0();
                    String strI7 = AbstractC5952m63.i(R.string.toolsui_snakes_quit, c7639sQ7);
                    c7639sQ7.b0(1518150563);
                    Object objQ2 = c7639sQ7.Q();
                    if (objQ2 == C6300nQ.a) {
                        objQ2 = new C9176y82((InterfaceC6123mk1) this.R, 16);
                        c7639sQ7.l0(objQ2);
                    }
                    c7639sQ7.r(false);
                    AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0R0, strI7, (InterfaceC0035Ai0) objQ2, false, AbstractC4532go0.w, c7639sQ7, i8, 8);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7689sc(boolean z, Object obj, int i) {
        super(3);
        this.P = i;
        this.Q = z;
        this.R = obj;
    }
}
