package defpackage;

/* JADX INFO: renamed from: vr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8562vr1 implements InterfaceC8830wr1 {
    public final double a;
    public final long b;
    public final long c;

    public C8562vr1(double d, long j, long j2) {
        this.a = d;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8562vr1)) {
            return false;
        }
        C8562vr1 c8562vr1 = (C8562vr1) obj;
        return Double.compare(this.a, c8562vr1.a) == 0 && this.b == c8562vr1.b && this.c == c8562vr1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Usable(rtf=");
        sb.append(this.a);
        sb.append(", firstAudioMs=");
        sb.append(this.b);
        sb.append(", loadMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
