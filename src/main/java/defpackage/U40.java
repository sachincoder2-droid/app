package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class U40 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ T40 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U40(T40 t40, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = t40;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((U40) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new U40(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return this.S.a();
    }
}
