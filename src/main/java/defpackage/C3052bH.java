package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: bH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3052bH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ InterfaceC0347Di0 W;
    public final /* synthetic */ InterfaceC0347Di0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3052bH(float f, C2175Ux1 c2175Ux1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, long j, JN jn, long j2) {
        super(2);
        this.P = 0;
        this.Q = f;
        this.T = c2175Ux1;
        this.U = null;
        this.V = interfaceC0555Fi0;
        this.W = interfaceC0555Fi1;
        this.R = j;
        this.X = jn;
        this.S = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v87 */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        boolean z;
        ?? r3;
        boolean z2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1L = a.l(d.b(c2527Yh1, 0.0f, this.Q, 1), (InterfaceC1967Sx1) this.T);
                    C2497Ya c2497Ya = C2497Ya.f;
                    int i = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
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
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ, mp, c2497Ya);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    c7639sQ.b0(-1293169671);
                    C1413Np c1413Np = C8289uq0.S;
                    InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) this.U;
                    InterfaceC0555Fi0 interfaceC0555Fi1 = (InterfaceC0555Fi0) this.V;
                    if (interfaceC0555Fi0 == null && interfaceC0555Fi1 == null) {
                        r3 = 0;
                    } else {
                        InterfaceC3170bi1 interfaceC3170bi1C2 = androidx.compose.ui.layout.a.c(c2527Yh1, "leadingIcon");
                        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
                        int i2 = c7639sQ.P;
                        AB1 ab1N2 = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1C2);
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
                        Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
                        Ve3.g(c7639sQ, mp2, ab1N2);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                            AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
                        }
                        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                        if (interfaceC0555Fi0 != null) {
                            c7639sQ.b0(832680499);
                            interfaceC0555Fi0.j(c7639sQ, 0);
                            c7639sQ.r(false);
                            z = false;
                        } else if (interfaceC0555Fi1 != null) {
                            c7639sQ.b0(832788565);
                            AbstractC4242fi3.a(RS.a.a(new C8427vM(this.R)), interfaceC0555Fi1, c7639sQ, 8);
                            z = false;
                            c7639sQ.r(false);
                        } else {
                            z = false;
                            c7639sQ.b0(833040347);
                            c7639sQ.r(false);
                        }
                        c7639sQ.r(true);
                        r3 = z;
                    }
                    c7639sQ.r(r3);
                    InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.ui.layout.a.c(c2527Yh1, "label"), AbstractC4390gH.a, (float) r3);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 54);
                    int i3 = c7639sQ.P;
                    AB1 ab1N3 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
                    Ve3.g(c7639sQ, mp, c3118bX1B);
                    Ve3.g(c7639sQ, mp2, ab1N3);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C4);
                    ((InterfaceC0555Fi0) this.X).j(c7639sQ, 0);
                    c7639sQ.r(true);
                    c7639sQ.b0(-1293135324);
                    InterfaceC0555Fi0 interfaceC0555Fi2 = (InterfaceC0555Fi0) this.W;
                    if (interfaceC0555Fi2 != null) {
                        InterfaceC3170bi1 interfaceC3170bi1C5 = androidx.compose.ui.layout.a.c(c2527Yh1, "trailingIcon");
                        InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                        int i4 = c7639sQ.P;
                        AB1 ab1N4 = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1C5);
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
                        Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
                        Ve3.g(c7639sQ, mp2, ab1N4);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                            AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                        }
                        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C6);
                        AbstractC4242fi3.a(RS.a.a(new C8427vM(this.S)), interfaceC0555Fi2, c7639sQ, 8);
                        z2 = true;
                        c7639sQ.r(true);
                    } else {
                        z2 = true;
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(z2);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    float f = AbstractC7156qc1.e;
                    InterfaceC3170bi1 interfaceC3170bi1H = d.h(d.d(a.o(c2527Yh2, f, 0.0f, 2), 1.0f), 0.0f, this.Q, 1);
                    C8427vM c8427vM = new C8427vM(C8427vM.b(0.45f, this.S));
                    float f2 = 8;
                    EnumC7423rc1 enumC7423rc1 = AbstractC6647oh3.g() ? EnumC7423rc1.V : EnumC7423rc1.U;
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(a.m(Va3.d(interfaceC3170bi1H, (QW1) this.T, this.R, c8427vM, f2, enumC7423rc1, (F91) this.U, C4506gi.b().P * 24, false), f), AbstractC9058xh3.c(0, c7639sQ2, 0, 1));
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i5 = c7639sQ2.P;
                    AB1 ab1N5 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C7 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    boolean z4 = c7639sQ2.a instanceof InterfaceC5041ii;
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    MP mp5 = C4962iQ.f;
                    Ve3.g(c7639sQ2, mp5, mmA);
                    MP mp6 = C4962iQ.e;
                    Ve3.g(c7639sQ2, mp6, ab1N5);
                    MP mp7 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ2, i5, mp7);
                    }
                    MP mp8 = C4962iQ.d;
                    Ve3.g(c7639sQ2, mp8, interfaceC3170bi1C7);
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ2, 48);
                    int i6 = c7639sQ2.P;
                    AB1 ab1N6 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C8 = AbstractC3172bi3.c(c7639sQ2, c2527Yh2);
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, mp5, c3118bX1B2);
                    Ve3.g(c7639sQ2, mp6, ab1N6);
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ2, i6, mp7);
                    }
                    Ve3.g(c7639sQ2, mp8, interfaceC3170bi1C8);
                    InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(c2527Yh2, 38), RW1.a);
                    long j = this.S;
                    InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1A, C8427vM.b(0.22f, j), AbstractC5416k63.a);
                    InterfaceC2611Zc1 interfaceC2611Zc1E3 = AbstractC1837Rr.e(C8289uq0.S, false);
                    int i7 = c7639sQ2.P;
                    AB1 ab1N7 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C9 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1B);
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, mp5, interfaceC2611Zc1E3);
                    Ve3.g(c7639sQ2, mp6, ab1N7);
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ2, i7, mp7);
                    }
                    Ve3.g(c7639sQ2, mp8, interfaceC3170bi1C9);
                    AbstractC3760dw0.a(Mf3.c(), null, d.l(c2527Yh2, 20), j, c7639sQ2, 432, 0);
                    c7639sQ2.r(true);
                    float f3 = AbstractC7156qc1.c;
                    String strF = NK.f(c2527Yh2, f3, c7639sQ2, R.string.shell_comp_stt_title, c7639sQ2);
                    ZA2 za2N = C6536oI.N();
                    c4506gi.a();
                    DA2.b(strF, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ2, 0, 0, 65530);
                    c7639sQ2.r(true);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f3));
                    String strI = AbstractC5952m63.i(R.string.shell_comp_stt_body, c7639sQ2);
                    ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                    c4506gi.a();
                    DA2.b(strI, null, C8427vM.b(0.92f, C4506gi.c().p), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 0, 0, 65530);
                    G03.b(1, AbstractC7896tN0.h(c2527Yh2, AbstractC7156qc1.d, c7639sQ2, R.string.shell_comp_stt_step1, c7639sQ2), j, c7639sQ2, 6);
                    G03.b(2, AbstractC5952m63.i(R.string.shell_comp_stt_step2, c7639sQ2), j, c7639sQ2, 6);
                    G03.b(3, AbstractC5952m63.i(R.string.shell_comp_stt_step3, c7639sQ2), j, c7639sQ2, 6);
                    G03.b(4, AbstractC5952m63.i(R.string.shell_comp_stt_step4, c7639sQ2), j, c7639sQ2, 6);
                    String strH = AbstractC7896tN0.h(c2527Yh2, AbstractC7156qc1.a, c7639sQ2, R.string.shell_comp_stt_billing, c7639sQ2);
                    ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ2, 0, 0, 65530);
                    AbstractC3248c11.a(AbstractC7896tN0.h(c2527Yh2, f, c7639sQ2, R.string.shell_comp_stt_get_key, c7639sQ2), new E0((Context) this.V, 16), d.d(c2527Yh2, 1.0f), AbstractC6726p03.J(), false, j, c7639sQ2, 384, 16);
                    float f4 = AbstractC7156qc1.b;
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f4));
                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh2, 1.0f);
                    C3118bX1 c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.g(f4), C8289uq0.X, c7639sQ2, 6);
                    int i8 = c7639sQ2.P;
                    AB1 ab1N8 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C10 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1D2);
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, mp5, c3118bX1B3);
                    Ve3.g(c7639sQ2, mp6, ab1N8);
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i8))) {
                        AbstractC6494o8.n(i8, c7639sQ2, i8, mp7);
                    }
                    Ve3.g(c7639sQ2, mp8, interfaceC3170bi1C10);
                    String strI2 = AbstractC5952m63.i(R.string.shell_common_where_to_paste, c7639sQ2);
                    C6986pz0 c6986pz0N0 = AbstractC6726p03.n0();
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC3248c11.c(strI2, (InterfaceC0035Ai0) this.W, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), c6986pz0N0, false, 0L, c7639sQ2, 0, 48);
                    String strI3 = AbstractC5952m63.i(R.string.shell_common_later, c7639sQ2);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC3248c11.c(strI3, (InterfaceC0035Ai0) this.X, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), null, false, 0L, c7639sQ2, 0, 56);
                    c7639sQ2.r(true);
                    c7639sQ2.r(true);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3052bH(float f, QW1 qw1, long j, long j2, F91 f91, Context context, C5533kZ0 c5533kZ0) {
        super(2);
        this.P = 1;
        C4643hD0 c4643hD0 = C4643hD0.s0;
        this.Q = f;
        this.T = qw1;
        this.R = j;
        this.S = j2;
        this.U = f91;
        this.V = context;
        this.W = c5533kZ0;
        this.X = c4643hD0;
    }
}
