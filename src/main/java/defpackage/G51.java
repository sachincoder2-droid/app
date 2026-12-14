package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class G51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((G51) r((InterfaceC4174fU) obj2, (EnumC5004ia1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        G51 g51 = new G51(2, interfaceC4174fU);
        g51.S = obj;
        return g51;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        EnumC5004ia1 enumC5004ia1 = (EnumC5004ia1) this.S;
        return Boolean.valueOf(enumC5004ia1 == EnumC5004ia1.Q || enumC5004ia1 == EnumC5004ia1.R);
    }
}
