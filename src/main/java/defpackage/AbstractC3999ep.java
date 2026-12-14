package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: ep, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3999ep {
    public static volatile LS1 a;
    public static volatile InterfaceC0763Hi0 b;
    public static volatile int c;
    public static volatile int d;
    public static final AtomicInteger e = new AtomicInteger(0);
    public static volatile int f;
    public static volatile InterfaceC0139Bi0 g;
    public static volatile InterfaceC0555Fi0 h;

    public static boolean a() {
        return a != null;
    }

    public static boolean b(int i, boolean z, String str, C3464cp c3464cp) {
        InterfaceC0763Hi0 interfaceC0763Hi0;
        if (i > 0 && (interfaceC0763Hi0 = b) != null) {
            return ((Boolean) interfaceC0763Hi0.q(Integer.valueOf(i), Boolean.valueOf(z), str, c3464cp)).booleanValue();
        }
        return false;
    }

    public static C9615zm2 c(int i) {
        LS1 ls1;
        C9615zm2 c9615zm2 = null;
        if (i > 0 && (ls1 = a) != null && i != 0 && ((C1954Su0) ls1.O).s == i) {
            c9615zm2 = new C9615zm2(((C1954Su0) ls1.O).t, ((C1954Su0) ls1.O).u, ((C1954Su0) ls1.O).v, ((C1954Su0) ls1.O).w, ((C1954Su0) ls1.O).w == 0 ? -1L : ((Number) ((C1954Su0) ls1.O).c.a()).longValue() - ((C1954Su0) ls1.O).x);
        }
        return c9615zm2;
    }

    public static void d(int i) {
        LS1 ls1;
        if (i <= 0 || (ls1 = a) == null) {
            return;
        }
        ((C1954Su0) ls1.O).y = i;
    }
}
