package defpackage;

/* JADX INFO: renamed from: zW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9539zW extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9539zW) r((InterfaceC4174fU) obj2, (AbstractC2128Ul2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9539zW c9539zW = new C9539zW(2, interfaceC4174fU);
        c9539zW.S = obj;
        return c9539zW;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(!(((AbstractC2128Ul2) this.S) instanceof C9303yd0));
    }
}
