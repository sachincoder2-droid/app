package defpackage;

/* JADX INFO: renamed from: Gy0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0723Gy0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ AbstractC5506kS1 S;
    public final /* synthetic */ C2296Wb2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0723Gy0(C4168fS1 c4168fS1, C2296Wb2 c2296Wb2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c4168fS1;
        this.T = c2296Wb2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0723Gy0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0723Gy0((C4168fS1) this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return AbstractC3157bf3.d(((C4168fS1) this.S).a, this.T);
    }
}
