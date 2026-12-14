package defpackage;

/* JADX INFO: renamed from: u9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8106u9 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC0555Fi0 T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ WU V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8106u9(InterfaceC0555Fi0 interfaceC0555Fi0, Object obj, WU wu, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC0555Fi0;
        this.U = obj;
        this.V = wu;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8106u9) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8106u9(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (this.T.j(this.U, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        AbstractC8746wY2.f(this.V, new C6499o9());
        return UG2.a;
    }
}
