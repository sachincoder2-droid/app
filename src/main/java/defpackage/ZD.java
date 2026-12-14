package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZD extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2772aE S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZD(C2772aE c2772aE, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2772aE;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((ZD) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new ZD(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2772aE c2772aE = this.S;
        String str = (String) c2772aE.c.getAndSet(null);
        UG2 ug2 = UG2.a;
        if (str == null) {
            return ug2;
        }
        Bb3.o(c2772aE.a, str);
        return ug2;
    }
}
