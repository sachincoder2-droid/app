package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ux0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8317ux0 {
    public final List a;
    public final List b;
    public final List c;

    public C8317ux0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8317ux0)) {
            return false;
        }
        C8317ux0 c8317ux0 = (C8317ux0) obj;
        return AbstractC2894ag3.b(this.a, c8317ux0.a) && AbstractC2894ag3.b(this.b, c8317ux0.b) && AbstractC2894ag3.b(this.c, c8317ux0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(fetch=");
        sb.append(this.a);
        sb.append(", repost=");
        sb.append(this.b);
        sb.append(", drop=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
