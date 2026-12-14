package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UW1 {
    public final TW1 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final NQ1 g;
    public final float h;
    public final boolean i;
    public final String j;

    public UW1(TW1 tw1, float f, float f2, float f3, float f4, float f5, NQ1 nq1, float f6, boolean z, String str) {
        this.a = tw1;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = nq1;
        this.h = f6;
        this.i = z;
        this.j = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UW1)) {
            return false;
        }
        UW1 uw1 = (UW1) obj;
        return this.a == uw1.a && Float.compare(this.b, uw1.b) == 0 && Float.compare(this.c, uw1.c) == 0 && Float.compare(this.d, uw1.d) == 0 && Float.compare(this.e, uw1.e) == 0 && Float.compare(this.f, uw1.f) == 0 && this.g == uw1.g && Float.compare(this.h, uw1.h) == 0 && this.i == uw1.i && AbstractC2894ag3.b(this.j, uw1.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + AbstractC7055qD2.i(AbstractC1258Mc0.g(this.h, (this.g.hashCode() + AbstractC1258Mc0.g(this.f, AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31)) * 31, 31), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RouteDecision(action=");
        sb.append(this.a);
        sb.append(", pDirect=");
        sb.append(this.b);
        sb.append(", alpha=");
        sb.append(this.c);
        sb.append(", pFinal=");
        sb.append(this.d);
        sb.append(", tauHigh=");
        sb.append(this.e);
        sb.append(", tauLow=");
        sb.append(this.f);
        sb.append(", regime=");
        sb.append(this.g);
        sb.append(", engagement=");
        sb.append(this.h);
        sb.append(", hardOpen=");
        sb.append(this.i);
        sb.append(", reason=");
        return NK.h(sb, this.j, ")");
    }
}
