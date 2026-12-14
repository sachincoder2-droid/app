package defpackage;

/* JADX INFO: renamed from: Uy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2180Uy2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2180Uy2) r((InterfaceC4174fU) obj2, (AbstractC2176Ux2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2180Uy2 c2180Uy2 = new C2180Uy2(2, interfaceC4174fU);
        c2180Uy2.S = obj;
        return c2180Uy2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(!AbstractC2894ag3.b((AbstractC2176Ux2) this.S, C1864Rx2.a));
    }
}
