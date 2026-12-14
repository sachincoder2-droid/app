package defpackage;

/* JADX INFO: renamed from: vS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8453vS1 {
    public final long a;
    public final String b;
    public final long c;
    public final boolean d;
    public final long e;

    public C8453vS1(long j, String str, long j2, boolean z, long j3) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = z;
        this.e = j3;
    }

    public static C8453vS1 a(C8453vS1 c8453vS1, long j, long j2, boolean z, int i) {
        if ((i & 1) != 0) {
            j = c8453vS1.a;
        }
        long j3 = j;
        String str = c8453vS1.b;
        if ((i & 4) != 0) {
            j2 = c8453vS1.c;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            z = c8453vS1.d;
        }
        long j5 = c8453vS1.e;
        c8453vS1.getClass();
        return new C8453vS1(j3, str, j4, z, j5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8453vS1)) {
            return false;
        }
        C8453vS1 c8453vS1 = (C8453vS1) obj;
        return this.a == c8453vS1.a && AbstractC2894ag3.b(this.b, c8453vS1.b) && this.c == c8453vS1.c && this.d == c8453vS1.d && this.e == c8453vS1.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + AbstractC7055qD2.i(PU1.b(this.c, AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Reminder(id=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", dueAt=");
        sb.append(this.c);
        sb.append(", done=");
        sb.append(this.d);
        sb.append(", repeatMinutes=");
        return AbstractC3708dj.i(this.e, ")", sb);
    }
}
