package defpackage;

/* JADX INFO: renamed from: wb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8756wb extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C0006Ab T;
    public final /* synthetic */ RA0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8756wb(C0006Ab c0006Ab, RA0 ra0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c0006Ab;
        this.U = ra0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8756wb) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8756wb(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            G1 g1 = G1.q0;
            this.S = 1;
            if (X53.f(g1, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
                throw new C6288nN();
            }
            Gg3.i(obj);
        }
        InterfaceC5587kk1 interfaceC5587kk1I = this.T.i();
        if (interfaceC5587kk1I == null) {
            return UG2.a;
        }
        C8488vb c8488vb = new C8488vb(this.U, 0);
        this.S = 2;
        C3398ca2.j((C3398ca2) interfaceC5587kk1I, c8488vb, this);
        return xu;
    }
}
