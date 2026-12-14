package defpackage;

/* JADX INFO: renamed from: pu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6965pu extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9644zu S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6965pu(C9644zu c9644zu, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9644zu;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6965pu) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6965pu(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return this.S.b();
    }
}
