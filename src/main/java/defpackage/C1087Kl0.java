package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Kl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1087Kl0 {
    public final List a;
    public final List b;
    public final List c;
    public final boolean d;

    public C1087Kl0(List list, List list2, List list3, boolean z) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = z;
    }

    public final int a() {
        return this.c.size() + this.b.size() + this.a.size();
    }

    public final boolean b() {
        return this.a.isEmpty() && this.b.isEmpty() && this.c.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1087Kl0)) {
            return false;
        }
        C1087Kl0 c1087Kl0 = (C1087Kl0) obj;
        return AbstractC2894ag3.b(this.a, c1087Kl0.a) && AbstractC2894ag3.b(this.b, c1087Kl0.b) && AbstractC2894ag3.b(this.c, c1087Kl0.c) && this.d == c1087Kl0.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC9355yo2.e(this.c, AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Changes(added=" + this.a + ", modified=" + this.b + ", deleted=" + this.c + ", tooManyFiles=" + this.d + ")";
    }
}
