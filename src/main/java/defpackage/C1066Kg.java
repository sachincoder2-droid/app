package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.List;

/* JADX INFO: renamed from: Kg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1066Kg extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C5303jh T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ C8590vy1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1066Kg(C5303jh c5303jh, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8590vy1 c8590vy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5303jh;
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = c8590vy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C1066Kg c1066Kg = (C1066Kg) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c1066Kg.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1066Kg c1066Kg = new C1066Kg(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
        c1066Kg.S = obj;
        return c1066Kg;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        C5303jh c5303jh = this.T;
        boolean z = false;
        boolean z2 = c5303jh.a.getBoolean("fingerprint", false);
        Context context = this.U;
        this.V.setValue(Boolean.valueOf(z2 && AbstractC3553d83.c(context) == EnumC0431Ed0.O));
        if (c5303jh.a.getBoolean("face_unlock", false)) {
            try {
                C9561zb0 c9561zb0 = C9561zb0.a;
                C9561zb0.e(context);
                nu1 = Boolean.valueOf(C9561zb0.d());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (((Boolean) nu1).booleanValue()) {
                z = true;
            }
        }
        this.W.setValue(Boolean.valueOf(z));
        C0772Hk1 c0772Hk1 = WD1.a;
        List list = AbstractC3309cE1.a;
        this.X.i(AbstractC3309cE1.a(WD1.f(context), System.currentTimeMillis(), SystemClock.elapsedRealtime()));
        return UG2.a;
    }
}
