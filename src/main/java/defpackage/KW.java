package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KW extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ PW T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KW(PW pw, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = pw;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((KW) r((InterfaceC4174fU) obj2, (InterfaceC9576ze0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new KW(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        PW pw = this.T;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        }
        Gg3.i(obj);
        C5410k52 c5410k52 = pw.V;
        this.S = 1;
        Object objA = ((C4682hN) c5410k52.P).A(this);
        if (objA != xu) {
            objA = ug2;
        }
        if (objA == xu) {
            return xu;
        }
        InterfaceC9308ye0 interfaceC9308ye0A = AbstractC7301r83.a(pw.f().c, -1);
        C8488vb c8488vb = new C8488vb(pw, 2);
        this.S = 2;
        return interfaceC9308ye0A.b(c8488vb, this) == xu ? xu : ug2;
    }
}
