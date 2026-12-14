package defpackage;

/* JADX INFO: renamed from: Wy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2388Wy2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5648kz2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2388Wy2(C5648kz2 c5648kz2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5648kz2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2388Wy2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2388Wy2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return AbstractC9450z93.b(this.S.a);
    }
}
