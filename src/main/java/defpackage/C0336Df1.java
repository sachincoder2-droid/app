package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Df1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0336Df1 {
    public final String a;
    public final boolean b;
    public final List c;
    public final long d;
    public final long e;
    public final String f;
    public final boolean g;

    public C0336Df1(String str, boolean z, List list, long j, long j2, String str2, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = list;
        this.d = j;
        this.e = j2;
        this.f = str2;
        this.g = z2;
    }

    public static C0336Df1 a(C0336Df1 c0336Df1, String str, List list, long j, boolean z, int i) {
        return new C0336Df1((i & 1) != 0 ? c0336Df1.a : str, c0336Df1.b, list, c0336Df1.d, j, c0336Df1.f, (i & 64) != 0 ? c0336Df1.g : z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0336Df1)) {
            return false;
        }
        C0336Df1 c0336Df1 = (C0336Df1) obj;
        return AbstractC2894ag3.b(this.a, c0336Df1.a) && this.b == c0336Df1.b && AbstractC2894ag3.b(this.c, c0336Df1.c) && this.d == c0336Df1.d && this.e == c0336Df1.e && AbstractC2894ag3.b(this.f, c0336Df1.f) && this.g == c0336Df1.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC9355yo2.d(PU1.b(this.e, PU1.b(this.d, AbstractC9355yo2.e(this.c, AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b), 31), 31), 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pending(sender=");
        sb.append(this.a);
        sb.append(", business=");
        sb.append(this.b);
        sb.append(", texts=");
        sb.append(this.c);
        sb.append(", firstAt=");
        sb.append(this.d);
        sb.append(", lastAt=");
        sb.append(this.e);
        sb.append(", app=");
        sb.append(this.f);
        sb.append(", withheld=");
        return PU1.e(sb, this.g, ")");
    }
}
