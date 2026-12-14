package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CI1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ AbstractC6065mY0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CI1(AbstractC6065mY0 abstractC6065mY0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = abstractC6065mY0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((CI1) r((InterfaceC4174fU) obj2, (AbstractC6065mY0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        CI1 ci1 = new CI1(this.T, interfaceC4174fU);
        ci1.S = obj;
        return ci1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        AbstractC6065mY0 abstractC6065mY0 = (AbstractC6065mY0) this.S;
        return Boolean.valueOf(abstractC6065mY0 != this.T && ((abstractC6065mY0 instanceof C5529kY0) || (abstractC6065mY0 instanceof C5261jY0) || (abstractC6065mY0 instanceof C4459gY0) || (abstractC6065mY0 instanceof C5797lY0)));
    }
}
