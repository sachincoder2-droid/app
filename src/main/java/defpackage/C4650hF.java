package defpackage;

import java.util.List;

/* JADX INFO: renamed from: hF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4650hF extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ OJ1 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4650hF(OJ1 oj1, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = oj1;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4650hF) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4650hF(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        List list = O60.k;
        O60 o60E = F63.e(this.T);
        C9203yF c9203yF = C9203yF.a;
        return Rg3.r(this.S, o60E, (C0340Dg1) C9203yF.u.getValue(), C9203yF.w);
    }
}
