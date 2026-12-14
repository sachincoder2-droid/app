package defpackage;

import android.app.AppOpsManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class LT {
    /* JADX WARN: Code duplicated, block: B:10:0x0037  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    public static Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) {
        int iC;
        if ((i & 4) == 0 || str != null) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i & 1);
        }
        String str2 = context.getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        byte b = -1;
        if (context.checkPermission(str2, iMyPid, iMyUid) != -1) {
            String strD = AbstractC3168bi.d(str2);
            if (strD == null) {
                b = 0;
            } else if (packageName != null) {
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid || !Objects.equals(packageName2, packageName) || Build.VERSION.SDK_INT < 29) {
                    iC = AbstractC3168bi.c((AppOpsManager) AbstractC3168bi.a(context, AppOpsManager.class), strD, packageName);
                } else {
                    AppOpsManager appOpsManagerC = AbstractC3435ci.c(context);
                    iC = AbstractC3435ci.a(appOpsManagerC, strD, Binder.getCallingUid(), packageName);
                    if (iC == 0) {
                        iC = AbstractC3435ci.a(appOpsManagerC, strD, iMyUid, AbstractC3435ci.b(context));
                    }
                }
                if (iC == 0) {
                    b = 0;
                } else {
                    b = -2;
                }
            } else {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                if (packagesForUid != null && packagesForUid.length > 0) {
                    packageName = packagesForUid[0];
                    int iMyUid3 = Process.myUid();
                    String packageName3 = context.getPackageName();
                    iC = iMyUid3 == iMyUid ? AbstractC3168bi.c((AppOpsManager) AbstractC3168bi.a(context, AppOpsManager.class), strD, packageName) : AbstractC3168bi.c((AppOpsManager) AbstractC3168bi.a(context, AppOpsManager.class), strD, packageName);
                    if (iC == 0) {
                        b = 0;
                    } else {
                        b = -2;
                    }
                }
            }
        }
        if (b == 0) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str2, handler);
        }
        throw new RuntimeException(AbstractC6079mb1.e("Permission ", str2, " is required by your application to receive broadcasts, please add it to your manifest"));
    }

    public static ComponentName b(Context context, Intent intent) {
        return context.startForegroundService(intent);
    }
}
