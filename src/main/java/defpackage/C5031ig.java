package defpackage;

/* JADX INFO: renamed from: ig, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5031ig extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6102mg S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5031ig(C6102mg c6102mg, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c6102mg;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5031ig) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5031ig(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        Gg3.i(obj);
        C6102mg c6102mg = this.S;
        synchronized (c6102mg.c) {
            c6102mg.e();
            z = c6102mg.e == null || System.currentTimeMillis() - c6102mg.g >= 86400000;
        }
        if (z) {
            C6102mg.a(this.S);
        }
        return Boolean.valueOf(z);
    }
}
