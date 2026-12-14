package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: zg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9586zg0 implements InterfaceC6480o50 {
    public final Context O;
    public final C8890x5 P;
    public final C6536oI Q;
    public final Object R;
    public Handler S;
    public Executor T;
    public ThreadPoolExecutor U;
    public AbstractC7291r63 V;

    public C9586zg0(Context context, C8890x5 c8890x5) {
        C6536oI c6536oI = C0027Ag0.d;
        this.R = new Object();
        Re3.e(context, "Context cannot be null");
        this.O = context.getApplicationContext();
        this.P = c8890x5;
        this.Q = c6536oI;
    }

    @Override // defpackage.InterfaceC6480o50
    public final void a(AbstractC7291r63 abstractC7291r63) {
        synchronized (this.R) {
            this.V = abstractC7291r63;
        }
        c();
    }

    public final void b() {
        synchronized (this.R) {
            try {
                this.V = null;
                Handler handler = this.S;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.S = null;
                ThreadPoolExecutor threadPoolExecutor = this.U;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.T = null;
                this.U = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.R) {
            try {
                if (this.V == null) {
                    return;
                }
                if (this.T == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new GQ("emojiCompat", 0));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.U = threadPoolExecutor;
                    this.T = threadPoolExecutor;
                }
                this.T.execute(new Z9(this, 23));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C2002Tg0 d() {
        try {
            C6536oI c6536oI = this.Q;
            Context context = this.O;
            C8890x5 c8890x5 = this.P;
            c6536oI.getClass();
            C5062in c5062inB = Y03.b(context, c8890x5);
            int i = c5062inB.a;
            if (i != 0) {
                throw new RuntimeException(AbstractC1329Mu.g("fetchFonts failed (", i, ")"));
            }
            C2002Tg0[] c2002Tg0Arr = (C2002Tg0[]) c5062inB.b;
            if (c2002Tg0Arr == null || c2002Tg0Arr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return c2002Tg0Arr[0];
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }
}
