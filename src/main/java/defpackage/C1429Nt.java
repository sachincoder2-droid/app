package defpackage;

import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Nt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1429Nt implements InterfaceC0454Ej {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final ConcurrentLinkedQueue c = new ConcurrentLinkedQueue();
    public final ExecutorC3804e52 d;
    public final Object e;
    public C1325Mt f;
    public final InterfaceC0454Ej g;
    public final int h;
    public final int i;
    public final int j;
    public final AtomicBoolean k;
    public int l;

    public C1429Nt(C0662Gj c0662Gj, C7197ql c7197ql) {
        ExecutorC4353g80 executorC4353g80;
        if (ExecutorC4353g80.Q != null) {
            executorC4353g80 = ExecutorC4353g80.Q;
        } else {
            synchronized (ExecutorC4353g80.class) {
                try {
                    if (ExecutorC4353g80.Q == null) {
                        ExecutorC4353g80.Q = new ExecutorC4353g80();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            executorC4353g80 = ExecutorC4353g80.Q;
        }
        this.d = new ExecutorC3804e52(executorC4353g80);
        this.e = new Object();
        this.f = null;
        this.k = new AtomicBoolean(false);
        this.g = c0662Gj;
        int iA = c7197ql.a();
        this.h = iA;
        int i = c7197ql.b;
        this.i = i;
        Re3.b("mBytesPerFrame must be greater than 0.", ((long) iA) > 0);
        Re3.b("mSampleRate must be greater than 0.", ((long) i) > 0);
        this.j = 500;
        this.l = iA * 1024;
    }

    public final void a() {
        Re3.f("AudioStream has been released.", !this.b.get());
    }

    public final void b() {
        if (this.k.get()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.l);
            C1325Mt c1325Mt = new C1325Mt(byteBufferAllocateDirect, this.g.read(byteBufferAllocateDirect), this.h, this.i);
            int i = this.j;
            synchronized (this.e) {
                try {
                    this.c.offer(c1325Mt);
                    while (this.c.size() > i) {
                        this.c.poll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.k.get()) {
                this.d.execute(new RunnableC1221Lt(this, 2));
            }
        }
    }

    @Override // defpackage.InterfaceC0454Ej
    public final void d() {
        a();
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.getAndSet(true)) {
            return;
        }
        FutureTask futureTask = new FutureTask(new RunnableC1221Lt(this, 1), null);
        this.d.execute(futureTask);
        try {
            futureTask.get();
        } catch (InterruptedException | ExecutionException e) {
            atomicBoolean.set(false);
            throw new C0350Dj(e);
        }
    }

    @Override // defpackage.InterfaceC0454Ej
    public final void e() {
        if (this.b.getAndSet(true)) {
            return;
        }
        this.d.execute(new RunnableC1221Lt(this, 3));
    }

    @Override // defpackage.InterfaceC0454Ej
    public final void f() {
        a();
        if (this.a.getAndSet(false)) {
            this.d.execute(new RunnableC1221Lt(this, 0));
        }
    }

    @Override // defpackage.InterfaceC0454Ej
    public final void g(C6666om0 c6666om0, ExecutorC3804e52 executorC3804e52) {
        Re3.f("AudioStream can not be started when setCallback.", !this.a.get());
        a();
        this.d.execute(new RunnableC3524d3(this, c6666om0, executorC3804e52, 3));
    }

    @Override // defpackage.InterfaceC0454Ej
    public final C8000tl read(ByteBuffer byteBuffer) {
        boolean z;
        a();
        Re3.f("AudioStream has not been started.", this.a.get());
        this.d.execute(new RunnableC6092me(this, byteBuffer.remaining(), 1));
        C8000tl c8000tl = new C8000tl(0, 0L);
        do {
            synchronized (this.e) {
                try {
                    C1325Mt c1325Mt = this.f;
                    this.f = null;
                    if (c1325Mt == null) {
                        c1325Mt = (C1325Mt) this.c.poll();
                    }
                    if (c1325Mt != null) {
                        c8000tl = c1325Mt.a(byteBuffer);
                        if (c1325Mt.c.remaining() > 0) {
                            this.f = c1325Mt;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            z = c8000tl.a <= 0 && this.a.get() && !this.b.get();
            if (z) {
                try {
                    Thread.sleep(1L);
                } catch (InterruptedException unused) {
                }
            }
        } while (z);
        return c8000tl;
    }
}
