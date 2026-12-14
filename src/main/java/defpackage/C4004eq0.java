package defpackage;

/* JADX INFO: renamed from: eq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4004eq0 {
    public final long a;
    public final long b;
    public final int c;
    public final float d;

    public C4004eq0(long j, long j2, int i, float f) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4004eq0)) {
            return false;
        }
        C4004eq0 c4004eq0 = (C4004eq0) obj;
        return this.a == c4004eq0.a && this.b == c4004eq0.b && this.c == c4004eq0.c && Float.compare(this.d, c4004eq0.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC0707Gu0.j(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Heard(fromAt=");
        sb.append(this.a);
        sb.append(", toAt=");
        sb.append(this.b);
        sb.append(", voice=");
        int i = this.c;
        if (i == 1) {
            str = "OWNER";
        } else if (i == 2) {
            str = "KNOWN";
        } else if (i != 3) {
            str = i != 4 ? "null" : "UNSURE";
        } else {
            str = "STRANGER";
        }
        sb.append(str);
        sb.append(", score=");
        sb.append(this.d);
        sb.append(")");
        return sb.toString();
    }
}
