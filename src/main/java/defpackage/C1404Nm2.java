package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Nm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1404Nm2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final List f;
    public final String g;
    public final String h;

    public C1404Nm2(String str, String str2, String str3, String str4, long j, List list, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = list;
        this.g = str5;
        this.h = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1404Nm2)) {
            return false;
        }
        C1404Nm2 c1404Nm2 = (C1404Nm2) obj;
        return AbstractC2894ag3.b(this.a, c1404Nm2.a) && AbstractC2894ag3.b(this.b, c1404Nm2.b) && AbstractC2894ag3.b(this.c, c1404Nm2.c) && AbstractC2894ag3.b(this.d, c1404Nm2.d) && this.e == c1404Nm2.e && AbstractC2894ag3.b(this.f, c1404Nm2.f) && AbstractC2894ag3.b(this.g, c1404Nm2.g) && AbstractC2894ag3.b(this.h, c1404Nm2.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.e(this.f, PU1.b(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StoredPerson(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", role=");
        sb.append(this.c);
        sb.append(", model=");
        sb.append(this.d);
        sb.append(", createdAt=");
        sb.append(this.e);
        sb.append(", prints=");
        sb.append(this.f);
        sb.append(", contactName=");
        sb.append(this.g);
        sb.append(", phone=");
        return NK.h(sb, this.h, ")");
    }
}
