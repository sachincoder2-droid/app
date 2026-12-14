package defpackage;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Bj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0142Bj {
    public final ExecutorC3804e52 a;
    public final C1429Nt d;
    public final C0005Aa2 e;
    public final long f;
    public boolean i;
    public Executor j;
    public C7131qW2 k;
    public C7288r60 l;
    public AW2 m;
    public C0038Aj n;
    public boolean o;
    public long p;
    public boolean q;
    public boolean r;
    public byte[] s;
    public double t;
    public final int v;
    public final AtomicReference b = new AtomicReference(null);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public int g = 1;
    public EnumC1118Kt h = EnumC1118Kt.P;
    public long u = 0;

    public C0142Bj(C7197ql c7197ql, ExecutorC3804e52 executorC3804e52, Context context) throws C0246Cj {
        ExecutorC3804e52 executorC3804e53 = new ExecutorC3804e52(executorC3804e52);
        this.a = executorC3804e53;
        this.f = TimeUnit.MILLISECONDS.toNanos(3000L);
        try {
            C1429Nt c1429Nt = new C1429Nt(new C0662Gj(c7197ql, context), c7197ql);
            this.d = c1429Nt;
            c1429Nt.g(new C6666om0(this, 8), executorC3804e53);
            this.e = new C0005Aa2(c7197ql);
            this.v = c7197ql.d;
        } catch (C0350Dj | IllegalArgumentException e) {
            throw new C0246Cj("Unable to create AudioStream", e);
        }
    }

    public final void a() {
        Executor executor = this.j;
        C7131qW2 c7131qW2 = this.k;
        if (executor == null || c7131qW2 == null) {
            return;
        }
        boolean z = this.r || this.o || this.q;
        if (Objects.equals(this.b.getAndSet(Boolean.valueOf(z)), Boolean.valueOf(z))) {
            return;
        }
        executor.execute(new RunnableC9600zj(c7131qW2, z, 0));
    }

    public final void b(C7288r60 c7288r60) {
        C7288r60 c7288r61 = this.l;
        EnumC1118Kt enumC1118Kt = null;
        if (c7288r61 != null) {
            C0038Aj c0038Aj = this.n;
            Objects.requireNonNull(c0038Aj);
            c7288r61.g(c0038Aj);
            this.l = null;
            this.n = null;
            this.m = null;
            this.h = EnumC1118Kt.P;
            d();
        }
        if (c7288r60 != null) {
            this.l = c7288r60;
            this.n = new C0038Aj(this, c7288r60);
            this.m = new AW2(2, this, c7288r60);
            try {
                InterfaceFutureC7364rO0 interfaceFutureC7364rO0A = c7288r60.a();
                if (((C4031ex) interfaceFutureC7364rO0A).P.isDone()) {
                    enumC1118Kt = (EnumC1118Kt) ((C4031ex) interfaceFutureC7364rO0A).P.get();
                }
            } catch (InterruptedException | ExecutionException unused) {
            }
            if (enumC1118Kt != null) {
                this.h = enumC1118Kt;
                d();
            }
            this.l.b(this.a, this.n);
        }
    }

    public final void c() {
        C7288r60 c7288r60 = this.l;
        Objects.requireNonNull(c7288r60);
        C4031ex c4031exI = Kf3.i(new C6217n60(c7288r60, 1));
        AW2 aw2 = this.m;
        Objects.requireNonNull(aw2);
        Z03.a(c4031exI, aw2, this.a);
    }

    public final void d() {
        int i = this.g;
        C1429Nt c1429Nt = this.d;
        if (i != 2) {
            if (this.i) {
                this.i = false;
                c1429Nt.f();
                return;
            }
            return;
        }
        boolean z = this.h == EnumC1118Kt.O;
        boolean z2 = !z;
        Executor executor = this.j;
        C7131qW2 c7131qW2 = this.k;
        if (executor != null && c7131qW2 != null && this.c.getAndSet(z2) != z2) {
            executor.execute(new Z9(c7131qW2, z2));
        }
        if (!z) {
            if (this.i) {
                this.i = false;
                c1429Nt.f();
                return;
            }
            return;
        }
        if (this.i) {
            return;
        }
        try {
            c1429Nt.d();
            this.o = false;
        } catch (C0350Dj unused) {
            this.o = true;
            this.e.d();
            this.p = System.nanoTime();
            a();
        }
        this.i = true;
        c();
    }
}
