package defpackage;

/* JADX INFO: renamed from: zV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9535zV {
    public final C9535zV a;
    public final int b;
    public final String c;
    public final long d;
    public final long e;
    public final double f;
    public final int g;
    public final int h;
    public final double i;
    public final int j;
    public final int k;

    public /* synthetic */ C9535zV(C9535zV c9535zV, int i, String str, long j, long j2, double d, int i2, int i3) {
        this(c9535zV, i, str, j, j2, d, (i3 & 64) != 0 ? 0 : i2, 0, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9535zV) {
            C9535zV c9535zV = (C9535zV) obj;
            if (c9535zV.k == this.k && c9535zV.j == this.j) {
                C9535zV c9535zV2 = this;
                while (c9535zV2 != null && c9535zV != null) {
                    if (c9535zV2 == c9535zV) {
                        return true;
                    }
                    if (c9535zV2.b != c9535zV.b) {
                        return false;
                    }
                    c9535zV2 = c9535zV2.a;
                    c9535zV = c9535zV.a;
                }
                return c9535zV2 == null && c9535zV == null;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.k;
    }

    public C9535zV(C9535zV c9535zV, int i, String str, long j, long j2, double d, int i2, int i3, double d2) {
        this.a = c9535zV;
        this.b = i;
        this.c = str;
        this.d = j;
        this.e = j2;
        this.f = d;
        this.g = i2;
        this.h = i3;
        this.i = d2;
        this.j = (c9535zV != null ? c9535zV.j : 0) + 1;
        this.k = ((c9535zV != null ? c9535zV.k : 17) * 31) + i;
    }
}
