package defpackage;

/* JADX INFO: renamed from: lF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5720lF extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ EG S;
    public final /* synthetic */ HE T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5720lF(EG eg, HE he, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = eg;
        this.T = he;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5720lF) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5720lF(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean zO;
        Gg3.i(obj);
        EG eg = this.S;
        HE he = this.T;
        synchronized (eg.b) {
            try {
                eg.c = he;
                zO = false;
                boolean z = he.b == null && he.c.isEmpty() && AbstractC2894ag3.b(he.a, new C9471zF());
                if (!eg.d || !z) {
                    zO = Bb3.o(eg.a, AbstractC3434ch3.b(he));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Boolean.valueOf(zO);
    }
}
