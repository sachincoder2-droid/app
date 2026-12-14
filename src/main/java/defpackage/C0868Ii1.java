package defpackage;

/* JADX INFO: renamed from: Ii1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0868Ii1 {
    public final long a = 8000;
    public final long b = 6000;
    public final long c = 75000;
    public final long d = 15000;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0868Ii1)) {
            return false;
        }
        C0868Ii1 c0868Ii1 = (C0868Ii1) obj;
        return this.a == c0868Ii1.a && this.b == c0868Ii1.b && this.c == c0868Ii1.c && this.d == c0868Ii1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Timing(firstAudioMs=");
        sb.append(this.a);
        sb.append(", gapMs=");
        sb.append(this.b);
        sb.append(", turnMs=");
        sb.append(this.c);
        sb.append(", connectMs=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
