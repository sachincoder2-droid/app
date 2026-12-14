package defpackage;

/* JADX INFO: renamed from: mg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6104mg1 {
    public final long a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final long e;
    public final float f;
    public final long g;
    public final boolean h;
    public final boolean i;

    public C6104mg1(long j, String str, boolean z, boolean z2, long j2, float f, long j3, boolean z3, boolean z4) {
        this.a = j;
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = j2;
        this.f = f;
        this.g = j3;
        this.h = z3;
        this.i = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6104mg1)) {
            return false;
        }
        C6104mg1 c6104mg1 = (C6104mg1) obj;
        return this.a == c6104mg1.a && AbstractC2894ag3.b(this.b, c6104mg1.b) && this.c == c6104mg1.c && this.d == c6104mg1.d && this.e == c6104mg1.e && Float.compare(this.f, c6104mg1.f) == 0 && this.g == c6104mg1.g && this.h == c6104mg1.h && this.i == c6104mg1.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + AbstractC7055qD2.i(PU1.b(this.g, AbstractC1258Mc0.g(this.f, PU1.b(this.e, AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), 31, this.c), 31, this.d), 31), 31), 31), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(publishedAt=");
        sb.append(this.a);
        sb.append(", role=");
        sb.append(this.b);
        sb.append(", decided=");
        sb.append(this.c);
        sb.append(", stranger=");
        sb.append(this.d);
        sb.append(", judgedTo=");
        sb.append(this.e);
        sb.append(", judgedSec=");
        sb.append(this.f);
        sb.append(", tieFrom=");
        sb.append(this.g);
        sb.append(", endsVoiced=");
        sb.append(this.h);
        sb.append(", continuesOwner=");
        return PU1.e(sb, this.i, ")");
    }
}
