package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BU extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C3875eM0 P;
    public final /* synthetic */ C0335Df0 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C4901iA2 T;
    public final /* synthetic */ InterfaceC2247Vp1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BU(C3875eM0 c3875eM0, C0335Df0 c0335Df0, boolean z, boolean z2, C4901iA2 c4901iA2, InterfaceC2247Vp1 interfaceC2247Vp1) {
        super(1);
        this.P = c3875eM0;
        this.Q = c0335Df0;
        this.R = z;
        this.S = z2;
        this.T = c4901iA2;
        this.U = interfaceC2247Vp1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC0141Bi2 interfaceC0141Bi2;
        long j = ((C1935Sp1) obj).a;
        boolean z = !this.R;
        C3875eM0 c3875eM0 = this.P;
        if (!c3875eM0.b()) {
            this.Q.b();
        } else if (z && (interfaceC0141Bi2 = c3875eM0.c) != null) {
            ((C7671sY) interfaceC0141Bi2).b();
        }
        if (c3875eM0.b() && this.S) {
            if (c3875eM0.a() != EnumC6410np0.P) {
                HA2 ha2D = c3875eM0.d();
                if (ha2D != null) {
                    int iC = this.U.c(ha2D.b(j, true));
                    c3875eM0.t.k(C6775pA2.a((C6775pA2) c3875eM0.d.P, null, Pa3.b(iC, iC), 5));
                    if (c3875eM0.a.a.O.length() > 0) {
                        c3875eM0.k.setValue(EnumC6410np0.Q);
                    }
                }
            } else {
                this.T.g(new C1935Sp1(j));
            }
        }
        return UG2.a;
    }
}
