package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class J91 {
    public final long a;
    public final String b;
    public final boolean c;
    public final long d;

    public J91(long j, long j2, String str, boolean z) {
        this.a = j;
        this.b = str;
        this.c = z;
        this.d = j2;
    }

    public static J91 a(J91 j91, long j, String str, boolean z, int i) {
        if ((i & 1) != 0) {
            j = j91.a;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = j91.b;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            z = j91.c;
        }
        long j3 = j91.d;
        j91.getClass();
        return new J91(j2, j3, str2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J91)) {
            return false;
        }
        J91 j91 = (J91) obj;
        return this.a == j91.a && AbstractC2894ag3.b(this.b, j91.b) && this.c == j91.c && this.d == j91.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC7055qD2.i(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MayaRule(id=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", enabled=");
        sb.append(this.c);
        sb.append(", createdAt=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
