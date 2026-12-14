package defpackage;

import java.util.List;

/* JADX INFO: renamed from: b61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3006b61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9293yb0 S;
    public final /* synthetic */ List T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C1755Qw1 V;
    public final /* synthetic */ C1404Nm2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3006b61(C9293yb0 c9293yb0, List list, String str, C1755Qw1 c1755Qw1, C1404Nm2 c1404Nm2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9293yb0;
        this.T = list;
        this.U = str;
        this.V = c1755Qw1;
        this.W = c1404Nm2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3006b61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3006b61(this.S, this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(this.S.i("front", this.T, this.U, this.V, this.W.a));
    }
}
