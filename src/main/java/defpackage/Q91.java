package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class Q91 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q91(CL1 cl1, long j, String str, C7038q92 c7038q92, C1591Ph1 c1591Ph1) {
        super(3);
        this.P = 1;
        this.T = cl1;
        this.Q = j;
        this.U = str;
        this.R = c7038q92;
        this.S = c1591Ph1;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j;
        String strConcat;
        String strJ;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    J91 j91 = (J91) this.T;
                    String str = j91.b;
                    boolean z = j91.c;
                    if (z) {
                        C4506gi.a.a();
                        j = C4506gi.c().p;
                    } else {
                        C4506gi.a.a();
                        j = C4506gi.c().q;
                    }
                    DA2.b(str, null, j, 0L, null, null, null, 0L, null, null, Xa3.m(21), 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 6, 64506);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    float f = 8;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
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
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    long j2 = C4506gi.c().p;
                    long j3 = this.Q;
                    IH.h(j91.c, (InterfaceC0139Bi0) this.U, null, null, false, AbstractC4887i73.c(j2, j3, 0L, 0L, 0L, 0L, c7639sQ, 65532), null, c7639sQ, 0, 92);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
                    String strI = AbstractC5952m63.i(z ? R.string.shell_common_on : R.string.shell_common_off, c7639sQ);
                    long jB = C8427vM.b(0.85f, j3);
                    ZA2 za2P = C6536oI.P();
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    DA2.b(strI, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), jB, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65528);
                    AbstractC9137y03.c(AbstractC5952m63.i(R.string.shell_common_edit, c7639sQ), j3, this.R, c7639sQ, 0);
                    String strF = NK.f(c2527Yh1, 4, c7639sQ, R.string.shell_common_delete, c7639sQ);
                    c4506gi.a();
                    AbstractC9137y03.c(strF, C4506gi.c().q, this.S, c7639sQ, 0);
                    c7639sQ.r(true);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    CL1 cl1 = (CL1) this.T;
                    DA2.b(AbstractC7534s13.h(cl1.a, c7639sQ2), null, C8427vM.b(0.85f, this.Q), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ2, 0, 0, 65530);
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 2));
                    boolean zContains = GL1.c.contains(cl1.a);
                    String str2 = cl1.b;
                    if (zContains) {
                        StringBuilder sb = new StringBuilder();
                        int length = str2.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            char cCharAt = str2.charAt(i2);
                            if (Character.isLetterOrDigit(cCharAt)) {
                                sb.append(cCharAt);
                            }
                        }
                        strConcat = "•••• ".concat(AbstractC5868ln2.q0(4, sb.toString()));
                    } else {
                        strConcat = str2;
                    }
                    C4506gi c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    DA2.b(strConcat, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, Xa3.m(21), 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ2, 0, 6, 64506);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 8));
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ2, 48);
                    int i3 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh2);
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
                    Ve3.g(c7639sQ2, C4962iQ.f, c3118bX1B2);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ2, i3, mp2);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
                    String str3 = cl1.c;
                    boolean zB = AbstractC2894ag3.b(str3, "document");
                    String str4 = (String) this.U;
                    if (zB) {
                        c7639sQ2.b0(-42633654);
                        strJ = AbstractC5952m63.j(R.string.shell_yaad_source_doc, new Object[]{cl1.d, str4}, c7639sQ2);
                        c7639sQ2.r(false);
                    } else if (AbstractC2894ag3.b(str3, "inferred")) {
                        c7639sQ2.b0(-42629826);
                        strJ = AbstractC5952m63.j(R.string.shell_yaad_source_inferred, new Object[]{str4}, c7639sQ2);
                        c7639sQ2.r(false);
                    } else {
                        c7639sQ2.b0(-42627046);
                        strJ = AbstractC5952m63.j(R.string.shell_yaad_source_said, new Object[]{str4}, c7639sQ2);
                        c7639sQ2.r(false);
                    }
                    c4506gi2.a();
                    long j4 = C4506gi.c().q;
                    ZA2 za2R = C6536oI.R();
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    DA2.b(strJ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ2, 0, 0, 65528);
                    AbstractC7534s13.g(AbstractC5952m63.i(R.string.shell_common_edit, c7639sQ2), this.Q, this.R, c7639sQ2, 0);
                    String strF2 = NK.f(c2527Yh2, 4, c7639sQ2, R.string.shell_common_delete, c7639sQ2);
                    c4506gi2.a();
                    AbstractC7534s13.g(strF2, C4506gi.c().q, this.S, c7639sQ2, 0);
                    c7639sQ2.r(true);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C3952ee1 c3952ee1 = (C3952ee1) this.T;
                    String str5 = c3952ee1.b;
                    C4506gi c4506gi3 = C4506gi.a;
                    c4506gi3.a();
                    DA2.b(str5, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, Xa3.m(21), 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ3, 0, 6, 64506);
                    C2527Yh1 c2527Yh3 = C2527Yh1.b;
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh3, 8));
                    C3118bX1 c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ3, 48);
                    int i4 = c7639sQ3.P;
                    AB1 ab1N3 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ3, c2527Yh3);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    if (!(c7639sQ3.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD2);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, C4962iQ.f, c3118bX1B3);
                    Ve3.g(c7639sQ3, C4962iQ.e, ab1N3);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ3, i4, mp3);
                    }
                    Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C3);
                    StringBuilder sbI = AbstractC6079mb1.i(c3952ee1.c.toUpperCase(Locale.getDefault()), "  ·  ");
                    sbI.append((String) this.U);
                    String string = sbI.toString();
                    long j5 = this.Q;
                    long jB2 = C8427vM.b(0.85f, j5);
                    ZA2 za2R2 = C6536oI.R();
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    DA2.b(string, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), jB2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R2, c7639sQ3, 0, 0, 65528);
                    Qg3.e(AbstractC5952m63.i(R.string.shell_common_edit, c7639sQ3), j5, this.R, c7639sQ3, 0);
                    String strF3 = NK.f(c2527Yh3, 4, c7639sQ3, R.string.shell_common_delete, c7639sQ3);
                    c4506gi3.a();
                    Qg3.e(strF3, C4506gi.c().q, this.S, c7639sQ3, 0);
                    c7639sQ3.r(true);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q91(Object obj, Serializable serializable, long j, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, int i) {
        super(3);
        this.P = i;
        this.T = obj;
        this.U = serializable;
        this.Q = j;
        this.R = interfaceC0035Ai0;
        this.S = interfaceC0035Ai1;
    }
}
