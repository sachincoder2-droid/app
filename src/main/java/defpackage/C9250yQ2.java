package defpackage;

import java.util.List;

/* JADX INFO: renamed from: yQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9250yQ2 {
    public final List a;
    public final List b;

    public C9250yQ2(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9250yQ2)) {
            return false;
        }
        C9250yQ2 c9250yQ2 = (C9250yQ2) obj;
        return AbstractC2894ag3.b(this.a, c9250yQ2.a) && AbstractC2894ag3.b(this.b, c9250yQ2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Facts(today=" + this.a + ", yesterday=" + this.b + ")";
    }
}
