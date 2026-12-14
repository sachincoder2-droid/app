package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Ti0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2010Ti0 implements InterfaceFutureC7364rO0 {
    public final InterfaceFutureC7364rO0 O;
    public C3229bx P;

    public C2010Ti0(InterfaceFutureC7364rO0 interfaceFutureC7364rO0) {
        interfaceFutureC7364rO0.getClass();
        this.O = interfaceFutureC7364rO0;
    }

    public static C2010Ti0 b(InterfaceFutureC7364rO0 interfaceFutureC7364rO0) {
        return interfaceFutureC7364rO0 instanceof C2010Ti0 ? (C2010Ti0) interfaceFutureC7364rO0 : new C2010Ti0(interfaceFutureC7364rO0);
    }

    @Override // defpackage.InterfaceFutureC7364rO0
    public final void a(Runnable runnable, Executor executor) {
        this.O.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.O.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.O.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.O.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.O.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return this.O.get(j, timeUnit);
    }

    public C2010Ti0() {
        this.O = Kf3.i(new LW1(this, 25));
    }
}
