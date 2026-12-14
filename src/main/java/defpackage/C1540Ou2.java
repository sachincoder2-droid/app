package defpackage;

/* JADX INFO: renamed from: Ou2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1540Ou2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1852Ru2 T;
    public final /* synthetic */ C1228Lu2 U;
    public final /* synthetic */ C0185Bt2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1540Ou2(C1852Ru2 c1852Ru2, C1228Lu2 c1228Lu2, C0185Bt2 c0185Bt2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1852Ru2;
        this.U = c1228Lu2;
        this.V = c0185Bt2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1540Ou2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1540Ou2(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C4282fs2 c4282fs2 = this.V.b;
            this.S = 1;
            if (this.T.i(this.U, c4282fs2, this) == xu) {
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
