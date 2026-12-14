package defpackage;

/* JADX INFO: renamed from: We0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2306We0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC9308ye0 U;
    public final /* synthetic */ InterfaceC5587kk1 V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2306We0(InterfaceC9308ye0 interfaceC9308ye0, InterfaceC5587kk1 interfaceC5587kk1, Object obj, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC9308ye0;
        this.V = interfaceC5587kk1;
        this.W = obj;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2306We0) r((InterfaceC4174fU) obj2, (EnumC4469ga2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2306We0 c2306We0 = new C2306We0(this.U, this.V, this.W, interfaceC4174fU);
        c2306We0.T = obj;
        return c2306We0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            int iOrdinal = ((EnumC4469ga2) this.T).ordinal();
            InterfaceC5587kk1 interfaceC5587kk1 = this.V;
            if (iOrdinal == 0) {
                this.S = 1;
                if (this.U.b(interfaceC5587kk1, this) == xu) {
                    return xu;
                }
            } else if (iOrdinal == 2) {
                C2659Zo1 c2659Zo1 = A63.a;
                Object obj2 = this.W;
                if (obj2 == c2659Zo1) {
                    interfaceC5587kk1.m();
                } else {
                    interfaceC5587kk1.n(obj2);
                }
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
