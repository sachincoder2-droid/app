package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: Qy0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1762Qy0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ AbstractC5506kS1 T;
    public final /* synthetic */ C5646kz0 U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1762Qy0(AbstractC5506kS1 abstractC5506kS1, C5646kz0 c5646kz0, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = abstractC5506kS1;
        this.U = c5646kz0;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1762Qy0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1762Qy0 c1762Qy0 = new C1762Qy0(this.T, this.U, this.V, interfaceC4174fU);
        c1762Qy0.S = obj;
        return c1762Qy0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            boolean z = this.T instanceof C5238jS1;
            C5646kz0 c5646kz0 = this.U;
            String str = this.V;
            if (z) {
                ConcurrentHashMap.KeySetView keySetView = AbstractC9121xx0.a;
                AbstractC9121xx0.e(c5646kz0.a, new R8(str, 23));
            } else {
                ConcurrentHashMap.KeySetView keySetView2 = AbstractC9121xx0.a;
                AbstractC9121xx0.b(c5646kz0.a, str);
            }
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return new OU1(nu1);
    }
}
