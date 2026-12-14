package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: Th0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2006Th0 {
    public final String a;
    public final Double b;
    public final Double c;
    public final Double d;
    public final int e;
    public final Set f;
    public final Set g;
    public final Set h;
    public final String i;
    public final boolean j;
    public final Double k;
    public final Double l;

    public C2006Th0(String str, Double d, Double d2, Double d3, int i, Set set, Set set2, Set set3, String str2, boolean z, Double d4, Double d5) {
        this.a = str;
        this.b = d;
        this.c = d2;
        this.d = d3;
        this.e = i;
        this.f = set;
        this.g = set2;
        this.h = set3;
        this.i = str2;
        this.j = z;
        this.k = d4;
        this.l = d5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2006Th0)) {
            return false;
        }
        C2006Th0 c2006Th0 = (C2006Th0) obj;
        return AbstractC2894ag3.b(this.a, c2006Th0.a) && AbstractC2894ag3.b(this.b, c2006Th0.b) && AbstractC2894ag3.b(this.c, c2006Th0.c) && AbstractC2894ag3.b(this.d, c2006Th0.d) && this.e == c2006Th0.e && AbstractC2894ag3.b(this.f, c2006Th0.f) && AbstractC2894ag3.b(this.g, c2006Th0.g) && AbstractC2894ag3.b(this.h, c2006Th0.h) && AbstractC2894ag3.b(this.i, c2006Th0.i) && this.j == c2006Th0.j && AbstractC2894ag3.b(this.k, c2006Th0.k) && AbstractC2894ag3.b(this.l, c2006Th0.l);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.d;
        int i = AbstractC7055qD2.i(AbstractC9355yo2.d((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + AbstractC0707Gu0.q(this.e, (iHashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31, 31)) * 31)) * 31)) * 31, this.i, 31), 31, this.j);
        Double d4 = this.k;
        int iHashCode4 = (i + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.l;
        return iHashCode4 + (d5 != null ? d5.hashCode() : 0);
    }

    public final String toString() {
        return "Entry(id=" + this.a + ", promptPrice=" + this.b + ", completionPrice=" + this.c + ", requestPrice=" + this.d + ", context=" + this.e + ", inputs=" + this.f + ", outputs=" + this.g + ", params=" + this.h + ", expires=" + this.i + ", mustReason=" + this.j + ", intelligence=" + this.k + ", agentic=" + this.l + ")";
    }
}
