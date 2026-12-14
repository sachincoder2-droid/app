package defpackage;

/* JADX INFO: renamed from: kA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5435kA2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0937Iz2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5435kA2(InterfaceC0937Iz2 interfaceC0937Iz2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC0937Iz2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5435kA2) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5435kA2 c5435kA2 = new C5435kA2(this.U, interfaceC4174fU);
        c5435kA2.T = obj;
        return c5435kA2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            this.S = 1;
            if (AbstractC5848li3.j(c3738dq2, this.U, this) == xu) {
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
