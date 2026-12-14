package defpackage;

/* JADX INFO: renamed from: Lc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1154Lc extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ AbstractC1465Oc U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1154Lc(boolean z, AbstractC1465Oc abstractC1465Oc, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
        this.U = abstractC1465Oc;
        this.V = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1154Lc) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1154Lc(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            boolean z = this.T;
            AbstractC1465Oc abstractC1465Oc = this.U;
            if (z) {
                C1923Sm1 c1923Sm1 = abstractC1465Oc.O;
                this.S = 2;
                if (c1923Sm1.a(this.V, 0L, this) == xu) {
                    return xu;
                }
            } else {
                C1923Sm1 c1923Sm2 = abstractC1465Oc.O;
                this.S = 1;
                if (c1923Sm2.a(0L, this.V, this) == xu) {
                    return xu;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
