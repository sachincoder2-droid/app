package defpackage;

/* JADX INFO: renamed from: Oh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1486Oh0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ WM0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1486Oh0(WM0 wm0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = wm0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1486Oh0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1486Oh0(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ZN1 zn1 = this.T.p;
            C1382Nh0 c1382Nh0 = new C1382Nh0(2, null);
            this.S = 1;
            obj = AbstractC7301r83.e(zn1, c1382Nh0, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
