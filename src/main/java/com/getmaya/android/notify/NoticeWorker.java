package com.getmaya.android.notify;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.AbstractC8436vO0;
import defpackage.C7900tO0;
import defpackage.C9354yo1;
import defpackage.C9622zo1;
import defpackage.Gg3;
import defpackage.InterfaceC4174fU;
import defpackage.NU1;
import defpackage.OU1;
import defpackage.UG2;
import defpackage.XU;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/getmaya/android/notify/NoticeWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class NoticeWorker extends CoroutineWorker {
    public NoticeWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object f(InterfaceC4174fU interfaceC4174fU) {
        C9622zo1 c9622zo1;
        Object nu1;
        if (interfaceC4174fU instanceof C9622zo1) {
            c9622zo1 = (C9622zo1) interfaceC4174fU;
            int i = c9622zo1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9622zo1.T = i - Integer.MIN_VALUE;
            } else {
                c9622zo1 = new C9622zo1(this, interfaceC4174fU);
            }
        } else {
            c9622zo1 = new C9622zo1(this, interfaceC4174fU);
        }
        Object obj = c9622zo1.R;
        XU xu = XU.O;
        int i2 = c9622zo1.T;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                C9354yo1 c9354yo1I = C9354yo1.k.i(this.O);
                c9622zo1.T = 1;
                if (c9354yo1I.b(true, c9622zo1) == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return OU1.a(nu1) != null ? new C7900tO0() : AbstractC8436vO0.a();
    }
}
