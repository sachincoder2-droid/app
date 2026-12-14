package defpackage;

/* JADX INFO: renamed from: yP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9246yP2 {
    public final long a;
    public final String b;
    public final String c;

    public C9246yP2(long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9246yP2)) {
            return false;
        }
        C9246yP2 c9246yP2 = (C9246yP2) obj;
        return this.a == c9246yP2.a && AbstractC2894ag3.b(this.b, c9246yP2.b) && AbstractC2894ag3.b(this.c, c9246yP2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(contactId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", jid=");
        return NK.h(sb, this.c, ")");
    }
}
