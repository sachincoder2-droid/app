package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class V63 implements InterfaceC7708sf3, InterfaceC3215bt1, InterfaceC2467Xs1, InterfaceC1004Jq1 {
    public final /* synthetic */ int O;
    public final Executor P;
    public final Object Q;
    public final Object R;

    public V63(ExecutorC3510d00 executorC3510d00, InterfaceC1004Jq1 interfaceC1004Jq1) {
        this.O = 0;
        this.Q = new Object();
        this.P = executorC3510d00;
        this.R = interfaceC1004Jq1;
    }

    @Override // defpackage.InterfaceC7708sf3
    public final void a(C8795wi3 c8795wi3) {
        switch (this.O) {
            case 0:
                if (c8795wi3.d) {
                    synchronized (this.Q) {
                        try {
                            if (((InterfaceC1004Jq1) this.R) != null) {
                                this.P.execute(new RunnableC5804la(this, 22));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
            case 1:
                synchronized (this.Q) {
                    try {
                        if (((InterfaceC1108Kq1) this.R) == null) {
                            return;
                        }
                        this.P.execute(new RunnableC2218Vi0((Object) this, (Object) c8795wi3, false, 22));
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                if (c8795wi3.i() || c8795wi3.d) {
                    return;
                }
                synchronized (this.Q) {
                    try {
                        if (((InterfaceC2467Xs1) this.R) != null) {
                            this.P.execute(new RunnableC2218Vi0((Object) this, (Object) c8795wi3, false, 24));
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            case 3:
                if (c8795wi3.i()) {
                    synchronized (this.Q) {
                        try {
                            if (((InterfaceC3215bt1) this.R) != null) {
                                this.P.execute(new RunnableC2218Vi0((Object) this, (Object) c8795wi3, false, 26));
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    return;
                }
                return;
            default:
                this.P.execute(new RunnableC2218Vi0((Object) this, (Object) c8795wi3, false, 28));
                return;
        }
    }

    @Override // defpackage.InterfaceC3215bt1
    public void e(Object obj) {
        ((C8795wi3) this.R).l(obj);
    }

    @Override // defpackage.InterfaceC1004Jq1
    public void g() {
        ((C8795wi3) this.R).m();
    }

    @Override // defpackage.InterfaceC2467Xs1
    public void x(Exception exc) {
        ((C8795wi3) this.R).k(exc);
    }

    public V63(Executor executor, InterfaceC1108Kq1 interfaceC1108Kq1) {
        this.O = 1;
        this.Q = new Object();
        this.P = executor;
        this.R = interfaceC1108Kq1;
    }

    public V63(Executor executor, InterfaceC2467Xs1 interfaceC2467Xs1) {
        this.O = 2;
        this.Q = new Object();
        this.P = executor;
        this.R = interfaceC2467Xs1;
    }

    public V63(Executor executor, InterfaceC3215bt1 interfaceC3215bt1) {
        this.O = 3;
        this.Q = new Object();
        this.P = executor;
        this.R = interfaceC3215bt1;
    }

    public V63(Executor executor, InterfaceC6944po2 interfaceC6944po2, C8795wi3 c8795wi3) {
        this.O = 4;
        this.P = executor;
        this.Q = interfaceC6944po2;
        this.R = c8795wi3;
    }
}
