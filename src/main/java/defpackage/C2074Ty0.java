package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: Ty0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2074Ty0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C5646kz0 T;
    public final /* synthetic */ C7513rx0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2074Ty0(C5646kz0 c5646kz0, C7513rx0 c7513rx0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5646kz0;
        this.U = c7513rx0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2074Ty0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2074Ty0 c2074Ty0 = new C2074Ty0(this.T, this.U, interfaceC4174fU);
        c2074Ty0.S = obj;
        return c2074Ty0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        C5646kz0 c5646kz0 = this.T;
        C7513rx0 c7513rx0 = this.U;
        try {
            ConcurrentHashMap.KeySetView keySetView = AbstractC9121xx0.a;
            AbstractC9121xx0.e(c5646kz0.a, new C2650Zm0(c7513rx0, 7));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return new OU1(nu1);
    }
}
