package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.time.LocalDate;

/* JADX INFO: loaded from: classes.dex */
public final class X60 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ EnumC8410vH2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X60(Context context, EnumC8410vH2 enumC8410vH2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = enumC8410vH2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((X60) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        X60 x60 = new X60(this.T, this.U, interfaceC4174fU);
        x60.S = obj;
        return x60;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        Context context = this.T;
        EnumC8410vH2 enumC8410vH2 = this.U;
        try {
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("maya_guardian_enrol_notice", 0);
            long epochDay = LocalDate.now().toEpochDay();
            long j = sharedPreferences.getLong("posted_day", -1L);
            if (enumC8410vH2.b() && j != epochDay) {
                C6536oI.u(context);
                sharedPreferences.edit().putLong("posted_day", epochDay).apply();
                z = true;
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? Boolean.FALSE : nu1;
    }
}
