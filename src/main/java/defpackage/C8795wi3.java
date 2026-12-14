package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: wi3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8795wi3 {
    public final Object a = new Object();
    public final C7416rb b = new C7416rb(11);
    public boolean c;
    public volatile boolean d;
    public Object e;
    public Exception f;

    public final void a(Executor executor, InterfaceC1108Kq1 interfaceC1108Kq1) {
        this.b.A(new V63(executor, interfaceC1108Kq1));
        p();
    }

    public final void b(Executor executor, InterfaceC2467Xs1 interfaceC2467Xs1) {
        this.b.A(new V63(executor, interfaceC2467Xs1));
        p();
    }

    public final void c(Executor executor, InterfaceC3215bt1 interfaceC3215bt1) {
        this.b.A(new V63(executor, interfaceC3215bt1));
        p();
    }

    public final C8795wi3 d(Executor executor, InterfaceC4442gU interfaceC4442gU) {
        C8795wi3 c8795wi3 = new C8795wi3();
        this.b.A(new M23(executor, interfaceC4442gU, c8795wi3, 0));
        p();
        return c8795wi3;
    }

    public final C8795wi3 e(Executor executor, InterfaceC4442gU interfaceC4442gU) {
        C8795wi3 c8795wi3 = new C8795wi3();
        this.b.A(new M23(executor, interfaceC4442gU, c8795wi3, 1));
        p();
        return c8795wi3;
    }

    public final Exception f() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    public final Object g() {
        Object obj;
        synchronized (this.a) {
            try {
                Je3.j("Task is not yet complete", this.c);
                if (this.d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f;
                if (exc != null) {
                    throw new C5258jX1(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public final boolean h() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.c && !this.d && this.f == null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final C8795wi3 j(Executor executor, InterfaceC6944po2 interfaceC6944po2) {
        C8795wi3 c8795wi3 = new C8795wi3();
        this.b.A(new V63(executor, interfaceC6944po2, c8795wi3));
        p();
        return c8795wi3;
    }

    public final void k(Exception exc) {
        Je3.i(exc, "Exception must not be null");
        synchronized (this.a) {
            o();
            this.c = true;
            this.f = exc;
        }
        this.b.B(this);
    }

    public final void l(Object obj) {
        synchronized (this.a) {
            o();
            this.c = true;
            this.e = obj;
        }
        this.b.B(this);
    }

    public final void m() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                this.d = true;
                this.b.B(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean n(Object obj) {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.e = obj;
                this.b.B(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        String strConcat;
        if (this.c) {
            int i = C8411vI.O;
            if (!h()) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excF = f();
            if (excF != null) {
                strConcat = "failure";
            } else if (i()) {
                strConcat = "result ".concat(String.valueOf(g()));
            } else {
                strConcat = this.d ? "cancellation" : "unknown issue";
            }
        }
    }

    public final void p() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    this.b.B(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
