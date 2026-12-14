package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class FF1 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ List P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC0139Bi0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FF1(List list, boolean z, String str, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(4);
        this.P = list;
        this.Q = z;
        this.R = str;
        this.S = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        GJ0 gj0 = (GJ0) obj;
        int iIntValue = ((Number) obj2).intValue();
        C7639sQ c7639sQ = (C7639sQ) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (c7639sQ.g(gj0) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= c7639sQ.e(iIntValue) ? 32 : 16;
        }
        if ((i & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String str = (String) this.P.get(iIntValue);
            c7639sQ.b0(-1434795143);
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(d.l(C2527Yh1.b, AbstractC0039Aj0.V0), C0247Cj0.c, RW1.a);
            C6058mW1 c6058mW1 = new C6058mW1(0);
            c7639sQ.b0(369365244);
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.S;
            boolean zG = c7639sQ.g(interfaceC0139Bi0) | c7639sQ.g(str);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C6406no0(2, str, interfaceC0139Bi0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC3172bi3.a(interfaceC3170bi1B, new C6484o6(this.Q, this.R, c6058mW1, (InterfaceC0035Ai0) objQ));
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i2 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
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
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            DA2.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.W, c7639sQ, 0, 1572864, 65534);
            c7639sQ.r(true);
            c7639sQ.r(false);
        }
        return UG2.a;
    }
}
