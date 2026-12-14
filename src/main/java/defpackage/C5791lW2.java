package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: lW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5791lW2 extends AbstractC5255jW2 {
    public static C5791lW2 r;
    public static C5791lW2 s;
    public static final Object t;
    public final Context h;
    public final QQ i;
    public final WorkDatabase j;
    public final C6595oW2 k;
    public final List l;
    public final C8693wL1 m;
    public final C2659Zo1 n;
    public boolean o = false;
    public BroadcastReceiver.PendingResult p;
    public final TD2 q;

    static {
        Ki3.U("WorkManagerImpl");
        r = null;
        s = null;
        t = new Object();
    }

    public C5791lW2(Context context, final QQ qq, C6595oW2 c6595oW2, final WorkDatabase workDatabase, final List list, C8693wL1 c8693wL1, TD2 td2) {
        byte b = 0;
        Context applicationContext = context.getApplicationContext();
        if (AbstractC5523kW2.a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        Ki3 ki3 = new Ki3(8, b);
        synchronized (Ki3.Y) {
            Ki3.Z = ki3;
        }
        this.h = applicationContext;
        this.k = c6595oW2;
        this.j = workDatabase;
        this.m = c8693wL1;
        this.q = td2;
        this.i = qq;
        this.l = list;
        this.n = new C2659Zo1(workDatabase, 2);
        final ExecutorC4072f52 executorC4072f52 = c6595oW2.a;
        int i = FZ1.a;
        c8693wL1.a(new InterfaceC4085f80() { // from class: EZ1
            @Override // defpackage.InterfaceC4085f80
            public final void d(C3382cW2 c3382cW2, boolean z) {
                executorC4072f52.execute(new RunnableC8852wx(list, c3382cW2, qq, workDatabase, 7));
            }
        });
        c6595oW2.a(new RunnableC2418Xg0(applicationContext, this));
    }

    public static C5791lW2 n(Context context) {
        C5791lW2 c5791lW2;
        Object obj = t;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    try {
                        c5791lW2 = r;
                        if (c5791lW2 == null) {
                            c5791lW2 = s;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return c5791lW2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c5791lW2 != null) {
            return c5791lW2;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    public final RA0 m(String str, C6242nB1 c6242nB1) {
        return new VV2(this, str, 2, Collections.singletonList(c6242nB1)).g();
    }

    public final void o() {
        synchronized (t) {
            try {
                this.o = true;
                BroadcastReceiver.PendingResult pendingResult = this.p;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.p = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p() {
        ArrayList arrayListD;
        int i = C7491rr2.T;
        Context context = this.h;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (arrayListD = C7491rr2.d(context, jobScheduler)) != null && !arrayListD.isEmpty()) {
            Iterator it = arrayListD.iterator();
            while (it.hasNext()) {
                C7491rr2.b(jobScheduler, ((JobInfo) it.next()).getId());
            }
        }
        WorkDatabase workDatabase = this.j;
        C9274yW2 c9274yW2U = workDatabase.u();
        WorkDatabase workDatabase2 = (WorkDatabase) c9274yW2U.a;
        workDatabase2.b();
        C6688or2 c6688or2 = (C6688or2) c9274yW2U.m;
        C9323yh0 c9323yh0A = c6688or2.a();
        workDatabase2.c();
        try {
            c9323yh0A.d();
            workDatabase2.p();
            workDatabase2.k();
            c6688or2.e(c9323yh0A);
            FZ1.b(this.i, workDatabase, this.l);
        } catch (Throwable th) {
            workDatabase2.k();
            c6688or2.e(c9323yh0A);
            throw th;
        }
    }
}
