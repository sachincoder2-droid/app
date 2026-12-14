package defpackage;

/* JADX INFO: renamed from: cq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3471cq2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3738dq2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3471cq2(C3738dq2 c3738dq2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3738dq2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3471cq2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3471cq2(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = this.T;
            InterfaceC0555Fi0 interfaceC0555Fi0 = c3738dq2.e0;
            this.S = 1;
            if (interfaceC0555Fi0.j(c3738dq2, this) == xu) {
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
