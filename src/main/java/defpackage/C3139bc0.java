package defpackage;

/* JADX INFO: renamed from: bc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3139bc0 {
    public final int a;
    public final String b;
    public final String c;

    public C3139bc0(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3139bc0)) {
            return false;
        }
        C3139bc0 c3139bc0 = (C3139bc0) obj;
        return this.a == c3139bc0.a && AbstractC2894ag3.b(this.b, c3139bc0.b) && AbstractC2894ag3.b(this.c, c3139bc0.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refusal(fails=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", lastMessage=");
        return NK.h(sb, this.c, ")");
    }
}
