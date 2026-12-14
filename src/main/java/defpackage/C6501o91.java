package defpackage;

/* JADX INFO: renamed from: o91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6501o91 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C0853Ie2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6501o91(C0853Ie2 c0853Ie2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c0853Ie2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6501o91 c6501o91 = (C6501o91) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6501o91.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6501o91(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C0853Ie2.N(this.S);
        return UG2.a;
    }
}
