package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Vo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2244Vo2 {
    public final int a;
    public final int b;
    public final int c;
    public final List d;
    public final List e;
    public final List f;
    public final int g;
    public final int h;
    public final int i;

    public C2244Vo2(int i, int i2, int i3, List list, List list2, List list3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = list;
        this.e = list2;
        this.f = list3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2244Vo2)) {
            return false;
        }
        C2244Vo2 c2244Vo2 = (C2244Vo2) obj;
        return this.a == c2244Vo2.a && this.b == c2244Vo2.b && this.c == c2244Vo2.c && AbstractC2894ag3.b(this.d, c2244Vo2.d) && AbstractC2894ag3.b(this.e, c2244Vo2.e) && AbstractC2894ag3.b(this.f, c2244Vo2.f) && this.g == c2244Vo2.g && this.h == c2244Vo2.h && this.i == c2244Vo2.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + AbstractC0707Gu0.q(this.h, AbstractC0707Gu0.q(this.g, AbstractC9355yo2.e(this.f, AbstractC9355yo2.e(this.e, AbstractC9355yo2.e(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Summary(hours=");
        sb.append(this.a);
        sb.append(", chats=");
        sb.append(this.b);
        sb.append(", replies=");
        sb.append(this.c);
        sb.append(", byKind=");
        sb.append(this.d);
        sb.append(", needOwner=");
        sb.append(this.e);
        sb.append(", helped=");
        sb.append(this.f);
        sb.append(", personal=");
        sb.append(this.g);
        sb.append(", noPack=");
        sb.append(this.h);
        sb.append(", notSent=");
        return AbstractC3708dj.l(sb, this.i, ")");
    }
}
