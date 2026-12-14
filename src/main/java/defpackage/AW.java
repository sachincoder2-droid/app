package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AW extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ AbstractC2128Ul2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AW(AbstractC2128Ul2 abstractC2128Ul2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = abstractC2128Ul2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((AW) r((InterfaceC4174fU) obj2, (AbstractC2128Ul2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        AW aw = new AW(this.T, interfaceC4174fU);
        aw.S = obj;
        return aw;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        AbstractC2128Ul2 abstractC2128Ul2 = (AbstractC2128Ul2) this.S;
        return Boolean.valueOf((abstractC2128Ul2 instanceof C4450gW) && abstractC2128Ul2.a <= this.T.a);
    }
}
