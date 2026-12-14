package defpackage;

/* JADX INFO: renamed from: zR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9521zR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ NR1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9521zR1(InterfaceC4174fU interfaceC4174fU, NR1 nr1, String str) {
        super(2, interfaceC4174fU);
        this.S = nr1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C9521zR1 c9521zR1 = (C9521zR1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c9521zR1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9521zR1(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        NR1 nr1 = this.S;
        String strT = nr1.t();
        String str = this.T;
        if (AbstractC2894ag3.b(strT, str) && str.length() > 0) {
            nr1.d(C3759dw.g);
        }
        return UG2.a;
    }
}
