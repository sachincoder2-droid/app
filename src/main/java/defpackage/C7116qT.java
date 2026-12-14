package defpackage;

import java.util.List;

/* JADX INFO: renamed from: qT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7116qT {
    public final YS a;
    public final EnumC4438gT b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final List h;
    public final String i;
    public final String j;
    public final List k;
    public final List l;

    public C7116qT(YS ys, EnumC4438gT enumC4438gT, String str, int i, String str2, String str3, String str4, List list, String str5, String str6, List list2, List list3) {
        this.a = ys;
        this.b = enumC4438gT;
        this.c = str;
        this.d = i;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = list;
        this.i = str5;
        this.j = str6;
        this.k = list2;
        this.l = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7116qT)) {
            return false;
        }
        C7116qT c7116qT = (C7116qT) obj;
        return this.a == c7116qT.a && this.b == c7116qT.b && AbstractC2894ag3.b(this.c, c7116qT.c) && this.d == c7116qT.d && AbstractC2894ag3.b(this.e, c7116qT.e) && AbstractC2894ag3.b(this.f, c7116qT.f) && AbstractC2894ag3.b(this.g, c7116qT.g) && AbstractC2894ag3.b(this.h, c7116qT.h) && AbstractC2894ag3.b(this.i, c7116qT.i) && AbstractC2894ag3.b(this.j, c7116qT.j) && AbstractC2894ag3.b(this.k, c7116qT.k) && AbstractC2894ag3.b(this.l, c7116qT.l);
    }

    public final int hashCode() {
        return this.l.hashCode() + AbstractC9355yo2.e(this.k, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.e(this.h, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0707Gu0.q(this.d, AbstractC9355yo2.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), 31), this.e, 31), this.f, 31), this.g, 31), 31), this.i, 31), this.j, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParsedItem(kind=");
        sb.append(this.a);
        sb.append(", platform=");
        sb.append(this.b);
        sb.append(", pillar=");
        sb.append(this.c);
        sb.append(", day=");
        sb.append(this.d);
        sb.append(", title=");
        sb.append(this.e);
        sb.append(", hook=");
        sb.append(this.f);
        sb.append(", caption=");
        sb.append(this.g);
        sb.append(", hashtags=");
        sb.append(this.h);
        sb.append(", cta=");
        sb.append(this.i);
        sb.append(", body=");
        sb.append(this.j);
        sb.append(", slides=");
        sb.append(this.k);
        sb.append(", scenes=");
        return AbstractC3708dj.m(sb, this.l, ")");
    }
}
