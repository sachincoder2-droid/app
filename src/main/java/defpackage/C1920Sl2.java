package defpackage;

/* JADX INFO: renamed from: Sl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1920Sl2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1920Sl2) r((InterfaceC4174fU) obj2, (EnumC4469ga2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1920Sl2 c1920Sl2 = new C1920Sl2(2, interfaceC4174fU);
        c1920Sl2.S = obj;
        return c1920Sl2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(((EnumC4469ga2) this.S) != EnumC4469ga2.O);
    }
}
