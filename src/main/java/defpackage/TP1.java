package defpackage;

import android.content.Intent;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public final class TP1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ PackageManager T;
    public final /* synthetic */ Intent U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TP1(PackageManager packageManager, Intent intent, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = packageManager;
        this.U = intent;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((TP1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        TP1 tp1 = new TP1(this.T, this.U, interfaceC4174fU);
        tp1.S = obj;
        return tp1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            nu1 = Boolean.valueOf(this.T.resolveActivity(this.U, 0) != null);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? Boolean.FALSE : nu1;
    }
}
