package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class E9 extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int S = 1;
    public int T;
    public /* synthetic */ Object U;
    public /* synthetic */ Object V;

    public /* synthetic */ E9(int i, InterfaceC4174fU interfaceC4174fU) {
        super(i, interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.S) {
            case 0:
                P20 p20 = (P20) ((InterfaceC0555Fi0) this.V);
                return new E9((AW2) this.U, p20, (InterfaceC4174fU) obj3).u(UG2.a);
            default:
                E9 e9 = new E9(3, (InterfaceC4174fU) obj3);
                e9.U = (InterfaceC9576ze0) obj;
                e9.V = (Object[]) obj2;
                return e9.u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        AbstractC6844pS abstractC6844pS;
        AbstractC6844pS abstractC6844pS2;
        switch (this.S) {
            case 0:
                XU xu = XU.O;
                int i = this.T;
                if (i == 0) {
                    Gg3.i(obj);
                    F9 f9 = (F9) ((AW2) this.U).P;
                    this.T = 1;
                    if (((InterfaceC0555Fi0) this.V).j(f9, this) == xu) {
                        return xu;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
            default:
                XU xu2 = XU.O;
                int i2 = this.T;
                if (i2 == 0) {
                    Gg3.i(obj);
                    InterfaceC9576ze0 interfaceC9576ze0 = (InterfaceC9576ze0) this.U;
                    AbstractC6844pS[] abstractC6844pSArr = (AbstractC6844pS[]) ((Object[]) this.V);
                    int length = abstractC6844pSArr.length;
                    int i3 = 0;
                    while (true) {
                        abstractC6844pS = C6308nS.a;
                        if (i3 < length) {
                            abstractC6844pS2 = abstractC6844pSArr[i3];
                            if (!(!AbstractC2894ag3.b(abstractC6844pS2, abstractC6844pS))) {
                                i3++;
                            }
                        } else {
                            abstractC6844pS2 = null;
                        }
                    }
                    if (abstractC6844pS2 != null) {
                        abstractC6844pS = abstractC6844pS2;
                    }
                    this.T = 1;
                    if (interfaceC9576ze0.p(abstractC6844pS, this) == xu2) {
                        return xu2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E9(AW2 aw2, P20 p20, InterfaceC4174fU interfaceC4174fU) {
        super(3, interfaceC4174fU);
        this.U = aw2;
        this.V = p20;
    }
}
