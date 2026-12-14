package defpackage;

import java.io.File;

/* JADX INFO: renamed from: vB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8385vB1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ AbstractC1344Mx2 S;
    public final /* synthetic */ C1033Jx2 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8385vB1(AbstractC1344Mx2 abstractC1344Mx2, C1033Jx2 c1033Jx2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = abstractC1344Mx2;
        this.T = c1033Jx2;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8385vB1 c8385vB1 = (C8385vB1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c8385vB1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8385vB1(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.U.setValue(null);
        this.V.setValue(null);
        AbstractC1344Mx2 abstractC1344Mx2 = this.S;
        if (abstractC1344Mx2 != null) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c(C0675Gm0.b0("row", abstractC1344Mx2, 0L, this.T, null));
        }
        return UG2.a;
    }
}
