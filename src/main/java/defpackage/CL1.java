package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CL1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final List f;

    public CL1(String str, String str2, String str3, String str4, long j, List list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = list;
    }

    public static CL1 a(CL1 cl1, long j, List list, int i) {
        if ((i & 16) != 0) {
            j = cl1.e;
        }
        long j2 = j;
        if ((i & 32) != 0) {
            list = cl1.f;
        }
        return new CL1(cl1.a, cl1.b, cl1.c, cl1.d, j2, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CL1)) {
            return false;
        }
        CL1 cl1 = (CL1) obj;
        return AbstractC2894ag3.b(this.a, cl1.a) && AbstractC2894ag3.b(this.b, cl1.b) && AbstractC2894ag3.b(this.c, cl1.c) && AbstractC2894ag3.b(this.d, cl1.d) && this.e == cl1.e && AbstractC2894ag3.b(this.f, cl1.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + PU1.b(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Field(key=");
        sb.append(this.a);
        sb.append(", value=");
        sb.append(this.b);
        sb.append(", source=");
        sb.append(this.c);
        sb.append(", sourceRef=");
        sb.append(this.d);
        sb.append(", at=");
        sb.append(this.e);
        sb.append(", history=");
        return AbstractC3708dj.m(sb, this.f, ")");
    }
}
