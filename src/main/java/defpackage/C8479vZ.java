package defpackage;

/* JADX INFO: renamed from: vZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8479vZ {
    public final D70 a;
    public final String b;
    public final int c;
    public final long d;

    public C8479vZ(D70 d70, String str, int i, long j) {
        this.a = d70;
        this.b = str;
        this.c = i;
        this.d = j;
    }

    public static C8479vZ a(C8479vZ c8479vZ, String str, long j, int i) {
        if ((i & 2) != 0) {
            str = c8479vZ.b;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            j = c8479vZ.d;
        }
        return new C8479vZ(c8479vZ.a, str2, c8479vZ.c, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8479vZ)) {
            return false;
        }
        C8479vZ c8479vZ = (C8479vZ) obj;
        return this.a == c8479vZ.a && AbstractC2894ag3.b(this.b, c8479vZ.b) && this.c == c8479vZ.c && this.d == c8479vZ.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceEvent(kind=");
        sb.append(this.a);
        sb.append(", detail=");
        sb.append(this.b);
        sb.append(", batteryPct=");
        sb.append(this.c);
        sb.append(", at=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }

    public /* synthetic */ C8479vZ(D70 d70, String str, int i, int i2) {
        this(d70, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? -1 : i, 0L);
    }
}
