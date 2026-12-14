package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: hm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC4794hm2 implements Runnable {
    public static final Object V = new Object();
    public final Executor O;
    public final InterfaceC0064Ap1 P;
    public final AtomicReference R;
    public final AtomicBoolean Q = new AtomicBoolean(true);
    public Object S = V;
    public int T = -1;
    public boolean U = false;

    public RunnableC4794hm2(AtomicReference atomicReference, Executor executor, InterfaceC0064Ap1 interfaceC0064Ap1) {
        this.R = atomicReference;
        this.O = executor;
        this.P = interfaceC0064Ap1;
    }

    public final void a(int i) {
        synchronized (this) {
            try {
                if (this.Q.get()) {
                    if (i <= this.T) {
                        return;
                    }
                    this.T = i;
                    if (this.U) {
                        return;
                    }
                    this.U = true;
                    try {
                        this.O.execute(this);
                    } catch (Throwable unused) {
                        synchronized (this) {
                            this.U = false;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this) {
            try {
                if (!this.Q.get()) {
                    this.U = false;
                    return;
                }
                Object obj = this.R.get();
                int i = this.T;
                while (true) {
                    if (!Objects.equals(this.S, obj)) {
                        this.S = obj;
                        if (obj instanceof AbstractC8004tm) {
                            InterfaceC0064Ap1 interfaceC0064Ap1 = this.P;
                            ((AbstractC8004tm) obj).getClass();
                            interfaceC0064Ap1.a(null);
                        } else {
                            this.P.b(obj);
                        }
                    }
                    synchronized (this) {
                        try {
                            if (i == this.T || !this.Q.get()) {
                                break;
                                break;
                            } else {
                                obj = this.R.get();
                                i = this.T;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                this.U = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
