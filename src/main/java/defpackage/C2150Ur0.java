package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: Ur0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2150Ur0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC2232Vl2 P;
    public final /* synthetic */ InterfaceC2232Vl2 Q;
    public final /* synthetic */ EnumC4104fC1 R;
    public final /* synthetic */ EnumC5004ia1 S;
    public final /* synthetic */ EnumC6382ni1 T;
    public final /* synthetic */ float U;
    public final /* synthetic */ long V;
    public final /* synthetic */ EnumC0400Dv1 W;
    public final /* synthetic */ EnumC1543Ov1 X;
    public final /* synthetic */ C3752du0 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ InterfaceC0035Ai0 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2150Ur0(InterfaceC2232Vl2 interfaceC2232Vl2, InterfaceC2232Vl2 interfaceC2232Vl3, EnumC4104fC1 enumC4104fC1, EnumC5004ia1 enumC5004ia1, EnumC6382ni1 enumC6382ni1, float f, long j, EnumC0400Dv1 enumC0400Dv1, EnumC1543Ov1 enumC1543Ov1, C3752du0 c3752du0, boolean z, boolean z2, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(2);
        this.P = interfaceC2232Vl2;
        this.Q = interfaceC2232Vl3;
        this.R = enumC4104fC1;
        this.S = enumC5004ia1;
        this.T = enumC6382ni1;
        this.U = f;
        this.V = j;
        this.W = enumC0400Dv1;
        this.X = enumC1543Ov1;
        this.Y = c3752du0;
        this.Z = z;
        this.a0 = z2;
        this.b0 = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1Q = a.q(d.c, 0.0f, ((K10) this.P.getValue()).O, 0.0f, ((K10) this.Q.getValue()).O, 5);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            boolean z = this.Z;
            boolean z2 = this.a0;
            boolean z3 = z && z2;
            c7639sQ.b0(1925710814);
            boolean zH = c7639sQ.h(z2);
            InterfaceC0035Ai0 interfaceC0035Ai0 = this.b0;
            boolean zG = zH | c7639sQ.g(interfaceC0035Ai0);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C0174Br(5, interfaceC0035Ai0, z2);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC4207fb3.e(this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, z3, (InterfaceC0035Ai0) objQ, c7639sQ, 0);
            c7639sQ.r(true);
        }
        return UG2.a;
    }
}
