package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZQ0 {
    public static final ZQ0 a = new ZQ0();
    public static volatile C3360cR0 b = C3360cR0.e;
    public static volatile boolean c;
    public static volatile long d;

    public static boolean a(long j) {
        if (d > 0) {
            long j2 = j - d;
            if (0 <= j2 && j2 < 120001) {
                return true;
            }
        }
        return false;
    }
}
