package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: sH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7604sH0 {
    public final long a;
    public final long b;
    public final Map c;
    public final Double d;
    public final Double e;
    public final Double f;
    public final Double g;
    public final List h;
    public final List i;

    public C7604sH0(long j, long j2, LinkedHashMap linkedHashMap, Double d, Double d2, Double d3, Double d4, List list, ArrayList arrayList) {
        this.a = j;
        this.b = j2;
        this.c = linkedHashMap;
        this.d = d;
        this.e = d2;
        this.f = d3;
        this.g = d4;
        this.h = list;
        this.i = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7604sH0)) {
            return false;
        }
        C7604sH0 c7604sH0 = (C7604sH0) obj;
        return this.a == c7604sH0.a && this.b == c7604sH0.b && AbstractC2894ag3.b(this.c, c7604sH0.c) && AbstractC2894ag3.b(this.d, c7604sH0.d) && AbstractC2894ag3.b(this.e, c7604sH0.e) && AbstractC2894ag3.b(this.f, c7604sH0.f) && AbstractC2894ag3.b(this.g, c7604sH0.g) && AbstractC2894ag3.b(this.h, c7604sH0.h) && AbstractC2894ag3.b(this.i, c7604sH0.i);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + PU1.b(this.b, Long.hashCode(this.a) * 31, 31)) * 31;
        Double d = this.d;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.e;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.f;
        int iHashCode4 = (iHashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.g;
        return this.i.hashCode() + AbstractC9355yo2.e(this.h, (iHashCode4 + (d4 != null ? d4.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Summary(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", totals=");
        sb.append(this.c);
        sb.append(", cpl=");
        sb.append(this.d);
        sb.append(", cpa=");
        sb.append(this.e);
        sb.append(", conversionRate=");
        sb.append(this.f);
        sb.append(", leadRate=");
        sb.append(this.g);
        sb.append(", sources=");
        sb.append(this.h);
        sb.append(", straddling=");
        return AbstractC3708dj.m(sb, this.i, ")");
    }
}
