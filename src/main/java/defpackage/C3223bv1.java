package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: bv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3223bv1 {
    public final long a;
    public final String b;
    public final String c;
    public final Boolean d;
    public final Long e;
    public final Map f;

    public C3223bv1(long j, String str, String str2, Boolean bool, Long l, Map map) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = bool;
        this.e = l;
        this.f = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3223bv1)) {
            return false;
        }
        C3223bv1 c3223bv1 = (C3223bv1) obj;
        return this.a == c3223bv1.a && AbstractC2894ag3.b(this.b, c3223bv1.b) && AbstractC2894ag3.b(this.c, c3223bv1.c) && AbstractC2894ag3.b(this.d, c3223bv1.d) && AbstractC2894ag3.b(this.e, c3223bv1.e) && AbstractC2894ag3.b(this.f, c3223bv1.f);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31);
        Boolean bool = this.d;
        int iHashCode = (iD + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.e;
        return this.f.hashCode() + ((iHashCode + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "OpsEvent(ts=" + this.a + ", kind=" + this.b + ", tag=" + this.c + ", ok=" + this.d + ", durMs=" + this.e + ", data=" + this.f + ")";
    }

    public /* synthetic */ C3223bv1(long j, String str, String str2, Boolean bool, Map map, int i) {
        this(j, str, str2, (i & 8) != 0 ? null : bool, (Long) null, map);
    }
}
