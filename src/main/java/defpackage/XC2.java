package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class XC2 {
    public static final long i = TimeUnit.HOURS.toSeconds(8);
    public static final /* synthetic */ int j = 0;
    public final Context a;
    public final C6385nj b;
    public final C4561gv1 c;
    public final FirebaseMessaging d;
    public final ScheduledExecutorService f;
    public final VC2 h;
    public final C0242Ci e = new C0242Ci(0);
    public boolean g = false;

    public XC2(FirebaseMessaging firebaseMessaging, C6385nj c6385nj, VC2 vc2, C4561gv1 c4561gv1, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.d = firebaseMessaging;
        this.b = c6385nj;
        this.h = vc2;
        this.c = c4561gv1;
        this.a = context;
        this.f = scheduledThreadPoolExecutor;
    }

    public static void a(C8795wi3 c8795wi3) throws IOException {
        try {
            W83.e(c8795wi3, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e = e;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e2);
            }
            throw ((RuntimeException) cause);
        } catch (TimeoutException e3) {
            e = e3;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    public final void b(String str) throws IOException {
        String strA = this.d.a();
        C4561gv1 c4561gv1 = this.c;
        c4561gv1.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        a(c4561gv1.k(c4561gv1.u(strA, "/topics/" + str, bundle)));
    }

    public final void c(String str) throws IOException {
        String strA = this.d.a();
        C4561gv1 c4561gv1 = this.c;
        c4561gv1.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        bundle.putString("delete", "1");
        a(c4561gv1.k(c4561gv1.u(strA, "/topics/" + str, bundle)));
    }

    public final synchronized void d(boolean z) {
        this.g = z;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0037  */
    public final boolean e() throws IOException {
        UC2 uc2A;
        byte b;
        while (true) {
            synchronized (this) {
                try {
                    uc2A = this.h.a();
                    if (uc2A == null) {
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                String str = uc2A.b;
                int iHashCode = str.hashCode();
                if (iHashCode != 83) {
                    if (iHashCode == 85 && str.equals("U")) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                } else if (str.equals("S")) {
                    b = 0;
                } else {
                    b = -1;
                }
                String str2 = uc2A.a;
                if (b == 0) {
                    b(str2);
                } else if (b == 1) {
                    c(str2);
                }
                VC2 vc2 = this.h;
                synchronized (vc2) {
                    C8890x5 c8890x5 = vc2.a;
                    String str3 = uc2A.c;
                    synchronized (((ArrayDeque) c8890x5.e)) {
                        if (((ArrayDeque) c8890x5.e).remove(str3)) {
                            ((Executor) c8890x5.f).execute(new RunnableC1963Sw1(c8890x5, 5));
                        }
                    }
                }
                synchronized (this.e) {
                    try {
                        String str4 = uc2A.c;
                        if (this.e.containsKey(str4)) {
                            ArrayDeque arrayDeque = (ArrayDeque) this.e.get(str4);
                            C2272Vv2 c2272Vv2 = (C2272Vv2) arrayDeque.poll();
                            if (c2272Vv2 != null) {
                                c2272Vv2.b(null);
                            }
                            if (arrayDeque.isEmpty()) {
                                this.e.remove(str4);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (IOException e) {
                if ("SERVICE_NOT_AVAILABLE".equals(e.getMessage()) || "INTERNAL_SERVER_ERROR".equals(e.getMessage()) || "TOO_MANY_SUBSCRIBERS".equals(e.getMessage())) {
                    e.getMessage();
                } else if (e.getMessage() != null) {
                    throw e;
                }
                return false;
            }
        }
    }

    public final void f(long j2) {
        this.f.schedule(new ZC2(this, this.a, this.b, Math.min(Math.max(30L, 2 * j2), i)), j2, TimeUnit.SECONDS);
        d(true);
    }
}
