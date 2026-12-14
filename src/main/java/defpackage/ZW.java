package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZW {
    public final long a;
    public final long b;
    public final String c;
    public final TW1 d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final boolean j;
    public final float k;
    public final int l;
    public final boolean m;
    public final boolean n;
    public final String o;
    public final String p;
    public final String q;
    public final EnumC3910eV r;

    public ZW(long j, long j2, String str, TW1 tw1, float f, float f2, float f3, float f4, float f5, boolean z, float f6, int i, boolean z2, boolean z3, String str2, String str3, String str4, EnumC3910eV enumC3910eV) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = tw1;
        this.e = f;
        this.f = f2;
        this.g = f3;
        this.h = f4;
        this.i = f5;
        this.j = z;
        this.k = f6;
        this.l = i;
        this.m = z2;
        this.n = z3;
        this.o = str2;
        this.p = str3;
        this.q = str4;
        this.r = enumC3910eV;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZW)) {
            return false;
        }
        ZW zw = (ZW) obj;
        return this.a == zw.a && this.b == zw.b && AbstractC2894ag3.b(this.c, zw.c) && this.d == zw.d && Float.compare(this.e, zw.e) == 0 && Float.compare(this.f, zw.f) == 0 && Float.compare(this.g, zw.g) == 0 && Float.compare(this.h, zw.h) == 0 && Float.compare(this.i, zw.i) == 0 && this.j == zw.j && Float.compare(this.k, zw.k) == 0 && this.l == zw.l && this.m == zw.m && this.n == zw.n && AbstractC2894ag3.b(this.o, zw.o) && AbstractC2894ag3.b(this.p, zw.p) && AbstractC2894ag3.b(this.q, zw.q) && this.r == zw.r;
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC0707Gu0.q(this.l, AbstractC1258Mc0.g(this.k, AbstractC7055qD2.i(AbstractC1258Mc0.g(this.i, AbstractC1258Mc0.g(this.h, AbstractC1258Mc0.g(this.g, AbstractC1258Mc0.g(this.f, AbstractC1258Mc0.g(this.e, (this.d.hashCode() + AbstractC9355yo2.d(PU1.b(this.b, Long.hashCode(this.a) * 31, 31), this.c, 31)) * 31, 31), 31), 31), 31), 31), 31, this.j), 31), 31), 31, this.m), 31, this.n), this.o, 31), this.p, 31), this.q, 31);
        EnumC3910eV enumC3910eV = this.r;
        return iD + (enumC3910eV == null ? 0 : enumC3910eV.hashCode());
    }

    public final String toString() {
        return "DecisionRecord(id=" + this.a + ", tsMs=" + this.b + ", regime=" + this.c + ", action=" + this.d + ", pDirect=" + this.e + ", alpha=" + this.f + ", pFinal=" + this.g + ", tauHigh=" + this.h + ", engagement=" + this.i + ", speakerIsOwner=" + this.j + ", nameScore=" + this.k + ", durationMs=" + this.l + ", hardOpen=" + this.m + ", gistInjected=" + this.n + ", scorerId=" + this.o + ", reason=" + this.p + ", snippet=" + this.q + ", correction=" + this.r + ")";
    }

    public /* synthetic */ ZW(long j, long j2, String str, TW1 tw1, float f, float f2, float f3, float f4, float f5, boolean z, float f6, int i, boolean z2, boolean z3, String str2, String str3, String str4, int i2) {
        this(j, j2, str, tw1, f, f2, f3, f4, f5, z, f6, i, z2, z3, str2, str3, (i2 & 65536) != 0 ? "" : str4, (EnumC3910eV) null);
    }
}
