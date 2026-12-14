package defpackage;

/* JADX INFO: renamed from: oe2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6631oe2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C0853Ie2 U;
    public final /* synthetic */ C5286jd2 V;
    public final /* synthetic */ boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6631oe2(C0853Ie2 c0853Ie2, C5286jd2 c5286jd2, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c0853Ie2;
        this.V = c5286jd2;
        this.W = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6631oe2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6631oe2 c6631oe2 = new C6631oe2(this.U, this.V, this.W, interfaceC4174fU);
        c6631oe2.T = obj;
        return c6631oe2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C0853Ie2 c0853Ie2 = this.U;
                C5286jd2 c5286jd2 = this.V;
                boolean z = this.W;
                this.S = 1;
                if (C0853Ie2.g(c0853Ie2, c5286jd2, z, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
