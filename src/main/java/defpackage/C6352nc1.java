package defpackage;

import java.util.List;

/* JADX INFO: renamed from: nc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6352nc1 {
    public final String a;
    public final List b;
    public final int c;
    public final int d;
    public final String e;

    public C6352nc1(int i, int i2, String str, String str2, List list) {
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6352nc1)) {
            return false;
        }
        C6352nc1 c6352nc1 = (C6352nc1) obj;
        return AbstractC2894ag3.b(this.a, c6352nc1.a) && AbstractC2894ag3.b(this.b, c6352nc1.b) && this.c == c6352nc1.c && this.d == c6352nc1.d && AbstractC2894ag3.b(this.e, c6352nc1.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(state=");
        sb.append(this.a);
        sb.append(", offers=");
        sb.append(this.b);
        sb.append(", maxSites=");
        sb.append(this.c);
        sb.append(", dbMb=");
        sb.append(this.d);
        sb.append(", buyUrl=");
        return NK.h(sb, this.e, ")");
    }
}
