package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.work.Worker;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;

/* JADX INFO: renamed from: la, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC5804la implements Runnable {
    public final /* synthetic */ int O;
    public final Object P;

    public /* synthetic */ RunnableC5804la(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    private final void b() {
        AbstractC2064Tv2 abstractC2064Tv2C;
        long jNanoTime;
        while (true) {
            C2688Zv2 c2688Zv2 = (C2688Zv2) this.P;
            synchronized (c2688Zv2) {
                abstractC2064Tv2C = c2688Zv2.c();
            }
            if (abstractC2064Tv2C == null) {
                return;
            }
            C2584Yv2 c2584Yv2 = abstractC2064Tv2C.c;
            C2688Zv2 c2688Zv3 = (C2688Zv2) this.P;
            boolean zIsLoggable = C2688Zv2.i.isLoggable(Level.FINE);
            if (zIsLoggable) {
                c2584Yv2.a.a.getClass();
                jNanoTime = System.nanoTime();
                I83.b(abstractC2064Tv2C, c2584Yv2, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                C2688Zv2.a(c2688Zv3, abstractC2064Tv2C);
                if (zIsLoggable) {
                    c2584Yv2.a.a.getClass();
                    I83.b(abstractC2064Tv2C, c2584Yv2, "finished run in ".concat(I83.d(System.nanoTime() - jNanoTime)));
                }
            } catch (Throwable th) {
                try {
                    ((ThreadPoolExecutor) c2688Zv3.a.P).execute(this);
                    throw th;
                } catch (Throwable th2) {
                    if (zIsLoggable) {
                        c2584Yv2.a.a.getClass();
                        I83.b(abstractC2064Tv2C, c2584Yv2, "failed a run in ".concat(I83.d(System.nanoTime() - jNanoTime)));
                    }
                    throw th2;
                }
            }
        }
    }

    private final void c() {
        C6303nQ2 c6303nQ2 = (C6303nQ2) this.P;
        synchronized (c6303nQ2.a) {
            try {
                if (c6303nQ2.b()) {
                    String.valueOf(c6303nQ2.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **");
                    c6303nQ2.d();
                    if (c6303nQ2.b()) {
                        c6303nQ2.c = 1;
                        c6303nQ2.e();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C8893x52 a() {
        DD0 dd0 = (DD0) this.P;
        C8893x52 c8893x52 = new C8893x52();
        Cursor cursorN = dd0.a.n(new C7957tc("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null);
        while (cursorN.moveToNext()) {
            try {
                c8893x52.add(Integer.valueOf(cursorN.getInt(0)));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(cursorN, th);
                    throw th2;
                }
            }
        }
        AbstractC8254uh3.a(cursorN, null);
        C8893x52 c8893x52A = B52.a(c8893x52);
        if (!c8893x52A.O.isEmpty()) {
            if (((DD0) this.P).g == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            C9323yh0 c9323yh0 = ((DD0) this.P).g;
            if (c9323yh0 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            c9323yh0.d();
        }
        return c8893x52A;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r1 == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0050, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0051, code lost:
    
        r4.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        r4.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.P     // Catch: java.lang.Throwable -> L55
            e52 r2 = (defpackage.ExecutorC3804e52) r2     // Catch: java.lang.Throwable -> L55
            java.util.ArrayDeque r2 = r2.O     // Catch: java.lang.Throwable -> L55
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L55
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.P     // Catch: java.lang.Throwable -> L20
            e52 r0 = (defpackage.ExecutorC3804e52) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.R     // Catch: java.lang.Throwable -> L20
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
            goto L5b
        L22:
            long r6 = r0.S     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.S = r6     // Catch: java.lang.Throwable -> L20
            r0.R = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.P     // Catch: java.lang.Throwable -> L20
            e52 r4 = (defpackage.ExecutorC3804e52) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.O     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L4b
            java.lang.Object r0 = r10.P     // Catch: java.lang.Throwable -> L20
            e52 r0 = (defpackage.ExecutorC3804e52) r0     // Catch: java.lang.Throwable -> L20
            r0.R = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L4a
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L4a:
            return
        L4b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L55
            r1 = r1 | r2
            r4.run()     // Catch: java.lang.Throwable -> L55 java.lang.RuntimeException -> L57
            goto L2
        L55:
            r0 = move-exception
            goto L5d
        L57:
            r4.toString()     // Catch: java.lang.Throwable -> L55
            goto L2
        L5b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L55
        L5d:
            if (r1 == 0) goto L66
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L66:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.RunnableC5804la.d():void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set setA;
        Object obj;
        C8339v2 c8339v2;
        switch (this.O) {
            case 0:
                C6608oa c6608oa = (C6608oa) this.P;
                c6608oa.removeCallbacks(this);
                MotionEvent motionEvent = c6608oa.b1;
                if (motionEvent != null) {
                    boolean z = motionEvent.getToolType(0) == 3;
                    int actionMasked = motionEvent.getActionMasked();
                    if (z) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i = 7;
                    if (actionMasked != 7 && actionMasked != 9) {
                        i = 2;
                    }
                    C6608oa c6608oa2 = (C6608oa) this.P;
                    c6608oa2.E(motionEvent, i, c6608oa2.c1, false);
                    return;
                }
                return;
            case 1:
                ViewOnTouchListenerC6829pO0 viewOnTouchListenerC6829pO0 = (ViewOnTouchListenerC6829pO0) this.P;
                if (viewOnTouchListenerC6829pO0.c0) {
                    boolean z2 = viewOnTouchListenerC6829pO0.a0;
                    C5589kl c5589kl = viewOnTouchListenerC6829pO0.O;
                    if (z2) {
                        viewOnTouchListenerC6829pO0.a0 = false;
                        c5589kl.getClass();
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        c5589kl.e = jCurrentAnimationTimeMillis;
                        c5589kl.g = -1L;
                        c5589kl.f = jCurrentAnimationTimeMillis;
                        c5589kl.h = 0.5f;
                    }
                    if ((c5589kl.g > 0 && AnimationUtils.currentAnimationTimeMillis() > c5589kl.g + ((long) c5589kl.i)) || !viewOnTouchListenerC6829pO0.e()) {
                        viewOnTouchListenerC6829pO0.c0 = false;
                        return;
                    }
                    boolean z3 = viewOnTouchListenerC6829pO0.b0;
                    View view = viewOnTouchListenerC6829pO0.Q;
                    if (z3) {
                        viewOnTouchListenerC6829pO0.b0 = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        view.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (c5589kl.f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = c5589kl.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - c5589kl.f;
                    c5589kl.f = jCurrentAnimationTimeMillis2;
                    viewOnTouchListenerC6829pO0.e0.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * c5589kl.d));
                    Field field = EL2.a;
                    view.postOnAnimation(this);
                    return;
                }
                return;
            case 2:
                PZ pz = (PZ) this.P;
                OZ oz = pz.S;
                pz.getClass();
                oz.onDismiss(null);
                return;
            case 3:
                A30 a30 = (A30) this.P;
                a30.c0 = null;
                a30.drawableStateChanged();
                return;
            case 4:
                ((C7398rW2) this.P).r();
                throw null;
            case 5:
                ((InterfaceFutureC7364rO0) this.P).cancel(true);
                return;
            case 6:
                C7398rW2 c7398rW2 = (C7398rW2) this.P;
                if (((RunnableScheduledFutureC7749sp0) c7398rW2.R).O.getAndSet(null) != null) {
                    ((Handler) c7398rW2.P).removeCallbacks((RunnableScheduledFutureC7749sp0) c7398rW2.R);
                    return;
                }
                return;
            case 7:
                ReentrantReadWriteLock.ReadLock lock = ((DD0) this.P).a.h.readLock();
                lock.lock();
                try {
                    try {
                        if (((DD0) this.P).a() && ((DD0) this.P).e.compareAndSet(true, false) && !((DD0) this.P).a.h().m0().C()) {
                            C7715sh0 c7715sh0M0 = ((DD0) this.P).a.h().m0();
                            c7715sh0M0.d();
                            try {
                                setA = a();
                                c7715sh0M0.Q();
                                c7715sh0M0.m();
                                lock.unlock();
                                ((DD0) this.P).getClass();
                                if (true ^ setA.isEmpty()) {
                                    DD0 dd0 = (DD0) this.P;
                                    synchronized (dd0.i) {
                                        Iterator it = dd0.i.iterator();
                                        while (true) {
                                            C9545zX1 c9545zX1 = (C9545zX1) it;
                                            if (c9545zX1.hasNext()) {
                                                ((CD0) ((Map.Entry) c9545zX1.next()).getValue()).a(setA);
                                            }
                                        }
                                    }
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                c7715sh0M0.m();
                                throw th;
                            }
                        }
                        lock.unlock();
                        ((DD0) this.P).getClass();
                        return;
                    } catch (SQLiteException unused) {
                        setA = V50.O;
                    } catch (IllegalStateException unused2) {
                        setA = V50.O;
                    }
                } catch (Throwable th2) {
                    lock.unlock();
                    ((DD0) this.P).getClass();
                    throw th2;
                }
                break;
            case 8:
                C4419gO0 c4419gO0 = (C4419gO0) this.P;
                c4419gO0.P = null;
                c4419gO0.O = null;
                return;
            case 9:
                synchronized (((KO0) this.P).a) {
                    obj = ((KO0) this.P).f;
                    ((KO0) this.P).f = KO0.k;
                    break;
                }
                ((KO0) this.P).h(obj);
                return;
            case 10:
                C0508Ew1 c0508Ew1 = (C0508Ew1) this.P;
                if (c0508Ew1.n) {
                    float fA2 = c0508Ew1.i.a(c0508Ew1.k == EnumC5004ia1.R ? c0508Ew1.m : 0.0f);
                    float f = fA2 >= 0.02f ? fA2 : 0.0f;
                    UK2 uk2 = c0508Ew1.c;
                    uk2.setVoiceLevel(f);
                    C4527gn c4527gn = (C4527gn) MayaForegroundService.P6.O.getValue();
                    C5732lI c5732lI = c0508Ew1.f;
                    if (c4527gn != null) {
                        long j2 = c0508Ew1.g;
                        long j3 = c4527gn.a;
                        if (j3 != j2) {
                            c0508Ew1.g = j3;
                            c5732lI.a(c4527gn.b, c4527gn.c, c4527gn.d);
                        }
                    }
                    EnumC3991en enumC3991enE = c5732lI.e(c0508Ew1.h.a(c0508Ew1.k, c0508Ew1.m), c0508Ew1.l, SystemClock.uptimeMillis());
                    if (enumC3991enE != null) {
                        ConcurrentHashMap concurrentHashMap = AbstractC7740sn.a;
                        File fileC = AbstractC7740sn.c(c0508Ew1.a, c0508Ew1.b, enumC3991enE);
                        if (fileC != null) {
                            uk2.h(enumC3991enE, fileC);
                        }
                    }
                    c0508Ew1.j.postDelayed(this, 40L);
                    return;
                }
                return;
            case 11:
                try {
                    d();
                    return;
                } catch (Error e) {
                    synchronized (((ExecutorC3804e52) this.P).O) {
                        ((ExecutorC3804e52) this.P).R = 1;
                        throw e;
                    }
                }
            case 12:
                b();
                return;
            case TYPE_UINT32_VALUE:
                ActionMenuView actionMenuView = ((Toolbar) this.P).O;
                if (actionMenuView == null || (c8339v2 = actionMenuView.j0) == null) {
                    return;
                }
                c8339v2.k();
                return;
            case TYPE_ENUM_VALUE:
                Worker worker = (Worker) this.P;
                try {
                    worker.S.j(worker.f());
                    return;
                } catch (Throwable th3) {
                    worker.S.k(th3);
                    return;
                }
            case TYPE_SFIXED32_VALUE:
                FW2 fw2 = (FW2) this.P;
                try {
                    AbstractC8436vO0 abstractC8436vO0 = (AbstractC8436vO0) fw2.d0.get();
                    if (abstractC8436vO0 == null) {
                        Ki3 ki3W = Ki3.w();
                        int i2 = FW2.f0;
                        String str = fw2.Q.c;
                        ki3W.getClass();
                    } else {
                        Ki3 ki3W2 = Ki3.w();
                        int i3 = FW2.f0;
                        String str2 = fw2.Q.c;
                        abstractC8436vO0.toString();
                        ki3W2.getClass();
                        fw2.T = abstractC8436vO0;
                    }
                    break;
                } catch (InterruptedException | ExecutionException unused3) {
                    Ki3 ki3W3 = Ki3.w();
                    int i4 = FW2.f0;
                    ki3W3.getClass();
                } catch (CancellationException unused4) {
                    Ki3 ki3W4 = Ki3.w();
                    int i5 = FW2.f0;
                    ki3W4.getClass();
                } finally {
                    fw2.b();
                }
                return;
            case 16:
                ((EY2) this.P).i();
                return;
            case TYPE_SINT32_VALUE:
                InterfaceC2509Yd interfaceC2509Yd = ((EY2) ((C1563Pa1) this.P).P).b;
                interfaceC2509Yd.d(interfaceC2509Yd.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case TYPE_SINT64_VALUE:
                ((OY2) this.P).h.f(new VQ(4));
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                throw null;
            case 20:
                c();
                return;
            case 21:
                ((C2272Vv2) this.P).c(new IOException("TIMEOUT"));
                return;
            default:
                synchronized (((V63) this.P).Q) {
                    try {
                        InterfaceC1004Jq1 interfaceC1004Jq1 = (InterfaceC1004Jq1) ((V63) this.P).R;
                        if (interfaceC1004Jq1 != null) {
                            interfaceC1004Jq1.g();
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
        }
    }

    public RunnableC5804la(BY2 by2, C5062in c5062in) {
        this.O = 19;
        this.P = c5062in;
    }

    public RunnableC5804la(FW2 fw2, String str) {
        this.O = 15;
        this.P = fw2;
    }
}
