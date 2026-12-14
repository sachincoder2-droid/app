package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: renamed from: u71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8098u71 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ MayaForegroundService Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8098u71(MayaForegroundService mayaForegroundService, int i) {
        super(3);
        this.P = i;
        this.Q = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String strI2;
        String strI3;
        Object obj4;
        switch (this.P) {
            case 0:
                MayaForegroundService mayaForegroundService = this.Q;
                AbstractC5030if3.f(mayaForegroundService.O, null, 0, new K41(mayaForegroundService, ((Boolean) obj).booleanValue(), (C3064bK) obj2, (String) obj3, null), 3);
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                String str = (String) obj2;
                String str2 = (String) obj3;
                MayaForegroundService mayaForegroundService2 = this.Q;
                GD0 gd0 = MayaForegroundService.T5;
                mayaForegroundService2.getClass();
                if (zBooleanValue && mayaForegroundService2.O1) {
                    try {
                        mayaForegroundService2.m4.getClass();
                        C7057qE0.x(str2, false);
                    } catch (Exception e) {
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("RESEARCH board render failed: " + e);
                    }
                }
                if (zBooleanValue) {
                    AbstractC5030if3.f(mayaForegroundService2.O, AbstractC5651l00.b, 0, new C5945m51(mayaForegroundService2, str, str2, null), 2);
                    try {
                        NotificationManager notificationManager = (NotificationManager) mayaForegroundService2.getSystemService("notification");
                        notificationManager.createNotificationChannel(new NotificationChannel("maya_research", AbstractC8765wc3.h(mayaForegroundService2, R.string.system_channel_research, new Object[0]), 3));
                        PendingIntent activity = PendingIntent.getActivity(mayaForegroundService2, 7, new Intent(mayaForegroundService2, (Class<?>) MainActivity.class), 67108864);
                        C0892Io1 c0892Io1 = new C0892Io1(mayaForegroundService2, "maya_research");
                        c0892Io1.B.icon = android.R.drawable.ic_menu_search;
                        c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService2, R.string.system_research_done, new Object[0]));
                        c0892Io1.f = C0892Io1.c(AbstractC5868ln2.p0(80, str));
                        C0684Go1 c0684Go1 = new C0684Go1();
                        c0684Go1.P = C0892Io1.c(str);
                        c0892Io1.e(c0684Go1);
                        c0892Io1.g = activity;
                        c0892Io1.d(16, true);
                        AbstractC3672db3.e(mayaForegroundService2, c0892Io1, "maya_research");
                        notificationManager.notify(9, c0892Io1.b());
                    } catch (Exception e2) {
                        File file2 = AbstractC3806e6.a;
                        PU1.f("RESEARCH notify failed: ", e2.getMessage());
                    }
                }
                String strI4 = MayaForegroundService.I2("serviceResearchReport", new C5911ly1("outcome", zBooleanValue ? "poori ho gayi" : "nahi ho paayi"), new C5911ly1("topic", str), new C5911ly1("gist", MayaForegroundService.o2(str2)), new C5911ly1("lang", mayaForegroundService2.Q3()));
                if (strI4 != null) {
                    mayaForegroundService2.U1(strI4);
                }
                AbstractC5030if3.f(mayaForegroundService2.O, null, 0, new C6213n51((C3004b6) MayaForegroundService.T6.getValue(), null), 3);
                break;
            case 2:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                String str3 = (String) obj2;
                C4801ho1 c4801ho1 = (C4801ho1) obj3;
                GD0 gd1 = MayaForegroundService.T5;
                MayaForegroundService mayaForegroundService3 = this.Q;
                mayaForegroundService3.getClass();
                boolean z = !AbstractC8011tn2.o(C8770wd3.f0);
                C3639dU c3639dU = mayaForegroundService3.O;
                if (z) {
                    AbstractC5030if3.f(c3639dU, AbstractC5651l00.b, 0, new C7820t51(null, mayaForegroundService3, str3), 2);
                    try {
                        NotificationManager notificationManager2 = (NotificationManager) mayaForegroundService3.getSystemService("notification");
                        notificationManager2.createNotificationChannel(new NotificationChannel("maya_video_script", AbstractC8765wc3.h(mayaForegroundService3, R.string.system_channel_scripts, new Object[0]), 3));
                        PendingIntent activity2 = PendingIntent.getActivity(mayaForegroundService3, 12, new Intent(mayaForegroundService3, (Class<?>) MainActivity.class), 67108864);
                        String strH = (c4801ho1 == null || !c4801ho1.a) ? AbstractC8765wc3.h(mayaForegroundService3, R.string.system_script_not_saved, str3) : AbstractC8765wc3.h(mayaForegroundService3, R.string.system_script_saved, str3, c4801ho1.b);
                        C0892Io1 c0892Io2 = new C0892Io1(mayaForegroundService3, "maya_video_script");
                        c0892Io2.B.icon = android.R.drawable.ic_menu_edit;
                        c0892Io2.e = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService3, R.string.system_script_ready, new Object[0]));
                        c0892Io2.f = C0892Io1.c(AbstractC5868ln2.p0(80, strH));
                        C0684Go1 c0684Go2 = new C0684Go1();
                        c0684Go2.P = C0892Io1.c(strH);
                        c0892Io2.e(c0684Go2);
                        c0892Io2.g = activity2;
                        c0892Io2.d(16, true);
                        AbstractC3672db3.e(mayaForegroundService3, c0892Io2, "maya_video_script");
                        notificationManager2.notify(22, c0892Io2.b());
                    } catch (Exception e3) {
                        File file3 = AbstractC3806e6.a;
                        PU1.f("SCRIPT notify failed: ", e3.getMessage());
                    }
                }
                if (!AbstractC8011tn2.o(C8770wd3.f0)) {
                    String strI5 = MayaForegroundService.I2("serviceScriptReady", new C5911ly1("title", str3), new C5911ly1("words", String.valueOf(C8770wd3.H())));
                    if (strI5 == null) {
                        strI5 = "";
                    }
                    if ((c4801ho1 == null || (strI3 = c4801ho1.d) == null) && (strI3 = MayaForegroundService.I2("serviceScriptNotSaved", new C5911ly1[0])) == null) {
                        strI3 = "";
                    }
                    strI2 = strI5.concat(strI3);
                } else {
                    strI2 = MayaForegroundService.I2("serviceScriptFailed", new C5911ly1("title", str3));
                    if (strI2 == null) {
                        strI2 = "";
                    }
                }
                String strI6 = MayaForegroundService.I2(!AbstractC8011tn2.o(C8770wd3.f0) ? zBooleanValue2 ? "serviceScriptTailDone" : "serviceScriptTailNotes" : "serviceScriptTailFailed", new C5911ly1[0]);
                String strI7 = MayaForegroundService.I2("serviceScriptReport", new C5911ly1("head", strI2), new C5911ly1("tail", strI6 != null ? strI6 : ""));
                if (strI7 != null) {
                    mayaForegroundService3.U1(strI7);
                }
                AbstractC5030if3.f(c3639dU, null, 0, new C8088u51((C3004b6) MayaForegroundService.T6.getValue(), null), 3);
                break;
            case 3:
                MayaForegroundService mayaForegroundService4 = this.Q;
                AbstractC5030if3.f(mayaForegroundService4.O, null, 0, new K41(mayaForegroundService4, ((Boolean) obj).booleanValue(), (C3064bK) obj2, (String) obj3, null), 3);
                break;
            default:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                String str4 = (String) obj2;
                String str5 = (String) obj3;
                MayaForegroundService mayaForegroundService5 = this.Q;
                GD0 gd2 = MayaForegroundService.T5;
                mayaForegroundService5.getClass();
                if (zBooleanValue3 && mayaForegroundService5.P1) {
                    try {
                        mayaForegroundService5.m4.getClass();
                        C7057qE0.x(str5, false);
                    } catch (Exception e4) {
                        File file4 = AbstractC3806e6.a;
                        AbstractC3806e6.c("ANALYSIS board render failed: " + e4);
                    }
                }
                if (zBooleanValue3) {
                    obj4 = "nahi ho paayi";
                    AbstractC5030if3.f(mayaForegroundService5.O, AbstractC5651l00.b, 0, new G41(mayaForegroundService5, str4, str5, null), 2);
                    try {
                        NotificationManager notificationManager3 = (NotificationManager) mayaForegroundService5.getSystemService("notification");
                        notificationManager3.createNotificationChannel(new NotificationChannel("maya_market_analysis", AbstractC8765wc3.h(mayaForegroundService5, R.string.system_channel_analysis, new Object[0]), 3));
                        PendingIntent activity3 = PendingIntent.getActivity(mayaForegroundService5, 11, new Intent(mayaForegroundService5, (Class<?>) MainActivity.class), 67108864);
                        C0892Io1 c0892Io3 = new C0892Io1(mayaForegroundService5, "maya_market_analysis");
                        c0892Io3.B.icon = android.R.drawable.ic_menu_sort_by_size;
                        c0892Io3.e = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService5, R.string.system_analysis_ready, new Object[0]));
                        c0892Io3.f = C0892Io1.c(AbstractC5868ln2.p0(80, str4));
                        C0684Go1 c0684Go3 = new C0684Go1();
                        c0684Go3.P = C0892Io1.c(str4);
                        c0892Io3.e(c0684Go3);
                        c0892Io3.g = activity3;
                        c0892Io3.d(16, true);
                        AbstractC3672db3.e(mayaForegroundService5, c0892Io3, "maya_market_analysis");
                        notificationManager3.notify(11, c0892Io3.b());
                    } catch (Exception e5) {
                        File file5 = AbstractC3806e6.a;
                        PU1.f("ANALYSIS notify failed: ", e5.getMessage());
                    }
                } else {
                    obj4 = "nahi ho paayi";
                }
                String strI8 = MayaForegroundService.I2("serviceMarketReport", new C5911ly1("outcome", zBooleanValue3 ? "poori ho gayi" : obj4), new C5911ly1("title", str4), new C5911ly1("gist", MayaForegroundService.o2(str5)), new C5911ly1("lang", mayaForegroundService5.Q3()));
                if (strI8 != null) {
                    mayaForegroundService5.U1(strI8);
                }
                AbstractC5030if3.f(mayaForegroundService5.O, null, 0, new H41((C3004b6) MayaForegroundService.T6.getValue(), null), 3);
                break;
        }
        return UG2.a;
    }
}
