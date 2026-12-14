package defpackage;

/* JADX INFO: renamed from: mR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6038mR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ NR1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6038mR1(InterfaceC4174fU interfaceC4174fU, NR1 nr1, String str) {
        super(2, interfaceC4174fU);
        this.S = nr1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6038mR1 c6038mR1 = (C6038mR1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6038mR1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6038mR1(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.d(new C4027ew(this.T));
        return UG2.a;
    }
}
