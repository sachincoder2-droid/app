package defpackage;

/* JADX INFO: renamed from: bA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3026bA1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5434kA1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3026bA1(C5434kA1 c5434kA1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5434kA1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C3026bA1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3026bA1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C5434kA1 c5434kA1 = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C7884tK0 c7884tK0 = C7884tK0.c0;
            this.S = 1;
            if (c5434kA1.m(c7884tK0, this) == xu) {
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
        NR1 nr1J = NR1.e0.j(c5434kA1.a);
        C8488vb c8488vb = new C8488vb(c5434kA1, 6);
        this.S = 2;
        nr1J.x.b(c8488vb, this);
        return xu;
    }
}
