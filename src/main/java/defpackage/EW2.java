package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;

/* JADX INFO: loaded from: classes.dex */
public final class EW2 {
    static {
        Ki3.U("WorkerFactory");
    }

    public static AbstractC8704wO0 a(Context context, String str, WorkerParameters workerParameters) {
        Class clsAsSubclass;
        AbstractC8704wO0 abstractC8704wO0 = null;
        try {
            clsAsSubclass = Class.forName(str).asSubclass(AbstractC8704wO0.class);
        } catch (Throwable unused) {
            Ki3.w().getClass();
            clsAsSubclass = null;
        }
        if (clsAsSubclass != null) {
            try {
                abstractC8704wO0 = (AbstractC8704wO0) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            } catch (Throwable unused2) {
                Ki3.w().getClass();
            }
        }
        if (abstractC8704wO0 == null || !abstractC8704wO0.R) {
            return abstractC8704wO0;
        }
        throw new IllegalStateException(AbstractC6079mb1.f("WorkerFactory (", EW2.class.getName(), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
    }
}
