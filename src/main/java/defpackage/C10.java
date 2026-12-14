package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class C10 extends I10 {
    public final float a;
    public final long b;
    public final long c;

    public C10(float f, long j, long j2) {
        this.a = f;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10)) {
            return false;
        }
        C10 c10 = (C10) obj;
        return Float.compare(this.a, c10.a) == 0 && this.b == c10.b && this.c == c10.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Downloading(progress=");
        sb.append(this.a);
        sb.append(", bytes=");
        sb.append(this.b);
        sb.append(", total=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
