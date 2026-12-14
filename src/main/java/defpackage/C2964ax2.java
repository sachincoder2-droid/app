package defpackage;

/* JADX INFO: renamed from: ax2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2964ax2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ C9224yK0 U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2964ax2(int i, C9224yK0 c9224yK0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = i;
        this.U = c9224yK0;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2964ax2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2964ax2(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        XU xu = XU.O;
        int i2 = this.S;
        if (i2 == 0) {
            Gg3.i(obj);
            C6172mw2 c6172mw2 = AbstractC8051tx2.a;
            if (((Boolean) this.V.getValue()).booleanValue() && (i = this.T) > 0) {
                this.S = 1;
                if (this.U.j(i - 1, 100000, this) == xu) {
                    return xu;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
