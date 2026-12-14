package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: mx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6173mx {
    public final C8316ux c;
    public final Executor d;
    public C3229bx g;
    public boolean a = false;
    public boolean b = false;
    public final Object e = new Object();
    public C2965ay f = new C2965ay(0);
    public final C5637kx h = new C5637kx(this, 0);

    public C6173mx(C8316ux c8316ux, ExecutorC3804e52 executorC3804e52) {
        this.c = c8316ux;
        this.d = executorC3804e52;
    }

    public final C3500cy a() {
        C3500cy c3500cy;
        synchronized (this.e) {
            try {
                C3229bx c3229bx = this.g;
                if (c3229bx != null) {
                    this.f.b.p(C3500cy.b0, Integer.valueOf(c3229bx.hashCode()));
                }
                C2965ay c2965ay = this.f;
                c2965ay.getClass();
                c3500cy = new C3500cy(C7239qv1.e(c2965ay.b), 14);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3500cy;
    }

    public final void b(C3229bx c3229bx) {
        this.b = true;
        C3229bx c3229bx2 = this.g;
        if (c3229bx2 == null) {
            c3229bx2 = null;
        }
        this.g = c3229bx;
        if (this.a) {
            C8316ux c8316ux = this.c;
            c8316ux.getClass();
            c8316ux.P.execute(new RunnableC6709ox(c8316ux, 1));
            this.b = false;
        }
        if (c3229bx2 != null) {
            c3229bx2.c(new C0098Ay("Camera2CameraControl was updated with new options."));
        }
    }
}
