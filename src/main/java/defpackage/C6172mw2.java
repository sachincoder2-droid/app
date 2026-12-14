package defpackage;

import java.util.List;

/* JADX INFO: renamed from: mw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6172mw2 {
    public final String a;
    public final List b;
    public final long c;

    public C6172mw2(long j, String str, List list) {
        this.a = str;
        this.b = list;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6172mw2)) {
            return false;
        }
        C6172mw2 c6172mw2 = (C6172mw2) obj;
        return AbstractC2894ag3.b(this.a, c6172mw2.a) && AbstractC2894ag3.b(this.b, c6172mw2.b) && this.c == c6172mw2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Line(text=");
        sb.append(this.a);
        sb.append(", spans=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
