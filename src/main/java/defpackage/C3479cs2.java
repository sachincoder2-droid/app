package defpackage;

/* JADX INFO: renamed from: cs2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3479cs2 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final int e;

    public C3479cs2(int i, long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = i;
    }

    public static C3479cs2 a(C3479cs2 c3479cs2, long j, long j2, int i, int i2) {
        return new C3479cs2((i2 & 16) != 0 ? c3479cs2.e : i, (i2 & 1) != 0 ? c3479cs2.a : j, c3479cs2.b, c3479cs2.c, (i2 & 8) != 0 ? c3479cs2.d : j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3479cs2)) {
            return false;
        }
        C3479cs2 c3479cs2 = (C3479cs2) obj;
        return this.a == c3479cs2.a && this.b == c3479cs2.b && this.c == c3479cs2.c && this.d == c3479cs2.d && this.e == c3479cs2.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + PU1.b(this.d, PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(lastLineMs=");
        sb.append(this.a);
        sb.append(", conversationStartMs=");
        sb.append(this.b);
        sb.append(", gapBeforeMs=");
        sb.append(this.c);
        sb.append(", usualMs=");
        sb.append(this.d);
        sb.append(", conversations=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
