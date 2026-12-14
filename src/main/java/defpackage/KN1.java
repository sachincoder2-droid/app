package defpackage;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class KN1 extends AbstractC9449z92 {
    public final List c;
    public final List d;
    public final long e;
    public final float f;
    public final int g;

    public KN1(List list, ArrayList arrayList, long j, float f, int i) {
        this.c = list;
        this.d = arrayList;
        this.e = j;
        this.f = f;
        this.g = i;
    }

    @Override // defpackage.AbstractC9449z92
    public final Shader b(long j) {
        float fD;
        float fB;
        long j2 = this.e;
        if (R73.h(j2)) {
            long jH = AbstractC4986iW.h(j);
            fD = C1935Sp1.e(jH);
            fB = C1935Sp1.f(jH);
        } else {
            fD = C1935Sp1.e(j2) == Float.POSITIVE_INFINITY ? C2088Ub2.d(j) : C1935Sp1.e(j2);
            fB = C1935Sp1.f(j2) == Float.POSITIVE_INFINITY ? C2088Ub2.b(j) : C1935Sp1.f(j2);
        }
        long jA = R73.a(fD, fB);
        float fC = this.f;
        if (fC == Float.POSITIVE_INFINITY) {
            fC = C2088Ub2.c(j) / 2;
        }
        List list = this.c;
        List list2 = this.d;
        AbstractC8755wa3.e(list, list2);
        return new RadialGradient(C1935Sp1.e(jA), C1935Sp1.f(jA), fC, AbstractC8755wa3.c(list), AbstractC8755wa3.d(list2, list), Aa3.f(this.g));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KN1)) {
            return false;
        }
        KN1 kn1 = (KN1) obj;
        return AbstractC2894ag3.b(this.c, kn1.c) && AbstractC2894ag3.b(this.d, kn1.d) && C1935Sp1.c(this.e, kn1.e) && this.f == kn1.f && AbstractC6349nb3.b(this.g, kn1.g);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        List list = this.d;
        return Integer.hashCode(this.g) + AbstractC1258Mc0.g(this.f, PU1.b(this.e, (iHashCode + (list != null ? list.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        String str;
        long j = this.e;
        String str2 = "";
        if (R73.g(j)) {
            str = "center=" + ((Object) C1935Sp1.k(j)) + ", ";
        } else {
            str = "";
        }
        float f = this.f;
        if (!Float.isInfinite(f) && !Float.isNaN(f)) {
            str2 = "radius=" + f + ", ";
        }
        return "RadialGradient(colors=" + this.c + ", stops=" + this.d + ", " + str + str2 + "tileMode=" + ((Object) AbstractC6349nb3.d(this.g)) + ')';
    }
}
