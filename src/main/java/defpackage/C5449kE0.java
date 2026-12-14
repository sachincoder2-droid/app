package defpackage;

import java.util.List;

/* JADX INFO: renamed from: kE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5449kE0 {
    public final String a;
    public final int b;
    public final String c;
    public final int d;
    public final List e;
    public final String f;
    public final double g;
    public final boolean h;
    public final String i;
    public final String j;

    public C5449kE0(String str, int i, String str2, int i2, List list, String str3, double d, boolean z, String str4, String str5) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = i2;
        this.e = list;
        this.f = str3;
        this.g = d;
        this.h = z;
        this.i = str4;
        this.j = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5449kE0)) {
            return false;
        }
        C5449kE0 c5449kE0 = (C5449kE0) obj;
        return AbstractC2894ag3.b(this.a, c5449kE0.a) && this.b == c5449kE0.b && AbstractC2894ag3.b(this.c, c5449kE0.c) && this.d == c5449kE0.d && AbstractC2894ag3.b(this.e, c5449kE0.e) && AbstractC2894ag3.b(this.f, c5449kE0.f) && Double.compare(this.g, c5449kE0.g) == 0 && this.h == c5449kE0.h && AbstractC2894ag3.b(this.i, c5449kE0.i) && AbstractC2894ag3.b(this.j, c5449kE0.j);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC7055qD2.h(this.g, AbstractC9355yo2.d(AbstractC9355yo2.e(this.e, AbstractC0707Gu0.q(this.d, AbstractC9355yo2.d(AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), this.c, 31), 31), 31), this.f, 31), 31), 31, this.h), this.i, 31);
        String str = this.j;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JobUpdate(jobId=");
        sb.append(this.a);
        sb.append(", seq=");
        sb.append(this.b);
        sb.append(", state=");
        sb.append(this.c);
        sb.append(", steps=");
        sb.append(this.d);
        sb.append(", last=");
        sb.append(this.e);
        sb.append(", text=");
        sb.append(this.f);
        sb.append(", tookSec=");
        sb.append(this.g);
        sb.append(", told=");
        sb.append(this.h);
        sb.append(", task=");
        sb.append(this.i);
        sb.append(", toldReq=");
        return NK.h(sb, this.j, ")");
    }
}
