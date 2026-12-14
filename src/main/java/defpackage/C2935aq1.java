package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: aq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2935aq1 {
    public final int a;
    public final long b;
    public final int c;
    public final int d;
    public final List e;
    public final boolean f;

    public C2935aq1(int i, long j, int i2, int i3, ArrayList arrayList, boolean z) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = i3;
        this.e = arrayList;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2935aq1)) {
            return false;
        }
        C2935aq1 c2935aq1 = (C2935aq1) obj;
        return this.a == c2935aq1.a && this.b == c2935aq1.b && this.c == c2935aq1.c && this.d == c2935aq1.d && AbstractC2894ag3.b(this.e, c2935aq1.e) && this.f == c2935aq1.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC9355yo2.e(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, PU1.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Page(headerType=");
        sb.append(this.a);
        sb.append(", granule=");
        sb.append(this.b);
        sb.append(", serial=");
        sb.append(this.c);
        sb.append(", sequence=");
        sb.append(this.d);
        sb.append(", packets=");
        sb.append(this.e);
        sb.append(", crcOk=");
        return PU1.e(sb, this.f, ")");
    }
}
