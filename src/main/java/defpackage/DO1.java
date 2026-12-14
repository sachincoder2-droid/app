package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DO1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DO1) r((InterfaceC4174fU) obj2, (CO1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        DO1 do1 = new DO1(2, interfaceC4174fU);
        do1.S = obj;
        return do1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(((CO1) this.S) == CO1.O);
    }
}
