package defpackage;

import android.os.Looper;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class KO0 {
    public static final Object k = new Object();
    public final Object a;
    public final DX1 b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final RunnableC5804la j;

    public KO0(Object obj) {
        this.a = new Object();
        this.b = new DX1();
        this.c = 0;
        this.f = k;
        this.j = new RunnableC5804la(this, 9);
        this.e = obj;
        this.g = 0;
    }

    public static void a(String str) {
        C6380ni.d().b.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(AbstractC6079mb1.e("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(JO0 jo0) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (jo0 != null) {
                if (jo0.b) {
                    int i = jo0.c;
                    int i2 = this.g;
                    if (i < i2) {
                        jo0.c = i2;
                        jo0.a.A(this.e);
                    }
                }
                jo0 = null;
            } else {
                DX1 dx1 = this.b;
                dx1.getClass();
                BX1 bx1 = new BX1(dx1);
                dx1.Q.put(bx1, Boolean.FALSE);
                while (bx1.hasNext()) {
                    JO0 jo1 = (JO0) ((Map.Entry) bx1.next()).getValue();
                    if (jo1.b) {
                        int i3 = jo1.c;
                        int i4 = this.g;
                        if (i3 < i4) {
                            jo1.c = i4;
                            jo1.a.A(this.e);
                        }
                    }
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public Object c() {
        Object obj = this.e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    public final void d(InterfaceC0272Cp1 interfaceC0272Cp1) {
        Object obj;
        a("observeForever");
        JO0 jo0 = new JO0(this, interfaceC0272Cp1);
        DX1 dx1 = this.b;
        AX1 ax1D = dx1.d(interfaceC0272Cp1);
        if (ax1D != null) {
            obj = ax1D.P;
        } else {
            AX1 ax1 = new AX1(interfaceC0272Cp1, jo0);
            dx1.R++;
            AX1 ax2 = dx1.P;
            if (ax2 == null) {
                dx1.O = ax1;
                dx1.P = ax1;
            } else {
                ax2.Q = ax1;
                ax1.R = ax2;
                dx1.P = ax1;
            }
            obj = null;
        }
        if (((JO0) obj) != null) {
            return;
        }
        jo0.a(true);
    }

    public void e() {
    }

    public void f() {
    }

    public final void g(InterfaceC0272Cp1 interfaceC0272Cp1) {
        a("removeObserver");
        JO0 jo0 = (JO0) this.b.e(interfaceC0272Cp1);
        if (jo0 == null) {
            return;
        }
        jo0.a(false);
    }

    public abstract void h(Object obj);

    public KO0() {
        this.a = new Object();
        this.b = new DX1();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new RunnableC5804la(this, 9);
        this.e = obj;
        this.g = -1;
    }
}
