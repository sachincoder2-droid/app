package defpackage;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class Z31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z31(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, boolean z) {
        super(2, interfaceC4174fU);
        this.T = z;
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Z31) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new Z31(interfaceC4174fU, this.U, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3488cv c3488cv;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            if (this.T) {
                C4291fv c4291fv = C4291fv.a;
                Context applicationContext = this.U.getApplicationContext();
                this.S = 1;
                obj = c4291fv.a(applicationContext, EnumC0714Gw.Q, this);
                if (obj == xu) {
                    return xu;
                }
                c3488cv = (C3488cv) obj;
            } else {
                C4291fv c4291fv2 = C4291fv.a;
                Context applicationContext2 = this.U.getApplicationContext();
                this.S = 2;
                obj = c4291fv2.e(this, applicationContext2, true);
                if (obj == xu) {
                    return xu;
                }
                c3488cv = (C3488cv) obj;
            }
        } else if (i == 1) {
            Gg3.i(obj);
            c3488cv = (C3488cv) obj;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            c3488cv = (C3488cv) obj;
        }
        if (c3488cv.a) {
            MayaForegroundService mayaForegroundService = this.U;
            GD0 gd0 = MayaForegroundService.T5;
            mayaForegroundService.N1();
        } else {
            File file = AbstractC3806e6.a;
            AbstractC7896tN0.l("CALL button ", this.T ? "answer" : "reject", " FAILED: ", c3488cv.b);
            MayaForegroundService mayaForegroundService2 = this.U;
            boolean z = this.T;
            String str = c3488cv.b;
            GD0 gd1 = MayaForegroundService.T5;
            NotificationManager notificationManager = (NotificationManager) mayaForegroundService2.getSystemService("notification");
            PendingIntent service = PendingIntent.getService(mayaForegroundService2, 21, new Intent(mayaForegroundService2, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ANSWER_CALL"), 67108864);
            PendingIntent service2 = PendingIntent.getService(mayaForegroundService2, 22, new Intent(mayaForegroundService2, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REJECT_CALL"), 67108864);
            String strH = AbstractC8765wc3.h(mayaForegroundService2, z ? R.string.system_call_pick_up_failed : R.string.system_call_reject_failed, new Object[0]);
            C0892Io1 c0892Io1 = new C0892Io1(mayaForegroundService2, "maya_calls");
            c0892Io1.B.icon = android.R.drawable.sym_call_incoming;
            c0892Io1.e = C0892Io1.c(strH);
            c0892Io1.f = C0892Io1.c(AbstractC5868ln2.p0(120, str));
            C0684Go1 c0684Go1 = new C0684Go1();
            c0684Go1.P = C0892Io1.c(str);
            c0892Io1.e(c0684Go1);
            c0892Io1.t = "call";
            c0892Io1.k = 1;
            c0892Io1.d(2, true);
            c0892Io1.a(android.R.drawable.sym_action_call, AbstractC8765wc3.h(mayaForegroundService2, R.string.system_call_action_pick_up, new Object[0]), service);
            c0892Io1.a(android.R.drawable.ic_menu_close_clear_cancel, AbstractC8765wc3.h(mayaForegroundService2, R.string.system_call_action_reject, new Object[0]), service2);
            try {
                notificationManager.notify(23, c0892Io1.b());
            } catch (Throwable unused) {
            }
        }
        MayaForegroundService mayaForegroundService3 = this.U;
        GD0 gd2 = MayaForegroundService.T5;
        mayaForegroundService3.k3();
        if (this.U.e0) {
            MayaForegroundService mayaForegroundService4 = this.U;
            if (mayaForegroundService4.g0 == null) {
                mayaForegroundService4.J3();
            }
        }
        return UG2.a;
    }
}
