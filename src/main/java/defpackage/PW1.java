package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PW1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    static {
        int i = LU.b;
        Ug3.a(0.0f, 0.0f, 0.0f, 0.0f, LU.a);
    }

    public PW1(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
    }

    public final float a() {
        return this.d - this.b;
    }

    public final float b() {
        return this.c - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PW1)) {
            return false;
        }
        PW1 pw1 = (PW1) obj;
        return Float.compare(this.a, pw1.a) == 0 && Float.compare(this.b, pw1.b) == 0 && Float.compare(this.c, pw1.c) == 0 && Float.compare(this.d, pw1.d) == 0 && LU.a(this.e, pw1.e) && LU.a(this.f, pw1.f) && LU.a(this.g, pw1.g) && LU.a(this.h, pw1.h);
    }

    public final int hashCode() {
        int iG = AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
        int i = LU.b;
        return Long.hashCode(this.h) + PU1.b(this.g, PU1.b(this.f, PU1.b(this.e, iG, 31), 31), 31);
    }

    public final String toString() {
        String str = Ca3.d(this.a) + ", " + Ca3.d(this.b) + ", " + Ca3.d(this.c) + ", " + Ca3.d(this.d);
        long j = this.e;
        long j2 = this.f;
        boolean zA = LU.a(j, j2);
        long j3 = this.g;
        long j4 = this.h;
        if (!zA || !LU.a(j2, j3) || !LU.a(j3, j4)) {
            StringBuilder sbB = AbstractC2868ab2.b("RoundRect(rect=", str, ", topLeft=");
            sbB.append((Object) LU.d(j));
            sbB.append(", topRight=");
            sbB.append((Object) LU.d(j2));
            sbB.append(", bottomRight=");
            sbB.append((Object) LU.d(j3));
            sbB.append(", bottomLeft=");
            sbB.append((Object) LU.d(j4));
            sbB.append(')');
            return sbB.toString();
        }
        if (LU.b(j) == LU.c(j)) {
            StringBuilder sbB2 = AbstractC2868ab2.b("RoundRect(rect=", str, ", radius=");
            sbB2.append(Ca3.d(LU.b(j)));
            sbB2.append(')');
            return sbB2.toString();
        }
        StringBuilder sbB3 = AbstractC2868ab2.b("RoundRect(rect=", str, ", x=");
        sbB3.append(Ca3.d(LU.b(j)));
        sbB3.append(", y=");
        sbB3.append(Ca3.d(LU.c(j)));
        sbB3.append(')');
        return sbB3.toString();
    }
}
