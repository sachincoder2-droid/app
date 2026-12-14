package defpackage;

/* JADX INFO: renamed from: Ys2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2572Ys2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC0659Gi0 T;
    public final /* synthetic */ C9493zK1 U;
    public final /* synthetic */ C9489zJ1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2572Ys2(InterfaceC0659Gi0 interfaceC0659Gi0, C9493zK1 c9493zK1, C9489zJ1 c9489zJ1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC0659Gi0;
        this.U = c9493zK1;
        this.V = c9489zJ1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2572Ys2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2572Ys2(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C1935Sp1 c1935Sp1 = new C1935Sp1(this.V.c);
            this.S = 1;
            if (this.T.i(this.U, c1935Sp1, this) == xu) {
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
