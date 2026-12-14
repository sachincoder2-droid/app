package defpackage;

import java.util.List;

/* JADX INFO: renamed from: uQ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8177uQ1 {
    public final boolean a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final int f;
    public final double g;
    public final double h;
    public final double i;
    public final List j;

    public C8177uQ1(boolean z, int i, int i2, String str, String str2, int i3, double d, double d2, double d3, C3348cO0 c3348cO0) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = str2;
        this.f = i3;
        this.g = d;
        this.h = d2;
        this.i = d3;
        this.j = c3348cO0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8177uQ1)) {
            return false;
        }
        C8177uQ1 c8177uQ1 = (C8177uQ1) obj;
        return this.a == c8177uQ1.a && this.b == c8177uQ1.b && this.c == c8177uQ1.c && AbstractC2894ag3.b(this.d, c8177uQ1.d) && AbstractC2894ag3.b(this.e, c8177uQ1.e) && this.f == c8177uQ1.f && Double.compare(this.g, c8177uQ1.g) == 0 && Double.compare(this.h, c8177uQ1.h) == 0 && Double.compare(this.i, c8177uQ1.i) == 0 && AbstractC2894ag3.b(this.j, c8177uQ1.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + AbstractC7055qD2.h(this.i, AbstractC7055qD2.h(this.h, AbstractC7055qD2.h(this.g, AbstractC0707Gu0.q(this.f, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Boolean.hashCode(this.a) * 31, 31), 31), this.d, 31), this.e, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReferralInfo(enabled=");
        sb.append(this.a);
        sb.append(", percent=");
        sb.append(this.b);
        sb.append(", minPayout=");
        sb.append(this.c);
        sb.append(", code=");
        sb.append(this.d);
        sb.append(", link=");
        sb.append(this.e);
        sb.append(", count=");
        sb.append(this.f);
        sb.append(", pending=");
        sb.append(this.g);
        sb.append(", approved=");
        sb.append(this.h);
        sb.append(", paid=");
        sb.append(this.i);
        sb.append(", recent=");
        return AbstractC3708dj.m(sb, this.j, ")");
    }
}
