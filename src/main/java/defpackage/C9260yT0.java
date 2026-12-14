package defpackage;

/* JADX INFO: renamed from: yT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9260yT0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ ZR0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9260yT0(int i, ZR0 zr0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = i;
        this.U = zr0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9260yT0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9260yT0(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C7916tS0 c7916tS0 = C7916tS0.a;
            this.S = 1;
            if (c7916tS0.g(this.T, this.U, this) == xu) {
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
