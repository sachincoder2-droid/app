package defpackage;

/* JADX INFO: renamed from: Me1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1267Me1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2203Ve1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1267Me1(C2203Ve1 c2203Ve1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2203Ve1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1267Me1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1267Me1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C7701se1 c7701se1 = C7701se1.a;
        C2203Ve1 c2203Ve1 = this.S;
        return C7701se1.b(C2203Ve1.b(this.S).size(), c2203Ve1.a, ((Boolean) c2203Ve1.j.a()).booleanValue(), true);
    }
}
