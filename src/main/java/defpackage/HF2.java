package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HF2 {
    public final boolean a;
    public final float b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;

    public /* synthetic */ HF2() {
        this(true, 0.92f, 400L, 300L, 3000L, false);
    }

    public static HF2 a(HF2 hf2, boolean z, float f, int i) {
        if ((i & 2) != 0) {
            f = hf2.b;
        }
        long j = hf2.c;
        long j2 = hf2.d;
        long j3 = hf2.e;
        boolean z2 = hf2.f;
        hf2.getClass();
        return new HF2(z, f, j, j2, j3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HF2)) {
            return false;
        }
        HF2 hf2 = (HF2) obj;
        return this.a == hf2.a && Float.compare(this.b, hf2.b) == 0 && this.c == hf2.c && this.d == hf2.d && this.e == hf2.e && this.f == hf2.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + PU1.b(this.e, PU1.b(this.d, PU1.b(this.c, AbstractC1258Mc0.g(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Config(earlyEnd=");
        sb.append(this.a);
        sb.append(", sure=");
        sb.append(this.b);
        sb.append(", earlyMs=");
        sb.append(this.c);
        sb.append(", quietMs=");
        sb.append(this.d);
        sb.append(", holdMs=");
        sb.append(this.e);
        sb.append(", wholeTurn=");
        return PU1.e(sb, this.f, ")");
    }

    public HF2(boolean z, float f, long j, long j2, long j3, boolean z2) {
        this.a = z;
        this.b = f;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = z2;
    }
}
