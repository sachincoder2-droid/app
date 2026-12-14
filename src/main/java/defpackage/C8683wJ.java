package defpackage;

/* JADX INFO: renamed from: wJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8683wJ {
    public final long a;
    public final EnumC8415vJ b;
    public final String c;

    public C8683wJ(long j, EnumC8415vJ enumC8415vJ, String str) {
        this.a = j;
        this.b = enumC8415vJ;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8683wJ)) {
            return false;
        }
        C8683wJ c8683wJ = (C8683wJ) obj;
        return this.a == c8683wJ.a && this.b == c8683wJ.b && AbstractC2894ag3.b(this.c, c8683wJ.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Line(seq=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", text=");
        return NK.h(sb, this.c, ")");
    }
}
