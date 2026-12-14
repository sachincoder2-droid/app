package defpackage;

import java.util.List;

/* JADX INFO: renamed from: mC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5979mC2 {
    public final String a;
    public final String b;
    public final List c;
    public final String d;
    public final int e;
    public final boolean f;
    public final boolean g;

    public C5979mC2(String str, String str2, List list, String str3, int i, boolean z, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
        this.e = i;
        this.f = z;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5979mC2)) {
            return false;
        }
        C5979mC2 c5979mC2 = (C5979mC2) obj;
        return AbstractC2894ag3.b(this.a, c5979mC2.a) && AbstractC2894ag3.b(this.b, c5979mC2.b) && AbstractC2894ag3.b(this.c, c5979mC2.c) && AbstractC2894ag3.b(this.d, c5979mC2.d) && this.e == c5979mC2.e && this.f == c5979mC2.f && this.g == c5979mC2.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC7055qD2.i(AbstractC0707Gu0.j(this.e, AbstractC9355yo2.d(AbstractC9355yo2.e(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31), 31), 31, this.f);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ToolMeta(name=");
        sb.append(this.a);
        sb.append(", category=");
        sb.append(this.b);
        sb.append(", keywords=");
        sb.append(this.c);
        sb.append(", summary=");
        sb.append(this.d);
        sb.append(", latencyClass=");
        int i = this.e;
        if (i == 1) {
            str = "FAST";
        } else if (i != 2) {
            str = i != 3 ? "null" : "LONG";
        } else {
            str = "SLOW";
        }
        sb.append(str);
        sb.append(", pinned=");
        sb.append(this.f);
        sb.append(", sensitive=");
        return PU1.e(sb, this.g, ")");
    }
}
