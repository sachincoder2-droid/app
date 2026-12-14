package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: Nh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1381Nh implements InterfaceC0234Cg {
    public static volatile Context Q;
    public static final C2544Yl2 T;
    public static final ZN1 U;
    public static volatile boolean V;
    public static final ArrayList W;
    public static final C1174Lh X;
    public static final C1277Mh Y;
    public static final C1381Nh O = new C1381Nh();
    public static final Set P = B52.i("com.getmaya.android.MainActivity", "com.getmaya.android.ui.browser.BrowserActivity");
    public static final C6107mh R = new C6107mh();
    public static final Handler S = new Handler(Looper.getMainLooper());

    static {
        C2544Yl2 c2544Yl2A = U63.a(0);
        T = c2544Yl2A;
        U = new ZN1(c2544Yl2A);
        W = new ArrayList();
        X = new C1174Lh();
        Y = new C1277Mh(0);
    }

    public static void e() {
        Context context = Q;
        if (context != null) {
            C0772Hk1 c0772Hk1 = WD1.a;
            V = WD1.e(context) != null;
        }
        C2544Yl2 c2544Yl2 = T;
        c2544Yl2.j(null, Integer.valueOf(((Number) c2544Yl2.getValue()).intValue() + 1));
    }

    @Override // defpackage.InterfaceC0234Cg
    public final EnumC0338Dg a() {
        Context context = Q;
        return context != null ? C5303jh.b.m(context).b() : EnumC0338Dg.HELP_NOT_PRIVATE;
    }

    public final void b(Application application) {
        Object nu1;
        if (Q != null) {
            return;
        }
        Q = application.getApplicationContext();
        try {
            C0772Hk1 c0772Hk1 = WD1.a;
            nu1 = Boolean.valueOf(WD1.e(application) != null);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        V = ((Boolean) nu1).booleanValue();
        application.registerActivityLifecycleCallbacks(X);
        try {
            AbstractC4986iW.l(application, Y, new IntentFilter("android.intent.action.SCREEN_OFF"));
        } catch (Throwable unused) {
        }
        C0442Eg c0442Eg = C0442Eg.a;
        C0442Eg.b = this;
    }

    public final void c(String str) {
        synchronized (this) {
            C6107mh c6107mh = R;
            c6107mh.a = 0L;
            c6107mh.b = 0L;
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("APPLOCK lock why=".concat(str));
        C2544Yl2 c2544Yl2 = T;
        c2544Yl2.j(null, Integer.valueOf(((Number) c2544Yl2.getValue()).intValue() + 1));
    }

    @Override // defpackage.InterfaceC0234Cg
    public final boolean d() {
        Object nu1;
        boolean z;
        Context context = Q;
        if (context == null) {
            return false;
        }
        try {
            nu1 = (XM0) WM0.w.v(context).g.getValue();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        XM0 xm0 = (XM0) nu1;
        if (xm0 == null) {
            return false;
        }
        Set set = AbstractC5036ih.a;
        boolean z2 = C5303jh.b.m(context).a.getBoolean("on", false);
        boolean z3 = V;
        switch (xm0.ordinal()) {
            case 0:
            case 2:
            case 4:
            case 5:
            case 6:
                z = true;
                break;
            case 1:
            case 3:
                z = false;
                break;
            default:
                throw new C6288nN();
        }
        return z2 && z3 && z;
    }

    public final void f(String str) {
        ArrayList arrayList;
        int i = 1;
        synchronized (this) {
            C6107mh c6107mh = R;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c6107mh.a = Long.MAX_VALUE;
            c6107mh.b = jElapsedRealtime;
            ArrayList arrayList2 = W;
            arrayList = new ArrayList(arrayList2);
            arrayList2.clear();
        }
        Context context = Q;
        if (context != null) {
            new Thread(new RunnableC3256c3(context, i), "applock-strikes").start();
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("APPLOCK open via=" + str + " deferred=" + arrayList.size());
        C2544Yl2 c2544Yl2 = T;
        c2544Yl2.j(null, Integer.valueOf(((Number) c2544Yl2.getValue()).intValue() + 1));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            S.post(new RunnableC6072ma(3, (InterfaceC0035Ai0) it.next()));
        }
    }

    @Override // defpackage.InterfaceC0234Cg
    public final synchronized boolean g() {
        boolean z;
        if (d()) {
            C6107mh c6107mh = R;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (c6107mh.a != Long.MAX_VALUE) {
                long j = c6107mh.b;
                if (j > 0) {
                    long j2 = jElapsedRealtime - j;
                    if (0 > j2 || j2 > 60000) {
                    }
                }
                z = false;
            }
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public final void h(String str, InterfaceC0035Ai0 interfaceC0035Ai0) {
        boolean zJ;
        synchronized (this) {
            zJ = O.j();
            if (zJ) {
                W.add(interfaceC0035Ai0);
            }
        }
        if (!zJ) {
            interfaceC0035Ai0.a();
        } else {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("APPLOCK deferred ".concat(str));
        }
    }

    @Override // defpackage.InterfaceC0234Cg
    public final synchronized boolean j() {
        boolean z;
        z = false;
        if (d()) {
            C6107mh c6107mh = R;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c6107mh.getClass();
            Set set = AbstractC0731Ha0.a;
            if (!(c6107mh.a > jElapsedRealtime)) {
                z = true;
            }
        }
        return z;
    }
}
