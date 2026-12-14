package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YM2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2630Zh0 S;
    public final /* synthetic */ boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YM2(C2630Zh0 c2630Zh0, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2630Zh0;
        this.T = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((YM2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new YM2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C2422Xh0 c2422Xh0C;
        Gg3.i(obj);
        C2630Zh0 c2630Zh0 = this.S;
        boolean z = this.T;
        c2630Zh0.getClass();
        synchronized (C2630Zh0.h) {
            c2422Xh0C = c2630Zh0.c(z);
        }
        return c2422Xh0C;
    }
}
