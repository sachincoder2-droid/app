package defpackage;

import android.app.NotificationManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class BF0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BF0(int i, Context context, String str) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = str;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        String str = this.R;
        Context context = this.Q;
        switch (this.P) {
            case 0:
                C3639dU c3639dU = AbstractC1698Qi0.a;
                AbstractC1698Qi0.b(context, "KEYGUIDE link from=" + str);
                AbstractC3702dh3.b(context, "https://aistudio.google.com/apikey");
                break;
            case 1:
                try {
                    Object systemService = context.getSystemService("notification");
                    NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                    if (notificationManager != null) {
                        notificationManager.cancel((str.hashCode() & 1048575) + 61100000);
                    }
                    break;
                } catch (Throwable unused) {
                }
                C5730lH1 c5730lH1K = C5730lH1.Y.k(context);
                GF1 gf1 = new GF1(null, str);
                C2544Yl2 c2544Yl2 = c5730lH1K.W;
                c2544Yl2.getClass();
                c2544Yl2.j(null, gf1);
                AbstractC5030if3.f(c5730lH1K.w, null, 0, new YF1(c5730lH1K, str, null), 3);
                break;
            case 2:
                GD0 gd0 = MayaForegroundService.T5;
                GD0.E(context, NK.h(new StringBuilder(), str, " ka analysis karo"));
                break;
            case 3:
                GD0 gd1 = MayaForegroundService.T5;
                GD0.E(context, NK.h(new StringBuilder(), str, " pe ek Instagram post likho"));
                break;
            case 4:
                GD0 gd2 = MayaForegroundService.T5;
                GD0.E(context, NK.h(new StringBuilder(), str, " pe tees second ki reel script banao"));
                break;
            case 5:
                GD0 gd3 = MayaForegroundService.T5;
                GD0.E(context, NK.h(new StringBuilder(), str, " pe ek carousel banao"));
                break;
            case 6:
                GD0 gd4 = MayaForegroundService.T5;
                GD0.E(context, str.length() == 0 ? "mere business ke liye marketing plan banao" : str.concat(" ke liye marketing plan banao"));
                break;
            case 7:
                Map map = AbstractC5257jX0.a;
                try {
                    ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Maya content", str));
                    break;
                } catch (Throwable unused2) {
                }
                Toast.makeText(context, AbstractC8765wc3.h(context, R.string.toolsui_mkt_copied, new Object[0]), 0).show();
                break;
            default:
                Map map2 = AbstractC5257jX0.a;
                try {
                    context.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", str), AbstractC8765wc3.h(context, R.string.toolsui_common_share, new Object[0])).addFlags(268435456));
                } catch (Throwable unused3) {
                }
                break;
        }
        return ug2;
    }
}
