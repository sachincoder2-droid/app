package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class RW2 {
    public final String a;
    public final String b;
    public final List c;

    public RW2(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RW2)) {
            return false;
        }
        RW2 rw2 = (RW2) obj;
        return AbstractC2894ag3.b(this.a, rw2.a) && AbstractC2894ag3.b(this.b, rw2.b) && AbstractC2894ag3.b(this.c, rw2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Attr(subject=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", value=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
