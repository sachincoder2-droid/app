package defpackage;

/* JADX INFO: renamed from: Mc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1260Mc2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C1572Pc2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1260Mc2(C1572Pc2 c1572Pc2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c1572Pc2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1260Mc2) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1260Mc2 c1260Mc2 = new C1260Mc2(this.U, interfaceC4174fU);
        c1260Mc2.T = obj;
        return c1260Mc2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            C1572Pc2 c1572Pc2 = this.U;
            C1157Lc2 c1157Lc2 = new C1157Lc2(c1572Pc2, null);
            C0949Jc2 c0949Jc2 = new C0949Jc2(c1572Pc2, 2);
            this.S = 1;
            if (AbstractC4286ft2.d(c3738dq2, c1157Lc2, c0949Jc2, this, 3) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
