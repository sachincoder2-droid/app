package com.google.firebase.messaging;

import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessaging;
import defpackage.AW2;
import defpackage.AbstractC4341g53;
import defpackage.AbstractC4495gf3;
import defpackage.C0242Ci;
import defpackage.C0677Gm2;
import defpackage.C1445Nx;
import defpackage.C1678Qd0;
import defpackage.C2614Zd0;
import defpackage.C2881ae0;
import defpackage.C3920eX1;
import defpackage.C4561gv1;
import defpackage.C6385nj;
import defpackage.C7690sc0;
import defpackage.C8097u70;
import defpackage.C8379vA;
import defpackage.C8795wi3;
import defpackage.ExecutorC3510d00;
import defpackage.GN;
import defpackage.InterfaceC2198Vd0;
import defpackage.InterfaceC5427k9;
import defpackage.InterfaceC6408no2;
import defpackage.Je3;
import defpackage.Ki3;
import defpackage.LM1;
import defpackage.RunnableC1940Sq2;
import defpackage.Sf3;
import defpackage.ThreadFactoryC0256Cl1;
import defpackage.W83;
import defpackage.XC2;
import defpackage.Xh3;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseMessaging {
    public static C8097u70 k;
    public static ScheduledThreadPoolExecutor m;
    public final C1678Qd0 a;
    public final Context b;
    public final C4561gv1 c;
    public final AW2 d;
    public final C2881ae0 e;
    public final Executor f;
    public final Executor g;
    public final C6385nj h;
    public boolean i;
    public static final long j = TimeUnit.HOURS.toSeconds(8);
    public static LM1 l = new GN(5);

    public FirebaseMessaging(C1678Qd0 c1678Qd0, LM1 lm1, LM1 lm2, InterfaceC2198Vd0 interfaceC2198Vd0, LM1 lm3, InterfaceC6408no2 interfaceC6408no2) {
        final int i = 1;
        final int i2 = 0;
        c1678Qd0.a();
        Context context = c1678Qd0.a;
        final C6385nj c6385nj = new C6385nj();
        c6385nj.P = 0;
        c6385nj.R = context;
        c1678Qd0.a();
        C3920eX1 c3920eX1 = new C3920eX1(c1678Qd0.a);
        final C4561gv1 c4561gv1 = new C4561gv1();
        c4561gv1.a = c1678Qd0;
        c4561gv1.b = c6385nj;
        c4561gv1.c = c3920eX1;
        c4561gv1.d = lm1;
        c4561gv1.e = lm2;
        c4561gv1.f = interfaceC2198Vd0;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC0256Cl1("Firebase-Messaging-Task"));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC0256Cl1("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0256Cl1("Firebase-Messaging-File-Io"));
        this.i = false;
        l = lm3;
        this.a = c1678Qd0;
        this.e = new C2881ae0(this, interfaceC6408no2);
        c1678Qd0.a();
        final Context context2 = c1678Qd0.a;
        this.b = context2;
        C7690sc0 c7690sc0 = new C7690sc0();
        this.h = c6385nj;
        this.c = c4561gv1;
        this.d = new AW2(executorServiceNewSingleThreadExecutor);
        this.f = scheduledThreadPoolExecutor;
        this.g = threadPoolExecutor;
        c1678Qd0.a();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(c7690sc0);
        } else {
            Objects.toString(context);
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: Yd0
            public final /* synthetic */ FirebaseMessaging P;

            {
                this.P = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C8795wi3 c8795wi3J;
                int i3;
                switch (i2) {
                    case 0:
                        FirebaseMessaging firebaseMessaging = this.P;
                        if (firebaseMessaging.e.h() && firebaseMessaging.h(firebaseMessaging.d())) {
                            synchronized (firebaseMessaging) {
                                if (!firebaseMessaging.i) {
                                    firebaseMessaging.g(0L);
                                }
                                break;
                            }
                            return;
                        }
                        return;
                    default:
                        FirebaseMessaging firebaseMessaging2 = this.P;
                        final Context context3 = firebaseMessaging2.b;
                        AbstractC4495gf3.c(context3);
                        final boolean zF = firebaseMessaging2.f();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences sharedPreferencesC = AbstractC4763hf3.c(context3);
                            if (!sharedPreferencesC.contains("proxy_retention") || sharedPreferencesC.getBoolean("proxy_retention", false) != zF) {
                                C3920eX1 c3920eX2 = (C3920eX1) firebaseMessaging2.c.c;
                                if (c3920eX2.c.l() >= 241100000) {
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("proxy_retention", zF);
                                    Xh3 xh3D = Xh3.d(c3920eX2.b);
                                    synchronized (xh3D) {
                                        i3 = xh3D.a;
                                        xh3D.a = i3 + 1;
                                    }
                                    c8795wi3J = xh3D.e(new Sf3(i3, 4, bundle, 0));
                                } else {
                                    c8795wi3J = W83.j(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                c8795wi3J.c(new ExecutorC6112mi(1), new InterfaceC3215bt1() { // from class: OM1
                                    @Override // defpackage.InterfaceC3215bt1
                                    public final void e(Object obj) {
                                        SharedPreferences.Editor editorEdit = AbstractC4763hf3.c(context3).edit();
                                        editorEdit.putBoolean("proxy_retention", zF);
                                        editorEdit.apply();
                                    }
                                });
                            }
                        }
                        if (firebaseMessaging2.f()) {
                            firebaseMessaging2.e();
                            return;
                        }
                        return;
                }
            }
        });
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC0256Cl1("Firebase-Messaging-Topics-Io"));
        int i3 = XC2.j;
        W83.f(scheduledThreadPoolExecutor2, new Callable() { // from class: WC2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                VC2 vc2;
                Context context3 = context2;
                ScheduledExecutorService scheduledExecutorService = scheduledThreadPoolExecutor2;
                FirebaseMessaging firebaseMessaging = this;
                C6385nj c6385nj2 = c6385nj;
                C4561gv1 c4561gv2 = c4561gv1;
                synchronized (VC2.class) {
                    try {
                        WeakReference weakReference = VC2.b;
                        vc2 = weakReference != null ? (VC2) weakReference.get() : null;
                        if (vc2 == null) {
                            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.google.android.gms.appid", 0);
                            VC2 vc3 = new VC2();
                            synchronized (vc3) {
                                vc3.a = C8890x5.p(sharedPreferences, (ScheduledThreadPoolExecutor) scheduledExecutorService);
                            }
                            VC2.b = new WeakReference(vc3);
                            vc2 = vc3;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new XC2(firebaseMessaging, c6385nj2, vc2, c4561gv2, context3, (ScheduledThreadPoolExecutor) scheduledExecutorService);
            }
        }).c(scheduledThreadPoolExecutor, new C2614Zd0(this, i2));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: Yd0
            public final /* synthetic */ FirebaseMessaging P;

            {
                this.P = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C8795wi3 c8795wi3J;
                int i4;
                switch (i) {
                    case 0:
                        FirebaseMessaging firebaseMessaging = this.P;
                        if (firebaseMessaging.e.h() && firebaseMessaging.h(firebaseMessaging.d())) {
                            synchronized (firebaseMessaging) {
                                if (!firebaseMessaging.i) {
                                    firebaseMessaging.g(0L);
                                }
                                break;
                            }
                            return;
                        }
                        return;
                    default:
                        FirebaseMessaging firebaseMessaging2 = this.P;
                        final Context context3 = firebaseMessaging2.b;
                        AbstractC4495gf3.c(context3);
                        final boolean zF = firebaseMessaging2.f();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences sharedPreferencesC = AbstractC4763hf3.c(context3);
                            if (!sharedPreferencesC.contains("proxy_retention") || sharedPreferencesC.getBoolean("proxy_retention", false) != zF) {
                                C3920eX1 c3920eX2 = (C3920eX1) firebaseMessaging2.c.c;
                                if (c3920eX2.c.l() >= 241100000) {
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("proxy_retention", zF);
                                    Xh3 xh3D = Xh3.d(c3920eX2.b);
                                    synchronized (xh3D) {
                                        i4 = xh3D.a;
                                        xh3D.a = i4 + 1;
                                    }
                                    c8795wi3J = xh3D.e(new Sf3(i4, 4, bundle, 0));
                                } else {
                                    c8795wi3J = W83.j(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                c8795wi3J.c(new ExecutorC6112mi(1), new InterfaceC3215bt1() { // from class: OM1
                                    @Override // defpackage.InterfaceC3215bt1
                                    public final void e(Object obj) {
                                        SharedPreferences.Editor editorEdit = AbstractC4763hf3.c(context3).edit();
                                        editorEdit.putBoolean("proxy_retention", zF);
                                        editorEdit.apply();
                                    }
                                });
                            }
                        }
                        if (firebaseMessaging2.f()) {
                            firebaseMessaging2.e();
                            return;
                        }
                        return;
                }
            }
        });
    }

    public static void b(long j2, Runnable runnable) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (m == null) {
                    m = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC0256Cl1("TAG"));
                }
                m.schedule(runnable, j2, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized C8097u70 c(Context context) {
        try {
            if (k == null) {
                k = new C8097u70(context, 2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return k;
    }

    public static synchronized FirebaseMessaging getInstance(C1678Qd0 c1678Qd0) {
        FirebaseMessaging firebaseMessaging;
        c1678Qd0.a();
        firebaseMessaging = (FirebaseMessaging) c1678Qd0.d.b(FirebaseMessaging.class);
        Je3.i(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public final String a() {
        C8795wi3 c8795wi3E;
        C0677Gm2 c0677Gm2D = d();
        if (!h(c0677Gm2D)) {
            return c0677Gm2D.a;
        }
        String strD = C6385nj.d(this.a);
        AW2 aw2 = this.d;
        synchronized (aw2) {
            c8795wi3E = (C8795wi3) ((C0242Ci) aw2.Q).get(strD);
            if (c8795wi3E == null) {
                C4561gv1 c4561gv1 = this.c;
                c8795wi3E = c4561gv1.k(c4561gv1.u(C6385nj.d((C1678Qd0) c4561gv1.a), "*", new Bundle())).j(this.g, new C8379vA(this, strD, c0677Gm2D, 3)).e((Executor) aw2.P, new C1445Nx(8, aw2, strD));
                ((C0242Ci) aw2.Q).put(strD, c8795wi3E);
            }
        }
        try {
            return (String) W83.d(c8795wi3E);
        } catch (InterruptedException | ExecutionException e) {
            throw new IOException(e);
        }
    }

    public final C0677Gm2 d() {
        C0677Gm2 c0677Gm2A;
        C8097u70 c8097u70C = c(this.b);
        C1678Qd0 c1678Qd0 = this.a;
        c1678Qd0.a();
        String strC = "[DEFAULT]".equals(c1678Qd0.b) ? "" : c1678Qd0.c();
        String strD = C6385nj.d(this.a);
        synchronized (c8097u70C) {
            c0677Gm2A = C0677Gm2.a(c8097u70C.a.getString(strC + "|T|" + strD + "|*", null));
        }
        return c0677Gm2A;
    }

    public final void e() {
        C8795wi3 c8795wi3J;
        int i;
        C3920eX1 c3920eX1 = (C3920eX1) this.c.c;
        if (c3920eX1.c.l() >= 241100000) {
            Xh3 xh3D = Xh3.d(c3920eX1.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (xh3D) {
                i = xh3D.a;
                xh3D.a = i + 1;
            }
            c8795wi3J = xh3D.e(new Sf3(i, 5, bundle, 1)).d(ExecutorC3510d00.R, Ki3.h0);
        } else {
            c8795wi3J = W83.j(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        c8795wi3J.c(this.f, new C2614Zd0(this, 1));
    }

    public final boolean f() {
        Context context = this.b;
        AbstractC4495gf3.c(context);
        if (!(Build.VERSION.SDK_INT >= 29)) {
            return false;
        }
        if (!(Binder.getCallingUid() == context.getApplicationInfo().uid)) {
            context.getPackageName();
            return false;
        }
        if (!"com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
            return false;
        }
        C1678Qd0 c1678Qd0 = this.a;
        c1678Qd0.a();
        if (c1678Qd0.d.b(InterfaceC5427k9.class) != null) {
            return true;
        }
        return AbstractC4341g53.a() && l != null;
    }

    public final synchronized void g(long j2) {
        b(j2, new RunnableC1940Sq2(this, Math.min(Math.max(30L, 2 * j2), j)));
        this.i = true;
    }

    public final boolean h(C0677Gm2 c0677Gm2) {
        if (c0677Gm2 != null) {
            String strC = this.h.c();
            if (System.currentTimeMillis() <= c0677Gm2.c + C0677Gm2.d && strC.equals(c0677Gm2.b)) {
                return false;
            }
        }
        return true;
    }
}
