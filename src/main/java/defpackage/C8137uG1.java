package defpackage;

/* JADX INFO: renamed from: uG1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8137uG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5730lH1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8137uG1(C5730lH1 c5730lH1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5730lH1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8137uG1 c8137uG1 = (C8137uG1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c8137uG1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8137uG1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        DX0 dx0 = DX0.c;
        C7592sE0 c7592sE0 = C5730lH1.Y;
        this.S.w(dx0);
        return UG2.a;
    }
}
