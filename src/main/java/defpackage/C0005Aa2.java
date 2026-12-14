package defpackage;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Aa2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0005Aa2 implements InterfaceC0454Ej {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final int c;
    public final int d;
    public byte[] e;
    public long f;
    public C6666om0 g;
    public Executor h;

    public C0005Aa2(C7197ql c7197ql) {
        this.c = c7197ql.a();
        this.d = c7197ql.b;
    }

    public final void a() {
        Re3.f("AudioStream has been released.", !this.b.get());
    }

    @Override // defpackage.InterfaceC0454Ej
    public final void d() {
        a();
        if (this.a.getAndSet(true)) {
            return;
        }
        this.f = System.nanoTime();
        C6666om0 c6666om0 = this.g;
        Executor executor = this.h;
        if (c6666om0 == null || executor == null) {
            return;
        }
        executor.execute(new RunnableC1963Sw1(c6666om0, 6));
    }

    @Override // defpackage.InterfaceC0454Ej
    public final void e() {
        this.b.getAndSet(true);
    }

    @Override // defpackage.InterfaceC0454Ej
    public final void f() {
        a();
        this.a.set(false);
    }

    @Override // defpackage.InterfaceC0454Ej
    public final void g(C6666om0 c6666om0, ExecutorC3804e52 executorC3804e52) {
        Re3.f("AudioStream can not be started when setCallback.", !this.a.get());
        a();
        this.g = c6666om0;
        this.h = executorC3804e52;
    }

    @Override // defpackage.InterfaceC0454Ej
    public final C8000tl read(ByteBuffer byteBuffer) {
        a();
        Re3.f("AudioStream has not been started.", this.a.get());
        long jRemaining = byteBuffer.remaining();
        int i = this.c;
        long jF = AbstractC2874ac3.f(i, jRemaining);
        long j = i;
        Re3.b("bytesPerFrame must be greater than 0.", j > 0);
        int i2 = (int) (j * jF);
        if (i2 <= 0) {
            return new C8000tl(0, this.f);
        }
        long jD = this.f + AbstractC2874ac3.d(this.d, jF);
        long jNanoTime = jD - System.nanoTime();
        if (jNanoTime > 0) {
            try {
                Thread.sleep(TimeUnit.NANOSECONDS.toMillis(jNanoTime));
            } catch (InterruptedException unused) {
            }
        }
        Re3.f(null, i2 <= byteBuffer.remaining());
        byte[] bArr = this.e;
        if (bArr == null || bArr.length < i2) {
            this.e = new byte[i2];
        }
        int iPosition = byteBuffer.position();
        byteBuffer.put(this.e, 0, i2).limit(iPosition + i2).position(iPosition);
        C8000tl c8000tl = new C8000tl(i2, this.f);
        this.f = jD;
        return c8000tl;
    }
}
