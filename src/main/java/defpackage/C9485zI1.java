package defpackage;

/* JADX INFO: renamed from: zI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9485zI1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9485zI1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9485zI1(2, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ZN1 zn1 = XF.k;
            C9217yI1 c9217yI1 = new C9217yI1(2, null);
            this.S = 1;
            obj = AbstractC7301r83.e(zn1, c9217yI1, this);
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
