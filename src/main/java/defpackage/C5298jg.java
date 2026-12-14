package defpackage;

/* JADX INFO: renamed from: jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5298jg extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6102mg S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5298jg(C6102mg c6102mg, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c6102mg;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5298jg) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5298jg(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return new Integer(C6102mg.a(this.S).size());
    }
}
