package defpackage;

/* JADX INFO: renamed from: c82, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3284c82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Z52 S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3284c82(Z52 z52, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = z52;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3284c82) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3284c82(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        L12 l12 = L12.a;
        float f = AbstractC5693l82.a;
        return L12.b(this.S, (String) this.T.getValue(), 40);
    }
}
