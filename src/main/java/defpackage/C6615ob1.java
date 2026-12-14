package defpackage;

import java.util.List;

/* JADX INFO: renamed from: ob1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6615ob1 {
    public final String a;
    public final String b;
    public final List c;

    public C6615ob1(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6615ob1)) {
            return false;
        }
        C6615ob1 c6615ob1 = (C6615ob1) obj;
        return AbstractC2894ag3.b(this.a, c6615ob1.a) && AbstractC2894ag3.b(this.b, c6615ob1.b) && AbstractC2894ag3.b(this.c, c6615ob1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Page(route=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", words=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
