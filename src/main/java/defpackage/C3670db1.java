package defpackage;

/* JADX INFO: renamed from: db1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3670db1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3937eb1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3670db1(C3937eb1 c3937eb1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3937eb1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3670db1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3670db1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(12000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        if ((this.T.d0.B instanceof C0922Iw) && this.T.d0.r().equals("duet")) {
            this.T.d0.l("hangup");
        }
        return UG2.a;
    }
}
