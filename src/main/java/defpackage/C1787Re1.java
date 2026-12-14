package defpackage;

/* JADX INFO: renamed from: Re1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1787Re1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C2203Ve1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1787Re1(C2203Ve1 c2203Ve1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c2203Ve1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1787Re1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1787Re1 c1787Re1 = new C1787Re1(this.U, interfaceC4174fU);
        c1787Re1.T = obj;
        return c1787Re1;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Throwable thA;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        try {
            if (i != 0) {
                if (i == 1) {
                    Gg3.i(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                nu1 = ug2;
                thA = OU1.a(nu1);
                if (thA != null) {
                    thA.getMessage();
                }
                return ug2;
            }
            Gg3.i(obj);
            this.T = (WU) this.T;
            this.S = 1;
            if (R03.b(1500L, this) == xu) {
                return xu;
            }
            C2203Ve1 c2203Ve1 = this.U;
            C1750Qv0 c1750Qv0 = c2203Ve1.k;
            C9309ye1 c9309ye1 = new C9309ye1(c2203Ve1, 3);
            this.T = null;
            this.S = 2;
            Object objJ = c1750Qv0.j(c9309ye1, this);
            if (objJ != xu) {
                objJ = ug2;
            }
            if (objJ == xu) {
                return xu;
            }
            nu1 = ug2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        thA = OU1.a(nu1);
        if (thA != null) {
            thA.getMessage();
        }
        return ug2;
    }
}
