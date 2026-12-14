package defpackage;

/* JADX INFO: renamed from: aL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2800aL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ ML S;
    public final /* synthetic */ InterfaceC6084mc1 T;
    public final /* synthetic */ C3064bK U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2800aL(ML ml, C3675dc1 c3675dc1, C3064bK c3064bK, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ml;
        this.T = c3675dc1;
        this.U = c3064bK;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws Throwable {
        C2800aL c2800aL = (C2800aL) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c2800aL.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2800aL(this.S, (C3675dc1) this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        C6630oe1 c6630oe1;
        Gg3.i(obj);
        ML ml = this.S;
        C4410gM c4410gM = ml.e;
        C3675dc1 c3675dc1 = (C3675dc1) this.T;
        c4410gM.r(C3064bK.a(this.U, null, null, null, System.currentTimeMillis(), null, null, c3675dc1.a, c3675dc1.b, null, null, 6591));
        if (c3675dc1.c && (c6630oe1 = ml.c) != null) {
            C6630oe1.p(c6630oe1, AbstractC1258Mc0.j("'", this.U.b, "' website online hai: ", c3675dc1.b), "project", 2, null, 24);
        }
        return UG2.a;
    }
}
