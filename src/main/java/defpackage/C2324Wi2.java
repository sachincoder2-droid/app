package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Wi2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2324Wi2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6887pc0 S;
    public final /* synthetic */ C5013ic0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324Wi2(C6887pc0 c6887pc0, C5013ic0 c5013ic0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c6887pc0;
        this.T = c5013ic0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2324Wi2 c2324Wi2 = (C2324Wi2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c2324Wi2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2324Wi2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C6887pc0 c6887pc0 = this.S;
        long j = this.T.a;
        synchronized (c6887pc0.b) {
            List listC = c6887pc0.c();
            AbstractC8159uM.w(listC, new C1873Sa(2, j), true);
            c6887pc0.f(listC);
        }
        return UG2.a;
    }
}
