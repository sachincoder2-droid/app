package defpackage;

/* JADX INFO: renamed from: cA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3294cA2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ WU U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ C1703Qj1 W;
    public final /* synthetic */ InterfaceC2232Vl2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3294cA2(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, C1703Qj1 c1703Qj1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3639dU;
        this.V = interfaceC6123mk1;
        this.W = c1703Qj1;
        this.X = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3294cA2) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3294cA2 c3294cA2 = new C3294cA2((C3639dU) this.U, this.V, this.W, (InterfaceC6123mk1) this.X, interfaceC4174fU);
        c3294cA2.T = obj;
        return c3294cA2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            C3027bA2 c3027bA2 = new C3027bA2((C3639dU) this.U, this.V, this.W, null);
            C8731wV c8731wV = new C8731wV((InterfaceC6123mk1) this.X, 13);
            this.S = 1;
            N20 n20 = AbstractC4286ft2.a;
            Object objH = AbstractC8746wY2.h(new C1636Ps2(c3738dq2, c3027bA2, c8731wV, new C9493zK1(c3738dq2), null), this);
            if (objH != xu) {
                objH = ug2;
            }
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}
