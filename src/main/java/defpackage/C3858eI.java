package defpackage;

/* JADX INFO: renamed from: eI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3858eI extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int S;
    public int T;
    public /* synthetic */ C9493zK1 U;
    public /* synthetic */ long V;
    public final /* synthetic */ H W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3858eI(H h, InterfaceC4174fU interfaceC4174fU, int i) {
        super(3, interfaceC4174fU);
        this.S = i;
        this.W = h;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C9493zK1 c9493zK1 = (C9493zK1) obj;
        C1935Sp1 c1935Sp1 = (C1935Sp1) obj2;
        switch (this.S) {
            case 0:
                long j = c1935Sp1.a;
                C3858eI c3858eI = new C3858eI((C4126fI) this.W, (InterfaceC4174fU) obj3, 0);
                c3858eI.U = c9493zK1;
                c3858eI.V = j;
                return c3858eI.u(UG2.a);
            default:
                long j2 = c1935Sp1.a;
                C3858eI c3858eI2 = new C3858eI((TM) this.W, (InterfaceC4174fU) obj3, 1);
                c3858eI2.U = c9493zK1;
                c3858eI2.V = j2;
                return c3858eI2.u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objH;
        Object objH2;
        switch (this.S) {
            case 0:
                XU xu = XU.O;
                int i = this.T;
                UG2 ug2 = UG2.a;
                if (i == 0) {
                    Gg3.i(obj);
                    C9493zK1 c9493zK1 = this.U;
                    long j = this.V;
                    C4126fI c4126fI = (C4126fI) this.W;
                    if (c4126fI.h0) {
                        this.T = 1;
                        C1703Qj1 c1703Qj1 = c4126fI.d0;
                        if (c1703Qj1 == null || (objH = AbstractC8746wY2.h(new B(c9493zK1, j, c1703Qj1, c4126fI, null), this)) != xu) {
                            objH = ug2;
                        }
                        if (objH == xu) {
                            return xu;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return ug2;
            default:
                XU xu2 = XU.O;
                int i2 = this.T;
                UG2 ug3 = UG2.a;
                if (i2 == 0) {
                    Gg3.i(obj);
                    C9493zK1 c9493zK2 = this.U;
                    long j2 = this.V;
                    TM tm = (TM) this.W;
                    if (tm.h0) {
                        this.T = 1;
                        C1703Qj1 c1703Qj2 = tm.d0;
                        if (c1703Qj2 == null || (objH2 = AbstractC8746wY2.h(new B(c9493zK2, j2, c1703Qj2, tm, null), this)) != xu2) {
                            objH2 = ug3;
                        }
                        if (objH2 == xu2) {
                            return xu2;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return ug3;
        }
    }
}
