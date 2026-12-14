package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* JADX INFO: renamed from: Yv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2584Yv2 {
    public final C2688Zv2 a;
    public final String b;
    public boolean c;
    public AbstractC2064Tv2 d;
    public final ArrayList e = new ArrayList();
    public boolean f;

    public C2584Yv2(C2688Zv2 c2688Zv2, String str) {
        this.a = c2688Zv2;
        this.b = str;
    }

    public final void a() {
        byte[] bArr = AbstractC5471kJ2.a;
        synchronized (this.a) {
            if (b()) {
                this.a.e(this);
            }
        }
    }

    public final boolean b() {
        AbstractC2064Tv2 abstractC2064Tv2 = this.d;
        if (abstractC2064Tv2 != null && abstractC2064Tv2.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((AbstractC2064Tv2) arrayList.get(size)).b) {
                AbstractC2064Tv2 abstractC2064Tv3 = (AbstractC2064Tv2) arrayList.get(size);
                if (C2688Zv2.i.isLoggable(Level.FINE)) {
                    I83.b(abstractC2064Tv3, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(AbstractC2064Tv2 abstractC2064Tv2, long j) {
        synchronized (this.a) {
            if (!this.c) {
                if (d(abstractC2064Tv2, j, false)) {
                    this.a.e(this);
                }
            } else if (abstractC2064Tv2.b) {
                C2688Zv2 c2688Zv2 = C2688Zv2.h;
                if (C2688Zv2.i.isLoggable(Level.FINE)) {
                    I83.b(abstractC2064Tv2, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                C2688Zv2 c2688Zv3 = C2688Zv2.h;
                if (C2688Zv2.i.isLoggable(Level.FINE)) {
                    I83.b(abstractC2064Tv2, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean d(AbstractC2064Tv2 abstractC2064Tv2, long j, boolean z) {
        C2584Yv2 c2584Yv2 = abstractC2064Tv2.c;
        if (c2584Yv2 != this) {
            if (c2584Yv2 != null) {
                throw new IllegalStateException("task is in multiple queues".toString());
            }
            abstractC2064Tv2.c = this;
        }
        this.a.a.getClass();
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        ArrayList arrayList = this.e;
        int iIndexOf = arrayList.indexOf(abstractC2064Tv2);
        if (iIndexOf != -1) {
            if (abstractC2064Tv2.d <= j2) {
                if (C2688Zv2.i.isLoggable(Level.FINE)) {
                    I83.b(abstractC2064Tv2, this, "already scheduled");
                }
                return false;
            }
            arrayList.remove(iIndexOf);
        }
        abstractC2064Tv2.d = j2;
        if (C2688Zv2.i.isLoggable(Level.FINE)) {
            I83.b(abstractC2064Tv2, this, z ? "run again after ".concat(I83.d(j2 - jNanoTime)) : "scheduled after ".concat(I83.d(j2 - jNanoTime)));
        }
        Iterator it = arrayList.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((AbstractC2064Tv2) it.next()).d - jNanoTime > j) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = arrayList.size();
        }
        arrayList.add(size, abstractC2064Tv2);
        return size == 0;
    }

    public final void e() {
        byte[] bArr = AbstractC5471kJ2.a;
        synchronized (this.a) {
            this.c = true;
            if (b()) {
                this.a.e(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
