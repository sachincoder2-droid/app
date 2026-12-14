package defpackage;

import java.util.List;

/* JADX INFO: renamed from: z02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9404z02 {
    public final String a;
    public final List b;
    public final List c;

    public C9404z02(String str, List list, List list2) {
        this.a = str;
        this.b = list;
        this.c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9404z02)) {
            return false;
        }
        C9404z02 c9404z02 = (C9404z02) obj;
        return AbstractC2894ag3.b(this.a, c9404z02.a) && AbstractC2894ag3.b(this.b, c9404z02.b) && AbstractC2894ag3.b(this.c, c9404z02.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(title=");
        sb.append(this.a);
        sb.append(", outline=");
        sb.append(this.b);
        sb.append(", queries=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
