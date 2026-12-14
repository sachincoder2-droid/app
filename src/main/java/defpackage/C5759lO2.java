package defpackage;

/* JADX INFO: renamed from: lO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5759lO2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ long T;
    public final /* synthetic */ InterfaceC0035Ai0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5759lO2(long j, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = j;
        this.U = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5759lO2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5759lO2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(this.T, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        this.U.a();
        return UG2.a;
    }
}
