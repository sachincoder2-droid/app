package defpackage;

/* JADX INFO: renamed from: kD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5447kD2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C6787pD2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5447kD2(C6787pD2 c6787pD2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c6787pD2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5447kD2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5447kD2 c5447kD2 = new C5447kD2(this.T, interfaceC4174fU);
        c5447kD2.S = obj;
        return c5447kD2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object nu2;
        Gg3.i(obj);
        C6787pD2 c6787pD2 = this.T;
        try {
            c6787pD2.getClass();
            try {
                nu2 = new QQ0(c6787pD2.a).d();
            } catch (Throwable th) {
                nu2 = new NU1(th);
            }
            if (nu2 instanceof NU1) {
                nu2 = null;
            }
            nu1 = (String) nu2;
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
