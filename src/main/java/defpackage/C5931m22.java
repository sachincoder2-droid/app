package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: m22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5931m22 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5931m22(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5931m22) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5931m22 c5931m22 = new C5931m22(this.T, interfaceC4174fU);
        c5931m22.S = obj;
        return c5931m22;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            TR trQ = TR.f.q(this.T);
            synchronized (trQ.d) {
                nu1 = AbstractC5580ki3.b(trQ.m());
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
