package defpackage;

/* JADX INFO: renamed from: tX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7936tX0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ XS S;
    public final /* synthetic */ C9544zX0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7936tX0(XS xs, C9544zX0 c9544zX0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = xs;
        this.T = c9544zX0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7936tX0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7936tX0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        String str = (String) C9544zX0.g.get(this.S.d);
        if (str != null) {
            C9544zX0 c9544zX0 = this.T;
            c9544zX0.getClass();
            try {
                nu1 = Boolean.valueOf(c9544zX0.b.getPackageManager().getLaunchIntentForPackage(str) != null);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (((Boolean) nu1).booleanValue()) {
                return str;
            }
        }
        return null;
    }
}
