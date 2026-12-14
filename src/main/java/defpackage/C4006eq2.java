package defpackage;

import android.graphics.Shader;
import android.graphics.SweepGradient;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: eq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4006eq2 extends AbstractC9449z92 {
    public final long c;
    public final List d;
    public final List e;

    public C4006eq2(long j, List list, ArrayList arrayList) {
        this.c = j;
        this.d = list;
        this.e = arrayList;
    }

    @Override // defpackage.AbstractC9449z92
    public final Shader b(long j) {
        long jA;
        long j2 = this.c;
        if (R73.h(j2)) {
            jA = AbstractC4986iW.h(j);
        } else {
            jA = R73.a(C1935Sp1.e(j2) == Float.POSITIVE_INFINITY ? C2088Ub2.d(j) : C1935Sp1.e(j2), C1935Sp1.f(j2) == Float.POSITIVE_INFINITY ? C2088Ub2.b(j) : C1935Sp1.f(j2));
        }
        List list = this.d;
        List list2 = this.e;
        AbstractC8755wa3.e(list, list2);
        return new SweepGradient(C1935Sp1.e(jA), C1935Sp1.f(jA), AbstractC8755wa3.c(list), AbstractC8755wa3.d(list2, list));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4006eq2)) {
            return false;
        }
        C4006eq2 c4006eq2 = (C4006eq2) obj;
        return C1935Sp1.c(this.c, c4006eq2.c) && AbstractC2894ag3.b(this.d, c4006eq2.d) && AbstractC2894ag3.b(this.e, c4006eq2.e);
    }

    public final int hashCode() {
        int iE = AbstractC9355yo2.e(this.d, Long.hashCode(this.c) * 31, 31);
        List list = this.e;
        return iE + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str;
        long j = this.c;
        if (R73.g(j)) {
            str = "center=" + ((Object) C1935Sp1.k(j)) + ", ";
        } else {
            str = "";
        }
        StringBuilder sbB = AbstractC2868ab2.b("SweepGradient(", str, "colors=");
        sbB.append(this.d);
        sbB.append(", stops=");
        sbB.append(this.e);
        sbB.append(')');
        return sbB.toString();
    }
}
