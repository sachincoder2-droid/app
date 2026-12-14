package defpackage;

/* JADX INFO: renamed from: vL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8423vL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ ML S;
    public final /* synthetic */ C3064bK T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8423vL(ML ml, C3064bK c3064bK, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ml;
        this.T = c3064bK;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws Throwable {
        C8423vL c8423vL = (C8423vL) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c8423vL.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8423vL(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        Gg3.i(obj);
        C6630oe1 c6630oe1 = this.S.c;
        if (c6630oe1 != null) {
            C6630oe1.p(c6630oe1, AbstractC1258Mc0.j("User ne '", this.T.b, "' naam ka project/website banwaya tha - ", AbstractC5868ln2.p0(160, this.U)), "project", 2, null, 24);
        }
        return UG2.a;
    }
}
