package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import defpackage.AW2;
import defpackage.AbstractC7759sr2;
import defpackage.AbstractC8027tr2;
import defpackage.AbstractC8295ur2;
import defpackage.C1504Ol2;
import defpackage.C3382cW2;
import defpackage.C5791lW2;
import defpackage.C8693wL1;
import defpackage.InterfaceC4085f80;
import defpackage.Ki3;
import defpackage.NY;
import defpackage.YJ1;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements InterfaceC4085f80 {
    public static final /* synthetic */ int S = 0;
    public C5791lW2 O;
    public final HashMap P = new HashMap();
    public final NY Q = new NY(17);
    public YJ1 R;

    static {
        Ki3.U("SystemJobService");
    }

    public static C3382cW2 a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C3382cW2(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.InterfaceC4085f80
    public final void d(C3382cW2 c3382cW2, boolean z) {
        JobParameters jobParameters;
        Ki3 ki3W = Ki3.w();
        String str = c3382cW2.a;
        ki3W.getClass();
        synchronized (this.P) {
            jobParameters = (JobParameters) this.P.remove(c3382cW2);
        }
        this.Q.H(c3382cW2);
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            C5791lW2 c5791lW2N = C5791lW2.n(getApplicationContext());
            this.O = c5791lW2N;
            C8693wL1 c8693wL1 = c5791lW2N.m;
            this.R = new YJ1(20, c8693wL1, c5791lW2N.k);
            c8693wL1.a(this);
        } catch (IllegalStateException e) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
            }
            Ki3.w().getClass();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        C5791lW2 c5791lW2 = this.O;
        if (c5791lW2 != null) {
            c5791lW2.m.f(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        if (this.O == null) {
            Ki3.w().getClass();
            jobFinished(jobParameters, true);
            return false;
        }
        C3382cW2 c3382cW2A = a(jobParameters);
        if (c3382cW2A == null) {
            Ki3.w().getClass();
            return false;
        }
        synchronized (this.P) {
            try {
                if (this.P.containsKey(c3382cW2A)) {
                    Ki3 ki3W = Ki3.w();
                    c3382cW2A.toString();
                    ki3W.getClass();
                    return false;
                }
                Ki3 ki3W2 = Ki3.w();
                c3382cW2A.toString();
                ki3W2.getClass();
                this.P.put(c3382cW2A, jobParameters);
                int i = Build.VERSION.SDK_INT;
                AW2 aw2 = new AW2(20);
                if (AbstractC7759sr2.b(jobParameters) != null) {
                    aw2.Q = Arrays.asList(AbstractC7759sr2.b(jobParameters));
                }
                if (AbstractC7759sr2.a(jobParameters) != null) {
                    aw2.P = Arrays.asList(AbstractC7759sr2.a(jobParameters));
                }
                if (i >= 28) {
                    AbstractC8027tr2.a(jobParameters);
                }
                this.R.v(this.Q.L(c3382cW2A), aw2);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        if (this.O == null) {
            Ki3.w().getClass();
            return true;
        }
        C3382cW2 c3382cW2A = a(jobParameters);
        if (c3382cW2A == null) {
            Ki3.w().getClass();
            return false;
        }
        Ki3 ki3W = Ki3.w();
        c3382cW2A.toString();
        ki3W.getClass();
        synchronized (this.P) {
            this.P.remove(c3382cW2A);
        }
        C1504Ol2 c1504Ol2H = this.Q.H(c3382cW2A);
        if (c1504Ol2H != null) {
            this.R.w(c1504Ol2H, Build.VERSION.SDK_INT >= 31 ? AbstractC8295ur2.a(jobParameters) : -512);
        }
        C8693wL1 c8693wL1 = this.O.m;
        String str = c3382cW2A.a;
        synchronized (c8693wL1.k) {
            zContains = c8693wL1.i.contains(str);
        }
        return !zContains;
    }
}
