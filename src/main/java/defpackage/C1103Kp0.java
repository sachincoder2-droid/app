package defpackage;

/* JADX INFO: renamed from: Kp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1103Kp0 extends Wb3 {
    public final long a;
    public final String b;

    public C1103Kp0(long j, String str) {
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1103Kp0)) {
            return false;
        }
        C1103Kp0 c1103Kp0 = (C1103Kp0) obj;
        return this.a == c1103Kp0.a && AbstractC2894ag3.b(this.b, c1103Kp0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FallBack(holdMs=");
        sb.append(this.a);
        sb.append(", why=");
        return NK.h(sb, this.b, ")");
    }
}
