package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BC extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C8387vC T;
    public final /* synthetic */ int U;
    public final /* synthetic */ C8322uy1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BC(boolean z, C8387vC c8387vC, int i, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = z;
        this.T = c8387vC;
        this.U = i;
        this.V = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        BC bc = (BC) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        bc.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new BC(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object next;
        Gg3.i(obj);
        if (this.S) {
            List list = C4906iC.a;
            C8322uy1 c8322uy1 = this.V;
            int iH = c8322uy1.h();
            C8387vC c8387vC = this.T;
            int i = this.U;
            if (C4906iC.c(c8387vC, i, iH)) {
                C5557ke0 c5557ke0 = new C5557ke0(new C5825le0(new C0554Fi(new ZB0(0, 40, 1), 1), new C0030Ah(3, c8322uy1), C3269c52.W));
                while (true) {
                    if (!c5557ke0.a()) {
                        next = null;
                        break;
                    }
                    next = c5557ke0.next();
                    int iIntValue = ((Number) next).intValue();
                    if (iIntValue >= 0 && iIntValue < 1001) {
                        List list2 = C4906iC.a;
                        if (!C4906iC.c(c8387vC, i, iIntValue)) {
                            break;
                        }
                    }
                }
                Integer num = (Integer) next;
                if (num != null) {
                    c8322uy1.i(num.intValue());
                }
            }
        }
        return UG2.a;
    }
}
