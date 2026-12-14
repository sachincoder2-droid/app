package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.system.ErrnoException;
import android.system.OsConstants;
import com.getmaya.android.social.SocialAlarmReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public abstract class Z03 {
    public static final C2114Ui0 a = new C2114Ui0();
    public static C6986pz0 b;

    public static void a(InterfaceFutureC7364rO0 interfaceFutureC7364rO0, InterfaceC1906Si0 interfaceC1906Si0, Executor executor) {
        interfaceC1906Si0.getClass();
        interfaceFutureC7364rO0.a(new RunnableC2218Vi0(0, interfaceFutureC7364rO0, interfaceC1906Si0), executor);
    }

    public static C4419gO0 b(Collection collection) {
        return new C4419gO0(new ArrayList(collection), true, AbstractC3162bg3.b());
    }

    public static final C6986pz0 c() {
        C6986pz0 c6986pz0 = b;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Description", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1C = AbstractC1329Mu.c(14.59f, 2.59f);
        c0724Gy1C.d(-0.38f, -0.38f, -0.89f, -0.59f, -1.42f, -0.59f);
        c0724Gy1C.g(6.0f, 2.0f);
        c0724Gy1C.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c0724Gy1C.m(16.0f);
        c0724Gy1C.d(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
        c0724Gy1C.g(18.0f, 22.0f);
        c0724Gy1C.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c0724Gy1C.g(20.0f, 8.83f);
        c0724Gy1C.d(0.0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f);
        c0724Gy1C.h(-4.82f, -4.83f);
        c0724Gy1C.b();
        c0724Gy1C.i(15.0f, 18.0f);
        c0724Gy1C.g(9.0f, 18.0f);
        c0724Gy1C.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        c0724Gy1C.k(0.45f, -1.0f, 1.0f, -1.0f);
        c0724Gy1C.f(6.0f);
        c0724Gy1C.d(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        c0724Gy1C.k(-0.45f, 1.0f, -1.0f, 1.0f);
        AbstractC7896tN0.k(c0724Gy1C, 15.0f, 14.0f, 9.0f, 14.0f);
        c0724Gy1C.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        c0724Gy1C.k(0.45f, -1.0f, 1.0f, -1.0f);
        c0724Gy1C.f(6.0f);
        c0724Gy1C.d(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        c0724Gy1C.k(-0.45f, 1.0f, -1.0f, 1.0f);
        AbstractC7896tN0.k(c0724Gy1C, 13.0f, 8.0f, 13.0f, 3.5f);
        c0724Gy1C.g(18.5f, 9.0f);
        c0724Gy1C.g(14.0f, 9.0f);
        c0724Gy1C.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        c0724Gy1C.b();
        C6450nz0.a(c6450nz0, c0724Gy1C.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        b = c6986pz0B;
        return c6986pz0B;
    }

    public static Object d(Future future) {
        Re3.f("Future was expected to be done, " + future, future.isDone());
        return e(future);
    }

    public static Object e(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static C0831Hz0 f(Object obj) {
        return obj == null ? C0831Hz0.Q : new C0831Hz0(obj, 0);
    }

    public static boolean g(Exception exc) {
        int i = 0;
        for (Throwable cause = exc; cause != null && i < 8; cause = cause.getCause()) {
            if ((cause instanceof ErrnoException) && ((ErrnoException) cause).errno == OsConstants.ENOSPC) {
                return true;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = "";
            }
            if (AbstractC5868ln2.x(message, "ENOSPC", false) || AbstractC5868ln2.x(message, "No space left", true)) {
                return true;
            }
            i++;
        }
        return false;
    }

    public static InterfaceFutureC7364rO0 h(InterfaceFutureC7364rO0 interfaceFutureC7364rO0) {
        interfaceFutureC7364rO0.getClass();
        return interfaceFutureC7364rO0.isDone() ? interfaceFutureC7364rO0 : Kf3.i(new O2(interfaceFutureC7364rO0, 13));
    }

    public static void i(boolean z, InterfaceFutureC7364rO0 interfaceFutureC7364rO0, C3229bx c3229bx, ExecutorC3510d00 executorC3510d00) {
        interfaceFutureC7364rO0.getClass();
        c3229bx.getClass();
        executorC3510d00.getClass();
        a(interfaceFutureC7364rO0, new YJ1(c3229bx), executorC3510d00);
        if (z) {
            c3229bx.a(new RunnableC5804la(interfaceFutureC7364rO0, 5), AbstractC3162bg3.b());
        }
    }

    public static void j(Context context) {
        C2528Yh2 c2528Yh2M = C2528Yh2.b.m(context);
        Object systemService = context.getSystemService("alarm");
        Object next = null;
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager != null) {
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 90101, new Intent(context, (Class<?>) SocialAlarmReceiver.class).setAction("com.getmaya.android.social.DAILY_STORY"), 201326592);
            if (c2528Yh2M.a.getBoolean("daily_on", false)) {
                LQ1 lq1 = C2903ai2.a;
                k(alarmManager, C2903ai2.d(c2528Yh2M.b()), broadcast);
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("SOCIAL daily armed for ".concat(c2528Yh2M.b().a()));
            } else {
                alarmManager.cancel(broadcast);
            }
        }
        Object systemService2 = context.getSystemService("alarm");
        AlarmManager alarmManager2 = systemService2 instanceof AlarmManager ? (AlarmManager) systemService2 : null;
        if (alarmManager2 == null) {
            return;
        }
        Iterator it = c2528Yh2M.c().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long j = ((C2424Xh2) next).b;
                do {
                    Object next2 = it.next();
                    long j2 = ((C2424Xh2) next2).b;
                    if (j > j2) {
                        next = next2;
                        j = j2;
                    }
                } while (it.hasNext());
            }
        }
        C2424Xh2 c2424Xh2 = (C2424Xh2) next;
        if (c2424Xh2 == null) {
            return;
        }
        k(alarmManager2, c2424Xh2.b, PendingIntent.getBroadcast(context, 90102, new Intent(context, (Class<?>) SocialAlarmReceiver.class).setAction("com.getmaya.android.social.QUEUED_POST"), 201326592));
        File file2 = AbstractC3806e6.a;
        AbstractC0094Ax.u("SOCIAL queue armed, ", c2528Yh2M.c().size(), " waiting");
    }

    public static void k(AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
        try {
            if (Build.VERSION.SDK_INT < 31 || alarmManager.canScheduleExactAlarms()) {
                alarmManager.setExactAndAllowWhileIdle(0, j, pendingIntent);
            } else {
                alarmManager.setAndAllowWhileIdle(0, j, pendingIntent);
            }
        } catch (SecurityException e) {
            alarmManager.setAndAllowWhileIdle(0, j, pendingIntent);
            File file = AbstractC3806e6.a;
            PU1.f("SOCIAL exact alarm denied: ", e.getMessage());
        }
    }

    public static C4419gO0 l(List list) {
        return new C4419gO0(new ArrayList(list), false, AbstractC3162bg3.b());
    }

    public static int m(Context context) {
        Object nu1;
        Cursor cursorQuery;
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            return 0;
        }
        ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
        Uri contentUri = MediaStore.Downloads.getContentUri("external_primary");
        String[] strArr = {AbstractC3708dj.j(C0016Ad1.e, "/"), String.valueOf((System.currentTimeMillis() - 3600000) / ((long) 1000)), context.getPackageName()};
        ArrayList arrayList = new ArrayList();
        try {
            if (i >= 30) {
                Bundle bundle = new Bundle();
                bundle.putString("android:query-arg-sql-selection", "relative_path = ? AND is_pending = 1 AND date_added < ? AND owner_package_name = ?");
                bundle.putStringArray("android:query-arg-sql-selection-args", strArr);
                bundle.putInt("android:query-arg-match-pending", 1);
                cursorQuery = contentResolver.query(contentUri, new String[]{"_id"}, bundle, null);
            } else {
                cursorQuery = contentResolver.query(MediaStore.setIncludePending(contentUri), new String[]{"_id"}, "relative_path = ? AND is_pending = 1 AND date_added < ? AND owner_package_name = ?", strArr, null);
            }
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        arrayList.add(Long.valueOf(cursorQuery.getLong(0)));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC8254uh3.a(cursorQuery, th);
                            throw th2;
                        }
                    }
                }
                AbstractC8254uh3.a(cursorQuery, null);
            }
        } catch (Throwable unused) {
        }
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            try {
                nu1 = Integer.valueOf(contentResolver.delete(ContentUris.withAppendedId(contentUri, ((Long) it.next()).longValue()), null, null));
            } catch (Throwable th3) {
                nu1 = new NU1(th3);
            }
            if (nu1 instanceof NU1) {
                nu1 = 0;
            }
            if (((Number) nu1).intValue() > 0) {
                i2++;
            }
        }
        if (!arrayList.isEmpty()) {
            AbstractC9172y73.d("recv pending_swept found=" + arrayList.size() + " deleted=" + i2);
        }
        return i2;
    }

    public static RunnableC6784pD n(InterfaceFutureC7364rO0 interfaceFutureC7364rO0, InterfaceC1905Si interfaceC1905Si, Executor executor) {
        RunnableC6784pD runnableC6784pD = new RunnableC6784pD(interfaceC1905Si, interfaceFutureC7364rO0);
        interfaceFutureC7364rO0.a(runnableC6784pD, executor);
        return runnableC6784pD;
    }
}
