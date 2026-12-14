package defpackage;

/* JADX INFO: renamed from: n32, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6204n32 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC2232Vl2 U;
    public final /* synthetic */ C2505Yc V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6204n32(InterfaceC2232Vl2 interfaceC2232Vl2, C2505Yc c2505Yc, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC2232Vl2;
        this.V = c2505Yc;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6204n32) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6204n32 c6204n32 = new C6204n32(this.U, this.V, interfaceC4174fU);
        c6204n32.T = obj;
        return c6204n32;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            C0539Fe0 c0539Fe0Q = T03.q(new C3480ct(this.U, 9));
            C1578Pe0 c1578Pe0 = new C1578Pe0(8, this.V, wu);
            this.S = 1;
            if (c0539Fe0Q.b(c1578Pe0, this) == xu) {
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
