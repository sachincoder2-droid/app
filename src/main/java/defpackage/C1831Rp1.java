package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Rp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1831Rp1 {
    public final String a;
    public final List b;

    public C1831Rp1(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1831Rp1)) {
            return false;
        }
        C1831Rp1 c1831Rp1 = (C1831Rp1) obj;
        return AbstractC2894ag3.b(this.a, c1831Rp1.a) && AbstractC2894ag3.b(this.b, c1831Rp1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(title=" + this.a + ", bullets=" + this.b + ")";
    }
}
