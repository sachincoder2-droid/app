package defpackage;

/* JADX INFO: renamed from: uU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8191uU extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC0139Bi0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8191uU(C0615Fx0 c0615Fx0, boolean z, boolean z2, C0927Ix0 c0927Ix0, C1031Jx0 c1031Jx0, C1031Jx0 c1031Jx1, InterfaceC0035Ai0 interfaceC0035Ai0, G80 g80, int i) {
        super(2);
        this.U = c0615Fx0;
        this.Q = z;
        this.R = z2;
        this.S = c0927Ix0;
        this.V = c1031Jx0;
        this.W = c1031Jx1;
        this.X = interfaceC0035Ai0;
        this.Y = g80;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C7923tU c7923tU = new C7923tU((C3875eM0) this.V, this.S, (C6775pA2) this.W, (InterfaceC2247Vp1) this.X, (GY) this.Y, this.T);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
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
                    Ve3.g(c7639sQ, C4962iQ.f, c7923tU);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    c7639sQ.r(true);
                    C3875eM0 c3875eM0 = (C3875eM0) this.V;
                    EnumC6410np0 enumC6410np0A = c3875eM0.a();
                    EnumC6410np0 enumC6410np0 = EnumC6410np0.O;
                    boolean z = this.Q;
                    boolean z2 = enumC6410np0A != enumC6410np0 && c3875eM0.c() != null && c3875eM0.c().J() && z;
                    C4901iA2 c4901iA2 = (C4901iA2) this.U;
                    AbstractC7404rY0.d(c4901iA2, z2, c7639sQ, 0);
                    if (c3875eM0.a() == EnumC6410np0.Q && !this.R && z) {
                        c7639sQ.b0(-2032274);
                        AbstractC7404rY0.c(c4901iA2, c7639sQ, 0);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-1955394);
                        c7639sQ.r(false);
                    }
                }
                return UG2.a;
            default:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                AbstractC5297jf3.c((C0615Fx0) this.U, this.Q, this.R, (C0927Ix0) this.S, (C1031Jx0) ((InterfaceC0035Ai0) this.V), (C1031Jx0) ((InterfaceC0035Ai0) this.W), (InterfaceC0035Ai0) this.X, (G80) ((InterfaceC0035Ai0) this.Y), (C7639sQ) obj, iE);
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8191uU(C4901iA2 c4901iA2, C3875eM0 c3875eM0, boolean z, boolean z2, InterfaceC0139Bi0 interfaceC0139Bi0, C6775pA2 c6775pA2, InterfaceC2247Vp1 interfaceC2247Vp1, GY gy, int i) {
        super(2);
        this.U = c4901iA2;
        this.V = c3875eM0;
        this.Q = z;
        this.R = z2;
        this.S = interfaceC0139Bi0;
        this.W = c6775pA2;
        this.X = interfaceC2247Vp1;
        this.Y = gy;
        this.T = i;
    }
}
