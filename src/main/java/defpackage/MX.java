package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class MX extends AbstractC9445z83 {
    public final Object b = new Object();
    public final ExecutorService c = Executors.newFixedThreadPool(4, new ThreadFactoryC7456rj(2));
    public volatile Handler d;

    public static Handler d(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return LX.a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}
