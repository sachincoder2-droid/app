package defpackage;

/* JADX INFO: renamed from: tr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8026tr1 implements InterfaceC8830wr1 {
    public final double a;
    public final long b;
    public final long c;
    public final boolean d;

    public C8026tr1(double d, long j, long j2, boolean z) {
        this.a = d;
        this.b = j;
        this.c = j2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8026tr1)) {
            return false;
        }
        C8026tr1 c8026tr1 = (C8026tr1) obj;
        return Double.compare(this.a, c8026tr1.a) == 0 && this.b == c8026tr1.b && this.c == c8026tr1.c && this.d == c8026tr1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + PU1.b(this.c, PU1.b(this.b, Double.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Late(rtf=");
        sb.append(this.a);
        sb.append(", firstAudioMs=");
        sb.append(this.b);
        sb.append(", loadMs=");
        sb.append(this.c);
        sb.append(", warm=");
        return PU1.e(sb, this.d, ")");
    }
}
