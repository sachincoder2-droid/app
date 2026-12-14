package defpackage;

import android.content.Context;
import java.io.File;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3256c3 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;

    public /* synthetic */ RunnableC3256c3(Context context, int i) {
        this.O = i;
        this.P = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i = 5;
        switch (this.O) {
            case 0:
                Context context = this.P;
                C4327g3 c4327g3 = C4327g3.o;
                if (!c4327g3.g(context)) {
                    c4327g3.d(context, false, new E0(context, 4));
                    return;
                }
                String strF = c4327g3.f(context);
                C3791e3 c3791e3 = C4059f3.b;
                if (!AbstractC2894ag3.b(c3791e3 != null ? c3791e3.b : null, strF)) {
                    AtomicBoolean atomicBoolean = C4059f3.c;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        try {
                            C4059f3 c4059f3 = C4059f3.a;
                            C4059f3.a(context);
                            atomicBoolean.set(false);
                        } catch (Throwable th) {
                            C4059f3.c.set(false);
                            throw th;
                        }
                    }
                }
                c4327g3.d(context, false, new E0(context, i));
                return;
            case 1:
                try {
                    C5303jh.b.m(this.P).a.edit().putInt("voice_strikes", 0).commit();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 2:
                Context context2 = this.P;
                synchronized (C7191qj1.T) {
                    C0083Au0 c0083Au0 = C0083Au0.o;
                    C0811Hu0 c0811Hu0 = C0811Hu0.o;
                    if (c0083Au0 == c0811Hu0) {
                        return;
                    }
                    if (C7191qj1.V == 0 || C7191qj1.X != c0811Hu0) {
                        if (c0083Au0.g(context2)) {
                            File fileC = c0811Hu0.c(context2);
                            if (fileC.exists()) {
                                AbstractC3946ed0.h(fileC);
                                break;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 3:
                Context context3 = this.P;
                C0432Ed1 c0432Ed1 = C8648wA0.a;
                try {
                    C8648wA0.n(context3, AbstractC7291r63.d("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w=="));
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 4:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new RunnableC3256c3(this.P, i));
                return;
            case 5:
                AbstractC2740a63.c(this.P, new ExecutorC6112mi(1), AbstractC2740a63.a, false);
                return;
            default:
                Context context4 = this.P;
                CF2 cf2 = CF2.o;
                if (!cf2.g(context4)) {
                    cf2.d(context4, false, new C3557d92(context4, 16));
                    return;
                }
                String strF2 = cf2.f(context4);
                C3791e3 c3791e4 = C8938xF2.P;
                if (!AbstractC2894ag3.b(c3791e4 != null ? c3791e4.b : null, strF2)) {
                    AtomicBoolean atomicBoolean2 = C8938xF2.Q;
                    if (atomicBoolean2.compareAndSet(false, true)) {
                        try {
                            C8938xF2 c8938xF2 = C8938xF2.O;
                            C8938xF2.d(context4);
                            atomicBoolean2.set(false);
                        } catch (Throwable th2) {
                            C8938xF2.Q.set(false);
                            throw th2;
                        }
                    }
                }
                cf2.d(context4, false, new C3557d92(context4, 17));
                return;
        }
    }
}
