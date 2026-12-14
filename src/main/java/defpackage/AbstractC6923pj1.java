package defpackage;

/* JADX INFO: renamed from: pj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6923pj1 {
    public static final C2659Zo1 a = new C2659Zo1("RESUME_TOKEN", 7);
    public static C6986pz0 b;

    public static final long a(float f, float f2) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = LU.b;
        return jFloatToRawIntBits;
    }
}
