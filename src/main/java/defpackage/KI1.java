package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KI1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((KI1) r((InterfaceC4174fU) obj2, (HF1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        KI1 ki1 = new KI1(2, interfaceC4174fU);
        ki1.S = obj;
        return ki1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(((HF1) this.S).a == 6);
    }
}
