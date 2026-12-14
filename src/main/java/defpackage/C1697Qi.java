package defpackage;

/* JADX INFO: renamed from: Qi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1697Qi extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1801Ri T;
    public final /* synthetic */ C6586oU1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1697Qi(C1801Ri c1801Ri, C6586oU1 c6586oU1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1801Ri;
        this.U = c6586oU1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1697Qi) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1697Qi(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C5273jb c5273jb = this.T.S;
            this.S = 1;
            obj = c5273jb.a(this.U, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
