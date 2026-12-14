package defpackage;

/* JADX INFO: renamed from: kF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5455kF2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5991mF2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5455kF2(C5991mF2 c5991mF2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5991mF2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5455kF2 c5455kF2 = (C5455kF2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c5455kF2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5455kF2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5991mF2 c5991mF2 = this.S;
        synchronized (c5991mF2.b) {
            C5991mF2.a(c5991mF2);
        }
        return UG2.a;
    }
}
