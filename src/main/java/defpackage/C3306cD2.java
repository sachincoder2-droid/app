package defpackage;

import java.util.List;

/* JADX INFO: renamed from: cD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3306cD2 {
    public final List a;
    public final List b;
    public final int c;
    public final int d;
    public final boolean e;

    public C3306cD2(List list, List list2, int i, int i2, boolean z) {
        this.a = list;
        this.b = list2;
        this.c = i;
        this.d = i2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3306cD2)) {
            return false;
        }
        C3306cD2 c3306cD2 = (C3306cD2) obj;
        return AbstractC2894ag3.b(this.a, c3306cD2.a) && AbstractC2894ag3.b(this.b, c3306cD2.b) && this.c == c3306cD2.c && this.d == c3306cD2.d && this.e == c3306cD2.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shot(photos=");
        sb.append(this.a);
        sb.append(", names=");
        sb.append(this.b);
        sb.append(", unknown=");
        sb.append(this.c);
        sb.append(", ownerHits=");
        sb.append(this.d);
        sb.append(", ownerStoodDown=");
        return PU1.e(sb, this.e, ")");
    }
}
