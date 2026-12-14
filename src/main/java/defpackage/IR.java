package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class IR extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ WU W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IR(C8715wR c8715wR, C8983xR c8983xR, C8179uR c8179uR, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, C3639dU c3639dU, Context context, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6) {
        super(3);
        this.Y = c8715wR;
        this.Z = c8983xR;
        this.a0 = c8179uR;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
        this.W = c3639dU;
        this.X = context;
        this.b0 = interfaceC0035Ai0;
        this.U = interfaceC6123mk5;
        this.V = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1Q = a.q(a.o(Dg3.i(AbstractC9058xh3.d(Dg3.h(d.d(c2527Yh1, 1.0f)), AbstractC9058xh3.c(0, c7639sQ, 0, 1))), AbstractC7156qc1.e, 0.0f, 2), 0.0f, 0.0f, 0.0f, AbstractC7156qc1.g, 7);
                    C6536oI c6536oI = AbstractC8255ui.c;
                    C1206Lp c1206Lp = C8289uq0.a0;
                    MM mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
                    int i = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                    int i2 = c7639sQ.P;
                    AB1 ab1N2 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    C8715wR c8715wR = (C8715wR) this.Y;
                    AbstractC5312ji3.c(c8715wR, 48, c7639sQ, 56, 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.c));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
                    int i3 = c7639sQ.P;
                    AB1 ab1N3 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                    ZA2 za2S = C6536oI.S();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(c8715wR.b, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2S, c7639sQ, 0, 0, 65530);
                    C8983xR c8983xR = (C8983xR) this.Z;
                    String str = c8983xR.c;
                    if (str == null) {
                        str = c8715wR.e;
                    }
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    boolean z2 = c8983xR.b;
                    if (z2) {
                        c4506gi.a();
                        j = C4506gi.c().n;
                    } else {
                        c4506gi.a();
                        j = C4506gi.c().q;
                    }
                    DA2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                    String strH = AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.f, c7639sQ, R.string.shell_conn_what_maya_can_do, c7639sQ);
                    ZA2 za2P = C6536oI.P();
                    c4506gi.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65530);
                    float f = AbstractC7156qc1.b;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                    AbstractC4743hb3.b(null, null, null, 0L, null, 0.0f, null, ZF2.m(-1913427743, c7639sQ, new GR(c8715wR, 0)), c7639sQ, 12582912, 127);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.d));
                    AbstractC2904ai3.a(c8715wR.g, null, EnumC4567gx.O, c7639sQ, 384, 2);
                    c7639sQ.b0(-1611440892);
                    String str2 = c8715wR.l;
                    if (str2 != null) {
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                        AbstractC2904ai3.a(str2, null, EnumC4567gx.P, c7639sQ, 384, 2);
                    }
                    c7639sQ.r(false);
                    C6536oI c6536oI2 = C6300nQ.a;
                    C8179uR c8179uR = (C8179uR) this.a0;
                    InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                    InterfaceC6123mk1 interfaceC6123mk2 = this.T;
                    WU wu = this.W;
                    Context context = this.X;
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.b0;
                    if (z2) {
                        c7639sQ.b0(1585164001);
                        boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
                        InterfaceC6123mk1 interfaceC6123mk3 = this.R;
                        boolean zBooleanValue2 = ((Boolean) interfaceC6123mk3.getValue()).booleanValue();
                        InterfaceC6123mk1 interfaceC6123mk4 = this.S;
                        String str3 = (String) interfaceC6123mk4.getValue();
                        String str4 = (String) interfaceC6123mk2.getValue();
                        String strF = c8179uR.f(c8715wR.a, "chat_name");
                        FR fr = new FR((C3639dU) wu, c8179uR, c8715wR, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk4, context, 1);
                        CR cr = new CR(c8179uR, c8715wR, context, interfaceC0035Ai0, interfaceC6123mk2, 1);
                        c7639sQ.b0(-1611372030);
                        Object objQ = c7639sQ.Q();
                        if (objQ == c6536oI2) {
                            objQ = new C7879tJ(interfaceC6123mk3, 5);
                            c7639sQ.l0(objQ);
                        }
                        c7639sQ.r(false);
                        AbstractC5312ji3.o(c8715wR, c8983xR, zBooleanValue, zBooleanValue2, str3, str4, strF, fr, cr, (InterfaceC0035Ai0) objQ, new C4595h3((Object) c8179uR, (Object) c8715wR, interfaceC0035Ai0, 15), c7639sQ, 805306440, 0);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1587469905);
                        boolean zBooleanValue3 = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
                        InterfaceC6123mk1 interfaceC6123mk5 = this.U;
                        C4698hR c4698hR = (C4698hR) interfaceC6123mk5.getValue();
                        String str5 = (String) interfaceC6123mk2.getValue();
                        InterfaceC6123mk1 interfaceC6123mk6 = this.V;
                        String str6 = (String) interfaceC6123mk6.getValue();
                        c7639sQ.b0(-1611353734);
                        Object objQ2 = c7639sQ.Q();
                        if (objQ2 == c6536oI2) {
                            objQ2 = new C7540s3(interfaceC6123mk6, 21);
                            c7639sQ.l0(objQ2);
                        }
                        c7639sQ.r(false);
                        C3639dU c3639dU = (C3639dU) wu;
                        AbstractC5312ji3.q(c8715wR, zBooleanValue3, c4698hR, str5, str6, (InterfaceC0139Bi0) objQ2, new D1(21, c8715wR, context), new CR(c8179uR, c8715wR, context, interfaceC0035Ai0, interfaceC6123mk2, 0), new C3430ch(c3639dU, c8179uR, c8715wR, interfaceC6123mk1, interfaceC6123mk2, context, interfaceC6123mk5, interfaceC0035Ai0), new FR(c3639dU, c8179uR, c8715wR, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk6, interfaceC0035Ai0, 0), c7639sQ, 196616);
                        c7639sQ.r(false);
                    }
                    c7639sQ.r(true);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else if (((Boolean) this.Q.getValue()).booleanValue()) {
                    R40 r40B = AbstractC5952m63.b(this.R, this.S, this.T, this.U, this.V, (InterfaceC6123mk1) this.Y);
                    Q40 q40D = AbstractC4346g63.d((String) this.R.getValue());
                    AbstractC2904ai3.j(AbstractC6726p03.E(), AbstractC5952m63.i(R.string.settings_safety_email_send_as_title, c7639sQ2), null, r40B.b() ? PU1.c(c7639sQ2, -1126126452, R.string.settings_safety_email_status_ready, c7639sQ2, false) : PU1.c(c7639sQ2, -1126123986, R.string.settings_safety_email_status_not_set, c7639sQ2, false), 0L, null, false, "email.send_as", ZF2.m(-74008194, c7639sQ2, new C2732a50(q40D, this.R, (InterfaceC6123mk1) this.Z, (T40) this.a0, this.Q, this.S, this.T, this.U, this.V, (InterfaceC6123mk1) this.Y, r40B, (InterfaceC6123mk1) this.b0, (C3639dU) this.W, this.X)), c7639sQ2, 113246208, 116);
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    float f2 = 16;
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f2));
                    AbstractC2904ai3.j(P53.a(), AbstractC5952m63.i(R.string.settings_safety_email_signature_title, c7639sQ2), null, AbstractC5952m63.i(R.string.settings_safety_email_signature_subtitle, c7639sQ2), 0L, null, false, "email.signature", ZF2.m(1418916341, c7639sQ2, new X4((T40) this.a0, (InterfaceC6123mk1) this.Y, this.Q, this.R, this.S, this.T, this.U, this.V)), c7639sQ2, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f2));
                    AbstractC2904ai3.j(AbstractC6726p03.f(), AbstractC5952m63.i(R.string.settings_safety_email_server_title, c7639sQ2), null, AbstractC5952m63.i(R.string.settings_safety_email_server_subtitle, c7639sQ2), 0L, null, false, "email.server", ZF2.m(2142206774, c7639sQ2, new C3534d5(q40D, this.R, this.U, (InterfaceC6123mk1) this.Z, (T40) this.a0, this.Q, this.S, this.T, this.V, (InterfaceC6123mk1) this.Y)), c7639sQ2, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 24));
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IR(C3639dU c3639dU, T40 t40, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, Context context) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
        this.U = interfaceC6123mk5;
        this.V = interfaceC6123mk6;
        this.Y = interfaceC6123mk7;
        this.Z = interfaceC6123mk8;
        this.a0 = t40;
        this.b0 = interfaceC6123mk9;
        this.W = c3639dU;
        this.X = context;
    }
}
