package defpackage;

import java.util.List;

/* JADX INFO: renamed from: hT2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4709hT2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ ET2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4709hT2(ET2 et2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = et2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4709hT2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4709hT2 c4709hT2 = new C4709hT2(this.T, interfaceC4174fU);
        c4709hT2.S = obj;
        return c4709hT2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        ET2 et2 = this.T;
        try {
            List list = AbstractC8280uo.a;
            nu1 = AbstractC8280uo.c(et2.a);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? EnumC8012to.R : nu1;
    }
}
