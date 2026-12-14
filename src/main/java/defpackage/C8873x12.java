package defpackage;

/* JADX INFO: renamed from: x12, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8873x12 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C9141y12 U;
    public final /* synthetic */ InterfaceC0555Fi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8873x12(C9141y12 c9141y12, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c9141y12;
        this.V = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8873x12) r((InterfaceC4174fU) obj2, (T02) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8873x12 c8873x12 = new C8873x12(this.U, this.V, interfaceC4174fU);
        c8873x12.T = obj;
        return c8873x12;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            T02 t02 = (T02) this.T;
            C9141y12 c9141y12 = this.U;
            c9141y12.h = t02;
            C8337v12 c8337v12 = c9141y12.i;
            this.S = 1;
            if (this.V.j(c8337v12, this) == xu) {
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
