package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import defpackage.AbstractC3605dL1;
import defpackage.C0674Gm;
import defpackage.C7398rW2;
import defpackage.GI2;
import defpackage.RunnableC5413k60;
import defpackage.RunnableC9441z8;
import defpackage.ZE2;

/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        ZE2.b(context);
        C7398rW2 c7398rW2A = C0674Gm.a();
        c7398rW2A.R(queryParameter);
        c7398rW2A.R = AbstractC3605dL1.b(iIntValue);
        if (queryParameter2 != null) {
            c7398rW2A.Q = Base64.decode(queryParameter2, 0);
        }
        GI2 gi2 = ZE2.a().d;
        C0674Gm c0674GmE = c7398rW2A.e();
        RunnableC9441z8 runnableC9441z8 = new RunnableC9441z8(0);
        gi2.getClass();
        gi2.e.execute(new RunnableC5413k60(gi2, c0674GmE, i, runnableC9441z8));
    }
}
