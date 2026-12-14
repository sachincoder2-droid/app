package defpackage;

/* JADX INFO: renamed from: Lh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1175Lh0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1175Lh0) r((InterfaceC4174fU) obj2, (XM0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1175Lh0 c1175Lh0 = new C1175Lh0(2, interfaceC4174fU);
        c1175Lh0.S = obj;
        return c1175Lh0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(((XM0) this.S) != XM0.O);
    }
}
