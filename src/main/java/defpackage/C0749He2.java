package defpackage;

/* JADX INFO: renamed from: He2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0749He2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C0853Ie2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0749He2(C0853Ie2 c0853Ie2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c0853Ie2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0749He2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0749He2(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C0853Ie2 c0853Ie2 = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C7057qE0 c7057qE0 = C0853Ie2.I;
            c0853Ie2.G();
            this.S = 1;
            if (R03.b(400L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C7057qE0 c7057qE1 = C0853Ie2.I;
        c0853Ie2.G();
        return UG2.a;
    }
}
