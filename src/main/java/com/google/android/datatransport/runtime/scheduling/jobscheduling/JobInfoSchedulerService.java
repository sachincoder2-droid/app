package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import defpackage.AbstractC3605dL1;
import defpackage.C0674Gm;
import defpackage.C7398rW2;
import defpackage.GI2;
import defpackage.RunnableC5413k60;
import defpackage.RunnableC6485o60;
import defpackage.ZE2;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int O = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        ZE2.b(getApplicationContext());
        C7398rW2 c7398rW2A = C0674Gm.a();
        c7398rW2A.R(string);
        c7398rW2A.R = AbstractC3605dL1.b(i);
        if (string2 != null) {
            c7398rW2A.Q = Base64.decode(string2, 0);
        }
        GI2 gi2 = ZE2.a().d;
        C0674Gm c0674GmE = c7398rW2A.e();
        RunnableC6485o60 runnableC6485o60 = new RunnableC6485o60(15, this, jobParameters);
        gi2.getClass();
        gi2.e.execute(new RunnableC5413k60(gi2, c0674GmE, i2, runnableC6485o60));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
