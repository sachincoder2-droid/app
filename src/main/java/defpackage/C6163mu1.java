package defpackage;

import java.util.List;

/* JADX INFO: renamed from: mu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6163mu1 {
    public final String a;
    public final String b;
    public final List c;

    public C6163mu1(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6163mu1)) {
            return false;
        }
        C6163mu1 c6163mu1 = (C6163mu1) obj;
        return AbstractC2894ag3.b(this.a, c6163mu1.a) && AbstractC2894ag3.b(this.b, c6163mu1.b) && AbstractC2894ag3.b(this.c, c6163mu1.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Section(title=");
        sb.append(this.a);
        sb.append(", note=");
        sb.append(this.b);
        sb.append(", notices=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
