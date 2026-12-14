package defpackage;

/* JADX INFO: renamed from: nT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6313nT0 {
    public final FT0 a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;

    public C6313nT0(FT0 ft0, int i, int i2, long j, int i3, long j2) {
        this.a = ft0;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
        this.f = j2;
    }

    public static C6313nT0 a(C6313nT0 c6313nT0, FT0 ft0, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            ft0 = c6313nT0.a;
        }
        FT0 ft1 = ft0;
        int i4 = c6313nT0.b;
        long j = c6313nT0.d;
        if ((i3 & 16) != 0) {
            i2 = c6313nT0.e;
        }
        long j2 = c6313nT0.f;
        c6313nT0.getClass();
        return new C6313nT0(ft1, i4, i, j, i2, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6313nT0)) {
            return false;
        }
        C6313nT0 c6313nT0 = (C6313nT0) obj;
        return AbstractC2894ag3.b(this.a, c6313nT0.a) && this.b == c6313nT0.b && this.c == c6313nT0.c && this.d == c6313nT0.d && this.e == c6313nT0.e && this.f == c6313nT0.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + AbstractC0707Gu0.q(this.e, PU1.b(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LudoSaved(state=");
        sb.append(this.a);
        sb.append(", human=");
        sb.append(this.b);
        sb.append(", roll=");
        sb.append(this.c);
        sb.append(", seed=");
        sb.append(this.d);
        sb.append(", passes=");
        sb.append(this.e);
        sb.append(", startedAt=");
        return AbstractC3708dj.i(this.f, ")", sb);
    }
}
