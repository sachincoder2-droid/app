package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Ze1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2619Ze1 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ InterfaceC0035Ai0 P;
    public final /* synthetic */ JJ2 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ int S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2619Ze1(InterfaceC0035Ai0 interfaceC0035Ai0, JJ2 jj2, String str, int i, long j) {
        super(3);
        this.P = interfaceC0035Ai0;
        this.Q = jj2;
        this.R = str;
        this.S = i;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i2 = c7639sQ.P;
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            JJ2 jj2 = this.Q;
            String str = jj2.b;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 4));
            DA2.b(AbstractC5952m63.j(R.string.shell_yaad_doc_sub, new Object[]{this.R, String.valueOf(jj2.h), String.valueOf(this.S)}, c7639sQ), null, C8427vM.b(0.85f, this.T), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            String strI = AbstractC5952m63.i(R.string.shell_common_delete, c7639sQ);
            c4506gi.a();
            AbstractC7534s13.g(strI, C4506gi.c().q, this.P, c7639sQ, 0);
            c7639sQ.r(true);
        }
        return UG2.a;
    }
}
