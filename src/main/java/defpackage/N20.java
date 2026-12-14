package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class N20 extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ N20(int i, int i2, InterfaceC4174fU interfaceC4174fU) {
        super(i, interfaceC4174fU);
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.S) {
            case 0:
                long j = ((C1935Sp1) obj2).a;
                N20 n20 = new N20(3, 0, (InterfaceC4174fU) obj3);
                UG2 ug2 = UG2.a;
                n20.u(ug2);
                return ug2;
            case 1:
                ((Number) obj2).floatValue();
                N20 n21 = new N20(3, 1, (InterfaceC4174fU) obj3);
                UG2 ug3 = UG2.a;
                n21.u(ug3);
                return ug3;
            case 2:
                ((Number) obj2).longValue();
                new N20(3, 2, (InterfaceC4174fU) obj3).u(UG2.a);
                return Boolean.FALSE;
            default:
                long j2 = ((C1935Sp1) obj2).a;
                N20 n22 = new N20(3, 3, (InterfaceC4174fU) obj3);
                UG2 ug4 = UG2.a;
                n22.u(ug4);
                return ug4;
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        switch (this.S) {
            case 0:
                Gg3.i(obj);
                return UG2.a;
            case 1:
                Gg3.i(obj);
                return UG2.a;
            case 2:
                Gg3.i(obj);
                return Boolean.FALSE;
            default:
                Gg3.i(obj);
                return UG2.a;
        }
    }
}
