package defpackage;

/* JADX INFO: renamed from: Ub, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2085Ub extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C2189Vb U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2085Ub(C2189Vb c2189Vb, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c2189Vb;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C2085Ub) r((InterfaceC4174fU) obj2, (SA0) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2085Ub c2085Ub = new C2085Ub(this.U, interfaceC4174fU);
        c2085Ub.T = obj;
        return c2085Ub;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            SA0 sa0 = (SA0) this.T;
            this.T = sa0;
            C2189Vb c2189Vb = this.U;
            this.S = 1;
            C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(this));
            c2181Uz.w();
            C8382vA2 c8382vA2 = c2189Vb.P;
            InterfaceC8133uF1 interfaceC8133uF1 = c8382vA2.a;
            interfaceC8133uF1.c();
            c8382vA2.b.set(new AA2(c8382vA2, interfaceC8133uF1));
            c2181Uz.y(new C1(7, sa0, c2189Vb));
            if (c2181Uz.u() == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        throw new C6288nN();
    }
}
