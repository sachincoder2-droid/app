package defpackage;

/* JADX INFO: renamed from: ii0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5042ii0 {
    public final String a;
    public final String b;
    public final boolean c;

    public C5042ii0(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5042ii0)) {
            return false;
        }
        C5042ii0 c5042ii0 = (C5042ii0) obj;
        return AbstractC2894ag3.b(this.a, c5042ii0.a) && AbstractC2894ag3.b(this.b, c5042ii0.b) && this.c == c5042ii0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FriendRequest(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", outgoing=");
        return PU1.e(sb, this.c, ")");
    }
}
