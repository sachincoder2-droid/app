package defpackage;

/* JADX INFO: renamed from: ng1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6372ng1 {
    public final long a;
    public final int b;
    public final boolean c;
    public final long d;
    public final float e;
    public final long f;
    public final boolean g;
    public final boolean h;

    public C6372ng1(long j, int i, boolean z, long j2, float f, long j3, boolean z2, boolean z3) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = j2;
        this.e = f;
        this.f = j3;
        this.g = z2;
        this.h = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6372ng1)) {
            return false;
        }
        C6372ng1 c6372ng1 = (C6372ng1) obj;
        return this.a == c6372ng1.a && this.b == c6372ng1.b && this.c == c6372ng1.c && this.d == c6372ng1.d && Float.compare(this.e, c6372ng1.e) == 0 && this.f == c6372ng1.f && this.g == c6372ng1.g && this.h == c6372ng1.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + AbstractC7055qD2.i(PU1.b(this.f, AbstractC1258Mc0.g(this.e, PU1.b(this.d, AbstractC7055qD2.i(AbstractC0707Gu0.j(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c), 31), 31), 31), 31, this.g);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Verdict(publishedAt=");
        sb.append(this.a);
        sb.append(", kind=");
        int i = this.b;
        if (i == 1) {
            str = "OWNER";
        } else if (i != 2) {
            str = i != 3 ? "null" : "UNDECIDED";
        } else {
            str = "OTHER";
        }
        sb.append(str);
        sb.append(", stranger=");
        sb.append(this.c);
        sb.append(", judgedTo=");
        sb.append(this.d);
        sb.append(", judgedSec=");
        sb.append(this.e);
        sb.append(", tieFrom=");
        sb.append(this.f);
        sb.append(", endsVoiced=");
        sb.append(this.g);
        sb.append(", continuesOwner=");
        return PU1.e(sb, this.h, ")");
    }
}
