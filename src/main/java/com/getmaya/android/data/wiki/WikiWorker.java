package com.getmaya.android.data.wiki;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.AbstractC3806e6;
import defpackage.AbstractC6079mb1;
import defpackage.AbstractC8436vO0;
import defpackage.EU2;
import defpackage.Gg3;
import defpackage.HU2;
import defpackage.InterfaceC4174fU;
import defpackage.NU1;
import defpackage.OU1;
import defpackage.OU2;
import defpackage.PU1;
import defpackage.XU;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/getmaya/android/data/wiki/WikiWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class WikiWorker extends CoroutineWorker {
    public WikiWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object f(InterfaceC4174fU interfaceC4174fU) {
        OU2 ou2;
        Object nu1;
        if (interfaceC4174fU instanceof OU2) {
            ou2 = (OU2) interfaceC4174fU;
            int i = ou2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                ou2.T = i - Integer.MIN_VALUE;
            } else {
                ou2 = new OU2(this, interfaceC4174fU);
            }
        } else {
            ou2 = new OU2(this, interfaceC4174fU);
        }
        Object objC = ou2.R;
        XU xu = XU.O;
        int i2 = ou2.T;
        try {
            if (i2 == 0) {
                Gg3.i(objC);
                HU2 hu2 = new HU2(this.O);
                ou2.T = 1;
                objC = hu2.c(ou2);
                if (objC == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objC);
            }
            nu1 = (EU2) objC;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (!(nu1 instanceof NU1)) {
            EU2 eu2 = (EU2) nu1;
            File file = AbstractC3806e6.a;
            int i3 = eu2.a;
            String str = eu2.d;
            String strE = str != null ? AbstractC6079mb1.e(" (", str, ")") : null;
            if (strE == null) {
                strE = "";
            }
            StringBuilder sbH = AbstractC6079mb1.h("WIKI worker — attempted=", i3, " written=");
            sbH.append(eu2.b);
            sbH.append(" consumed=");
            sbH.append(eu2.c);
            sbH.append(strE);
            AbstractC3806e6.c(sbH.toString());
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            File file2 = AbstractC3806e6.a;
            PU1.f("WIKI worker failed: ", thA.getMessage());
        }
        return AbstractC8436vO0.a();
    }
}
