package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: gO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4419gO0 implements InterfaceFutureC7364rO0 {
    public List O;
    public ArrayList P;
    public final boolean Q;
    public final AtomicInteger R;
    public final C4031ex S = Kf3.i(new C6666om0(this, 29));
    public C3229bx T;

    public C4419gO0(ArrayList arrayList, boolean z, ExecutorC3510d00 executorC3510d00) {
        this.O = arrayList;
        this.P = new ArrayList(arrayList.size());
        this.Q = z;
        this.R = new AtomicInteger(arrayList.size());
        a(new RunnableC5804la(this, 8), AbstractC3162bg3.b());
        if (this.O.isEmpty()) {
            this.T.b(new ArrayList(this.P));
            return;
        }
        for (int i = 0; i < this.O.size(); i++) {
            this.P.add(null);
        }
        List list = this.O;
        for (int i2 = 0; i2 < list.size(); i2++) {
            InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = (InterfaceFutureC7364rO0) list.get(i2);
            interfaceFutureC7364rO0.a(new RunnableC7704sf(this, i2, interfaceFutureC7364rO0, 1), executorC3510d00);
        }
    }

    @Override // defpackage.InterfaceFutureC7364rO0
    public final void a(Runnable runnable, Executor executor) {
        this.S.P.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        List list = this.O;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceFutureC7364rO0) it.next()).cancel(z);
            }
        }
        return this.S.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return (List) this.S.P.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.S.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.S.P.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        List<InterfaceFutureC7364rO0> list = this.O;
        if (list != null && !isDone()) {
            loop0: for (InterfaceFutureC7364rO0 interfaceFutureC7364rO0 : list) {
                while (!interfaceFutureC7364rO0.isDone()) {
                    try {
                        interfaceFutureC7364rO0.get();
                    } catch (Error e) {
                        throw e;
                    } catch (InterruptedException e2) {
                        throw e2;
                    } catch (Throwable unused) {
                        if (this.Q) {
                            return (List) this.S.P.get();
                        }
                    }
                }
            }
        }
        return (List) this.S.P.get();
    }
}
