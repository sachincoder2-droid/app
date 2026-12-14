package defpackage;

/* JADX INFO: renamed from: hR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4700hR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ NR1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4700hR1(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = nr1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4700hR1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4700hR1 c4700hR1 = new C4700hR1(this.U, interfaceC4174fU);
        c4700hR1.T = obj;
        return c4700hR1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu2 = (WU) this.T;
            this.T = wu2;
            this.S = 1;
            if (R03.b(15000L, this) == xu) {
                return xu;
            }
            wu = wu2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wu = (WU) this.T;
            Gg3.i(obj);
        }
        NR1 nr1 = this.U;
        synchronized (nr1.o) {
            if (nr1.q == wu.i().N(Rg3.X)) {
                nr1.q = null;
            }
        }
        this.U.j();
        return UG2.a;
    }
}
