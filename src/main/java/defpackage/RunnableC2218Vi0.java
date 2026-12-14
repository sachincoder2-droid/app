package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import androidx.work.Worker;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: Vi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2218Vi0 implements Runnable {
    public final /* synthetic */ int O;
    public Object P;
    public final Object Q;

    public /* synthetic */ RunnableC2218Vi0(int i, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    private final void a() {
        C9006xW2 c9006xW2;
        C8693wL1 c8693wL1 = ((C5348jr2) this.Q).O.m;
        String str = (String) this.P;
        synchronized (c8693wL1.k) {
            try {
                FW2 fw2C = c8693wL1.c(str);
                c9006xW2 = fw2C != null ? fw2C.Q : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c9006xW2 == null || !c9006xW2.b()) {
            return;
        }
        synchronized (((C5348jr2) this.Q).Q) {
            ((C5348jr2) this.Q).T.put(Mg3.d(c9006xW2), c9006xW2);
            C5348jr2 c5348jr2 = (C5348jr2) this.Q;
            ((C5348jr2) this.Q).U.put(Mg3.d(c9006xW2), UV2.a(c5348jr2.V, c9006xW2, c5348jr2.P.b, c5348jr2));
        }
    }

    private final void b() {
        Qe3 qe3 = (Qe3) this.P;
        IBinder iBinder = (IBinder) this.Q;
        synchronized (qe3) {
            if (iBinder == null) {
                qe3.a(0, "Null service connection");
                return;
            }
            try {
                qe3.c = new NY(iBinder);
                qe3.a = 2;
                ((ScheduledExecutorService) qe3.f.c).execute(new RunnableC8110u93(qe3, 0));
            } catch (RemoteException e) {
                qe3.a(0, e.getMessage());
            }
        }
    }

    private final void c() {
        synchronized (((V63) this.Q).Q) {
            try {
                InterfaceC2467Xs1 interfaceC2467Xs1 = (InterfaceC2467Xs1) ((V63) this.Q).R;
                if (interfaceC2467Xs1 != null) {
                    Exception excF = ((C8795wi3) this.P).f();
                    Je3.h(excF);
                    interfaceC2467Xs1.x(excF);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void d() {
        Mb3 mb3 = (Mb3) this.P;
        C2272Vv2 c2272Vv2 = (C2272Vv2) this.Q;
        int iDecrementAndGet = mb3.b.decrementAndGet();
        if (iDecrementAndGet < 0) {
            throw new IllegalStateException();
        }
        if (iDecrementAndGet == 0) {
            synchronized (mb3) {
                try {
                    mb3.e.b();
                    Mb3.j = true;
                    C4561gv1 c4561gv1 = new C4561gv1();
                    Tf3 tf3 = mb3.i ? Tf3.TYPE_THICK : Tf3.TYPE_THIN;
                    Ei3 ei3 = mb3.f;
                    c4561gv1.c = tf3;
                    C8890x5 c8890x5 = new C8890x5(19, false);
                    c8890x5.c = I03.a(mb3.d);
                    c4561gv1.d = new C4768hg3(c8890x5);
                    X63.O.execute(new UC(ei3, new C0991Jn0(c4561gv1, 0), Vf3.ON_DEVICE_BARCODE_CLOSE, ei3.c()));
                } catch (Throwable th) {
                    throw th;
                }
            }
            mb3.c.set(false);
        }
        AbstractC4500gg3.O.clear();
        Pg3.a.clear();
        c2272Vv2.b(null);
    }

    private final void e() {
        synchronized (((V63) this.Q).Q) {
            try {
                InterfaceC3215bt1 interfaceC3215bt1 = (InterfaceC3215bt1) ((V63) this.Q).R;
                if (interfaceC3215bt1 != null) {
                    interfaceC3215bt1.e(((C8795wi3) this.P).g());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void f() {
        Qe3 qe3 = (Qe3) this.P;
        int i = ((Sf3) this.Q).a;
        synchronized (qe3) {
            Sf3 sf3 = (Sf3) qe3.e.get(i);
            if (sf3 != null) {
                qe3.e.remove(i);
                sf3.c(new C0098Ay("Timed out waiting for response", null));
                qe3.c();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        if (r1 == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
    
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        ((java.lang.Runnable) r10.P).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0062, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0063, code lost:
    
        defpackage.ExecutorC3537d52.T.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.P), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0080, code lost:
    
        r10.P = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0082, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.Q     // Catch: java.lang.Throwable -> L5e
            d52 r2 = (defpackage.ExecutorC3537d52) r2     // Catch: java.lang.Throwable -> L5e
            java.util.ArrayDeque r2 = r2.P     // Catch: java.lang.Throwable -> L5e
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L5e
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.Q     // Catch: java.lang.Throwable -> L20
            d52 r0 = (defpackage.ExecutorC3537d52) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.Q     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L1f
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L1f:
            return
        L20:
            r0 = move-exception
            goto L83
        L22:
            long r6 = r0.R     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.R = r6     // Catch: java.lang.Throwable -> L20
            r0.Q = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.Q     // Catch: java.lang.Throwable -> L20
            d52 r4 = (defpackage.ExecutorC3537d52) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.P     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            r10.P = r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L4d
            java.lang.Object r0 = r10.Q     // Catch: java.lang.Throwable -> L20
            d52 r0 = (defpackage.ExecutorC3537d52) r0     // Catch: java.lang.Throwable -> L20
            r0.Q = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L4c
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L4c:
            return
        L4d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L5e
            r1 = r1 | r2
            r2 = 0
            java.lang.Object r3 = r10.P     // Catch: java.lang.Throwable -> L60 java.lang.RuntimeException -> L62
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L60 java.lang.RuntimeException -> L62
            r3.run()     // Catch: java.lang.Throwable -> L60 java.lang.RuntimeException -> L62
        L5b:
            r10.P = r2     // Catch: java.lang.Throwable -> L5e
            goto L2
        L5e:
            r0 = move-exception
            goto L85
        L60:
            r0 = move-exception
            goto L80
        L62:
            r3 = move-exception
            java.util.logging.Logger r4 = defpackage.ExecutorC3537d52.T     // Catch: java.lang.Throwable -> L60
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L60
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60
            r6.<init>()     // Catch: java.lang.Throwable -> L60
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch: java.lang.Throwable -> L60
            java.lang.Object r7 = r10.P     // Catch: java.lang.Throwable -> L60
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch: java.lang.Throwable -> L60
            r6.append(r7)     // Catch: java.lang.Throwable -> L60
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L60
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L60
            goto L5b
        L80:
            r10.P = r2     // Catch: java.lang.Throwable -> L5e
            throw r0     // Catch: java.lang.Throwable -> L5e
        L83:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L5e
        L85:
            if (r1 == 0) goto L8e
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L8e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.RunnableC2218Vi0.g():void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC3422cf1 interfaceC3422cf1;
        InterfaceC2062Tv0 interfaceC2062Tv0;
        Set set;
        InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = null;
        InterfaceC2062Tv0 c8259ui3 = null;
        int i = 0;
        try {
            switch (this.O) {
                case 0:
                    InterfaceC1906Si0 interfaceC1906Si0 = (InterfaceC1906Si0) this.Q;
                    try {
                        interfaceC1906Si0.e(Z03.d((Future) this.P));
                        return;
                    } catch (Error e) {
                        e = e;
                        interfaceC1906Si0.p(e);
                        return;
                    } catch (RuntimeException e2) {
                        e = e2;
                        interfaceC1906Si0.p(e);
                        return;
                    } catch (ExecutionException e3) {
                        Throwable cause = e3.getCause();
                        if (cause == null) {
                            interfaceC1906Si0.p(e3);
                            return;
                        } else {
                            interfaceC1906Si0.p(cause);
                            return;
                        }
                    }
                case 1:
                    C8339v2 c8339v2 = (C8339v2) this.Q;
                    MenuC3957ef1 menuC3957ef1 = c8339v2.Q;
                    if (menuC3957ef1 != null && (interfaceC3422cf1 = menuC3957ef1.e) != null) {
                        interfaceC3422cf1.b(menuC3957ef1);
                    }
                    ActionMenuView actionMenuView = c8339v2.U;
                    if (actionMenuView != null && actionMenuView.getWindowToken() != null) {
                        C7535s2 c7535s2 = (C7535s2) this.P;
                        if (c7535s2.b()) {
                            c8339v2.f0 = c7535s2;
                        } else if (c7535s2.f != null) {
                            c7535s2.d(0, 0, false, false);
                            c8339v2.f0 = c7535s2;
                        }
                    }
                    c8339v2.h0 = null;
                    return;
                case 2:
                    Cg3 cg3 = (Cg3) ((C1563Pa1) this.P).P;
                    if (cg3 != null) {
                        cg3.f((Typeface) this.Q);
                        return;
                    }
                    return;
                case 3:
                    try {
                        RunnableC6784pD runnableC6784pD = (RunnableC6784pD) this.Q;
                        Object objE = Z03.e((InterfaceFutureC7364rO0) this.P);
                        C3229bx c3229bx = runnableC6784pD.P;
                        if (c3229bx != null) {
                            c3229bx.b(objE);
                        }
                        break;
                    } catch (CancellationException unused) {
                        ((RunnableC6784pD) this.Q).cancel(false);
                    } catch (ExecutionException e4) {
                        RunnableC6784pD runnableC6784pD2 = (RunnableC6784pD) this.Q;
                        Throwable cause2 = e4.getCause();
                        C3229bx c3229bx2 = runnableC6784pD2.P;
                        if (c3229bx2 != null) {
                            c3229bx2.c(cause2);
                        }
                    }
                    return;
                case 4:
                    Ki3 ki3W = Ki3.w();
                    int i2 = C4190fY.e;
                    C9006xW2 c9006xW2 = (C9006xW2) this.P;
                    String str = c9006xW2.a;
                    ki3W.getClass();
                    ((C4190fY) this.Q).a.c(c9006xW2);
                    return;
                case 5:
                    ((InterfaceC2077Tz) this.P).f((C6946pp0) this.Q);
                    return;
                case 6:
                    while (true) {
                        try {
                            ((Runnable) this.P).run();
                        } catch (Throwable th) {
                            AbstractC6327nW2.d(O50.O, th);
                        }
                        C8968xN0 c8968xN0 = (C8968xN0) this.Q;
                        Runnable runnableV0 = c8968xN0.v0();
                        if (runnableV0 == null) {
                            return;
                        }
                        this.P = runnableV0;
                        i++;
                        if (i >= 16) {
                            QU qu = c8968xN0.P;
                            if (qu.u0()) {
                                qu.s0(c8968xN0, this);
                                return;
                            }
                        }
                        break;
                    }
                    break;
                case 7:
                    ((InterfaceC7379rS) this.P).a(this.Q);
                    return;
                case 8:
                    ((InterfaceC2077Tz) this.Q).f((QU) this.P);
                    return;
                case 9:
                    try {
                        g();
                        return;
                    } catch (Error e5) {
                        synchronized (((ExecutorC3537d52) this.Q).P) {
                            ((ExecutorC3537d52) this.Q).Q = 1;
                            throw e5;
                        }
                    }
                case 10:
                    try {
                        ((Runnable) this.Q).run();
                        synchronized (((ExecutorC4072f52) this.P).S) {
                            ((ExecutorC4072f52) this.P).a();
                            break;
                        }
                        return;
                    } catch (Throwable th2) {
                        synchronized (((ExecutorC4072f52) this.P).S) {
                            ((ExecutorC4072f52) this.P).a();
                            throw th2;
                        }
                    }
                case 11:
                    a();
                    return;
                case 12:
                    YU2.g((View) this.P);
                    ((ValueAnimator) this.Q).start();
                    return;
                case TYPE_UINT32_VALUE:
                    if (((ZV2) this.Q).O.O instanceof Q) {
                        return;
                    }
                    try {
                        C2522Yg0 c2522Yg0 = (C2522Yg0) ((C52) this.P).get();
                        if (c2522Yg0 == null) {
                            throw new IllegalStateException("Worker was marked important (" + ((ZV2) this.Q).Q.c + ") but did not provide ForegroundInfo");
                        }
                        Ki3 ki3W2 = Ki3.w();
                        int i3 = ZV2.U;
                        String str2 = ((ZV2) this.Q).Q.c;
                        ki3W2.getClass();
                        ZV2 zv2 = (ZV2) this.Q;
                        C52 c52 = zv2.O;
                        InterfaceC2896ah0 interfaceC2896ah0 = zv2.S;
                        Context context = zv2.P;
                        UUID uuid = zv2.R.P.a;
                        C3115bW2 c3115bW2 = (C3115bW2) interfaceC2896ah0;
                        c3115bW2.getClass();
                        C52 c53 = new C52();
                        c3115bW2.a.a(new RunnableC2847aW2(c3115bW2, c53, uuid, c2522Yg0, context));
                        c52.l(c53);
                        return;
                    } catch (Throwable th3) {
                        ((ZV2) this.Q).O.k(th3);
                        return;
                    }
                case TYPE_ENUM_VALUE:
                    try {
                        ((Worker) this.Q).getClass();
                        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
                    } catch (Throwable th4) {
                        ((C52) this.P).k(th4);
                        return;
                    }
                case TYPE_SFIXED32_VALUE:
                    if (((FW2) this.Q).d0.O instanceof Q) {
                        return;
                    }
                    try {
                        ((InterfaceFutureC7364rO0) this.P).get();
                        Ki3 ki3W3 = Ki3.w();
                        int i4 = FW2.f0;
                        String str3 = ((FW2) this.Q).Q.c;
                        ki3W3.getClass();
                        FW2 fw2 = (FW2) this.Q;
                        fw2.d0.l(fw2.R.d());
                        return;
                    } catch (Throwable th5) {
                        ((FW2) this.Q).d0.k(th5);
                        return;
                    }
                case 16:
                    QJ qj = (QJ) this.Q;
                    EY2 ey2 = (EY2) ((C0467Em0) qj.T).j.get((C9307ye) qj.Q);
                    if (ey2 == null) {
                        return;
                    }
                    VQ vq = (VQ) this.P;
                    if ((vq.P == 0 ? 1 : 0) == 0) {
                        ey2.p(vq, null);
                        return;
                    }
                    qj.O = true;
                    InterfaceC2509Yd interfaceC2509Yd = (InterfaceC2509Yd) qj.P;
                    if (interfaceC2509Yd.l()) {
                        if (!qj.O || (interfaceC2062Tv0 = (InterfaceC2062Tv0) qj.R) == null) {
                            return;
                        }
                        interfaceC2509Yd.m(interfaceC2062Tv0, (Set) qj.S);
                        return;
                    }
                    try {
                        interfaceC2509Yd.m(null, interfaceC2509Yd.c());
                        return;
                    } catch (SecurityException unused2) {
                        interfaceC2509Yd.d("Failed to get service from broker.");
                        ey2.p(new VQ(10), null);
                        return;
                    }
                case TYPE_SINT32_VALUE:
                    C3662dZ2 c3662dZ2 = (C3662dZ2) this.P;
                    VQ vq2 = c3662dZ2.P;
                    i = vq2.P == 0 ? 1 : 0;
                    OY2 oy2 = (OY2) this.Q;
                    if (i != 0) {
                        C5535kZ2 c5535kZ2 = c3662dZ2.Q;
                        Je3.h(c5535kZ2);
                        VQ vq3 = c5535kZ2.Q;
                        if (vq3.P != 0) {
                            String strValueOf = String.valueOf(vq3);
                            new Exception();
                            "Sign-in succeeded with resolve account failure: ".concat(strValueOf);
                            oy2.h.f(vq3);
                            oy2.g.k();
                            return;
                        }
                        QJ qj2 = oy2.h;
                        IBinder iBinder = c5535kZ2.P;
                        if (iBinder != null) {
                            int i5 = P1.b;
                            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            c8259ui3 = iInterfaceQueryLocalInterface instanceof InterfaceC2062Tv0 ? (InterfaceC2062Tv0) iInterfaceQueryLocalInterface : new C8259ui3(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                        }
                        qj2.getClass();
                        if (c8259ui3 == null || (set = oy2.e) == null) {
                            new Exception();
                            qj2.f(new VQ(4));
                        } else {
                            qj2.R = c8259ui3;
                            qj2.S = set;
                            if (qj2.O) {
                                ((InterfaceC2509Yd) qj2.P).m(c8259ui3, set);
                            }
                        }
                    } else {
                        oy2.h.f(vq2);
                    }
                    oy2.g.k();
                    return;
                case TYPE_SINT64_VALUE:
                    ReferenceQueue referenceQueue = (ReferenceQueue) this.P;
                    while (!((Set) this.Q).isEmpty()) {
                        try {
                            N23 n23 = (N23) referenceQueue.remove();
                            if (n23.a.remove(n23)) {
                                n23.clear();
                                n23.b.run();
                            }
                        } catch (InterruptedException unused3) {
                        }
                    }
                    return;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    if (((C8795wi3) this.P).d) {
                        ((M23) this.Q).R.m();
                        return;
                    }
                    try {
                        ((M23) this.Q).R.l(((M23) this.Q).Q.k((C8795wi3) this.P));
                        return;
                    } catch (C5258jX1 e6) {
                        if (e6.getCause() instanceof Exception) {
                            ((M23) this.Q).R.k((Exception) e6.getCause());
                            return;
                        } else {
                            ((M23) this.Q).R.k(e6);
                            return;
                        }
                    } catch (Exception e7) {
                        ((M23) this.Q).R.k(e7);
                        return;
                    }
                case 20:
                    M23 m23 = (M23) this.Q;
                    try {
                        C8795wi3 c8795wi3 = (C8795wi3) m23.Q.k((C8795wi3) this.P);
                        if (c8795wi3 == null) {
                            m23.x(new NullPointerException("Continuation returned null"));
                            return;
                        }
                        ExecutorC3510d00 executorC3510d00 = AbstractC2376Wv2.b;
                        c8795wi3.c(executorC3510d00, m23);
                        c8795wi3.b(executorC3510d00, m23);
                        c8795wi3.b.A(new V63(executorC3510d00, (InterfaceC1004Jq1) m23));
                        c8795wi3.p();
                        return;
                    } catch (C5258jX1 e8) {
                        if (e8.getCause() instanceof Exception) {
                            m23.R.k((Exception) e8.getCause());
                            return;
                        } else {
                            m23.R.k(e8);
                            return;
                        }
                    } catch (Exception e9) {
                        m23.R.k(e9);
                        return;
                    }
                case 21:
                    Callable callable = (Callable) this.P;
                    C2272Vv2 c2272Vv2 = (C2272Vv2) this.Q;
                    try {
                        c2272Vv2.b(callable.call());
                        return;
                    } catch (C5038ih1 e10) {
                        c2272Vv2.a(e10);
                        return;
                    } catch (Exception e11) {
                        c2272Vv2.a(new C5038ih1("Internal error has occurred when executing ML Kit tasks", e11));
                        return;
                    }
                case 22:
                    synchronized (((V63) this.Q).Q) {
                        try {
                            InterfaceC1108Kq1 interfaceC1108Kq1 = (InterfaceC1108Kq1) ((V63) this.Q).R;
                            if (interfaceC1108Kq1 != null) {
                                interfaceC1108Kq1.m((C8795wi3) this.P);
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                        break;
                    }
                    return;
                case 23:
                    b();
                    return;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    c();
                    return;
                case 25:
                    d();
                    return;
                case 26:
                    e();
                    return;
                case 27:
                    f();
                    return;
                default:
                    V63 v63 = (V63) this.Q;
                    try {
                        C8795wi3 c8795wi3T = ((InterfaceC6944po2) v63.Q).t(((C8795wi3) this.P).g());
                        ExecutorC3510d00 executorC3510d01 = AbstractC2376Wv2.b;
                        c8795wi3T.c(executorC3510d01, v63);
                        c8795wi3T.b(executorC3510d01, v63);
                        c8795wi3T.b.A(new V63(executorC3510d01, (InterfaceC1004Jq1) v63));
                        c8795wi3T.p();
                        return;
                    } catch (C5258jX1 e12) {
                        if (e12.getCause() instanceof Exception) {
                            v63.x((Exception) e12.getCause());
                            return;
                        } else {
                            v63.x(e12);
                            return;
                        }
                    } catch (CancellationException unused4) {
                        v63.g();
                        return;
                    } catch (Exception e13) {
                        v63.x(e13);
                        return;
                    }
            }
        } finally {
            ((RunnableC6784pD) this.Q).U = null;
        }
    }

    public String toString() {
        String str;
        switch (this.O) {
            case 0:
                return RunnableC2218Vi0.class.getSimpleName() + "," + ((InterfaceC1906Si0) this.Q);
            case 9:
                Runnable runnable = (Runnable) this.P;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((ExecutorC3537d52) this.Q).Q;
                if (i == 1) {
                    str = "IDLE";
                } else if (i == 2) {
                    str = "QUEUING";
                } else if (i != 3) {
                    str = i != 4 ? "null" : "RUNNING";
                } else {
                    str = "QUEUED";
                }
                sb.append(str);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ RunnableC2218Vi0(Object obj, Object obj2, boolean z, int i) {
        this.O = i;
        this.Q = obj;
        this.P = obj2;
    }

    public RunnableC2218Vi0(ExecutorC3537d52 executorC3537d52) {
        this.O = 9;
        this.Q = executorC3537d52;
    }

    public RunnableC2218Vi0(View view, C3378cV2 c3378cV2, NY ny, ValueAnimator valueAnimator) {
        this.O = 12;
        this.P = view;
        this.Q = valueAnimator;
    }
}
