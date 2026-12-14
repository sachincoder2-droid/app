package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class LU {
    public static final long a = AbstractC6923pj1.a(0.0f, 0.0f);
    public static final /* synthetic */ int b = 0;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final float b(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static String d(long j) {
        if (b(j) == c(j)) {
            return "CornerRadius.circular(" + Ca3.d(b(j)) + ')';
        }
        return "CornerRadius.elliptical(" + Ca3.d(b(j)) + ", " + Ca3.d(c(j)) + ')';
    }
}
