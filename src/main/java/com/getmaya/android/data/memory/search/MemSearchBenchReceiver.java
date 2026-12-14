package com.getmaya.android.data.memory.search;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.AbstractC3806e6;
import defpackage.AbstractC5030if3;
import defpackage.C1056Kd1;
import defpackage.C1160Ld1;
import defpackage.C7701se1;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/data/memory/search/MemSearchBenchReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class MemSearchBenchReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C7701se1 c7701se1 = C7701se1.a;
        File externalFilesDir = context.getApplicationContext().getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getApplicationContext().getFilesDir();
        }
        File file = new File(externalFilesDir, "memsearch");
        if (!new File(file, "bench.enable").isFile()) {
            AbstractC3806e6.c("MEMSEARCH bench refused: no enable file");
            return;
        }
        C1160Ld1 c1160Ld1 = C1160Ld1.a;
        Context applicationContext = context.getApplicationContext();
        int intExtra = intent.getIntExtra("threads_full", 4);
        if (C1160Ld1.b.compareAndSet(false, true)) {
            AbstractC5030if3.f(C1160Ld1.c, null, 0, new C1056Kd1(file, applicationContext, intExtra, null), 3);
        } else {
            AbstractC3806e6.c("MEMSEARCH bench already running");
        }
    }
}
