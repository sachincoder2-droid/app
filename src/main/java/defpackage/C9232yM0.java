package defpackage;

/* JADX INFO: renamed from: yM0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9232yM0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ WM0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9232yM0(WM0 wm0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = wm0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9232yM0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9232yM0 c9232yM0 = new C9232yM0(this.U, interfaceC4174fU);
        c9232yM0.T = obj;
        return c9232yM0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C5281jc2 c5281jc2P = C5281jc2.g.p(this.U.a);
                c5281jc2P.n();
                this.S = 1;
                obj = c5281jc2P.l(this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            new Integer(((Number) obj).intValue());
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
