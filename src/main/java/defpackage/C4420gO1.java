package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: gO1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4420gO1 implements Cloneable {
    public final C4273fq1 O;
    public final LT1 P;
    public final boolean Q;
    public final V20 R;
    public final C8289uq0 S;
    public final C4152fO1 T;
    public final AtomicBoolean U;
    public Object V;
    public C3015b80 W;
    public C5490kO1 X;
    public boolean Y;
    public Z70 Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public volatile boolean d0;
    public volatile Z70 e0;
    public volatile C5490kO1 f0;

    public C4420gO1(C4273fq1 c4273fq1, LT1 lt1, boolean z) {
        this.O = c4273fq1;
        this.P = lt1;
        this.Q = z;
        this.R = (V20) c4273fq1.P.P;
        this.S = (C8289uq0) c4273fq1.S.P;
        C4152fO1 c4152fO1 = new C4152fO1(this);
        c4152fO1.g(c4273fq1.k0, TimeUnit.MILLISECONDS);
        this.T = c4152fO1;
        this.U = new AtomicBoolean();
        this.c0 = true;
    }

    public static final String a(C4420gO1 c4420gO1) {
        StringBuilder sb = new StringBuilder();
        sb.append(c4420gO1.d0 ? "canceled " : "");
        sb.append(c4420gO1.Q ? "web socket" : "call");
        sb.append(" to ");
        sb.append(c4420gO1.P.a.f());
        return sb.toString();
    }

    public final void b(C5490kO1 c5490kO1) {
        byte[] bArr = AbstractC5471kJ2.a;
        if (this.X != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.X = c5490kO1;
        c5490kO1.p.add(new C3884eO1(this, this.V));
    }

    public final IOException c(IOException iOException) {
        IOException interruptedIOException;
        Socket socketK;
        byte[] bArr = AbstractC5471kJ2.a;
        C5490kO1 c5490kO1 = this.X;
        if (c5490kO1 != null) {
            synchronized (c5490kO1) {
                socketK = k();
            }
            if (this.X == null) {
                if (socketK != null) {
                    AbstractC5471kJ2.e(socketK);
                }
                this.S.getClass();
            } else if (socketK != null) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        if (!this.Y && this.T.j()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            this.S.getClass();
        } else {
            this.S.getClass();
        }
        return interruptedIOException;
    }

    public final Object clone() {
        return new C4420gO1(this.O, this.P, this.Q);
    }

    public final void d() {
        Socket socket;
        if (this.d0) {
            return;
        }
        this.d0 = true;
        Z70 z70 = this.e0;
        if (z70 != null) {
            ((InterfaceC2747a80) z70.g).cancel();
        }
        C5490kO1 c5490kO1 = this.f0;
        if (c5490kO1 != null && (socket = c5490kO1.c) != null) {
            AbstractC5471kJ2.e(socket);
        }
        this.S.getClass();
    }

    public final void e(InterfaceC2585Yw interfaceC2585Yw) {
        RunnableC3617dO1 runnableC3617dO1;
        if (!this.U.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        ZE1 ze1 = ZE1.a;
        this.V = ZE1.a.g();
        this.S.getClass();
        C0734Hb c0734Hb = this.O.O;
        RunnableC3617dO1 runnableC3617dO2 = new RunnableC3617dO1(this, interfaceC2585Yw);
        synchronized (c0734Hb) {
            ((ArrayDeque) c0734Hb.c).add(runnableC3617dO2);
            if (!this.Q) {
                String str = this.P.a.d;
                Iterator it = ((ArrayDeque) c0734Hb.d).iterator();
                do {
                    if (!it.hasNext()) {
                        Iterator it2 = ((ArrayDeque) c0734Hb.c).iterator();
                        do {
                            if (!it2.hasNext()) {
                                runnableC3617dO1 = null;
                                break;
                            }
                            runnableC3617dO1 = (RunnableC3617dO1) it2.next();
                        } while (!AbstractC2894ag3.b(runnableC3617dO1.Q.P.a.d, str));
                    } else {
                        runnableC3617dO1 = (RunnableC3617dO1) it.next();
                    }
                } while (!AbstractC2894ag3.b(runnableC3617dO1.Q.P.a.d, str));
                if (runnableC3617dO1 != null) {
                    runnableC3617dO2.P = runnableC3617dO1.P;
                }
            }
        }
        c0734Hb.f();
    }

    public final GU1 f() {
        if (!this.U.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        this.T.i();
        ZE1 ze1 = ZE1.a;
        this.V = ZE1.a.g();
        this.S.getClass();
        try {
            C0734Hb c0734Hb = this.O.O;
            synchronized (c0734Hb) {
                ((ArrayDeque) c0734Hb.e).add(this);
            }
            GU1 gu1H = h();
            C0734Hb c0734Hb2 = this.O.O;
            c0734Hb2.a((ArrayDeque) c0734Hb2.e, this);
            return gu1H;
        } catch (Throwable th) {
            C0734Hb c0734Hb3 = this.O.O;
            c0734Hb3.a((ArrayDeque) c0734Hb3.e, this);
            throw th;
        }
    }

    public final void g(boolean z) {
        Z70 z70;
        synchronized (this) {
            if (!this.c0) {
                throw new IllegalStateException("released".toString());
            }
        }
        if (z && (z70 = this.e0) != null) {
            ((InterfaceC2747a80) z70.g).cancel();
            ((C4420gO1) z70.d).i(z70, true, true, null);
        }
        this.Z = null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0088  */
    public final GU1 h() throws Throwable {
        ArrayList arrayList = new ArrayList();
        AbstractC8159uM.u(this.O.Q, arrayList);
        arrayList.add(new C0074As(this.O, 1));
        arrayList.add(new C0074As(this.O.X, 0));
        this.O.getClass();
        arrayList.add(new C2473Xu(0));
        arrayList.add(C2473Xu.b);
        if (!this.Q) {
            AbstractC8159uM.u(this.O.R, arrayList);
        }
        arrayList.add(new C6973pw(this.Q));
        LT1 lt1 = this.P;
        C4273fq1 c4273fq1 = this.O;
        boolean z = false;
        try {
            GU1 gu1F = new C9488zJ0(this, arrayList, 0, null, lt1, c4273fq1.l0, c4273fq1.m0, c4273fq1.n0).f(lt1);
            if (this.d0) {
                AbstractC5471kJ2.d(gu1F);
                throw new IOException("Canceled");
            }
            j(null);
            return gu1F;
        } catch (IOException e) {
            try {
                throw j(e);
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    j(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z) {
                j(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x001d A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:8:0x000e, B:17:0x001d, B:19:0x0021, B:20:0x0023, B:22:0x0027, B:27:0x0030, B:29:0x0034, B:14:0x0017), top: B:53:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0021 A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:8:0x000e, B:17:0x001d, B:19:0x0021, B:20:0x0023, B:22:0x0027, B:27:0x0030, B:29:0x0034, B:14:0x0017), top: B:53:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:25:0x002d  */
    public final IOException i(Z70 z70, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        if (!z70.equals(this.e0)) {
            return iOException;
        }
        synchronized (this) {
            z3 = false;
            if (z) {
                try {
                    if (this.a0) {
                        if (z) {
                            this.a0 = false;
                        }
                        if (z2) {
                            this.b0 = false;
                        }
                        z5 = this.a0;
                        if (z5) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (!z5) {
                            z3 = true;
                        }
                        z4 = z3;
                        z3 = z6;
                    } else if (z2 || !this.b0) {
                        z4 = false;
                    } else {
                        if (z) {
                            this.a0 = false;
                        }
                        if (z2) {
                            this.b0 = false;
                        }
                        z5 = this.a0;
                        if (z5 || this.b0) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (!z5 && !this.b0 && !this.c0) {
                            z3 = true;
                        }
                        z4 = z3;
                        z3 = z6;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (z2) {
                }
                z4 = false;
            }
        }
        if (z3) {
            this.e0 = null;
            C5490kO1 c5490kO1 = this.X;
            if (c5490kO1 != null) {
                synchronized (c5490kO1) {
                    c5490kO1.m++;
                }
            }
        }
        return z4 ? c(iOException) : iOException;
    }

    public final IOException j(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.c0) {
                this.c0 = false;
                if (!this.a0 && !this.b0) {
                    z = true;
                }
            }
        }
        return z ? c(iOException) : iOException;
    }

    public final Socket k() {
        C5490kO1 c5490kO1 = this.X;
        byte[] bArr = AbstractC5471kJ2.a;
        ArrayList arrayList = c5490kO1.p;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (AbstractC2894ag3.b(((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            throw new IllegalStateException("Check failed.".toString());
        }
        arrayList.remove(i);
        this.X = null;
        if (arrayList.isEmpty()) {
            c5490kO1.q = System.nanoTime();
            V20 v20 = this.R;
            v20.getClass();
            byte[] bArr2 = AbstractC5471kJ2.a;
            boolean z = c5490kO1.j;
            C2584Yv2 c2584Yv2 = (C2584Yv2) v20.c;
            if (z || v20.a == 0) {
                c5490kO1.j = true;
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) v20.e;
                concurrentLinkedQueue.remove(c5490kO1);
                if (concurrentLinkedQueue.isEmpty()) {
                    c2584Yv2.a();
                }
                return c5490kO1.d;
            }
            c2584Yv2.c((C2154Us0) v20.d, 0L);
        }
        return null;
    }
}
