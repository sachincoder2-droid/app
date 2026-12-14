package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: wx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8853wx0 {
    public final List a;
    public final List b;
    public final List c;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C8853wx0() {
        Q50 q50 = Q50.O;
        this(q50, q50, q50);
    }

    public static C8853wx0 a(C8853wx0 c8853wx0, ArrayList arrayList) {
        List list = c8853wx0.a;
        List list2 = c8853wx0.c;
        c8853wx0.getClass();
        return new C8853wx0(list, arrayList, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8853wx0)) {
            return false;
        }
        C8853wx0 c8853wx0 = (C8853wx0) obj;
        return AbstractC2894ag3.b(this.a, c8853wx0.a) && AbstractC2894ag3.b(this.b, c8853wx0.b) && AbstractC2894ag3.b(this.c, c8853wx0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(rows=");
        sb.append(this.a);
        sb.append(", pending=");
        sb.append(this.b);
        sb.append(", savedRelay=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }

    public C8853wx0(List list, List list2, List list3) {
        this.a = list;
        this.b = list2;
        this.c = list3;
    }
}
