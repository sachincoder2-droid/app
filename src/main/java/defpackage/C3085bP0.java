package defpackage;

/* JADX INFO: renamed from: bP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3085bP0 {
    public final int a;
    public final int b;
    public final long c;

    public /* synthetic */ C3085bP0(int i, int i2) {
        this(0L, i, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3085bP0)) {
            return false;
        }
        C3085bP0 c3085bP0 = (C3085bP0) obj;
        return this.a == c3085bP0.a && this.b == c3085bP0.b && this.c == c3085bP0.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC0707Gu0.q(this.b, AbstractC0094Ax.C(this.a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Step(kind=");
        switch (this.a) {
            case 1:
                str = "REACHED";
                break;
            case 2:
                str = "NEUTRAL";
                break;
            case 3:
                str = "OFFLINE";
                break;
            case 4:
                str = "COUNTING";
                break;
            case 5:
                str = "TELL";
                break;
            case 6:
                str = "SLOW";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", streak=");
        sb.append(this.b);
        sb.append(", waitMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }

    public C3085bP0(long j, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
    }
}
