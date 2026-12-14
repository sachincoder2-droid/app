package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BH0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ EH0 S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BH0(EH0 eh0, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = eh0;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((BH0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new BH0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return this.S.a(this.T);
    }
}
