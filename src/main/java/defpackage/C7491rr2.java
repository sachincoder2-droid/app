package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: rr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7491rr2 implements BZ1 {
    public static final /* synthetic */ int T = 0;
    public final Context O;
    public final JobScheduler P;
    public final C7224qr2 Q;
    public final WorkDatabase R;
    public final QQ S;

    static {
        Ki3.U("SystemJobScheduler");
    }

    public C7491rr2(Context context, WorkDatabase workDatabase, QQ qq) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        C7224qr2 c7224qr2 = new C7224qr2(context, qq.c);
        this.O = context;
        this.P = jobScheduler;
        this.Q = c7224qr2;
        this.R = workDatabase;
        this.S = qq;
    }

    public static void b(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable unused) {
            Ki3 ki3W = Ki3.w();
            String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i));
            ki3W.getClass();
        }
    }

    public static ArrayList d(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable unused) {
            Ki3.w().getClass();
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static C3382cW2 f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C3382cW2(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.BZ1
    public final void a(String str) {
        ArrayList arrayList;
        Context context = this.O;
        JobScheduler jobScheduler = this.P;
        ArrayList<JobInfo> arrayListD = d(context, jobScheduler);
        if (arrayListD == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            for (JobInfo jobInfo : arrayListD) {
                C3382cW2 c3382cW2F = f(jobInfo);
                if (c3382cW2F != null && str.equals(c3382cW2F.a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b(jobScheduler, ((Integer) it.next()).intValue());
        }
        C6956pr2 c6956pr2Q = this.R.q();
        WorkDatabase workDatabase = (WorkDatabase) c6956pr2Q.P;
        workDatabase.b();
        C6688or2 c6688or2 = (C6688or2) c6956pr2Q.S;
        C9323yh0 c9323yh0A = c6688or2.a();
        if (str == null) {
            c9323yh0A.A(1);
        } else {
            c9323yh0A.q(1, str);
        }
        workDatabase.c();
        try {
            c9323yh0A.d();
            workDatabase.p();
        } finally {
            workDatabase.k();
            c6688or2.e(c9323yh0A);
        }
    }

    @Override // defpackage.BZ1
    public final void c(C9006xW2... c9006xW2Arr) {
        int iIntValue;
        QQ qq = this.S;
        WorkDatabase workDatabase = this.R;
        final LW1 lw1 = new LW1(workDatabase, 27);
        for (C9006xW2 c9006xW2 : c9006xW2Arr) {
            workDatabase.c();
            try {
                C9006xW2 c9006xW2O = workDatabase.u().o(c9006xW2.a);
                if (c9006xW2O != null && c9006xW2O.b == 1) {
                    C3382cW2 c3382cW2D = Mg3.d(c9006xW2);
                    C6420nr2 c6420nr2E = workDatabase.q().e(c3382cW2D);
                    if (c6420nr2E != null) {
                        iIntValue = c6420nr2E.c;
                    } else {
                        qq.getClass();
                        final int i = qq.g;
                        iIntValue = ((Number) ((WorkDatabase) lw1.P).o(new Callable() { // from class: fw0
                            public final /* synthetic */ int b = 0;

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                WorkDatabase workDatabase2 = (WorkDatabase) lw1.P;
                                Long l = workDatabase2.m().l("next_job_scheduler_id");
                                int iLongValue = l != null ? (int) l.longValue() : 0;
                                workDatabase2.m().n(new XJ1("next_job_scheduler_id", Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0)));
                                int i2 = this.b;
                                if (i2 > iLongValue || iLongValue > i) {
                                    workDatabase2.m().n(new XJ1("next_job_scheduler_id", Long.valueOf(i2 + 1)));
                                    iLongValue = i2;
                                }
                                return Integer.valueOf(iLongValue);
                            }
                        })).intValue();
                    }
                    if (c6420nr2E == null) {
                        workDatabase.q().g(new C6420nr2(c3382cW2D.a, c3382cW2D.b, iIntValue));
                    }
                    g(c9006xW2, iIntValue);
                    workDatabase.p();
                } else {
                    Ki3.w().getClass();
                    workDatabase.p();
                }
                workDatabase.k();
            } catch (Throwable th) {
                workDatabase.k();
                throw th;
            }
        }
    }

    @Override // defpackage.BZ1
    public final boolean e() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Switch 'out' block B:20:0x0079 for B:16:0x0071 already processed. Defaulting to fallback option. */
    public final void g(C9006xW2 c9006xW2, int i) {
        int i2;
        JobScheduler jobScheduler = this.P;
        C7224qr2 c7224qr2 = this.Q;
        c7224qr2.getClass();
        C5504kS c5504kS = c9006xW2.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", c9006xW2.a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", c9006xW2.t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", c9006xW2.c());
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i, c7224qr2.a).setRequiresCharging(c5504kS.b);
        boolean z = c5504kS.c;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z).setExtras(persistableBundle);
        int i3 = Build.VERSION.SDK_INT;
        int i4 = c5504kS.a;
        if (i3 < 30 || i4 != 6) {
            int iC = AbstractC0094Ax.C(i4);
            if (iC == 0) {
                i2 = 0;
            } else if (iC == 1) {
                i2 = 1;
            } else if (iC != 2) {
                i2 = 3;
                if (iC != 3) {
                    i2 = 4;
                    if (iC != 4) {
                        Ki3 ki3W = Ki3.w();
                        switch (i4) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                ki3W.getClass();
                                i2 = 1;
                                break;
                            default:
                                throw null;
                        }
                    }
                }
            } else {
                i2 = 2;
            }
            extras.setRequiredNetworkType(i2);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!z) {
            extras.setBackoffCriteria(c9006xW2.m, c9006xW2.l == 2 ? 0 : 1);
        }
        long jA = c9006xW2.a();
        c7224qr2.b.getClass();
        long jMax = Math.max(jA - System.currentTimeMillis(), 0L);
        if (i3 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!c9006xW2.q) {
            extras.setImportantWhileForeground(true);
        }
        Set<C5236jS> set = c5504kS.h;
        if (!set.isEmpty()) {
            for (C5236jS c5236jS : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(c5236jS.a, c5236jS.b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(c5504kS.f);
            extras.setTriggerContentMaxDelay(c5504kS.g);
        }
        extras.setPersisted(false);
        int i5 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(c5504kS.d);
        extras.setRequiresStorageNotLow(c5504kS.e);
        byte b = c9006xW2.k > 0;
        byte b2 = jMax > 0;
        if (i5 >= 31 && c9006xW2.q && b == false && b2 == false) {
            extras.setExpedited(true);
        }
        JobInfo jobInfoBuild = extras.build();
        Ki3.w().getClass();
        try {
            if (jobScheduler.schedule(jobInfoBuild) == 0) {
                Ki3.w().getClass();
                if (c9006xW2.q && c9006xW2.r == 1) {
                    c9006xW2.q = false;
                    Ki3.w().getClass();
                    g(c9006xW2, i);
                }
            }
        } catch (IllegalStateException e) {
            ArrayList arrayListD = d(this.O, jobScheduler);
            String str = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(arrayListD != null ? arrayListD.size() : 0), Integer.valueOf(this.R.u().k().size()), Integer.valueOf(this.S.i));
            Ki3.w().getClass();
            throw new IllegalStateException(str, e);
        } catch (Throwable unused) {
            Ki3 ki3W2 = Ki3.w();
            c9006xW2.toString();
            ki3W2.getClass();
        }
    }
}
