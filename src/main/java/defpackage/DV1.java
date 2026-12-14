package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class DV1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DV1(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DV1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new DV1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        boolean zBooleanValue = false;
        if (Build.VERSION.SDK_INT >= 34) {
            Context context = this.S;
            if (!AbstractC0190Bv.a(context) && !context.getSharedPreferences("maya_ring_ui", 0).getBoolean("fsi_card_done", false)) {
                try {
                    nu1 = Boolean.valueOf(!UN0.e.g(context).a().isEmpty());
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Object obj2 = Boolean.FALSE;
                if (nu1 instanceof NU1) {
                    nu1 = obj2;
                }
                zBooleanValue = ((Boolean) nu1).booleanValue();
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
