package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class X4 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X4(T40 t40, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.V = t40;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
        this.U = interfaceC6123mk5;
        this.W = interfaceC6123mk6;
        this.X = interfaceC6123mk7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C2527Yh1 c2527Yh1;
        boolean z;
        C2527Yh1 c2527Yh2;
        C2527Yh1 c2527Yh3;
        int i;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else if (((Boolean) ((InterfaceC6123mk1) this.Q).getValue()).booleanValue()) {
                    AbstractC2904ai3.j(P53.a(), AbstractC5952m63.i(R.string.settings_core_adv_typing_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_core_adv_typing_sub, c7639sQ), 0L, null, false, "typing.human", ZF2.m(-1433077276, c7639sQ, new C7530s1((InterfaceC6123mk1) this.R, (C3639dU) ((WU) this.V), (Context) this.W, (InterfaceC6123mk1) this.S, (S72) this.X, (InterfaceC6123mk1) this.T, (InterfaceC6123mk1) this.U)), c7639sQ, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ, d.f(C2527Yh1.b, 24));
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    IH.i((String) ((InterfaceC6123mk1) this.Q).getValue(), new X40((InterfaceC6123mk1) this.Q, (T40) this.V, (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.S, (InterfaceC6123mk1) this.T, (InterfaceC6123mk1) this.U, (InterfaceC6123mk1) this.W, (InterfaceC6123mk1) this.X, 1), d.d(C2527Yh1.b, 1.0f), false, false, null, null, AbstractC7631sO.c, null, null, null, null, null, false, null, null, null, false, 0, 3, null, AbstractC2904ai3.n(c7639sQ2), c7639sQ2, 12583296, 805306368, 0, 1572728);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.toolsui_market_add_symbol, c7639sQ3);
                    ZA2 za2N = C6536oI.N();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ3, 0, 0, 65530);
                    C2527Yh1 c2527Yh4 = C2527Yh1.b;
                    float f = AbstractC7156qc1.b;
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh4, f));
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.Q;
                    String str = (String) interfaceC6123mk1.getValue();
                    c7639sQ3.b0(322995094);
                    Object objQ = c7639sQ3.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = new C1770Ra0(interfaceC6123mk1, 18);
                        c7639sQ3.l0(objQ);
                    }
                    c7639sQ3.r(false);
                    FR fr = new FR(7, (InterfaceC6123mk1) this.Q, (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.S, (InterfaceC6123mk1) this.T, (C3639dU) ((WU) this.V), (C3644dV0) this.U, (Context) this.W);
                    c4506gi.a();
                    AbstractC7529s03.c(str, (InterfaceC0139Bi0) objQ, fr, C4506gi.c().k, false, null, AbstractC5952m63.i(R.string.toolsui_market_search_hint, c7639sQ3), false, 0, false, 0L, 0L, c7639sQ3, 48, 0, 4016);
                    c7639sQ3.b0(323014841);
                    if (((Boolean) ((InterfaceC6123mk1) this.R).getValue()).booleanValue()) {
                        c2527Yh1 = c2527Yh4;
                        AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, AbstractC7156qc1.c));
                        c4506gi.a();
                        AbstractC3341cM1.a(d.l(c2527Yh1, 18), C4506gi.c().k, 2, 0L, 0, c7639sQ3, 390, 24);
                    } else {
                        c2527Yh1 = c2527Yh4;
                    }
                    boolean z2 = false;
                    c7639sQ3.r(false);
                    c7639sQ3.b0(323022773);
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.S;
                    if (!AbstractC8011tn2.o((String) interfaceC6123mk2.getValue())) {
                        String str2 = (String) AbstractC6494o8.s(c2527Yh1, f, c7639sQ3, interfaceC6123mk2);
                        ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        c4506gi.a();
                        DA2.b(str2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ3, 0, 0, 65530);
                        z2 = false;
                    }
                    c7639sQ3.r(z2);
                    for (C1109Kq2 c1109Kq2 : (List) ((InterfaceC6123mk1) this.T).getValue()) {
                        C2527Yh1 c2527Yh5 = c2527Yh1;
                        AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh5, AbstractC7156qc1.b));
                        InterfaceC3170bi1 interfaceC3170bi1O = a.o(androidx.compose.foundation.a.e(d.d(c2527Yh5, 1.0f), false, null, null, new C6727p1((HV0) ((InterfaceC0555Fi0) this.X), c1109Kq2, (Context) this.W, (InterfaceC6123mk1) this.T, (InterfaceC6123mk1) this.Q, (InterfaceC6123mk1) this.S), 7), 0.0f, AbstractC7156qc1.a, 1);
                        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ3, 48);
                        int i2 = c7639sQ3.P;
                        AB1 ab1N = c7639sQ3.n();
                        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1O);
                        InterfaceC5228jQ.g.getClass();
                        C4643hD0 c4643hD0 = C4962iQ.b;
                        boolean z3 = c7639sQ3.a instanceof InterfaceC5041ii;
                        if (!z3) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ3.f0();
                        if (c7639sQ3.O) {
                            c7639sQ3.m(c4643hD0);
                        } else {
                            c7639sQ3.o0();
                        }
                        MP mp = C4962iQ.f;
                        Ve3.g(c7639sQ3, mp, c3118bX1B);
                        MP mp2 = C4962iQ.e;
                        Ve3.g(c7639sQ3, mp2, ab1N);
                        MP mp3 = C4962iQ.g;
                        if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i2))) {
                            AbstractC6494o8.n(i2, c7639sQ3, i2, mp3);
                        }
                        MP mp4 = C4962iQ.d;
                        Ve3.g(c7639sQ3, mp4, interfaceC3170bi1C);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ3, 0);
                        int i3 = c7639sQ3.P;
                        AB1 ab1N2 = c7639sQ3.n();
                        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ3, layoutWeightElement);
                        if (!z3) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ3.f0();
                        if (c7639sQ3.O) {
                            c7639sQ3.m(c4643hD0);
                        } else {
                            c7639sQ3.o0();
                        }
                        Ve3.g(c7639sQ3, mp, mmA);
                        Ve3.g(c7639sQ3, mp2, ab1N2);
                        if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i3))) {
                            AbstractC6494o8.n(i3, c7639sQ3, i3, mp3);
                        }
                        Ve3.g(c7639sQ3, mp4, interfaceC3170bi1C2);
                        String str3 = c1109Kq2.a;
                        ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                        C4506gi.a.a();
                        DA2.b(str3, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ3, 0, 0, 65530);
                        List listI = AbstractC6820pM.i(c1109Kq2.b, c1109Kq2.c);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj4 : listI) {
                            if (!AbstractC8011tn2.o((String) obj4)) {
                                arrayList.add(obj4);
                            }
                        }
                        String strQ = AbstractC6552oM.Q(arrayList, " · ", null, null, null, 62);
                        ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi c4506gi2 = C4506gi.a;
                        c4506gi2.a();
                        DA2.b(strQ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B2, c7639sQ3, 0, 3072, 57338);
                        c7639sQ3.r(true);
                        C6986pz0 c6986pz0E = AbstractC6726p03.e();
                        c4506gi2.a();
                        AbstractC3760dw0.a(c6986pz0E, null, d.l(c2527Yh5, 18), C4506gi.c().k, c7639sQ3, 432, 0);
                        c7639sQ3.r(true);
                        c2527Yh1 = c2527Yh5;
                    }
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_screenlock_pin_intro, c7639sQ4);
                    ZA2 za2B3 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ4, 0, 0, 65530);
                    C2527Yh1 c2527Yh6 = C2527Yh1.b;
                    float f2 = AbstractC7156qc1.c;
                    AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh6, f2));
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.Q;
                    String str4 = (String) interfaceC6123mk3.getValue();
                    C0412Dy1 c0412Dy1 = new C0412Dy1();
                    C9476zG0 c9476zG0 = new C9476zG0(0, null, 8, 0, 123);
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ4);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh6, 1.0f);
                    c7639sQ4.b0(-1477357758);
                    Object objQ2 = c7639sQ4.Q();
                    if (objQ2 == C6300nQ.a) {
                        objQ2 = new C6201n3(interfaceC6123mk3, (InterfaceC6123mk1) this.R, 12);
                        c7639sQ4.l0(objQ2);
                    }
                    c7639sQ4.r(false);
                    IH.i(str4, (InterfaceC0139Bi0) objQ2, interfaceC3170bi1D, false, false, null, null, AbstractC6028mP.a, null, null, null, null, null, false, c0412Dy1, c9476zG0, null, true, 0, 0, null, c1041Jz2N, c7639sQ4, 12583344, 12779520, 0, 1916792);
                    AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh6, f2));
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ4, 0);
                    int i4 = c7639sQ4.P;
                    AB1 ab1N3 = c7639sQ4.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ4, c2527Yh6);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    if (!(c7639sQ4.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ4.f0();
                    if (c7639sQ4.O) {
                        c7639sQ4.m(c4643hD1);
                    } else {
                        c7639sQ4.o0();
                    }
                    Ve3.g(c7639sQ4, C4962iQ.f, c3118bX1B2);
                    Ve3.g(c7639sQ4, C4962iQ.e, ab1N3);
                    MP mp5 = C4962iQ.g;
                    if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ4, i4, mp5);
                    }
                    Ve3.g(c7639sQ4, C4962iQ.d, interfaceC3170bi1C3);
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_screenlock_save_pin, c7639sQ4);
                    boolean z4 = ((String) interfaceC6123mk3.getValue()).length() > 0;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    Context context = (Context) this.W;
                    InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) this.R;
                    InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) this.S;
                    InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) this.T;
                    InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) this.U;
                    InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) this.V;
                    AbstractC3248c11.a(strI3, new C3512d02(context, interfaceC6123mk3, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk7, interfaceC6123mk8, 0), layoutWeightElement2, null, z4, 0L, c7639sQ4, 0, 40);
                    c7639sQ4.b0(-288500893);
                    if (((String) interfaceC6123mk6.getValue()).length() > 0) {
                        String strF = NK.f(c2527Yh6, f2, c7639sQ4, R.string.settings_safety_screenlock_clear_pin, c7639sQ4);
                        C3512d02 c3512d02 = new C3512d02(context, interfaceC6123mk6, interfaceC6123mk3, (InterfaceC6123mk1) this.X, interfaceC6123mk8, interfaceC6123mk4, interfaceC6123mk5, 1);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        z = true;
                        AbstractC3248c11.c(strF, c3512d02, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), null, false, 0L, c7639sQ4, 0, 56);
                    } else {
                        z = true;
                    }
                    c7639sQ4.r(false);
                    c7639sQ4.r(z);
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    AbstractC8575vu2 abstractC8575vu2 = (AbstractC8575vu2) this.Q;
                    C6968pu2 c6968pu2 = (C6968pu2) abstractC8575vu2;
                    String str5 = c6968pu2.d;
                    C6536oI c6536oI = C6300nQ.a;
                    EnumC3746ds2 enumC3746ds2 = (EnumC3746ds2) this.T;
                    InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) this.S;
                    Integer num = (Integer) this.R;
                    if (str5 == null || num == null) {
                        c7639sQ5.b0(1575243017);
                        c7639sQ5.b0(-1888840728);
                        if (num != null && AbstractC1536Ot2.a.contains(enumC3746ds2)) {
                            String strI4 = AbstractC5952m63.i(num.intValue(), c7639sQ5);
                            c7639sQ5.b0(-1888837406);
                            boolean zG = c7639sQ5.g(interfaceC0555Fi0) | c7639sQ5.g(abstractC8575vu2);
                            Object objQ3 = c7639sQ5.Q();
                            if (zG || objQ3 == c6536oI) {
                                objQ3 = new C1432Nt2((C1224Lt2) interfaceC0555Fi0, abstractC8575vu2, 1);
                                c7639sQ5.l0(objQ3);
                            }
                            c7639sQ5.r(false);
                            AbstractC9647zu2.c(strI4, (InterfaceC0035Ai0) objQ3, c7639sQ5, 0);
                        }
                        c7639sQ5.r(false);
                        c7639sQ5.b0(-1888834695);
                        if (c6968pu2.b > 0) {
                            AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_open, c7639sQ5), (InterfaceC0035Ai0) this.W, c7639sQ5, 0);
                        }
                        c7639sQ5.r(false);
                        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.X;
                        if (num == null || !AbstractC1536Ot2.a.contains(enumC3746ds2)) {
                            c7639sQ5.b0(-1888826588);
                            AbstractC9647zu2.c(AbstractC5952m63.i(R.string.system_tapsend_close, c7639sQ5), interfaceC0035Ai0, c7639sQ5, 0);
                            c7639sQ5.r(false);
                        } else {
                            c7639sQ5.b0(-1888829722);
                            AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_close, c7639sQ5), interfaceC0035Ai0, c7639sQ5, 0);
                            c7639sQ5.r(false);
                        }
                        c7639sQ5.r(false);
                    } else {
                        c7639sQ5.b0(1574780094);
                        String strI5 = AbstractC5952m63.i(num.intValue(), c7639sQ5);
                        c7639sQ5.b0(-1888861776);
                        boolean zG2 = c7639sQ5.g(interfaceC0555Fi0) | c7639sQ5.g(abstractC8575vu2);
                        Object objQ4 = c7639sQ5.Q();
                        if (zG2 || objQ4 == c6536oI) {
                            objQ4 = new C1432Nt2((C1224Lt2) interfaceC0555Fi0, abstractC8575vu2, 0);
                            c7639sQ5.l0(objQ4);
                        }
                        c7639sQ5.r(false);
                        AbstractC9647zu2.c(strI5, (InterfaceC0035Ai0) objQ4, c7639sQ5, 0);
                        c7639sQ5.b0(-1888859371);
                        if (enumC3746ds2 != EnumC3746ds2.P) {
                            String strI6 = AbstractC5952m63.i(R.string.system_tapsend_retry, c7639sQ5);
                            c7639sQ5.b0(-1888855646);
                            InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.U;
                            boolean zG3 = c7639sQ5.g(interfaceC0139Bi0) | c7639sQ5.g(abstractC8575vu2);
                            Object objQ5 = c7639sQ5.Q();
                            if (zG3 || objQ5 == c6536oI) {
                                objQ5 = new C1328Mt2((C1121Kt2) interfaceC0139Bi0, abstractC8575vu2, 2);
                                c7639sQ5.l0(objQ5);
                            }
                            c7639sQ5.r(false);
                            AbstractC9647zu2.d(strI6, (InterfaceC0035Ai0) objQ5, c7639sQ5, 0);
                        }
                        c7639sQ5.r(false);
                        String strI7 = AbstractC5952m63.i(R.string.system_tapsend_reject, c7639sQ5);
                        c7639sQ5.b0(-1888851038);
                        InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) this.V;
                        boolean zG4 = c7639sQ5.g(interfaceC0139Bi1) | c7639sQ5.g(abstractC8575vu2);
                        Object objQ6 = c7639sQ5.Q();
                        if (zG4 || objQ6 == c6536oI) {
                            objQ6 = new C1328Mt2((C1121Kt2) interfaceC0139Bi1, abstractC8575vu2, 3);
                            c7639sQ5.l0(objQ6);
                        }
                        c7639sQ5.r(false);
                        AbstractC9647zu2.d(strI7, (InterfaceC0035Ai0) objQ6, c7639sQ5, 0);
                        c7639sQ5.r(false);
                    }
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    AbstractC2904ai3.b(0, 2, c7639sQ6, null, AbstractC5952m63.i(R.string.settings_safety_wagroups_name_label, c7639sQ6));
                    InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) this.Q;
                    String str6 = (String) interfaceC6123mk9.getValue();
                    C1041Jz2 c1041Jz2N2 = AbstractC2904ai3.n(c7639sQ6);
                    C2527Yh1 c2527Yh7 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh7, 1.0f);
                    c7639sQ6.b0(127988653);
                    boolean zG5 = c7639sQ6.g(interfaceC6123mk9);
                    Object objQ7 = c7639sQ6.Q();
                    C6536oI c6536oI2 = C6300nQ.a;
                    if (zG5 || objQ7 == c6536oI2) {
                        objQ7 = new C3819e82(interfaceC6123mk9, 22);
                        c7639sQ6.l0(objQ7);
                    }
                    c7639sQ6.r(false);
                    IH.i(str6, (InterfaceC0139Bi0) objQ7, interfaceC3170bi1D2, false, false, null, null, QP.e, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N2, c7639sQ6, 12583296, 12582912, 0, 1965944);
                    float f3 = 14;
                    AbstractC2904ai3.b(0, 2, c7639sQ6, null, PU1.d(c2527Yh7, f3, c7639sQ6, R.string.settings_safety_wagroups_send_to_label, c7639sQ6));
                    InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) this.R;
                    String str7 = (String) interfaceC6123mk10.getValue();
                    C1041Jz2 c1041Jz2N3 = AbstractC2904ai3.n(c7639sQ6);
                    InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh7, 1.0f);
                    c7639sQ6.b0(128001774);
                    boolean zG6 = c7639sQ6.g(interfaceC6123mk10);
                    Object objQ8 = c7639sQ6.Q();
                    if (zG6 || objQ8 == c6536oI2) {
                        objQ8 = new C3819e82(interfaceC6123mk10, 23);
                        c7639sQ6.l0(objQ8);
                    }
                    c7639sQ6.r(false);
                    List list = (List) this.T;
                    IH.i(str7, (InterfaceC0139Bi0) objQ8, interfaceC3170bi1D3, false, false, null, null, ZF2.m(-627015606, c7639sQ6, new C9216yI0(2, list)), null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N3, c7639sQ6, 12583296, 12582912, 0, 1965944);
                    c7639sQ6.b0(128009666);
                    if (!list.isEmpty()) {
                        c2527Yh2 = c2527Yh7;
                        AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh2, 8));
                        AbstractC3956ef0.a(null, AbstractC8255ui.g(6), null, 0, 0, null, ZF2.m(-1857673324, c7639sQ6, new C3562dA2(6, list, interfaceC6123mk10)), c7639sQ6, 1572912, 61);
                    } else {
                        c2527Yh2 = c2527Yh7;
                    }
                    c7639sQ6.r(false);
                    AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh2, f3));
                    AbstractC2904ai3.b(0, 2, c7639sQ6, null, AbstractC5952m63.i(R.string.settings_safety_wagroups_message_label, c7639sQ6));
                    InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) this.S;
                    String str8 = (String) interfaceC6123mk11.getValue();
                    C1041Jz2 c1041Jz2N4 = AbstractC2904ai3.n(c7639sQ6);
                    InterfaceC3170bi1 interfaceC3170bi1D4 = d.d(c2527Yh2, 1.0f);
                    c7639sQ6.b0(128026257);
                    boolean zG7 = c7639sQ6.g(interfaceC6123mk11);
                    Object objQ9 = c7639sQ6.Q();
                    if (zG7 || objQ9 == c6536oI2) {
                        objQ9 = new C3819e82(interfaceC6123mk11, 24);
                        c7639sQ6.l0(objQ9);
                    }
                    c7639sQ6.r(false);
                    C2527Yh1 c2527Yh8 = c2527Yh2;
                    IH.i(str8, (InterfaceC0139Bi0) objQ9, interfaceC3170bi1D4, false, false, null, null, QP.f, null, null, null, null, null, false, null, null, null, false, 0, 5, null, c1041Jz2N4, c7639sQ6, 12583296, 805306368, 0, 1572728);
                    float f4 = 10;
                    AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh8, f4));
                    List list2 = (List) this.U;
                    if (list2.isEmpty()) {
                        c7639sQ6.b0(-325753830);
                        AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_safety_wagroups_no_placeholders, c7639sQ6), null, EnumC4567gx.P, c7639sQ6, 384, 2);
                        c7639sQ6.r(false);
                        i = 0;
                        c2527Yh3 = c2527Yh8;
                    } else {
                        c7639sQ6.b0(-325563583);
                        String strI8 = AbstractC5952m63.i(R.string.settings_safety_wagroups_will_ask, c7639sQ6);
                        ZA2 za2B4 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strI8, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B4, c7639sQ6, 0, 0, 65530);
                        float f5 = 6;
                        c2527Yh3 = c2527Yh8;
                        AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh3, f5));
                        AbstractC3956ef0.a(null, AbstractC8255ui.g(f5), null, 0, 0, null, ZF2.m(1378634516, c7639sQ6, new C6947pp1(1, list2)), c7639sQ6, 1572912, 61);
                        i = 0;
                        c7639sQ6.r(false);
                    }
                    AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh3, 16));
                    C3118bX1 c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ6, i);
                    int i5 = c7639sQ6.P;
                    AB1 ab1N4 = c7639sQ6.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ6, c2527Yh3);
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
                    Ve3.g(c7639sQ6, C4962iQ.f, c3118bX1B3);
                    Ve3.g(c7639sQ6, C4962iQ.e, ab1N4);
                    MP mp6 = C4962iQ.g;
                    if (c7639sQ6.O || !AbstractC2894ag3.b(c7639sQ6.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ6, i5, mp6);
                    }
                    Ve3.g(c7639sQ6, C4962iQ.d, interfaceC3170bi1C4);
                    String strI9 = AbstractC5952m63.i(R.string.settings_safety_wagroups_save_format, c7639sQ6);
                    C6986pz0 c6986pz0N = AbstractC6726p03.n();
                    boolean z5 = !AbstractC8011tn2.o((String) interfaceC6123mk9.getValue());
                    InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) this.R;
                    InterfaceC6123mk1 interfaceC6123mk13 = (InterfaceC6123mk1) this.S;
                    AbstractC3248c11.a(strI9, new C2397Xb((C5670l4) ((InterfaceC0139Bi0) this.W), (C9529zT1) this.X, interfaceC6123mk9, interfaceC6123mk12, interfaceC6123mk13, 26), null, c6986pz0N, (z5 && (AbstractC8011tn2.o((String) interfaceC6123mk12.getValue()) ^ true) && (AbstractC8011tn2.o((String) interfaceC6123mk13.getValue()) ^ true)) ? 1 : i, 0L, c7639sQ6, 0, 36);
                    AbstractC4857i13.a(c7639sQ6, d.p(c2527Yh3, f4));
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ6), (InterfaceC0035Ai0) this.V, null, null, false, 0L, c7639sQ6, 0, 60);
                    c7639sQ6.r(true);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X4(InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C3644dV0 c3644dV0, Context context, InterfaceC6123mk1 interfaceC6123mk4, HV0 hv0) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.V = c3639dU;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.U = c3644dV0;
        this.W = context;
        this.T = interfaceC6123mk4;
        this.X = hv0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X4(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C3639dU c3639dU, Context context, InterfaceC6123mk1 interfaceC6123mk3, S72 s72, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.V = c3639dU;
        this.W = context;
        this.S = interfaceC6123mk3;
        this.X = s72;
        this.T = interfaceC6123mk4;
        this.U = interfaceC6123mk5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X4(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, Context context) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.W = context;
        this.S = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
        this.U = interfaceC6123mk5;
        this.V = interfaceC6123mk6;
        this.X = interfaceC6123mk7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X4(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, List list, InterfaceC6123mk1 interfaceC6123mk3, List list2, InterfaceC0035Ai0 interfaceC0035Ai0, C5670l4 c5670l4, C9529zT1 c9529zT1) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.T = list;
        this.S = interfaceC6123mk3;
        this.U = list2;
        this.V = interfaceC0035Ai0;
        this.W = c5670l4;
        this.X = c9529zT1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X4(AbstractC8575vu2 abstractC8575vu2, Integer num, C1224Lt2 c1224Lt2, EnumC3746ds2 enumC3746ds2, C1121Kt2 c1121Kt2, C1121Kt2 c1121Kt3, C1017Jt2 c1017Jt2, C1017Jt2 c1017Jt3) {
        super(3);
        this.Q = abstractC8575vu2;
        this.R = num;
        this.S = c1224Lt2;
        this.T = enumC3746ds2;
        this.U = c1121Kt2;
        this.V = c1121Kt3;
        this.W = c1017Jt2;
        this.X = c1017Jt3;
    }
}
