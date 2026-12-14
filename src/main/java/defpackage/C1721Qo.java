package defpackage;

/* JADX INFO: renamed from: Qo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1721Qo {
    public final long a;
    public final int b;
    public final float c;
    public final boolean d;
    public final boolean e;

    public C1721Qo(long j, int i, float f, boolean z, boolean z2) {
        this.a = j;
        this.b = i;
        this.c = f;
        this.d = z;
        this.e = z2;
    }

    public static C1721Qo a(C1721Qo c1721Qo, int i, float f, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = c1721Qo.b;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            f = c1721Qo.c;
        }
        float f2 = f;
        if ((i2 & 16) != 0) {
            z = c1721Qo.e;
        }
        return new C1721Qo(c1721Qo.a, i3, f2, c1721Qo.d, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1721Qo)) {
            return false;
        }
        C1721Qo c1721Qo = (C1721Qo) obj;
        return this.a == c1721Qo.a && this.b == c1721Qo.b && Float.compare(this.c, c1721Qo.c) == 0 && this.d == c1721Qo.d && this.e == c1721Qo.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC7055qD2.i(AbstractC1258Mc0.g(this.c, AbstractC0707Gu0.q(this.b, Long.hashCode(this.a) * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BandFrame(micTimeNs=");
        sb.append(this.a);
        sb.append(", bandsOver=");
        sb.append(this.b);
        sb.append(", maxExcessDb=");
        sb.append(this.c);
        sb.append(", refActive=");
        sb.append(this.d);
        sb.append(", calibrating=");
        return PU1.e(sb, this.e, ")");
    }
}
