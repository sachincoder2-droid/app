package defpackage;

/* JADX INFO: renamed from: ry1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7518ry1 {
    public final int a;
    public final int b;
    public final long c;
    public final C8114uA2 d;
    public final C5454kF1 e;
    public final BN0 f;
    public final int g;
    public final int h;
    public final OA2 i;

    public C7518ry1(int i, int i2, long j, C8114uA2 c8114uA2, C5454kF1 c5454kF1, BN0 bn0, int i3, int i4, OA2 oa2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = c8114uA2;
        this.e = c5454kF1;
        this.f = bn0;
        this.g = i3;
        this.h = i4;
        this.i = oa2;
        if (C3298cB2.a(j, C3298cB2.c) || C3298cB2.c(j) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + C3298cB2.c(j) + ')').toString());
    }

    public final C7518ry1 a(C7518ry1 c7518ry1) {
        if (c7518ry1 == null) {
            return this;
        }
        return AbstractC7786sy1.a(this, c7518ry1.a, c7518ry1.b, c7518ry1.c, c7518ry1.d, c7518ry1.e, c7518ry1.f, c7518ry1.g, c7518ry1.h, c7518ry1.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7518ry1)) {
            return false;
        }
        C7518ry1 c7518ry1 = (C7518ry1) obj;
        return C9131xz2.b(this.a, c7518ry1.a) && C0833Hz2.a(this.b, c7518ry1.b) && C3298cB2.a(this.c, c7518ry1.c) && AbstractC2894ag3.b(this.d, c7518ry1.d) && AbstractC2894ag3.b(this.e, c7518ry1.e) && AbstractC2894ag3.b(this.f, c7518ry1.f) && this.g == c7518ry1.g && C1958Sv0.a(this.h, c7518ry1.h) && AbstractC2894ag3.b(this.i, c7518ry1.i);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
        C3566dB2[] c3566dB2Arr = C3298cB2.b;
        int iB = PU1.b(this.c, iQ, 31);
        C8114uA2 c8114uA2 = this.d;
        int iHashCode = (iB + (c8114uA2 != null ? c8114uA2.hashCode() : 0)) * 31;
        C5454kF1 c5454kF1 = this.e;
        int iHashCode2 = (iHashCode + (c5454kF1 != null ? c5454kF1.hashCode() : 0)) * 31;
        BN0 bn0 = this.f;
        int iQ2 = AbstractC0707Gu0.q(this.h, AbstractC0707Gu0.q(this.g, (iHashCode2 + (bn0 != null ? bn0.hashCode() : 0)) * 31, 31), 31);
        OA2 oa2 = this.i;
        return iQ2 + (oa2 != null ? oa2.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) C9131xz2.c(this.a)) + ", textDirection=" + ((Object) C0833Hz2.b(this.b)) + ", lineHeight=" + ((Object) C3298cB2.d(this.c)) + ", textIndent=" + this.d + ", platformStyle=" + this.e + ", lineHeightStyle=" + this.f + ", lineBreak=" + ((Object) C9236yN0.a(this.g)) + ", hyphens=" + ((Object) C1958Sv0.b(this.h)) + ", textMotion=" + this.i + ')';
    }
}
