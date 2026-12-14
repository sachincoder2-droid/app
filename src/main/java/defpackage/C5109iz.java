package defpackage;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: renamed from: iz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5109iz {
    public final Context a;
    public YO1 b;
    public C1865Ry c;
    public C6014mL1 d;
    public String e;
    public boolean f;
    public C1865Ry g;
    public C6014mL1 h;
    public HK1 i;
    public C9653zw0 j;
    public C3338cL2 k;
    public YO1 l;
    public String m;
    public boolean n;
    public volatile GK1 o;

    public C5109iz(Context context) {
        this.a = context;
    }

    public static final Object a(C5109iz c5109iz, InterfaceC4174fU interfaceC4174fU) {
        Context context = c5109iz.a;
        C9277yX1 c9277yX1 = new C9277yX1(AbstractC3162bg3.d(interfaceC4174fU));
        try {
            RunnableC6784pD runnableC6784pDB = C6014mL1.b(context);
            runnableC6784pDB.a(new RunnableC2177Uy(runnableC6784pDB, c9277yX1), AbstractC4986iW.i(context));
        } catch (Throwable unused) {
            c9277yX1.l(null);
        }
        return c9277yX1.a();
    }

    public static final C7520rz b(C5109iz c5109iz, String str) {
        c5109iz.getClass();
        return d(str).equals("front") ? C7520rz.b : C7520rz.c;
    }

    public static final String c(C5109iz c5109iz) {
        c5109iz.getClass();
        return new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Long.valueOf(System.currentTimeMillis()));
    }

    public static String d(String str) {
        return AbstractC8011tn2.u(str.toLowerCase(Locale.ROOT), "front", false) ? "front" : "back";
    }

    public final void e() {
        YO1 yo1 = this.l;
        if (yo1 != null) {
            try {
                yo1.close();
            } catch (Throwable unused) {
            }
        }
        this.l = null;
        this.o = null;
        try {
            C6014mL1 c6014mL1 = this.h;
            if (c6014mL1 != null) {
                c6014mL1.e();
            }
        } catch (Exception unused2) {
        }
        try {
            C1865Ry c1865Ry = this.g;
            if (c1865Ry != null) {
                c1865Ry.c();
            }
        } catch (Throwable unused3) {
        }
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
    }
}
