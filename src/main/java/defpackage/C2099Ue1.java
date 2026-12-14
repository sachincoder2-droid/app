package defpackage;

/* JADX INFO: renamed from: Ue1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2099Ue1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C2203Ve1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2099Ue1(C2203Ve1 c2203Ve1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c2203Ve1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2099Ue1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2099Ue1 c2099Ue1 = new C2099Ue1(this.U, interfaceC4174fU);
        c2099Ue1.T = obj;
        return c2099Ue1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        Object nu1 = UG2.a;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C2203Ve1 c2203Ve1 = this.U;
                C1750Qv0 c1750Qv0 = c2203Ve1.k;
                C9309ye1 c9309ye1 = new C9309ye1(c2203Ve1, 4);
                this.S = 1;
                Object objJ = c1750Qv0.j(c9309ye1, this);
                if (objJ != xu) {
                    objJ = nu1;
                }
                if (objJ == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return new OU1(nu1);
    }
}
