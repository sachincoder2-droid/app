package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class S30 implements Comparable {
    public static final long O;
    public static final long P;

    static {
        int i = U30.a;
        O = Long.MAX_VALUE;
        P = -9223372036854775805L;
    }

    public static final long a() {
        int i = ((int) 0) & 1;
        long j = P;
        long j2 = O;
        if (i == 1) {
            if (true ^ (0 == j2 || 0 == j)) {
                return 0L;
            }
        }
        V30 v30 = V30.MILLISECONDS;
        if (0 == j2) {
            return Long.MAX_VALUE;
        }
        if (0 == j) {
            return Long.MIN_VALUE;
        }
        return v30.O.convert(0L, (i == 0 ? V30.NANOSECONDS : v30).O);
    }
}
