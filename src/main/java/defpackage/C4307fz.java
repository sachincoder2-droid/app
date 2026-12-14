package defpackage;

/* JADX INFO: renamed from: fz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4307fz extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5109iz T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4307fz(C5109iz c5109iz, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5109iz;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4307fz) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4307fz(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C5109iz c5109iz = this.T;
        if (i == 0) {
            Gg3.i(obj);
            YO1 yo1 = c5109iz.l;
            if (yo1 != null) {
                yo1.close();
                this.S = 1;
                if (R03.b(500L, this) == xu) {
                    return xu;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        c5109iz.l = null;
        c5109iz.e();
        return UG2.a;
    }
}
