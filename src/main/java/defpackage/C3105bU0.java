package defpackage;

import java.util.List;

/* JADX INFO: renamed from: bU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3105bU0 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final long e;
    public final List f;

    public C3105bU0(String str, String str2, String str3, List list, long j, List list2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = j;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3105bU0)) {
            return false;
        }
        C3105bU0 c3105bU0 = (C3105bU0) obj;
        return AbstractC2894ag3.b(this.a, c3105bU0.a) && AbstractC2894ag3.b(this.b, c3105bU0.b) && AbstractC2894ag3.b(this.c, c3105bU0.c) && AbstractC2894ag3.b(this.d, c3105bU0.d) && this.e == c3105bU0.e && AbstractC2894ag3.b(this.f, c3105bU0.f);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
        String str = this.c;
        return this.f.hashCode() + PU1.b(this.e, AbstractC9355yo2.e(this.d, (iD + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MacroDraft(name=");
        sb.append(this.a);
        sb.append(", intent=");
        sb.append(this.b);
        sb.append(", paramName=");
        sb.append(this.c);
        sb.append(", steps=");
        sb.append(this.d);
        sb.append(", startedAt=");
        sb.append(this.e);
        sb.append(", params=");
        return AbstractC3708dj.m(sb, this.f, ")");
    }
}
