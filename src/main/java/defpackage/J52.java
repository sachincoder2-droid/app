package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class J52 {
    public static final J52 a = new J52();
    public static final C2544Yl2 b;
    public static final C2544Yl2 c;
    public static volatile long d;
    public static long e;

    static {
        C2544Yl2 c2544Yl2A = U63.a(null);
        b = c2544Yl2A;
        c = c2544Yl2A;
        d = -1L;
    }

    public final synchronized void a(String str, String str2) {
        if (str2 != null) {
            if (!AbstractC8011tn2.o(str2)) {
                long j = e + 1;
                e = j;
                C2544Yl2 c2544Yl2 = b;
                I52 i52 = new I52(str, str2, j);
                c2544Yl2.getClass();
                c2544Yl2.j(null, i52);
                return;
            }
        }
        b.i(null);
    }
}
