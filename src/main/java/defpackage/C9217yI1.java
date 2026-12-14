package defpackage;

/* JADX INFO: renamed from: yI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9217yI1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9217yI1) r((InterfaceC4174fU) obj2, (C3315cG) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9217yI1 c9217yI1 = new C9217yI1(2, interfaceC4174fU);
        c9217yI1.S = obj;
        return c9217yI1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3315cG c3315cG = (C3315cG) this.S;
        return Boolean.valueOf(c3315cG != null && c3315cG.a());
    }
}
