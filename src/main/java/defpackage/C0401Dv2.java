package defpackage;

/* JADX INFO: renamed from: Dv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0401Dv2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0401Dv2) r((InterfaceC4174fU) obj2, (AbstractC6168mv2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0401Dv2 c0401Dv2 = new C0401Dv2(2, interfaceC4174fU);
        c0401Dv2.S = obj;
        return c0401Dv2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        AbstractC6168mv2 abstractC6168mv2 = (AbstractC6168mv2) this.S;
        return Boolean.valueOf(abstractC6168mv2.c() || (abstractC6168mv2 instanceof C4830hv2));
    }
}
