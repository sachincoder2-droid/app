package defpackage;

/* JADX INFO: renamed from: Zn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2654Zn0 {
    public final float a;
    public final float b;
    public final float c;
    public final long d;
    public final int e;

    public C2654Zn0(float f, float f2, float f3, long j, int i) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = j;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2654Zn0)) {
            return false;
        }
        C2654Zn0 c2654Zn0 = (C2654Zn0) obj;
        return K10.a(this.a, c2654Zn0.a) && K10.a(this.b, c2654Zn0.b) && K10.a(this.c, c2654Zn0.c) && C8427vM.c(this.d, c2654Zn0.d) && this.e == c2654Zn0.e;
    }

    public final int hashCode() {
        int iG = AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
        int i = C8427vM.i;
        return Integer.hashCode(this.e) + PU1.b(this.d, iG, 31);
    }

    public final String toString() {
        String strB = K10.b(this.a);
        String strB2 = K10.b(this.b);
        String strB3 = K10.b(this.c);
        String strI = C8427vM.i(this.d);
        StringBuilder sbN = AbstractC0094Ax.n("GzBlipSpec(left=", strB, ", top=", strB2, ", size=");
        AbstractC0707Gu0.p(sbN, strB3, ", color=", strI, ", delayMs=");
        return AbstractC3708dj.l(sbN, this.e, ")");
    }
}
