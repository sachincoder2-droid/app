package defpackage;

/* JADX INFO: renamed from: gz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4576gz0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5646kz0 S;
    public final /* synthetic */ AbstractC5506kS1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4576gz0(C5646kz0 c5646kz0, C4168fS1 c4168fS1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5646kz0;
        this.T = c4168fS1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4576gz0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4576gz0(this.S, (C4168fS1) this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return C5646kz0.d(this.S, ((C4168fS1) this.T).a);
    }
}
