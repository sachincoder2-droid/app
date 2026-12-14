package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.service.notification.NotificationListenerService;
import com.getmaya.android.automation.MayaNotificationListener;

/* JADX INFO: renamed from: tB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7849tB1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ C8322uy1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7849tB1(Context context, C8322uy1 c8322uy1, int i) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = c8322uy1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
                Context context = this.Q;
                ComponentName componentName = new ComponentName(context.getApplicationContext(), (Class<?>) MayaNotificationListener.class);
                try {
                    PackageManager packageManager = context.getPackageManager();
                    packageManager.setComponentEnabledSetting(componentName, 2, 1);
                    packageManager.setComponentEnabledSetting(componentName, 1, 1);
                    break;
                } catch (Throwable unused) {
                }
                try {
                    NotificationListenerService.requestRebind(componentName);
                    break;
                } catch (Throwable unused2) {
                }
                C8322uy1 c8322uy1 = this.R;
                Za3.f(c8322uy1.h() + 1, c8322uy1);
                break;
            case 1:
                C3775e c3775e = C3775e.a;
                C3775e.j(this.Q);
                C8322uy1 c8322uy2 = this.R;
                Za3.f(c8322uy2.h() + 1, c8322uy2);
                break;
            default:
                C1281Mi.a.a(this.Q, "permissions");
                C8322uy1 c8322uy3 = this.R;
                Za3.f(c8322uy3.h() + 1, c8322uy3);
                break;
        }
        return UG2.a;
    }
}
