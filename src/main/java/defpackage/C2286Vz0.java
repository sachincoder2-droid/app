package defpackage;

/* JADX INFO: renamed from: Vz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2286Vz0 {
    public final long a;
    public final String b;
    public final EnumC5024ie1 c;
    public final long d;

    public C2286Vz0(long j, String str, EnumC5024ie1 enumC5024ie1, long j2) {
        this.a = j;
        this.b = str;
        this.c = enumC5024ie1;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2286Vz0)) {
            return false;
        }
        C2286Vz0 c2286Vz0 = (C2286Vz0) obj;
        return this.a == c2286Vz0.a && AbstractC2894ag3.b(this.b, c2286Vz0.b) && this.c == c2286Vz0.c && this.d == c2286Vz0.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IndexItem(id=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(this.c);
        sb.append(", timeMs=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
