package defpackage;

/* JADX INFO: renamed from: lm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5863lm1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5398k30 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5863lm1(C5398k30 c5398k30, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5398k30;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5863lm1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5863lm1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (this.T.b(this) == xu) {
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
