package defpackage;

/* JADX INFO: renamed from: dB0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3564dB0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public C3564dB0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3564dB0)) {
            return false;
        }
        C3564dB0 c3564dB0 = (C3564dB0) obj;
        return this.a == c3564dB0.a && this.b == c3564dB0.b && this.c == c3564dB0.c && this.d == c3564dB0.d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InsetsValues(left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return AbstractC3708dj.k(sb, this.d, ')');
    }
}
