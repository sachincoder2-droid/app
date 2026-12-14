package defpackage;

/* JADX INFO: renamed from: im, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5058im {
    public final C8082u40 a;
    public final int b;
    public final int c;

    public C5058im(C8082u40 c8082u40, int i, int i2) {
        this.a = c8082u40;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5058im)) {
            return false;
        }
        C5058im c5058im = (C5058im) obj;
        return this.a.equals(c5058im.a) && this.b == c5058im.b && this.c == c5058im.c;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{edge=");
        sb.append(this.a);
        sb.append(", inputFormat=");
        sb.append(this.b);
        sb.append(", outputFormat=");
        return AbstractC3708dj.l(sb, this.c, "}");
    }
}
