package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DF2 {
    public final long a;
    public final float b;
    public final TW1 c;
    public final long d;
    public final boolean e;
    public final long f;
    public final boolean g;

    public DF2(long j, float f, TW1 tw1, long j2, boolean z, long j3, boolean z2) {
        this.a = j;
        this.b = f;
        this.c = tw1;
        this.d = j2;
        this.e = z;
        this.f = j3;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DF2)) {
            return false;
        }
        DF2 df2 = (DF2) obj;
        return this.a == df2.a && Float.compare(this.b, df2.b) == 0 && this.c == df2.c && this.d == df2.d && this.e == df2.e && this.f == df2.f && this.g == df2.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + PU1.b(this.f, AbstractC7055qD2.i(PU1.b(this.d, (this.c.hashCode() + AbstractC1258Mc0.g(this.b, Long.hashCode(this.a) * 31, 31)) * 31, 31), 31, this.e), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TurnRecord(tsMs=");
        sb.append(this.a);
        sb.append(", pDirect=");
        sb.append(this.b);
        sb.append(", action=");
        sb.append(this.c);
        sb.append(", speakerHash=");
        sb.append(this.d);
        sb.append(", isOwner=");
        sb.append(this.e);
        sb.append(", gapMs=");
        sb.append(this.f);
        sb.append(", mayaSpokeAfter=");
        return PU1.e(sb, this.g, ")");
    }
}
