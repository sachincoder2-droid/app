package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ra3 {
    public static volatile InterfaceC0139Bi0 a;

    public static final long a(GA2 ga2, int i, boolean z, boolean z2) {
        int iF = ga2.f(i);
        C7994tj1 c7994tj1 = ga2.b;
        if (iF >= c7994tj1.f) {
            return 9205357640488583168L;
        }
        boolean z3 = ga2.a(((!z || z2) && (z || !z2)) ? Math.max(i + (-1), 0) : i) == ga2.j(i);
        c7994tj1.k(i);
        int length = ((C0950Jd) c7994tj1.a.b).O.length();
        ArrayList arrayList = c7994tj1.h;
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(i == length ? AbstractC6820pM.f(arrayList) : AbstractC5416k63.a(arrayList, i));
        C0942Jb c0942Jb = c6447ny1.a;
        int iB = c6447ny1.b(i);
        EA2 ea2 = c0942Jb.d;
        float fH = z3 ? ea2.h(iB, false) : ea2.i(iB, false);
        long j = ga2.c;
        return R73.a(AbstractC9316yf3.h(fH, 0.0f, (int) (j >> 32)), AbstractC9316yf3.h(c7994tj1.b(iF), 0.0f, (int) (j & 4294967295L)));
    }

    public static Intent b(Context context, Uri uri) {
        Object nu1;
        Object next;
        Intent intentAddFlags = new Intent("android.intent.action.VIEW").setDataAndType(uri, "application/vnd.android.package-archive").addFlags(1);
        try {
            PackageManager packageManager = context.getPackageManager();
            List<ResolveInfo> listQueryIntentActivities = Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intentAddFlags, PackageManager.ResolveInfoFlags.of(1048576L)) : packageManager.queryIntentActivities(intentAddFlags, 1048576);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
                String str = activityInfo != null ? activityInfo.packageName : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            List listC = AbstractC6552oM.C(arrayList);
            Iterator it2 = listC.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!AbstractC5868ln2.x((String) next, "packageinstaller", false));
            nu1 = (String) next;
            if (nu1 == null) {
                nu1 = (String) AbstractC6552oM.i0(listC);
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        String str2 = (String) (nu1 instanceof NU1 ? null : nu1);
        if (str2 != null) {
            intentAddFlags.setPackage(str2);
        }
        return intentAddFlags;
    }

    public static boolean c(Context context, Uri uri, Context context2) {
        Object nu1;
        Intent intentB = b(context, uri);
        if (context2 == null) {
            intentB.addFlags(268435456);
        } else {
            context = context2;
        }
        try {
            context.startActivity(intentB);
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return !(nu1 instanceof NU1);
    }

    public static void d(Context context, String str, String str2, String str3, String str4) {
        Object nu1;
        Object nu2;
        try {
            InterfaceC0139Bi0 interfaceC0139Bi0 = a;
            nu1 = Boolean.valueOf(interfaceC0139Bi0 != null && ((Boolean) interfaceC0139Bi0.k(str)).booleanValue());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("PCWORK tell " + str4 + " spoken=" + zBooleanValue);
        if (zBooleanValue) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("pc_work", AbstractC8765wc3.h(applicationContext, R.string.system_pcwork_channel, new Object[0]), 3));
            int iHashCode = (str4.hashCode() & 32767) + 1346568192;
            PendingIntent activity = PendingIntent.getActivity(applicationContext, iHashCode, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("open_route", "pc_hub").addFlags(335544320), 201326592);
            C0892Io1 c0892Io1 = new C0892Io1(applicationContext, "pc_work");
            c0892Io1.B.icon = R.drawable.ic_stat_maya;
            c0892Io1.e = C0892Io1.c(str2);
            c0892Io1.f = C0892Io1.c(str3);
            C0684Go1 c0684Go1 = new C0684Go1();
            c0684Go1.P = C0892Io1.c(str3);
            c0892Io1.e(c0684Go1);
            c0892Io1.d(8, true);
            c0892Io1.d(16, true);
            c0892Io1.g = activity;
            AbstractC3672db3.e(applicationContext, c0892Io1, "pc_work");
            notificationManager.notify(iHashCode, c0892Io1.b());
            nu2 = UG2.a;
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Throwable thA = OU1.a(nu2);
        if (thA != null) {
            File file2 = AbstractC3806e6.a;
            AbstractC1258Mc0.m("PCWORK notice failed ", thA);
        }
    }
}
