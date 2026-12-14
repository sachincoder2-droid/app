package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* JADX INFO: renamed from: Zv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2688Zv2 {
    public static final C2688Zv2 h = new C2688Zv2(new C2659Zo1(new ThreadFactoryC5203jJ2(NK.h(new StringBuilder(), AbstractC5471kJ2.g, " TaskRunner"), true)));
    public static final Logger i = Logger.getLogger(C2688Zv2.class.getName());
    public final C2659Zo1 a;
    public boolean c;
    public long d;
    public int b = ModuleDescriptor.MODULE_VERSION;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final RunnableC5804la g = new RunnableC5804la(this, 12);

    public C2688Zv2(C2659Zo1 c2659Zo1) {
        this.a = c2659Zo1;
    }

    public static final void a(C2688Zv2 c2688Zv2, AbstractC2064Tv2 abstractC2064Tv2) {
        c2688Zv2.getClass();
        byte[] bArr = AbstractC5471kJ2.a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(abstractC2064Tv2.a);
        try {
            long jA = abstractC2064Tv2.a();
            synchronized (c2688Zv2) {
                c2688Zv2.b(abstractC2064Tv2, jA);
            }
        } finally {
            synchronized (c2688Zv2) {
                c2688Zv2.b(abstractC2064Tv2, -1L);
                threadCurrentThread.setName(name);
            }
        }
    }

    public final void b(AbstractC2064Tv2 abstractC2064Tv2, long j) {
        byte[] bArr = AbstractC5471kJ2.a;
        C2584Yv2 c2584Yv2 = abstractC2064Tv2.c;
        if (c2584Yv2.d != abstractC2064Tv2) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean z = c2584Yv2.f;
        c2584Yv2.f = false;
        c2584Yv2.d = null;
        this.e.remove(c2584Yv2);
        if (j != -1 && !z && !c2584Yv2.c) {
            c2584Yv2.d(abstractC2064Tv2, j, true);
        }
        if (!c2584Yv2.e.isEmpty()) {
            this.f.add(c2584Yv2);
        }
    }

    public final AbstractC2064Tv2 c() {
        boolean z;
        boolean z2;
        byte[] bArr = AbstractC5471kJ2.a;
        while (true) {
            ArrayList arrayList = this.f;
            if (arrayList.isEmpty()) {
                return null;
            }
            C2659Zo1 c2659Zo1 = this.a;
            c2659Zo1.getClass();
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            AbstractC2064Tv2 abstractC2064Tv2 = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                AbstractC2064Tv2 abstractC2064Tv3 = (AbstractC2064Tv2) ((C2584Yv2) it.next()).e.get(0);
                long jMax = Math.max(0L, abstractC2064Tv3.d - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (abstractC2064Tv2 != null) {
                        z = true;
                        break;
                    }
                    abstractC2064Tv2 = abstractC2064Tv3;
                }
            }
            if (abstractC2064Tv2 != null) {
                byte[] bArr2 = AbstractC5471kJ2.a;
                abstractC2064Tv2.d = -1L;
                C2584Yv2 c2584Yv2 = abstractC2064Tv2.c;
                c2584Yv2.e.remove(abstractC2064Tv2);
                arrayList.remove(c2584Yv2);
                c2584Yv2.d = abstractC2064Tv2;
                this.e.add(c2584Yv2);
                if (z || (!this.c && (!arrayList.isEmpty()))) {
                    ((ThreadPoolExecutor) c2659Zo1.P).execute(this.g);
                }
                return abstractC2064Tv2;
            }
            if (this.c) {
                if (jMin < this.d - jNanoTime) {
                    notify();
                }
                return null;
            }
            this.c = true;
            this.d = jNanoTime + jMin;
            try {
                try {
                    long j = jMin / 1000000;
                    long j2 = jMin - (1000000 * j);
                    if (j > 0 || jMin > 0) {
                        wait(j, (int) j2);
                    }
                    z2 = false;
                } catch (InterruptedException unused) {
                    d();
                    z2 = false;
                }
                this.c = z2;
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                ((C2584Yv2) arrayList.get(size)).b();
            }
        }
        ArrayList arrayList2 = this.f;
        for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
            C2584Yv2 c2584Yv2 = (C2584Yv2) arrayList2.get(size2);
            c2584Yv2.b();
            if (c2584Yv2.e.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
    }

    public final void e(C2584Yv2 c2584Yv2) {
        byte[] bArr = AbstractC5471kJ2.a;
        if (c2584Yv2.d == null) {
            boolean z = !c2584Yv2.e.isEmpty();
            ArrayList arrayList = this.f;
            if (!z) {
                arrayList.remove(c2584Yv2);
            } else if (!arrayList.contains(c2584Yv2)) {
                arrayList.add(c2584Yv2);
            }
        }
        boolean z2 = this.c;
        C2659Zo1 c2659Zo1 = this.a;
        if (!z2) {
            ((ThreadPoolExecutor) c2659Zo1.P).execute(this.g);
        } else {
            c2659Zo1.getClass();
            notify();
        }
    }

    public final C2584Yv2 f() {
        int i2;
        synchronized (this) {
            i2 = this.b;
            this.b = i2 + 1;
        }
        return new C2584Yv2(this, AbstractC6494o8.j("Q", i2));
    }
}
