package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.graphics.a;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: Xe1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2411Xe1 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2411Xe1(int i, long j, Object obj, Object obj2, Object obj3) {
        super(3);
        this.P = i;
        this.R = obj;
        this.Q = j;
        this.S = obj2;
        this.T = obj3;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String strG;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C3952ee1 c3952ee1 = (C3952ee1) this.R;
                    String str = c3952ee1.b;
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(str, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, Xa3.m(21), 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 6, 64506);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                    int i = c7639sQ.P;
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    String str2 = c3952ee1.o;
                    if (AbstractC2894ag3.b(str2, "superseded")) {
                        strG = AbstractC7896tN0.g(c7639sQ, 2086615480, R.string.shell_yaad_hidden_replaced, c7639sQ, false);
                    } else {
                        strG = AbstractC2894ag3.b(str2, "duplicate") ? AbstractC7896tN0.g(c7639sQ, 2086618550, R.string.shell_yaad_hidden_repeat, c7639sQ, false) : AbstractC7896tN0.g(c7639sQ, 2086620917, R.string.shell_yaad_hidden_other, c7639sQ, false);
                    }
                    StringBuilder sbI = AbstractC6079mb1.i(strG, "  ·  ");
                    sbI.append((String) this.S);
                    String string = sbI.toString();
                    c4506gi.a();
                    long j = C4506gi.c().q;
                    ZA2 za2R = C6536oI.R();
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    DA2.b(string, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65528);
                    AbstractC7534s13.g(AbstractC5952m63.i(R.string.shell_yaad_restore, c7639sQ), this.Q, (InterfaceC0035Ai0) this.T, c7639sQ, 0);
                    c7639sQ.r(true);
                }
                return UG2.a;
            case 1:
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) obj;
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= c7639sQ2.g(interfaceC3170bi1) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) this.R;
                    boolean zG = c7639sQ2.g(interfaceC2232Vl2);
                    Object objQ = c7639sQ2.Q();
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new C8731wV((ME2) interfaceC2232Vl2, 10);
                        c7639sQ2.l0(objQ);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1A = a.a(interfaceC3170bi1, (InterfaceC0139Bi0) objQ);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i2 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1A);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp2);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
                    AbstractC2184Uz2.b(this.Q, (ZA2) this.S, (InterfaceC0555Fi0) this.T, c7639sQ2, 0);
                    c7639sQ2.r(true);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ3, 48);
                    int i3 = c7639sQ3.P;
                    AB1 ab1N3 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ3, c2527Yh2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    boolean z = c7639sQ3.a instanceof InterfaceC5041ii;
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD2);
                    } else {
                        c7639sQ3.o0();
                    }
                    MP mp3 = C4962iQ.f;
                    Ve3.g(c7639sQ3, mp3, c3118bX1B2);
                    MP mp4 = C4962iQ.e;
                    Ve3.g(c7639sQ3, mp4, ab1N3);
                    MP mp5 = C4962iQ.g;
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ3, i3, mp5);
                    }
                    MP mp6 = C4962iQ.d;
                    Ve3.g(c7639sQ3, mp6, interfaceC3170bi1C3);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ3, 0);
                    int i4 = c7639sQ3.P;
                    AB1 ab1N4 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ3, layoutWeightElement);
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD2);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, mp3, mmA);
                    Ve3.g(c7639sQ3, mp4, ab1N4);
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ3, i4, mp5);
                    }
                    Ve3.g(c7639sQ3, mp6, interfaceC3170bi1C4);
                    C2837aU0 c2837aU0 = (C2837aU0) this.R;
                    String str3 = c2837aU0.b;
                    C4506gi c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    DA2.b(str3, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ3, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh2, 4));
                    List list = c2837aU0.e;
                    String strH = AbstractC5952m63.h(R.plurals.shell_yaad_steps, list.size(), new Object[]{String.valueOf(list.size())}, c7639sQ3);
                    c7639sQ3.b0(-919337487);
                    int i5 = c2837aU0.g;
                    String strJ = i5 > 0 ? AbstractC5952m63.j(R.string.shell_yaad_played, new Object[]{String.valueOf(i5)}, c7639sQ3) : null;
                    c7639sQ3.r(false);
                    c7639sQ3.b0(-919331968);
                    boolean z2 = c2837aU0.i;
                    String strI = z2 ? AbstractC5952m63.i(R.string.shell_yaad_builtin, c7639sQ3) : null;
                    c7639sQ3.r(false);
                    String strQ = AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{strH, c2837aU0.d, strJ, strI}), "  ·  ", null, null, null, 62);
                    long j2 = this.Q;
                    DA2.b(strQ, null, C8427vM.b(0.85f, j2), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ3, 0, 0, 65530);
                    c7639sQ3.r(true);
                    Qg3.e(AbstractC5952m63.i(R.string.shell_yaad_play, c7639sQ3), j2, (InterfaceC0035Ai0) this.T, c7639sQ3, 0);
                    c7639sQ3.b0(-2075825066);
                    if (!z2) {
                        String strF = NK.f(c2527Yh2, 8, c7639sQ3, R.string.shell_common_delete, c7639sQ3);
                        c4506gi2.a();
                        Qg3.e(strF, C4506gi.c().q, (InterfaceC0035Ai0) this.S, c7639sQ3, 0);
                    }
                    c7639sQ3.r(false);
                    c7639sQ3.r(true);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
                    AbstractC7534s13.a(((Boolean) interfaceC6123mk1.getValue()).booleanValue(), this.Q, new I3(14, (C3639dU) ((WU) this.S), interfaceC6123mk1, (Context) this.T), c7639sQ4, 0);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(C2527Yh1.b, 1.0f);
                    InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.S, false);
                    int i6 = c7639sQ5.P;
                    AB1 ab1N5 = c7639sQ5.n();
                    InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ5, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD3 = C4962iQ.b;
                    if (!(c7639sQ5.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ5.f0();
                    if (c7639sQ5.O) {
                        c7639sQ5.m(c4643hD3);
                    } else {
                        c7639sQ5.o0();
                    }
                    Ve3.g(c7639sQ5, C4962iQ.f, interfaceC2611Zc1E2);
                    Ve3.g(c7639sQ5, C4962iQ.e, ab1N5);
                    MP mp7 = C4962iQ.g;
                    if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ5, i6, mp7);
                    }
                    Ve3.g(c7639sQ5, C4962iQ.d, interfaceC3170bi1C5);
                    String strJ2 = AbstractC5952m63.j(R.string.shell_yaad_show_more, new Object[]{String.valueOf(((C2628Zg2) this.R).size()), String.valueOf(Qg3.f((InterfaceC6123mk1) this.S))}, c7639sQ5);
                    c7639sQ5.b0(2037724408);
                    Object objQ2 = c7639sQ5.Q();
                    if (objQ2 == C6300nQ.a) {
                        objQ2 = new C5372jx2((InterfaceC6123mk1) this.T, 21);
                        c7639sQ5.l0(objQ2);
                    }
                    c7639sQ5.r(false);
                    Qg3.e(strJ2, this.Q, (InterfaceC0035Ai0) objQ2, c7639sQ5, 384);
                    c7639sQ5.r(true);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2411Xe1(long j, InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, Context context) {
        super(3);
        this.P = 3;
        this.Q = j;
        this.R = interfaceC6123mk1;
        this.S = c3639dU;
        this.T = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2411Xe1(long j, C7038q92 c7038q92, C2837aU0 c2837aU0, C1591Ph1 c1591Ph1) {
        super(3);
        this.P = 2;
        this.Q = j;
        this.T = c7038q92;
        this.R = c2837aU0;
        this.S = c1591Ph1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2411Xe1(C3952ee1 c3952ee1, String str, long j, C2397Xb c2397Xb) {
        super(3);
        this.P = 0;
        this.R = c3952ee1;
        this.S = str;
        this.Q = j;
        this.T = c2397Xb;
    }
}
