package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: vp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8555vp2 {
    public final int a;
    public final Matrix b;
    public final boolean c;
    public final Rect d;
    public final boolean e;
    public final int f;
    public final C8540vm g;
    public int h;
    public int i;
    public C0377Dp2 j;
    public C1105Kp2 l;
    public C8287up2 m;
    public boolean k = false;
    public final HashSet n = new HashSet();
    public boolean o = false;

    public C8555vp2(int i, int i2, C8540vm c8540vm, Matrix matrix, boolean z, Rect rect, int i3, int i4, boolean z2) {
        this.f = i;
        this.a = i2;
        this.g = c8540vm;
        this.b = matrix;
        this.c = z;
        this.d = rect;
        this.i = i3;
        this.h = i4;
        this.e = z2;
        this.m = new C8287up2(c8540vm.a, i2);
    }

    public final void a(Runnable runnable) {
        AbstractC3672db3.d();
        b();
        this.n.add(runnable);
    }

    public final void b() {
        Re3.f("Edge is already closed.", !this.o);
    }

    public final C1105Kp2 c(InterfaceC1657Py interfaceC1657Py) {
        AbstractC3672db3.d();
        b();
        C8540vm c8540vm = this.g;
        C1105Kp2 c1105Kp2 = new C1105Kp2(c8540vm.a, interfaceC1657Py, c8540vm.b, c8540vm.c, new RunnableC7216qp2(this, 0));
        try {
            C0935Iz0 c0935Iz0 = c1105Kp2.k;
            if (this.m.f(c0935Iz0, new RunnableC7216qp2(this, 1))) {
                Z03.h(this.m.e).a(new QX(c0935Iz0, 1), AbstractC3162bg3.b());
            }
            this.l = c1105Kp2;
            f();
            return c1105Kp2;
        } catch (RX e) {
            throw new AssertionError("Surface is somehow already closed", e);
        } catch (RuntimeException e2) {
            c1105Kp2.d();
            throw e2;
        }
    }

    public final void d() {
        AbstractC3672db3.d();
        this.m.a();
        C0377Dp2 c0377Dp2 = this.j;
        if (c0377Dp2 != null) {
            c0377Dp2.c();
            this.j = null;
        }
    }

    public final void e() {
        boolean z;
        AbstractC3672db3.d();
        b();
        C8287up2 c8287up2 = this.m;
        c8287up2.getClass();
        AbstractC3672db3.d();
        if (c8287up2.p == null) {
            synchronized (c8287up2.a) {
                z = c8287up2.c;
            }
            if (!z) {
                return;
            }
        }
        d();
        this.k = false;
        this.m = new C8287up2(this.g.a, this.a);
        Iterator it = this.n.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void f() {
        InterfaceC1001Jp2 interfaceC1001Jp2;
        Executor executor;
        AbstractC3672db3.d();
        C1105Kp2 c1105Kp2 = this.l;
        if (c1105Kp2 != null) {
            C0258Cm c0258Cm = new C0258Cm(this.d, this.i, this.h, this.c, this.b, this.e);
            synchronized (c1105Kp2.a) {
                c1105Kp2.l = c0258Cm;
                interfaceC1001Jp2 = c1105Kp2.m;
                executor = c1105Kp2.n;
            }
            if (interfaceC1001Jp2 == null || executor == null) {
                return;
            }
            executor.execute(new RunnableC0585Fp2(interfaceC1001Jp2, c0258Cm, 0));
        }
    }

    public final void g(final int i, final int i2) {
        Runnable runnable = new Runnable() { // from class: rp2
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                C8555vp2 c8555vp2 = this.O;
                int i3 = c8555vp2.i;
                int i4 = i;
                boolean z2 = true;
                if (i3 != i4) {
                    c8555vp2.i = i4;
                    z = true;
                } else {
                    z = false;
                }
                int i5 = c8555vp2.h;
                int i6 = i2;
                if (i5 != i6) {
                    c8555vp2.h = i6;
                } else {
                    z2 = z;
                }
                if (z2) {
                    c8555vp2.f();
                }
            }
        };
        if (AbstractC3672db3.g()) {
            runnable.run();
        } else {
            Re3.f("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(runnable));
        }
    }
}
