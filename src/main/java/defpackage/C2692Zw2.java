package defpackage;

/* JADX INFO: renamed from: Zw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2692Zw2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C9224yK0 T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2692Zw2(C9224yK0 c9224yK0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c9224yK0;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2692Zw2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2692Zw2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C4696hQ1 c4696hQ1 = new C4696hQ1();
            C9224yK0 c9224yK0 = this.T;
            C0539Fe0 c0539Fe0Q = T03.q(new C4956iO1(c9224yK0, 27));
            C8642w9 c8642w9 = new C8642w9(c4696hQ1, c9224yK0, this.U, 4);
            this.S = 1;
            if (c0539Fe0Q.b(c8642w9, this) == xu) {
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
