package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JF1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MF1 S;
    public final /* synthetic */ C5730lH1 T;
    public final /* synthetic */ Throwable U;
    public final /* synthetic */ GU1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JF1(MF1 mf1, C5730lH1 c5730lH1, Throwable th, GU1 gu1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mf1;
        this.T = c5730lH1;
        this.U = th;
        this.V = gu1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((JF1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new JF1(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        int i = this.S.a;
        C5730lH1 c5730lH1 = this.T;
        int i2 = c5730lH1.G;
        UG2 ug2 = UG2.a;
        if (i != i2) {
            return ug2;
        }
        String simpleName = this.U.getClass().getSimpleName();
        GU1 gu1 = this.V;
        C5730lH1.S("socket failure " + simpleName + " code=" + (gu1 != null ? gu1.R : 0));
        c5730lH1.O(0);
        return ug2;
    }
}
