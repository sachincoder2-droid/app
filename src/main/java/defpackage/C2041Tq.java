package defpackage;

/* JADX INFO: renamed from: Tq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2041Tq extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2041Tq(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(2);
        this.R = interfaceC0035Ai0;
        this.Q = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                    if (((C3735dq) interfaceC6123mk1.getValue()) != null) {
                        Object objG = AbstractC6494o8.g(-205923475, 1933021009, c7639sQ);
                        if (objG == C6300nQ.a) {
                            objG = new C6643oh(interfaceC6123mk1, this.S, 2);
                            c7639sQ.l0(objG);
                        }
                        c7639sQ.r(false);
                        AbstractC6905pf3.c((InterfaceC0035Ai0) objG, null, !((Boolean) this.T.getValue()).booleanValue(), null, null, null, null, null, null, ZN.e, c7639sQ, 805306374, 506);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-205694633);
                        AbstractC6905pf3.c(this.R, null, false, null, null, null, null, null, null, ZN.f, c7639sQ, 805306368, 510);
                        c7639sQ.r(false);
                    }
                }
                break;
            default:
                this.Q.setValue(Boolean.FALSE);
                AbstractC2190Vb0.d((XZ0) this.R, this.S, this.T, new C6232n90(1, (String) obj, (String) obj2, true));
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2041Tq(InterfaceC6123mk1 interfaceC6123mk1, XZ0 xz0, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(2);
        this.Q = interfaceC6123mk1;
        this.R = xz0;
        this.S = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
    }
}
