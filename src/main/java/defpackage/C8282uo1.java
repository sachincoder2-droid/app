package defpackage;

/* JADX INFO: renamed from: uo1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8282uo1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final long i;
    public final boolean j;

    public C8282uo1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = j;
        this.j = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8282uo1)) {
            return false;
        }
        C8282uo1 c8282uo1 = (C8282uo1) obj;
        return AbstractC2894ag3.b(this.a, c8282uo1.a) && AbstractC2894ag3.b(this.b, c8282uo1.b) && AbstractC2894ag3.b(this.c, c8282uo1.c) && AbstractC2894ag3.b(this.d, c8282uo1.d) && AbstractC2894ag3.b(this.e, c8282uo1.e) && AbstractC2894ag3.b(this.f, c8282uo1.f) && AbstractC2894ag3.b(this.g, c8282uo1.g) && AbstractC2894ag3.b(this.h, c8282uo1.h) && this.i == c8282uo1.i && this.j == c8282uo1.j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.j) + PU1.b(this.i, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31), this.h, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Notice(id=");
        sb.append(this.a);
        sb.append(", icon=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", body=");
        sb.append(this.d);
        sb.append(", type=");
        sb.append(this.e);
        sb.append(", kind=");
        sb.append(this.f);
        sb.append(", linkUrl=");
        sb.append(this.g);
        sb.append(", linkLabel=");
        sb.append(this.h);
        sb.append(", createdAt=");
        sb.append(this.i);
        sb.append(", read=");
        return PU1.e(sb, this.j, ")");
    }
}
