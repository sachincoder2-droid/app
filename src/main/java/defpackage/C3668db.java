package defpackage;

/* JADX INFO: renamed from: db, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3668db extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C3935eb U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3668db(C3935eb c3935eb, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3935eb;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3668db) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3668db c3668db = new C3668db(this.U, interfaceC4174fU);
        c3668db.T = obj;
        return c3668db;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            C3400cb c3400cb = new C3400cb(this.U, null);
            this.S = 1;
            if (B93.d(c3738dq2, c3400cb, this) == xu) {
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
