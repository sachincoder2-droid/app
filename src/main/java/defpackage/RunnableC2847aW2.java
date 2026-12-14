package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: aW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2847aW2 implements Runnable {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ RunnableC2847aW2(Mb3 mb3, C1563Pa1 c1563Pa1, LS1 ls1, Callable callable, C2272Vv2 c2272Vv2) {
        this.P = mb3;
        this.Q = c1563Pa1;
        this.R = ls1;
        this.S = callable;
        this.T = c2272Vv2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                try {
                    if (!(((C52) this.P).O instanceof Q)) {
                        String string = ((UUID) this.Q).toString();
                        C9006xW2 c9006xW2O = ((C3115bW2) this.T).c.o(string);
                        if (c9006xW2O == null || AbstractC8442vP2.a(c9006xW2O.b)) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                        ((C8693wL1) ((C3115bW2) this.T).b).g(string, (C2522Yg0) this.R);
                        ((Context) this.S).startService(C5348jr2.a((Context) this.S, Mg3.d(c9006xW2O), (C2522Yg0) this.R));
                    }
                    ((C52) this.P).j(null);
                    return;
                } catch (Throwable th) {
                    ((C52) this.P).k(th);
                    return;
                }
            default:
                Mb3 mb3 = (Mb3) this.P;
                C1563Pa1 c1563Pa1 = (C1563Pa1) this.Q;
                LS1 ls1 = (LS1) this.R;
                Callable callable = (Callable) this.S;
                C2272Vv2 c2272Vv2 = (C2272Vv2) this.T;
                mb3.getClass();
                try {
                    if (((C8795wi3) c1563Pa1.P).h()) {
                        ls1.d();
                        return;
                    }
                    try {
                        if (!mb3.c.get()) {
                            synchronized (mb3) {
                                mb3.i = mb3.e.c();
                            }
                            mb3.c.set(true);
                        }
                        if (((C8795wi3) c1563Pa1.P).h()) {
                            ls1.d();
                            return;
                        }
                        Object objCall = callable.call();
                        if (((C8795wi3) c1563Pa1.P).h()) {
                            ls1.d();
                            return;
                        } else {
                            c2272Vv2.b(objCall);
                            return;
                        }
                    } catch (RuntimeException e) {
                        throw new C5038ih1("Internal error has occurred when executing ML Kit tasks", e);
                    }
                } catch (Exception e2) {
                    if (((C8795wi3) c1563Pa1.P).h()) {
                        ls1.d();
                        return;
                    } else {
                        c2272Vv2.a(e2);
                        return;
                    }
                }
        }
    }

    public RunnableC2847aW2(C3115bW2 c3115bW2, C52 c52, UUID uuid, C2522Yg0 c2522Yg0, Context context) {
        this.T = c3115bW2;
        this.P = c52;
        this.Q = uuid;
        this.R = c2522Yg0;
        this.S = context;
    }
}
