package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Ur2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2152Ur2 {
    public final String a;
    public final boolean b;
    public final List c;
    public final List d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public C2152Ur2(String str, boolean z, List list, List list2) {
        this.a = str;
        this.b = z;
        this.c = list;
        this.d = list2;
        if (list2.isEmpty()) {
            int size = list.size();
            list2 = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                list2.add("ASC");
            }
        }
        this.d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2152Ur2)) {
            return false;
        }
        C2152Ur2 c2152Ur2 = (C2152Ur2) obj;
        if (this.b != c2152Ur2.b || !AbstractC2894ag3.b(this.c, c2152Ur2.c) || !AbstractC2894ag3.b(this.d, c2152Ur2.d)) {
            return false;
        }
        String str = this.a;
        boolean zU = AbstractC8011tn2.u(str, "index_", false);
        String str2 = c2152Ur2.a;
        return zU ? AbstractC8011tn2.u(str2, "index_", false) : str.equals(str2);
    }

    public final int hashCode() {
        String str = this.a;
        return this.d.hashCode() + AbstractC9355yo2.e(this.c, (((AbstractC8011tn2.u(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.b ? 1 : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Index{name='");
        sb.append(this.a);
        sb.append("', unique=");
        sb.append(this.b);
        sb.append(", columns=");
        sb.append(this.c);
        sb.append(", orders=");
        return AbstractC3708dj.m(sb, this.d, "'}");
    }
}
