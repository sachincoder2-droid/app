package defpackage;

/* JADX INFO: renamed from: Bl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0150Bl {
    public final C8082u40 a;
    public final C8082u40 b;
    public final int c;
    public final int d;

    public C0150Bl(C8082u40 c8082u40, C8082u40 c8082u41, int i, int i2) {
        this.a = c8082u40;
        this.b = c8082u41;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0150Bl)) {
            return false;
        }
        C0150Bl c0150Bl = (C0150Bl) obj;
        return this.a.equals(c0150Bl.a) && this.b.equals(c0150Bl.b) && this.c == c0150Bl.c && this.d == c0150Bl.d;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003) ^ this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Out{imageEdge=");
        sb.append(this.a);
        sb.append(", requestEdge=");
        sb.append(this.b);
        sb.append(", inputFormat=");
        sb.append(this.c);
        sb.append(", outputFormat=");
        return AbstractC3708dj.l(sb, this.d, "}");
    }
}
