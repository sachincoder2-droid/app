package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CK extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ HK S;
    public final /* synthetic */ C3064bK T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CK(HK hk, C3064bK c3064bK, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = hk;
        this.T = c3064bK;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((CK) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new CK(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return this.S.b.b(this.T);
    }
}
