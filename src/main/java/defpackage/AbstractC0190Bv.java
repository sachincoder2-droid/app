package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

/* JADX INFO: renamed from: Bv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0190Bv {
    public static volatile InterfaceC0035Ai0 a = C2921an.Z;

    public static boolean a(Context context) {
        Object nu1;
        if (Build.VERSION.SDK_INT < 34) {
            return true;
        }
        try {
            nu1 = Boolean.valueOf(((NotificationManager) context.getSystemService("notification")).canUseFullScreenIntent());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }
}
