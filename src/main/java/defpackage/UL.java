package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class UL {
    public final List a;
    public final List b;
    public final List c;

    public UL(List list, ArrayList arrayList, List list2) {
        this.a = list;
        this.b = arrayList;
        this.c = list2;
    }

    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UL)) {
            return false;
        }
        UL ul = (UL) obj;
        return AbstractC2894ag3.b(this.a, ul.a) && AbstractC2894ag3.b(this.b, ul.b) && AbstractC2894ag3.b(this.c, ul.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Applied(written=");
        sb.append(this.a);
        sb.append(", failed=");
        sb.append(this.b);
        sb.append(", repaired=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
