package defpackage;

/* JADX INFO: renamed from: dj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3711dj2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6887pc0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3711dj2(C6887pc0 c6887pc0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c6887pc0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3711dj2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3711dj2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return this.S.a();
    }
}
