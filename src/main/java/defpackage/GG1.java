package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC0035Ai0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GG1(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((GG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new GG1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return this.S.a();
    }
}
