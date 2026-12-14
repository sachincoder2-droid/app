package defpackage;

import java.util.List;

/* JADX INFO: renamed from: aB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2760aB extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8387vC S;
    public final /* synthetic */ HA T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2760aB(C8387vC c8387vC, HA ha, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8387vC;
        this.T = ha;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2760aB) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2760aB(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        List list = C4906iC.a;
        return C4906iC.a(this.S, 1 - C4098fB.k.b, this.T.a, true);
    }
}
