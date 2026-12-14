package defpackage;

/* JADX INFO: renamed from: Iv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0918Iv extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C8516vg2 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ EnumC6169mw V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0918Iv(C8516vg2 c8516vg2, int i, EnumC6169mw enumC6169mw, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c8516vg2;
        this.U = i;
        this.V = enumC6169mw;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0918Iv) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0918Iv c0918Iv = new C0918Iv(this.T, this.U, this.V, interfaceC4174fU);
        c0918Iv.S = obj;
        return c0918Iv;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            nu1 = C8516vg2.d(this.T, this.U, this.V);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
