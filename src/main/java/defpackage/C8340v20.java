package defpackage;

/* JADX INFO: renamed from: v20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8340v20 extends MU1 implements InterfaceC0555Fi0 {
    public C4964iQ1 Q;
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0139Bi0 T;
    public final /* synthetic */ InterfaceC0555Fi0 U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ InterfaceC0035Ai0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8340v20(C2650Zm0 c2650Zm0, C4046f01 c4046f01, C3511d01 c3511d01, C3511d01 c3511d02, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = c2650Zm0;
        this.U = c4046f01;
        this.V = c3511d01;
        this.W = c3511d02;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8340v20) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8340v20 c8340v20 = new C8340v20((C2650Zm0) this.T, (C4046f01) this.U, (C3511d01) this.V, (C3511d01) this.W, interfaceC4174fU);
        c8340v20.S = obj;
        return c8340v20;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3204bq2 c3204bq2;
        C3204bq2 c3204bq3;
        C4964iQ1 c4964iQ1;
        C9489zJ1 c9489zJ1;
        XU xu = XU.O;
        int i = this.R;
        if (i != 0) {
            if (i == 1) {
                c3204bq2 = (C3204bq2) this.S;
                Gg3.i(obj);
            } else {
                if (i == 2) {
                    c4964iQ1 = this.Q;
                    c3204bq3 = (C3204bq2) this.S;
                    Gg3.i(obj);
                    c9489zJ1 = (C9489zJ1) obj;
                    if (c9489zJ1 != null) {
                        this.T.k(new C1935Sp1(c9489zJ1.c));
                        Float f = new Float(c4964iQ1.O);
                        InterfaceC0555Fi0 interfaceC0555Fi0 = this.U;
                        interfaceC0555Fi0.j(c9489zJ1, f);
                        C8072u20 c8072u20 = new C8072u20((C4046f01) interfaceC0555Fi0, 0);
                        this.S = null;
                        this.Q = null;
                        this.R = 3;
                        obj = AbstractC9144y20.e(c3204bq3, c9489zJ1.a, c8072u20, this);
                        if (obj == xu) {
                            return xu;
                        }
                    }
                    return UG2.a;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                this.V.a();
            } else {
                this.W.a();
            }
            return UG2.a;
        }
        Gg3.i(obj);
        C3204bq2 c3204bq4 = (C3204bq2) this.S;
        this.S = c3204bq4;
        this.R = 1;
        Object objC = AbstractC4286ft2.c(c3204bq4, null, this, 2);
        if (objC == xu) {
            return xu;
        }
        c3204bq2 = c3204bq4;
        obj = objC;
        C9489zJ1 c9489zJ2 = (C9489zJ1) obj;
        C4964iQ1 c4964iQ2 = new C4964iQ1();
        long j = c9489zJ2.a;
        K k = new K(c4964iQ2, 13);
        this.S = c3204bq2;
        this.Q = c4964iQ2;
        this.R = 2;
        obj = AbstractC9144y20.b(c3204bq2, j, c9489zJ2.i, k, this);
        if (obj == xu) {
            return xu;
        }
        c3204bq3 = c3204bq2;
        c4964iQ1 = c4964iQ2;
        c9489zJ1 = (C9489zJ1) obj;
        if (c9489zJ1 != null) {
            this.T.k(new C1935Sp1(c9489zJ1.c));
            Float f2 = new Float(c4964iQ1.O);
            InterfaceC0555Fi0 interfaceC0555Fi1 = this.U;
            interfaceC0555Fi1.j(c9489zJ1, f2);
            C8072u20 c8072u21 = new C8072u20((C4046f01) interfaceC0555Fi1, 0);
            this.S = null;
            this.Q = null;
            this.R = 3;
            obj = AbstractC9144y20.e(c3204bq3, c9489zJ1.a, c8072u21, this);
            if (obj == xu) {
                return xu;
            }
            if (((Boolean) obj).booleanValue()) {
                this.V.a();
            } else {
                this.W.a();
            }
        }
        return UG2.a;
    }
}
