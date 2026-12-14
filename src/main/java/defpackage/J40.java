package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class J40 extends AbstractC3543d63 {
    public final long c;
    public final int d;
    public final long e;

    public J40(int i, long j, long j2) {
        this.c = j;
        this.d = i;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J40)) {
            return false;
        }
        J40 j40 = (J40) obj;
        return this.c == j40.c && this.d == j40.d && this.e == j40.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + AbstractC0707Gu0.j(this.d, Long.hashCode(this.c) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Duplicate(at=");
        sb.append(this.c);
        sb.append(", outcome=");
        int i = this.d;
        if (i == 1) {
            str = "PENDING";
        } else if (i != 2) {
            str = i != 3 ? "null" : "UNKNOWN";
        } else {
            str = "DONE";
        }
        sb.append(str);
        sb.append(", turns=");
        return AbstractC3708dj.i(this.e, ")", sb);
    }
}
