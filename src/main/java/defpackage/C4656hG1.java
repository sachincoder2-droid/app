package defpackage;

/* JADX INFO: renamed from: hG1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4656hG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4656hG1) r((InterfaceC4174fU) obj2, (HF1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4656hG1 c4656hG1 = new C4656hG1(2, interfaceC4174fU);
        c4656hG1.S = obj;
        return c4656hG1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(((HF1) this.S).a == 6);
    }
}
