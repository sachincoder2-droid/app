package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class GH2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GH2(Context context, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((GH2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        GH2 gh2 = new GH2(this.T, this.U, interfaceC4174fU);
        gh2.S = obj;
        return gh2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        Context context = this.T;
        try {
            if (Re3.b == null) {
                C1277Mh c1277Mh = new C1277Mh(2);
                AbstractC4986iW.l(context, c1277Mh, new IntentFilter("com.getmaya.android.UNLOCK_WAIT_CANCEL"));
                Re3.b = c1277Mh;
            }
        } catch (Throwable unused) {
        }
        Context context2 = this.T;
        long j = this.U;
        try {
            NotificationManager notificationManager = (NotificationManager) context2.getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("maya_unlock_wait", AbstractC8765wc3.h(context2, R.string.system_channel_unlock, new Object[0]), 4));
            PendingIntent broadcast = PendingIntent.getBroadcast(context2, 7365, new Intent("com.getmaya.android.UNLOCK_WAIT_CANCEL").setPackage(context2.getPackageName()), 201326592);
            String strH = AbstractC8765wc3.h(context2, R.string.system_unlock_wait_text, new Object[0]);
            C0892Io1 c0892Io1 = new C0892Io1(context2, "maya_unlock_wait");
            c0892Io1.B.icon = android.R.drawable.ic_lock_lock;
            c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(context2, R.string.system_unlock_wait_title, new Object[0]));
            c0892Io1.f = C0892Io1.c(strH);
            C0684Go1 c0684Go1 = new C0684Go1();
            c0684Go1.P = C0892Io1.c(strH);
            c0892Io1.e(c0684Go1);
            c0892Io1.w = 1;
            c0892Io1.k = 1;
            c0892Io1.t = "reminder";
            c0892Io1.d(8, true);
            c0892Io1.d(2, true);
            c0892Io1.z = j + 5000;
            c0892Io1.a(0, AbstractC8765wc3.h(context2, R.string.system_unlock_wait_cancel, new Object[0]), broadcast);
            notificationManager.notify(7365, c0892Io1.b());
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return new OU1(nu1);
    }
}
