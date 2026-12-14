package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.SystemClock;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class N41 implements InterfaceC9576ze0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ MayaForegroundService P;

    public /* synthetic */ N41(MayaForegroundService mayaForegroundService, int i) {
        this.O = i;
        this.P = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        Object nu1;
        switch (this.O) {
            case 0:
                EnumC5004ia1 enumC5004ia1 = (EnumC5004ia1) obj;
                this.P.R0 = enumC5004ia1 == EnumC5004ia1.Q ? SystemClock.elapsedRealtime() : 0L;
                break;
            default:
                EnumC8942xG2 enumC8942xG2 = (EnumC8942xG2) obj;
                EnumC8942xG2 enumC8942xG3 = this.P.L5;
                if (enumC8942xG3 != null && enumC8942xG3 != enumC8942xG2) {
                    MayaForegroundService mayaForegroundService = this.P;
                    NotificationManager notificationManager = (NotificationManager) mayaForegroundService.getSystemService("notification");
                    for (Map.Entry entry : PU0.g(new C5911ly1("maya_session", Integer.valueOf(R.string.system_channel_session)), new C5911ly1("maya_calls", Integer.valueOf(R.string.system_channel_calls)), new C5911ly1("maya_faces", Integer.valueOf(R.string.system_channel_faces)), new C5911ly1("maya_coding", Integer.valueOf(R.string.system_channel_coding)), new C5911ly1("maya_research", Integer.valueOf(R.string.system_channel_research)), new C5911ly1("maya_video_script", Integer.valueOf(R.string.system_channel_scripts)), new C5911ly1("maya_market_analysis", Integer.valueOf(R.string.system_channel_analysis)), new C5911ly1("maya_marketing", Integer.valueOf(R.string.system_channel_marketing)), new C5911ly1("maya_watches", Integer.valueOf(R.string.system_channel_watches)), new C5911ly1("maya_price_alerts", Integer.valueOf(R.string.system_channel_alerts)), new C5911ly1("maya_health", Integer.valueOf(R.string.system_channel_health))).entrySet()) {
                        String str = (String) entry.getKey();
                        int iIntValue = ((Number) entry.getValue()).intValue();
                        try {
                            nu1 = notificationManager.getNotificationChannel(str);
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        if (nu1 instanceof NU1) {
                            nu1 = null;
                        }
                        NotificationChannel notificationChannel = (NotificationChannel) nu1;
                        if (notificationChannel != null) {
                            NotificationChannel notificationChannel2 = new NotificationChannel(str, AbstractC8765wc3.h(mayaForegroundService, iIntValue, new Object[0]), notificationChannel.getImportance());
                            notificationChannel2.setDescription(notificationChannel.getDescription());
                            notificationManager.createNotificationChannel(notificationChannel2);
                        }
                        break;
                    }
                    if (mayaForegroundService.K5) {
                        try {
                            mayaForegroundService.Z3(mayaForegroundService.M5);
                            break;
                        } catch (Throwable unused) {
                        }
                    }
                }
                break;
        }
        return UG2.a;
    }
}
