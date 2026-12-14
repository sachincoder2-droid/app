package defpackage;

import java.util.List;

/* JADX INFO: renamed from: lu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5895lu1 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;
    public final List f;

    public C5895lu1(String str, String str2, String str3, List list, List list2, List list3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
        this.f = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5895lu1)) {
            return false;
        }
        C5895lu1 c5895lu1 = (C5895lu1) obj;
        return AbstractC2894ag3.b(this.a, c5895lu1.a) && AbstractC2894ag3.b(this.b, c5895lu1.b) && AbstractC2894ag3.b(this.c, c5895lu1.c) && AbstractC2894ag3.b(this.d, c5895lu1.d) && AbstractC2894ag3.b(this.e, c5895lu1.e) && AbstractC2894ag3.b(this.f, c5895lu1.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC9355yo2.e(this.e, AbstractC9355yo2.e(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Notice(name=");
        sb.append(this.a);
        sb.append(", credit=");
        sb.append(this.b);
        sb.append(", licence=");
        sb.append(this.c);
        sb.append(", notes=");
        sb.append(this.d);
        sb.append(", links=");
        sb.append(this.e);
        sb.append(", texts=");
        return AbstractC3708dj.m(sb, this.f, ")");
    }
}
