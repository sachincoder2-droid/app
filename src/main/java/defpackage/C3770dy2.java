package defpackage;

import android.app.DownloadManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.io.File;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: dy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3770dy2 {
    public static final C3770dy2 a = new C3770dy2();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final C2544Yl2 c;
    public static final C2544Yl2 d;
    public static volatile C2020Tk2 e;
    public static volatile boolean f;
    public static volatile C5911ly1 g;
    public static volatile int h;
    public static final C3208br2 i;

    static {
        C2544Yl2 c2544Yl2A = U63.a(C1864Rx2.b);
        c = c2544Yl2A;
        d = c2544Yl2A;
        i = new C3208br2(C8823wp2.U);
    }

    public static void a(Context context) {
        Context applicationContext = context.getApplicationContext();
        long jI = i(applicationContext);
        if (jI > 0) {
            try {
                ((DownloadManager) applicationContext.getSystemService("download")).remove(jI);
            } catch (Throwable unused) {
            }
        }
        b(applicationContext);
        C2020Tk2 c2020Tk2 = e;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        C2544Yl2 c2544Yl2 = c;
        C1760Qx2 c1760Qx2 = new C1760Qx2(7);
        c2544Yl2.getClass();
        c2544Yl2.j(null, c1760Qx2);
        AbstractC3806e6.c("TERMUX get cancelled");
    }

    public static void b(Context context) {
        try {
            context.getSharedPreferences("maya_termux_get", 0).edit().remove("download_id").apply();
        } catch (Throwable unused) {
        }
    }

    public static void e(Context context, Context context2) {
        String str;
        Context applicationContext = context.getApplicationContext();
        C2544Yl2 c2544Yl2 = c;
        AbstractC2176Ux2 abstractC2176Ux2 = (AbstractC2176Ux2) c2544Yl2.getValue();
        if (abstractC2176Ux2 instanceof C2072Tx2) {
            str = ((C2072Tx2) abstractC2176Ux2).a;
        } else if (!(abstractC2176Ux2 instanceof C1968Sx2)) {
            return;
        } else {
            str = ((C1968Sx2) abstractC2176Ux2).a;
        }
        boolean zC = Ra3.c(applicationContext, Uri.parse(str), context2);
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("TERMUX get installer opened=" + zC + " from=" + (context2 != null ? "activity" : "app"));
        Object c1968Sx2 = zC ? new C1968Sx2(str) : new C1760Qx2(6);
        c2544Yl2.getClass();
        c2544Yl2.j(null, c1968Sx2);
    }

    public static void f(Context context) {
        C7324rE0 c7324rE0 = MainActivity.n0;
        if (MainActivity.o0) {
            AbstractC5030if3.f(b, AbstractC8996xU0.a, 0, new C2696Zx2(context, null), 2);
            return;
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        try {
            NotificationChannel notificationChannel = new NotificationChannel("maya_terminal_get", AbstractC8765wc3.h(context, R.string.toolsui_term_channel, new Object[0]), 3);
            notificationChannel.setSound(null, null);
            notificationManager.createNotificationChannel(notificationChannel);
        } catch (Throwable unused) {
        }
        PendingIntent activity = PendingIntent.getActivity(context, 63, new Intent(context, (Class<?>) MainActivity.class).putExtra("open_route", "terminal").addFlags(335544320), 201326592);
        C0892Io1 c0892Io1 = new C0892Io1(context, "maya_terminal_get");
        c0892Io1.B.icon = R.drawable.ic_stat_maya;
        c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(context, R.string.toolsui_term_get_install, new Object[0]));
        c0892Io1.f = C0892Io1.c(AbstractC8765wc3.h(context, R.string.toolsui_term_get_ready, new Object[0]));
        c0892Io1.d(16, true);
        c0892Io1.g = activity;
        AbstractC3672db3.e(context, c0892Io1, "maya_terminal_get");
        try {
            notificationManager.notify(7362, c0892Io1.b());
        } catch (Throwable unused2) {
        }
    }

    public static AbstractC2176Ux2 h(long j, Context context) {
        Object nu1;
        Object nu2;
        String str;
        try {
            nu1 = ((DownloadManager) context.getSystemService("download")).query(new DownloadManager.Query().setFilterById(j));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        Cursor cursor = (Cursor) nu1;
        if (cursor == null) {
            return new C1760Qx2(5);
        }
        try {
            if (!cursor.moveToFirst()) {
                AbstractC2176Ux2 abstractC2176Ux2C = AbstractC2280Vx2.c(null, 0, 0L, 0L, null);
                AbstractC8254uh3.a(cursor, null);
                return abstractC2176Ux2C;
            }
            int i2 = cursor.getInt(cursor.getColumnIndexOrThrow("status"));
            int i3 = cursor.getInt(cursor.getColumnIndexOrThrow("reason"));
            long j2 = cursor.getLong(cursor.getColumnIndexOrThrow("bytes_so_far"));
            long j3 = cursor.getLong(cursor.getColumnIndexOrThrow("total_size"));
            h = i3;
            if (i2 == 8) {
                try {
                    Uri uriForDownloadedFile = ((DownloadManager) context.getSystemService("download")).getUriForDownloadedFile(j);
                    nu2 = uriForDownloadedFile != null ? uriForDownloadedFile.toString() : null;
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                if (nu2 instanceof NU1) {
                    nu2 = null;
                }
                str = (String) nu2;
            } else {
                str = null;
            }
            Set set = AbstractC2280Vx2.a;
            AbstractC2176Ux2 abstractC2176Ux2C2 = AbstractC2280Vx2.c(Integer.valueOf(i2), i3, j2, j3, str);
            AbstractC8254uh3.a(cursor, null);
            return abstractC2176Ux2C2;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC8254uh3.a(cursor, th3);
                throw th4;
            }
        }
    }

    public static long i(Context context) {
        Object nu1;
        try {
            nu1 = Long.valueOf(context.getSharedPreferences("maya_termux_get", 0).getLong("download_id", -1L));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = -1L;
        }
        return ((Number) nu1).longValue();
    }

    public static void j(Context context, Context context2) {
        Context applicationContext = context.getApplicationContext();
        C2544Yl2 c2544Yl2 = c;
        AbstractC2176Ux2 abstractC2176Ux2 = (AbstractC2176Ux2) c2544Yl2.getValue();
        C1864Rx2 c1864Rx2 = C1864Rx2.a;
        if (AbstractC2894ag3.b(abstractC2176Ux2, c1864Rx2) || (abstractC2176Ux2 instanceof C1656Px2)) {
            return;
        }
        if (AbstractC2894ag3.b(abstractC2176Ux2, C1864Rx2.b) || (abstractC2176Ux2 instanceof C1760Qx2) || AbstractC2894ag3.b(abstractC2176Ux2, C1864Rx2.c)) {
            c2544Yl2.getClass();
            c2544Yl2.j(null, c1864Rx2);
        }
        AbstractC5030if3.f(b, null, 0, new C3235by2(applicationContext, context2, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Context context, InterfaceC4174fU interfaceC4174fU) {
        C2384Wx2 c2384Wx2;
        Context applicationContext;
        C3770dy2 c3770dy2;
        if (interfaceC4174fU instanceof C2384Wx2) {
            c2384Wx2 = (C2384Wx2) interfaceC4174fU;
            int i2 = c2384Wx2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2384Wx2.V = i2 - Integer.MIN_VALUE;
            } else {
                c2384Wx2 = new C2384Wx2(this, interfaceC4174fU);
            }
        } else {
            c2384Wx2 = new C2384Wx2(this, interfaceC4174fU);
        }
        Object objH = c2384Wx2.T;
        XU xu = XU.O;
        int i3 = c2384Wx2.V;
        if (i3 == 0) {
            Gg3.i(objH);
            applicationContext = context.getApplicationContext();
            g(applicationContext);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C2488Xx2 c2488Xx2 = new C2488Xx2(applicationContext, null);
            c2384Wx2.R = this;
            c2384Wx2.S = applicationContext;
            c2384Wx2.V = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c2488Xx2, c2384Wx2);
            if (objH == xu) {
                return xu;
            }
            c3770dy2 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            applicationContext = c2384Wx2.S;
            c3770dy2 = c2384Wx2.R;
            Gg3.i(objH);
        }
        boolean zBooleanValue = ((Boolean) objH).booleanValue();
        C2544Yl2 c2544Yl2 = c;
        if (zBooleanValue) {
            Object value = c2544Yl2.getValue();
            C1864Rx2 c1864Rx2 = C1864Rx2.c;
            if (!AbstractC2894ag3.b(value, c1864Rx2) && !AbstractC2894ag3.b(c2544Yl2.getValue(), C1864Rx2.b)) {
                AbstractC3806e6.c("TERMUX get installed (seen by the package manager)");
            }
            c2544Yl2.getClass();
            c2544Yl2.j(null, c1864Rx2);
            c3770dy2.getClass();
            b(applicationContext);
        }
        return c2544Yl2.getValue();
    }

    public final void d(Context context, C1448Nx2 c1448Nx2, C5911ly1 c5911ly1) {
        Object nu1;
        try {
            DownloadManager.Request notificationVisibility = new DownloadManager.Request(Uri.parse((String) c5911ly1.P)).setTitle("Termux.apk").setMimeType("application/vnd.android.package-archive").setNotificationVisibility(1);
            if (c5911ly1.O == EnumC1552Ox2.O) {
                notificationVisibility.addRequestHeader("Accept", "application/octet-stream");
            }
            if (Build.VERSION.SDK_INT >= 29) {
                notificationVisibility.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "Termux.apk");
            } else {
                notificationVisibility.setDestinationInExternalFilesDir(context, Environment.DIRECTORY_DOWNLOADS, "Termux.apk");
            }
            nu1 = Long.valueOf(((DownloadManager) context.getSystemService("download")).enqueue(notificationVisibility));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Long l = (Long) (nu1 instanceof NU1 ? null : nu1);
        if (l == null || l.longValue() <= 0) {
            File file = AbstractC3806e6.a;
            Throwable thA = OU1.a(nu1);
            PU1.f("TERMUX get enqueue failed: ", thA != null ? thA.getClass().getSimpleName() : null);
            g = null;
            C2544Yl2 c2544Yl2 = c;
            C1760Qx2 c1760Qx2 = new C1760Qx2(5);
            c2544Yl2.getClass();
            c2544Yl2.j(null, c1760Qx2);
            return;
        }
        try {
            context.getSharedPreferences("maya_termux_get", 0).edit().putLong("download_id", l.longValue()).apply();
        } catch (Throwable unused) {
        }
        g = new C5911ly1(c1448Nx2, c5911ly1.O);
        File file2 = AbstractC3806e6.a;
        AbstractC3806e6.c("TERMUX get download started size=" + c1448Nx2.b + " route=" + ((EnumC1552Ox2) c5911ly1.O).name().toLowerCase(Locale.ROOT));
        C2544Yl2 c2544Yl3 = c;
        C1656Px2 c1656Px2 = new C1656Px2(0L, c1448Nx2.b);
        c2544Yl3.getClass();
        c2544Yl3.j(null, c1656Px2);
        k(l.longValue(), context);
    }

    public final synchronized void g(Context context) {
        try {
            if (f) {
                return;
            }
            f = true;
            long jI = i(context);
            if (jI <= 0) {
                return;
            }
            AbstractC2176Ux2 abstractC2176Ux2H = h(jI, context);
            if (abstractC2176Ux2H instanceof C1656Px2) {
                C2544Yl2 c2544Yl2 = c;
                c2544Yl2.getClass();
                c2544Yl2.j(null, abstractC2176Ux2H);
                k(jI, context);
            } else if (abstractC2176Ux2H instanceof C2072Tx2) {
                C2544Yl2 c2544Yl3 = c;
                c2544Yl3.getClass();
                c2544Yl3.j(null, abstractC2176Ux2H);
            } else {
                b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void k(long j, Context context) {
        C2020Tk2 c2020Tk2 = e;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        e = AbstractC5030if3.f(b, null, 0, new C3503cy2(context, j, null), 3);
    }
}
