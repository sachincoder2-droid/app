package defpackage;

/* JADX INFO: renamed from: uF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8131uF extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public int T;
    public final /* synthetic */ boolean U = false;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8131uF(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8131uF) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8131uF(this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        long jNanoTime;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            jNanoTime = ((this.U ? 25000L : 5000L) * 1000000) + System.nanoTime();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jNanoTime = this.S;
            Gg3.i(obj);
        }
        do {
            long jNanoTime2 = System.nanoTime();
            UG2 ug2 = UG2.a;
            if (jNanoTime2 >= jNanoTime) {
                return ug2;
            }
            C9203yF c9203yF = C9203yF.a;
            if (C9203yF.E(this.V)) {
                return ug2;
            }
            this.S = jNanoTime;
            this.T = 1;
        } while (R03.b(350L, this) != xu);
        return xu;
    }
}
