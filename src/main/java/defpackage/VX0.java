package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class VX0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC2232Vl2 S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VX0(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8) {
        super(2);
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
        this.U = interfaceC6123mk5;
        this.V = interfaceC6123mk6;
        this.W = interfaceC6123mk7;
        this.X = interfaceC6123mk8;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC6622oc3.a((HF1) this.S.getValue(), new C7185qi0((C5730lH1) this.T, 3), null, c7639sQ, 0);
                    if (((List) this.R).size() > 1) {
                        AbstractC7956tb3.c(AbstractC6820pM.i(new C7477ro0(AbstractC5952m63.i(R.string.toolsui_plobby_mm_two, c7639sQ), null), new C7477ro0(AbstractC5952m63.i(R.string.toolsui_plobby_mm_four, c7639sQ), null)), ((C8322uy1) this.U).h() <= 2 ? 0 : 1, new UX0((List) this.R, (C3639dU) ((WU) this.V), (C5730lH1) this.T, (C8322uy1) this.U, (Context) this.W, (String) this.X, this.Q), null, null, c7639sQ, 0, 24);
                    }
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    c7639sQ2.b0(-1758325850);
                    InterfaceC0971Ji0 interfaceC0971Ji0 = (InterfaceC0971Ji0) this.R;
                    boolean zG = c7639sQ2.g(interfaceC0971Ji0);
                    Object objQ = c7639sQ2.Q();
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new C3430ch((C3443cj2) interfaceC0971Ji0, this.Q, (InterfaceC6123mk1) this.S, (InterfaceC6123mk1) this.T, this.U, (InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.W, (InterfaceC6123mk1) this.X, 12);
                        c7639sQ2.l0(objQ);
                    }
                    c7639sQ2.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ, null, false, null, null, null, null, null, null, AbstractC9243yP.e, c7639sQ2, 805306368, 510);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ3, 0);
                    int i = c7639sQ3.P;
                    AB1 ab1N = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z = c7639sQ3.a instanceof InterfaceC5041ii;
                    if (!z) {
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
                    Ve3.g(c7639sQ3, mp, mmA);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ3, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ3, i, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ3, mp4, interfaceC3170bi1C);
                    c7639sQ3.b0(-1249835334);
                    Object objQ2 = c7639sQ3.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    if (objQ2 == c6536oI) {
                        objQ2 = new C9176y82(this.Q, 19);
                        c7639sQ3.l0(objQ2);
                    }
                    c7639sQ3.r(false);
                    float f = 4;
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ2, a.q(c2527Yh1, 0.0f, 0.0f, 0.0f, f, 7), false, null, null, null, null, null, null, AbstractC9243yP.g, c7639sQ3, 805306422, 508);
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
                    String str = (String) interfaceC6123mk1.getValue();
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ3);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    c7639sQ3.b0(-1249822862);
                    Object objQ3 = c7639sQ3.Q();
                    if (objQ3 == c6536oI) {
                        objQ3 = new C3819e82(interfaceC6123mk1, 6);
                        c7639sQ3.l0(objQ3);
                    }
                    c7639sQ3.r(false);
                    IH.i(str, (InterfaceC0139Bi0) objQ3, interfaceC3170bi1D, false, false, null, null, AbstractC9243yP.h, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ3, 12583344, 12582912, 0, 1965944);
                    float f2 = 8;
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f2));
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.S;
                    String str2 = (String) interfaceC6123mk2.getValue();
                    C1041Jz2 c1041Jz2N2 = AbstractC2904ai3.n(c7639sQ3);
                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
                    c7639sQ3.b0(-1249809068);
                    Object objQ4 = c7639sQ3.Q();
                    if (objQ4 == c6536oI) {
                        objQ4 = new C3819e82(interfaceC6123mk2, 7);
                        c7639sQ3.l0(objQ4);
                    }
                    c7639sQ3.r(false);
                    IH.i(str2, (InterfaceC0139Bi0) objQ4, interfaceC3170bi1D2, false, false, null, null, AbstractC9243yP.i, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N2, c7639sQ3, 12583344, 12582912, 0, 1965944);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f2));
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.T;
                    String str3 = (String) interfaceC6123mk3.getValue();
                    C1041Jz2 c1041Jz2N3 = AbstractC2904ai3.n(c7639sQ3);
                    InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh1, 1.0f);
                    c7639sQ3.b0(-1249795078);
                    Object objQ5 = c7639sQ3.Q();
                    if (objQ5 == c6536oI) {
                        objQ5 = new C3819e82(interfaceC6123mk3, 8);
                        c7639sQ3.l0(objQ5);
                    }
                    c7639sQ3.r(false);
                    IH.i(str3, (InterfaceC0139Bi0) objQ5, interfaceC3170bi1D3, false, false, null, AbstractC9243yP.j, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N3, c7639sQ3, 1573296, 12582912, 0, 1966008);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, 10));
                    InterfaceC3170bi1 interfaceC3170bi1D4 = d.d(c2527Yh1, 1.0f);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ3, 48);
                    int i2 = c7639sQ3.P;
                    AB1 ab1N2 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1D4);
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD0);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, mp, c3118bX1B);
                    Ve3.g(c7639sQ3, mp2, ab1N2);
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ3, i2, mp3);
                    }
                    Ve3.g(c7639sQ3, mp4, interfaceC3170bi1C2);
                    String strI = AbstractC5952m63.i(R.string.settings_safety_sos_emergency_switch, c7639sQ3);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    long j = C4506gi.c().p;
                    ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    DA2.b(strI, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ3, 0, 0, 65528);
                    InterfaceC6123mk1 interfaceC6123mk4 = this.U;
                    boolean zBooleanValue = ((Boolean) interfaceC6123mk4.getValue()).booleanValue();
                    c7639sQ3.b0(1026020754);
                    Object objQ6 = c7639sQ3.Q();
                    if (objQ6 == c6536oI) {
                        objQ6 = new C3819e82(interfaceC6123mk4, 9);
                        c7639sQ3.l0(objQ6);
                    }
                    c7639sQ3.r(false);
                    c4506gi.a();
                    long j2 = C4506gi.c().k;
                    c4506gi.a();
                    IH.h(zBooleanValue, (InterfaceC0139Bi0) objQ6, null, null, false, AbstractC4887i73.c(j2, C8427vM.b(0.5f, C4506gi.c().k), 0L, 0L, 0L, 0L, c7639sQ3, 65532), null, c7639sQ3, 48, 92);
                    c7639sQ3.r(true);
                    String strH = AbstractC7896tN0.h(c2527Yh1, 6, c7639sQ3, R.string.settings_safety_sos_channels_label, c7639sQ3);
                    c4506gi.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ3, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f));
                    AbstractC3956ef0.a(null, AbstractC8255ui.g(f2), null, 0, 0, null, ZF2.m(-208098531, c7639sQ3, new C0162Bo((InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.W, (InterfaceC6123mk1) this.X, 1)), c7639sQ3, 1572912, 61);
                    c7639sQ3.r(true);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VX0(C3443cj2 c3443cj2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7) {
        super(2);
        this.R = c3443cj2;
        this.Q = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.W = interfaceC6123mk6;
        this.X = interfaceC6123mk7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VX0(List list, InterfaceC6123mk1 interfaceC6123mk1, C5730lH1 c5730lH1, C8322uy1 c8322uy1, C3639dU c3639dU, Context context, String str, InterfaceC6123mk1 interfaceC6123mk2) {
        super(2);
        this.R = list;
        this.S = interfaceC6123mk1;
        this.T = c5730lH1;
        this.U = c8322uy1;
        this.V = c3639dU;
        this.W = context;
        this.X = str;
        this.Q = interfaceC6123mk2;
    }
}
