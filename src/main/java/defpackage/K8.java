package defpackage;

import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.a;

/* JADX INFO: loaded from: classes.dex */
public final class K8 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC0555Fi0 P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ long U;
    public final /* synthetic */ long V;
    public final /* synthetic */ InterfaceC0555Fi0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K8(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0555Fi0 interfaceC0555Fi2, long j, long j2, long j3, long j4, JN jn) {
        super(2);
        this.P = interfaceC0555Fi0;
        this.Q = interfaceC0555Fi1;
        this.R = interfaceC0555Fi2;
        this.S = j;
        this.T = j2;
        this.U = j3;
        this.V = j4;
        this.W = jn;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = 1;
        int i2 = 0;
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1L = a.l(C2527Yh1.b, U8.e);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            c7639sQ.b0(-1924971291);
            InterfaceC0555Fi0 interfaceC0555Fi0 = this.P;
            if (interfaceC0555Fi0 != null) {
                AbstractC4242fi3.a(RS.a.a(new C8427vM(this.S)), ZF2.m(934657765, c7639sQ, new I8(interfaceC0555Fi0, i2)), c7639sQ, 56);
            }
            c7639sQ.r(false);
            c7639sQ.b0(-1924961479);
            InterfaceC0555Fi0 interfaceC0555Fi1 = this.Q;
            if (interfaceC0555Fi1 != null) {
                AbstractC4227ff3.a(this.T, AbstractC7602sG2.a(XZ.c, c7639sQ), ZF2.m(434448772, c7639sQ, new J8(interfaceC0555Fi0, interfaceC0555Fi1, i2)), c7639sQ, 384);
            }
            c7639sQ.r(false);
            c7639sQ.b0(-1924936431);
            InterfaceC0555Fi0 interfaceC0555Fi2 = this.R;
            if (interfaceC0555Fi2 != null) {
                AbstractC4227ff3.a(this.U, AbstractC7602sG2.a(XZ.e, c7639sQ), ZF2.m(-796843771, c7639sQ, new I8(interfaceC0555Fi2, i)), c7639sQ, 384);
            }
            c7639sQ.r(false);
            HorizontalAlignElement horizontalAlignElement = new HorizontalAlignElement(C8289uq0.c0);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i4 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, horizontalAlignElement);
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
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            int i5 = XZ.a;
            AbstractC4227ff3.a(this.V, AbstractC7602sG2.a(10, c7639sQ), this.W, c7639sQ, 0);
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        return UG2.a;
    }
}
