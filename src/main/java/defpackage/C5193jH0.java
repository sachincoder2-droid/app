package defpackage;

import java.util.List;

/* JADX INFO: renamed from: jH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5193jH0 {
    public final List a;
    public final List b;
    public final List c;
    public final int d;
    public final int e;
    public final String f;
    public final boolean g;
    public final String h;

    public C5193jH0(List list, List list2, List list3, int i, int i2, String str, boolean z, String str2) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = i;
        this.e = i2;
        this.f = str;
        this.g = z;
        this.h = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5193jH0)) {
            return false;
        }
        C5193jH0 c5193jH0 = (C5193jH0) obj;
        return AbstractC2894ag3.b(this.a, c5193jH0.a) && AbstractC2894ag3.b(this.b, c5193jH0.b) && AbstractC2894ag3.b(this.c, c5193jH0.c) && this.d == c5193jH0.d && this.e == c5193jH0.e && AbstractC2894ag3.b(this.f, c5193jH0.f) && this.g == c5193jH0.g && AbstractC2894ag3.b(this.h, c5193jH0.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC9355yo2.e(this.c, AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), this.f, 31), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Parsed(rows=");
        sb.append(this.a);
        sb.append(", mapped=");
        sb.append(this.b);
        sb.append(", ignored=");
        sb.append(this.c);
        sb.append(", badLines=");
        sb.append(this.d);
        sb.append(", badCells=");
        sb.append(this.e);
        sb.append(", header=");
        sb.append(this.f);
        sb.append(", truncated=");
        sb.append(this.g);
        sb.append(", problem=");
        return NK.h(sb, this.h, ")");
    }
}
