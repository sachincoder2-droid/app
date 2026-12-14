package defpackage;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Xg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2418Xg0 implements Runnable {
    public static final long S;
    public final Context O;
    public final C5791lW2 P;
    public final C2659Zo1 Q;
    public int R = 0;

    static {
        Ki3.U("ForceStopRunnable");
        S = TimeUnit.DAYS.toMillis(3650L);
    }

    public RunnableC2418Xg0(Context context, C5791lW2 c5791lW2) {
        this.O = context.getApplicationContext();
        this.P = c5791lW2;
        this.Q = c5791lW2.n;
    }

    public static void b(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i);
        long jCurrentTimeMillis = System.currentTimeMillis() + S;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0208  */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    public final void a() {
        boolean z;
        C2659Zo1 c2659Zo1 = this.Q;
        C5791lW2 c5791lW2 = this.P;
        WorkDatabase workDatabase = c5791lW2.j;
        int i = C7491rr2.T;
        Context context = this.O;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        ArrayList<JobInfo> arrayListD = C7491rr2.d(context, jobScheduler);
        C6956pr2 c6956pr2Q = workDatabase.q();
        c6956pr2Q.getClass();
        DW1 dw1G = DW1.g(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        WorkDatabase workDatabase2 = (WorkDatabase) c6956pr2Q.P;
        workDatabase2.b();
        Cursor cursorN = workDatabase2.n(dw1G, null);
        try {
            ArrayList arrayList = new ArrayList(cursorN.getCount());
            while (cursorN.moveToNext()) {
                arrayList.add(cursorN.isNull(0) ? null : cursorN.getString(0));
            }
            cursorN.close();
            dw1G.m();
            HashSet hashSet = new HashSet(arrayListD != null ? arrayListD.size() : 0);
            if (arrayListD != null && !arrayListD.isEmpty()) {
                for (JobInfo jobInfo : arrayListD) {
                    C3382cW2 c3382cW2F = C7491rr2.f(jobInfo);
                    if (c3382cW2F != null) {
                        hashSet.add(c3382cW2F.a);
                    } else {
                        C7491rr2.b(jobScheduler, jobInfo.getId());
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!hashSet.contains((String) it.next())) {
                        Ki3.w().getClass();
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (z) {
                workDatabase.c();
                try {
                    C9274yW2 c9274yW2U = workDatabase.u();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        c9274yW2U.q(-1L, (String) it2.next());
                    }
                    workDatabase.p();
                    workDatabase.k();
                } catch (Throwable th) {
                    workDatabase.k();
                    throw th;
                }
            }
            WorkDatabase workDatabase3 = c5791lW2.j;
            C9274yW2 c9274yW2U2 = workDatabase3.u();
            C7398rW2 c7398rW2T = workDatabase3.t();
            workDatabase3.c();
            try {
                ArrayList arrayListJ = c9274yW2U2.j();
                boolean z2 = !arrayListJ.isEmpty();
                if (z2) {
                    Iterator it3 = arrayListJ.iterator();
                    while (it3.hasNext()) {
                        String str = ((C9006xW2) it3.next()).a;
                        c9274yW2U2.y(1, str);
                        c9274yW2U2.z(-512, str);
                        c9274yW2U2.q(-1L, str);
                    }
                }
                WorkDatabase workDatabase4 = (WorkDatabase) c7398rW2T.P;
                workDatabase4.b();
                C6688or2 c6688or2 = (C6688or2) c7398rW2T.R;
                C9323yh0 c9323yh0A = c6688or2.a();
                workDatabase4.c();
                try {
                    c9323yh0A.d();
                    workDatabase4.p();
                    workDatabase4.k();
                    c6688or2.e(c9323yh0A);
                    workDatabase3.p();
                    workDatabase3.k();
                    boolean z3 = z2 || z;
                    Long l = ((WorkDatabase) c5791lW2.n.P).m().l("reschedule_needed");
                    if (l != null && l.longValue() == 1) {
                        Ki3.w().getClass();
                        c5791lW2.p();
                        C2659Zo1 c2659Zo2 = c5791lW2.n;
                        c2659Zo2.getClass();
                        ((WorkDatabase) c2659Zo2.P).m().n(new XJ1("reschedule_needed", 0L));
                        return;
                    }
                    try {
                        int i2 = Build.VERSION.SDK_INT;
                        int i3 = i2 >= 31 ? 570425344 : 536870912;
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i3);
                        if (i2 < 30) {
                            if (broadcast == null) {
                                b(context);
                                Ki3.w().getClass();
                                c5791lW2.p();
                                c5791lW2.i.c.getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                c2659Zo1.getClass();
                                ((WorkDatabase) c2659Zo1.P).m().n(new XJ1("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis)));
                                return;
                            }
                            if (z3) {
                                Ki3.w().getClass();
                                FZ1.b(c5791lW2.i, c5791lW2.j, c5791lW2.l);
                            }
                        }
                        if (broadcast != null) {
                            broadcast.cancel();
                        }
                        List historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                        if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                            Long l2 = ((WorkDatabase) c2659Zo1.P).m().l("last_force_stop_ms");
                            long jLongValue = l2 != null ? l2.longValue() : 0L;
                            for (int i4 = 0; i4 < historicalProcessExitReasons.size(); i4++) {
                                ApplicationExitInfo applicationExitInfoD = AbstractC4311g.d(historicalProcessExitReasons.get(i4));
                                if (applicationExitInfoD.getReason() == 10 && applicationExitInfoD.getTimestamp() >= jLongValue) {
                                    Ki3.w().getClass();
                                    c5791lW2.p();
                                    c5791lW2.i.c.getClass();
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    c2659Zo1.getClass();
                                    ((WorkDatabase) c2659Zo1.P).m().n(new XJ1("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis2)));
                                    return;
                                }
                            }
                        }
                        if (z3) {
                            Ki3.w().getClass();
                            FZ1.b(c5791lW2.i, c5791lW2.j, c5791lW2.l);
                        }
                    } catch (IllegalArgumentException | SecurityException unused) {
                        Ki3.w().getClass();
                    }
                } catch (Throwable th2) {
                    workDatabase4.k();
                    c6688or2.e(c9323yh0A);
                    throw th2;
                }
            } catch (Throwable th3) {
                workDatabase3.k();
                throw th3;
            }
        } catch (Throwable th4) {
            cursorN.close();
            dw1G.m();
            throw th4;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zA;
        C5791lW2 c5791lW2 = this.P;
        try {
            c5791lW2.i.getClass();
            boolean zIsEmpty = TextUtils.isEmpty(null);
            Context context = this.O;
            if (zIsEmpty) {
                Ki3.w().getClass();
                zA = true;
            } else {
                zA = AbstractC7621sL1.a(context);
                Ki3.w().getClass();
            }
            if (!zA) {
                c5791lW2.o();
                return;
            }
            while (true) {
                try {
                    Kg3.c(context);
                    Ki3.w().getClass();
                    try {
                        a();
                        c5791lW2.o();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e) {
                        int i = this.R + 1;
                        this.R = i;
                        if (i >= 3) {
                            String str = WI2.a(context) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            Ki3.w().getClass();
                            IllegalStateException illegalStateException = new IllegalStateException(str, e);
                            c5791lW2.i.getClass();
                            throw illegalStateException;
                        }
                        Ki3.w().getClass();
                        try {
                            Thread.sleep(((long) this.R) * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e2) {
                    Ki3.w().getClass();
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e2);
                    c5791lW2.i.getClass();
                    throw illegalStateException2;
                }
            }
        } catch (Throwable th) {
            c5791lW2.o();
            throw th;
        }
    }
}
