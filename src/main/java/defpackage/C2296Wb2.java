package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Wb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2296Wb2 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final List e;

    public C2296Wb2(int i, int i2, String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = list;
    }

    public final String a() {
        return this.c + "x" + this.d;
    }

    public final double b() {
        return ((double) this.c) / ((double) this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2296Wb2)) {
            return false;
        }
        C2296Wb2 c2296Wb2 = (C2296Wb2) obj;
        return AbstractC2894ag3.b(this.a, c2296Wb2.a) && AbstractC2894ag3.b(this.b, c2296Wb2.b) && this.c == c2296Wb2.c && this.d == c2296Wb2.d && AbstractC2894ag3.b(this.e, c2296Wb2.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SizeSpec(key=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", width=");
        sb.append(this.c);
        sb.append(", height=");
        sb.append(this.d);
        sb.append(", aliases=");
        return AbstractC3708dj.m(sb, this.e, ")");
    }

    public /* synthetic */ C2296Wb2(int i, int i2, String str, String str2) {
        this(i, i2, str, str2, Q50.O);
    }
}
