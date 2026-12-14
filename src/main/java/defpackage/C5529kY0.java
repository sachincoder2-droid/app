package defpackage;

/* JADX INFO: renamed from: kY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5529kY0 extends AbstractC6065mY0 {
    public final String a;
    public final long b;
    public final Integer c;
    public final Integer d;
    public final boolean e;
    public final int f;

    public C5529kY0(String str, long j, Integer num, Integer num2, boolean z, int i) {
        this.a = str;
        this.b = j;
        this.c = num;
        this.d = num2;
        this.e = z;
        this.f = i;
    }

    public static C5529kY0 b(C5529kY0 c5529kY0, Integer num, Integer num2, boolean z, int i) {
        String str = c5529kY0.a;
        long j = c5529kY0.b;
        if ((i & 4) != 0) {
            num = c5529kY0.c;
        }
        Integer num3 = num;
        if ((i & 8) != 0) {
            num2 = c5529kY0.d;
        }
        Integer num4 = num2;
        if ((i & 16) != 0) {
            z = c5529kY0.e;
        }
        int i2 = c5529kY0.f;
        c5529kY0.getClass();
        return new C5529kY0(str, j, num3, num4, z, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5529kY0)) {
            return false;
        }
        C5529kY0 c5529kY0 = (C5529kY0) obj;
        return AbstractC2894ag3.b(this.a, c5529kY0.a) && this.b == c5529kY0.b && AbstractC2894ag3.b(this.c, c5529kY0.c) && AbstractC2894ag3.b(this.d, c5529kY0.d) && this.e == c5529kY0.e && this.f == c5529kY0.f;
    }

    public final int hashCode() {
        int iB = PU1.b(this.b, this.a.hashCode() * 31, 31);
        Integer num = this.c;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        return Integer.hashCode(this.f) + AbstractC7055qD2.i((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Searching(game=");
        sb.append(this.a);
        sb.append(", sinceMs=");
        sb.append(this.b);
        sb.append(", waiting=");
        sb.append(this.c);
        sb.append(", online=");
        sb.append(this.d);
        sb.append(", paused=");
        sb.append(this.e);
        sb.append(", size=");
        return AbstractC3708dj.l(sb, this.f, ")");
    }
}
