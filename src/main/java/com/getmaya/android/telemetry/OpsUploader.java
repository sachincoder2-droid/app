package com.getmaya.android.telemetry;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.AbstractC2983b13;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC5651l00;
import defpackage.C0432Ed1;
import defpackage.C5631kv1;
import defpackage.C5899lv1;
import defpackage.C7781sx0;
import defpackage.ExecutorC8203uX;
import defpackage.Gg3;
import defpackage.InterfaceC4174fU;
import defpackage.XU;
import java.util.regex.Pattern;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/getmaya/android/telemetry/OpsUploader;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "sx0", "app_release"}, k = 1, mv = {1, 9, 0})
public final class OpsUploader extends CoroutineWorker {
    public static final C7781sx0 V = new C7781sx0();
    public static volatile String W = "";
    public static final C0432Ed1 X;

    static {
        Pattern pattern = C0432Ed1.d;
        X = AbstractC2983b13.b("application/json");
    }

    public OpsUploader(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object f(InterfaceC4174fU interfaceC4174fU) {
        C5631kv1 c5631kv1;
        if (interfaceC4174fU instanceof C5631kv1) {
            c5631kv1 = (C5631kv1) interfaceC4174fU;
            int i = c5631kv1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5631kv1.T = i - Integer.MIN_VALUE;
            } else {
                c5631kv1 = new C5631kv1(this, interfaceC4174fU);
            }
        } else {
            c5631kv1 = new C5631kv1(this, interfaceC4174fU);
        }
        Object objH = c5631kv1.R;
        XU xu = XU.O;
        int i2 = c5631kv1.T;
        if (i2 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C5899lv1 c5899lv1 = new C5899lv1(this, null);
            c5631kv1.T = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c5899lv1, c5631kv1);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        return objH;
    }
}
