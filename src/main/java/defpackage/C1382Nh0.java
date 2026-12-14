package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: Nh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1382Nh0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1382Nh0) r((InterfaceC4174fU) obj2, (GB2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1382Nh0 c1382Nh0 = new C1382Nh0(2, interfaceC4174fU);
        c1382Nh0.S = obj;
        return c1382Nh0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        GB2 gb2 = (GB2) this.S;
        Set set = CC2.a;
        return Boolean.valueOf(!CC2.a(gb2, EnumC3872eL1.Q));
    }
}
