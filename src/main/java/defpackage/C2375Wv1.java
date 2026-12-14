package defpackage;

/* JADX INFO: renamed from: Wv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2375Wv1 {
    public final String a;
    public final XI1 b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;

    public C2375Wv1(String str, XI1 xi1, String str2, String str3, String str4, int i) {
        this.a = str;
        this.b = xi1;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2375Wv1)) {
            return false;
        }
        C2375Wv1 c2375Wv1 = (C2375Wv1) obj;
        return AbstractC2894ag3.b(this.a, c2375Wv1.a) && AbstractC2894ag3.b(this.b, c2375Wv1.b) && AbstractC2894ag3.b(this.c, c2375Wv1.c) && AbstractC2894ag3.b(this.d, c2375Wv1.d) && AbstractC2894ag3.b(this.e, c2375Wv1.e) && this.f == c2375Wv1.f;
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), this.d, 31);
        String str = this.e;
        return Integer.hashCode(this.f) + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutgoingInvite(invite=");
        sb.append(this.a);
        sb.append(", to=");
        sb.append(this.b);
        sb.append(", game=");
        sb.append(this.c);
        sb.append(", status=");
        sb.append(this.d);
        sb.append(", room=");
        sb.append(this.e);
        sb.append(", expiresInSec=");
        return AbstractC3708dj.l(sb, this.f, ")");
    }
}
