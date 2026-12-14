package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Cd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0223Cd0 {
    public final String a;
    public final String b;
    public final List c;

    public C0223Cd0(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0223Cd0)) {
            return false;
        }
        C0223Cd0 c0223Cd0 = (C0223Cd0) obj;
        return AbstractC2894ag3.b(this.a, c0223Cd0.a) && AbstractC2894ag3.b(this.b, c0223Cd0.b) && AbstractC2894ag3.b(this.c, c0223Cd0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finding(question=");
        sb.append(this.a);
        sb.append(", summary=");
        sb.append(this.b);
        sb.append(", sources=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
