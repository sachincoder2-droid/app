package androidx.work;

import android.content.Context;
import defpackage.AbstractC6327nW2;
import defpackage.C5791lW2;
import defpackage.EA0;
import defpackage.Ki3;
import defpackage.QQ;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements EA0 {
    static {
        Ki3.U("WrkMgrInitializer");
    }

    @Override // defpackage.EA0
    public final List a() {
        return Collections.emptyList();
    }

    @Override // defpackage.EA0
    public final Object b(Context context) {
        Ki3.w().getClass();
        QQ qq = new QQ();
        synchronized (C5791lW2.t) {
            try {
                C5791lW2 c5791lW2 = C5791lW2.r;
                if (c5791lW2 != null && C5791lW2.s != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (c5791lW2 == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (C5791lW2.s == null) {
                        C5791lW2.s = AbstractC6327nW2.b(applicationContext, qq);
                    }
                    C5791lW2.r = C5791lW2.s;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return C5791lW2.n(context);
    }
}
