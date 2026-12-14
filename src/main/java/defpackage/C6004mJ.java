package defpackage;

/* JADX INFO: renamed from: mJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6004mJ extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C5468kJ T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6004mJ(C5468kJ c5468kJ, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5468kJ;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6004mJ) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6004mJ c6004mJ = new C6004mJ(this.T, this.U, interfaceC4174fU);
        c6004mJ.S = obj;
        return c6004mJ;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            nu1 = C5468kJ.d.K(this.T.a, ((C3064bK) this.U.getValue()).a);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? Q50.O : nu1;
    }
}
