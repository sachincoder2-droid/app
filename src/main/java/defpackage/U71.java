package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class U71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U71(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((U71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        U71 u71 = new U71(this.T, interfaceC4174fU);
        u71.S = obj;
        return u71;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [NU1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ?? nu1;
        Gg3.i(obj);
        try {
            ArrayList arrayListT = new C4410gM(this.T.getApplicationContext()).t();
            nu1 = new ArrayList();
            for (Object obj2 : arrayListT) {
                if (((C4142fM) obj2).c) {
                    nu1.add(obj2);
                }
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? Q50.O : nu1;
    }
}
