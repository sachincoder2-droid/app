package defpackage;

import android.os.Looper;

/* JADX INFO: renamed from: ni, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6380ni extends AbstractC9445z83 {
    public static volatile C6380ni c;
    public static final ExecutorC6112mi d = new ExecutorC6112mi(0);
    public final MX b = new MX();

    public static C6380ni d() {
        if (c != null) {
            return c;
        }
        synchronized (C6380ni.class) {
            try {
                if (c == null) {
                    c = new C6380ni();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    public final void e(Runnable runnable) {
        MX mx = this.b;
        if (mx.d == null) {
            synchronized (mx.b) {
                try {
                    if (mx.d == null) {
                        mx.d = MX.d(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        mx.d.post(runnable);
    }
}
