package defpackage;

/* JADX INFO: renamed from: ev1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4025ev1 {
    public final Double a;
    public final Double b;
    public final Long c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public C4025ev1(Double d, Double d2, Long l, String str, String str2, String str3, String str4) {
        this.a = d;
        this.b = d2;
        this.c = l;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4025ev1)) {
            return false;
        }
        C4025ev1 c4025ev1 = (C4025ev1) obj;
        return AbstractC2894ag3.b(this.a, c4025ev1.a) && AbstractC2894ag3.b(this.b, c4025ev1.b) && AbstractC2894ag3.b(this.c, c4025ev1.c) && AbstractC2894ag3.b(this.d, c4025ev1.d) && AbstractC2894ag3.b(this.e, c4025ev1.e) && AbstractC2894ag3.b(this.f, c4025ev1.f) && AbstractC2894ag3.b(this.g, c4025ev1.g);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.b;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Long l = this.c;
        return this.g.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31, this.d, 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpsPlaceInfo(lat=");
        sb.append(this.a);
        sb.append(", lon=");
        sb.append(this.b);
        sb.append(", fixAgeSec=");
        sb.append(this.c);
        sb.append(", area=");
        sb.append(this.d);
        sb.append(", country=");
        sb.append(this.e);
        sb.append(", carrier=");
        sb.append(this.f);
        sb.append(", netType=");
        return NK.h(sb, this.g, ")");
    }
}
