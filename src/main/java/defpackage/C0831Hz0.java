package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Hz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0831Hz0 implements InterfaceFutureC7364rO0 {
    public static final C0831Hz0 Q = new C0831Hz0(null, 0);
    public final /* synthetic */ int O;
    public final Object P;

    public /* synthetic */ C0831Hz0(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    @Override // defpackage.InterfaceFutureC7364rO0
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        try {
            executor.execute(runnable);
        } catch (RuntimeException unused) {
            runnable.toString();
            executor.toString();
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException {
        switch (this.O) {
            case 0:
                return this.P;
            default:
                throw new ExecutionException((Throwable) this.P);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        switch (this.O) {
            case 0:
                return super.toString() + "[status=SUCCESS, result=[" + this.P + "]]";
            default:
                return super.toString() + "[status=FAILURE, cause=[" + ((Throwable) this.P) + "]]";
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return get();
    }
}
