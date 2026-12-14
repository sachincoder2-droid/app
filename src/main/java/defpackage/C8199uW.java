package defpackage;

/* JADX INFO: renamed from: uW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8199uW extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int S;
    public /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8199uW(int i, InterfaceC4174fU interfaceC4174fU) {
        super(i, interfaceC4174fU);
        this.S = 1;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.S) {
            case 0:
                C8199uW c8199uW = new C8199uW((C2020Tk2) ((SD0) this.T), (InterfaceC4174fU) obj3, 0);
                UG2 ug2 = UG2.a;
                c8199uW.u(ug2);
                return ug2;
            case 1:
                ((Number) obj2).intValue();
                C8199uW c8199uW2 = new C8199uW(3, (InterfaceC4174fU) obj3);
                c8199uW2.T = (C4205fb1) obj;
                Gg3.i(UG2.a);
                return (C4205fb1) c8199uW2.T;
            default:
                ((Number) obj2).floatValue();
                C8199uW c8199uW3 = new C8199uW((C1572Pc2) this.T, (InterfaceC4174fU) obj3, 2);
                UG2 ug3 = UG2.a;
                c8199uW3.u(ug3);
                return ug3;
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        switch (this.S) {
            case 0:
                Gg3.i(obj);
                ((SD0) this.T).g(null);
                return UG2.a;
            case 1:
                Gg3.i(obj);
                return (C4205fb1) this.T;
            default:
                Gg3.i(obj);
                ((C1572Pc2) this.T).Z.a();
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8199uW(Object obj, InterfaceC4174fU interfaceC4174fU, int i) {
        super(3, interfaceC4174fU);
        this.S = i;
        this.T = obj;
    }
}
