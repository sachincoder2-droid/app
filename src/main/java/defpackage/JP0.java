package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class JP0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C3166bh2 S;
    public final /* synthetic */ List T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JP0(C3166bh2 c3166bh2, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c3166bh2;
        this.T = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        JP0 jp0 = (JP0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        jp0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new JP0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3166bh2 c3166bh2 = this.S;
        for (String str : AbstractC6552oM.q0(c3166bh2.Q)) {
            List<ED0> list = this.T;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (ED0 ed0 : list) {
                    if (ed0.c && AbstractC2894ag3.b(ed0.d.a, str)) {
                        c3166bh2.remove(str);
                        break;
                    }
                }
            }
        }
        return UG2.a;
    }
}
