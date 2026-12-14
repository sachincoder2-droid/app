package defpackage;

import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Kp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1105Kp2 {
    public static final Range o = C8540vm.e;
    public final Object a = new Object();
    public final Size b;
    public final W30 c;
    public final Range d;
    public final InterfaceC1657Py e;
    public final C4031ex f;
    public final C3229bx g;
    public final C4031ex h;
    public final C3229bx i;
    public final C3229bx j;
    public final C0935Iz0 k;
    public C0258Cm l;
    public InterfaceC1001Jp2 m;
    public Executor n;

    public C1105Kp2(Size size, InterfaceC1657Py interfaceC1657Py, W30 w30, Range range, RunnableC7216qp2 runnableC7216qp2) {
        this.b = size;
        this.e = interfaceC1657Py;
        this.c = w30;
        this.d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        final int i = 0;
        C4031ex c4031exI = Kf3.i(new InterfaceC3496cx() { // from class: Gp2
            @Override // defpackage.InterfaceC3496cx
            public final Object s(C3229bx c3229bx) {
                switch (i) {
                    case 0:
                        atomicReference.set(c3229bx);
                        return NK.h(new StringBuilder(), str, "-cancellation");
                    case 1:
                        atomicReference.set(c3229bx);
                        return NK.h(new StringBuilder(), str, "-status");
                    default:
                        atomicReference.set(c3229bx);
                        return NK.h(new StringBuilder(), str, "-Surface");
                }
            }
        });
        C3229bx c3229bx = (C3229bx) atomicReference.get();
        c3229bx.getClass();
        this.j = c3229bx;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        final int i2 = 1;
        C4031ex c4031exI2 = Kf3.i(new InterfaceC3496cx() { // from class: Gp2
            @Override // defpackage.InterfaceC3496cx
            public final Object s(C3229bx c3229bx2) {
                switch (i2) {
                    case 0:
                        atomicReference2.set(c3229bx2);
                        return NK.h(new StringBuilder(), str, "-cancellation");
                    case 1:
                        atomicReference2.set(c3229bx2);
                        return NK.h(new StringBuilder(), str, "-status");
                    default:
                        atomicReference2.set(c3229bx2);
                        return NK.h(new StringBuilder(), str, "-Surface");
                }
            }
        });
        this.h = c4031exI2;
        Z03.a(c4031exI2, new RA0(c3229bx, c4031exI, false, 17), AbstractC3162bg3.b());
        C3229bx c3229bx2 = (C3229bx) atomicReference2.get();
        c3229bx2.getClass();
        final AtomicReference atomicReference3 = new AtomicReference(null);
        final int i3 = 2;
        C4031ex c4031exI3 = Kf3.i(new InterfaceC3496cx() { // from class: Gp2
            @Override // defpackage.InterfaceC3496cx
            public final Object s(C3229bx c3229bx3) {
                switch (i3) {
                    case 0:
                        atomicReference3.set(c3229bx3);
                        return NK.h(new StringBuilder(), str, "-cancellation");
                    case 1:
                        atomicReference3.set(c3229bx3);
                        return NK.h(new StringBuilder(), str, "-status");
                    default:
                        atomicReference3.set(c3229bx3);
                        return NK.h(new StringBuilder(), str, "-Surface");
                }
            }
        });
        this.f = c4031exI3;
        C3229bx c3229bx3 = (C3229bx) atomicReference3.get();
        c3229bx3.getClass();
        this.g = c3229bx3;
        C0935Iz0 c0935Iz0 = new C0935Iz0(this, size);
        this.k = c0935Iz0;
        InterfaceFutureC7364rO0 interfaceFutureC7364rO0H = Z03.h(c0935Iz0.e);
        Z03.a(c4031exI3, new C2231Vl1(interfaceFutureC7364rO0H, c3229bx2, str), AbstractC3162bg3.b());
        interfaceFutureC7364rO0H.a(new IX(this, 1), AbstractC3162bg3.b());
        ExecutorC3510d00 executorC3510d00B = AbstractC3162bg3.b();
        AtomicReference atomicReference4 = new AtomicReference(null);
        Z03.a(Kf3.i(new C1445Nx(11, this, atomicReference4)), new C1563Pa1(runnableC7216qp2, 10), executorC3510d00B);
        C3229bx c3229bx4 = (C3229bx) atomicReference4.get();
        c3229bx4.getClass();
        this.i = c3229bx4;
    }

    public final boolean a() {
        return this.f.P.isDone();
    }

    public final void b(final Surface surface, Executor executor, final InterfaceC7379rS interfaceC7379rS) {
        if (!this.g.b(surface)) {
            C4031ex c4031ex = this.f;
            if (!c4031ex.isCancelled()) {
                Re3.f(null, c4031ex.P.isDone());
                try {
                    c4031ex.get();
                    final int i = 0;
                    executor.execute(new Runnable() { // from class: Hp2
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i) {
                                case 0:
                                    interfaceC7379rS.a(new C0154Bm(3, surface));
                                    break;
                                default:
                                    interfaceC7379rS.a(new C0154Bm(4, surface));
                                    break;
                            }
                        }
                    });
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    final int i2 = 1;
                    executor.execute(new Runnable() { // from class: Hp2
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i2) {
                                case 0:
                                    interfaceC7379rS.a(new C0154Bm(3, surface));
                                    break;
                                default:
                                    interfaceC7379rS.a(new C0154Bm(4, surface));
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        Z03.a(this.h, new YJ1(17, interfaceC7379rS, surface), executor);
    }

    public final void c(Executor executor, InterfaceC1001Jp2 interfaceC1001Jp2) {
        C0258Cm c0258Cm;
        synchronized (this.a) {
            this.m = interfaceC1001Jp2;
            this.n = executor;
            c0258Cm = this.l;
        }
        if (c0258Cm != null) {
            executor.execute(new RunnableC0585Fp2(interfaceC1001Jp2, c0258Cm, 1));
        }
    }

    public final void d() {
        this.g.c(new C0098Ay("Surface request will not complete."));
    }
}
