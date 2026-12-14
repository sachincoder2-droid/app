package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Jf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0958Jf {
    public final String a;
    public final String b;
    public final List c;

    public C0958Jf(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0958Jf)) {
            return false;
        }
        C0958Jf c0958Jf = (C0958Jf) obj;
        return AbstractC2894ag3.b(this.a, c0958Jf.a) && AbstractC2894ag3.b(this.b, c0958Jf.b) && AbstractC2894ag3.b(this.c, c0958Jf.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatApp(pkg=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", sendLabels=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
