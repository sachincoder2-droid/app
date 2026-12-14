package defpackage;

/* JADX INFO: renamed from: uN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8164uN0 {
    public final String a;
    public final int b;
    public final long c;

    public C8164uN0(long j, int i, String str) {
        this.a = str;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8164uN0)) {
            return false;
        }
        C8164uN0 c8164uN0 = (C8164uN0) obj;
        return AbstractC2894ag3.b(this.a, c8164uN0.a) && this.b == c8164uN0.b && this.c == c8164uN0.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Call(number=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
