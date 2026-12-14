package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Xx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2487Xx1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String g;
    public final String h;
    public final String i;
    public final List j;
    public final List k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final List p;
    public final List q;
    public final int r;
    public final int s;
    public final String t;
    public final int u;
    public final List v;
    public final boolean w;
    public final boolean x;

    public C2487Xx1(String str, String str2, String str3, String str4, String str5, boolean z, String str6, String str7, String str8, ArrayList arrayList, ArrayList arrayList2, int i, int i2, int i3, int i4, List list, List list2, int i5, int i6, String str9, int i7, ArrayList arrayList3, boolean z2, boolean z3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = z;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = arrayList;
        this.k = arrayList2;
        this.l = i;
        this.m = i2;
        this.n = i3;
        this.o = i4;
        this.p = list;
        this.q = list2;
        this.r = i5;
        this.s = i6;
        this.t = str9;
        this.u = i7;
        this.v = arrayList3;
        this.w = z2;
        this.x = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2487Xx1)) {
            return false;
        }
        C2487Xx1 c2487Xx1 = (C2487Xx1) obj;
        return AbstractC2894ag3.b(this.a, c2487Xx1.a) && AbstractC2894ag3.b(this.b, c2487Xx1.b) && AbstractC2894ag3.b(this.c, c2487Xx1.c) && AbstractC2894ag3.b(this.d, c2487Xx1.d) && AbstractC2894ag3.b(this.e, c2487Xx1.e) && this.f == c2487Xx1.f && AbstractC2894ag3.b(this.g, c2487Xx1.g) && AbstractC2894ag3.b(this.h, c2487Xx1.h) && AbstractC2894ag3.b(this.i, c2487Xx1.i) && AbstractC2894ag3.b(this.j, c2487Xx1.j) && AbstractC2894ag3.b(this.k, c2487Xx1.k) && this.l == c2487Xx1.l && this.m == c2487Xx1.m && this.n == c2487Xx1.n && this.o == c2487Xx1.o && AbstractC2894ag3.b(this.p, c2487Xx1.p) && AbstractC2894ag3.b(this.q, c2487Xx1.q) && this.r == c2487Xx1.r && this.s == c2487Xx1.s && AbstractC2894ag3.b(this.t, c2487Xx1.t) && this.u == c2487Xx1.u && AbstractC2894ag3.b(this.v, c2487Xx1.v) && this.w == c2487Xx1.w && this.x == c2487Xx1.x;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.x) + AbstractC7055qD2.i(AbstractC9355yo2.e(this.v, AbstractC0707Gu0.q(this.u, AbstractC9355yo2.d(AbstractC0707Gu0.q(this.s, AbstractC0707Gu0.q(this.r, AbstractC9355yo2.e(this.q, AbstractC9355yo2.e(this.p, AbstractC0707Gu0.q(this.o, AbstractC0707Gu0.q(this.n, AbstractC0707Gu0.q(this.m, AbstractC0707Gu0.q(this.l, AbstractC9355yo2.e(this.k, AbstractC9355yo2.e(this.j, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), 31, this.f), this.g, 31), this.h, 31), this.i, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), this.t, 31), 31), 31), 31, this.w);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PageFacts(title=");
        sb.append(this.a);
        sb.append(", metaDescription=");
        sb.append(this.b);
        sb.append(", metaRobots=");
        sb.append(this.c);
        sb.append(", canonical=");
        sb.append(this.d);
        sb.append(", lang=");
        sb.append(this.e);
        sb.append(", hasViewport=");
        sb.append(this.f);
        sb.append(", ogTitle=");
        sb.append(this.g);
        sb.append(", ogDescription=");
        sb.append(this.h);
        sb.append(", ogImage=");
        sb.append(this.i);
        sb.append(", h1=");
        sb.append(this.j);
        sb.append(", h2=");
        sb.append(this.k);
        sb.append(", imageCount=");
        sb.append(this.l);
        sb.append(", imagesMissingAlt=");
        sb.append(this.m);
        sb.append(", internalLinks=");
        sb.append(this.n);
        sb.append(", externalLinks=");
        sb.append(this.o);
        sb.append(", links=");
        sb.append(this.p);
        sb.append(", jsonLdTypes=");
        sb.append(this.q);
        sb.append(", hreflangCount=");
        sb.append(this.r);
        sb.append(", wordCount=");
        sb.append(this.s);
        sb.append(", text=");
        sb.append(this.t);
        sb.append(", formCount=");
        sb.append(this.u);
        sb.append(", actionTexts=");
        sb.append(this.v);
        sb.append(", hasTelLink=");
        sb.append(this.w);
        sb.append(", hasWhatsAppLink=");
        return PU1.e(sb, this.x, ")");
    }
}
