package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FU extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ DE2 P;
    public final /* synthetic */ C6775pA2 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C8593vz0 U;
    public final /* synthetic */ C3875eM0 V;
    public final /* synthetic */ InterfaceC2247Vp1 W;
    public final /* synthetic */ C4901iA2 X;
    public final /* synthetic */ C0335Df0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FU(DE2 de2, C6775pA2 c6775pA2, boolean z, boolean z2, boolean z3, C8593vz0 c8593vz0, C3875eM0 c3875eM0, InterfaceC2247Vp1 interfaceC2247Vp1, C4901iA2 c4901iA2, C0335Df0 c0335Df0) {
        super(1);
        this.P = de2;
        this.Q = c6775pA2;
        this.R = z;
        this.S = z2;
        this.T = z3;
        this.U = c8593vz0;
        this.V = c3875eM0;
        this.W = interfaceC2247Vp1;
        this.X = c4901iA2;
        this.Y = c0335Df0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String str;
        int i = 2;
        C5137j42 c5137j42 = (C5137j42) obj;
        C0950Jd c0950Jd = this.P.a;
        InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
        C8352v42 c8352v42 = C7548s42.x;
        InterfaceC2777aF0[] interfaceC2777aF0Arr2 = AbstractC8084u42.a;
        InterfaceC2777aF0 interfaceC2777aF0 = interfaceC2777aF0Arr2[16];
        c8352v42.a(c5137j42, c0950Jd);
        C6775pA2 c6775pA2 = this.Q;
        long j = c6775pA2.b;
        C8352v42 c8352v43 = C7548s42.y;
        InterfaceC2777aF0 interfaceC2777aF1 = interfaceC2777aF0Arr2[17];
        c8352v43.a(c5137j42, new SA2(j));
        UG2 ug2 = UG2.a;
        boolean z = this.R;
        if (!z) {
            c5137j42.f(C7548s42.i, ug2);
        }
        boolean z2 = this.S;
        if (z2) {
            c5137j42.f(C7548s42.C, ug2);
        }
        boolean z3 = this.T;
        boolean z4 = z && !z3;
        C8352v42 c8352v44 = C7548s42.F;
        InterfaceC2777aF0 interfaceC2777aF2 = interfaceC2777aF0Arr2[23];
        c8352v44.a(c5137j42, Boolean.valueOf(z4));
        C3875eM0 c3875eM0 = this.V;
        AbstractC8084u42.c(c5137j42, new C9263yU(c3875eM0, i));
        if (z4) {
            c5137j42.f(AbstractC4871i42.i, new I0(null, new C9263yU(c3875eM0, c5137j42)));
            str = null;
            c5137j42.f(AbstractC4871i42.m, new I0(null, new DU(this.T, this.R, this.V, c5137j42, this.Q)));
        } else {
            str = null;
        }
        c5137j42.f(AbstractC4871i42.h, new I0(str, new UT(1, this.W, this.Q, this.X, this.V, this.R)));
        C8593vz0 c8593vz0 = this.U;
        int i2 = c8593vz0.e;
        D1 d1 = new D1(24, c3875eM0, c8593vz0);
        c5137j42.f(C7548s42.z, new C8325uz0(i2));
        c5137j42.f(AbstractC4871i42.n, new I0(str, d1));
        c5137j42.f(AbstractC4871i42.b, new I0(str, new EU(c3875eM0, this.Y, z3, 0)));
        C4901iA2 c4901iA2 = this.X;
        c5137j42.f(AbstractC4871i42.c, new I0(str, new CU(c4901iA2, 1)));
        if (!SA2.b(c6775pA2.b) && !z2) {
            c5137j42.f(AbstractC4871i42.o, new I0(str, new CU(c4901iA2, 2)));
            if (z && !z3) {
                c5137j42.f(AbstractC4871i42.p, new I0(str, new CU(c4901iA2, 3)));
            }
        }
        if (z && !z3) {
            c5137j42.f(AbstractC4871i42.q, new I0(str, new CU(c4901iA2, 0)));
        }
        return ug2;
    }
}
