package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: renamed from: gf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4495gf3 {
    public static final long a(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static String b(int i, String str) {
        Object nu1;
        String str2;
        String strG;
        try {
            nu1 = AbstractC4227ff3.b(new JSONObject(str));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str3 = (String) nu1;
        String strConcat = str3 != null ? " — ".concat(AbstractC5868ln2.p0(140, str3)) : null;
        if (strConcat == null) {
            strConcat = "";
        }
        if (i != 401 && i != 403) {
            if (i == 404) {
                strG = "HTTP 404 (model ya endpoint nahi mila)";
            } else if (i == 429) {
                strG = "HTTP 429 (rate limit)";
            } else if (500 > i || i >= 600) {
                strG = AbstractC6494o8.j("HTTP ", i);
            } else {
                str2 = " (server side)";
            }
            return AbstractC3708dj.j(strG, strConcat);
        }
        str2 = " (key ya access ka masla)";
        strG = AbstractC1329Mu.g("HTTP ", i, str2);
        return AbstractC3708dj.j(strG, strConcat);
    }

    public static void c(Context context) {
        boolean z;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (AbstractC4763hf3.c(context).getBoolean("proxy_notification_initialized", false)) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            PackageManager packageManager = applicationContext.getPackageManager();
            z = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_notification_delegation_enabled")) ? true : applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (Build.VERSION.SDK_INT >= 29) {
            new RunnableC8425vL1(context, z, new C2272Vv2()).run();
        } else {
            W83.k(null);
        }
    }
}
