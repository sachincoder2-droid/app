package defpackage;

import java.util.List;

/* JADX INFO: renamed from: lL0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5745lL0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C6549oL0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5745lL0(C6549oL0 c6549oL0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c6549oL0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5745lL0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5745lL0 c5745lL0 = new C5745lL0(this.T, interfaceC4174fU);
        c5745lL0.S = obj;
        return c5745lL0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        List list = C6549oL0.g;
        C6549oL0 c6549oL0 = this.T;
        for (Object obj2 : list) {
            try {
                nu1 = c6549oL0.b.getPackageManager().getPackageInfo((String) obj2, 0);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (!(nu1 instanceof NU1)) {
                return obj2;
            }
        }
        return null;
    }
}
