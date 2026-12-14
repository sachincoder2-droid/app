package defpackage;

/* JADX INFO: renamed from: Kz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1145Kz2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ UV T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1145Kz2(UV uv, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = uv;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1145Kz2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1145Kz2(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            UV uv = this.T;
            uv.getClass();
            Object objH = AbstractC8746wY2.h(new TV(uv, null), this);
            if (objH != xu) {
                objH = ug2;
            }
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}
