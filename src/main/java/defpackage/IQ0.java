package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IQ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ QQ0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IQ0(QQ0 qq0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = qq0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((IQ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        IQ0 iq0 = new IQ0(this.T, interfaceC4174fU);
        iq0.S = obj;
        return iq0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            try {
                nu1 = this.T.d();
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            String str = (String) nu1;
            QQ0.c.set(false);
            return str;
        } catch (Throwable th2) {
            QQ0.c.set(false);
            throw th2;
        }
    }
}
