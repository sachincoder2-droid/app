package defpackage;

/* JADX INFO: renamed from: f12, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4052f12 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0555Fi0 U;
    public final /* synthetic */ C9141y12 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4052f12(F20 f20, C9141y12 c9141y12, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = f20;
        this.V = c9141y12;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4052f12) r((InterfaceC4174fU) obj2, (C8337v12) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4052f12 c4052f12 = new C4052f12((F20) this.U, this.V, interfaceC4174fU);
        c4052f12.T = obj;
        return c4052f12;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C5891lt1 c5891lt1 = new C5891lt1(13, (C8337v12) this.T, this.V);
            this.S = 1;
            if (this.U.j(c5891lt1, this) == xu) {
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
