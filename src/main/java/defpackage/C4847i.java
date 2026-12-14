package defpackage;

import android.content.Context;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4847i extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4847i(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4847i) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4847i c4847i = new C4847i(this.T, interfaceC4174fU);
        c4847i.S = obj;
        return c4847i;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object nu2;
        Context context = this.T;
        Gg3.i(obj);
        try {
            Process processExec = Runtime.getRuntime().exec(new String[]{"su", "-c", "pm grant " + context.getPackageName() + " android.permission.WRITE_SECURE_SETTINGS"});
            try {
                nu1 = Boolean.valueOf(processExec.waitFor(25L, TimeUnit.SECONDS));
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (!((Boolean) nu1).booleanValue()) {
                try {
                    processExec.destroy();
                } catch (Throwable unused) {
                }
                AbstractC3806e6.c("A11Y root grant: timed out");
                return EnumC4579h.R;
            }
            boolean z = context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0;
            File file = AbstractC3806e6.a;
            try {
                nu2 = new Integer(processExec.exitValue());
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            Integer num = new Integer(-1);
            if (nu2 instanceof NU1) {
                nu2 = num;
            }
            AbstractC3806e6.c("A11Y root grant: exit=" + nu2 + " granted=" + z);
            return z ? EnumC4579h.O : EnumC4579h.Q;
        } catch (Exception unused2) {
            AbstractC3806e6.c("A11Y root grant: no su");
            return EnumC4579h.P;
        }
    }
}
