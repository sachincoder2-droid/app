package defpackage;

/* JADX INFO: renamed from: q61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7022q61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7022q61) r((InterfaceC4174fU) obj2, (EnumC5004ia1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7022q61 c7022q61 = new C7022q61(2, interfaceC4174fU);
        c7022q61.S = obj;
        return c7022q61;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(((EnumC5004ia1) this.S) == EnumC5004ia1.R);
    }
}
