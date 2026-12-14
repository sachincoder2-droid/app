package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Tr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2046Tr0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2046Tr0(int i, int i2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = i;
        this.T = i2;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2046Tr0 c2046Tr0 = (C2046Tr0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c2046Tr0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2046Tr0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        if (this.S > 0 && this.T > 0) {
            List list = AbstractC2670Zr0.a;
            this.U.setValue(Boolean.TRUE);
        }
        return UG2.a;
    }
}
