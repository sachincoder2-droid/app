package defpackage;

/* JADX INFO: renamed from: vF0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8400vF0 {
    public final EnumC8132uF0 a;
    public final String b;
    public final long c;

    public C8400vF0(EnumC8132uF0 enumC8132uF0, String str, long j) {
        this.a = enumC8132uF0;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8400vF0)) {
            return false;
        }
        C8400vF0 c8400vF0 = (C8400vF0) obj;
        return this.a == c8400vF0.a && AbstractC2894ag3.b(this.b, c8400vF0.b) && this.c == c8400vF0.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rejection(reason=");
        sb.append(this.a);
        sb.append(", keyTag=");
        sb.append(this.b);
        sb.append(", atMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
