package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: k81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5424k81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ TG0 T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5424k81(TG0 tg0, MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = tg0;
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5424k81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5424k81 c5424k81 = new C5424k81(this.T, this.U, interfaceC4174fU);
        c5424k81.S = obj;
        return c5424k81;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [NU1] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ?? nu1;
        List list;
        Gg3.i(obj);
        if (this.T == null) {
            try {
                C2772aE c2772aEI = C2772aE.k.i(this.U.getApplicationContext());
                synchronized (c2772aEI) {
                    c2772aEI.c();
                    c2772aEI.b();
                    c2772aEI.i = System.currentTimeMillis();
                    C2544Yl2 c2544Yl2 = c2772aEI.e;
                    Q50 q50 = Q50.O;
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, q50);
                    c2772aEI.e();
                }
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }
        MayaForegroundService mayaForegroundService = this.U;
        GD0 gd0 = MayaForegroundService.T5;
        mayaForegroundService.getClass();
        try {
            C2772aE c2772aEI2 = C2772aE.k.i(mayaForegroundService.getApplicationContext());
            synchronized (c2772aEI2) {
                c2772aEI2.c();
                list = (List) c2772aEI2.e.getValue();
            }
            List<C3040bE> listM0 = AbstractC6552oM.m0(200, list);
            nu1 = new ArrayList(AbstractC7088qM.r(listM0, 10));
            for (C3040bE c3040bE : listM0) {
                nu1.add(new C3307cE(c3040bE.b, c3040bE.a, false));
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Q50 q51 = Q50.O;
        boolean z = nu1 instanceof NU1;
        ?? r0 = nu1;
        if (z) {
            r0 = q51;
        }
        return (List) r0;
    }
}
