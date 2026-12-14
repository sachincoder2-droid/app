package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class BV1 implements FV1 {
    public static final BV1 a = new BV1();
    public static final C2544Yl2 b;
    public static final C2544Yl2 c;
    public static final C2544Yl2 d;
    public static final C2544Yl2 e;
    public static final C2544Yl2 f;
    public static final C2544Yl2 g;
    public static volatile C5930m21 h;
    public static volatile Context i;
    public static final C3639dU j;
    public static final Handler k;
    public static volatile C1414Np0 l;
    public static volatile String m;
    public static volatile C7393rV1 n;
    public static volatile boolean o;
    public static C2020Tk2 p;

    static {
        C2544Yl2 c2544Yl2A = U63.a(C9001xV1.a);
        b = c2544Yl2A;
        c = c2544Yl2A;
        Boolean bool = Boolean.FALSE;
        C2544Yl2 c2544Yl2A2 = U63.a(bool);
        d = c2544Yl2A2;
        e = c2544Yl2A2;
        C2544Yl2 c2544Yl2A3 = U63.a(bool);
        f = c2544Yl2A3;
        g = c2544Yl2A3;
        j = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        k = new Handler(Looper.getMainLooper());
        m = "";
        n = C7393rV1.c;
    }

    public static boolean a() {
        AbstractC9537zV1 abstractC9537zV1 = (AbstractC9537zV1) b.getValue();
        return (abstractC9537zV1 instanceof C9269yV1) || (abstractC9537zV1 instanceof C7929tV1) || (abstractC9537zV1 instanceof C8733wV1) || (abstractC9537zV1 instanceof C8465vV1);
    }

    public static void i(Context context) {
        try {
            NR1 nr1J = NR1.e0.j(context);
            AbstractC5030if3.f(nr1J.A, null, 0, new BR1(nr1J, null), 3);
        } catch (Throwable unused) {
        }
    }

    public final boolean b() {
        Object nu1;
        Context context = i;
        boolean z = false;
        if (context == null) {
            return false;
        }
        try {
            if (AbstractC2347Wo1.a(new C2555Yo1(context).a)) {
                Lg3.b(context);
                NotificationManager notificationManagerD = Lg3.d(context);
                NotificationChannel notificationChannel = notificationManagerD != null ? notificationManagerD.getNotificationChannel("maya_ring") : null;
                if (notificationChannel == null || notificationChannel.getImportance() != 0) {
                    z = true;
                }
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public final void c(Context context, String str) {
        e(context);
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("RING decline tapped id=".concat(str));
        NR1 nr1J = NR1.e0.j(context);
        AbstractC5030if3.f(nr1J.A, null, 0, new C9521zR1(null, nr1J, str), 3);
    }

    public final boolean d() {
        Object nu1;
        Object nu2;
        try {
            C5930m21 c5930m21 = h;
            if (c5930m21 != null) {
                nu1 = Boolean.valueOf(c5930m21.a.v0 || c5930m21.a.Y3 || c5930m21.a.r0);
            } else {
                nu1 = null;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        if (AbstractC2894ag3.b(nu1, Boolean.TRUE)) {
            return true;
        }
        Context context = i;
        Object systemService = context != null ? context.getSystemService("audio") : null;
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager == null) {
            return false;
        }
        try {
            nu2 = Integer.valueOf(audioManager.getMode());
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = 0;
        }
        int iIntValue = ((Number) nu2).intValue();
        if (iIntValue == 2 || iIntValue == 1) {
            return true;
        }
        return Build.VERSION.SDK_INT >= 30 && iIntValue == 4;
    }

    public final void e(Context context) {
        Context applicationContext = context.getApplicationContext();
        i = applicationContext;
        NR1.e0.j(applicationContext).E = this;
    }

    public final void f(Context context, String str, String str2) {
        e(context);
        File file = AbstractC3806e6.a;
        AbstractC7896tN0.l("RING accept not connected id=", str, " why=", str2);
        NR1 nr1J = NR1.e0.j(context);
        AbstractC5030if3.f(nr1J.A, null, 0, new AR1(nr1J, str, str2, null), 3);
    }

    public final void g(int i2, byte[] bArr) {
        double d2;
        C1414Np0 c1414Np0 = l;
        if (c1414Np0 == null || !c1414Np0.f || bArr.length == 0) {
            return;
        }
        if (8000 > i2 || i2 >= 48001) {
            i2 = 24000;
        }
        B10 b10 = c1414Np0.t;
        A10 a10 = new A10(bArr, i2);
        synchronized (b10.b) {
            try {
                b10.c.h(a10);
                b10.d += a10.a();
                while (true) {
                    d2 = b10.d;
                    if (d2 <= b10.a) {
                        break;
                    }
                    C8791wi c8791wi = b10.c;
                    if (c8791wi.Q <= 1) {
                        break;
                    }
                    b10.d = d2 - ((A10) c8791wi.o()).a();
                    b10.e++;
                }
                if (d2 > b10.f) {
                    b10.f = b10.d;
                }
                b10.b.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        double d2;
        C1414Np0 c1414Np0 = l;
        if (c1414Np0 == null || !c1414Np0.f) {
            return;
        }
        B10 b10 = c1414Np0.t;
        synchronized (b10.b) {
            d2 = b10.d;
            b10.c.clear();
            b10.d = 0.0d;
        }
        c1414Np0.u = true;
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("RING flush queued_ms=" + ((int) d2));
    }

    /* JADX WARN: Code duplicated, block: B:247:0x0636  */
    /* JADX WARN: Code duplicated, block: B:49:0x011b  */
    /* JADX WARN: Code duplicated, block: B:52:0x014b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0155  */
    /* JADX WARN: Code duplicated, block: B:55:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x015d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0160  */
    /* JADX WARN: Code duplicated, block: B:58:0x0163  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:67:0x020b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0219  */
    /* JADX WARN: Code duplicated, block: B:70:0x0221  */
    /* JADX WARN: Code duplicated, block: B:73:0x0249 A[Catch: all -> 0x0252, TryCatch #8 {all -> 0x0252, blocks: (B:71:0x0239, B:73:0x0249), top: B:281:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0254  */
    /* JADX WARN: Code duplicated, block: B:78:0x0257  */
    /* JADX WARN: Code duplicated, block: B:79:0x0258 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x025a  */
    /* JADX WARN: Code duplicated, block: B:81:0x025d  */
    /* JADX WARN: Code duplicated, block: B:87:0x026c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0271  */
    /* JADX WARN: Code duplicated, block: B:91:0x0289  */
    /* JADX WARN: Code duplicated, block: B:93:0x029b  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v10 java.lang.Object, still in use, count: 2, list:
          (r13v10 java.lang.Object) from 0x00f7: PHI (r13 I:??) = (r13v3 java.lang.Object), (r13v10 java.lang.Object) binds: [B:45:0x00f6, B:300:0x00f7] A[DONT_GENERATE, DONT_INLINE]
          (r13v10 java.lang.Object) from 0x00eb: CHECK_CAST (GV1) (r13v10 java.lang.Object)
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
    public final void j(defpackage.C2061Tv r25) {
        /*
            Method dump skipped, instruction units count: 1810
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.BV1.j(Tv):void");
    }
}
