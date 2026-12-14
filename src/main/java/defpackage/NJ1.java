package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class NJ1 {
    public final double a;
    public final double b;
    public final Double c;
    public final List d;
    public final List e;
    public final double f;

    public NJ1(double d, double d2, Double d3, ArrayList arrayList, ArrayList arrayList2, double d4) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = arrayList;
        this.e = arrayList2;
        this.f = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NJ1)) {
            return false;
        }
        NJ1 nj1 = (NJ1) obj;
        return Double.compare(this.a, nj1.a) == 0 && Double.compare(this.b, nj1.b) == 0 && AbstractC2894ag3.b(this.c, nj1.c) && AbstractC2894ag3.b(this.d, nj1.d) && AbstractC2894ag3.b(this.e, nj1.e) && Double.compare(this.f, nj1.f) == 0;
    }

    public final int hashCode() {
        int iH = AbstractC7055qD2.h(this.b, Double.hashCode(this.a) * 31, 31);
        Double d = this.c;
        return Double.hashCode(this.f) + AbstractC9355yo2.e(this.e, AbstractC9355yo2.e(this.d, (iH + (d == null ? 0 : d.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        return "Totals(investedPriced=" + this.a + ", value=" + this.b + ", pnlPct=" + this.c + ", priced=" + this.d + ", unpriced=" + this.e + ", investedUnpriced=" + this.f + ")";
    }
}
