package defpackage;

import java.util.List;

/* JADX INFO: renamed from: bb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3134bb0 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;

    public C3134bb0(String str, String str2, String str3, List list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3134bb0)) {
            return false;
        }
        C3134bb0 c3134bb0 = (C3134bb0) obj;
        return AbstractC2894ag3.b(this.a, c3134bb0.a) && AbstractC2894ag3.b(this.b, c3134bb0.b) && AbstractC2894ag3.b(this.c, c3134bb0.c) && AbstractC2894ag3.b(this.d, c3134bb0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Person(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", role=");
        sb.append(this.c);
        sb.append(", prints=");
        return AbstractC3708dj.m(sb, this.d, ")");
    }
}
