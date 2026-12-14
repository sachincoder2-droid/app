package defpackage;

/* JADX INFO: renamed from: Tv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2061Tv extends AbstractC2957aw {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final KV1 e;
    public final boolean f;
    public final boolean g;

    public C2061Tv(String str, String str2, String str3, boolean z, KV1 kv1, boolean z2, boolean z3, int i) {
        str3 = (i & 4) != 0 ? "" : str3;
        z = (i & 8) != 0 ? false : z;
        kv1 = (i & 16) != 0 ? null : kv1;
        z2 = (i & 32) != 0 ? false : z2;
        z3 = (i & 64) != 0 ? false : z3;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = kv1;
        this.f = z2;
        this.g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2061Tv)) {
            return false;
        }
        C2061Tv c2061Tv = (C2061Tv) obj;
        return AbstractC2894ag3.b(this.a, c2061Tv.a) && AbstractC2894ag3.b(this.b, c2061Tv.b) && AbstractC2894ag3.b(this.c, c2061Tv.c) && this.d == c2061Tv.d && AbstractC2894ag3.b(this.e, c2061Tv.e) && this.f == c2061Tv.f && this.g == c2061Tv.g;
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31, this.d);
        KV1 kv1 = this.e;
        return Boolean.hashCode(this.g) + AbstractC7055qD2.i((i + (kv1 == null ? 0 : kv1.hashCode())) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RingChanged(what=");
        sb.append(this.a);
        sb.append(", callId=");
        sb.append(this.b);
        sb.append(", reason=");
        sb.append(this.c);
        sb.append(", missed=");
        sb.append(this.d);
        sb.append(", offer=");
        sb.append(this.e);
        sb.append(", local=");
        sb.append(this.f);
        sb.append(", told=");
        return PU1.e(sb, this.g, ")");
    }
}
