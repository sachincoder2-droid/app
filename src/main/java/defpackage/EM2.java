package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;

/* JADX INFO: loaded from: classes.dex */
public final class EM2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EM2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((EM2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        EM2 em2 = new EM2(this.T, interfaceC4174fU);
        em2.S = obj;
        return em2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object nu2;
        Object nu3;
        Gg3.i(obj);
        Context applicationContext = this.T.getApplicationContext();
        try {
            C9238yN2 c9238yN2 = C9238yN2.a;
            C9238yN2.E(applicationContext);
        } catch (Throwable unused) {
        }
        if (AbstractC4986iW.d(applicationContext, "android.permission.RECORD_AUDIO") != 0) {
            return CM2.P;
        }
        try {
            C9238yN2 c9238yN3 = C9238yN2.a;
            nu1 = Boolean.valueOf(C9238yN2.y());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        if (!((Boolean) nu1).booleanValue()) {
            return CM2.Q;
        }
        try {
            nu2 = C0561Fj2.g.g(applicationContext);
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = null;
        }
        if (nu2 == null) {
            return CM2.R;
        }
        try {
            boolean z = HunterSttNative.INSTANCE.getAvailable() && C0083Au0.o.g(applicationContext);
            if (z) {
                C7191qj1.U = true;
            }
            nu3 = Boolean.valueOf(z);
        } catch (Throwable th3) {
            nu3 = new NU1(th3);
        }
        Object obj3 = Boolean.FALSE;
        if (nu3 instanceof NU1) {
            nu3 = obj3;
        }
        return !((Boolean) nu3).booleanValue() ? CM2.S : CM2.O;
    }
}
