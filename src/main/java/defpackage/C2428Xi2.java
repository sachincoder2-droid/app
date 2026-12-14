package defpackage;

/* JADX INFO: renamed from: Xi2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2428Xi2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C6887pc0 T;
    public final /* synthetic */ C5013ic0 U;
    public final /* synthetic */ WU V;
    public final /* synthetic */ C2628Zg2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2428Xi2(C6887pc0 c6887pc0, C5013ic0 c5013ic0, C3639dU c3639dU, C2628Zg2 c2628Zg2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c6887pc0;
        this.U = c5013ic0;
        this.V = c3639dU;
        this.W = c2628Zg2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2428Xi2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2428Xi2(this.T, this.U, (C3639dU) this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C6887pc0 c6887pc0 = this.T;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C2324Wi2 c2324Wi2 = new C2324Wi2(c6887pc0, this.U, null);
            this.S = 1;
            if (AbstractC5030if3.h(executorC8203uX, c2324Wi2, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        AbstractC4321g13.g(this.V, this.W, c6887pc0);
        return UG2.a;
    }
}
