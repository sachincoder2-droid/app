package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BI {
    public final String a;
    public final String b;
    public final List c;

    public BI(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BI)) {
            return false;
        }
        BI bi = (BI) obj;
        return AbstractC2894ag3.b(this.a, bi.a) && AbstractC2894ag3.b(this.b, bi.b) && AbstractC2894ag3.b(this.c, bi.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Lesson(id=");
        sb.append(this.a);
        sb.append(", icon=");
        sb.append(this.b);
        sb.append(", steps=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
