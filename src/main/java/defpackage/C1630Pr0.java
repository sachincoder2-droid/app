package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Pr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1630Pr0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final boolean f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final String j;

    public C1630Pr0(String str, String str2, String str3, String str4, C3348cO0 c3348cO0, boolean z, int i, boolean z2, boolean z3, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = c3348cO0;
        this.f = z;
        this.g = i;
        this.h = z2;
        this.i = z3;
        this.j = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1630Pr0)) {
            return false;
        }
        C1630Pr0 c1630Pr0 = (C1630Pr0) obj;
        return AbstractC2894ag3.b(this.a, c1630Pr0.a) && AbstractC2894ag3.b(this.b, c1630Pr0.b) && AbstractC2894ag3.b(this.c, c1630Pr0.c) && AbstractC2894ag3.b(this.d, c1630Pr0.d) && AbstractC2894ag3.b(this.e, c1630Pr0.e) && this.f == c1630Pr0.f && this.g == c1630Pr0.g && this.h == c1630Pr0.h && this.i == c1630Pr0.i && AbstractC2894ag3.b(this.j, c1630Pr0.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC0707Gu0.q(this.g, AbstractC7055qD2.i(AbstractC9355yo2.e(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31, this.f), 31), 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeInfo(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", firmware=");
        sb.append(this.c);
        sb.append(", model=");
        sb.append(this.d);
        sb.append(", channels=");
        sb.append(this.e);
        sb.append(", cloudConnected=");
        sb.append(this.f);
        sb.append(", protocol=");
        sb.append(this.g);
        sb.append(", passwordDefault=");
        sb.append(this.h);
        sb.append(", member=");
        sb.append(this.i);
        sb.append(", bleAddress=");
        return NK.h(sb, this.j, ")");
    }
}
