package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class RZ extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC2232Vl2 S;
    public final /* synthetic */ VZ T;
    public final /* synthetic */ C2628Zg2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RZ(InterfaceC6123mk1 interfaceC6123mk1, VZ vz, C2628Zg2 c2628Zg2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = interfaceC6123mk1;
        this.T = vz;
        this.U = c2628Zg2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        RZ rz = (RZ) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        rz.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new RZ((InterfaceC6123mk1) this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        for (C1192Ll1 c1192Ll1 : (Set) this.S.getValue()) {
            VZ vz = this.T;
            if (!((List) vz.b().e.O.getValue()).contains(c1192Ll1) && !this.U.contains(c1192Ll1)) {
                vz.b().b(c1192Ll1);
            }
        }
        return UG2.a;
    }
}
