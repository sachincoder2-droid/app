package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class HD extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ ID U;
    public final /* synthetic */ InterfaceC9576ze0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HD(ID id, InterfaceC9576ze0 interfaceC9576ze0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = id;
        this.V = interfaceC9576ze0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((HD) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        HD hd = new HD(this.U, this.V, interfaceC4174fU);
        hd.T = obj;
        return hd;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            C5766lQ1 c5766lQ1 = new C5766lQ1();
            ID id = this.U;
            InterfaceC9308ye0 interfaceC9308ye0 = id.R;
            GD gd = new GD(c5766lQ1, wu, id, this.V, 0);
            this.S = 1;
            if (interfaceC9308ye0.b(gd, this) == xu) {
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
