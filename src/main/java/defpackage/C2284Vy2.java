package defpackage;

/* JADX INFO: renamed from: Vy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2284Vy2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2284Vy2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2284Vy2(2, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C2544Yl2 c2544Yl2 = C3770dy2.d;
            C2180Uy2 c2180Uy2 = new C2180Uy2(2, null);
            this.S = 1;
            obj = AbstractC7301r83.e(c2544Yl2, c2180Uy2, this);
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
