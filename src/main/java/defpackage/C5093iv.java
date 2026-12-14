package defpackage;

/* JADX INFO: renamed from: iv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5093iv extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C7504rv S;
    public final /* synthetic */ InterfaceC0035Ai0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5093iv(C7504rv c7504rv, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c7504rv;
        this.T = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5093iv) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5093iv(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        boolean zJ = AbstractC8746wY2.j(this.S.d);
        UG2 ug2 = UG2.a;
        if (!zJ) {
            return ug2;
        }
        this.T.a();
        return ug2;
    }
}
