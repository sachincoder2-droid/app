package defpackage;

/* JADX INFO: renamed from: Sc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1883Sc1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2195Vc1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1883Sc1(C2195Vc1 c2195Vc1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2195Vc1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C1883Sc1 c1883Sc1 = (C1883Sc1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c1883Sc1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1883Sc1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2195Vc1 c2195Vc1 = this.S;
        int i = c2195Vc1.g;
        if (i > 0) {
            c2195Vc1.g = i - 1;
        }
        if (c2195Vc1.g <= 0) {
            c2195Vc1.j = false;
            if (c2195Vc1.t && c2195Vc1.b == null && c2195Vc1.k == null) {
                c2195Vc1.e();
            }
        }
        return UG2.a;
    }
}
