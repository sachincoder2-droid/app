package com.getmaya.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC3806e6;
import defpackage.C1281Mi;
import defpackage.C1385Ni;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/core/AssistantNudgeReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class AssistantNudgeReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (AbstractC2894ag3.b(intent.getAction(), "com.getmaya.android.ASSISTANT_NUDGE_DISMISSED")) {
            C1281Mi c1281Mi = C1281Mi.a;
            Context applicationContext = context.getApplicationContext();
            synchronized (c1281Mi) {
                C1385Ni c1385NiE = C1281Mi.e(applicationContext);
                C1385Ni c1385NiA = C1385Ni.a(c1385NiE, 0, 0L, 0L, 0, c1385NiE.e + 1, 0L, 0L, 0L, 0L, 495);
                C1281Mi.f(applicationContext, c1385NiA);
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("ASSISTANT nudge dismissed n=" + c1385NiA.e);
            }
        }
    }
}
