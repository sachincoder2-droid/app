package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class EN0 extends AbstractC9449z92 {
    public final List c;
    public final List d;
    public final long e;
    public final long f;
    public final int g;

    public EN0(List list, ArrayList arrayList, long j, long j2, int i) {
        this.c = list;
        this.d = arrayList;
        this.e = j;
        this.f = j2;
        this.g = i;
    }

    @Override // defpackage.AbstractC9449z92
    public final Shader b(long j) {
        long j2 = this.e;
        float fD = C1935Sp1.e(j2) == Float.POSITIVE_INFINITY ? C2088Ub2.d(j) : C1935Sp1.e(j2);
        float fB = C1935Sp1.f(j2) == Float.POSITIVE_INFINITY ? C2088Ub2.b(j) : C1935Sp1.f(j2);
        long j3 = this.f;
        float fD2 = C1935Sp1.e(j3) == Float.POSITIVE_INFINITY ? C2088Ub2.d(j) : C1935Sp1.e(j3);
        float fB2 = C1935Sp1.f(j3) == Float.POSITIVE_INFINITY ? C2088Ub2.b(j) : C1935Sp1.f(j3);
        long jA = R73.a(fD, fB);
        long jA2 = R73.a(fD2, fB2);
        List list = this.c;
        List list2 = this.d;
        AbstractC8755wa3.e(list, list2);
        return new LinearGradient(C1935Sp1.e(jA), C1935Sp1.f(jA), C1935Sp1.e(jA2), C1935Sp1.f(jA2), AbstractC8755wa3.c(list), AbstractC8755wa3.d(list2, list), Aa3.f(this.g));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EN0)) {
            return false;
        }
        EN0 en0 = (EN0) obj;
        return AbstractC2894ag3.b(this.c, en0.c) && AbstractC2894ag3.b(this.d, en0.d) && C1935Sp1.c(this.e, en0.e) && C1935Sp1.c(this.f, en0.f) && AbstractC6349nb3.b(this.g, en0.g);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        List list = this.d;
        return Integer.hashCode(this.g) + PU1.b(this.f, PU1.b(this.e, (iHashCode + (list != null ? list.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        String str;
        long j = this.e;
        String str2 = "";
        if (R73.f(j)) {
            str = "start=" + ((Object) C1935Sp1.k(j)) + ", ";
        } else {
            str = "";
        }
        long j2 = this.f;
        if (R73.f(j2)) {
            str2 = "end=" + ((Object) C1935Sp1.k(j2)) + ", ";
        }
        return "LinearGradient(colors=" + this.c + ", stops=" + this.d + ", " + str + str2 + "tileMode=" + ((Object) AbstractC6349nb3.d(this.g)) + ')';
    }
}
