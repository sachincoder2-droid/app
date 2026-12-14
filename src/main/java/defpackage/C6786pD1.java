package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: pD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6786pD1 {
    public final String a;
    public final String b;
    public final List c;
    public final int d;
    public final int e;
    public final int f;

    public C6786pD1(String str, String str2, ArrayList arrayList, int i, int i2, int i3) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6786pD1)) {
            return false;
        }
        C6786pD1 c6786pD1 = (C6786pD1) obj;
        return AbstractC2894ag3.b(this.a, c6786pD1.a) && AbstractC2894ag3.b(this.b, c6786pD1.b) && AbstractC2894ag3.b(this.c, c6786pD1.c) && this.d == c6786pD1.d && this.e == c6786pD1.e && this.f == c6786pD1.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC9355yo2.e(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoFaces(name=");
        sb.append(this.a);
        sb.append(", path=");
        sb.append(this.b);
        sb.append(", sure=");
        sb.append(this.c);
        sb.append(", unsure=");
        sb.append(this.d);
        sb.append(", unknown=");
        sb.append(this.e);
        sb.append(", tooSmall=");
        return AbstractC3708dj.l(sb, this.f, ")");
    }
}
