package defpackage;

/* JADX INFO: renamed from: Tf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2000Tf2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2000Tf2(String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2000Tf2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2000Tf2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C1169Lf2 c1169Lf2 = C1169Lf2.a;
            this.S = 1;
            obj = C1169Lf2.i("room.claim", this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        SF1 sf1 = (SF1) obj;
        this.U.setValue(((sf1 instanceof OF1) && AbstractC2894ag3.b(((OF1) sf1).a, "bad_request")) ? this.T : null);
        return UG2.a;
    }
}
