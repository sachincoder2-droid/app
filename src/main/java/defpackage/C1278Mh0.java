package defpackage;

/* JADX INFO: renamed from: Mh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1278Mh0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ WM0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1278Mh0(WM0 wm0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = wm0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1278Mh0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1278Mh0(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C2544Yl2 c2544Yl2 = this.T.g;
            C1175Lh0 c1175Lh0 = new C1175Lh0(2, null);
            this.S = 1;
            obj = AbstractC7301r83.e(c2544Yl2, c1175Lh0, this);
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
