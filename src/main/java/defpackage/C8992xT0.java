package defpackage;

/* JADX INFO: renamed from: xT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8992xT0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC2232Vl2 S;
    public final /* synthetic */ C8322uy1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8992xT0(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1) {
        super(2, interfaceC4174fU);
        this.S = interfaceC6123mk1;
        this.T = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8992xT0 c8992xT0 = (C8992xT0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c8992xT0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8992xT0(interfaceC4174fU, (InterfaceC6123mk1) this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        int iIntValue = ((Number) ((InterfaceC6123mk1) this.S).getValue()).intValue();
        C7916tS0 c7916tS0 = C7916tS0.a;
        if (iIntValue != C7916tS0.g) {
            C7916tS0.g = ((Number) ((InterfaceC6123mk1) this.S).getValue()).intValue();
            AbstractC0762Hi.g(1, this.T);
        }
        return UG2.a;
    }
}
