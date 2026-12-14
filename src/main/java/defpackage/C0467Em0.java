package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.a;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: Em0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0467Em0 implements Handler.Callback {
    public static final Status o = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status p = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object q = new Object();
    public static C0467Em0 r;
    public long a;
    public boolean b;
    public C5636kw2 c;
    public C3929eZ2 d;
    public final Context e;
    public final C0051Am0 f;
    public final YJ1 g;
    public final AtomicInteger h;
    public final AtomicInteger i;
    public final ConcurrentHashMap j;
    public final C0346Di k;
    public final C0346Di l;
    public final HandlerC5267jZ2 m;
    public volatile boolean n;

    public C0467Em0(Context context, Looper looper) {
        C0051Am0 c0051Am0 = C0051Am0.d;
        this.a = 10000L;
        this.b = false;
        this.h = new AtomicInteger(1);
        this.i = new AtomicInteger(0);
        this.j = new ConcurrentHashMap(5, 0.75f, 1);
        this.k = new C0346Di(0);
        this.l = new C0346Di(0);
        this.n = true;
        this.e = context;
        HandlerC5267jZ2 handlerC5267jZ2 = new HandlerC5267jZ2(looper, this);
        Looper.getMainLooper();
        this.m = handlerC5267jZ2;
        this.f = c0051Am0;
        this.g = new YJ1(21);
        PackageManager packageManager = context.getPackageManager();
        if (AbstractC3518d13.e == null) {
            AbstractC3518d13.e = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (AbstractC3518d13.e.booleanValue()) {
            this.n = false;
        }
        handlerC5267jZ2.sendMessage(handlerC5267jZ2.obtainMessage(6));
    }

    public static Status c(C9307ye c9307ye, VQ vq) {
        return new Status(17, AbstractC1258Mc0.j("API: ", (String) c9307ye.b.Q, " is not available on this device. Connection failed with: ", String.valueOf(vq)), vq.Q, vq);
    }

    public static C0467Em0 f(Context context) {
        C0467Em0 c0467Em0;
        HandlerThread handlerThread;
        synchronized (q) {
            if (r == null) {
                synchronized (C6910pg3.h) {
                    try {
                        handlerThread = C6910pg3.j;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            C6910pg3.j = handlerThread2;
                            handlerThread2.start();
                            handlerThread = C6910pg3.j;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = C0051Am0.c;
                r = new C0467Em0(applicationContext, looper);
            }
            c0467Em0 = r;
        }
        return c0467Em0;
    }

    public final boolean a() {
        if (this.b) {
            return false;
        }
        MW1 mw1 = (MW1) LW1.B().P;
        if (mw1 != null && !mw1.P) {
            return false;
        }
        int i = ((SparseIntArray) this.g.P).get(203400000, -1);
        return i == -1 || i == 0;
    }

    public final boolean b(VQ vq, int i) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        C0051Am0 c0051Am0 = this.f;
        Context context = this.e;
        c0051Am0.getClass();
        synchronized (RB0.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = RB0.a;
            if (context2 == null || (bool = RB0.b) == null || context2 != applicationContext) {
                RB0.b = null;
                boolean zIsInstantApp = applicationContext.getPackageManager().isInstantApp();
                RB0.b = Boolean.valueOf(zIsInstantApp);
                RB0.a = applicationContext;
                zBooleanValue = zIsInstantApp;
            } else {
                zBooleanValue = bool.booleanValue();
            }
        }
        if (zBooleanValue) {
            return false;
        }
        int i2 = vq.P;
        if (i2 == 0 || (activity = vq.Q) == null) {
            Intent intentB = c0051Am0.b(i2, context, null);
            activity = intentB != null ? PendingIntent.getActivity(context, 0, intentB, 201326592) : null;
        }
        if (activity == null) {
            return false;
        }
        int i3 = vq.P;
        int i4 = GoogleApiActivity.P;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", activity);
        intent.putExtra("failing_client_id", i);
        intent.putExtra("notify_manager", true);
        c0051Am0.g(context, i3, PendingIntent.getActivity(context, 0, intent, AbstractC4197fZ2.a | 134217728));
        return true;
    }

    public final EY2 d(AbstractC9613zm0 abstractC9613zm0) {
        ConcurrentHashMap concurrentHashMap = this.j;
        C9307ye c9307ye = abstractC9613zm0.e;
        EY2 ey2 = (EY2) concurrentHashMap.get(c9307ye);
        if (ey2 == null) {
            ey2 = new EY2(this, abstractC9613zm0);
            concurrentHashMap.put(c9307ye, ey2);
        }
        if (ey2.b.l()) {
            this.l.add(c9307ye);
        }
        ey2.n();
        return ey2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    public final void e(C2272Vv2 c2272Vv2, int i, AbstractC9613zm0 abstractC9613zm0) {
        C4636hB1 c4636hB1;
        if (i != 0) {
            C9307ye c9307ye = abstractC9613zm0.e;
            if (a()) {
                MW1 mw1 = (MW1) LW1.B().P;
                boolean z = true;
                if (mw1 != null) {
                    if (mw1.P) {
                        EY2 ey2 = (EY2) this.j.get(c9307ye);
                        if (ey2 != null) {
                            InterfaceC2509Yd interfaceC2509Yd = ey2.b;
                            if (interfaceC2509Yd instanceof a) {
                                a aVar = (a) interfaceC2509Yd;
                                if (aVar.u == null || aVar.f()) {
                                    z = mw1.Q;
                                } else {
                                    C2824aR c2824aRG = C4636hB1.g(ey2, aVar, i);
                                    if (c2824aRG != null) {
                                        ey2.l++;
                                        z = c2824aRG.Q;
                                    }
                                }
                            }
                        } else {
                            z = mw1.Q;
                        }
                    }
                    c4636hB1 = null;
                }
                c4636hB1 = new C4636hB1(this, i, c9307ye, z ? System.currentTimeMillis() : 0L, z ? SystemClock.elapsedRealtime() : 0L);
            } else {
                c4636hB1 = null;
            }
            if (c4636hB1 != null) {
                C8795wi3 c8795wi3 = c2272Vv2.a;
                HandlerC5267jZ2 handlerC5267jZ2 = this.m;
                handlerC5267jZ2.getClass();
                c8795wi3.a(new ExecutorC4353g80(handlerC5267jZ2, 1), c4636hB1);
            }
        }
    }

    public final void g(VQ vq, int i) {
        if (b(vq, i)) {
            return;
        }
        HandlerC5267jZ2 handlerC5267jZ2 = this.m;
        handlerC5267jZ2.sendMessage(handlerC5267jZ2.obtainMessage(5, i, 0, vq));
    }

    /* JADX WARN: Code duplicated, block: B:147:0x030e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0314  */
    /* JADX WARN: Code duplicated, block: B:150:0x033a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0345  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v10 EY2, still in use, count: 2, list:
          (r2v10 EY2) from 0x0306: IGET (r2v10 EY2) A[WRAPPED] EY2.g int
          (r2v10 EY2) from 0x030c: PHI (r2 I:??) = (r2v7 EY2), (r2v10 EY2) binds: [B:145:0x030b, B:196:0x030c] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r13) {
        /*
            Method dump skipped, instruction units count: 1032
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0467Em0.handleMessage(android.os.Message):boolean");
    }
}
