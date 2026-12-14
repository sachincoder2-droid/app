package defpackage;

/* JADX INFO: renamed from: lg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5837lg2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5837lg2) r((InterfaceC4174fU) obj2, (C2893ag2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5837lg2 c5837lg2 = new C5837lg2(2, interfaceC4174fU);
        c5837lg2.S = obj;
        return c5837lg2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2893ag2 c2893ag2 = (C2893ag2) this.S;
        return Boolean.valueOf(c2893ag2 != null && c2893ag2.b());
    }
}
