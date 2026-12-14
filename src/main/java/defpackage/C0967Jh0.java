package defpackage;

/* JADX INFO: renamed from: Jh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0967Jh0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0967Jh0) r((InterfaceC4174fU) obj2, (EnumC5004ia1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0967Jh0 c0967Jh0 = new C0967Jh0(2, interfaceC4174fU);
        c0967Jh0.S = obj;
        return c0967Jh0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(((EnumC5004ia1) this.S) != EnumC5004ia1.P);
    }
}
