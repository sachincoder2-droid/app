package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class C61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61(InterfaceC4174fU interfaceC4174fU, Context context, boolean z) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C61 c61 = (C61) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c61.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C61(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z = this.T;
        Gg3.i(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context context = this.S;
        if (jCurrentTimeMillis - context.getApplicationContext().getSharedPreferences("maya_agentic_plan_notice", 0).getLong("told_at", 0L) >= 86400000) {
            Context applicationContext = context.getApplicationContext();
            try {
                applicationContext.getApplicationContext().getSharedPreferences("maya_agentic_plan_notice", 0).edit().putLong("told_at", System.currentTimeMillis()).apply();
                NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
                notificationManager.createNotificationChannel(new NotificationChannel("maya_agentic_plan", AbstractC8765wc3.h(applicationContext, R.string.system_channel_agentic_plan, new Object[0]), 3));
                String strH = AbstractC8765wc3.h(applicationContext, z ? R.string.system_plan_notice_title_ended : R.string.system_plan_notice_title_none, new Object[0]);
                String strH2 = AbstractC8765wc3.h(applicationContext, R.string.system_plan_notice_text, new Object[0]);
                PendingIntent activity = PendingIntent.getActivity(applicationContext, 7311, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("open_route", "settings_voice_engine").addFlags(335544320), 201326592);
                PendingIntent activity2 = PendingIntent.getActivity(applicationContext, 7312, new Intent("android.intent.action.VIEW", Uri.parse("https://getmaya.online/dashboard/agentic")).addFlags(268435456), 201326592);
                C0892Io1 c0892Io1 = new C0892Io1(applicationContext, "maya_agentic_plan");
                c0892Io1.B.icon = android.R.drawable.ic_dialog_info;
                c0892Io1.e = C0892Io1.c(strH);
                c0892Io1.f = C0892Io1.c(strH2);
                C0684Go1 c0684Go1 = new C0684Go1();
                c0684Go1.P = C0892Io1.c(strH2);
                c0892Io1.e(c0684Go1);
                c0892Io1.d(8, true);
                c0892Io1.d(16, true);
                c0892Io1.g = activity;
                c0892Io1.a(0, AbstractC8765wc3.h(applicationContext, R.string.settings_voice_plan_buy, new Object[0]), activity2);
                notificationManager.notify(7311, c0892Io1.b());
            } catch (Throwable unused) {
            }
            File file = AbstractC3806e6.a;
            AbstractC6079mb1.k("AGENTIC plan notice posted ended=", z);
        }
        return UG2.a;
    }
}
