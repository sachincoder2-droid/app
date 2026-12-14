package defpackage;

/* JADX INFO: renamed from: uS0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8184uS0 {
    public final int a;
    public final int b;
    public final boolean c;

    public C8184uS0(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
        if (z) {
            return;
        }
        if (i2 < 0 || i2 >= 4) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8184uS0)) {
            return false;
        }
        C8184uS0 c8184uS0 = (C8184uS0) obj;
        return this.a == c8184uS0.a && this.b == c8184uS0.b && this.c == c8184uS0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LudoMove(roll=");
        sb.append(this.a);
        sb.append(", token=");
        sb.append(this.b);
        sb.append(", pass=");
        return PU1.e(sb, this.c, ")");
    }
}
