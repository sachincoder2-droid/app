package defpackage;

import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: xJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8951xJ {
    public static EnumC8415vJ d;
    public static volatile long f;
    public static boolean g;
    public static boolean h;
    public static volatile long j;
    public static final LQ1 k;
    public static final LQ1 l;
    public static final LQ1 m;
    public static final LQ1 n;
    public static final C8951xJ a = new C8951xJ();
    public static final C8791wi b = new C8791wi();
    public static long c = 1;
    public static final StringBuilder e = new StringBuilder();
    public static final CopyOnWriteArraySet i = new CopyOnWriteArraySet();

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        k = new LQ1("^<{3,}\\s*SEARCH\\s*$", mq1);
        l = new LQ1("^={3,}\\s*$");
        m = new LQ1("^>{3,}\\s*REPLACE\\s*$", mq1);
        n = new LQ1("^(?:[-*>]\\s*)?(?:[0-9]+[.)]\\s*)?\\**\\s*(LIST|READ|LINES|GREP|WRITE|DELETE|NOTE|REMEMBER|ASK|DONE|SEARCH_WEB|READ_URL|RUN|LOOK|PLAN|STEP_DONE)\\b", mq1);
    }

    public static void b() {
        j++;
        Iterator it = i.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC0035Ai0) it.next()).a();
            } catch (Throwable unused) {
            }
        }
    }

    public static EnumC8415vJ c(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        boolean z = g;
        EnumC8415vJ enumC8415vJ = EnumC8415vJ.Q;
        EnumC8415vJ enumC8415vJ2 = EnumC8415vJ.R;
        if (z) {
            if (!m.e(string)) {
                return l.e(string) ? enumC8415vJ2 : enumC8415vJ;
            }
            g = false;
            return enumC8415vJ2;
        }
        if (h) {
            if (!AbstractC8011tn2.u(string, "```", false)) {
                return enumC8415vJ;
            }
            h = false;
            return enumC8415vJ2;
        }
        if (k.e(string)) {
            g = true;
            return enumC8415vJ2;
        }
        if (AbstractC8011tn2.u(string, "```", false)) {
            h = true;
            return enumC8415vJ2;
        }
        if (!n.a(string)) {
            return EnumC8415vJ.P;
        }
        AbstractC8011tn2.u(string.toUpperCase(Locale.ROOT), "WRITE", false);
        return enumC8415vJ2;
    }

    public static void e(EnumC8415vJ enumC8415vJ, String str) {
        String string = AbstractC5868ln2.u0(str).toString();
        C8791wi c8791wi = b;
        long j2 = c;
        c = 1 + j2;
        c8791wi.h(new C8683wJ(j2, enumC8415vJ, string));
        f += (long) (string.length() + 1);
        while (true) {
            C8791wi c8791wi2 = b;
            if (c8791wi2.Q <= 600) {
                return;
            } else {
                c8791wi2.o();
            }
        }
    }

    public final void a(EnumC8415vJ enumC8415vJ, String str, InterfaceC0139Bi0 interfaceC0139Bi0) {
        if (str.length() == 0) {
            return;
        }
        EnumC8415vJ enumC8415vJ2 = d;
        if (enumC8415vJ2 != null && enumC8415vJ2 != enumC8415vJ) {
            g();
        }
        d = enumC8415vJ;
        String strR = AbstractC8011tn2.r(str, "\r\n", "\n", false);
        while (true) {
            int iK = AbstractC5868ln2.K(strR, '\n', 0, false, 6);
            StringBuilder sb = e;
            if (iK < 0) {
                sb.append(strR);
                return;
            }
            sb.append((CharSequence) strR, 0, iK);
            String string = sb.toString();
            e((EnumC8415vJ) interfaceC0139Bi0.k(string), string);
            sb.setLength(0);
            strR = strR.substring(iK + 1);
        }
    }

    public final synchronized void d() {
        b.clear();
        e.setLength(0);
        d = null;
        g = false;
        h = false;
        f = 0L;
        b();
    }

    public final void f(String str) {
        h(EnumC8415vJ.T, str);
    }

    public final synchronized void g() {
        try {
            EnumC8415vJ enumC8415vJC = d;
            if (enumC8415vJC != null) {
                StringBuilder sb = e;
                if (sb.length() > 0) {
                    String string = sb.toString();
                    if (enumC8415vJC == EnumC8415vJ.P) {
                        enumC8415vJC = c(string);
                    }
                    e(enumC8415vJC, string);
                }
            }
            e.setLength(0);
            d = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void h(EnumC8415vJ enumC8415vJ, String str) {
        try {
            g();
            Iterator it = AbstractC5868ln2.d0(str, new char[]{'\n'}, 0, 6).iterator();
            while (it.hasNext()) {
                e(enumC8415vJ, (String) it.next());
            }
            if (enumC8415vJ == EnumC8415vJ.U || enumC8415vJ == EnumC8415vJ.T || enumC8415vJ == EnumC8415vJ.V) {
                try {
                    QK.a.e(str);
                } catch (Throwable unused) {
                }
            }
            b();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void i(String str) {
        h(EnumC8415vJ.S, str);
    }

    public final void j(String str) {
        h(EnumC8415vJ.U, str);
    }

    public final void k(String str) {
        h(EnumC8415vJ.R, str);
    }
}
